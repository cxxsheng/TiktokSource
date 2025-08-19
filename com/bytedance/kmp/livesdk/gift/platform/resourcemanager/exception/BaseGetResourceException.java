package com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception;

import X.C21215217tT;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes32.dex */
public class BaseGetResourceException extends RuntimeException {
    public C21215217tT mRequest;

    public final C21215217tT getResourceRequest() {
        return this.mRequest;
    }

    public final long getId() {
        return this.mRequest.LIZ;
    }

    @Override // java.lang.Throwable
    public String toString() {
        String string = super.toString();
        Throwable cause = getCause();
        if (cause != null && cause != this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("\n     ");
            sb.append(string);
            sb.append("\n     ");
            sb.append(cause);
            sb.append("\n     ");
            return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a2  */
    @Override // java.lang.Throwable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getMessage() {
        /*
            r15 = this;
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            X.17tT r1 = r15.mRequest
            r0.append(r1)
            java.lang.String r1 = "\navailable disk space:"
            r0.append(r1)
            java.io.File r1 = android.os.Environment.getDataDirectory()
            java.lang.String r2 = r1.getPath()
            java.lang.String r1 = "getPath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            android.os.StatFs r10 = new android.os.StatFs
            r10.<init>(r2)
            long r4 = r10.getBlockSizeLong()
            r3 = 104012(0x1964c, float:1.45752E-40)
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r10)
            if (r1 != 0) goto La2
            r2 = 0
            java.lang.Object[] r11 = new java.lang.Object[r2]
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r10, r11)
            if (r1 != 0) goto La2
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r1 = "()J"
            r13.<init>(r2, r1)
            r1 = -1215159688(0xffffffffb7922278, float:-1.7420607E-5)
            r13.setHashTokenValue(r1)
            r1 = 1
            r13.psm = r1
            r7 = 104012(0x1964c, float:1.45752E-40)
            java.lang.String r8 = "android/os/StatFs"
            java.lang.String r9 = "getAvailableBlocksLong"
            java.lang.String r12 = "long"
            com.bytedance.helios.statichook.api.Result r2 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r1 = r2.isIntercept()
            if (r1 == 0) goto L91
            java.lang.String r8 = "android/os/StatFs"
            java.lang.String r9 = "getAvailableBlocksLong"
            java.lang.Object r12 = r2.getReturnValue()
            r14 = 0
            r6.postInvoke(r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.Object r1 = r2.getReturnValue()
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
        L74:
            long r1 = r1 * r4
            r3 = 1024(0x400, float:1.435E-42)
            long r3 = (long) r3
            long r1 = r1 / r3
            r0.append(r1)
            java.lang.String r1 = "KB\n"
            r0.append(r1)
            java.lang.String r1 = super.getMessage()
            if (r1 != 0) goto L89
            java.lang.String r1 = ""
        L89:
            r0.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            return r0
        L91:
            long r1 = r10.getAvailableBlocksLong()
            java.lang.String r8 = "android/os/StatFs"
            java.lang.String r9 = "getAvailableBlocksLong"
            java.lang.Long r12 = java.lang.Long.valueOf(r1)
            r14 = 1
            r6.postInvoke(r7, r8, r9, r10, r11, r12, r13, r14)
            goto L74
        La2:
            long r1 = r10.getAvailableBlocksLong()
            goto L74
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.BaseGetResourceException.getMessage():java.lang.String");
    }

    public BaseGetResourceException(C21215217tT request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.mRequest = request;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseGetResourceException(String str, C21215217tT request) {
        super(str);
        Intrinsics.checkNotNullParameter(request, "request");
        this.mRequest = request;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseGetResourceException(String str, Throwable th, C21215217tT request) {
        super(str, th);
        Intrinsics.checkNotNullParameter(request, "request");
        this.mRequest = request;
    }
}
