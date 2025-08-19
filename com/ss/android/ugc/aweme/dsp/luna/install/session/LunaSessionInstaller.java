package com.ss.android.ugc.aweme.dsp.luna.install.session;

import X.C12P3;
import X.C12P4;
import X.C12PO;
import X.C19806612Ur;
import X.C19806712Us;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import android.net.Uri;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.user_export_api.IUserExportService;
import com.ss.android.ugc.aweme.user_export_impl.UserExportService;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LunaSessionInstaller {
    public static DownloadInfo LIZ;
    public static String LIZIZ;
    public static C12P3 LIZJ;
    public static C12P4 LIZLLL;

    public static void LIZ() {
        IUserExportService iUserExportServiceLIZJ;
        Uri.Builder builderBuildUpon = Uri.parse("luna://luna.com/playing").buildUpon();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(builderBuildUpon.build());
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadUtils.LJIIIZ(intent);
        C19806612Ur c19806612Ur = new C19806612Ur(AppContextManager.INSTANCE.getApplicationContext());
        c19806612Ur.LIZLLL = intent;
        C19806712Us c19806712UsLIZIZ = c19806612Ur.LIZIZ();
        ExecutorService executorService = UserExportService.LIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUserExportService.class, false);
        if (serviceFromMap != null) {
            iUserExportServiceLIZJ = (IUserExportService) serviceFromMap;
        } else {
            iUserExportServiceLIZJ = UserExportService.LIZJ();
        }
        iUserExportServiceLIZJ.LIZIZ(c19806712UsLIZIZ, AFLambdaS397S0000000_39.get$arr$(206));
    }

    public static void LIZIZ(C12P3 brReceiver) {
        Intrinsics.checkNotNullParameter(brReceiver, "brReceiver");
        try {
            C12PO.LIZIZ.d("SessionInstall,releaseBRReceiver", null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(AppContextManager.INSTANCE.getApplicationContext(), brReceiver);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.lun.ins.ses.lun1", "relbrrec4", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZJ(C12P4 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            C12PO.LIZIZ.d("SessionInstall,releaseCallback", null);
            AppContextManager.INSTANCE.getApplicationContext().getPackageManager().getPackageInstaller().unregisterSessionCallback(callback);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.lun.ins.ses.lun1", "relcalbac", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZLLL(PackageInstaller.Session session, File file) throws IOException {
        FileInputStream fileInputStream;
        int i;
        OutputStream outputStreamOpenWrite = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                outputStreamOpenWrite = session.openWrite("base", 0L, file.length());
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
            outputStreamOpenWrite = null;
        }
        try {
            if (Build.VERSION.SDK_INT < 28) {
                i = 4096;
            } else {
                i = 1048576;
            }
            byte[] bArr = new byte[i];
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 == -1) {
                    break;
                } else {
                    outputStreamOpenWrite.write(bArr, 0, i2);
                }
            }
            outputStreamOpenWrite.flush();
            session.fsync(outputStreamOpenWrite);
            try {
                outputStreamOpenWrite.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.ins.ses.lun1", "wrfitses", "java/lang/Exception", ProfileManager.VERSION);
            }
            try {
                fileInputStream.close();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.lun.ins.ses.lun1", "wrfitses", "java/lang/Exception", ProfileManager.VERSION);
            }
        } catch (Throwable th3) {
            th = th3;
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.lun.ins.ses.lun1", "wrfitses", "java/lang/Throwable", ProfileManager.VERSION);
                throw th;
            } catch (Throwable th4) {
                if (outputStreamOpenWrite != null) {
                    try {
                        outputStreamOpenWrite.close();
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ds.lun.ins.ses.lun1", "wrfitses", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ds.lun.ins.ses.lun1", "wrfitses", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                try {
                    session.abandon();
                    throw th4;
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ds.lun.ins.ses.lun1", "wrfitses", "java/lang/Exception", ProfileManager.VERSION);
                    throw th4;
                }
            }
        }
    }
}
