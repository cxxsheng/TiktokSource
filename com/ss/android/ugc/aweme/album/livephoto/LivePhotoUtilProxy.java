package com.ss.android.ugc.aweme.album.livephoto;

import O.O;
import X.C0H5K;
import X.C1789760wZ9;
import X.C1868270ybm;
import X.C19865312hE;
import X.C2268221DjV;
import X.C683000Qjv;
import X.InterfaceC682990Qju;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

/* loaded from: classes9.dex */
public final class LivePhotoUtilProxy {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(91));

    public static ReentrantLock LIZJ() {
        return (ReentrantLock) LIZ.getValue();
    }

    public static boolean LIZ() {
        if (!LIZLLL(C2268221DjV.LIZIZ())) {
            return false;
        }
        if (C19865312hE.LJ()) {
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.liv219.LivePhotoUtilProxy", "isHyperOs", "java/lang/Throwable", ProfileManager.VERSION);
                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                c1868270ybm.LJFF("album_livephoto", O.C("[isHyperOs] call failed! error msg:", th.getMessage(), ". "));
                c1868270ybm.LJI("album_livephoto", th);
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(th, "LivePhotoUtil#isHyperOs");
            }
            if (C0H5K.LIZIZ("ro.miui.ui.version.code", 816) < 816) {
                return false;
            }
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(C2268221DjV.LIZIZ().getPackageManager(), "com.miui.gallery", 0);
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                    if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode <= 407621) {
                        return false;
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.al.liv219.LivePhotoUtilProxy", "isMiuiGallerySupport", "java/lang/Throwable", ProfileManager.VERSION);
                C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
                c1868270ybm2.LJFF("album_livephoto", O.C("[isHyperOs] call failed! error msg:", th2.getMessage(), ". "));
                c1868270ybm2.LJI("album_livephoto", th2);
                CreativeMonitorExperiment creativeMonitorExperiment2 = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(th2, "LivePhotoUtil#isMiuiGallerySupport");
            }
        } else if (C19865312hE.LIZLLL() && (!C19865312hE.LIZLLL() || Build.VERSION.SDK_INT < 26)) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(String str) {
        try {
            InterfaceC682990Qju interfaceC682990Qju = C1789760wZ9.LIZ;
            if (interfaceC682990Qju != null) {
                return interfaceC682990Qju.LIZLLL(str);
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.liv219.LivePhotoUtilProxy", "isLivephoto", "java/lang/Throwable", ProfileManager.VERSION);
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            c1868270ybm.LJFF("album_livephoto", O.C("[isLivePhoto] parse path:", str, " error! reason:", th.getMessage(), ". "));
            c1868270ybm.LJI("album_livephoto", th);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "LivePhotoUtil#isLivePhoto");
            return false;
        }
    }

    public static boolean LIZLLL(Context context) {
        if (context == null) {
            try {
                context = C2268221DjV.LIZIZ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.liv219.LivePhotoUtilProxy", "isDeviceSupportLivephoto", "java/lang/Throwable", ProfileManager.VERSION);
                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                c1868270ybm.LJFF("album_livephoto", "[isDeviceSupportLivePhoto] failed! msg:" + th.getMessage() + '.');
                c1868270ybm.LJI("album_livephoto", th);
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(th, "LivePhotoUtil#isDeviceSupportLivePhoto");
                return false;
            }
        }
        InterfaceC682990Qju interfaceC682990Qju = C1789760wZ9.LIZ;
        if (interfaceC682990Qju != null) {
            if (context != null) {
                interfaceC682990Qju.setContext(context);
            }
            return interfaceC682990Qju.LIZIZ();
        }
        return false;
    }

    public static Pair LIZIZ(C683000Qjv c683000Qjv, String str) {
        int iLIZ;
        try {
            InterfaceC682990Qju interfaceC682990Qju = C1789760wZ9.LIZ;
            if (interfaceC682990Qju == null) {
                iLIZ = -112;
            } else {
                iLIZ = interfaceC682990Qju.LIZ(c683000Qjv, str);
            }
            return TuplesKt.to(Integer.valueOf(iLIZ), null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.liv219.LivePhotoUtilProxy", "enc", "java/lang/Throwable", ProfileManager.VERSION);
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[encodeLivePhoto] image:");
            sb.append(c683000Qjv.LIZ);
            sb.append(" video:");
            sb.append(c683000Qjv.LIZIZ);
            sb.append(" output:");
            sb.append(str);
            sb.append(" failed! error msg:");
            sb.append(th.getMessage());
            sb.append(". ");
            c1868270ybm.LJFF("album_livephoto", StringBuilderCache.release(sb));
            c1868270ybm.LJI("album_livephoto", th);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "LivePhotoUtil#decode");
            return TuplesKt.to(-1, th.getMessage());
        }
    }

    public static boolean LJ(Context context, Uri uri) {
        try {
            InterfaceC682990Qju interfaceC682990Qju = C1789760wZ9.LIZ;
            if (interfaceC682990Qju != null) {
                interfaceC682990Qju.setContext(context);
                return interfaceC682990Qju.LJ(uri);
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.liv219.LivePhotoUtilProxy", "isLivephoto", "java/lang/Throwable", ProfileManager.VERSION);
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            c1868270ybm.LJFF("album_livephoto", "[isLivePhoto] parse uri:" + uri + " error! reason:" + th.getMessage() + ". ");
            c1868270ybm.LJI("album_livephoto", th);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "LivePhotoUtil#isLivePhoto");
            return false;
        }
    }
}
