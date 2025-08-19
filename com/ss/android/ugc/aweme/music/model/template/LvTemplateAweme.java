package com.ss.android.ugc.aweme.music.model.template;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LvTemplateAweme extends Aweme {
    public final String awemeAuthorId;
    public final String musicId;
    public final String tag;
    public final MaterialStruct template;
    public final boolean useDynamicCover;

    public final String getAwemeAuthorId() {
        return this.awemeAuthorId;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getTag() {
        return this.tag;
    }

    public final MaterialStruct getTemplate() {
        return this.template;
    }

    public final boolean getUseDynamicCover() {
        return this.useDynamicCover;
    }

    public LvTemplateAweme(MaterialStruct template, String tag, String musicId, boolean z, String str) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        this.template = template;
        this.tag = tag;
        this.musicId = musicId;
        this.useDynamicCover = z;
        this.awemeAuthorId = str;
    }
}
