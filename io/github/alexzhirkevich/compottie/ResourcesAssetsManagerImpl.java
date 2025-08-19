package io.github.alexzhirkevich.compottie;

import X.C0EV8;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ResourcesAssetsManagerImpl implements C0EV8 {
    public final String LIZ;
    public final Function2<String, Continuation<? super byte[]>, Object> LIZIZ;

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ResourcesAssetsManagerImpl.class != obj.getClass()) {
            return false;
        }
        ResourcesAssetsManagerImpl resourcesAssetsManagerImpl = (ResourcesAssetsManagerImpl) obj;
        if (Intrinsics.areEqual(this.LIZ, resourcesAssetsManagerImpl.LIZ) && Intrinsics.areEqual(this.LIZIZ, resourcesAssetsManagerImpl.LIZIZ)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ResourcesAssetsManagerImpl(String directory, Function2<? super String, ? super Continuation<? super byte[]>, ? extends Object> readBytes) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(readBytes, "readBytes");
        this.LIZ = directory;
        this.LIZIZ = readBytes;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    @Override // X.C0EV8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C370480EXr r18, kotlin.coroutines.Continuation<? super X.C0EV6> r19) {
        /*
            r17 = this;
            java.lang.String r2 = "/"
            r4 = r19
            boolean r0 = r4 instanceof io.github.alexzhirkevich.compottie.ResourcesAssetsManagerImpl$image$1
            r6 = r17
            if (r0 == 0) goto L27
            r5 = r4
            io.github.alexzhirkevich.compottie.ResourcesAssetsManagerImpl$image$1 r5 = (io.github.alexzhirkevich.compottie.ResourcesAssetsManagerImpl$image$1) r5
            int r3 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r3 & r1
            if (r0 == 0) goto L27
            int r3 = r3 - r1
            r5.label = r3
        L18:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r10 = 0
            r3 = 1
            if (r0 == 0) goto L35
            if (r0 != r3) goto L2d
            goto L9c
        L27:
            io.github.alexzhirkevich.compottie.ResourcesAssetsManagerImpl$image$1 r5 = new io.github.alexzhirkevich.compottie.ResourcesAssetsManagerImpl$image$1
            r5.<init>(r6, r4)
            goto L18
        L2d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L35:
            kotlin.ResultKt.throwOnFailure(r1)
            r1 = r18
            java.lang.String r0 = r1.LIZIZ     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            java.lang.String r0 = kotlin.text.StringsKt.removePrefix(r0, r2)     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            java.lang.String r9 = kotlin.text.StringsKt.removeSuffix(r0, r2)     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            int r0 = r9.length()     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            r8 = 0
            if (r0 <= 0) goto L4d
            r0 = 1
            goto L4e
        L4d:
            r0 = 0
        L4e:
            if (r0 != 0) goto L51
            r9 = r10
        L51:
            java.lang.String r0 = r1.LIZJ     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            java.lang.String r0 = kotlin.text.StringsKt.removePrefix(r0, r2)     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            java.lang.String r7 = kotlin.text.StringsKt.removeSuffix(r0, r2)     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            int r0 = r7.length()     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            if (r0 <= 0) goto L63
            r0 = 1
            goto L64
        L63:
            r0 = 0
        L64:
            if (r0 != 0) goto L67
            r7 = r10
        L67:
            r0 = 3
            java.lang.String[] r2 = new java.lang.String[r0]     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            java.lang.String r1 = r6.LIZ     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            int r0 = r1.length()     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            if (r0 <= 0) goto L74
            r0 = 1
            goto L75
        L74:
            r0 = 0
        L75:
            if (r0 != 0) goto L78
            r1 = r10
        L78:
            r2[r8] = r1     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            r2[r3] = r9     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            r0 = 2
            r2[r0] = r7     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            java.util.List r8 = kotlin.collections.CollectionsKt.listOfNotNull(r2)     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            java.lang.String r9 = "/"
            r12 = 0
            r15 = 62
            r11 = r10
            r13 = r10
            r14 = r10
            r16 = r10
            java.lang.String r1 = kotlin.collections.CollectionsKt.joinToString$default(r8, r9, r10, r11, r12, r13, r14, r15, r16)     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            kotlin.jvm.functions.Function2<java.lang.String, kotlin.coroutines.Continuation<? super byte[]>, java.lang.Object> r0 = r6.LIZIZ     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            r5.label = r3     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            java.lang.Object r1 = r0.invoke(r1, r5)     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            if (r1 != r4) goto L9f
            return r4
        L9c:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
        L9f:
            byte[] r1 = (byte[]) r1     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            X.0EV5 r0 = new X.0EV5     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            r0.<init>(r1)     // Catch: org.jetbrains.compose.resources.MissingResourceException -> La7
            return r0
        La7:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.ResourcesAssetsManagerImpl.LIZ(X.0EXr, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
