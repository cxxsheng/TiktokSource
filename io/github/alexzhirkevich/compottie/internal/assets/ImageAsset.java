package io.github.alexzhirkevich.compottie.internal.assets;

import X.C0EV3;
import X.C369120ESl;
import X.C369130ESm;
import X.C370480EXr;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes54.dex */
public final class ImageAsset implements LottieAsset {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIZ = {null, null, null, null, new C369130ESm(), null, null};
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final C370480EXr LJII;
    public C0EV3 LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<ImageAsset> serializer() {
            return C369120ESl.LIZ;
        }
    }

    @Override // io.github.alexzhirkevich.compottie.internal.assets.LottieAsset
    public final String getId() {
        return this.LIZ;
    }

    public final int LIZ() {
        C0EV3 c0ev3;
        Integer numValueOf = this.LJI;
        if (numValueOf != null || ((c0ev3 = this.LJIIIIZZ) != null && (numValueOf = Integer.valueOf(c0ev3.getHeight())) != null)) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public final int LIZIZ() {
        C0EV3 c0ev3;
        Integer numValueOf = this.LJFF;
        if (numValueOf != null || ((c0ev3 = this.LJIIIIZZ) != null && (numValueOf = Integer.valueOf(c0ev3.getWidth())) != null)) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // io.github.alexzhirkevich.compottie.internal.assets.LottieAsset
    public final LottieAsset copy() {
        ImageAsset imageAsset = new ImageAsset(this.LJFF, this.LJI, this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ);
        C0EV3 c0ev3 = this.LJIIIIZZ;
        if (c0ev3 != null) {
            imageAsset.LJIIIIZZ = imageAsset.LIZJ(c0ev3);
        }
        return imageAsset;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0EV3 LIZJ(X.C0EV3 r3) {
        /*
            r2 = this;
            java.lang.Integer r0 = r2.LJFF
            if (r0 == 0) goto Le
            int r1 = r3.getWidth()
            int r0 = r0.intValue()
            if (r0 != r1) goto L1c
        Le:
            java.lang.Integer r0 = r2.LJI
            if (r0 == 0) goto L30
            int r1 = r3.getWidth()
            int r0 = r0.intValue()
            if (r0 == r1) goto L30
        L1c:
            java.lang.Integer r0 = r2.LJFF
            if (r0 == 0) goto L36
            int r1 = r0.intValue()
        L24:
            java.lang.Integer r0 = r2.LJI
            if (r0 == 0) goto L31
            int r0 = r0.intValue()
        L2c:
            X.0EV3 r3 = X.C390060FAz.LIZ(r3, r1, r0)
        L30:
            return r3
        L31:
            int r0 = r3.getHeight()
            goto L2c
        L36:
            int r1 = r3.getWidth()
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.internal.assets.ImageAsset.LIZJ(X.0EV3):X.0EV3");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ImageAsset(java.lang.Integer r10, java.lang.Integer r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, boolean r16) {
        /*
            r9 = this;
            java.lang.String r0 = "id"
            r3 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "fileName"
            r5 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "path"
            r4 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r9.<init>()
            r9.LIZ = r3
            r9.LIZIZ = r5
            r9.LIZJ = r4
            r9.LIZLLL = r15
            r0 = r16
            r9.LJ = r0
            r9.LJFF = r10
            r9.LJI = r11
            X.0EXr r2 = new X.0EXr
            int r6 = r9.LIZIZ()
            int r7 = r9.LIZ()
            r2.<init>(r3, r4, r5, r6, r7)
            r9.LJII = r2
            java.lang.String r4 = "base64,"
            r2 = 0
            r3 = 2
            if (r0 != 0) goto L4b
            X.0FJN r0 = X.C390060FAz.LIZ
            java.lang.String r0 = "data:"
            r1 = 0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r5, r0, r1, r3, r2)
            if (r0 == 0) goto L86
            boolean r0 = kotlin.text.StringsKt.contains$default(r5, r4, r1, r3, r2)
            if (r0 == 0) goto L86
        L4b:
            java.lang.String r0 = kotlin.text.StringsKt.substringAfter$default(r5, r4, r2, r3, r2)
            if (r0 == 0) goto L86
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r4 = r0.toString()
            if (r4 == 0) goto L86
            X.0EV4 r1 = X.C0EV3.LIZ     // Catch: java.lang.Throwable -> L6f
            kotlin.io.encoding.Base64$Default r3 = kotlin.io.encoding.Base64.Default     // Catch: java.lang.Throwable -> L6f
            r5 = 0
            r7 = 6
            r8 = 0
            r6 = r5
            byte[] r0 = kotlin.io.encoding.Base64.decode$default(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L6f
            X.0EsT r1 = X.C0EVD.LIZ(r1, r0)     // Catch: java.lang.Throwable -> L6f
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L6f
            goto L77
        L6f:
            r0 = move-exception
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        L77:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L7e
            r1 = r2
        L7e:
            X.0EV3 r1 = (X.C0EV3) r1
            if (r1 == 0) goto L86
            X.0EV3 r2 = r9.LIZJ(r1)
        L86:
            r9.LJIIIIZZ = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.internal.assets.ImageAsset.<init>(java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ImageAsset(int r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, boolean r17, java.lang.Integer r18, java.lang.Integer r19) {
        /*
            r11 = this;
            r7 = r15
            r0 = r12 & 3
            r1 = 3
            if (r1 == r0) goto Lb
            kotlinx.serialization.internal.PluginGeneratedSerialDescriptor r0 = X.C369120ESl.LIZIZ
            kotlinx.serialization.internal.PluginExceptionsKt.throwMissingFieldException(r12, r1, r0)
        Lb:
            r11.<init>()
            r6 = r13
            r11.LIZ = r6
            r8 = r14
            r11.LIZIZ = r8
            r0 = r12 & 4
            if (r0 != 0) goto L1a
            java.lang.String r7 = ""
        L1a:
            r11.LIZJ = r7
            r0 = r12 & 8
            r1 = 0
            if (r0 != 0) goto L7e
            r11.LIZLLL = r1
        L23:
            r0 = r12 & 16
            r4 = 0
            if (r0 != 0) goto L79
            r11.LJ = r4
        L2a:
            r0 = r12 & 32
            if (r0 != 0) goto L74
            r11.LJFF = r1
        L30:
            r0 = r12 & 64
            if (r0 != 0) goto L6f
            r11.LJI = r1
        L36:
            X.0EXr r5 = new X.0EXr
            int r9 = r11.LIZIZ()
            int r10 = r11.LIZ()
            r5.<init>(r6, r7, r8, r9, r10)
            r11.LJII = r5
            boolean r0 = r11.LJ
            java.lang.String r3 = "base64,"
            r2 = 2
            if (r0 != 0) goto L5c
            X.0FJN r0 = X.C390060FAz.LIZ
            java.lang.String r0 = "data:"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r8, r0, r4, r2, r1)
            if (r0 == 0) goto Lae
            boolean r0 = kotlin.text.StringsKt.contains$default(r8, r3, r4, r2, r1)
            if (r0 == 0) goto Lae
        L5c:
            if (r8 == 0) goto Lae
            java.lang.String r0 = kotlin.text.StringsKt.substringAfter$default(r8, r3, r1, r2, r1)
            if (r0 == 0) goto Lae
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r4 = r0.toString()
            if (r4 == 0) goto Lae
            goto L83
        L6f:
            r0 = r19
            r11.LJI = r0
            goto L36
        L74:
            r0 = r18
            r11.LJFF = r0
            goto L30
        L79:
            r0 = r17
            r11.LJ = r0
            goto L2a
        L7e:
            r0 = r16
            r11.LIZLLL = r0
            goto L23
        L83:
            X.0EV4 r2 = X.C0EV3.LIZ     // Catch: java.lang.Throwable -> L97
            kotlin.io.encoding.Base64$Default r3 = kotlin.io.encoding.Base64.Default     // Catch: java.lang.Throwable -> L97
            r5 = 0
            r7 = 6
            r8 = 0
            r6 = r5
            byte[] r0 = kotlin.io.encoding.Base64.decode$default(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L97
            X.0EsT r2 = X.C0EVD.LIZ(r2, r0)     // Catch: java.lang.Throwable -> L97
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L97
            goto L9f
        L97:
            r0 = move-exception
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r2)
        L9f:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto La6
            r2 = r1
        La6:
            X.0EV3 r2 = (X.C0EV3) r2
            if (r2 == 0) goto Lae
            X.0EV3 r1 = r11.LIZJ(r2)
        Lae:
            r11.LJIIIIZZ = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.internal.assets.ImageAsset.<init>(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer):void");
    }
}
