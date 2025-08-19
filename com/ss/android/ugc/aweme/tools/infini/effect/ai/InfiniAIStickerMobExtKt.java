package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueServiceKt;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingConfig;
import com.ss.android.ugc.aweme.setting.UnifyLoadingTimeConsumingModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S1122000_9;
import kotlin.jvm.internal.ALambdaS1S4000000_9;
import kotlin.jvm.internal.ALambdaS21S2000000_9;
import kotlin.jvm.internal.ALambdaS2S3000000_9;
import kotlin.jvm.internal.ALambdaS3S1111000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes2.dex */
public final class InfiniAIStickerMobExtKt {
    public static final void LJII(String cancelType, String str) {
        Intrinsics.checkNotNullParameter(cancelType, "cancelType");
        CreativeMonitorExperiment.LJII("cancel_ai_create_restart_click", new ALambdaS21S2000000_9(cancelType, str, 13));
    }

    public static final int LIZ(Integer num, UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay) {
        Object value;
        Map<String, UnifyLoadingTimeConsumingModel> getConfig = SupportUnifyAIGCEditLoadingConfig.INSTANCE.getGetConfig();
        if (unifyAIGCLoadingSceneDisplay == null || (value = unifyAIGCLoadingSceneDisplay.getValue()) == null) {
            value = UnifyAIGCLoadingSceneDisplay.PROP;
        }
        UnifyLoadingTimeConsumingModel unifyLoadingTimeConsumingModel = getConfig.get(value);
        if (unifyLoadingTimeConsumingModel == null) {
            unifyLoadingTimeConsumingModel = new UnifyLoadingTimeConsumingModel(30000L, 30000L, 60000L, null, null, false);
        }
        if (num == null) {
            return -1;
        }
        if (RangesKt___RangesKt.longRangeContains((ClosedRange<Long>) new LongRange(0L, unifyLoadingTimeConsumingModel.getLowConsuming()), num.intValue())) {
            return 1;
        }
        if (RangesKt___RangesKt.longRangeContains((ClosedRange<Long>) RangesKt___RangesKt.until(unifyLoadingTimeConsumingModel.getLowConsuming(), unifyLoadingTimeConsumingModel.getHighConsuming()), num.intValue())) {
            return 2;
        }
        return 3;
    }

    public static final void LJIILIIL(String str, String loraAiUgcType, String str2) {
        Intrinsics.checkNotNullParameter(loraAiUgcType, "loraAiUgcType");
        CreativeMonitorExperiment.LJII("show_ai_livephoto_loading", new ALambdaS2S3000000_9(str, loraAiUgcType, str2, 4));
    }

