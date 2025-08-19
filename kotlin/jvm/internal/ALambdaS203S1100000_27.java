package kotlin.jvm.internal;

import X.C1235090i8W;
import X.C1240950iHy;
import X.C1242220iK1;
import X.C1243490iM4;
import X.C13T3;
import X.C1557280qWB;
import X.C1571470qt4;
import X.C818850VxY;
import android.content.Context;
import android.os.Bundle;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.squirtle.security.jump.judge.SeclinkJudge;
import com.bytedance.squirtle.security.sfw.config.StrategiesCenter;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.experiment.FYPAnimationDelayExperiment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ALambdaS203S1100000_27 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS203S1100000_27(Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS203S1100000_27(Object obj, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        C1243490iM4.LIZ().log(aLambdaS203S1100000_27.s0, (JSONObject) aLambdaS203S1100000_27.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        DuxToast.showText((Context) aLambdaS203S1100000_27.l1, aLambdaS203S1100000_27.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success, ");
        sb.append(aLambdaS203S1100000_27.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS203S1100000_27.s0, (Function0) aLambdaS203S1100000_27.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS203S1100000_27.s0, (Function0) aLambdaS203S1100000_27.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS203S1100000_27.s0, (Function0) aLambdaS203S1100000_27.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS203S1100000_27.s0, (Function0) aLambdaS203S1100000_27.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS203S1100000_27.s0, (Function0) aLambdaS203S1100000_27.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS203S1100000_27.s0, (Function0) aLambdaS203S1100000_27.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS203S1100000_27.s0, (Function0) aLambdaS203S1100000_27.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), aLambdaS203S1100000_27.s0);
        smartRouteBuildRoute.withParam("android_sub_page_extras", (Bundle) aLambdaS203S1100000_27.l1);
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS203S1100000_27.s0, (Function0) aLambdaS203S1100000_27.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS203S1100000_27.s0, (Function0) aLambdaS203S1100000_27.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS203S1100000_27.s0, (Function0) aLambdaS203S1100000_27.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS203S1100000_27.s0, (Function0) aLambdaS203S1100000_27.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Seclink inspect onSuccess: ");
        sb.append(aLambdaS203S1100000_27.s0);
        sb.append(", result=");
        sb.append((C1557280qWB) aLambdaS203S1100000_27.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        StrategiesCenter strategiesCenter = (StrategiesCenter) aLambdaS203S1100000_27.l1;
        Gson gson = C1242220iK1.LIZ;
        strategiesCenter.LIZ = (C1235090i8W) C1242220iK1.LIZ(aLambdaS203S1100000_27.s0, C1235090i8W.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS203S1100000_27.s0, (Function0) aLambdaS203S1100000_27.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        if (FYPAnimationDelayExperiment.LIZJ) {
            ((Runnable) aLambdaS203S1100000_27.l1).run();
        } else {
            if (!FYPAnimationDelayExperiment.LIZLLL) {
                FYPAnimationDelayExperiment.LIZLLL = true;
                FYPAnimationDelayExperiment.LIZIZ.postDelayed(new Runnable() { // from class: X.0iga
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FYPAnimationDelayExperiment.LIZJ();
                    }
                }, ABManager.getInstance().getLongValue(true, "animation_delay_start_time", 31744, ImSdkSlowDbOpCostLimitSettings.DEFAULT));
            }
            FYPAnimationDelayExperiment.LIZ.put(aLambdaS203S1100000_27.s0, (Runnable) aLambdaS203S1100000_27.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS203S1100000_27 aLambdaS203S1100000_27) {
        Object objCreateFailure;
        Object obj = null;
        try {
            objCreateFailure = (C1557280qWB) C1571470qt4.LIZIZ(0, aLambdaS203S1100000_27.s0, "", "appjump", null, null, true).get(((SeclinkJudge) aLambdaS203S1100000_27.l1).LIZ.LIZLLL(), TimeUnit.MILLISECONDS);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ju.jud.SeclinkJudge$internalScan$response$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C1557280qWB) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS203S1100000_27 aLambdaS203S1100000_27) throws IOException {
        FileOutputStream fileOutputStream;
        StringBuilder sb = StringBuilderCache.get();
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        sb.append(OfflineActiveDownloadManager.LJIILL());
        String str = File.separator;
        sb.append(str);
        sb.append(aLambdaS203S1100000_27.s0);
        String strRelease = StringBuilderCache.release(sb);
        File file = new File(strRelease);
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(str);
            sb2.append(((Aweme) aLambdaS203S1100000_27.l1).getAid());
            sb2.append(".pb");
            File file2 = new File(StringBuilderCache.release(sb2));
            if (!file2.exists()) {
                file2.createNewFile();
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                file2.createNewFile();
            }
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    try {
                        Aweme.ADAPTER.encode((OutputStream) fileOutputStream, (FileOutputStream) aLambdaS203S1100000_27.l1);
                    } catch (Throwable th) {
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                            throw th;
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.man.OfflineActiveDownloadManager$saveAweme$runnable$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    C1240950iHy c1240950iHy = C1240950iHy.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("saveAweme failed: ");
                    sb3.append(e.getMessage());
                    c1240950iHy.error("OfflineDownloadManager", StringBuilderCache.release(sb3), null);
                    int i = C13T3.LIZ;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "saveAweme failed";
                    }
                    C13T3.LJIIL((Aweme) aLambdaS203S1100000_27.l1, "aweme", message);
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    return Unit.INSTANCE;
                }
            } catch (Exception e2) {
                e = e2;
                fileOutputStream = null;
            } catch (Throwable th2) {
                throw th2;
            }
            fileOutputStream.close();
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.ca.of.dow3.man.OfflineActiveDownloadManager$saveAweme$runnable$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1240950iHy c1240950iHy2 = C1240950iHy.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("createFile: fail, ");
            sb4.append(e3.getMessage());
            c1240950iHy2.error("OfflineDownloadManager", StringBuilderCache.release(sb4), null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS203S1100000_27(String str, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS203S1100000_27(String str, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS203S1100000_27(String str, String str2, Function0<? extends R> function0) {
        super(0);
        this.$t = function0;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS203S1100000_27(String str, C1557280qWB c1557280qWB, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1557280qWB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS203S1100000_27(String str, StrategiesCenter strategiesCenter, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = strategiesCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS203S1100000_27(String str, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS203S1100000_27(Runnable runnable, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = runnable;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS203S1100000_27(SeclinkJudge seclinkJudge, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = seclinkJudge;
        this.s0 = str;
    }
}
