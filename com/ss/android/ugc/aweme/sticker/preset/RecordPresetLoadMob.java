package com.ss.android.ugc.aweme.sticker.preset;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S5100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordPresetLoadMob {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZIZ(String str, String str2, String str3, String str4, String str5, ReuseMobParamModel reuseMobParamModel) {
        if (reuseMobParamModel != null && !reuseMobParamModel.isPresetResourceSuccess()) {
            return;
        }
        CreativeMonitorExperiment.LJII("tool_performance_record_reuse_api", new ALambdaS0S5100000_16(str, str3, str2, str4, str5, reuseMobParamModel, 0));
    }

    public static void LIZ(final ShortVideoContext shortVideoContext, final long j, final String tryPropId, final String defaultPropId, final boolean z, final ExceptionResult exceptionResult, final String failReason, final List list) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(tryPropId, "tryPropId");
        Intrinsics.checkNotNullParameter(defaultPropId, "defaultPropId");
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        if (exceptionResult != null && 77642 == exceptionResult.getErrorCode()) {
            return;
        }
        CreativeMonitorExperiment.LJII("tool_performance_api", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.preset.RecordPresetLoadMob$mobFetchStickerError$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int errorCode;
                String msg;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("api_type", "effect_post_download");
                creativeMobEvent.appendParam("creation_id", shortVideoContext.F);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("status", 1);
                creativeMobEvent.appendParam("enter_from", "enter_video_shoot_page");
                creativeMobEvent.appendParam("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("try_prop_id", tryPropId);
                creativeMobEvent.appendParam("default_prop_id", defaultPropId);
                creativeMobEvent.appendParam("is_default_prop_error", z ? 1 : 0);
                creativeMobEvent.appendParam("error_domain", EffectPlatformFactory.LIZ().getHosts().get(0));
                ExceptionResult exceptionResult2 = exceptionResult;
                if (exceptionResult2 != null) {
                    errorCode = exceptionResult2.getErrorCode();
                } else {
                    errorCode = 10080824;
                }
                creativeMobEvent.appendParam("error_code", errorCode);
                ExceptionResult exceptionResult3 = exceptionResult;
                if (exceptionResult3 == null || (msg = exceptionResult3.getMsg()) == null) {
                    msg = "default error msg";
                }
                creativeMobEvent.appendParam("error_msg", msg);
                creativeMobEvent.appendParam("failed_reason", failReason);
                List<String> list2 = list;
                if (list2 != null) {
                    creativeMobEvent.appendParam("fetch_prop_ids_origin", CollectionsKt___CollectionsKt.joinToString$default(list2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    creativeMobEvent.appendParam("fetch_list_size", list2.size());
                }
                return Unit.INSTANCE;
            }
        });
    }
}
