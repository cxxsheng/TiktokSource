package com.ss.android.ugc.aweme.mate.guide.story_permission;

import X.C11BA;
import X.C19391510n0;
import X.C502410JgK;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class StoryUnMateObservePublishCallback implements PublishCallback {
    public static final C19391510n0 Companion = new Object() { // from class: X.10n0
    };

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "StoryUnMateObservePublishCallback";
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
        QuickStoryModel quickStoryModel = model.getEditModel().getQuickStoryModel();
        if (quickStoryModel != null && Intrinsics.areEqual(quickStoryModel.is24Story(), Boolean.TRUE)) {
            if (result instanceof C502410JgK) {
                SocialLog.LIZ.LIZLLL("StoryUnMateObservePublishCallback", "publish success");
                C11BA.LIZ().storeBoolean("is_publish_story", true);
                return;
            }
            SocialLog socialLog = SocialLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not success event: ");
            sb.append(result);
            socialLog.LIZLLL("StoryUnMateObservePublishCallback", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
