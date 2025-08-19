package com.ss.android.ugc.aweme.music.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class RecommendForChooseMusic {
    public final String extra;
    public final String id;
    public final String type;

    public final String getExtra() {
        return this.extra;
    }

    public final String getId() {
        return this.id;
    }

    public final String getType() {
        return this.type;
    }

    public RecommendForChooseMusic(String id, String type, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = id;
        this.type = type;
        this.extra = str;
    }
}
