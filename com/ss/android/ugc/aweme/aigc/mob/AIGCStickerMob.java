package com.ss.android.ugc.aweme.aigc.mob;

import X.C21561819Jt;
import X.C2268221DjV;
import X.C2313031FZa;
import X.InterfaceC21600519Yq;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.sticker.AsyncAIEffectUtils;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S2101100_9;
import kotlin.jvm.internal.ALambdaS20S2000000_6;
import kotlin.jvm.internal.ALambdaS3S2110100_50;
import kotlin.jvm.internal.ALambdaS49S0200100_44;
import kotlin.jvm.internal.ALambdaS67S0210000_44;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS99S1000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public final class AIGCStickerMob implements InterfaceC21600519Yq {
    @Override // X.InterfaceC21600519Yq
    public final void LIZLLL(AwemeDraft awemeDraft) {
        AIGCStickerModel aigcStickerModel;
        AwemeDraftModel awemeDraftModelLJJIJ = awemeDraft.LJJIJ();
        if (awemeDraftModelLJJIJ != null && (aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel()) != null) {
            CreativeMonitorExperiment.LJII("show_aigc_generate_feed_card", new ALambdaS893S0100000_9(aigcStickerModel, 74));
        }
    }

    @Override // X.InterfaceC21600519Yq
    public final void LJI(String actionType) {
        String strLJ;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("chat_type", "ai_generate_success");
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).logInnerPush(new InnerPushMobParams(actionType, linkedHashMap, ""), null);
        if (!TextUtils.equals(actionType, "show") || (strLJ = C2313031FZa.LJ()) == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_inner_push", new ALambdaS99S1000000_50(strLJ, 5));
    }

    @Override // X.InterfaceC21600519Yq
    public final void LJFF(String actionType, String str) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        CreativeMonitorExperiment.LJII("click_aigc_generate_feed_card", new ALambdaS20S2000000_6(actionType, str, 1));
    }

    @Override // X.InterfaceC21600519Yq
    public final void LIZ(int i, String errorMsg) {
        AIGCStickerModel aigcStickerModel;
        long jLongValue;
        Long createdTime;
        AwemeDraftModel awemeDraftModelLJJIJ;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        String strLJ = C2313031FZa.LJ();
        if (strLJ == null) {
            return;
        }
        C2268221DjV.LIZ().LJJIIZ();
        AwemeDraft awemeDraftQueryDraft = DraftServiceOld.LIZ.queryDraft(C2313031FZa.LIZIZ(strLJ));
        if (awemeDraftQueryDraft != null && (awemeDraftModelLJJIJ = awemeDraftQueryDraft.LJJIJ()) != null) {
            aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel();
        } else {
            aigcStickerModel = null;
        }
        if (aigcStickerModel != null && (createdTime = aigcStickerModel.getCreatedTime()) != null) {
            jLongValue = createdTime.longValue();
        } else {
            jLongValue = 0;
        }
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_receive_massage", new ALambdaS1S2101100_9((System.currentTimeMillis() - jLongValue) / 1000, aigcStickerModel, strLJ, i, errorMsg, 0));
    }

    @Override // X.InterfaceC21600519Yq
    public final void LIZJ(boolean z, Integer num, AIGCStickerModel aIGCStickerModel) {
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_query_task", new ALambdaS67S0210000_44(z, num, aIGCStickerModel, 1));
    }

    @Override // X.InterfaceC21600519Yq
    public final void LJIIIIZZ(C21561819Jt data, AIGCStickerModel aIGCStickerModel, long j) {
        long jLongValue;
        Long createdTime;
        Intrinsics.checkNotNullParameter(data, "data");
        if (aIGCStickerModel != null && (createdTime = aIGCStickerModel.getCreatedTime()) != null) {
            jLongValue = createdTime.longValue();
        } else {
            jLongValue = 0;
        }
        long j2 = (j - jLongValue) / 1000;
        CreativeMonitorExperiment.LJII("aigc_camera_composite_response", new ALambdaS49S0200100_44(data, aIGCStickerModel, j2, 0));
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_receive_massage", new ALambdaS49S0200100_44(data, aIGCStickerModel, j2, 1));
    }

    @Override // X.InterfaceC21600519Yq
    public final void LIZIZ(final String str, final String str2, final int i, Long l) {
        final Ref.LongRef longRef = new Ref.LongRef();
        if (l != null) {
            longRef.element = l.longValue();
        } else {
            AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
        }
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_photo_upload", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AIGCStickerMob$monitorUploadTask$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status_code", i);
                creativeMobEvent.appendParam("duration", longRef.element);
                String str3 = str2;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                creativeMobEvent.appendParam("task_id", str3);
                String str5 = str;
                if (str5 != null) {
                    str4 = str5;
                }
                creativeMobEvent.appendParam("sticker_id", str4);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC21600519Yq
    public final void LJ(final AIGCStickerModel aIGCStickerModel, final long j, final boolean z, final String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_build_draft", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AIGCStickerMob$monitorDraftStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                long jLongValue;
                String stickerId;
                String taskId;
                int iIntValue;
                String errorMsg;
                Integer errorCode;
                Long createdTime;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                AIGCStickerModel aIGCStickerModel2 = aIGCStickerModel;
                if (aIGCStickerModel2 != null && (createdTime = aIGCStickerModel2.getCreatedTime()) != null) {
                    jLongValue = createdTime.longValue();
                } else {
                    jLongValue = 0;
                }
                long j2 = 1000;
                long jCurrentTimeMillis = (System.currentTimeMillis() - jLongValue) / j2;
                long jCurrentTimeMillis2 = (System.currentTimeMillis() - j) / j2;
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                creativeMobEvent.appendParam("total_duration", jCurrentTimeMillis);
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis2);
                creativeMobEvent.appendParam("type", type);
                AIGCStickerModel aIGCStickerModel3 = aIGCStickerModel;
                String str = "";
                if (aIGCStickerModel3 == null || (stickerId = aIGCStickerModel3.getStickerId()) == null) {
                    stickerId = "";
                }
                creativeMobEvent.appendParam("sticker_id", stickerId);
                AIGCStickerModel aIGCStickerModel4 = aIGCStickerModel;
                if (aIGCStickerModel4 == null || (taskId = aIGCStickerModel4.getTaskId()) == null) {
                    taskId = "";
                }
                creativeMobEvent.appendParam("task_id", taskId);
                AIGCStickerModel aIGCStickerModel5 = aIGCStickerModel;
                if (aIGCStickerModel5 != null && (errorCode = aIGCStickerModel5.getErrorCode()) != null) {
                    iIntValue = errorCode.intValue();
                } else {
                    iIntValue = -1;
                }
                creativeMobEvent.appendParam("errorCode", iIntValue);
                AIGCStickerModel aIGCStickerModel6 = aIGCStickerModel;
                if (aIGCStickerModel6 != null && (errorMsg = aIGCStickerModel6.getErrorMsg()) != null) {
                    str = errorMsg;
                }
                creativeMobEvent.appendParam("errorMsg", str);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC21600519Yq
    public final void LJII(String taskId, long j, boolean z, Integer num, String str) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_file_download", new ALambdaS3S2110100_50(taskId, j, z, num, str, 0));
    }
}
