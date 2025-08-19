package com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info;

import X.C468370IIe;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes3.dex */
public final class UploadThirdAppInfoManager {
    public static final UploadThirdAppInfoManager LIZ = new UploadThirdAppInfoManager();
    public static final Mutex LIZIZ = MutexKt.Mutex$default(false, 1, null);

    public static String LIZ(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1365484144);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public static Enumeration LIZIZ(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(1365484144);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    public static Enumeration LIZJ() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(1365484144);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static void LJI() {
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        Context context = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(completableJobJob$default)), null, null, new UploadThirdAppInfoManager$uploadDataFromLocalCache$1(new C468370IIe(context), completableJobJob$default, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003b -> B:17:0x003c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.ValidateInfo LIZLLL(android.content.Context r21) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager.LIZLLL(android.content.Context):com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.ValidateInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0053 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(int r7, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$retryFunction$1
            if (r0 == 0) goto L56
            r5 = r9
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$retryFunction$1 r5 = (com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$retryFunction$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L56
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r0 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r3 = 0
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L5c
            int r1 = r5.I$1
            int r7 = r5.I$0
            java.lang.Object r8 = r5.L$0
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            kotlin.ResultKt.throwOnFailure(r0)
        L2b:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3d
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            return r0
        L38:
            kotlin.ResultKt.throwOnFailure(r0)
            r1 = 0
            goto L3f
        L3d:
            int r1 = r1 + 1
        L3f:
            if (r1 >= r7) goto L64
            int r0 = r1 + 1
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r5.L$0 = r8
            r5.I$0 = r7
            r5.I$1 = r1
            r5.label = r2
            java.lang.Object r0 = r8.invoke(r0, r5)
            if (r0 != r4) goto L2b
            return r4
        L56:
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$retryFunction$1 r5 = new com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$retryFunction$1
            r5.<init>(r6, r9)
            goto L12
        L5c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L64:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager.LJ(int, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008f  */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlin.coroutines.CoroutineContext] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(kotlinx.coroutines.CompletableJob r9, X.C468370IIe r10, com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoRequestBody r11, int r12, boolean r13, kotlin.coroutines.Continuation r14) {
        /*
            r8 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$uploadData$1
            if (r0 == 0) goto L8f
            r4 = r14
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$uploadData$1 r4 = (com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$uploadData$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L8f
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r7 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 3
            r6 = 2
            r1 = 1
            r5 = 0
            if (r0 == 0) goto L3e
            if (r0 == r1) goto L2a
            if (r0 != r6) goto L96
            kotlin.ResultKt.throwOnFailure(r7)
        L27:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2a:
            int r12 = r4.I$0
            java.lang.Object r11 = r4.L$3
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoRequestBody r11 = (com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoRequestBody) r11
            java.lang.Object r10 = r4.L$2
            X.0IIe r10 = (X.C468370IIe) r10
            java.lang.Object r9 = r4.L$1
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            java.lang.Object r1 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5a
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$uploadData$uploadSuccess$1 r0 = new com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$uploadData$uploadSuccess$1
            r0.<init>(r9, r11, r13, r5)
            r4.L$0 = r8
            r4.L$1 = r9
            r4.L$2 = r10
            r4.L$3 = r11
            r4.I$0 = r12
            r4.label = r1
            java.lang.Object r7 = r8.LJ(r2, r0, r4)
            if (r7 != r3) goto L59
            return r3
        L59:
            r1 = r8
        L5a:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r0 = r7.booleanValue()
            if (r0 != 0) goto L9e
            if (r12 >= r2) goto L9e
            int r2 = r12 + 1
            r4.L$0 = r5
            r4.L$1 = r5
            r4.L$2 = r5
            r4.L$3 = r5
            r4.label = r6
            r1.getClass()
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            kotlin.coroutines.CoroutineContext r1 = r0.plus(r9)
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$saveDataToLocalCache$2 r0 = new com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$saveDataToLocalCache$2
            r0.<init>(r10, r2, r11, r5)
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 == r0) goto L8c
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L8c:
            if (r1 != r3) goto L27
            return r3
        L8f:
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$uploadData$1 r4 = new com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$uploadData$1
            r4.<init>(r8, r14)
            goto L12
        L96:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L9e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager.LJFF(kotlinx.coroutines.CompletableJob, X.0IIe, com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoRequestBody, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
