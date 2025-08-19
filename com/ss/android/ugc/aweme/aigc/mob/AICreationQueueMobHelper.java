package com.ss.android.ugc.aweme.aigc.mob;

import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueServiceKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AICreationQueueMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJIIJ(final List list, final boolean z) {
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_persistant_task_info", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper$monitorTaskInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                List<AICreationTaskInfo> list2 = list;
                if (list2 != null) {
                    String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.toList(list2), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (AICreationQueueMobHelper$monitorTaskInfo$1$1$taskIds$1) new Function1<AICreationTaskInfo, CharSequence>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper$monitorTaskInfo$1$1$taskIds$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ CharSequence invoke(AICreationTaskInfo aICreationTaskInfo) {
                            AICreationTaskInfo it = aICreationTaskInfo;
                            Intrinsics.checkNotNullParameter(it, "it");
                            return it.getTaskId();
                        }
                    }, 30, null);
                    String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.toList(list2), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (AICreationQueueMobHelper$monitorTaskInfo$1$1$taskStatusList$1) new Function1<AICreationTaskInfo, CharSequence>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper$monitorTaskInfo$1$1$taskStatusList$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ CharSequence invoke(AICreationTaskInfo aICreationTaskInfo) {
                            AICreationTaskInfo it = aICreationTaskInfo;
                            Intrinsics.checkNotNullParameter(it, "it");
                            return String.valueOf(it.getTaskStatus());
                        }
                    }, 30, null);
                    creativeMobEvent.appendParam("task_ids", strJoinToString$default);
                    creativeMobEvent.appendParam("task_status", strJoinToString$default2);
                    creativeMobEvent.appendParam("task_count", list2.size());
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(IAICreationQueueServiceKt.getAITypeScene(Integer.valueOf(((AICreationTaskInfo) it.next()).getAigcType()))));
                    }
                    creativeMobEvent.appendParam("ai_type", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJII(final String taskId, final int i) {
        final boolean z = true;
        final Integer num = null;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        final Object[] objArr = 0 == true ? 1 : 0;
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_notice_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper$monitorRoleNoticeClickStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                creativeMobEvent.appendParam("task_id", taskId);
                creativeMobEvent.appendParam("ai_type", 3);
                creativeMobEvent.appendParam("draft", 0);
                creativeMobEvent.appendParam("is_role", 1);
                creativeMobEvent.appendParam("role_status", i);
                Integer num2 = num;
                if (num2 != null) {
                    creativeMobEvent.appendParam("error_code", num2.intValue());
                }
                String str = objArr;
                if (str != null) {
                    creativeMobEvent.appendParam("error_msg", str);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIJJI(final AICreationTaskInfo taskInfo, final int i) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_generate_success", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper$monitorTaskStart$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                System.currentTimeMillis();
                taskInfo.getCreateTime();
                creativeMobEvent.appendParam("status_code", -1);
                creativeMobEvent.appendParam("ai_type", IAICreationQueueServiceKt.getAITypeScene(Integer.valueOf(taskInfo.getAigcType())));
                creativeMobEvent.appendParam("sticker_id", taskInfo.getEffectId());
                creativeMobEvent.appendParam("action_type", i);
                creativeMobEvent.appendParam("task_id", taskInfo.getTaskId());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIIIZZ(final AICreationTaskInfo taskInfo, final boolean z, final int i) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_inner_push", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper$monitorShowInnerPush$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                long jCurrentTimeMillis = System.currentTimeMillis() - taskInfo.getCreateTime();
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                creativeMobEvent.appendParam("total_duration", jCurrentTimeMillis);
                creativeMobEvent.appendParam("action_type", i);
                creativeMobEvent.appendParam("ai_type", IAICreationQueueServiceKt.getAITypeScene(Integer.valueOf(taskInfo.getAigcType())));
                creativeMobEvent.appendParam("sticker_id", taskInfo.getEffectId());
                creativeMobEvent.appendParam("task_id", taskInfo.getTaskId());
                creativeMobEvent.appendParam("draft_id", taskInfo.getDraftId());
                creativeMobEvent.appendParam("task_status", taskInfo.getTaskStatus());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(final int i, final int i2, final List aigcTypeList, final List propList) {
        Intrinsics.checkNotNullParameter(aigcTypeList, "aigcTypeList");
        Intrinsics.checkNotNullParameter(propList, "propList");
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_delete_task", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper$monitorDeleteTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("ai_type", CollectionsKt___CollectionsKt.joinToString$default(aigcTypeList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                creativeMobEvent.appendParam("ai_pending_count", i);
                creativeMobEvent.appendParam("ai_failed_count", i2);
                creativeMobEvent.appendParam("prop_list", CollectionsKt___CollectionsKt.joinToString$default(propList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIIZ(final boolean z, final String str, final Integer num, final long j, final Integer num2, final String str2) {
        CreativeMonitorExperiment.LJII("aweme_aigc_download_sticker", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper$monitorStickerDownload$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                creativeMobEvent.appendParam("prop_id", str);
                creativeMobEvent.appendParam("ai_type", num);
                creativeMobEvent.appendParam("duration", j);
                Integer num3 = num2;
                if (num3 != null) {
                    creativeMobEvent.appendParam("error_code", num3.intValue());
                }
                String str3 = str2;
                if (str3 != null) {
                    creativeMobEvent.appendParam("error_msg", str3);
                }
                creativeMobEvent.appendParam("is_sync_generated", "0");
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(final boolean z, long j, final List taskIds, final List aiTypes, final Integer num, final String str) {
        Intrinsics.checkNotNullParameter(taskIds, "taskIds");
        Intrinsics.checkNotNullParameter(aiTypes, "aiTypes");
        final long jCurrentTimeMillis = System.currentTimeMillis() - j;
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_cancel_task", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper$monitorCancelTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                creativeMobEvent.appendParam("ai_type", CollectionsKt___CollectionsKt.joinToString$default(aiTypes, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                creativeMobEvent.appendParam("task_ids", CollectionsKt___CollectionsKt.joinToString$default(taskIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                Integer num2 = num;
                if (num2 != null) {
                    creativeMobEvent.appendParam("error_code", num2.intValue());
                }
                String str2 = str;
                if (str2 != null) {
                    creativeMobEvent.appendParam("error_msg", str2);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIL(final AICreationTaskInfo taskInfo, final long j, final boolean z, final int i, final Integer num, final String str) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_generate_success", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper$monitorTaskStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                long jCurrentTimeMillis = System.currentTimeMillis() - taskInfo.getCreateTime();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis2);
                creativeMobEvent.appendParam("total_duration", jCurrentTimeMillis);
                creativeMobEvent.appendParam("ai_type", IAICreationQueueServiceKt.getAITypeScene(Integer.valueOf(taskInfo.getAigcType())));
                creativeMobEvent.appendParam("sticker_id", taskInfo.getEffectId());
                creativeMobEvent.appendParam("action_type", i);
                creativeMobEvent.appendParam("task_id", taskInfo.getTaskId());
                Integer num2 = num;
                if (num2 != null) {
                    creativeMobEvent.appendParam("error_code", num2.intValue());
                }
                String str2 = str;
                if (str2 != null) {
                    creativeMobEvent.appendParam("error_msg", str2);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJ(final boolean z, AICreationTaskInfo aICreationTaskInfo, Integer num, String str, long j, int i) {
        final boolean z2;
        final long j2 = j;
        final Integer num2 = num;
        final AICreationTaskInfo aICreationTaskInfo2 = aICreationTaskInfo;
        final String str2 = null;
        if ((i & 2) != 0) {
            aICreationTaskInfo2 = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) == 0) {
            str2 = str;
        }
        if ((i & 16) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 32) != 0) {
            j2 = 0;
        }
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_notice_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper$monitorNoticeClickStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                AICreationTaskInfo aICreationTaskInfo3 = aICreationTaskInfo2;
                if (aICreationTaskInfo3 != null) {
                    boolean z3 = z;
                    boolean z4 = z2;
                    long jCurrentTimeMillis = System.currentTimeMillis() - aICreationTaskInfo3.getCreateTime();
                    creativeMobEvent.appendParam("status_code", !z3 ? 1 : 0);
                    creativeMobEvent.appendParam("complete", aICreationTaskInfo3.getTaskStatus());
                    creativeMobEvent.appendParam("total_duration", jCurrentTimeMillis);
                    int aigcType = aICreationTaskInfo3.getAigcType();
                    if (z4) {
                        aigcType = IAICreationQueueServiceKt.getAITypeScene(Integer.valueOf(aigcType));
                    }
                    creativeMobEvent.appendParam("ai_type", aigcType);
                    creativeMobEvent.appendParam("sticker_id", aICreationTaskInfo3.getEffectId());
                    creativeMobEvent.appendParam("task_id", aICreationTaskInfo3.getTaskId());
                }
                creativeMobEvent.appendParam("draft", z2 ? 1 : 0);
                creativeMobEvent.appendParam("download_duration", j2);
                Integer num3 = num2;
                if (num3 != null) {
                    creativeMobEvent.appendParam("error_code", num3.intValue());
                }
                String str3 = str2;
                if (str3 != null) {
                    creativeMobEvent.appendParam("error_msg", str3);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJFF(final boolean z, final int i, long j, final int i2, final String taskAITypes, final Integer num, final String str) {
        Intrinsics.checkNotNullParameter(taskAITypes, "taskAITypes");
        final long jCurrentTimeMillis = System.currentTimeMillis() - j;
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_inner_query_task_list", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper$monitorQueryTaskStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                creativeMobEvent.appendParam("task_count", i);
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                creativeMobEvent.appendParam("action_type", i2);
                creativeMobEvent.appendParam("ai_type", taskAITypes);
                Integer num2 = num;
                if (num2 != null) {
                    creativeMobEvent.appendParam("error_code", num2.intValue());
                }
                String str2 = str;
                if (str2 != null) {
                    creativeMobEvent.appendParam("error_msg", str2);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZJ(final Long l, final long j, final boolean z, final String str, final String str2, final int i, final int i2, final int i3, final Integer num, final String str3) {
        CreativeMonitorExperiment.LJII("aweme_aigc_sticker_file_download", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper$monitorDownloadStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                long jCurrentTimeMillis;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                if (l == null) {
                    jCurrentTimeMillis = 0;
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                creativeMobEvent.appendParam("total_duration", jCurrentTimeMillis);
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis2);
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
                creativeMobEvent.appendParam("action_type", i3);
                creativeMobEvent.appendParam("ai_type", i);
                creativeMobEvent.appendParam("media_type", i2);
                Integer num2 = num;
                if (num2 != null) {
                    creativeMobEvent.appendParam("error_code", num2.intValue());
                }
                String str7 = str3;
                if (str7 != null) {
                    creativeMobEvent.appendParam("error_msg", str7);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
