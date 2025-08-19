package com.bytedance.bdp.appbase.strategy;

import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public final class StrategyPictureUtil {
    public static final StrategyPictureUtil INSTANCE = new StrategyPictureUtil();

    public static File formatPic$default(StrategyPictureUtil strategyPictureUtil, Context context, Bitmap bitmap, boolean z, String str, long j, int i, Object obj) {
        boolean z2;
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            j = 30000;
        }
        strategyPictureUtil.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (bitmap != null && !bitmap.isRecycled()) {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append('_');
                sb.append(UUID.randomUUID());
                str = StringBuilderCache.release(sb);
            }
            try {
                if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.exists()) {
                    fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.mkdir();
                }
                final File fileCreateTempFile = File.createTempFile(str, ".jpeg", fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir);
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileCreateTempFile));
                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, bufferedOutputStream);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                if (z) {
                    final Ref.LongRef longRef = new Ref.LongRef();
                    longRef.element = j;
                    if (j <= 0) {
                        longRef.element = 30000L;
                    }
                    BdpPool.postLogic(longRef.element, new Runnable() { // from class: X.02IL
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (fileCreateTempFile.exists()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileCreateTempFile);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(longRef.element / 1000);
                                    sb2.append("秒后，自动删除临时截图文件 = ");
                                    sb2.append(fileCreateTempFile.getAbsoluteFile());
                                    BdpLogger.i("StrategyPictureUtil", StringBuilderCache.release(sb2));
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.bd.app.str.StrategyPictureUtil$formatPic$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                BdpLogger.e("StrategyPictureUtil", th);
                            }
                        }
                    });
                }
                return fileCreateTempFile;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.app.str.str56", "forpic", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("StrategyPictureUtil", "");
            }
        }
        return null;
    }
}
