package com.ss.android.ugc.aweme.album.ilasdk;

import X.C0TRM;
import X.C1278650jGm;
import X.C1776050wD2;
import X.C1776160wDD;
import X.C1776240wDL;
import X.C1867630yak;
import X.C1867640yal;
import X.C1867820yb3;
import X.C1G59;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C530450KkS;
import X.C765500Tth;
import android.app.Application;
import android.os.Build;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.DeviceInfo;
import com.bytedance.ilasdk.jni.PermissionState;
import com.bytedance.ilasdk.jni.Scan;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.album.ilasdk.callback.ComplianceILAReadExif;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes30.dex */
public final class ILASDKInitializer {
    public static boolean LIZIZ;
    public static final ILASDKInitializer LIZ = new ILASDKInitializer();
    public static long LIZJ = System.currentTimeMillis();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(92));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(173));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(80));

    public static SharedFlow LIZ() {
        return (SharedFlow) LJ.getValue();
    }

    public static void LIZJ() {
        Object objCreateFailure;
        try {
            C1776050wD2.LIZ.getClass();
            Field[] declaredFields = ILASDKImpl.class.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            int length = declaredFields.length;
            int i = 0;
            while (true) {
                objCreateFailure = null;
                if (i >= length) {
                    break;
                }
                Field field = declaredFields[i];
                if (Intrinsics.areEqual(field.getType(), Scan.class)) {
                    field.setAccessible(true);
                    ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
                    iLASDKImpl.getClass();
                    Object obj = field.get(iLASDKImpl);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.ilasdk.jni.Scan");
                    ((Scan) obj).UpdateReadAssetLatLng(ComplianceILAReadExif.LIZ);
                    objCreateFailure = Unit.INSTANCE;
                    break;
                }
                i++;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.ila.ila3", "ureaass1lat1lndel2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1776240wDL.LIZJ.LJII(thM1869exceptionOrNullimpl);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v21, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r2v45, types: [T, java.lang.Boolean] */
    public final synchronized void LIZIZ() {
        PermissionState state;
        if (LIZIZ) {
            C1776240wDL.LIZJ.LIZJ();
            return;
        }
        C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[init] start init ilasdk call from:");
        sb.append(Log.getStackTraceString(new RuntimeException("call init!")));
        c1776240wDL.LIZ(StringBuilderCache.release(sb));
        C2317371Fga.LJ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1776160wDD c1776160wDD = (C1776160wDD) ILASDKConfigHelper.LIZIZ.getValue();
        LIZJ = jCurrentTimeMillis;
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        String strValueOf = String.valueOf(C765500Tth.LIZ());
        ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).getClass();
        String appName = AppContextManager.INSTANCE.getAppName();
        Intrinsics.checkNotNullExpressionValue(appName, "getAppName(...)");
        String strLIZIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAppVersion(...)");
        ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).getClass();
        String serverDeviceId = TeaAgent.getServerDeviceId();
        Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getDeviceId(...)");
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String DEVICE = Build.DEVICE;
        Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
        String path = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()), "effectmodel").getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        boolean zLIZ = c1776160wDD.LIZ();
        int iLIZJ = c1776160wDD.LIZJ();
        int iLJII = c1776160wDD.LJII();
        int iLIZIZ = c1776160wDD.LIZIZ();
        int iLJI = c1776160wDD.LJI();
        int iLJFF = c1776160wDD.LJFF();
        boolean zLJ = c1776160wDD.LJ();
        boolean zLIZLLL = c1776160wDD.LIZLLL();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.TRUE;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        C1867820yb3 c1867820yb3 = new C1867820yb3(applicationLIZIZ, strValueOf, appName, strLIZIZ, serverDeviceId, MODEL, DEVICE, path, zLIZ, iLIZJ, iLJII, iLIZIZ, iLJI, iLJFF, zLJ, zLIZLLL, ((Boolean) callScope.getCallResult().value).booleanValue());
        LIZ.getClass();
        c1867820yb3.LJIJ = (ILASDKInitializer$downloadCallback$2$1) LIZLLL.getValue();
        c1867820yb3.LJIJI = ILASDKLoggerImpl.LIZ;
        c1867820yb3.LJIJJ = ILASDKMobHelper.LIZ;
        c1867820yb3.LJIJJLI = C1278650jGm.LIZ;
        C1776050wD2.LIZ.getClass();
        ILASDKImpl.LJII(c1867820yb3);
        C1867640yal c1867640yal = (C1867640yal) ILASDKConfigHelper.LIZJ.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[init] configModel:");
        sb2.append(GsonProtectorUtils.toJson(CukaieManifest.LJ(), c1776160wDD));
        c1776240wDL.LIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[init] deviceInfoModel:");
        sb3.append(GsonProtectorUtils.toJson(CukaieManifest.LJ(), c1867640yal));
        c1776240wDL.LIZ(StringBuilderCache.release(sb3));
        DeviceInfo threshold = C1867630yak.LIZ(c1867640yal);
        Intrinsics.checkNotNullParameter(threshold, "threshold");
        Scan scan = ILASDKImpl.LJIIIIZZ;
        if (scan != null) {
            scan.UpdateThresholdValue(threshold);
            if (C0TRM.LJII()) {
                state = PermissionState.Enable;
            } else {
                state = PermissionState.Disable;
            }
            Intrinsics.checkNotNullParameter(state, "state");
            Scan scan2 = ILASDKImpl.LJIIIIZZ;
            if (scan2 != null) {
                scan2.UpdatePermissionState(state);
                EventBusWrapper.register(ComplianceEventListener.LIZ);
                C1G59.LJIILIIL(C530450KkS.LIZIZ, "[ComplianceEventListener] registerListeners!");
                LIZJ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[init] init success cost:");
                sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
                c1776240wDL.LJIIJ(StringBuilderCache.release(sb4));
                LIZIZ = true;
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ILASDKInitializer$init$1(null), 2, null);
                return;
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }
}
