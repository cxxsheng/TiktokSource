package io.github.alexzhirkevich.compottie.internal.animation;

import X.C369110ESk;
import X.C369250ESy;
import X.InterfaceC370470EXq;
import io.github.alexzhirkevich.compottie.internal.helpers.text.TextDocument;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TextDocumentKeyframe implements InterfaceC370470EXq<TextDocument> {
    public static final Companion Companion = new Companion();
    public final /* synthetic */ C369250ESy<TextDocument> LIZ;
    public final TextDocument LIZIZ;
    public final TextDocument LIZJ;
    public final float LIZLLL;
    public final boolean LJ;
    public final BezierInterpolation LJFF;
    public final BezierInterpolation LJI;

    public static final class Companion {
        public final KSerializer<TextDocumentKeyframe> serializer() {
            return C369110ESk.LIZ;
        }
    }

    @Override // X.InterfaceC370470EXq
    public final TextDocument getEnd() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC370470EXq
    public final TextDocument getStart() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC370470EXq
    public final float getTime() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC370470EXq
    public final TextDocument LIZ() {
        return this.LIZ.LIZ();
    }

    public TextDocumentKeyframe(int i, TextDocument textDocument, TextDocument textDocument2, float f, boolean z, BezierInterpolation bezierInterpolation, BezierInterpolation bezierInterpolation2) {
        boolean z2 = z;
        if (4 != (i & 4)) {
            PluginExceptionsKt.throwMissingFieldException(i, 4, C369110ESk.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = textDocument;
        }
        if ((i & 2) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = textDocument2;
        }
        this.LIZLLL = f;
        z2 = (i & 8) == 0 ? false : z2;
        this.LJ = z2;
        if ((i & 16) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = bezierInterpolation;
        }
        if ((i & 32) == 0) {
            this.LJI = null;
        } else {
            this.LJI = bezierInterpolation2;
        }
        this.LIZ = new C369250ESy<>(this.LIZIZ, this.LIZJ, f, z2, this.LJFF, this.LJI);
    }
}
