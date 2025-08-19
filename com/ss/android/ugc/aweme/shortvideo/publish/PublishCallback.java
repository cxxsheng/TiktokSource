package com.ss.android.ugc.aweme.shortvideo.publish;

import X.C0GHI;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public interface PublishCallback extends Serializable {
    String getTag();

    void onFinish(EndResult endResult, PublishModel publishModel);

    void onNoClickProgress(int i, PublishModel publishModel);

    void onProgress(int i, PublishModel publishModel);

    @Deprecated(message = "请使用onStageUpdateV2")
    void onStageUpdate(String str, State state, PublishModel publishModel, Object obj);

    void onStageUpdateV2(String str, float f);

    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static void onNoClickProgress(PublishCallback publishCallback, int i, PublishModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
        }

        public static void onProgress(PublishCallback publishCallback, int i, PublishModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
        }

        @Deprecated(message = "请使用onStageUpdateV2")
        public static void onStageUpdate(PublishCallback publishCallback, String stage, State state, PublishModel model, Object obj) {
            Intrinsics.checkNotNullParameter(stage, "stage");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(model, "model");
        }

        public static void onStageUpdateV2(PublishCallback publishCallback, String currentStage, float f) {
            Intrinsics.checkNotNullParameter(currentStage, "currentStage");
        }

        public static void onFinish(PublishCallback publishCallback, EndResult result, PublishModel model) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(model, "model");
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PublishCallback onFinish cid:");
            sb.append(model.getCreationId());
            ToolsLogUtil.i(c0ghi, StringBuilderCache.release(sb));
        }
    }
}
