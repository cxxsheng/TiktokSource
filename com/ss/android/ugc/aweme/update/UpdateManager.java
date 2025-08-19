package com.ss.android.ugc.aweme.update;

import O.O;
import X.C103K;
import X.C12FD;
import X.C19765312Eu;
import X.C19770712Gw;
import X.C964300b5l;
import X.InterfaceC1314980kDN;
import Y.ACallableS425S0100000_38;
import android.content.ComponentCallbacks2;
import android.os.Build;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.update.HomePageSideBarShowUpdateDotAB;
import com.ss.android.ugc.aweme.update.UpdateInfoModel;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.ss.android.ugc.aweme.update.ab.UpdateDialogUsePizzaStrategyExp;
import com.ss.android.ugc.aweme.update.ab.UpdateGrayCacheExpiredTimeExp;
import com.ss.android.ugc.aweme.update.ab.UpdateIgnoreServerLatencyExp;
import com.ss.android.ugc.aweme.update.storage.UpdateApkInfoManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;

/* loaded from: classes35.dex */
public final class UpdateManager {
    public static final UpdateManager LIZ = new UpdateManager();
    public static final Lazy LIZIZ;
    public static C19765312Eu LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static int LJFF;
    public static int LJI;
    public static boolean LJII;
    public static String LJIIIIZZ;
    public static volatile boolean LJIIIZ;

    public static C964300b5l LIZLLL() {
        C19765312Eu c19765312Eu = LIZJ;
        if (c19765312Eu != null) {
            return c19765312Eu.LIZJ();
        }
        return null;
    }

    public static long LJ() {
        return ((Number) LIZLLL.getValue()).longValue();
    }

    public static String LJFF() {
        C19765312Eu c19765312Eu = LIZJ;
        if (c19765312Eu != null) {
            return c19765312Eu.LJIILIIL();
        }
        return null;
    }

    public static Integer LJI() {
        C19765312Eu c19765312Eu = LIZJ;
        if (c19765312Eu != null) {
            return c19765312Eu.LJII();
        }
        return null;
    }

    public static String LJIIIIZZ() {
        return (String) LJ.getValue();
    }

    public static int LJII() {
        Integer numLJIIIIZZ;
        C19765312Eu c19765312Eu = LIZJ;
        if (c19765312Eu != null && (numLJIIIIZZ = c19765312Eu.LJIIIIZZ()) != null) {
            return numLJIIIIZZ.intValue();
        }
        return 0;
    }

    public static int LJIIIZ() {
        Integer numLJIIJ;
        C19765312Eu c19765312Eu = LIZJ;
        if (c19765312Eu != null && (numLJIIJ = c19765312Eu.LJIIJ()) != null) {
            return numLJIIJ.intValue();
        }
        return 0;
    }

    public static boolean LJIILJJIL() {
        long updateVersionCode = AppContextManager.INSTANCE.getUpdateVersionCode();
        if (LJIIIZ() <= LJII() && updateVersionCode < LJIIIZ()) {
            return true;
        }
        return false;
    }

    public static File LJIIL() {
        try {
            new StringBuilder();
            File file = new File(O.C(LJIIIIZZ(), "/install_dmt.apk"));
            if (file.exists()) {
                return file;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.upd.upd2", "getUpdateApk", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(771));
        LIZIZ = lazy;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(772));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(773));
        boolean z = false;
        LJFF = ((Keva) lazy.getValue()).getInt("download_version", 0);
        LJI = ((Keva) lazy.getValue()).getInt("package_type", 0);
        if (((Keva) lazy.getValue()).getInt("force_update", 0) == 1) {
            z = true;
        }
        LJII = z;
        LJIIIIZZ = "";
    }

    public static String LIZJ() {
        try {
            StringBuilder sb = new StringBuilder();
            String[] strArr = Build.SUPPORTED_ABIS;
            if (strArr.length > 0) {
                int length = strArr.length;
                for (int i = 0; i < length; i++) {
                    sb.append(Build.SUPPORTED_ABIS[i]);
                    if (i != r1.length - 1) {
                        sb.append(", ");
                    }
                }
            } else {
                sb = new StringBuilder(Build.CPU_ABI);
            }
            TextUtils.isEmpty(sb.toString());
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.upd2", "gcpabi", "java/lang/Exception", ProfileManager.VERSION);
            return "unknown";
        }
    }

