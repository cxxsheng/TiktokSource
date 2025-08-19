package com.ss.android.ugc.aweme.specact.pendant;

import X.C1149990fvG;
import X.C2310611FPs;
import X.C421101de;
import X.InterfaceC1106390emw;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.specact.experiment.TaskTokenSeparateByAccountSettings;
import com.ss.android.ugc.aweme.specact.experiment.UpdateProgressOnFinishSettings;
import com.ss.android.ugc.aweme.specact.pendant.ReportTaskResultManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS93S1300000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ReportTaskResultManager {
    public static final /* synthetic */ int LJII = 0;
    public final InterfaceC1106390emw LIZ;
    public final FragmentActivity LIZIZ;
    public long LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public static Keva LIZLLL() {
        if (((Boolean) TaskTokenSeparateByAccountSettings.LIZ.getValue()).booleanValue()) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMyKeva(): keve_pendant_task_report_");
            sb.append(AccountProxyService.userService().getCurUserId());
            campaignLogger.i("reportManager", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("keve_pendant_task_report_");
            sb2.append(AccountProxyService.userService().getCurUserId());
            Keva repo = Keva.getRepo(StringBuilderCache.release(sb2));
            Intrinsics.checkNotNull(repo);
            return repo;
        }
        CampaignLogger.INSTANCE.i("reportManager", "getMyKeva(): keve_pendant_task_report");
        Keva repo2 = Keva.getRepo("keve_pendant_task_report");
        Intrinsics.checkNotNull(repo2);
        return repo2;
    }

    public static String LIZIZ(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        String strValueOf = String.valueOf(token);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createKey:  keva = ");
        sb.append(LIZLLL().name());
        sb.append(", key = ");
        sb.append(strValueOf);
        campaignLogger.i("reportManager", StringBuilderCache.release(sb));
        return strValueOf;
    }

    public static void LJI(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeKevaToken:  keva = ");
        sb.append(LIZLLL().name());
        sb.append(", key = task_token, token = ");
        String strSubstring = token.substring(0, 20);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        campaignLogger.i("reportManager", StringBuilderCache.release(sb));
        LIZLLL().storeString("task_token", token);
    }

    public static void LIZ(String str) {
        boolean z;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearTokenKeva:  keva = ");
        sb.append(LIZLLL().name());
        sb.append(", token = ");
        String strSubstring = str.substring(0, 20);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        campaignLogger.i("reportManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("removeKevaToken:  keva = ");
        sb2.append(LIZLLL().name());
        sb2.append(", key = task_token");
        campaignLogger.i("reportManager", StringBuilderCache.release(sb2));
        LIZLLL().erase("task_token");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("clearTokenKeva:  keva = ");
        sb3.append(LIZLLL().name());
        sb3.append(", token = ");
        String strSubstring2 = str.substring(0, 20);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        sb3.append(strSubstring2);
        campaignLogger.i("reportManager", StringBuilderCache.release(sb3));
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("eraseRetryState:  keva = ");
            sb4.append(LIZLLL().name());
            sb4.append(", token = null");
            campaignLogger.i("reportManager", StringBuilderCache.release(sb4));
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("eraseRetryState:  keva = ");
            sb5.append(LIZLLL().name());
            sb5.append(", token = ");
            String strSubstring3 = str.substring(0, 20);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            sb5.append(strSubstring3);
            campaignLogger.i("reportManager", StringBuilderCache.release(sb5));
            LIZLLL().erase(LIZIZ(str));
        }
        LIZLLL().clear();
    }

    public ReportTaskResultManager(InterfaceC1106390emw pendantManager, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(pendantManager, "pendantManager");
        this.LIZ = pendantManager;
        this.LIZIZ = fragmentActivity;
        LIZLLL();
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(472));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 325));
    }

    public static void LIZJ(C421101de c421101de, InterfaceC1106390emw interfaceC1106390emw, String str) {
        C1149990fvG c1149990fvGLIZ;
        String strLJ;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchOnNext: dispatchOnNext: keva = ");
        sb.append(LIZLLL().name());
        sb.append(", token = ");
        String strSubstring = str.substring(0, 20);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        campaignLogger.i("reportManager", StringBuilderCache.release(sb));
        if (interfaceC1106390emw.LJJII()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dispatchOnNext: hasNextTask() startNextTask: keva = ");
            sb2.append(LIZLLL().name());
            sb2.append(", token = ");
            String strSubstring2 = str.substring(0, 20);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb2.append(strSubstring2);
            campaignLogger.i("reportManager", StringBuilderCache.release(sb2));
            if (((Boolean) UpdateProgressOnFinishSettings.LIZ.getValue()).booleanValue()) {
                campaignLogger.i("reportManager", "dispatchOnNext: 手动更新进度为0");
                interfaceC1106390emw.LJJIFFI(0.0d);
            }
            interfaceC1106390emw.LJFF();
            return;
        }
        C1149990fvG c1149990fvGLIZ2 = c421101de.LIZ();
        if (c1149990fvGLIZ2 == null || !c1149990fvGLIZ2.LIZJ() || (c1149990fvGLIZ = c421101de.LIZ()) == null || (strLJ = c1149990fvGLIZ.LJ()) == null) {
            return;
        }
        campaignLogger.d("reportManager", "dispatchOnNext: Finish All Task");
        interfaceC1106390emw.LJIIJ(strLJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.InterfaceC1106390emw r12, java.lang.String r13, java.lang.Boolean r14) {
        /*
            r11 = this;
            java.lang.String r0 = "pendantTaskManager"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r0)
            r4 = 0
            java.lang.String r3 = "reportManager"
            if (r0 != 0) goto L52
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.specact.experiment.ReportTaskIntervalSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.specact.utils.ServerTimeUtil r0 = com.ss.android.ugc.aweme.specact.utils.ServerTimeUtil.LIZ
            r0.getClass()
            long r9 = com.ss.android.ugc.aweme.specact.utils.ServerTimeUtil.LIZ()
            long r0 = r11.LIZJ
            long r9 = r9 - r0
            r0 = 2
            com.bytedance.ies.abmock.SettingsManager r5 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Exception -> L37
            java.lang.String r2 = "task_result_report_interval"
            long r0 = r5.getLongValue(r2, r0)     // Catch: java.lang.Exception -> L37
            goto L43
        L37:
            r8 = move-exception
            java.lang.String r7 = "c.s.a.u.aw.spe.ex.tas29"
            java.lang.String r6 = "int6"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r2 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r7, r6, r5, r2)
        L43:
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 < 0) goto Ld7
            com.ss.android.ugc.aweme.specact.utils.ServerTimeUtil r0 = com.ss.android.ugc.aweme.specact.utils.ServerTimeUtil.LIZ
            r0.getClass()
            long r0 = com.ss.android.ugc.aweme.specact.utils.ServerTimeUtil.LIZ()
            r11.LIZJ = r0
        L52:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 != 0) goto L64
            com.ss.android.ugc.campaign.log.CampaignLogger r1 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.String r0 = "tryReportAndStartTask: 用户未登陆，不进行上报"
            r1.i(r3, r0)
            return
        L64:
            if (r13 == 0) goto L88
            boolean r0 = kotlin.text.StringsKt.isBlank(r13)
            if (r0 != 0) goto L88
            r2 = r14
        L6d:
            if (r13 == 0) goto Lc6
            com.ss.android.ugc.campaign.log.CampaignLogger r1 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.String r0 = "tryReportAndStartTask: 进行重试上报"
            r1.i(r3, r0)
            if (r14 == 0) goto L86
            boolean r0 = r14.booleanValue()
        L7c:
            if (r2 == 0) goto L82
            boolean r4 = r2.booleanValue()
        L82:
            r11.LJFF(r12, r13, r0, r4)
            return
        L86:
            r0 = 0
            goto L7c
        L88:
            com.bytedance.keva.Keva r2 = LIZLLL()
            java.lang.String r1 = "task_token"
            r0 = 0
            java.lang.String r13 = r2.getString(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r13)
            if (r0 == 0) goto Lb1
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tryReportAndStartTask: token不为空:"
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r3, r0)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            goto L6d
        Lb1:
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tryReportAndStartTask: token为空:"
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r3, r0)
        Lc6:
            com.ss.android.ugc.campaign.log.CampaignLogger r1 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.String r0 = "tryReportAndStartTask: token为空:直接尝试开启下个任务"
            r1.i(r3, r0)
            boolean r0 = r12.LJJII()
            if (r0 == 0) goto Ld6
            r12.LJFF()
        Ld6:
            return
        Ld7:
            com.ss.android.ugc.campaign.log.CampaignLogger r1 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.String r0 = "tryReportAndStartTask: 距离上次尝试时间太近，被频控"
            r1.i(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.pendant.ReportTaskResultManager.LJII(X.0emw, java.lang.String, java.lang.Boolean):void");
    }

    public final void LJ(int i, int i2, boolean z, boolean z2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_retry", Boolean.valueOf(z));
        linkedHashMap.put("completed_count", Integer.valueOf(i2));
        linkedHashMap.put("finish_all", Boolean.valueOf(z2));
        C2310611FPs.LIZ(this.LIZIZ, i, "pendant_watch_video_task_finish_report", linkedHashMap);
    }

    public final void LJFF(final InterfaceC1106390emw pendantTaskManager, final String token, boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(pendantTaskManager, "pendantTaskManager");
        Intrinsics.checkNotNullParameter(token, "token");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report: token = ");
        String strSubstring = token.substring(0, 20);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append(", fromRetry=");
        sb.append(z);
        campaignLogger.i("reportManager", StringBuilderCache.release(sb));
        if (this.LIZLLL) {
            campaignLogger.i("reportManager", "report: 正在上报中，不进行report操作");
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            campaignLogger.i("reportManager", "report: 未登陆，不进行report操作");
            return;
        }
        if (z) {
            boolean z3 = LIZLLL().getBoolean(LIZIZ(token), false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("hasRetryByToken:  keva = ");
            sb2.append(LIZLLL().name());
            sb2.append(", token = ");
            String strSubstring2 = token.substring(0, 20);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb2.append(strSubstring2);
            sb2.append(", hasRetryByToken = ");
            sb2.append(z3);
            campaignLogger.i("reportManager", StringBuilderCache.release(sb2));
            if (z3) {
                campaignLogger.i("reportManager", "report: 已经重试过了，不进行report操作");
                return;
            }
        }
        this.LJ = true;
        if (z) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("report: 存储token，token = ");
            String strSubstring3 = token.substring(0, 20);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            sb3.append(strSubstring3);
            campaignLogger.i("reportManager", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("storeRetryTokenState:  keva = ");
            sb4.append(LIZLLL().name());
            sb4.append(", token = ");
            String strSubstring4 = token.substring(0, 20);
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
            sb4.append(strSubstring4);
            campaignLogger.i("reportManager", StringBuilderCache.release(sb4));
            LIZLLL().storeBoolean(LIZIZ(token), true);
        }
        this.LIZLLL = true;
        Object value = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TaskReportAPI) value).report(token, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C421101de>() { // from class: X.0fvF
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LJ = false;
                this.a.LIZLLL = false;
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                campaignLogger2.i("reportManager", "report: onError: 网络异常");
                Keva keva = C1149970fvE.LIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("report: onError: storeKevaToken: token = ");
                sb5.append(token);
                campaignLogger2.i("reportManager", StringBuilderCache.release(sb5));
                ReportTaskResultManager reportTaskResultManager = this.a;
                String str = token;
                reportTaskResultManager.getClass();
                ReportTaskResultManager.LJI(str);
                campaignLogger2.i("reportManager", "report: onError: 网络异常, invoke method: tryReportAndStartTask()");
                this.a.LJII(pendantTaskManager, token, Boolean.TRUE);
            }

            @Override // io.reactivex.Observer
            public final void onNext(C421101de c421101de) {
                Integer numValueOf;
                String strLJ;
                Integer numValueOf2;
                Boolean boolValueOf;
                int iLIZ;
                boolean zLIZJ;
                int iLIZ2;
                boolean zLIZJ2;
                int iLIZ3;
                C421101de response = c421101de;
                Intrinsics.checkNotNullParameter(response, "response");
                boolean zLIZJ3 = false;
                this.a.LIZLLL = false;
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("report: onNext: 上报任务网络请求结果：response=");
                sb5.append(response.LIZ());
                sb5.append("\tstatusCode = ");
                sb5.append(response.LIZIZ());
                sb5.append(", completedCount = ");
                C1149990fvG c1149990fvGLIZ = response.LIZ();
                Boolean boolValueOf2 = null;
                if (c1149990fvGLIZ != null) {
                    numValueOf = Integer.valueOf(c1149990fvGLIZ.LIZ());
                } else {
                    numValueOf = null;
                }
                sb5.append(numValueOf);
                sb5.append(", rewardText = ");
                C1149990fvG c1149990fvGLIZ2 = response.LIZ();
                if (c1149990fvGLIZ2 != null) {
                    strLJ = c1149990fvGLIZ2.LJ();
                } else {
                    strLJ = null;
                }
                sb5.append(strLJ);
                sb5.append(", rewardNum = ");
                C1149990fvG c1149990fvGLIZ3 = response.LIZ();
                if (c1149990fvGLIZ3 != null) {
                    numValueOf2 = Integer.valueOf(c1149990fvGLIZ3.LIZLLL());
                } else {
                    numValueOf2 = null;
                }
                sb5.append(numValueOf2);
                sb5.append(",finishAll = ");
                C1149990fvG c1149990fvGLIZ4 = response.LIZ();
                if (c1149990fvGLIZ4 != null) {
                    boolValueOf = Boolean.valueOf(c1149990fvGLIZ4.LIZJ());
                } else {
                    boolValueOf = null;
                }
                sb5.append(boolValueOf);
                sb5.append(", duplicate = ");
                C1149990fvG c1149990fvGLIZ5 = response.LIZ();
                if (c1149990fvGLIZ5 != null) {
                    boolValueOf2 = Boolean.valueOf(c1149990fvGLIZ5.LIZIZ());
                }
                sb5.append(boolValueOf2);
                campaignLogger2.i("reportManager", StringBuilderCache.release(sb5));
                if (response.LIZIZ() != 0) {
                    ReportTaskResultManager reportTaskResultManager = this.a;
                    reportTaskResultManager.LJ(response.LIZIZ(), reportTaskResultManager.LIZ.LJII(), z2, reportTaskResultManager.LIZ.LJ());
                }
                int iLIZIZ = response.LIZIZ();
                if (iLIZIZ == 0) {
                    ReportTaskResultManager reportTaskResultManager2 = this.a;
                    String str = token;
                    reportTaskResultManager2.getClass();
                    ReportTaskResultManager.LIZ(str);
                    campaignLogger2.i("reportManager", "report: onNext: 成功，开始更新任务状态");
                    InterfaceC1106390emw interfaceC1106390emw = pendantTaskManager;
                    C1149990fvG c1149990fvGLIZ6 = response.LIZ();
                    if (c1149990fvGLIZ6 != null) {
                        iLIZ = c1149990fvGLIZ6.LIZ();
                    } else {
                        iLIZ = 0;
                    }
                    C1149990fvG c1149990fvGLIZ7 = response.LIZ();
                    if (c1149990fvGLIZ7 != null) {
                        zLIZJ = c1149990fvGLIZ7.LIZJ();
                    } else {
                        zLIZJ = false;
                    }
                    interfaceC1106390emw.LJJ(iLIZ, zLIZJ);
                    C1149990fvG c1149990fvGLIZ8 = response.LIZ();
                    if (c1149990fvGLIZ8 != null && c1149990fvGLIZ8.LIZIZ()) {
                        campaignLogger2.i("reportManager", "report: onNext: 成功，重复上报！");
                        ReportTaskResultManager reportTaskResultManager3 = this.a;
                        InterfaceC1106390emw interfaceC1106390emw2 = pendantTaskManager;
                        String str2 = token;
                        reportTaskResultManager3.getClass();
                        campaignLogger2.i("reportManager", "report: doWhenSuccess: 开始执行上报成功后的操作");
                        reportTaskResultManager3.LJ = false;
                        ReportTaskResultManager.LIZJ(response, interfaceC1106390emw2, str2);
                        Keva keva = C1149970fvE.LIZ;
                        campaignLogger2.i("reportManager", "report: doWhenSuccess: 任务上报完成，已完成后续操作");
                        ReportTaskResultManager reportTaskResultManager4 = this.a;
                        boolean z4 = z2;
                        C1149990fvG c1149990fvGLIZ9 = response.LIZ();
                        if (c1149990fvGLIZ9 != null) {
                            iLIZ3 = c1149990fvGLIZ9.LIZ();
                        } else {
                            iLIZ3 = 0;
                        }
                        C1149990fvG c1149990fvGLIZ10 = response.LIZ();
                        if (c1149990fvGLIZ10 != null) {
                            zLIZJ3 = c1149990fvGLIZ10.LIZJ();
                        }
                        reportTaskResultManager4.LJ(1, iLIZ3, z4, zLIZJ3);
                        return;
                    }
                    campaignLogger2.i("reportManager", "report: onNext: 成功，开始播放动画，并尝试开启下个任务");
                    ReportTaskResultManager reportTaskResultManager5 = this.a;
                    reportTaskResultManager5.LIZ.LJIILIIL(new ALambdaS93S1300000_25(reportTaskResultManager5, pendantTaskManager, token, response, 3));
                    ReportTaskResultManager reportTaskResultManager6 = this.a;
                    boolean z5 = z2;
                    C1149990fvG c1149990fvGLIZ11 = response.LIZ();
                    if (c1149990fvGLIZ11 != null) {
                        iLIZ2 = c1149990fvGLIZ11.LIZ();
                    } else {
                        iLIZ2 = 0;
                    }
                    C1149990fvG c1149990fvGLIZ12 = response.LIZ();
                    if (c1149990fvGLIZ12 != null) {
                        zLIZJ2 = c1149990fvGLIZ12.LIZJ();
                    } else {
                        zLIZJ2 = false;
                    }
                    reportTaskResultManager6.LJ(0, iLIZ2, z5, zLIZJ2);
                    return;
                }
                if (CollectionsKt__CollectionsKt.arrayListOf(100003, 1300103, 100002).contains(Integer.valueOf(iLIZIZ))) {
                    ReportTaskResultManager reportTaskResultManager7 = this.a;
                    String str3 = token;
                    reportTaskResultManager7.getClass();
                    ReportTaskResultManager.LIZ(str3);
                    campaignLogger2.i("reportManager", "report: onNext: 上报失败，完全不需要重试，尝试开启下个任务");
                    this.a.LJ = false;
                    ReportTaskResultManager reportTaskResultManager8 = this.a;
                    InterfaceC1106390emw interfaceC1106390emw3 = pendantTaskManager;
                    String str4 = token;
                    reportTaskResultManager8.getClass();
                    ReportTaskResultManager.LIZJ(response, interfaceC1106390emw3, str4);
                    Keva keva2 = C1149970fvE.LIZ;
                    return;
                }
                if (iLIZIZ == 1300003) {
                    campaignLogger2.i("reportManager", "report: onNext: 上报失败，不需要立即重试");
                    ReportTaskResultManager reportTaskResultManager9 = this.a;
                    String str5 = token;
                    reportTaskResultManager9.getClass();
                    ReportTaskResultManager.LJI(str5);
                    this.a.LJ = false;
                    Keva keva3 = C1149970fvE.LIZ;
                    return;
                }
                campaignLogger2.i("reportManager", "report: onNext: 上报失败，立即需要重试");
                ReportTaskResultManager reportTaskResultManager10 = this.a;
                String str6 = token;
                reportTaskResultManager10.getClass();
                ReportTaskResultManager.LJI(str6);
                this.a.LJ = false;
                Keva keva4 = C1149970fvE.LIZ;
                campaignLogger2.i("reportManager", "report: onNext: 上报失败，立即需要重试, invoke method: tryReportAndStartTask()");
                this.a.LJII(pendantTaskManager, token, Boolean.TRUE);
            }
        });
    }
}
