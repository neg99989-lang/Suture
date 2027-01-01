
package com.suture.studio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.*
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

private val Background = Color(0xFF090909)
private val SurfaceColor = Color(0xFF141414)
private val SurfaceLight = Color(0xFF1C1C1C)
private val BorderColor = Color(0xFF292929)
private val White = Color(0xFFF5F5F5)
private val Muted = Color(0xFF858585)
private val Accent = Color(0xFFEDEDED)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SutureApp()
        }
    }
}

data class SutureProject(
    val name: String,
    val type: String,
    val resolution: String,
    val duration: String = "00:00"
)

@Composable
fun SutureApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var showCreateDialog by remember { mutableStateOf(false) }
    var projectType by remember { mutableStateOf("Video") }

    val projects = remember {
        mutableStateListOf<SutureProject>()
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Background,
            surface = SurfaceColor,
            primary = White,
            onPrimary = Background,
            onBackground = White,
            onSurface = White,
            secondary = Muted
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Background
        ) {
            Scaffold(
                containerColor = Background,
                bottomBar = {
                    SutureNavigation(
                        selectedTab = selectedTab,
                        onSelect = { selectedTab = it }
                    )
                }
            ) { padding ->

                AnimatedContent(
                    targetState = selectedTab,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    transitionSpec = {
                        fadeIn(tween(220)) togetherWith
                            fadeOut(tween(150))
                    },
                    label = "SutureNavigation"
                ) { tab ->

                    when (tab) {
                        0 -> HomeScreen(
                            projects = projects,
                            onCreate = {
                                projectType = "Video"
                                showCreateDialog = true
                            },
                            onCreateType = {
                                projectType = it
                                showCreateDialog = true
                            }
                        )

                        1 -> TemplatesScreen(
                            onCreate = {
                                projectType = "Video"
                                showCreateDialog = true
                            }
                        )

                        2 -> AssetsScreen()

                        else -> SettingsScreen()
                    }
                }
            }

            if (showCreateDialog) {
                CreateProjectDialog(
                    initialType = projectType,
                    onDismiss = {
                        showCreateDialog = false
                    },
                    onCreate = { name, type, resolution ->
                        projects.add(
                            0,
                            SutureProject(
                                name = name,
                                type = type,
                                resolution = resolution
                            )
                        )
                        showCreateDialog = false
                        selectedTab = 0
                    }
                )
            }
        }
    }
}

@Composable
fun HomeScreen(
    projects: List<SutureProject>,
    onCreate: () -> Unit,
    onCreateType: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(22.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "SUTURE",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 3.sp,
                    color = White
                )

                Text(
                    text = "CREATIVE STUDIO",
                    fontSize = 9.sp,
                    letterSpacing = 2.5.sp,
                    color = Muted
                )
            }

            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(SurfaceLight)
                    .border(1.dp, BorderColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Outlined.Person,
                    contentDescription = "Profile",
                    tint = White
                )
            }
        }

        Spacer(Modifier.height(36.dp))

        Text(
            text = "Create something",
            fontSize = 29.sp,
            fontWeight = FontWeight.Bold,
            color = White
        )

        Spacer(Modifier.height(7.dp))

        Text(
            text = "Your ideas. Your timeline. Your creativity.",
            fontSize = 13.sp,
            color = Muted
        )

        Spacer(Modifier.height(24.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(SurfaceColor)
                .border(
                    1.dp,
                    BorderColor,
                    RoundedCornerShape(22.dp)
                )
                .clickable { onCreate() }
                .padding(20.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(15.dp))
                            .background(Color(0xFF292929)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Filled.Add,
                            contentDescription = null,
                            tint = White,
                            modifier = Modifier.size(27.dp)
                        )
                    }

                    Icon(
                        Icons.Outlined.ArrowOutward,
                        contentDescription = null,
                        tint = Muted
                    )
                }

                Spacer(Modifier.height(24.dp))

                Text(
                    "New project",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(5.dp))

                Text(
                    "Start editing your next masterpiece.",
                    fontSize = 12.sp,
                    color = Muted
                )
            }
        }

        Spacer(Modifier.height(30.dp))

        Text(
            "QUICK START",
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp,
            color = Muted
        )

        Spacer(Modifier.height(13.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            QuickCard(
                title = "Video",
                subtitle = "Editing",
                icon = Icons.Outlined.Movie,
                modifier = Modifier.weight(1f),
                onClick = { onCreateType("Video") }
            )

            QuickCard(
                title = "Motion",
                subtitle = "Animation",
                icon = Icons.Outlined.Animation,
                modifier = Modifier.weight(1f),
                onClick = { onCreateType("Motion") }
            )

            QuickCard(
                title = "Canvas",
                subtitle = "Design",
                icon = Icons.Outlined.Layers,
                modifier = Modifier.weight(1f),
                onClick = { onCreateType("Canvas") }
            )
        }

        Spacer(Modifier.height(32.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "YOUR PROJECTS",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp,
                color = Muted,
                modifier = Modifier.weight(1f)
            )

            Text(
                "${projects.size} PROJECTS",
                fontSize = 9.sp,
                letterSpacing = 1.sp,
                color = Muted
            )
        }

        Spacer(Modifier.height(14.dp))

        if (projects.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(SurfaceColor)
                    .border(
                        1.dp,
                        BorderColor,
                        RoundedCornerShape(18.dp)
                    )
                    .padding(vertical = 32.dp, horizontal = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        Icons.Outlined.FolderOpen,
                        contentDescription = null,
                        tint = Muted,
                        modifier = Modifier.size(32.dp)
                    )

                    Spacer(Modifier.height(12.dp))

                    Text(
                        "No projects yet",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp
                    )

                    Spacer(Modifier.height(5.dp))

                    Text(
                        "Your creative workspace starts here.",
                        fontSize = 11.sp,
                        color = Muted
                    )

                    Spacer(Modifier.height(15.dp))

                    TextButton(onClick = onCreate) {
                        Text(
                            "Create your first project",
                            color = White
                        )
                    }
                }
            }
        } else {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                projects.forEach { project ->
                    ProjectCard(project)
                }
            }
        }

        Spacer(Modifier.height(30.dp))
    }
}

