package com.ss.android.ugc.campaign.coin.awardpendant.service;

import X.C1125790fIE;
import X.C1139710feg;
import X.C1141390fhO;
import Y.AConsumerS112S0100000_25;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.coin.awardpendant.repo.BigAwardTaskRepo;
import com.ss.android.ugc.campaign.coin.awardpendant.service.TaskRemoteService;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S0000100_1;
import kotlin.jvm.internal.ALambdaS52S0100100_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TaskRequestManager {
    public static volatile long LIZ;
    public static volatile long LIZIZ;
    public static final /* synthetic */ int LIZJ = 0;

    public static void LIZ(String from, Function1 onSuccess) {
        String str;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZ < 1000) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestInfo from:");
            sb.append(from);
            sb.append(" not safe interval");
            campaignLogger.i("TaskRequestManager", StringBuilderCache.release(sb));
            return;
        }
        if (Intrinsics.areEqual(from, "from_init")) {
            str = "init";
        } else {
            str = "others";
        }
        LIZ = jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        TaskRemoteService.ITaskApi iTaskApi = TaskRemoteService.LIZ;
        TaskRemoteService.ITaskApi iTaskApi2 = TaskRemoteService.LIZ;
        Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new TaskRemoteService$getRequestTag$buildBDNetworkTag$1(true)).second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        String string = BigAwardTaskRepo.LIZ().getString("key_latest_title_type", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Observable<C1125790fIE> observableObserveOn = iTaskApi2.getTask((String) second, string, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        observableObserveOn.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS52S0100100_25(onSuccess, (Function1<? super C1139710feg<C1141390fhO>, Unit>) jCurrentTimeMillis2, 9), 132), new AConsumerS112S0100000_25((Function1) new ALambdaS10S0000100_1(jCurrentTimeMillis2, 12), 132));
    }
}
