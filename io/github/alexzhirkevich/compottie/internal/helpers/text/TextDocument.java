package io.github.alexzhirkevich.compottie.internal.helpers.text;

import X.C0ETB;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TextDocument {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIILJJIL;
    public String LIZ;
    public List<Float> LIZIZ;
    public List<Float> LIZJ;
    public float LIZLLL;
    public boolean LJ;
    public float LJFF;
    public float LJI;
    public List<Float> LJII;
    public List<Float> LJIIIIZZ;
    public String LJIIIZ;
    public byte LJIIJ;
    public byte LJIIJJI;
    public Float LJIIL;
    public Float LJIILIIL;

    public TextDocument() {
        throw null;
    }

    public static final class Companion {
        public final KSerializer<TextDocument> serializer() {
            return C0ETB.LIZ;
        }
    }

    static {
        FloatSerializer floatSerializer = FloatSerializer.INSTANCE;
        LJIILJJIL = new KSerializer[]{null, new ArrayListSerializer(floatSerializer), new ArrayListSerializer(floatSerializer), null, null, null, null, new ArrayListSerializer(floatSerializer), new ArrayListSerializer(floatSerializer), null, null, null, null, null};
    }

    public TextDocument(int i) {
        TextJustify.Companion.getClass();
        TextCaps.Companion.getClass();
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = 0.0f;
        this.LJ = false;
        this.LJFF = 10.0f;
        this.LJI = 10.0f;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = (byte) 0;
        this.LJIIJJI = (byte) 0;
        this.LJIIL = null;
        this.LJIILIIL = null;
    }

    public TextDocument(int i, String str, List list, List list2, float f, boolean z, float f2, float f3, List list3, List list4, String str2, TextJustify textJustify, TextCaps textCaps, Float f4, Float f5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ETB.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list2;
        }
        this.LIZLLL = (i & 8) == 0 ? 0.0f : f;
        if ((i & 16) == 0) {
            this.LJ = false;
        } else {
            this.LJ = z;
        }
        f2 = (i & 32) == 0 ? 10.0f : f2;
        this.LJFF = f2;
        this.LJI = (i & 64) != 0 ? f3 : f2;
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = list3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = list4;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str2;
        }
        if ((i & 1024) == 0) {
            TextJustify.Companion.getClass();
            this.LJIIJ = (byte) 0;
        } else {
            this.LJIIJ = textJustify.LIZ;
        }
        if ((i & 2048) == 0) {
            TextCaps.Companion.getClass();
            this.LJIIJJI = (byte) 0;
        } else {
            this.LJIIJJI = textCaps.LIZ;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = f4;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = f5;
        }
    }
}