@Composable
fun QuickCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(17.dp))
            .background(SurfaceColor)
            .border(
                1.dp,
                BorderColor,
                RoundedCornerShape(17.dp)
            )
            .clickable { onClick() }
            .padding(vertical = 15.dp, horizontal = 10.dp)
    ) {
        Icon(
            icon,
            contentDescription = null,
            tint = White,
            modifier = Modifier.size(21.dp)
        )

        Spacer(Modifier.height(17.dp))

        Text(
            title,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )

        Text(
            subtitle,
            fontSize = 9.sp,
            color = Muted,
            maxLines = 1
        )
    }
}

@Composable
fun ProjectCard(project: SutureProject) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(SurfaceColor)
            .border(
                1.dp,
                BorderColor,
                RoundedCornerShape(16.dp)
            )
            .clickable { }
            .padding(13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(57.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFF292929)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                when (project.type) {
                    "Motion" -> Icons.Outlined.Animation
                    "Canvas" -> Icons.Outlined.Layers
                    else -> Icons.Outlined.Movie
                },
                contentDescription = null,
                tint = White,
                modifier = Modifier.size(25.dp)
            )
        }

        Spacer(Modifier.width(13.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                project.name,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(5.dp))

            Text(
                "${project.type}  •  ${project.resolution}",
                color = Muted,
                fontSize = 10.sp
            )
        }

        Icon(
            Icons.Outlined.MoreVert,
            contentDescription = "More",
            tint = Muted
        )
    }
}

