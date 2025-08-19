package com.ss.android.ugc.aweme.legoImp.task;

import X.C162100cy;
import X.C19512111Fk;
import X.C204800jr;
import X.C415230G9u;
import X.C5854029x;
import X.C5855029y;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.BootFinishOptLowDeviceAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.profile.panda.network.PandaLongConnectionApi;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes19.dex */
public final class PreloadProfileClass implements LegoTask {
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
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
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
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Intrinsics.areEqual(C204800jr.LIZ(), "")) {
            C5854029x c5854029x = C5855029y.LIZ;
            String strLIZ = C204800jr.LIZ();
            c5854029x.getClass();
            zLIZ = C5854029x.LIZ(strLIZ);
        } else {
            zLIZ = true;
        }
        if (!((Boolean) BootFinishOptLowDeviceAB.LJI.getValue()).booleanValue() && (!ABManager.getInstance().getBooleanValue(true, "profile_low_active_class_degrade_ab", 31744, false) || (ABManager.getInstance().getBooleanValue(true, "profile_low_active_class_degrade_ab", 31744, false) && !zLIZ))) {
            Iterator<T> it = C19512111Fk.LIZIZ.preloadProfileClass().iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('\"');
        sb.append(PandaLongConnectionApi.FollowCollectFolderRedDot.getBizId());
        sb.append('\"');
        linkedHashSet.add(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('\"');
        sb2.append(PandaLongConnectionApi.ClueCallEvaluation.getBizId());
        sb2.append('\"');
        linkedHashSet.add(StringBuilderCache.release(sb2));
        if (C162100cy.LIZ != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('\"');
            sb3.append(PandaLongConnectionApi.CollectPoiGrouponRemindDot.getBizId());
            sb3.append('\"');
            linkedHashSet.add(StringBuilderCache.release(sb3));
        }
        if (AccountProxyService.userService().isLogin()) {
            if (linkedHashSet.isEmpty()) {
                C415230G9u.LIZ("短链想要获取的bizList为空， 不发起请求");
                return;
            }
            if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                C415230G9u.LIZ("网络不可用，不发起请求");
                return;
            }
            String curUserId = AccountProxyService.userService().getCurUserId();
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PreloadProfileClass$getRedDotData$1((String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.legoImp.task.PreloadProfileClass$getRedDotData$provider$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }).second, linkedHashSet, curUserId, null), 2, null);
        }
    }
}
