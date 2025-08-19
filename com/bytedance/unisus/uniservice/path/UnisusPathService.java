package com.bytedance.unisus.uniservice.path;

import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class UnisusPathService {
    private final native void nativeInitPaths(String str, String str2, String str3, String str4);

    public UnisusPathService(final Context context) {
        UnisusPathHelper unisusPathHelper = UnisusPathHelper.INSTANCE;
        File stableDir = unisusPathHelper.getStableDir(context);
        stableDir.mkdirs();
        File tempDir = unisusPathHelper.getTempDir(context);
        tempDir.mkdirs();
        File filesDir = unisusPathHelper.getFilesDir(context);
        File externalCacheDir = unisusPathHelper.getExternalCacheDir(context);
        String absolutePath = stableDir.getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(absolutePath, "stableDir.absolutePath");
        String absolutePath2 = tempDir.getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(absolutePath2, "tempDirPath.absolutePath");
        String absolutePath3 = filesDir.getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(absolutePath3, "filesDir.absolutePath");
        String absolutePath4 = externalCacheDir.getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(absolutePath4, "externalCacheDir.absolutePath");
        nativeInitPaths(absolutePath, absolutePath2, absolutePath3, absolutePath4);
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.bytedance.unisus.uniservice.path.UnisusPathService.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UnisusPathHelper.INSTANCE.clearUselessTempDirs(context);
            }
        }));
    }
}
