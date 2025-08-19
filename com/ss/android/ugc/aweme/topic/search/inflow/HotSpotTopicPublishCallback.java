package com.ss.android.ugc.aweme.topic.search.inflow;

import X.C18DL;
import X.C18DT;
import X.C502410JgK;
import X.C779800Ubf;
import X.C781250Ue0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class HotSpotTopicPublishCallback implements PublishCallback {
    public final boolean enableOpt2;

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "HotSpotPublishCallback";
    }

    public HotSpotTopicPublishCallback(boolean z) {
        this.enableOpt2 = z;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.enableOpt2) {
            EventBusWrapper.post(new C779800Ubf(i, model));
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String currentStage, float f) {
        Intrinsics.checkNotNullParameter(currentStage, "currentStage");
        if (this.enableOpt2) {
            EventBusWrapper.post(new C18DL(currentStage, f));
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            if (this.enableOpt2) {
                EventBusWrapper.post(new C781250Ue0(result, model));
            }
            if (result instanceof C502410JgK) {
                CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
                if (createBaseAwemeResponse instanceof CreateAwemeResponse) {
                    Objects.toString(((CreateAwemeResponse) createBaseAwemeResponse).aweme);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.top6.sea.inf6.HotSpotTopicPublishCallback", "ofin1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.enableOpt2) {
            EventBusWrapper.post(new C18DT(stage, state, model, obj));
        }
    }
}
