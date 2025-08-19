package com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader;

import X.C0KOE;
import X.InterfaceC528770Khk;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class FlowerEncryptLoader implements InterfaceC528770Khk, C0KOE {
    public final FlowerDecryptLoader LIZ;
    public final Lazy LIZIZ;

    static {
        Reflection.getOrCreateKotlinClass(FlowerEncryptLoader.class).getSimpleName();
    }

    @Override // X.InterfaceC528770Khk
    public final void LIZIZ() {
        ((FlowerLruCache) this.LIZIZ.getValue()).LIZIZ();
    }

    public FlowerEncryptLoader(FlowerDecryptLoader decryptLoader) {
        Intrinsics.checkNotNullParameter(decryptLoader, "decryptLoader");
        this.LIZ = decryptLoader;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(304));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0174 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0199  */
    @Override // X.C0KOE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower r15, kotlin.coroutines.Continuation<? super java.lang.Boolean> r16) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerEncryptLoader.LIZ(com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
