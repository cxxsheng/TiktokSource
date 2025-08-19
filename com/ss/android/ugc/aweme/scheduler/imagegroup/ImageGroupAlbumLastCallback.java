package com.ss.android.ugc.aweme.scheduler.imagegroup;

import X.C504280JjL;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ImageGroupAlbumLastCallback implements PublishCallback {
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "ImageGroupAlbumLastCallback";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onFinish(this, result, model);
        new C504280JjL().LIZ.storeString("publish_aid", "");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