@Composable
fun CreateProjectDialog(
    initialType: String,
    onDismiss: () -> Unit,
    onCreate: (String, String, String) -> Unit
) {
    var name by remember { mutableStateOf("Untitled Project") }
    var type by remember { mutableStateOf(initialType) }
    var resolution by remember { mutableStateOf("1080p") }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(SurfaceLight)
                .border(
                    1.dp,
                    BorderColor,
                    RoundedCornerShape(24.dp)
                )
                .padding(22.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "New project",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )

                IconButton(onClick = onDismiss) {
                    Icon(
                        Icons.Outlined.Close,
                        contentDescription = "Close",
                        tint = Muted
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            Text(
                "PROJECT NAME",
                color = Muted,
                fontSize = 10.sp,
                letterSpacing = 1.5.sp
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(13.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = White,
                    unfocusedTextColor = White,
                    focusedBorderColor = White,
                    unfocusedBorderColor = BorderColor,
                    cursorColor = White
                )
            )

            Spacer(Modifier.height(19.dp))

            Text(
                "PROJECT TYPE",
                color = Muted,
                fontSize = 10.sp,
                letterSpacing = 1.5.sp
            )

            Spacer(Modifier.height(9.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                listOf("Video", "Motion", "Canvas").forEach {
                    SelectChip(
                        label = it,
                        selected = type == it,
                        onClick = { type = it }
                    )
                }
            }

            Spacer(Modifier.height(19.dp))

            Text(
                "RESOLUTION",
                color = Muted,
                fontSize = 10.sp,
                letterSpacing = 1.5.sp
            )

            Spacer(Modifier.height(9.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                listOf("720p", "1080p", "1440p", "4K").forEach {
                    SelectChip(
                        label = it,
                        selected = resolution == it,
                        onClick = { resolution = it }
                    )
                }
            }

            Spacer(Modifier.height(25.dp))

            Button(
                onClick = {
                    if (name.isNotBlank()) {
                        onCreate(name.trim(), type, resolution)
                    }
                },
                enabled = name.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = White,
                    contentColor = Background,
                    disabledContainerColor = Color(0xFF555555)
                )
            ) {
                Text(
                    "Create project",
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.width(8.dp))

                Icon(
                    Icons.Outlined.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
fun SelectChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(
                if (selected) White else SurfaceColor
            )
            .border(
                1.dp,
                if (selected) White else BorderColor,
                RoundedCornerShape(10.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 11.dp, vertical = 10.dp)
    ) {
        Text(
            label,
            color = if (selected) Background else White,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun SutureNavigation(
    selectedTab: Int,
    onSelect: (Int) -> Unit
) {
    val items = listOf(
        Triple("Home", Icons.Outlined.Home, 0),
        Triple("Templates", Icons.Outlined.GridView, 1),
        Triple("Assets", Icons.Outlined.Layers, 2),
        Triple("Settings", Icons.Outlined.Settings, 3)
    )

    NavigationBar(
        containerColor = Color(0xFF101010),
        contentColor = White,
        tonalElevation = 0.dp
    ) {
        items.forEach { (label, icon, index) ->
            NavigationBarItem(
                selected = selectedTab == index,
                onClick = { onSelect(index) },
                icon = {
                    Icon(
                        icon,
                        contentDescription = label,
                        modifier = Modifier.size(21.dp)
                    )
                },
                label = {
                    Text(
                        label,
                        fontSize = 9.sp
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = White,
                    selectedTextColor = White,
                    unselectedIconColor = Muted,
                    unselectedTextColor = Muted,
                    indicatorColor = Color(0xFF292929)
                )
            )
        }
    }
}

@Composable
fun TemplatesScreen(onCreate: () -> Unit) {
    SimpleScreen(
        title = "Templates",
        subtitle = "Start with a creative foundation.",
        icon = Icons.Outlined.GridView,
        message = "Template library is coming soon.",
        button = "Create a project",
        onClick = onCreate
    )
}

@Composable
fun AssetsScreen() {
    SimpleScreen(
        title = "Assets",
        subtitle = "Your creative resources.",
        icon = Icons.Outlined.Layers,
        message = "Your assets will appear here.",
        button = null,
        onClick = {}
    )
}

@Composable
fun SettingsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(22.dp)
    ) {
        Spacer(Modifier.height(20.dp))

        Text(
            "Settings",
            fontSize = 29.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(8.dp))

        Text(
            "Customize your Suture experience.",
            color = Muted,
            fontSize = 13.sp
        )

        Spacer(Modifier.height(30.dp))

        SettingsItem(
            Icons.Outlined.Palette,
            "Appearance",
            "Dark interface"
        )

        SettingsItem(
            Icons.Outlined.Speed,
            "Performance",
            "Rendering and preview"
        )

        SettingsItem(
            Icons.Outlined.Storage,
            "Storage",
            "Project files and cache"
        )

        SettingsItem(
            Icons.Outlined.Info,
            "About Suture",
            "Version 1.0"
        )
    }
}

@Composable
fun SettingsItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp)
            .clip(RoundedCornerShape(15.dp))
            .background(SurfaceColor)
            .border(
                1.dp,
                BorderColor,
                RoundedCornerShape(15.dp)
            )
            .padding(15.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            icon,
            contentDescription = null,
            tint = White
        )

        Spacer(Modifier.width(14.dp))

        Column {
            Text(
                title,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )

            Text(
                subtitle,
                color = Muted,
                fontSize = 11.sp
            )
        }
    }
}

@Composable
fun SimpleScreen(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    message: String,
    button: String?,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp)
    ) {
        Spacer(Modifier.height(25.dp))

        Text(
            title,
            fontSize = 29.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(7.dp))

        Text(
            subtitle,
            color = Muted,
            fontSize = 13.sp
        )

        Spacer(Modifier.height(40.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(SurfaceColor)
                .border(
                    1.dp,
                    BorderColor,
                    RoundedCornerShape(20.dp)
                )
                .padding(28.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = White,
                    modifier = Modifier.size(37.dp)
                )

                Spacer(Modifier.height(16.dp))

                Text(
                    message,
                    fontSize = 13.sp,
                    color = Muted
                )

                if (button != null) {
                    Spacer(Modifier.height(15.dp))

                    TextButton(onClick = onClick) {
                        Text(button, color = White)
                    }
                }
            }
        }
    }
}
