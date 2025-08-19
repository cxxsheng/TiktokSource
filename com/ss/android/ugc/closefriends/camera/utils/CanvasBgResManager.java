package com.ss.android.ugc.closefriends.camera.utils;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes2.dex */
public final class CanvasBgResManager implements CoroutineScope {
    public static volatile Job c;
    public static volatile boolean d;
    public static final CanvasBgResManager a = new CanvasBgResManager();
    public static final CopyOnWriteArrayList<String> b = new CopyOnWriteArrayList<>();
    public static final CoroutineContext e = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return e;
    }

    public static boolean LIZ() {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (!d || (copyOnWriteArrayList = b) == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        return true;
    }

    public final void LIZJ(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
        sb.append("/brush/bg_color");
        String strRelease = StringBuilderCache.release(sb);
        if (c != null && new File(strRelease).exists()) {
            return;
        }
        synchronized (this) {
            if (c != null && new File(strRelease).exists()) {
                return;
            }
            b.clear();
            c = BuildersKt__Builders_commonKt.launch$default(a, null, null, new CanvasBgResManager$loadBgResInternal$1$1(context, strRelease, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(android.content.Context r6, kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager$loadBgRes$1
            if (r0 == 0) goto L46
            r4 = r7
            com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager$loadBgRes$1 r4 = (com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager$loadBgRes$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L46
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L25
            if (r0 != r1) goto L4c
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            java.util.concurrent.CopyOnWriteArrayList<java.lang.String> r0 = com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager.b
            return r0
        L25:
            kotlin.ResultKt.throwOnFailure(r3)
            kotlinx.coroutines.Job r0 = com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager.c
            if (r0 != 0) goto L2f
            r5.LIZJ(r6)
        L2f:
            kotlinx.coroutines.Job r0 = com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager.c
            if (r0 == 0) goto L22
            boolean r0 = r0.isCompleted()
            if (r0 != 0) goto L22
            kotlinx.coroutines.Job r0 = com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager.c
            if (r0 == 0) goto L22
            r4.label = r1
            java.lang.Object r0 = r0.join(r4)
            if (r0 != r2) goto L22
            return r2
        L46:
            com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager$loadBgRes$1 r4 = new com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager$loadBgRes$1
            r4.<init>(r5, r7)
            goto L12
        L4c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager.LIZIZ(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