    public static void LJIIJJI(CreationData creationData, String str, int i) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        if ((i & 1) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniEditEffectData editPageEffectData = ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData())).getEditPageEffectData();
        if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            CreativeMonitorExperiment.LJII("create_aigc_child_effect_success", new ALambdaS91S1200000_9(creationData, editPageSlideEffectMobModel, str, 42));
        }
    }

    public static final void LJIIIIZZ(String str, String str2, String str3, String str4) {
        CreativeMonitorExperiment.LJII("click_ai_livephoto_cancel", new ALambdaS1S4000000_9(str, str2, str3, str4, 4));
    }

    public static final void LJIIIZ(final String str, final String str2, final String str3, final boolean z) {
        CreativeMonitorExperiment.LJII("click_livephoto_entrance", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt$mobClickAILivePhotoEntrance$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", str);
                creativeMobEvent.appendParam("enter_from", str2);
                creativeMobEvent.appendParam("is_ai_generate", z ? 1 : 0);
                creativeMobEvent.appendParam("prop_id", str3);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJIIL(String str, String str2, String str3, String str4) {
        CreativeMonitorExperiment.LJII("enter_aigc_created_edit_page", new ALambdaS1S4000000_9(str4, str3, str2, str, 6));
    }

    public static final void LIZLLL(CreationData creationData, int i, boolean z, String str) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        CreativeMonitorExperiment.LJII("aigc_prop_show", new ALambdaS3S1111000_9(creationData, str, i, z, 0));
    }

    public static final void LJIIJ(String str, String loraAiUgcType, String warningType, String str2) {
        Intrinsics.checkNotNullParameter(loraAiUgcType, "loraAiUgcType");
        Intrinsics.checkNotNullParameter(warningType, "warningType");
        CreativeMonitorExperiment.LJII("click_ai_livephoto_warning", new ALambdaS1S4000000_9(str, loraAiUgcType, warningType, str2, 5));
    }

    public static final void LJIILJJIL(String str, String loraAiUgcType, String warningType, String str2) {
        Intrinsics.checkNotNullParameter(loraAiUgcType, "loraAiUgcType");
        Intrinsics.checkNotNullParameter(warningType, "warningType");
        CreativeMonitorExperiment.LJII("show_ai_livephoto_warning", new ALambdaS1S4000000_9(str, loraAiUgcType, warningType, str2, 7));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIILL(final String str, final int i, final String str2, final long j) {
        final boolean z = true;
        final Integer num = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_generate_success", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt$monitorTaskStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                creativeMobEvent.appendParam("total_duration", jCurrentTimeMillis);
                creativeMobEvent.appendParam("ai_type", IAICreationQueueServiceKt.getAITypeScene(Integer.valueOf(i)));
                String str3 = str2;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                creativeMobEvent.appendParam("sticker_id", str3);
                creativeMobEvent.appendParam("action_type", 3);
                String str5 = str;
                if (str5 != null) {
                    str4 = str5;
                }
                creativeMobEvent.appendParam("task_id", str4);
                Integer num2 = num;
                if (num2 != null) {
                    creativeMobEvent.appendParam("error_code", num2.intValue());
                }
                String str6 = objArr;
                if (str6 != null) {
                    creativeMobEvent.appendParam("error_msg", str6);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZIZ(CreationData creationData, int i, int i2, String str, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        CreativeMonitorExperiment.LJII("aigc_prop_click", new ALambdaS0S1122000_9(creationData, str, i, true, z, i2, 0));
    }

    public static final void LJ(final CreationData creationData, final String str, final int i, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        CreativeMonitorExperiment.LJII("aigc_prop_try", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt$mobAICreationPropTry$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String effectListString;
                Object obj;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                InfiniEditEffectData editPageEffectData = ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData())).getEditPageEffectData();
                EditPageSlideEffectMobModel editPageSlideEffectMobModel = null;
                if (editPageEffectData != null) {
                    editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel();
                }
                Pair[] pairArr = new Pair[6];
                String shootWay = creationData.getEditReportModel().getShootWay();
                String str2 = "";
                if (shootWay == null) {
                    shootWay = "";
                }
                pairArr[0] = TuplesKt.to("shoot_way", shootWay);
                pairArr[1] = TuplesKt.to("enter_from", "video_edit_page");
                String str3 = str;
                if (str3 != null && str3.length() != 0) {
                    str2 = str3;
                } else if (editPageSlideEffectMobModel != null && (effectListString = editPageSlideEffectMobModel.getEffectListString()) != null) {
                    str2 = effectListString;
                }
                pairArr[2] = TuplesKt.to("prop_id", str2);
                pairArr[3] = TuplesKt.to("impr_position", String.valueOf(i));
                boolean z3 = z2;
                String str4 = ProfileManager.VERSION;
                if (!z3) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                pairArr[4] = TuplesKt.to("is_user_tray", obj);
                if (!z) {
                    str4 = "0";
                }
                pairArr[5] = TuplesKt.to("is_multi_style", str4);
                creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJFF(final int i, final long j, final String str, final Integer num, final String str2, final boolean z) {
        CreativeMonitorExperiment.LJII("ai_creation_request_customized_id", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt$mobAICreationRequestCustomizedId$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str3;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", i);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("effect_id", str);
                creativeMobEvent.appendParam("error_code", num);
                creativeMobEvent.appendParam("customized_id", str2);
                if (z) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                creativeMobEvent.appendParam("is_multi_style", str3);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJI(final Integer num, final String filePath, final Integer num2, final String creationId, final String str, final String str2, final String str3) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        CreativeMonitorExperiment.LJII("delete_aigc_file", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt$mobAIGCFileDelete$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("file_path", filePath);
                creativeMobEvent.appendParam("creation_id", creationId);
                creativeMobEvent.appendParam("task_id", str);
                creativeMobEvent.appendParam("effect_id", str2);
                creativeMobEvent.appendParam("task_status", num);
                creativeMobEvent.appendParam("aigc_type", num2);
                creativeMobEvent.appendParam("stack", str3);
                return Unit.INSTANCE;
            }
        });
        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filePath: ");
        sb.append(filePath);
        sb.append(", creationId: ");
        sb.append(creationId);
        sb.append(", taskId: ");
        sb.append(str);
        sb.append(", effectId: ");
        sb.append(str2);
        sb.append(", taskStatus: ");
        sb.append(num);
        sb.append(", aigcType: ");
        sb.append(num2);
        sb.append(", stack: ");
        sb.append(str3);
        ToolsLogUtil.i(aigcCore, "mobAIGCFileDelete", StringBuilderCache.release(sb));
    }

    public static final void LIZJ(final int i, final long j, final String str, final int i2, final int i3, final String str2, final String str3, final boolean z) {
        CreativeMonitorExperiment.LJII("ai_creation_prop_result", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt$mobAICreationPropResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str4;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", i);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("effect_id", str);
                creativeMobEvent.appendParam("count", i2);
                creativeMobEvent.appendParam("index", i3);
                String str5 = str2;
                if (str5 != null) {
                    creativeMobEvent.appendParam("ai_type", str5);
                }
                String str6 = str3;
                if (str6 != null) {
                    creativeMobEvent.appendParam("ai_suite_type", str6);
                }
                if (z) {
                    str4 = ProfileManager.VERSION;
                } else {
                    str4 = "0";
                }
                creativeMobEvent.appendParam("is_multi_style", str4);
                return Unit.INSTANCE;
            }
        });
    }
}
