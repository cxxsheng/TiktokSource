package com.bytedance.kmp.network;

import X.C2321721Fnb;
import X.C2321771Fng;
import X.C2321781Fnh;
import X.C808090VgC;
import X.InterfaceC744602oj;
import com.GlobalProxyLancet;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonKt;

/* loaded from: classes47.dex */
public final class KmpNetworkManager {
    public static final KmpNetworkManager LIZ = new KmpNetworkManager();
    public static final IKmpNetworkService LIZIZ;
    public static final Json LIZJ;
    public static final C2321771Fng LIZLLL;

    static {
        InterfaceC744602oj interfaceC744602ojLIZ = C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IKmpNetworkService.class));
        Intrinsics.checkNotNull(interfaceC744602ojLIZ);
        LIZIZ = (IKmpNetworkService) interfaceC744602ojLIZ;
        LIZJ = JsonKt.Json$default(null, AFLambdaS360S0000000_8.get$arr$(154), 1, null);
        C2321781Fnh trace = C2321781Fnh.LIZ;
        Intrinsics.checkNotNullParameter(trace, "trace");
        LIZLLL = new C2321771Fng(trace);
    }

    public static Object LIZ(C2321721Fnb c2321721Fnb, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new KmpNetworkManager$execute$2(c2321721Fnb, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, X.1Fnd] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C2321751Fne r12, kotlin.coroutines.Continuation<? super X.C2321751Fne> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.bytedance.kmp.network.KmpNetworkManager$postProcessResponse$1
            if (r0 == 0) goto L7b
            r3 = r13
            com.bytedance.kmp.network.KmpNetworkManager$postProcessResponse$1 r3 = (com.bytedance.kmp.network.KmpNetworkManager$postProcessResponse$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7b
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r0 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L51
            if (r1 != r2) goto L81
            java.lang.Object r6 = r3.L$2
            kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6
            java.lang.Object r5 = r3.L$1
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r1 = r3.L$0
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            kotlin.ResultKt.throwOnFailure(r0)
        L2e:
            r6.element = r0
            r6 = r1
        L31:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L89
            java.lang.Object r1 = r5.next()
            X.1FiX r1 = (X.InterfaceC2318581FiX) r1
            T r0 = r6.element
            X.1Fnd r0 = (X.C2321741Fnd) r0
            r3.L$0 = r6
            r3.L$1 = r5
            r3.L$2 = r6
            r3.label = r2
            r1.LIZ(r0)
            if (r0 != r4) goto L4f
            return r4
        L4f:
            r1 = r6
            goto L2e
        L51:
            kotlin.ResultKt.throwOnFailure(r0)
            X.1Fnb r0 = r12.LIZ
            X.0GH9 r0 = r0.LJ
            java.util.List<? extends X.1FiX> r0 = r0.LJIIJ
            if (r0 == 0) goto Lc5
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lc5
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            X.1Fnd r0 = new X.1Fnd
            r0.<init>(r12)
            r6.element = r0
            X.1Fnb r0 = r12.LIZ
            X.0GH9 r0 = r0.LJ
            java.util.List<? extends X.1FiX> r0 = r0.LJIIJ
            if (r0 == 0) goto L89
            java.util.Iterator r5 = r0.iterator()
            goto L31
        L7b:
            com.bytedance.kmp.network.KmpNetworkManager$postProcessResponse$1 r3 = new com.bytedance.kmp.network.KmpNetworkManager$postProcessResponse$1
            r3.<init>(r11, r13)
            goto L12
        L81:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L89:
            T r1 = r6.element
            X.1Fnd r1 = (X.C2321741Fnd) r1
            X.1Fnb r3 = r1.LIZ
            if (r3 == 0) goto Lba
            com.bytedance.kmp.network.Protocol r0 = r1.LIZIZ
            if (r0 == 0) goto Laf
            X.1Fne r2 = new X.1Fne
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            com.bytedance.kmp.network.Protocol r4 = r1.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.String r5 = r1.LIZJ
            int r6 = r1.LIZLLL
            java.util.List<com.bytedance.kmp.network.Header> r7 = r1.LJ
            X.1GFP r8 = r1.LJFF
            com.bytedance.kmp.network.NetError r9 = r1.LJI
            X.1Fnc r10 = r1.LJII
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return r2
        Laf:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Protocol cannot be null"
            r0.toString()
            r1.<init>(r0)
            throw r1
        Lba:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Request cannot be null"
            r0.toString()
            r1.<init>(r0)
            throw r1
        Lc5:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.network.KmpNetworkManager.LIZIZ(X.1Fne, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, X.1Fna] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C2321721Fnb r21, kotlin.coroutines.Continuation<? super X.C2321721Fnb> r22) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.network.KmpNetworkManager.LIZJ(X.1Fnb, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
