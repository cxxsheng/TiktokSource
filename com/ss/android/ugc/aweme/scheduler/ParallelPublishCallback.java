package com.ss.android.ugc.aweme.scheduler;

import X.C0TTE;
import X.C502410JgK;
import X.C520050KKy;
import X.C526550KeA;
import X.C545560LLb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ParallelPublishCallback implements PublishCallback {
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "ParallelPublishCallback";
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
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParallelPublishCallback onFinish cid:");
        sb.append(model.getCreationId());
        sb.append(' ');
        sb.append(result);
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        boolean z = result instanceof C520050KKy;
        if (z) {
            String creationId = model.getEditModel().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = "";
            }
            if (AutoRetryController.LJ(creationId)) {
                return;
            }
        }
        if (((result instanceof C502410JgK) || z) && C0TTE.LIZ.LIZJ() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ParallelPublishCallback onFinish  success publishTask ");
            sb2.append(result);
            c545560LLb.LJIIJ(StringBuilderCache.release(sb2));
            PublishScheduler.startCacheTask(false);
        } else {
            C526550KeA.LIZIZ.LIZ().LIZ.LIZIZ();
        }
        C526550KeA.LIZIZ.LIZ().LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
