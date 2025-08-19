package kotlin.jvm.internal;

import X.C0WJ2;
import X.C1114170ezU;
import X.C1131790fRu;
import X.C1133830fVC;
import X.C1134430fWA;
import X.C1139710feg;
import X.C1142950fju;
import X.C1143070fk6;
import X.C1143210fkK;
import X.C1160410gC4;
import X.C19948512ue;
import X.C21028085n;
import X.C21032085r;
import X.C549160LYx;
import X.C779860Ubl;
import X.InterfaceC1131990fSE;
import com.GlobalProxyLancet;
import com.bytedance.android.live.profit.taskcenter.preload.TaskApiPreloadService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import com.ss.android.ugc.aweme.watch_video_task.CountDownTask;
import com.ss.android.ugc.aweme.watch_video_task.TaskUploader;
import com.ss.android.ugc.aweme.watch_video_task.model.TaskState;
import com.ss.android.ugc.pendant_base.playlet_incentive.RequestStatus;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes19.dex */
public class ALambdaS19S1100100_25 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S1100100_25 aLambdaS19S1100100_25, Object obj) {
        TaskApiPreloadService taskApiPreloadService = (TaskApiPreloadService) aLambdaS19S1100100_25.l1;
        long j = aLambdaS19S1100100_25.j2;
        String str = aLambdaS19S1100100_25.s0;
        Intrinsics.checkNotNull(str);
        taskApiPreloadService.LIZIZ(j, str, "all");
        TaskApiPreloadService taskApiPreloadService2 = (TaskApiPreloadService) aLambdaS19S1100100_25.l1;
        long j2 = aLambdaS19S1100100_25.j2;
        String str2 = aLambdaS19S1100100_25.s0;
        Intrinsics.checkNotNull(str2);
        taskApiPreloadService2.LIZJ(j2, str2, "all");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS19S1100100_25 aLambdaS19S1100100_25, Object obj) {
        boolean z;
        C1131790fRu c1131790fRu = (C1131790fRu) aLambdaS19S1100100_25.l1;
        long j = c1131790fRu.LJIIIZ + aLambdaS19S1100100_25.j2;
        c1131790fRu.LJIIIZ = j;
        if (j % c1131790fRu.LJIIJ == 0) {
            z = true;
        } else {
            z = false;
        }
        List<InterfaceC1131990fSE> list = c1131790fRu.LJII;
        String str = aLambdaS19S1100100_25.s0;
        for (InterfaceC1131990fSE interfaceC1131990fSE : list) {
            interfaceC1131990fSE.LJFF(str);
            if (z) {
                interfaceC1131990fSE.LJIL(str);
                c1131790fRu.LJIIIZ = 0L;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS19S1100100_25 aLambdaS19S1100100_25, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterFrom=");
        sb.append(aLambdaS19S1100100_25.s0);
        sb.append(", err=");
        sb.append(th.getMessage());
        C1160410gC4.LIZIZ("processBar", StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        C1133830fVC.LIZ(false);
        int i = ProcessBarManager.LJI + 1;
        ProcessBarManager.LJI = i;
        if (i < 3) {
            ProcessBarManager processBarManager = ProcessBarManager.LIZ;
            ProcessBarManager.LIZ(true, aLambdaS19S1100100_25.s0);
        } else {
            String str = (String) ((Ref.ObjectRef) aLambdaS19S1100100_25.l1).element;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("request error: ");
            sb2.append(th.getMessage());
            C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS19S1100100_25.j2, str, StringBuilderCache.release(sb2));
        }
        C1134430fWA.LIZ.getClass();
        C1134430fWA.LJIIJ.postValue(RequestStatus.COMPLETED);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS19S1100100_25 aLambdaS19S1100100_25, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadTask failed: wait for retry, e=");
        sb.append(th);
        ALog.e("CountDownTask", StringBuilderCache.release(sb));
        ((CountDownTask) aLambdaS19S1100100_25.l1).LIZLLL(TaskState.FINISH);
        String str = aLambdaS19S1100100_25.s0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request error: ");
        sb2.append(th.getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS19S1100100_25.j2, str, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS19S1100100_25 aLambdaS19S1100100_25, Object obj) {
        int iIntValue;
        C21028085n c21028085n = (C21028085n) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadTask finished: err_no=");
        sb.append(c21028085n.LIZ());
        sb.append(", err_tips=");
        sb.append(c21028085n.LIZIZ());
        ALog.d("CountDownTask", StringBuilderCache.release(sb));
        CountDownTask countDownTask = (CountDownTask) aLambdaS19S1100100_25.l1;
        TaskUploader.IUploadApi iUploadApi = TaskUploader.LIZ;
        countDownTask.LJII = !CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 10006, 10007, 10009}), c21028085n.LIZ());
        Integer numLIZ = c21028085n.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 0) {
            ALog.d("CountDownTask", "uploadTask successs");
            ((CountDownTask) aLambdaS19S1100100_25.l1).LIZLLL(TaskState.SUBMITTED);
        } else {
            CountDownTask countDownTask2 = (CountDownTask) aLambdaS19S1100100_25.l1;
            if (countDownTask2.LJII && countDownTask2.LJI) {
                countDownTask2.LJI = false;
                ALog.w("CountDownTask", "uploadTask: need retry immediately");
                ((CountDownTask) aLambdaS19S1100100_25.l1).LIZLLL(TaskState.FINISH);
                ((CountDownTask) aLambdaS19S1100100_25.l1).LIZ();
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("uploadTask failed: wait for retry, status_code=");
                sb2.append(c21028085n.LIZ());
                ALog.w("CountDownTask", StringBuilderCache.release(sb2));
                ((CountDownTask) aLambdaS19S1100100_25.l1).LIZLLL(TaskState.FINISH);
            }
        }
        String str = aLambdaS19S1100100_25.s0;
        Integer numLIZ2 = c21028085n.LIZ();
        if (numLIZ2 != null) {
            iIntValue = numLIZ2.intValue();
        } else {
            iIntValue = -1;
        }
        String strLIZIZ = c21028085n.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        C21032085r.LIZ(iIntValue, System.currentTimeMillis() - aLambdaS19S1100100_25.j2, str, strLIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS19S1100100_25 aLambdaS19S1100100_25, Object obj) {
        String strLJIIIIZZ;
        C19948512ue c19948512ueLIZLLL;
        PopupStruct popupStructLJIIIZ;
        C1139710feg c1139710feg = (C1139710feg) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive popup info");
        sb.append(c1139710feg.LIZ());
        C779860Ubl.LIZ("gold_popup", StringBuilderCache.release(sb));
        ActivityPopupTask activityPopupTask = (ActivityPopupTask) aLambdaS19S1100100_25.l1;
        PopType popType = PopType.POP_TYPE_DYNAMIC;
        C1143210fkK c1143210fkK = (C1143210fkK) c1139710feg.LIZ();
        if (c1143210fkK == null || (popupStructLJIIIZ = c1143210fkK.LJIIIZ()) == null || (strLJIIIIZZ = popupStructLJIIIZ.getKey()) == null) {
            C1143210fkK c1143210fkK2 = (C1143210fkK) c1139710feg.LIZ();
            if (c1143210fkK2 != null) {
                strLJIIIIZZ = c1143210fkK2.LJIIIIZZ();
            } else {
                strLJIIIIZZ = "dynamic_no_key";
            }
        }
        activityPopupTask.h = new C0WJ2(popType, strLJIIIIZZ, -1);
        if (c1139710feg.LIZLLL()) {
            ((ActivityPopupTask) aLambdaS19S1100100_25.l1).c = (C1143210fkK) c1139710feg.LIZ();
            IGoldBoosterDialog iGoldBoosterDialog = ((ActivityPopupTask) aLambdaS19S1100100_25.l1).g;
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS19S1100100_25.j2;
            Integer numValueOf = Integer.valueOf(c1139710feg.LIZIZ());
            String strLIZJ = c1139710feg.LIZJ();
            String str = aLambdaS19S1100100_25.s0;
            ActivityPopupTask activityPopupTask2 = (ActivityPopupTask) aLambdaS19S1100100_25.l1;
            iGoldBoosterDialog.mobRequestSuccessEvent(jCurrentTimeMillis, numValueOf, strLIZJ, str, activityPopupTask2.h, activityPopupTask2.j);
            ActivityPopupTask activityPopupTask3 = (ActivityPopupTask) aLambdaS19S1100100_25.l1;
            IGoldBoosterDialog iGoldBoosterDialog2 = activityPopupTask3.g;
            String str2 = activityPopupTask3.a;
            if (str2 == null) {
                str2 = C1143070fk6.LIZJ;
            }
            ActivityPopupTask activityPopupTask4 = (ActivityPopupTask) aLambdaS19S1100100_25.l1;
            iGoldBoosterDialog2.mobTriggerEvent(str2, activityPopupTask4.h, activityPopupTask4.j);
            if (!ActivityPopupTask.LJII(((ActivityPopupTask) aLambdaS19S1100100_25.l1).c)) {
                C1142950fju.LIZ = false;
            }
            SmartService service = SmartServiceManager.Companion.instance().getService("smart_show_time_strategy");
            Boolean boolLIZLLL = null;
            if (service != null && (c19948512ueLIZLLL = service.LIZLLL("getSignInSensitive", null)) != null) {
                boolLIZLLL = c19948512ueLIZLLL.LIZLLL("is_sensitive");
            }
            boolean zLIZ = C1114170ezU.LIZIZ.LIZ("sign_in_feed");
            if (ActivityPopupTask.LJII(((ActivityPopupTask) aLambdaS19S1100100_25.l1).c) && !zLIZ && Intrinsics.areEqual(boolLIZLLL, Boolean.TRUE)) {
                C779860Ubl.LIZ("gold_popup", "evade by intelligent rules");
                C1143070fk6.LIZ();
                C1143070fk6.LIZLLL = ((ActivityPopupTask) aLambdaS19S1100100_25.l1).c;
                C549160LYx.LIZ((ActivityPopupTask) aLambdaS19S1100100_25.l1, false);
            } else {
                C549160LYx.LIZ((ActivityPopupTask) aLambdaS19S1100100_25.l1, true);
            }
        } else {
            ((ActivityPopupTask) aLambdaS19S1100100_25.l1).g.mobRequestSuccessEvent(System.currentTimeMillis() - aLambdaS19S1100100_25.j2, Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), aLambdaS19S1100100_25.s0, new C0WJ2(PopType.POP_TYPE_NO_DATA, "", -1), ((ActivityPopupTask) aLambdaS19S1100100_25.l1).j);
            C1143070fk6.LIZ();
            C549160LYx.LIZ((ActivityPopupTask) aLambdaS19S1100100_25.l1, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x041d A[PHI: r8
      0x041d: PHI (r8v3 int) = (r8v2 int), (r8v6 int) binds: [B:156:0x0419, B:32:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS19S1100100_25 r20, java.lang.Object r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1056
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS19S1100100_25.invoke$1(kotlin.jvm.internal.ALambdaS19S1100100_25, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS19S1100100_25) (LINE:67239943) kotlin.jvm.internal.ALambdaS19S1100100_25.s0 java.lang.String, block:B:2:0x0000 */
    public ALambdaS19S1100100_25(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, long j, String str) {
        String str2;
        super(1);
        this.$t = str;
        this.l1 = objectRef;
        this.j2 = objectRef2;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1100100_25(TaskApiPreloadService taskApiPreloadService, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = taskApiPreloadService;
        this.j2 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS19S1100100_25) (LINE:67371008) kotlin.jvm.internal.ALambdaS19S1100100_25.$t int, block:B:2:0x0000 */
    public ALambdaS19S1100100_25(String str, String str2, Ref.ObjectRef<String> objectRef, long j) {
        int i;
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = str2;
        this.j2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1100100_25(CountDownTask countDownTask, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = countDownTask;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1100100_25(ActivityPopupTask activityPopupTask, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = activityPopupTask;
        this.j2 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1100100_25(C1131790fRu c1131790fRu, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1131790fRu;
        this.j2 = j;
        this.s0 = str;
    }
}
