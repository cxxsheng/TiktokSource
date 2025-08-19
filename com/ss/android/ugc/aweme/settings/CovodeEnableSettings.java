package com.ss.android.ugc.aweme.settings;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("covode_config")
/* loaded from: classes21.dex */
public final class CovodeEnableSettings {
    public static Integer LIZ;
    public static File LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1372));

    public static File LIZ(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        LIZIZ = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "covode_enable");
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.exists()) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.mkdir();
        }
        File file = LIZIZ;
        Intrinsics.checkNotNull(file, "null cannot be cast to non-null type java.io.File");
        return file;
    }
}
