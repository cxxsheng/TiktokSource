package com.ss.android.ugc.aweme.shortvideo.util;

import X.C0RQW;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.prop.RecordFrameStageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordFrameStageUtils {
    public static String LIZ;

    public static void LIZ(ShortVideoContext shortVideoContext, String str, Effect effect) {
        RecordFrameStageModel recordFrameStageModel;
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_effect_record_first_frame", AFLambdaS371S0000000_16.get$arr$(336));
        if (shortVideoContext == null || effect == null) {
            return;
        }
        String effect_id = effect.getEffect_id();
        String original_effect_id = effect.getOriginal_effect_id();
        C0RQW c0rqw = C0RQW.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[markApplyPropTime] id: ");
        sb.append(str);
        sb.append(", effect_id: ");
        sb.append(effect_id);
        sb.append(", effect_origin_id: ");
        sb.append(original_effect_id);
        sb.append(", targetEffectId: ");
        sb.append(LIZ);
        ToolsLogUtil.d(c0rqw, StringBuilderCache.release(sb));
        if (((str != null && Intrinsics.areEqual(str, LIZ)) || ((effect_id.length() > 0 && Intrinsics.areEqual(effect_id, LIZ)) || (original_effect_id != null && original_effect_id.length() != 0 && Intrinsics.areEqual(original_effect_id, LIZ)))) && (recordFrameStageModel = shortVideoContext.getEditReportModel().getRecordFrameStageModel()) != null) {
            recordFrameStageModel.setApplyPropTime(System.currentTimeMillis());
        }
    }
}
