package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.C415800GBz;
import X.InterfaceC415660GBl;
import X.InterfaceC415770GBw;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.api.preconnect.IPreConnectModel;
import com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes2.dex */
public final class PreConnectServiceKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(173));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(174));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<PreConnectServiceKt$PreConnectService$2.AnonymousClass1>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ AnonymousClass1 invoke() {
            return new AnonymousClass1();
        }

        /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2$1, reason: invalid class name */
        public static final class AnonymousClass1 implements InterfaceC415660GBl {
            public volatile InterfaceC415660GBl a;

            /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
            /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super X.InterfaceC415660GBl> r6) {
                /*
                    r5 = this;
                    boolean r0 = r6 instanceof com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2$1$proxy$1
                    if (r0 == 0) goto L69
                    r4 = r6
                    com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2$1$proxy$1 r4 = (com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2$1$proxy$1) r4
                    int r2 = r4.label
                    r1 = -2147483648(0xffffffff80000000, float:-0.0)
                    r0 = r2 & r1
                    if (r0 == 0) goto L69
                    int r2 = r2 - r1
                    r4.label = r2
                L12:
                    java.lang.Object r3 = r4.result
                    java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r0 = r4.label
                    r1 = 1
                    if (r0 == 0) goto L50
                    if (r0 != r1) goto L6f
                    java.lang.Object r2 = r4.L$1
                    com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2$1 r2 = (com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2.AnonymousClass1) r2
                    java.lang.Object r1 = r4.L$0
                    com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2$1 r1 = (com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2.AnonymousClass1) r1
                    kotlin.ResultKt.throwOnFailure(r3)
                L2a:
                    java.lang.Boolean r3 = (java.lang.Boolean) r3
                    boolean r0 = r3.booleanValue()
                    if (r0 == 0) goto L47
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt.LIZIZ
                    java.lang.Object r0 = r0.getValue()
                    com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler r0 = (com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler) r0
                L3a:
                    r2.a = r0
                L3c:
                    X.0GBl r0 = r1.a
                    if (r0 != 0) goto L46
                    java.lang.String r0 = "proxyPreConnectService"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    r0 = 0
                L46:
                    return r0
                L47:
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt.LIZ
                    java.lang.Object r0 = r0.getValue()
                    X.0GBh r0 = (X.C415620GBh) r0
                    goto L3a
                L50:
                    kotlin.ResultKt.throwOnFailure(r3)
                    X.0GBl r0 = r5.a
                    if (r0 != 0) goto L67
                    r4.L$0 = r5
                    r4.L$1 = r5
                    r4.label = r1
                    java.lang.Object r3 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment.LIZIZ(r4)
                    if (r3 != r2) goto L64
                    return r2
                L64:
                    r1 = r5
                    r2 = r5
                    goto L2a
                L67:
                    r1 = r5
                    goto L3c
                L69:
                    com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2$1$proxy$1 r4 = new com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2$1$proxy$1
                    r4.<init>(r5, r6)
                    goto L12
                L6f:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2.AnonymousClass1.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // X.InterfaceC415660GBl
            public final void LIZIZ(long j, IPreConnectModel.LaunchType launchType) {
                Intrinsics.checkNotNullParameter(launchType, "launchType");
                C415800GBz.LIZ(C415800GBz.b, Dispatchers.getUnconfined(), new PreConnectServiceKt$PreConnectService$2$1$preConnectUrl$1(this, j, launchType, null), 2);
            }

            @Override // X.InterfaceC415660GBl
            public final void LIZ(LifecycleOwner owner, IPreConnectModel.LaunchType launchType, InterfaceC415770GBw interfaceC415770GBw) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                Intrinsics.checkNotNullParameter(launchType, "launchType");
                C415800GBz.LIZ(C415800GBz.b, Dispatchers.getUnconfined(), new PreConnectServiceKt$PreConnectService$2$1$preConnectUrl$2(this, owner, launchType, interfaceC415770GBw, null), 2);
            }
        }
    });

    public static void LIZ(String str) {
        PreConnectAbility.LIZ.getClass();
        PreConnectAbility.LIZIZ(str, null);
    }
}
