package com.ss.android.ugc.aweme.update;

import X.C12FB;
import X.C12FJ;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.update.UpdateGrayApkPreDownloadHelper;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.ss.android.ugc.aweme.update.UpdateTokenCertHelper;
import com.ss.android.ugc.aweme.update.ab.UpdateGrayApkInstallDialogPizzaIdExp;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

/* loaded from: classes35.dex */
public final class UpdateGrayApkPreDownloadHelper {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static int LIZJ;
    public static final C12FJ LIZLLL = new C12FB() { // from class: X.12FJ
        @Override // X.C12FB
        public final void onProgress(DownloadInfo downloadInfo) {
        }

        @Override // X.C12FB
        public final void LIZ(DownloadInfo downloadInfo) {
            UpdateGrayApkPreDownloadHelper.LIZ = true;
        }

        @Override // X.C12FB
        public final void LIZIZ(DownloadInfo downloadInfo) {
            UpdateGrayApkPreDownloadHelper.LIZ = false;
        }

        @Override // X.C12FB
        public final void onSuccessed(DownloadInfo downloadInfo) {
            UpdateGrayApkPreDownloadHelper.LIZ = false;
            if (UpdateGrayApkPreDownloadHelper.LIZIZ) {
                UpdateGrayApkPreDownloadHelper.LIZIZ = false;
                UpdateManager.LIZ.getClass();
                File fileLJIIL = UpdateManager.LJIIL();
                if (fileLJIIL != null) {
                    UpdateTokenCertHelper updateTokenCertHelper = UpdateTokenCertHelper.LIZ;
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    int i = UpdateGrayApkPreDownloadHelper.LIZJ;
                    updateTokenCertHelper.getClass();
                    UpdateTokenCertHelper.LIZIZ(applicationContext, fileLJIIL, i, false);
                }
            }
        }
    };
    public static final String LJ = (String) UpdateGrayApkInstallDialogPizzaIdExp.LIZ.getValue();
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS337S0000000_39.get$arr$(770));
}
