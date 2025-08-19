package com.bytedance.kmp.launcher;

import X.AbstractC395670FWo;
import X.C0FCT;
import X.C0FCU;
import X.C0GH9;
import X.C1H0U;
import X.C2321721Fnb;
import X.C373680EeB;
import X.InterfaceC2400011Iqa;
import Y.AObjectS104S0000000_8;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.multi.rpc.annotation.ContentType;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes54.dex */
public final class GatewayHttpImpl implements C1H0U {
    public static String LJ(String str, Map map) {
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(map.entrySet(), "&", null, null, 0, null, new AObjectS104S0000000_8(3), 30, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GatewayRpcInitTask: query = ");
        sb.append(strJoinToString$default);
        System.out.println((Object) StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append('?');
        sb2.append(strJoinToString$default);
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(X.C2321721Fnb r6, kotlin.coroutines.Continuation<? super X.InterfaceC2400011Iqa> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.bytedance.kmp.launcher.GatewayHttpImpl$executeRequest$1
            if (r0 == 0) goto L38
            r4 = r7
            com.bytedance.kmp.launcher.GatewayHttpImpl$executeRequest$1 r4 = (com.bytedance.kmp.launcher.GatewayHttpImpl$executeRequest$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L38
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L2a
            if (r0 != r1) goto L3e
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            X.1Fne r3 = (X.C2321751Fne) r3
            X.1Fnq r0 = new X.1Fnq
            r0.<init>()
            return r0
        L2a:
            kotlin.ResultKt.throwOnFailure(r3)
            com.bytedance.kmp.network.KmpNetworkManager r0 = com.bytedance.kmp.network.KmpNetworkManager.LIZ
            r4.label = r1
            java.lang.Object r3 = com.bytedance.kmp.network.KmpNetworkManager.LIZ(r6, r4)
            if (r3 != r2) goto L22
            return r2
        L38:
            com.bytedance.kmp.launcher.GatewayHttpImpl$executeRequest$1 r4 = new com.bytedance.kmp.launcher.GatewayHttpImpl$executeRequest$1
            r4.<init>(r5, r7)
            goto L12
        L3e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.launcher.GatewayHttpImpl.LIZLLL(X.1Fnb, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.C1H0U
    public final Object LIZIZ(String str, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, C0GH9 c0gh9, Continuation<? super InterfaceC2400011Iqa> continuation) {
        C0GH9 c0gh92 = c0gh9;
        String strLJ = LJ(str, map);
        Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        if (c0gh92 == null) {
            c0gh92 = new C0GH9();
        }
        return LIZLLL(new C2321721Fnb(strLJ, "GET", map2, null, c0gh92), continuation);
    }

    @Override // X.C1H0U
    public final Object LIZ(String str, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, C0GH9 c0gh9, Continuation<? super InterfaceC2400011Iqa> continuation) {
        C373680EeB c373680EeB = new C373680EeB();
        Intrinsics.checkNotNull(map3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        c373680EeB.LIZ(map3);
        return LIZJ(str, map, map2, new C0FCT(c373680EeB.LIZ, c373680EeB.LIZIZ), c0gh9, continuation);
    }

    @Override // X.C1H0U
    public final Object LIZJ(String str, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Object obj, C0GH9 c0gh9, Continuation<? super InterfaceC2400011Iqa> continuation) {
        AbstractC395670FWo c0fct;
        C0GH9 c0gh92 = c0gh9;
        if (obj instanceof String) {
            String str2 = (String) obj;
            String type = ContentType.JSON.getType();
            Intrinsics.checkNotNullParameter(str2, "<this>");
            byte[] bArrEncodeToByteArray = StringsKt__StringsJVMKt.encodeToByteArray(str2);
            c0fct = new C0FCU(bArrEncodeToByteArray.length, bArrEncodeToByteArray, type, 0);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            c0fct = new C0FCU(bArr.length, bArr, ContentType.PB.getType(), 0);
        } else if (obj instanceof Map) {
            C373680EeB c373680EeB = new C373680EeB();
            c373680EeB.LIZ((Map) obj);
            c0fct = new C0FCT(c373680EeB.LIZ, c373680EeB.LIZIZ);
        } else {
            C373680EeB c373680EeB2 = new C373680EeB();
            c0fct = new C0FCT(c373680EeB2.LIZ, c373680EeB2.LIZIZ);
        }
        String strLJ = LJ(str, map);
        Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        if (c0gh92 == null) {
            c0gh92 = new C0GH9();
        }
        return LIZLLL(new C2321721Fnb(strLJ, "POST", map2, c0fct, c0gh92), continuation);
    }
}
