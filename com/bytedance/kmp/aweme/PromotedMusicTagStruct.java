package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C368770ERc;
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
public final class PromotedMusicTagStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI;
    public final String LIZ;
    public final UrlModel LIZIZ;
    public final UrlModel LIZJ;
    public final Float LIZLLL;
    public final String LJ;
    public final String LJFF;

    public static final class Companion {
        public final KSerializer<PromotedMusicTagStruct> serializer() {
            return C368770ERc.LIZ;
        }
    }

    public PromotedMusicTagStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJI = new KSerializer[]{null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null};
    }

    public PromotedMusicTagStruct(int i, String str, UrlModel urlModel, UrlModel urlModel2, Float f, String str2, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368770ERc.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = urlModel;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = urlModel2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = f;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str3;
        }
    }
}
