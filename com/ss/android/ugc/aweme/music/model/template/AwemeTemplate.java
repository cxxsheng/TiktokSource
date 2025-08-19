package com.ss.android.ugc.aweme.music.model.template;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AwemeTemplate extends Aweme {
    public final String musicId;
    public final boolean showCollect;
    public final String tag;
    public final UlikeMergedTemplateStruct template;
    public final boolean useDynamicCover;

    public final String getMusicId() {
        return this.musicId;
    }

    public final boolean getShowCollect() {
        return this.showCollect;
    }

    public final String getTag() {
        return this.tag;
    }

    public final UlikeMergedTemplateStruct getTemplate() {
        return this.template;
    }

    public final boolean getUseDynamicCover() {
        return this.useDynamicCover;
    }

    public AwemeTemplate(UlikeMergedTemplateStruct template, String tag, String musicId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        this.template = template;
        this.tag = tag;
        this.musicId = musicId;
        this.useDynamicCover = z;
        this.showCollect = z2;
    }
}
