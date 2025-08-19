package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C2394221IhF;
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
public final class BitRateStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIILIIL;
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final UrlModel LIZLLL;
    public final Integer LJ;
    public final UrlModel LJFF;
    public final Integer LJI;
    public final UrlModel LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final Long LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;

    public static final class Companion {
        public final KSerializer<BitRateStructV2> serializer() {
            return C2394221IhF.LIZ;
        }
    }

    public BitRateStructV2() {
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
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJIILIIL = new KSerializer[]{null, null, null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null};
    }

    public BitRateStructV2(int i, String str, Integer num, Integer num2, UrlModel urlModel, Integer num3, UrlModel urlModel2, Integer num4, UrlModel urlModel3, String str2, String str3, Long l, String str4, String str5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C2394221IhF.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = urlModel;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = urlModel2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num4;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = urlModel3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str3;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = l;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = str4;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = str5;
        }
    }
}
