package com.ss.android.ugc.aweme.comment.model;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes18.dex */
public final class CommentMediaLoadSliHelper {
    public static final CommentMediaLoadSliHelper INSTANCE = new CommentMediaLoadSliHelper();
    public static final MediaSliMobDetector avatarLoadDetector = new MediaSliMobDetector();
    public static final Map<String, MediaSliMobDetector> detectMap;

    public static MediaSliMobDetector LIZ() {
        return avatarLoadDetector;
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        detectMap = linkedHashMap;
        linkedHashMap.put("avatar", new MediaSliMobDetector());
    }
}
