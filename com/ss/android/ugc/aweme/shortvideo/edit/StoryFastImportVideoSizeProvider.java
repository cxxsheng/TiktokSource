package com.ss.android.ugc.aweme.shortvideo.edit;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class StoryFastImportVideoSizeProvider extends FastImportVideoSizeProvider {
    @Override // com.ss.android.ugc.aweme.shortvideo.edit.FastImportVideoSizeProvider, X.C0SFV
    public int getCanvasVideoHeight() {
        initSize();
        return getCalvTargetHeight();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.FastImportVideoSizeProvider, X.C0SFV
    public int getCanvasVideoWidth() {
        initSize();
        return getCalcTargetWidth();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryFastImportVideoSizeProvider(VideoPublishEditModel editModel) {
        super(editModel);
        Intrinsics.checkNotNullParameter(editModel, "editModel");
    }
}
