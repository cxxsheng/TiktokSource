package com.ss.android.ugc.aweme.shortvideo.edit;

import X.AbstractC756520TfD;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class StoryVideoSizeProvider extends AbstractC756520TfD {
    public final VideoPublishEditModel editModel;

    public final VideoPublishEditModel getEditModel() {
        return this.editModel;
    }

    @Override // X.C0SFV
    public int getCanvasVideoHeight() {
        return this.editModel.videoHeight();
    }

    @Override // X.C0SFV
    public int getCanvasVideoWidth() {
        return this.editModel.videoWidth();
    }

    @Override // X.C0SFV
    public int getCompileVideoHeight() {
        if (getNeedExpandCompiledSize()) {
            return getCanvasVideoHeight();
        }
        return this.editModel.videoHeight();
    }

    @Override // X.C0SFV
    public int getCompileVideoWidth() {
        if (getNeedExpandCompiledSize()) {
            return getCanvasVideoWidth();
        }
        return this.editModel.videoWidth();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryVideoSizeProvider(VideoPublishEditModel editModel) {
        super(editModel);
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.editModel = editModel;
    }
}
