package com.ss.android.ugc.aweme.goldbooster.timertask;

import X.C1139710feg;
import X.C1142450fj6;
import X.C470870IRu;
import X.C962510b2s;
import Y.AConsumerS112S0100000_25;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ug.sdk.lucky.service.timertask.ITimerTask;
import com.bytedance.ug.sdk.lucky.service.timertask.ITimerTaskService;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeTriggerServiceImpl;
import com.ss.android.ugc.aweme.goldbooster.api.IWatchTimeReportApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class WatchTimeTask implements ITimerTask {
    public static final Map<String, Integer> LJI = MapsKt__MapsKt.mapOf(TuplesKt.to("scene_app_lifecycle", 0), TuplesKt.to("scene_video", 1), TuplesKt.to("scene_feed_live", 2), TuplesKt.to("scene_album_feed", 3));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(314));
    public long LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public final Map<String, Long> LJFF;

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerTask
    public final String getTaskId() {
        return "WatchTimeTask";
    }

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerTask
    public final long timeInterval() {
        return ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerTask
    public final String[] getTimerScenes() {
        return new String[]{"scene_video"};
    }

    public WatchTimeTask() {
        LIZIZ(null, new ALambdaS909S0100000_25(this, 118));
        this.LJFF = new LinkedHashMap();
    }

    public final void LIZ() {
        if (this.LIZIZ <= 0) {
            this.LIZIZ = 60L;
        }
        if (this.LIZJ <= 0) {
            this.LIZJ = System.currentTimeMillis() / 1000;
        }
        if (this.LIZLLL && ((ITimerTaskService) this.LIZ.getValue()).getTimerTask("WatchTimeTask") != null) {
            ((ITimerTaskService) this.LIZ.getValue()).cancelTask(this);
        }
    }

    public static final class Companion {
        public static void LIZ() {
            if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                ALog.d("WatchTimeTask", "not agree privacy policy");
                Observable<Boolean> observableLJ = DowngradeTriggerServiceImpl.LJI().LJ();
                final AFLambdaS383S0000000_25 aFLambdaS383S0000000_25 = AFLambdaS383S0000000_25.get$arr$(389);
                observableLJ.filter(new Predicate(aFLambdaS383S0000000_25) { // from class: X.0fk7
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS383S0000000_25, "function");
                        this.a = aFLambdaS383S0000000_25;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                }).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(390), 76));
                return;
            }
            if (ComplianceBusinessServiceImpl.LIZ().isGuestMode()) {
                ALog.d("WatchTimeTask", "guest mode on");
                Observable<Boolean> observableLIZLLL = DowngradeTriggerServiceImpl.LJI().LIZLLL();
                final AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = AFLambdaS356S0000000_4.get$arr$(344);
                observableLIZLLL.filter(new Predicate(aFLambdaS356S0000000_4) { // from class: X.0fk7
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS356S0000000_4, "function");
                        this.a = aFLambdaS356S0000000_4;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                }).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(391), 76));
                return;
            }
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                ALog.d("WatchTimeTask", "teen mode on");
                Observable<Boolean> observableLIZIZ = DowngradeTriggerServiceImpl.LJI().LIZIZ();
                final AFLambdaS356S0000000_4 aFLambdaS356S0000000_42 = AFLambdaS356S0000000_4.get$arr$(345);
                observableLIZIZ.filter(new Predicate(aFLambdaS356S0000000_42) { // from class: X.0fk7
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS356S0000000_42, "function");
                        this.a = aFLambdaS356S0000000_42;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                }).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(392), 76));
                return;
            }
            ALog.d("WatchTimeTask", "init watch time task");
            new WatchTimeTask();
        }
    }

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerTask
    public final void onSceneTimeUpdate(HashMap<String, Long> map) {
        int iIntValue;
        if (!ComplianceBusinessServiceImpl.LIZ().isGuestMode() && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            if (map != null) {
                for (Map.Entry<String, Long> entry : map.entrySet()) {
                    Map<String, Long> map2 = this.LJFF;
                    String key = entry.getKey();
                    Long value = entry.getValue();
                    LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
                    Object obj = linkedHashMap.get(key);
                    if (obj != null) {
                        value = Long.valueOf(((Number) obj).longValue() + value.longValue());
                    }
                    linkedHashMap.put(key, value);
                }
            }
            long j = this.LJ + 10;
            this.LJ = j;
            if (j < this.LIZIZ) {
                return;
            }
            this.LJ = 0L;
            Map<String, Long> map3 = this.LJFF;
            ArrayList arrayList = new ArrayList(map3.size());
            for (Map.Entry entry2 : ((LinkedHashMap) map3).entrySet()) {
                Integer num = LJI.get(entry2.getKey());
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                arrayList.add(new C962510b2s(iIntValue, ((Number) entry2.getValue()).longValue() / 1000));
            }
            LIZIZ(arrayList, new ALambdaS909S0100000_25(this, 119));
            return;
        }
        ALog.d("WatchTimeTask", "in special mode");
    }

    public final void LIZIZ(List<C962510b2s> list, Function1<? super Boolean, Unit> function1) {
        String strJoinToString$default;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportWatchTime, startTime = ");
        sb.append(this.LIZJ);
        sb.append(", interval = ");
        sb.append(this.LIZIZ);
        sb.append(", watchTime = ");
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(217), 31, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        ALog.d("WatchTimeTask", StringBuilderCache.release(sb));
        IWatchTimeReportApi iWatchTimeReportApi = C1142450fj6.LIZ;
        long j = this.LIZJ;
        long j2 = this.LIZIZ;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("start_time", Long.valueOf(j));
        jsonObject.addProperty("interval", Long.valueOf(j2));
        if (list != null) {
            jsonObject.add("watch_time_list", GsonProtectorUtils.toJsonTree(GsonUtil.getGson(), list, new TypeToken<List<? extends C962510b2s>>() { // from class: X.0bJw
            }.getType()).getAsJsonArray());
        }
        IWatchTimeReportApi iWatchTimeReportApi2 = C1142450fj6.LIZ;
        Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.goldbooster.api.WatchTimeReportApi$getRequestTag$buildBDNetworkTag$1
            public final /* synthetic */ boolean LIZ = true;

            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return !this.LIZ ? 1 : 0;
            }
        }).second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        Observable<C1139710feg<C470870IRu>> observableObserveOn = iWatchTimeReportApi2.reportWatchTime(LuckyCatConfigManager.getInstance().getUrlRequestVersion(), jsonObject, (String) second).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        observableObserveOn.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(this, (WatchTimeTask) function1, (Function1<? super Boolean, Unit>) 32), 76), new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(this, (WatchTimeTask) function1, (Function1<? super Boolean, Unit>) 33), 76));
    }
}
