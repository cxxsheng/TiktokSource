package com.ss.android.ugc.aweme.album.livephoto;

import O.O;
import X.C1868270ybm;
import X.C1A31;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

/* loaded from: classes9.dex */
public final class MotionPhotoUtilProxy {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(92));

    public static boolean LIZIZ(String str) {
        boolean zLIZLLL = false;
        if (str == null) {
            return false;
        }
        try {
            zLIZLLL = ((C1A31) LIZ.getValue()).LIZLLL(str);
            return zLIZLLL;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.liv219.MotionPhotoUtilProxy", "isMotionPhoto", "java/lang/Throwable", ProfileManager.VERSION);
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            c1868270ybm.LJFF("album_livephoto", O.C("[isLivePhoto] parse path:", str, " error! reason:", th.getMessage(), ". "));
            c1868270ybm.LJI("album_livephoto", th);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "MotionPhotoUtilProxy#isLivePhoto");
            return zLIZLLL;
        }
    }

    public static boolean LIZ(Uri uri) {
        boolean zLJ = false;
        if (uri == null) {
            return false;
        }
        try {
            zLJ = ((C1A31) LIZ.getValue()).LJ(uri);
            return zLJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.liv219.MotionPhotoUtilProxy", "isMotionPhoto", "java/lang/Throwable", ProfileManager.VERSION);
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            c1868270ybm.LJFF("album_livephoto", "[isLivePhoto] parse uri:" + uri + " error! reason:" + th.getMessage() + ". ");
            c1868270ybm.LJI("album_livephoto", th);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "MotionPhotoUtilProxy#isLivePhoto");
            return zLJ;
        }
    }
}
