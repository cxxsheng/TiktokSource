package com.ss.android.ugc.aweme.keva;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

@ABKey("keva_gpo_opt")
/* loaded from: classes21.dex */
public final class KevaGpoOpt {

    @Group(isDefault = true, value = "关闭优化")
    public static final boolean ENABLE = false;
    public static final String KEVA_PGO_FILE_NAME = "keva_use_pgo_opt";
    public static File recordFile;
    public static final KevaGpoOpt INSTANCE = new KevaGpoOpt();

    @Group("开启优化")
    public static final boolean VALUE = true;

    public final boolean getENABLE() {
        return ENABLE;
    }

    public final boolean getVALUE() {
        return VALUE;
    }

    public final File getFile(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        recordFile = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, KEVA_PGO_FILE_NAME);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.exists()) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.mkdir();
        }
        File file = recordFile;
        Intrinsics.checkNotNull(file, "null cannot be cast to non-null type java.io.File");
        return file;
    }

    public final void store(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: com.ss.android.ugc.aweme.keva.KevaGpoOpt.store.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "keva_gpo_opt", 31744, false);
                try {
                    DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(KevaGpoOpt.INSTANCE.getFile(context)));
                    dataOutputStream.writeBoolean(booleanValue);
                    dataOutputStream.close();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("keva set keva_gpo_opt: ");
                    sb.append(booleanValue);
                    StringBuilderCache.release(sb);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.kev.KevaGpoOpt$store$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }, 3L, TimeUnit.SECONDS);
    }

    public final boolean obtain(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = ENABLE;
        if (!getFile(context).exists()) {
            return z;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(recordFile));
            z = dataInputStream.readBoolean();
            dataInputStream.close();
            return z;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.kev.KevaGpoOpt", "obt", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return z;
        }
    }
}
