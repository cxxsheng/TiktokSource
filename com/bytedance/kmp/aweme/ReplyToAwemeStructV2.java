package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C960670azu;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class ReplyToAwemeStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIL;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final UrlModel LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Integer LJI;
    public final Boolean LJII;
    public final UrlModel LJIIIIZZ;
    public final Integer LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;

    public static final class Companion {
        public final KSerializer<ReplyToAwemeStructV2> serializer() {
            return C960670azu.LIZ;
        }
    }

    public ReplyToAwemeStructV2() {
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
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJIIL = new KSerializer[]{null, null, null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null};
    }

    public ReplyToAwemeStructV2(int i, String str, String str2, String str3, UrlModel urlModel, String str4, String str5, Integer num, Boolean bool, UrlModel urlModel2, Integer num2, String str6, String str7) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C960670azu.LIZIZ);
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
            this.LIZLLL = urlModel;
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
            this.LJI = num;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = bool;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = urlModel2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = num2;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str6;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = str7;
        }
    }
}
