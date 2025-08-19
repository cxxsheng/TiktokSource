package com.ss.android.ugc.aweme.initializer;

import X.C0LNW;
import X.C112J;
import X.C112K;
import X.C20844316ak;
import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.share.PublishStartTrigger;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

@SingleCreationIgnoreTag
/* loaded from: classes38.dex */
public final class PublishStartTriggerCallback implements PublishCallback {
    public static final C20844316ak Companion = new Object() { // from class: X.16ak
    };
    public static PublishModel lastPublishModel;

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "PublishStartTriggerCallback";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult endResult, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onFinish(this, endResult, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel model) {
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onProgress(this, i, model);
        PublishModel publishModel = lastPublishModel;
        String creationId = null;
        if (publishModel != null) {
            creationId = publishModel.getCreationId();
        }
        if (!Intrinsics.areEqual(creationId, model.getCreationId())) {
            lastPublishModel = model;
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != 0 && (topActivity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) topActivity) != null) {
                PublishStartTrigger publishStartTrigger = PublishStartTrigger.LIZ;
                publishStartTrigger.getClass();
                PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{C0LNW.LIZ(publishStartTrigger)}, new ALambdaS849S0100000_18(model, 17));
                PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, topActivity, lifecycleOwner), publishStartTrigger);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
