package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0E8U;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RelativeUserStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIZ;
    public final Long LIZ;
    public final UrlModel LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final UrlModel LJ;
    public final UrlModel LJFF;
    public final Integer LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<RelativeUserStructV2> serializer() {
            return C0E8U.LIZ;
        }
    }

    public RelativeUserStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJIIIZ = new KSerializer[]{null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null};
    }

    public RelativeUserStructV2(int i, Long l, UrlModel urlModel, String str, String str2, UrlModel urlModel2, UrlModel urlModel3, Integer num, String str3, String str4) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E8U.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = urlModel;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = urlModel2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = urlModel3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str4;
        }
    }
}
