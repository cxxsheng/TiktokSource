package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0E87;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class HotListStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIJI = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null};
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;
    public final Integer LJIIIZ;
    public final Integer LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final Long LJIILIIL;
    public final Integer LJIILJJIL;
    public final String LJIILL;
    public final UrlModel LJIILLIIL;
    public final Integer LJIIZILJ;
    public final Integer LJIJ;

    public static final class Companion {
        public final KSerializer<HotListStructV2> serializer() {
            return C0E87.LIZ;
        }
    }

    public HotListStructV2() {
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
        this.LJIJ = null;
    }

    public HotListStructV2(int i, String str, String str2, String str3, Integer num, String str4, String str5, String str6, Integer num2, Integer num3, Integer num4, Integer num5, String str7, String str8, Long l, Integer num6, String str9, UrlModel urlModel, Integer num7, Integer num8) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E87.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str4;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str5;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str6;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = num2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num3;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = num4;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = num5;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = str7;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = str8;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = l;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = num6;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = str9;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = urlModel;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = num7;
        }
        if ((i & 262144) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = num8;
        }
    }
}
