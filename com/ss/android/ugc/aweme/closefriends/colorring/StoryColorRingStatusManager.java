package com.ss.android.ugc.aweme.closefriends.colorring;

import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import kotlin.Deprecated;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class StoryColorRingStatusManager extends BaseColorRingStatusManager {
    public static final StoryColorRingStatusManager LJ = new StoryColorRingStatusManager();

    public StoryColorRingStatusManager() {
        new StoryPublishCallback();
    }

    /* loaded from: classes38.dex */
    public final class StoryPublishCallback implements PublishCallback {
        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public String getTag() {
            return "story_skylight";
        }

        public StoryPublishCallback() {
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
            if (!(result instanceof C502410JgK) && !(result instanceof C519560KJb)) {
                if (result instanceof C520050KKy) {
                    String publishPreviewAid = model.getPublishPreviewAid();
                    if (publishPreviewAid == null) {
                        return;
                    }
                    StoryColorRingStatusManager.this.LIZJ.LIZ(publishPreviewAid);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("trigger invokeListeners as observePublishFail return hashCode = ");
                    sb.append(hashCode());
                    sb.append(", fakeId = ");
                    sb.append(publishPreviewAid);
                    ALog.i("StoryColorRingStatusManager", StringBuilderCache.release(sb));
                    StoryColorRingStatusManager.this.LJ();
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        @Deprecated(message = "请使用onStageUpdateV2")
        public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
            PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
        }
    }
}
