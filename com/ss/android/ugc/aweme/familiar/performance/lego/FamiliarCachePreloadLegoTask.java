package com.ss.android.ugc.aweme.familiar.performance.lego;

import X.C1024130ceG;
import X.C1024920cfX;
import X.C1D50;
import X.C1D51;
import X.C1D5L;
import X.C2254151D4o;
import X.C2254231D4w;
import X.C2254261D4z;
import X.C986103ma;
import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.portrait.FTPortraitColdLaunchMobBeat;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTPortraitExp;
import com.ss.android.ugc.aweme.familiar.utils.FTPortraitBuildManager;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes44.dex */
public final class FamiliarCachePreloadLegoTask implements LegoTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return "FamiliarCachePreloadLegoTask";
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        int iIntValue;
        int iIntValue2;
        Integer intOrNull;
        if (FTPortraitExp.LIZ()) {
            if (!FTPortraitColdLaunchMobBeat.LJ.LIZIZ()) {
                C986103ma.LIZ("FamiliarCachePreloadLegoTask", "FTPortraitBuildManager mob limit");
            } else {
                ((C1D5L) FTPortraitColdLaunchMobBeat.LJFF.getValue()).trigger();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                C2254231D4w c2254231D4w = FTPortraitBuildManager.e;
                Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(c2254231D4w.LIZ.LJIJJLI(), 0);
                if (num == null || (iIntValue = num.intValue()) < 0) {
                    iIntValue = 0;
                }
                eventMapBuilderNewBuilder.appendParam("stay_duration_ms", iIntValue);
                eventMapBuilderNewBuilder.appendParam("familiar_tab_valid_vv", FTPortraitBuildManager.a.LJIIZILJ());
                eventMapBuilderNewBuilder.appendParam("familiar_tab_finish_vv", FTPortraitBuildManager.LIZIZ());
                eventMapBuilderNewBuilder.appendParam("familiar_tab_unread_complete", FTPortraitBuildManager.LIZJ());
                eventMapBuilderNewBuilder.appendParam("familiar_tab_low_consumption_depth_times", c2254231D4w.LJIILL());
                eventMapBuilderNewBuilder.appendParam("hide_dot_time_without_consume_times", FTPortraitBuildManager.LIZ());
                eventMapBuilderNewBuilder.appendParam("only_publish_landing_without_consume_times", FTPortraitBuildManager.LIZLLL());
                C2254261D4z c2254261D4z = FTPortraitBuildManager.b;
                eventMapBuilderNewBuilder.appendParam("unread_dot_not_click_times", c2254261D4z.LJIILL());
                C1D51 c1d51 = FTPortraitBuildManager.c;
                C2254151D4o c2254151D4o = c1d51.LIZ;
                eventMapBuilderNewBuilder.appendParam("unread_avatar_not_click_times", C1024920cfX.LIZIZ(c2254151D4o.LIZ, c2254151D4o.LJIJ()).length);
                C1D50 c1d50 = FTPortraitBuildManager.d;
                C2254151D4o c2254151D4o2 = c1d50.LIZ;
                c2254151D4o2.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enter_ft_time_");
                sb.append(c2254151D4o2.LJIILL());
                String strLJIILLIIL = c2254151D4o2.LJIILLIIL(StringBuilderCache.release(sb));
                if (strLJIILLIIL != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLJIILLIIL)) != null) {
                    iIntValue2 = intOrNull.intValue();
                } else {
                    iIntValue2 = 0;
                }
                long serverTime = NetworkUtils.getServerTime() - iIntValue2;
                long days = 0;
                if (serverTime > 0) {
                    days = TimeUnit.SECONDS.toDays(serverTime);
                }
                eventMapBuilderNewBuilder.appendParam("days_duration_from_last_enter", days);
                eventMapBuilderNewBuilder.appendParam("familiar_tab_low_consumption_depth_user", Boolean.valueOf(c2254231D4w.LJIILJJIL()));
                eventMapBuilderNewBuilder.appendParam("hide_dot_time_without_consume_user", Boolean.valueOf(FTPortraitBuildManager.f.LJIILJJIL()));
                eventMapBuilderNewBuilder.appendParam("only_publish_landing_without_consume_user", Boolean.valueOf(FTPortraitBuildManager.g.LJIILJJIL()));
                eventMapBuilderNewBuilder.appendParam("unread_dot_not_click_user", Boolean.valueOf(c2254261D4z.LJIILJJIL()));
                eventMapBuilderNewBuilder.appendParam("unread_avatar_not_click_user", Boolean.valueOf(c1d51.LJIILJJIL()));
                eventMapBuilderNewBuilder.appendParam("days_duration_from_last_user", Boolean.valueOf(c1d50.LJIILJJIL()));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_portrait_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarCachePreloadLegoTask", "com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarCachePreloadLegoTask", "mobPortraitInfo", "()V", "0");
            }
            if (FTPortraitBuildManager.LJI()) {
                C986103ma.LIZ("FamiliarCachePreloadLegoTask", "FTPortraitBuildManager preload downgrade");
                return;
            }
        }
        if (ABManager.getInstance().getBooleanValue(true, "more_familiar_preload_familiar_feed_opt", 31744, false)) {
            boolean zLJJIJIL = C1024130ceG.h.LJJIJIL("FamiliarCachePreloadLegoTask");
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("type", "cache_preload");
            eventMapBuilderNewBuilder2.appendParam("is_success", zLJJIJIL ? 1 : 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_preload_event", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarCachePreloadLegoTask", "com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarCachePreloadLegoTask", "mobPreload", "(Z)V", "0");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preload cache: ");
            sb2.append(zLJJIJIL);
            C986103ma.LIZ("FamiliarCachePreloadLegoTask", StringBuilderCache.release(sb2));
        }
    }
}
