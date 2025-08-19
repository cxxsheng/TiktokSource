package com.bytedance.bdp.bdpbase.ipc;

import X.C2269951DmI;
import X.C2270161Dmd;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Method;

/* loaded from: classes46.dex */
public final class MethodInvoker {
    public final Object LIZ;
    public final Method LIZIZ;
    public final boolean LIZJ;

    public static class MethodInvokeException extends RuntimeException {
        public MethodInvokeException() {
        }

        public MethodInvokeException(Throwable th) {
            super(th);
        }

        public MethodInvokeException(String str) {
            super(str);
        }

        public MethodInvokeException(String str, Throwable th) {
            super(str, th);
        }
    }

    public final void LIZIZ(IpcBaseCallback<?> ipcBaseCallback, Throwable th) {
        BdpLogger.i("IPC_MethodInvoker", "invoker find callback object");
        String strLIZIZ = C2269951DmI.LIZIZ("method_invocation_fail");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Exception occur when invoking method '");
        sb.append(this.LIZIZ.getName());
        sb.append("', exception: {");
        sb.append(C2270161Dmd.LIZJ(th));
        sb.append("}");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("error occur in ");
        sb2.append(strLIZIZ);
        sb2.append(", error message: ");
        sb2.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb2);
        BdpLogger.e("IPC_MethodInvoker", strRelease2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("server catch exception: ");
        sb3.append(strRelease2);
        ipcBaseCallback.onResponse(102, StringBuilderCache.release(sb3), null);
    }

    public MethodInvoker(Object obj, Method method, boolean z) throws SecurityException {
        this.LIZJ = z;
        boolean z2 = C2270161Dmd.LIZ;
        if (obj != null) {
            this.LIZ = obj;
            this.LIZIZ = method;
            method.setAccessible(true);
            return;
        }
        throw new NullPointerException("Target cannot be null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0131  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.bdpbase.ipc.Response<java.lang.Object> LIZ(java.lang.Object[] r19, long r20, boolean r22, boolean r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpbase.ipc.MethodInvoker.LIZ(java.lang.Object[], long, boolean, boolean, java.lang.String):com.bytedance.bdp.bdpbase.ipc.Response");
    }
}
