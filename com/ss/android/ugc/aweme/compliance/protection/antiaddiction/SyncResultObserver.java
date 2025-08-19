package com.ss.android.ugc.aweme.compliance.protection.antiaddiction;

import X.C0UY2;
import X.C1314450kCW;
import X.C1316650kG4;
import X.C1316870kGQ;
import X.C1316910kGU;
import X.C1317600kHb;
import X.C1317650kHg;
import X.C1317660kHh;
import X.C1317750kHq;
import X.C1317950kIA;
import X.C1318000kIF;
import X.C1318070kIM;
import X.C1318850kJc;
import X.C399850FfI;
import X.C855730Xaq;
import X.C967050bAC;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.AddictionMaskStructList;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.AntiAddictionSettingsResponse;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.entity.AddictionAvoidConfigKt;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.mob.AntiAddictionSLOStatistic;
import com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class SyncResultObserver implements Observer<String> {
    public final String a;
    public final String b;
    public final boolean c;
    public final Function1<AntiAddictionSettingsResponse, Unit> d;
    public final Function1<String, Unit> e;

    @Override // io.reactivex.Observer
    public final void onComplete() {
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable e) throws JSONException {
        Intrinsics.checkNotNullParameter(e, "e");
        AntiAddictionSLOStatistic.LIZLLL.LJII(e, null, this.c);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exception when getAntiAddictionSetting: ");
        sb.append(e.getMessage());
        LIZJ(StringBuilderCache.release(sb), e);
    }

    @Override // io.reactivex.Observer
    public final void onNext(String str) throws JSONException {
        final String responseRaw = str;
        Intrinsics.checkNotNullParameter(responseRaw, "responseRaw");
        if (ABManager.getInstance().getBooleanValue(true, "anti_addiction_request_opt_enable", 31744, false)) {
            LIZIZ(responseRaw);
            return;
        }
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.SyncResultObserver.onNext.1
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
            public final /* synthetic */ int targetProcess() {
                return LegoComponent.CC.$default$targetProcess(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ TriggerType triggerType() {
                return TriggerType.TASK_BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final WorkType type() {
                if (Intrinsics.areEqual(SyncResultObserver.this.a, "system_block_mask_feedback")) {
                    return WorkType.BACKGROUND;
                }
                if (!NewUserFirstLaunchOptAB.LIZIZ() && !ABManager.getInstance().getBooleanValue(true, "anti_addiction_type_opt_enable", 31744, false)) {
                    return WorkType.SPARSE;
                }
                return WorkType.BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final void run(Context context) throws JSONException {
                SyncResultObserver.this.LIZIZ(responseRaw);
            }
        });
        transaction.commit();
    }

    public final void LIZIZ(String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleOnNextEventSafely:");
        sb.append(this.a);
        ALog.i("AntiAddictionSettingsManager", StringBuilderCache.release(sb));
        try {
            synchronized (new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.SyncResultObserver$handleOnNextEventSafely$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return obj.getClass();
                }
            }) {
                LIZ(str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.ant.syn3", "honexesaf1", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.w("AntiAddictionSettingsManager", "error when handle onNext", th);
            AntiAddictionSLOStatistic antiAddictionSLOStatistic = AntiAddictionSLOStatistic.LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handle onNext exception ");
            sb2.append(th.getClass());
            sb2.append(' ');
            sb2.append(th.getMessage());
            sb2.append(' ');
            sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
            antiAddictionSLOStatistic.LJIILIIL(-100, StringBuilderCache.release(sb2), null, this.c);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:(2:60|18)|(2:66|19)|30|31|58|32|(1:39)|40|(1:52)(1:44)|45|(1:47)|48|(2:50|51)(1:68)) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0164, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0165, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.com6.pro1.ant.syn3", "honexe", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r5 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.mob.AntiAddictionSLOStatistic.LIZLLL;
        r3 = com.bytedance.memoryx.StringBuilderCache.get();
        r3.append("updateConfig occur error ");
        r0 = r4.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0179, code lost:
    
        if (r0 == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x017b, code lost:
    
        r0 = r4.getClass().getCanonicalName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0183, code lost:
    
        r3.append(r0);
        r7 = com.bytedance.memoryx.StringBuilderCache.release(r3);
        r8 = r19.c;
        r5.getClass();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, "errorMessage");
        r4 = r5.LIZ;
        r3 = com.bytedance.memoryx.StringBuilderCache.get();
        r3.append("onPersistenceError, retry=");
        r3.append(r8);
        r3.append(", code=");
        r3.append(-100);
        r3.append(", ");
        r3.append(r7);
        com.ss.android.agilelogger.ALog.w(r4, com.bytedance.memoryx.StringBuilderCache.release(r3));
        X.C1022360cbP.LIZJ(r5.LIZJ, 7, -100, r7, r8, null);
        new X.C0XUF(7, -100, r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.SyncResultObserver.LIZ(java.lang.String):void");
    }

    public final void LIZJ(String str, Throwable th) {
        Function1<String, Unit> function1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyError: reason=");
        sb.append(str);
        ALog.w("AntiAddictionSettingsManager", StringBuilderCache.release(sb), th);
        if (!this.c) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "SyncResultObserver_retryIfNeeded");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0jfT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1293950jfS.LIZ(this.a.a, null, null, true);
                }
            }, 5000L);
        }
        if (!this.c && (function1 = this.e) != null) {
            function1.invoke(str);
        }
    }

    public static void LIZLLL(C1317600kHb c1317600kHb, AntiAddictionSettingsResponse antiAddictionSettingsResponse) {
        ArrayList arrayList;
        C1317650kHg c1317650kHgLJIIIIZZ;
        C1317750kHq c1317750kHqLJFF;
        String str = c1317600kHb.LIZ;
        C1316910kGU c1316910kGULJLI = antiAddictionSettingsResponse.LJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updating time manage info: ");
        sb.append(c1316910kGULJLI);
        ALog.i("AntiAddictionSettingsManager", StringBuilderCache.release(sb));
        if (c1316910kGULJLI != null) {
            C1316870kGQ c1316870kGQ = new C1316870kGQ(str);
            int iLIZLLL = c1316910kGULJLI.LIZLLL();
            C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
            c855730Xaq.LIZLLL(iLIZLLL, c1316870kGQ.LIZIZ);
            c855730Xaq.LIZLLL(c1316910kGULJLI.LJ(), c1316870kGQ.LIZ);
            c855730Xaq.LIZLLL(c1316910kGULJLI.LIZ(), c1316870kGQ.LIZJ);
            c855730Xaq.LIZLLL(c1316910kGULJLI.LIZIZ(), c1316870kGQ.LIZLLL);
        }
        C399850FfI c399850FfILJJZZI = antiAddictionSettingsResponse.LJJZZI();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updating sleep video info: ");
        sb2.append(c399850FfILJJZZI);
        ALog.i("AntiAddictionSettingsManager", StringBuilderCache.release(sb2));
        String json = "";
        if (c399850FfILJJZZI != null) {
            String strLIZ = c399850FfILJJZZI.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            String strLIZJ = c399850FfILJJZZI.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            String strLIZIZ = c399850FfILJJZZI.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            c1317600kHb.LJIILJJIL(new C1314450kCW(strLIZ, strLIZJ, strLIZIZ));
        }
        C399850FfI c399850FfILJJLL = antiAddictionSettingsResponse.LJJLL();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("updating rest video info: ");
        sb3.append(c399850FfILJJLL);
        ALog.i("AntiAddictionSettingsManager", StringBuilderCache.release(sb3));
        if (c399850FfILJJLL != null) {
            String strLIZ2 = c399850FfILJJLL.LIZ();
            if (strLIZ2 == null) {
                strLIZ2 = "";
            }
            String strLIZJ2 = c399850FfILJJLL.LIZJ();
            if (strLIZJ2 == null) {
                strLIZJ2 = "";
            }
            String strLIZIZ2 = c399850FfILJJLL.LIZIZ();
            if (strLIZIZ2 == null) {
                strLIZIZ2 = "";
            }
            c1317600kHb.LJIILIIL(new C1314450kCW(strLIZ2, strLIZJ2, strLIZIZ2));
        }
        AddictionMaskStructList addictionMaskStructListLJJLIIIJLJLI = antiAddictionSettingsResponse.LJJLIIIJLJLI();
        List<String> listLJIIIZ = null;
        boolean z = true;
        int iLIZ = 0;
        if (addictionMaskStructListLJJLIIIJLJLI != null) {
            arrayList = new ArrayList();
            Iterator<C1318000kIF> it = addictionMaskStructListLJJLIIIJLJLI.iterator();
            while (it.hasNext()) {
                C1318000kIF next = it.next();
                if (next.LIZ() != null && (!StringsKt__StringsKt.isBlank(r0))) {
                    arrayList.add(next);
                }
            }
        } else {
            arrayList = null;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("updating activity mask aweme: ");
        sb4.append(arrayList);
        ALog.i("AntiAddictionSettingsManager", StringBuilderCache.release(sb4));
        C1317600kHb.LJJJJIZL.getClass();
        if (arrayList == null || arrayList.isEmpty()) {
            z = false;
        }
        if (!z) {
            C1317600kHb.LJJJJJ.erase("key_activity_mask_aweme");
        } else {
            try {
                json = GsonUtil.toJson(arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.rem1.imp1.per2.dis13", "saacmasaw", "java/lang/Exception", ProfileManager.VERSION);
            }
            C1317600kHb.LJJJJJ.storeString("key_activity_mask_aweme", json);
        }
        C1317660kHh c1317660kHhLJJLIIIJLLLLLLLZ = antiAddictionSettingsResponse.LJJLIIIJLLLLLLLZ();
        c1317600kHb.LIZ();
        c1317600kHb.LJJIIZI = c1317660kHhLJJLIIIJLLLLLLLZ;
        if (c1317660kHhLJJLIIIJLLLLLLLZ != null) {
            c1317650kHgLJIIIIZZ = c1317660kHhLJJLIIIJLLLLLLLZ.LJIIIIZZ();
        } else {
            c1317650kHgLJIIIIZZ = null;
        }
        c1317600kHb.LJJIJL = c1317650kHgLJIIIIZZ;
        if (c1317660kHhLJJLIIIJLLLLLLLZ != null && (c1317750kHqLJFF = c1317660kHhLJJLIIIJLLLLLLLZ.LJFF()) != null) {
            iLIZ = c1317750kHqLJFF.LIZ();
        }
        c1317600kHb.LJJIZ = iLIZ;
        if (c1317660kHhLJJLIIIJLLLLLLLZ != null) {
            listLJIIIZ = c1317660kHhLJJLIIIJLLLLLLLZ.LJIIIZ();
        }
        c1317600kHb.LJJIJIL = AddictionAvoidConfigKt.LIZ(listLJIIIZ);
        Keva sRepo = C1317600kHb.LJJJJJ;
        Intrinsics.checkNotNullExpressionValue(sRepo, "sRepo");
        String str2 = c1317600kHb.LJJ;
        if (c1317660kHhLJJLIIIJLLLLLLLZ == null) {
            sRepo.erase(str2);
        } else {
            sRepo.storeString(str2, GsonUtil.toJson(c1317660kHhLJJLIIIJLLLLLLLZ));
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("updating addiction strategy: ");
        sb5.append(c1317660kHhLJJLIIIJLLLLLLLZ);
        ALog.i("AntiAddictionSettingsManager", StringBuilderCache.release(sb5));
        C1317950kIA c1317950kIALJJLJLI = antiAddictionSettingsResponse.LJJLJLI();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("updating normal mask aweme: ");
        sb6.append(c1317950kIALJJLJLI);
        ALog.i("AntiAddictionSettingsManager", StringBuilderCache.release(sb6));
        C1317600kHb.LJJJJIZL.getClass();
        if (c1317950kIALJJLJLI == null) {
            sRepo.erase("key_normal_mask_aweme");
        } else {
            sRepo.storeString("key_normal_mask_aweme", GsonUtil.toJson(c1317950kIALJJLJLI));
        }
        C967050bAC c967050bACLJJLJ = antiAddictionSettingsResponse.LJJLJ();
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("updating elder mode dialog config aweme: ");
        sb7.append(c967050bACLJJLJ);
        ALog.i("AntiAddictionSettingsManager", StringBuilderCache.release(sb7));
        if (c967050bACLJJLJ == null) {
            sRepo.erase("key_elder_mode_dialog_config");
        } else {
            sRepo.storeString("key_elder_mode_dialog_config", GsonUtil.toJson(c967050bACLJJLJ));
        }
        C0UY2 c0uy2LJJZ = antiAddictionSettingsResponse.LJJZ();
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("updating sidebar config: ");
        sb8.append(c0uy2LJJZ);
        ALog.i("AntiAddictionSettingsManager", StringBuilderCache.release(sb8));
        c1317600kHb.LJJIJLIJ = c0uy2LJJZ;
        String str3 = c1317600kHb.LJIIL;
        if (c0uy2LJJZ == null) {
            sRepo.erase(str3);
        } else {
            sRepo.storeString(str3, GsonUtil.toJson(c0uy2LJJZ));
        }
        C1318850kJc c1318850kJcLJLIIL = antiAddictionSettingsResponse.LJLIIL();
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("updating timing close config: ");
        sb9.append(c1318850kJcLJLIIL);
        ALog.i("AntiAddictionSettingsManager", StringBuilderCache.release(sb9));
        c1317600kHb.LJJIL = c1318850kJcLJLIIL;
        String str4 = c1317600kHb.LJIILIIL;
        if (c1318850kJcLJLIIL == null) {
            sRepo.erase(str4);
        } else {
            sRepo.storeString(str4, GsonUtil.toJson(c1318850kJcLJLIIL));
        }
        C1316650kG4 c1316650kG4LJJLIIJ = antiAddictionSettingsResponse.LJJLIIJ();
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("updating addiction ui config: ");
        sb10.append(c1316650kG4LJJLIIJ);
        ALog.i("AntiAddictionSettingsManager", StringBuilderCache.release(sb10));
        c1317600kHb.LIZ();
        c1317600kHb.LJJIJ = c1316650kG4LJJLIIJ;
        String str5 = c1317600kHb.LJJI;
        if (c1316650kG4LJJLIIJ == null) {
            sRepo.erase(str5);
        } else {
            sRepo.storeString(str5, GsonUtil.toJson(c1316650kG4LJJLIIJ));
        }
        List<C1318070kIM> listLJJZZIII = antiAddictionSettingsResponse.LJJZZIII();
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("updating system block mask v2 config: ");
        sb11.append(listLJJZZIII);
        ALog.i("AntiAddictionSettingsManager", StringBuilderCache.release(sb11));
        c1317600kHb.LIZ();
        c1317600kHb.LJJIJIIJI = listLJJZZIII;
        String str6 = c1317600kHb.LJJIFFI;
        if (listLJJZZIII == null) {
            sRepo.erase(str6);
        } else {
            sRepo.storeString(str6, GsonUtil.toJson(listLJJZZIII));
        }
    }

    public SyncResultObserver(String tag, String userId, boolean z, Function1 function1) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.a = tag;
        this.b = userId;
        this.c = z;
        this.d = function1;
        this.e = null;
    }
}
