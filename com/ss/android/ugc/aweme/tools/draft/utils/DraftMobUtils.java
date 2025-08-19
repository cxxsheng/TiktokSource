package com.ss.android.ugc.aweme.tools.draft.utils;

import X.C0GFS;
import X.C1G59;
import X.C425800Gg3;
import X.C426860Ghl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftTrackEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS0S0003000_9;
import kotlin.jvm.internal.ALambdaS132S1100000_6;
import kotlin.jvm.internal.ALambdaS1S4000000_9;
import kotlin.jvm.internal.ALambdaS24S0001000_9;
import kotlin.jvm.internal.ALambdaS2S0220000_9;
import kotlin.jvm.internal.ALambdaS2S1002000_9;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.ALambdaS9S1210000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DraftMobUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(692));

    @JvmStatic
    public static final void LJII() {
        try {
            CreativeMonitorExperiment.LJII("draft_db_info", AFLambdaS362S0000000_9.get$arr$(460));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.ut.dra39", "mdrdbi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void LJIIJ(String str) {
        if (str == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("draft_clean_cache_illegal", new ALambdaS60S1000000_9(str, 40));
    }

    @JvmStatic
    public static final void LJIIJJI(int i) {
        CreativeMonitorExperiment.LJII("tool_performance_draft_info", new ALambdaS24S0001000_9(i, 7));
    }

    public static void LIZJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("draft_box_top_notification_cancel", new ALambdaS60S1000000_9(enterFrom, 39));
    }

    @JvmStatic
    public static final void LJIILJJIL(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        CreativeMonitorExperiment.LJII("draft_repaired", new ALambdaS893S0100000_9(draft, 738));
    }

    @JvmStatic
    public static final void LJIIIIZZ(List<C425800Gg3> simpleDraftList) {
        Intrinsics.checkNotNullParameter(simpleDraftList, "simpleDraftList");
        try {
            CreativeMonitorExperiment.LJII("draft_edit_target", new ALambdaS893S0100000_9((List) simpleDraftList, 737));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.ut.dra39", "mdredtari", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void LIZLLL(final long j, final String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("clean_draft_cache_file", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils$mobCleanDraftCacheFile$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("clean_draft_size", j);
                creativeMobEvent.appendParam("enter_from", enterFrom);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJFF(final int i, final String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("draft_box_view", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils$mobDraftBoxView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("draft_cnt", i);
                creativeMobEvent.appendParam("enter_method", enterMethod);
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LJI(String enterFrom, List<? extends BriefAwemeDraft> drafts) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(drafts, "drafts");
        if (drafts.isEmpty()) {
            return;
        }
        CreativeMonitorExperiment.LJII("enter_draft_clean_page", new ALambdaS132S1100000_6((List) drafts, (List<? extends BriefAwemeDraft>) enterFrom, (String) 24));
    }

    public static void LJIIZILJ(VideoPublishEditModel mModel, DraftSaveFrom saveFrom) {
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(saveFrom, "saveFrom");
        CreativeMonitorExperiment.LJII("save_draft", new ALambdaS490S0200000_17(mModel, saveFrom, 114));
    }

    @JvmStatic
    public static final void LJIJ(final int i, long j) {
        if (j != 0) {
            final long jCurrentTimeMillis = System.currentTimeMillis() - j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loading draft data cost: ");
            sb.append(jCurrentTimeMillis);
            sb.append("ms");
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
            CreativeMonitorExperiment.LJII("tool_performance_draft_preview_list", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils$mobShowDraftListTime$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("count", i);
                    creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @JvmStatic
    public static final void LJIIL(AwemeDraft awemeDraft, String str) {
        String strLJJIJIIJI;
        CreativeMonitorExperiment.LJII("draft_restore_mob", new ALambdaS91S1200000_9(awemeDraft, str, (Throwable) null, 35));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[restore-intercept]  key=");
        if (awemeDraft != null) {
            strLJJIJIIJI = awemeDraft.LJJIJIIJI();
        } else {
            strLJJIJIIJI = null;
        }
        sb.append(strLJJIJIIJI);
        sb.append("  error_msg=");
        sb.append(str);
        sb.append(", throwable_info=");
        sb.append((String) null);
        C1G59.LJI(C0GFS.LIZIZ, StringBuilderCache.release(sb));
        C426860Ghl.LIZIZ(awemeDraft, CurdTrackNode.RESTORE, "intercept", DraftTrackEvent.NodeStatus.ERROR, str, null);
    }

    @JvmStatic
    public static final void LIZ(int i, int i2, int i3) {
        CreativeMonitorExperiment.LJII("draft_box_load_info", new ALambdaS0S0003000_9(i, i2, i3, 1));
    }

    public static void LIZIZ(int i, int i2, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("draft_box_memory_notification_cancel", new ALambdaS2S1002000_9(i, enterMethod, i2, 0));
    }

    @JvmStatic
    public static final void LJ(String tag, Throwable throwable, BriefAwemeDraft briefAwemeDraft) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        CreativeMonitorExperiment.LJII("draft_common_error", new ALambdaS91S1200000_9(tag, throwable, briefAwemeDraft, 34));
    }

    public static void LJIIIZ(final int i, final String enterFrom, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("click_draft_entrance", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils$mobDraftEntrance$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("draft_cnt", i);
                creativeMobEvent.appendParam("enter_from", enterFrom);
                creativeMobEvent.appendParam("enter_method", str);
                creativeMobEvent.appendParam("shoot_way", str2);
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LJIILL(String str, String str2, String scene, String step) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        CreativeMonitorExperiment.LJII("draft_to_edit", new ALambdaS1S4000000_9(str, str2, scene, step, 2));
    }

    @JvmStatic
    public static final void LJIILLIIL(AwemeDraft draft, boolean z, boolean z2, ArrayList lostPaths) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(lostPaths, "lostPaths");
        CreativeMonitorExperiment.LJII("restore_draft_damaged", new ALambdaS2S0220000_9(draft, (AwemeDraft) z, z2, (boolean) lostPaths, (ArrayList<String>) 1));
    }

    @JvmStatic
    public static final void LJIILIIL(AwemeDraft awemeDraft, boolean z, String tag, Throwable th) {
        DraftTrackEvent.NodeStatus nodeStatus;
        String message;
        Intrinsics.checkNotNullParameter(tag, "tag");
        CreativeMonitorExperiment.LJII("draft_restore_resource", new ALambdaS9S1210000_9(awemeDraft, z, tag, th, 1));
        CurdTrackNode curdTrackNode = CurdTrackNode.RESTORE;
        if (z) {
            nodeStatus = DraftTrackEvent.NodeStatus.START;
        } else {
            nodeStatus = DraftTrackEvent.NodeStatus.END;
        }
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        C426860Ghl.LIZIZ(awemeDraft, curdTrackNode, "resource", nodeStatus, message, null);
    }

    public static void LJIJI(final int i, final String enterMethod, final float f, final float f2, final float f3, final int i2) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("draft_box_memory_notification_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils$mobShowPromptNotice$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("draft_cnt", i);
                creativeMobEvent.appendParam("enter_method", enterMethod);
                creativeMobEvent.appendParam("draft_average_size", Float.valueOf(f));
                creativeMobEvent.appendParam("draft_total_size", Float.valueOf(f2));
                creativeMobEvent.appendParam("device_memory", Float.valueOf(f3));
                creativeMobEvent.appendParam("notification_type", i2);
                return Unit.INSTANCE;
            }
        });
    }
}
