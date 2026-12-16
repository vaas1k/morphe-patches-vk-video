group = "app.morphe"

patches {
    about {
        name = "Patches VK Video"
        description = "Patches for VK Video (com.vk.vkvideo)"
        source = "https://github.com/vaas1k/morphe-patches-vk-video"
        author = "vaas1k"
        contact = "na"
        website = "https://github.com/vaas1k/morphe-patches-vk-video"
        license = "GPLv3"
    }
}

dependencies {
    compileOnly(libs.gson)
}
