package com.ss.android.ugc.aweme.plugin.xground.player.api.function.media;

/* loaded from: classes5.dex */
public final class CGMediaType {
    public static final CGMediaType INSTANCE = new CGMediaType();

    public final String getMediaTypeString(int i) {
        return i != 0 ? i != 1 ? "application/json" : "video/*" : "image/*";
    }
}
