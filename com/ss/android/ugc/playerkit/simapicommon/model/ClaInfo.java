package com.ss.android.ugc.playerkit.simapicommon.model;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ClaInfo implements Serializable {
    public final List<Object> captionInfos;
    public final boolean enableAutoCaption;
    public final boolean hasOriginalAudio;
    public final OriginalLanguageInfo originalLanguageInfo;

    public final List<Object> getCaptionInfos() {
        return this.captionInfos;
    }

    public final boolean getEnableAutoCaption() {
        return this.enableAutoCaption;
    }

    public final boolean getHasOriginalAudio() {
        return this.hasOriginalAudio;
    }

    public final OriginalLanguageInfo getOriginalLanguageInfo() {
        return this.originalLanguageInfo;
    }

    public ClaInfo(boolean z, boolean z2, OriginalLanguageInfo originalLanguageInfo, List<Object> captionInfos) {
        Intrinsics.checkNotNullParameter(originalLanguageInfo, "originalLanguageInfo");
        Intrinsics.checkNotNullParameter(captionInfos, "captionInfos");
        this.enableAutoCaption = z;
        this.hasOriginalAudio = z2;
        this.originalLanguageInfo = originalLanguageInfo;
        this.captionInfos = captionInfos;
    }
}
