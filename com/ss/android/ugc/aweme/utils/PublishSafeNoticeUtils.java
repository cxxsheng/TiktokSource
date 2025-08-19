package com.ss.android.ugc.aweme.utils;

import X.C0GHI;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.ugc.aweme.creative.PublishSafeModel;
import java.util.HashSet;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishSafeNoticeUtils {
    public static final HashSet<Integer> LIZ = SetsKt__SetsKt.hashSetOf(2, 1);

    public static boolean LIZIZ(PublishModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!LIZ.contains(Integer.valueOf(model.getPrePublishType()))) {
            CreativeMonitorExperiment.LJII("publish_safe_start_pre_publish_status", new ALambdaS902S0100000_18(model, 920));
            ToolsLogUtil.e(C0GHI.LIZIZ, new Throwable("【异常】普通发布类型进入预发布链路！"));
            if (((Boolean) SafeForceCloseAllPrePublishSwitch.LIZ.getValue()).booleanValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean LIZLLL(PublishSafeModel publishSafeModel) {
        Intrinsics.checkNotNullParameter(publishSafeModel, "publishSafeModel");
        if ((publishSafeModel.getEnterEditPageTime() != null || publishSafeModel.getEnterPublishPageTime() != null) && publishSafeModel.getClickStoryPublishBtnTime() == null && publishSafeModel.getClickPublishBtnTime() == null) {
            return true;
        }
        return false;
    }

    public static void LIZ(PublishModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (LIZ.contains(Integer.valueOf(model.getPrePublishType()))) {
            PublishSafeModel publishSafeModel = model.getEditModel().getPublishSafeModel();
            Intrinsics.checkNotNullExpressionValue(publishSafeModel, "getPublishSafeModel(...)");
            if (LIZLLL(publishSafeModel)) {
                CreativeMonitorExperiment.LJII("publish_safe_create_aweme_finish_status", new ALambdaS902S0100000_18(model, 919));
                ToolsLogUtil.e(C0GHI.LIZIZ, new Throwable("【异常】预发布任务未点击发布按钮，但开始投稿！（如果你明确点过发布按钮，可以忽略）"));
            }
        }
    }

    public static void LIZJ(PublishModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (LIZ.contains(Integer.valueOf(model.getPrePublishType()))) {
            PublishSafeModel publishSafeModel = model.getEditModel().getPublishSafeModel();
            Intrinsics.checkNotNullExpressionValue(publishSafeModel, "getPublishSafeModel(...)");
            if (LIZLLL(publishSafeModel) && !model.isSkipEnc()) {
                CreativeMonitorExperiment.LJII("publish_safe_upload_finish_status", new ALambdaS902S0100000_18(model, 921));
                ToolsLogUtil.e(C0GHI.LIZIZ, new Throwable("【异常】预发布任务未点击发布按钮，但上传完成！（如果你明确点过发布按钮，可以忽略）"));
            }
        }
    }
}
