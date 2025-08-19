package com.ss.android.ugc.aweme.topic.search.shoot;

import X.C1074800dxz;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import java.lang.ref.Reference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishCallbackDelegate implements PublishCallback {
    public final Reference<PublishCallback> ref;

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        PublishCallback publishCallback;
        String tag;
        Reference<PublishCallback> reference = this.ref;
        if (reference == null || (publishCallback = reference.get()) == null || (tag = publishCallback.getTag()) == null) {
            return "PublishCallbackDelegate";
        }
        return tag;
    }

    public PublishCallbackDelegate(PublishCallback publishCallback) {
        Reference<PublishCallback> referenceLIZLLL;
        if (publishCallback != null) {
            referenceLIZLLL = C1074800dxz.LIZLLL(publishCallback);
        } else {
            referenceLIZLLL = null;
        }
        this.ref = referenceLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) {
        PublishCallback publishCallback;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        Reference<PublishCallback> reference = this.ref;
        if (reference != null && (publishCallback = reference.get()) != null) {
            publishCallback.onFinish(result, model);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel model) {
        PublishCallback publishCallback;
        Intrinsics.checkNotNullParameter(model, "model");
        Reference<PublishCallback> reference = this.ref;
        if (reference != null && (publishCallback = reference.get()) != null) {
            publishCallback.onNoClickProgress(i, model);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel model) {
        PublishCallback publishCallback;
        Intrinsics.checkNotNullParameter(model, "model");
        Reference<PublishCallback> reference = this.ref;
        if (reference != null && (publishCallback = reference.get()) != null) {
            publishCallback.onProgress(i, model);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String currentStage, float f) {
        PublishCallback publishCallback;
        Intrinsics.checkNotNullParameter(currentStage, "currentStage");
        Reference<PublishCallback> reference = this.ref;
        if (reference != null && (publishCallback = reference.get()) != null) {
            publishCallback.onStageUpdateV2(currentStage, f);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
        PublishCallback publishCallback;
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(model, "model");
        Reference<PublishCallback> reference = this.ref;
        if (reference != null && (publishCallback = reference.get()) != null) {
            publishCallback.onStageUpdate(stage, state, model, obj);
        }
    }
}
