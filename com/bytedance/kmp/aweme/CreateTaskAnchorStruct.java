package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C368430EPu;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CreateTaskAnchorStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJ = {null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null, null, null, null};
    public final Integer LIZ;
    public final String LIZIZ;
    public final UrlModel LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final Boolean LJIIIIZZ;
    public final String LJIIIZ;

    public static final class Companion {
        public final KSerializer<CreateTaskAnchorStruct> serializer() {
            return C368430EPu.LIZ;
        }
    }

    public CreateTaskAnchorStruct() {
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
    }

    public CreateTaskAnchorStruct(int i, Integer num, String str, UrlModel urlModel, String str2, String str3, String str4, String str5, String str6, Boolean bool, String str7) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368430EPu.LIZIZ);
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
            this.LIZJ = urlModel;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str3;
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
            this.LJII = str6;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = bool;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str7;
        }
    }
}
