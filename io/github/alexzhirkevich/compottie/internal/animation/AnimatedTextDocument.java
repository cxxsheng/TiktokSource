package io.github.alexzhirkevich.compottie.internal.animation;

import X.C0ET6;
import X.C0ET7;
import X.C0ETA;
import X.C0EV2;
import X.C0EX1;
import X.C0EXI;
import X.C0EXJ;
import X.C369110ESk;
import X.C370240EWt;
import X.C370460EXp;
import Y.AObjectS17S0000000_8;
import io.github.alexzhirkevich.compottie.internal.helpers.text.TextDocument;
import io.github.alexzhirkevich.compottie.internal.helpers.text.TextJustify;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AnimatedTextDocument implements C0ET6, C0EX1 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJJI = {new ArrayListSerializer(C369110ESk.LIZ), null, null, null, null, new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(C0ET7.class), new Annotation[0])};
    public final List<TextDocumentKeyframe> LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final TextDocument LJ;
    public final C0ET7 LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final C370460EXp<TextDocument, TextDocument, TextDocumentKeyframe> LJIIJ;

    public static final class Companion {
        public final KSerializer<AnimatedTextDocument> serializer() {
            return C0ETA.LIZ;
        }
    }

    @Override // X.C0EX1
    public final List<TextDocumentKeyframe> LIZLLL() {
        return this.LIZ;
    }

    @Override // X.C0ET8
    public final Integer getIndex() {
        return this.LIZJ;
    }

    @Override // X.C0ET8
    public final Object LIZ(C0EV2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return this.LJIIJ.LIZ(state);
    }

    @Override // X.C0ET6
    /* renamed from: LJFF, reason: merged with bridge method [inline-methods] */
    public final TextDocument LIZIZ(C0EV2 state) {
        Object objLIZ;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(state, "state");
        TextDocument textDocumentLIZ = this.LJIIJ.LIZ(state);
        C0ET7 c0et7 = this.LJFF;
        if (c0et7 != null) {
            objLIZ = c0et7.LIZ(this, state);
        } else {
            objLIZ = null;
        }
        if (!(objLIZ instanceof String) || objLIZ == null) {
            objLIZ = textDocumentLIZ.LJIIIZ;
        }
        TextDocument textDocument = this.LJ;
        textDocument.LIZ = textDocumentLIZ.LIZ;
        textDocument.LIZIZ = textDocumentLIZ.LIZIZ;
        textDocument.LIZJ = textDocumentLIZ.LIZJ;
        textDocument.LIZLLL = ((Number) C370240EWt.LIZ(null, state, Float.valueOf(textDocumentLIZ.LIZLLL))).floatValue();
        textDocument.LJ = ((Boolean) C370240EWt.LIZ(null, state, Boolean.valueOf(textDocumentLIZ.LJ))).booleanValue();
        textDocument.LJFF = ((Number) C370240EWt.LIZ(null, state, Float.valueOf(textDocumentLIZ.LJFF))).floatValue();
        textDocument.LJI = ((Number) C370240EWt.LIZ(null, state, Float.valueOf(textDocumentLIZ.LJI))).floatValue();
        textDocument.LJII = textDocumentLIZ.LJII;
        textDocument.LJIIIIZZ = textDocumentLIZ.LJIIIIZZ;
        if (objLIZ == null) {
            objLIZ = "";
        }
        textDocument.LJIIIZ = (String) C370240EWt.LIZ(null, state, objLIZ);
        textDocument.LJIIJ = ((TextJustify) C370240EWt.LIZ(null, state, new TextJustify(textDocumentLIZ.LJIIJ))).LIZ;
        Float f = textDocumentLIZ.LJIIL;
        float fFloatValue2 = 0.0f;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        textDocument.LJIIL = (Float) C370240EWt.LIZ(null, state, Float.valueOf(fFloatValue));
        Float f2 = textDocumentLIZ.LJIILIIL;
        if (f2 != null) {
            fFloatValue2 = f2.floatValue();
        }
        textDocument.LJIILIIL = (Float) C370240EWt.LIZ(null, state, Float.valueOf(fFloatValue2));
        textDocument.LJIIJJI = textDocumentLIZ.LJIIJJI;
        return textDocument;
    }

    public AnimatedTextDocument(Integer num, String str, String str2, List keyframes) {
        C0EXI c0exiLIZ;
        Intrinsics.checkNotNullParameter(keyframes, "keyframes");
        this.LIZ = keyframes;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = str2;
        TextDocument textDocument = new TextDocument(0);
        this.LJ = textDocument;
        if (str != null) {
            c0exiLIZ = C0EXJ.LIZ(str);
        } else {
            c0exiLIZ = null;
        }
        this.LJFF = c0exiLIZ;
        this.LJI = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(47));
        this.LJII = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(48));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(49));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(50));
        this.LJIIJ = new C370460EXp<>(num, keyframes, textDocument, new Function4() { // from class: X.0ESc
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object BaseKeyframeAnimation, Object s, Object e, Object obj) {
                float fFloatValue = ((Float) obj).floatValue();
                Intrinsics.checkNotNullParameter(BaseKeyframeAnimation, "$this$BaseKeyframeAnimation");
                Intrinsics.checkNotNullParameter(s, "s");
                Intrinsics.checkNotNullParameter(e, "e");
                if (fFloatValue == 1.0f) {
                    return e;
                }
                return s;
            }
        });
    }

    public AnimatedTextDocument(int i, List list, String str, Integer num, String str2, TextDocument textDocument, C0ET7 c0et7) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, C0ETA.LIZIZ);
        }
        this.LIZ = list;
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        textDocument = (i & 16) == 0 ? new TextDocument(0) : textDocument;
        this.LJ = textDocument;
        if ((i & 32) == 0) {
            String str3 = this.LIZIZ;
            if (str3 != null) {
                c0et7 = C0EXJ.LIZ(str3);
            } else {
                c0et7 = null;
            }
        }
        this.LJFF = c0et7;
        this.LJI = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(54));
        this.LJII = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(55));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(56));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(57));
        this.LJIIJ = new C370460EXp<>(this.LIZJ, list, textDocument, new Function4() { // from class: X.0ESd
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object BaseKeyframeAnimation, Object s, Object e, Object obj) {
                float fFloatValue = ((Float) obj).floatValue();
                Intrinsics.checkNotNullParameter(BaseKeyframeAnimation, "$this$BaseKeyframeAnimation");
                Intrinsics.checkNotNullParameter(s, "s");
                Intrinsics.checkNotNullParameter(e, "e");
                if (fFloatValue == 1.0f) {
                    return e;
                }
                return s;
            }
        });
    }
}
