package com.ss.android.ugc.aweme.openplatform.bulletjsb.util;

import X.AbstractC542220L8f;
import X.C14WJ;
import X.C20304614Qf;
import android.graphics.Bitmap;
import android.os.Handler;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.openplatform.bulletjsb.util.CompressTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.ALambdaS47S0200100_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes37.dex */
public final class MultiCompressExecutor$executeTasks$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Handler a;

    public MultiCompressExecutor$executeTasks$1(Handler handler) {
        this.a = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            LinkedList<CompressTask> linkedList = C14WJ.LIZIZ;
            if (!linkedList.isEmpty()) {
                AtomicInteger atomicInteger = C14WJ.LIZ;
                if (atomicInteger.get() < 2048) {
                    final CompressTask compressTaskPoll = linkedList.poll();
                    if (compressTaskPoll != null) {
                        C20304614Qf c20304614Qf = compressTaskPoll.LIZIZ;
                        if (!StringsKt__StringsJVMKt.startsWith$default(c20304614Qf.LIZ, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(c20304614Qf.LIZ, "https://", false, 2, null)) {
                            long jLongValue = ((Number) compressTaskPoll.LIZLLL.getValue()).longValue();
                            atomicInteger.addAndGet((int) jLongValue);
                            new CompressTask(compressTaskPoll.LIZ, compressTaskPoll.LIZIZ, new ALambdaS47S0200100_41(compressTaskPoll, jLongValue, this.a, 1)).LIZ();
                        } else {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c20304614Qf.LIZ);
                            lightenImageRequestBuilderLoad.callerId("studio.compressImage");
                            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                            lightenImageRequestBuilderLoad.download(new AbstractC542220L8f() { // from class: X.14Qg
                                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                                public final void onFailed(Throwable th) {
                                    compressTaskPoll.LIZJ.invoke(null);
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                                public final void onCompleted(File file) {
                                    if (file == null) {
                                        compressTaskPoll.LIZJ.invoke(null);
                                        return;
                                    }
                                    int[] iArrLIZLLL = C540660L2f.LIZLLL(file.getAbsolutePath());
                                    String absolutePath = file.getAbsolutePath();
                                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                    C20304614Qf c20304614Qf2 = new C20304614Qf(absolutePath, iArrLIZLLL[0], iArrLIZLLL[1]);
                                    CompressTask compressTask = compressTaskPoll;
                                    new CompressTask(compressTask.LIZ, c20304614Qf2, compressTask.LIZJ).LIZ();
                                }
                            });
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
