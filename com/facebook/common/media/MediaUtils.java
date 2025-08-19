package com.facebook.common.media;

import com.facebook.common.internal.ImmutableMap;
import java.util.Map;

/* loaded from: classes32.dex */
public class MediaUtils {
    public static final Map<String, String> LIZ = ImmutableMap.of("mkv", "video/x-matroska", "glb", "model/gltf-binary");

    public static boolean isPhoto(String str) {
        if (str != null && str.startsWith("image/")) {
            return true;
        }
        return false;
    }

    public static boolean isVideo(String str) {
        if (str != null && str.startsWith("video/")) {
            return true;
        }
        return false;
    }
}
