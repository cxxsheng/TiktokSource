package com.ss.android.ugc.campaign.coin.incentive.x;

import X.C1104490ejs;
import X.C1104540ejx;
import X.C1104750ekI;
import X.C1104920ekZ;
import X.C1122690fDE;
import X.C5652022d;
import X.InterfaceC1103990ej4;
import Y.AConsumerS112S0100000_25;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ug.legacy.desktopactivitytask.incentivetask.IncentiveWidgetServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchManualExcitation;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData;
import com.ss.android.ugc.campaign.coin.manager.Server;
import com.ss.android.ugc.campaign.coin.task.CoinShareTaskResponse;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class UGColdStartApiManager {
    public static final UGColdStartApiManager LIZ = new UGColdStartApiManager();
    public static final String LIZIZ = "ColdStartManager";
    public static volatile MutableLiveData<CoinShareTaskResponse> LIZJ = new MutableLiveData<>();
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public static final CopyOnWriteArrayList<Function1<CoinShareTaskResponse, Unit>> LJ = new CopyOnWriteArrayList<>();
    public static boolean LJFF = true;

    static {
        AppMonitor.INSTANCE.getActivityStoppedOb().subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(602), 136));
    }

    public static void LIZ(Function1 function1) {
        String str;
        Integer numValueOf;
        Integer num;
        Integer num2;
        CoinReplaceTaskData data;
        CoinReplaceTaskData data2;
        C1104750ekI c1104750ekILIZIZ;
        List<C1104920ekZ> listLJ;
        String str2 = LIZIZ;
        ALog.i(str2, "requestInStart");
        AtomicBoolean atomicBoolean = LIZLLL;
        List<C5652022d> listLIZLLL = null;
        if (atomicBoolean.get()) {
            ALog.i(str2, "hasColdRequest true");
            if (LIZJ.getValue() != null) {
                ALog.i(str2, "hasColdRequest get lastData");
                if (function1 != null) {
                    function1.invoke(LIZJ.getValue());
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
            }
            ALog.i(str2, "hasColdRequest wait For Resp");
            if (function1 != null) {
                LJ.add(function1);
                return;
            }
            return;
        }
        ALog.i(str2, "hasColdRequest false");
        atomicBoolean.set(true);
        try {
            ALog.i(str2, "hasColdRequest real request");
            if (function1 != null) {
                LJ.add(function1);
            }
            C1104490ejs c1104490ejsLJJIIZ = CoinShareManagerServiceImpl.LJJIJLIJ().LJJIIZ();
            String str3 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.campaign.coin.incentive.x.UGColdStartApiManager$requestInStart$requestTag$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }).second;
            String strLJ = IncentiveWidgetServiceImpl.LJFF().LJ();
            Server.CoinApi coinApi = Server.LIZ;
            Intrinsics.checkNotNull(str3);
            if (c1104490ejsLJJIIZ == null) {
                str = null;
                numValueOf = null;
                num = null;
            } else {
                str = c1104490ejsLJJIIZ.LIZ;
                numValueOf = Integer.valueOf(c1104490ejsLJJIIZ.LIZJ);
                num = c1104490ejsLJJIIZ.LIZIZ;
            }
            if (SearchManualExcitation.enable()) {
                num2 = 1;
            } else {
                num2 = null;
            }
            CoinShareTaskResponse coinShareTaskResponse = coinApi.getShareTask(str3, null, "", str, numValueOf, num, strLJ, num2, C1104540ejx.LIZIZ(), ProfileManager.VERSION).get();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hasColdRequest get Resp:");
            sb.append(coinShareTaskResponse);
            ALog.i(str2, StringBuilderCache.release(sb));
            LIZJ.postValue(coinShareTaskResponse);
            Iterator<Function1<CoinShareTaskResponse, Unit>> it = LJ.iterator();
            while (it.hasNext()) {
                Function1<CoinShareTaskResponse, Unit> next = it.next();
                String str4 = LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("hasColdRequest dispatch Resp:");
                sb2.append(next.getClass().getName());
                ALog.i(str4, StringBuilderCache.release(sb2));
                next.invoke(coinShareTaskResponse);
            }
            if (LJFF) {
                LJFF = false;
                if (coinShareTaskResponse != null && (data2 = coinShareTaskResponse.getData()) != null && (c1104750ekILIZIZ = data2.LIZIZ()) != null && (listLJ = c1104750ekILIZIZ.LJ()) != null) {
                    for (C1104920ekZ c1104920ekZ : listLJ) {
                        if (c1104920ekZ.LJIIIIZZ() != null) {
                            ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
                            String strLJIIIIZZ = c1104920ekZ.LJIIIIZZ();
                            Intrinsics.checkNotNull(strLJIIIIZZ);
                            InterfaceC1103990ej4 interfaceC1103990ej4LJIILJJIL = iTaskServiceLJJII.LJIILJJIL(strLJIIIIZZ);
                            if (interfaceC1103990ej4LJIILJJIL != null) {
                                interfaceC1103990ej4LJIILJJIL.handleCoinTask(c1104920ekZ);
                            }
                        }
                    }
                }
                C1122690fDE c1122690fDE = C1122690fDE.LIZIZ;
                if (coinShareTaskResponse != null && (data = coinShareTaskResponse.getData()) != null) {
                    listLIZLLL = data.LIZLLL();
                }
                c1122690fDE.LIZLLL(listLIZLLL);
            }
            LJ.clear();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.inc4.x.ugc9", "reinst", "java/lang/Exception", ProfileManager.VERSION);
            String str5 = LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("hasColdRequest exception:");
            sb3.append(e.getMessage());
            ALog.i(str5, StringBuilderCache.release(sb3));
            LIZLLL.set(false);
        }
    }
}