    public static String LJIIJ() {
        String strLJIILJJIL;
        int i;
        boolean z;
        C19765312Eu c19765312Eu = LIZJ;
        if (c19765312Eu != null && (strLJIILJJIL = c19765312Eu.LJIILJJIL()) != null && strLJIILJJIL.length() != 0) {
            String[] strArr = (String[]) new Regex("\\\\n").split(strLJIILJJIL, 0).toArray(new String[0]);
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                int length = str.length() - 1;
                int i2 = 0;
                boolean z2 = false;
                while (i2 <= length) {
                    if (!z2) {
                        i = i2;
                    } else {
                        i = length;
                    }
                    if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z2) {
                        if (!z) {
                            z2 = true;
                        } else {
                            i2++;
                        }
                    } else if (z) {
                        length--;
                    }
                }
                sb.append(str.subSequence(i2, length + 1).toString());
                sb.append("\n");
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }

    public static String LJIIJJI(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return "内测包";
            }
            if (num.intValue() == 2) {
                return "灰度";
            }
            if (num.intValue() == 3) {
                return "正式";
            }
            return "未知";
        }
        return "未知";
    }

    public final synchronized File LJIILIIL(boolean z) {
        String str;
        int iIntValue;
        if (z) {
            str = "check";
        } else {
            str = "show_dialog";
        }
        boolean z2 = false;
        File file = null;
        try {
            LJIILL(0, str, true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJIIIIZZ());
            sb.append('/');
            sb.append("install_dmt.apk");
            File file2 = new File(StringBuilderCache.release(sb));
            if (!file2.exists()) {
                LJIILL(4, str, true);
                return null;
            }
            if (LJI == 3) {
                iIntValue = 86400000;
            } else {
                iIntValue = ((Number) UpdateGrayCacheExpiredTimeExp.LIZ.getValue()).intValue();
            }
            if (System.currentTimeMillis() - file2.lastModified() >= iIntValue) {
                z2 = true;
            }
            if ((z && LJFF > LJ() && !z2) || (!z && LJFF == LJII() && !z2)) {
                if (!z) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("apk download ready downloadApkVersion:");
                    sb2.append(LJFF);
                    sb2.append(" realVersion:");
                    sb2.append(LJII());
                    sb2.append(" lastModified:");
                    sb2.append(file2.lastModified());
                    UpdateLogKt.LIZ(StringBuilderCache.release(sb2));
                }
                LJIILL(1, str, true);
                file = file2;
            } else if (C12FD.LIZ && z) {
                UpdateLogKt.LIZ("gray apk install dialog showing, can't delete");
                LJIILL(5, str, true);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("apk download expired. need delete downloadVersion:");
                sb3.append(LJFF);
                UpdateLogKt.LIZ(StringBuilderCache.release(sb3));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                LJIILL(2, str, true);
            }
            return file;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.upd.upd2", "gurea2apk", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            LJIILL(3, str, true);
            return null;
        }
    }

    public static boolean LIZIZ(int i, boolean z) {
        if (!((Boolean) UpdateDialogUsePizzaStrategyExp.LIZ.getValue()).booleanValue() || z || i == 0) {
            return false;
        }
        return true;
    }

    public static void LJIILL(int i, String deleteFrom, boolean z) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(deleteFrom, "deleteFrom");
        if (!z) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "delete");
        eventMapBuilderNewBuilder.appendParam("delete_from", deleteFrom);
        eventMapBuilderNewBuilder.appendParam("delete_code", i);
        eventMapBuilderNewBuilder.appendParam("source", LJIIJJI(LJI()));
        Integer numLJI = LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = -10086;
        }
        eventMapBuilderNewBuilder.appendParam("origin_source", iIntValue);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("update", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.update.UpdateManager", "com.ss.android.ugc.aweme.update.UpdateManager", "mobDeleteApk", "(Ljava/lang/String;IZ)V", "0");
        MobClickHelper.flush();
    }

    public static void LJIILLIIL(int i, String str, HashMap map) {
        int iIntValue;
        int iIntValue2;
        InterfaceC1314980kDN interfaceC1314980kDN;
        Integer numLJ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("current_update_version_code", LJ());
        eventMapBuilderNewBuilder.appendParam("download_real_version_code", LJII());
        C19765312Eu c19765312Eu = LIZJ;
        if (c19765312Eu != null && (numLJ = c19765312Eu.LJ()) != null) {
            iIntValue = numLJ.intValue();
        } else {
            iIntValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("force", iIntValue);
        eventMapBuilderNewBuilder.appendParam("version_id", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("interface", "v7");
        eventMapBuilderNewBuilder.appendParam("call_type", i);
        eventMapBuilderNewBuilder.appendParam("source", LJIIJJI(LJI()));
        Integer numLJI = LJI();
        if (numLJI != null) {
            iIntValue2 = numLJI.intValue();
        } else {
            iIntValue2 = -10086;
        }
        eventMapBuilderNewBuilder.appendParam("origin_source", iIntValue2);
        if (map != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("update", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.update.UpdateManager", "com.ss.android.ugc.aweme.update.UpdateManager", "mobUpdate", "(Ljava/lang/String;ILjava/util/HashMap;)V", "0");
        ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof InterfaceC1314980kDN) && (interfaceC1314980kDN = (InterfaceC1314980kDN) currentActivity) != null) {
            if (Intrinsics.areEqual(str, "confirm") || Intrinsics.areEqual(str, "cancel")) {
                boolean zAreEqual = Intrinsics.areEqual(str, "confirm");
                LIZ.getClass();
                interfaceC1314980kDN.r2(Integer.valueOf(LJIIIZ()), zAreEqual);
            }
        }
    }

    public static void LJIJ(int i, long j, String enterMethod, boolean z) {
        int i2;
        int iIntValue;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("old_pkg_version", String.valueOf(LJ()));
        eventMapBuilderNewBuilder.appendParam("new_pkg_version", String.valueOf(LJII()));
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_success", i2);
        eventMapBuilderNewBuilder.appendParam("interface", "v7");
        eventMapBuilderNewBuilder.appendParam("call_type", i);
        eventMapBuilderNewBuilder.appendParam("source", LJIIJJI(LJI()));
        Integer numLJI = LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = -10086;
        }
        eventMapBuilderNewBuilder.appendParam("origin_source", iIntValue);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("update", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.update.UpdateManager", "com.ss.android.ugc.aweme.update.UpdateManager", "mobUpdatePatch", "(Ljava/lang/String;JZI)V", "0");
        MobClickHelper.flush();
    }

    public static void LIZ(UpdateManager updateManager, IBDNetworkTagContextProvider provider, final boolean z, final int i, final boolean z2, int i2) {
        Observable<UpdateInfoModel> observableSubscribeOn;
        Observable<UpdateInfoModel> observableObserveOn;
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        updateManager.getClass();
        Intrinsics.checkNotNullParameter(provider, "provider");
        UpdateLogKt.LJI("request update start", null);
        UpdateCheckApi.LIZ.getClass();
        Observable<UpdateInfoModel> observableLIZ = C19770712Gw.LIZ(C103K.LIZ(), LIZJ(), provider, i);
        if (observableLIZ != null && (observableSubscribeOn = observableLIZ.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new Observer<UpdateInfoModel>() { // from class: X.12Ew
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
                    int iLIZ = C819590Vyk.LIZ(AppContextManager.INSTANCE.getApplicationContext(), e);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("update request error. errorCode:");
                    sb.append(iLIZ);
                    sb.append(" errorMsg:");
                    sb.append(e.getMessage());
                    UpdateLogKt.LJI(StringBuilderCache.release(sb), null);
                    HashMap map = new HashMap();
                    map.put("errorCode", String.valueOf(iLIZ));
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    map.put("errorMsg", message);
                    UpdateManager updateManager2 = UpdateManager.LIZ;
                    int i3 = i;
                    updateManager2.getClass();
                    UpdateManager.LJIILLIIL(i3, "check", map);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }

                @Override // io.reactivex.Observer
                public final void onNext(UpdateInfoModel updateInfoModel) {
                    int iIntValue;
                    boolean z3;
                    long jIntValue;
                    C19765312Eu c19765312Eu;
                    Integer numLJFF;
                    Integer numLJ;
                    Integer numLJ2;
                    UpdateInfoModel t2 = updateInfoModel;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    UpdateLogKt.LJI("update info reach", t2.LJJLIIIJLJLI());
                    UpdateManager updateManager2 = UpdateManager.LIZ;
                    UpdateManager.LIZJ = t2.LJJLIIIJLJLI();
                    UpdateManager updateManager3 = UpdateManager.LIZ;
                    int i3 = i;
                    updateManager3.getClass();
                    UpdateManager.LJIILLIIL(i3, "check", null);
                    C19765312Eu c19765312Eu2 = UpdateManager.LIZJ;
                    boolean z4 = false;
                    if (c19765312Eu2 != null && (numLJ2 = c19765312Eu2.LJ()) != null) {
                        iIntValue = numLJ2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Keva repo = Keva.getRepo("update_version_repo");
                    if (iIntValue == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    UpdateManager.LJII = z3;
                    repo.storeInt("force_update", iIntValue);
                    if (HomePageSideBarShowUpdateDotAB.LIZ()) {
                        UpdateApkInfoManager updateApkInfoManager = UpdateApkInfoManager.LIZ;
                        C19765312Eu c19765312EuLJJLIIIJLJLI = t2.LJJLIIIJLJLI();
                        updateApkInfoManager.getClass();
                        if (c19765312EuLJJLIIIJLJLI != null) {
                            UpdateApkInfoManager.LIZJ = c19765312EuLJJLIIIJLJLI;
                            Task.callInBackground(new ACallableS425S0100000_38(c19765312EuLJJLIIIJLJLI, 9));
                        }
                    }
                    C19765312Eu c19765312Eu3 = UpdateManager.LIZJ;
                    if (c19765312Eu3 != null && (numLJ = c19765312Eu3.LJ()) != null && numLJ.intValue() == 1) {
                        z4 = true;
                    }
                    if (!z4 && (c19765312Eu = UpdateManager.LIZJ) != null && (numLJFF = c19765312Eu.LJFF()) != null) {
                        jIntValue = numLJFF.intValue();
                    } else {
                        jIntValue = 0;
                    }
                    long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(jIntValue, 0L);
                    final boolean z5 = z;
                    final int i4 = i;
                    final boolean z6 = z2;
                    Runnable runnable = new Runnable() { // from class: X.12GN
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:61:0x0172  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                Method dump skipped, instructions count: 641
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C12GN.run():void");
                        }
                    };
                    if (((Boolean) UpdateIgnoreServerLatencyExp.LIZ.getValue()).booleanValue()) {
                        runnable.run();
                        return;
                    }
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "UpdateManager$checkUpdate$1_onNext");
                    transmitHandler.postDelayed(runnable, jCoerceAtLeast * 1000);
                }
            });
        }
    }

    public static void LJIIZILJ(String enterMethod, long j, String pkgType, Long l, boolean z, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(pkgType, "pkgType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("current_update_version_code", LJ());
        eventMapBuilderNewBuilder.appendParam("download_real_version_code", LJII());
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("pkg_type", pkgType);
        eventMapBuilderNewBuilder.appendParam("pkg_size", l);
        eventMapBuilderNewBuilder.appendParam("is_success", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("interface", "v7");
        eventMapBuilderNewBuilder.appendParam("call_type", i);
        eventMapBuilderNewBuilder.appendParam("source", LJIIJJI(LJI()));
        Integer numLJI = LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = -10086;
        }
        eventMapBuilderNewBuilder.appendParam("origin_source", iIntValue);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("update", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.update.UpdateManager", "com.ss.android.ugc.aweme.update.UpdateManager", "mobUpdateDownload", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/Long;ZI)V", "0");
        MobClickHelper.flush();
    }
}
