package com.ss.android.ugc.aweme.specact.undertake;

import X.C1103970ej2;
import X.C1104230ejS;
import X.C1104240ejT;
import X.C411810Fya;
import Y.ARunnableS361S0100000_25;
import Y.ARunnableS47S1100000_25;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager;
import com.ss.android.ugc.aweme.specact.undertake.UnderTakeTaskManager;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class UnderTakeTaskManager {
    public static final /* synthetic */ UnderTakeTaskManager[] $VALUES;
    public static final UnderTakeTaskManager INSTANCE;
    public final Handler mHandler;
    public HashMap<String, ITask> map;

    static {
        UnderTakeTaskManager underTakeTaskManager = new UnderTakeTaskManager();
        INSTANCE = underTakeTaskManager;
        $VALUES = new UnderTakeTaskManager[]{underTakeTaskManager};
    }

    public static UnderTakeTaskManager[] values() {
        return (UnderTakeTaskManager[]) $VALUES.clone();
    }

    public UnderTakeTaskManager() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UnderTakeTaskManager_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.map = new HashMap<>();
    }

    public void resumeTask() {
        List<ITask> listLJFF;
        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
        if (iTaskServiceLJJII != null && (listLJFF = iTaskServiceLJJII.LJFF()) != null && listLJFF.size() > 0) {
            for (ITask iTask : listLJFF) {
                if (iTask != null) {
                    iTask.LJII();
                    if (iTask.LJII().LIZJ() != null) {
                        String strLIZJ = iTask.LJII().LIZJ();
                        this.map.put(strLIZJ, iTask);
                        TaskServiceImpl.LJJII().LJIIJJI(iTask, new C1104240ejT(this, strLIZJ, iTask));
                        this.mHandler.postDelayed(new ARunnableS47S1100000_25(this, strLIZJ, 0), PageSessionHandleDelay.DEFAULT);
                    }
                }
            }
        }
    }

    public static UnderTakeTaskManager valueOf(String str) {
        return (UnderTakeTaskManager) Enum.valueOf(UnderTakeTaskManager.class, str);
    }

    public static long LIZIZ(C1104230ejS c1104230ejS) {
        if (c1104230ejS != null && c1104230ejS.LIZIZ() != null && c1104230ejS.LIZIZ().LJFF() != null) {
            return c1104230ejS.LIZIZ().LJFF().longValue() * 1000;
        }
        return 30000L;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0ejR] */
    public void checkTaskInfo(final String str) {
        long jLongValue;
        Long lValueOf;
        C1103970ej2 c1103970ej2LJIIIZ;
        final ITask iTask = this.map.get(str);
        if (iTask != null) {
            iTask.LJII();
            if (iTask.LJII().LIZJ() != null) {
                try {
                    ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
                    if (iTaskServiceLJJII != null && (c1103970ej2LJIIIZ = iTaskServiceLJJII.LJIIIZ(iTask)) != null) {
                        lValueOf = Long.valueOf(c1103970ej2LJIIIZ.LIZ / 1000);
                    } else {
                        lValueOf = null;
                    }
                    jLongValue = lValueOf.longValue();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.un.und5", "chtai", "java/lang/Exception", ProfileManager.VERSION);
                    CampaignLogger.INSTANCE.e("UnderTakeTaskManager", "get totalTime error");
                    jLongValue = 0;
                }
                CampaignLogger.INSTANCE.i("UnderTakeTaskManager", "has count down time: " + jLongValue);
                final String strLIZJ = iTask.LJII().LIZJ();
                final Long lValueOf2 = Long.valueOf(jLongValue);
                final ?? r2 = new Function2() { // from class: X.0ejR
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        C1104210ejQ c1104210ejQLIZIZ;
                        String strLIZIZ;
                        C1103550eiM c1103550eiM;
                        C1104030ej8 c1104030ej8LJI;
                        C1108170epo c1108170epoLIZJ;
                        C1104210ejQ c1104210ejQLIZIZ2;
                        String strLIZ;
                        C1103550eiM c1103550eiM2;
                        C1104030ej8 c1104030ej8LJI2;
                        C1108170epo c1108170epoLIZJ2;
                        UnderTakeTaskManager underTakeTaskManager = this.a;
                        String str2 = str;
                        ITask task = iTask;
                        Boolean bool = (Boolean) obj;
                        C411810Fya c411810Fya = (C411810Fya) obj2;
                        UnderTakeTaskManager underTakeTaskManager2 = UnderTakeTaskManager.INSTANCE;
                        underTakeTaskManager.getClass();
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("is success: ");
                        sb.append(bool);
                        sb.append(" response ");
                        sb.append(c411810Fya);
                        campaignLogger.i("UnderTakeTaskManager", StringBuilderCache.release(sb));
                        if (bool.booleanValue() && c411810Fya != null && c411810Fya.LIZ() != null) {
                            Boolean boolLJ = c411810Fya.LIZ().LJ();
                            if (boolLJ != null && boolLJ.booleanValue()) {
                                underTakeTaskManager.map.remove(str2);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("task finish ");
                                sb2.append(str2);
                                campaignLogger.d("UnderTakeTaskManager", StringBuilderCache.release(sb2));
                                if (!TextUtils.isEmpty(c411810Fya.LIZ().LIZJ())) {
                                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler, "UnderTakeTaskManager_lambda$checkTaskInfo$5");
                                    transmitHandler.post(new ARunnableS361S0100000_25(c411810Fya, 19));
                                }
                                KproPopupRequestManager.LIZ().doAwemeSettingRequest(true, null, false, false, false, "", "", "", "", "", "", null, false, false);
                            } else {
                                underTakeTaskManager.mHandler.postDelayed(new ARunnableS47S1100000_25(underTakeTaskManager, str2, 2), UnderTakeTaskManager.LIZIZ(c411810Fya.LIZ()));
                            }
                            Intrinsics.checkNotNullParameter(task, "task");
                            Object objLJII = null;
                            if (AccountProxyService.userService().isLogin()) {
                                C1104230ejS c1104230ejSLIZ = c411810Fya.LIZ();
                                if (c1104230ejSLIZ != null && (c1104210ejQLIZIZ2 = c1104230ejSLIZ.LIZIZ()) != null && (strLIZ = c1104210ejQLIZIZ2.LIZ()) != null) {
                                    C1103920eix c1103920eixLJII = task.LJII();
                                    if (c1103920eixLJII != null) {
                                        objLJII = c1103920eixLJII.LJII();
                                    }
                                    if ((objLJII instanceof C1103550eiM) && (c1103550eiM2 = (C1103550eiM) objLJII) != null && (c1104030ej8LJI2 = c1103550eiM2.LJI()) != null && (c1108170epoLIZJ2 = c1104030ej8LJI2.LIZJ()) != null) {
                                        c1108170epoLIZJ2.LJIILJJIL(strLIZ);
                                    }
                                }
                            } else {
                                C1104230ejS c1104230ejSLIZ2 = c411810Fya.LIZ();
                                if (c1104230ejSLIZ2 != null && (c1104210ejQLIZIZ = c1104230ejSLIZ2.LIZIZ()) != null && (strLIZIZ = c1104210ejQLIZIZ.LIZIZ()) != null) {
                                    C1103920eix c1103920eixLJII2 = task.LJII();
                                    if (c1103920eixLJII2 != null) {
                                        objLJII = c1103920eixLJII2.LJII();
                                    }
                                    if ((objLJII instanceof C1103550eiM) && (c1103550eiM = (C1103550eiM) objLJII) != null && (c1104030ej8LJI = c1103550eiM.LJI()) != null && (c1108170epoLIZJ = c1104030ej8LJI.LIZJ()) != null) {
                                        c1108170epoLIZJ.LJIILJJIL(strLIZIZ);
                                    }
                                }
                            }
                        } else {
                            underTakeTaskManager.mHandler.postDelayed(new ARunnableS47S1100000_25(underTakeTaskManager, str2, 3), 30000L);
                        }
                        return Unit.INSTANCE;
                    }
                };
                AckTimeApi.LIZ.report(strLIZJ, lValueOf2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C411810Fya>() { // from class: X.05PF
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e2) {
                        Intrinsics.checkNotNullParameter(e2, "e");
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AskTaskTime fail ");
                        sb.append(strLIZJ);
                        sb.append("  ");
                        sb.append(lValueOf2);
                        campaignLogger.d("UnderTakeReportUtil", StringBuilderCache.release(sb));
                        Function2<Boolean, C411810Fya, Unit> function2 = r2;
                        if (function2 != null) {
                            function2.invoke(Boolean.FALSE, null);
                        }
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(C411810Fya t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AskTaskTime success ");
                        sb.append(strLIZJ);
                        sb.append("  ");
                        sb.append(lValueOf2);
                        campaignLogger.d("UnderTakeReportUtil", StringBuilderCache.release(sb));
                        Function2<Boolean, C411810Fya, Unit> function2 = r2;
                        if (function2 != null) {
                            function2.invoke(Boolean.TRUE, t2);
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void addTasK(final java.lang.String r58, final X.C411800FyZ r59) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.undertake.UnderTakeTaskManager.addTasK(java.lang.String, X.0FyZ):void");
    }
}
