package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import com.ss.android.ugc.aweme.aicreation.IAICreationQueueServiceKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS39S0210000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationQueueStateHandlerKt {
    public static final void LIZ(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            CreativeMonitorExperiment.LJII("save_draft", new ALambdaS39S0210000_9(creationData, editPageSlideEffectMobModel, StringExtKt.isNotNullOrEmpty(editPageSlideEffectMobModel.getFromPropId()), 11));
        }
    }

    public static final void LJII(final int i, final Boolean bool, final String str) {
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_photo_upload", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueStateHandlerKt$monitorUploadTaskStart$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status_code", -1);
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                creativeMobEvent.appendParam("sticker_id", str2);
                creativeMobEvent.appendParam("ai_type", i);
                Boolean bool2 = bool;
                if (bool2 != null) {
                    creativeMobEvent.appendParam("is_create_role", bool2.booleanValue() ? 1 : 0);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJFF(final boolean z, final Long l, final String str, final String str2, final int i, final Integer num, final String str3, final Boolean bool) {
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_photo_upload", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueStateHandlerKt$monitorUploadTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                Long l2 = l;
                if (l2 != null) {
                    l2.longValue();
                    creativeMobEvent.appendParam("duration", System.currentTimeMillis() - l2.longValue());
                }
                String str4 = str2;
                String str5 = "";
                if (str4 == null) {
                    str4 = "";
                }
                creativeMobEvent.appendParam("sticker_id", str4);
                String str6 = str;
                if (str6 != null) {
                    str5 = str6;
                }
                creativeMobEvent.appendParam("task_id", str5);
                creativeMobEvent.appendParam("ai_type", i);
                Integer num2 = num;
                if (num2 != null) {
                    creativeMobEvent.appendParam("error_code", num2.intValue());
                }
                String str7 = str3;
                if (str7 != null) {
                    creativeMobEvent.appendParam("error_msg", str7);
                }
                Boolean bool2 = bool;
                if (bool2 != null) {
                    creativeMobEvent.appendParam("is_create_role", bool2.booleanValue() ? 1 : 0);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZIZ(CreationData creationData, final boolean z, final String str, final int i, final String str2, final long j, final Integer num, final Integer num2, final String str3, final String str4) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_build_draft", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueStateHandlerKt$monitorDraftStatus$1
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
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                creativeMobEvent.appendParam("sticker_id", str2);
                creativeMobEvent.appendParam("task_id", str);
                creativeMobEvent.appendParam("draft_type", 1);
                creativeMobEvent.appendParam("ai_type", i);
                creativeMobEvent.appendParam("type", IAICreationQueueServiceKt.getTypeScene(num));
                creativeMobEvent.appendParam("content_source", str4);
                Integer num3 = num2;
                if (num3 != null) {
                    creativeMobEvent.appendParam("error_code", num3.intValue());
                }
                String str5 = str3;
                if (str5 != null) {
                    creativeMobEvent.appendParam("error_msg", str5);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZLLL(final long j, final boolean z, final String str, final String str2, final int i, final Integer num, final String str3, final int i2, final Integer num2, final String str4) {
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_build_draft", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueStateHandlerKt$monitorUpdateDraftStatus$1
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
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                creativeMobEvent.appendParam("sticker_id", str2);
                creativeMobEvent.appendParam("task_id", str);
                creativeMobEvent.appendParam("draft_type", 2);
                creativeMobEvent.appendParam("ai_type", i);
                creativeMobEvent.appendParam("type", IAICreationQueueServiceKt.getTypeScene(num));
                creativeMobEvent.appendParam("content_source", str4);
                creativeMobEvent.appendParam("task_status", i2);
                Integer num3 = num2;
                if (num3 != null) {
                    creativeMobEvent.appendParam("error_code", num3.intValue());
                }
                String str5 = str3;
                if (str5 != null) {
                    creativeMobEvent.appendParam("error_msg", str5);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
