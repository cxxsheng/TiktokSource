package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C2394201IhD;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes50.dex */
public final class TrendsMaterialV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIZILJ = {null, null, null, null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null, null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null};
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final String LJFF;
    public final String LJI;
    public final UrlModel LJII;
    public final Long LJIIIIZZ;
    public final String LJIIIZ;
    public final Integer LJIIJ;
    public final Integer LJIIJJI;
    public final Integer LJIIL;
    public final Integer LJIILIIL;
    public final Integer LJIILJJIL;
    public final List<String> LJIILL;
    public final String LJIILLIIL;

    public static final class Companion {
        public final KSerializer<TrendsMaterialV2> serializer() {
            return C2394201IhD.LIZ;
        }
    }

    public TrendsMaterialV2() {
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
    }

    public TrendsMaterialV2(int i, Integer num, String str, String str2, String str3, Long l, String str4, String str5, UrlModel urlModel, Long l2, String str6, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, List list, String str7) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C2394201IhD.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str4;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str5;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = urlModel;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = l2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str6;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = num2;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = num3;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = num4;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = num5;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = num6;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = list;
        }
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = str7;
        }
    }
}
