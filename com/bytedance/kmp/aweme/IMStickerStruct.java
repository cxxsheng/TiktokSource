package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C2394171IhA;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes50.dex */
public final class IMStickerStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIJ;
    public final Long LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final UrlModel LJFF;
    public final String LJI;
    public final UrlModel LJII;
    public final Integer LJIIIIZZ;
    public final Long LJIIIZ;
    public final String LJIIJ;
    public final Long LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final UrlModel LJIILLIIL;
    public final String LJIIZILJ;

    public static final class Companion {
        public final KSerializer<IMStickerStruct> serializer() {
            return C2394171IhA.LIZ;
        }
    }

    public IMStickerStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = null;
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJIJ = new KSerializer[]{null, null, null, null, null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null};
    }

    public IMStickerStruct(int i, Long l, String str, Integer num, Integer num2, String str2, UrlModel urlModel, String str3, UrlModel urlModel2, Integer num3, Long l2, String str4, Long l3, String str5, String str6, String str7, String str8, UrlModel urlModel3, String str9) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C2394171IhA.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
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
            this.LIZLLL = num2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = urlModel;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = urlModel2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num3;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = l2;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str4;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = l3;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = str5;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = str6;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = str7;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = str8;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = urlModel3;
        }
        if ((i & 131072) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = str9;
        }
    }
}
