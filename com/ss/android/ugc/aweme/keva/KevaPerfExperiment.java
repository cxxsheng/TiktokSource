package com.ss.android.ugc.aweme.keva;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import kotlin.jvm.internal.Intrinsics;

@ABKey("keva_perf")
/* loaded from: classes3.dex */
public final class KevaPerfExperiment {
    public static final String AB_TYPE_FILE_NAME = "keva_perf_ab_type";

    @Group(isDefault = true, value = "Keva+Aweme SP")
    public static final int DOUBLE = 0;

    @Group("Keva")
    public static final int KEVA = 1;
    public static final int MASK = 255;

    @Group("Aweme SP")
    public static final int SP_AWEME = 3;

    @Group("Origin SP")
    public static final int SP_ORIGIN = 2;
    public static File abTypeValueFile;
    public static final KevaPerfExperiment INSTANCE = new KevaPerfExperiment();
    public static int abTypeValue = -1;

    private final File getFile(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        abTypeValueFile = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, AB_TYPE_FILE_NAME);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.exists()) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.mkdir();
        }
        File file = abTypeValueFile;
        Intrinsics.checkNotNull(file, "null cannot be cast to non-null type java.io.File");
        return file;
    }

    public final boolean isType(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (abTypeValue == -1) {
            if (!getFile(context).exists()) {
                abTypeValue = 0;
            } else {
                try {
                    DataInputStream dataInputStream = new DataInputStream(new FileInputStream(abTypeValueFile));
                    abTypeValue = dataInputStream.readInt() & 255;
                    dataInputStream.close();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.kev.kev13", "isty", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    abTypeValue = 0;
                }
            }
        }
        if (abTypeValue != i) {
            return false;
        }
        return true;
    }
}
