package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0ER4;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SeriesPlayerStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIIZZ = {null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null, null};
    public final String LIZ;
    public final Long LIZIZ;
    public final UrlModel LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Long LJFF;
    public final String LJI;
    public final String LJII;

    public static final class Companion {
        public final KSerializer<SeriesPlayerStructV2> serializer() {
            return C0ER4.LIZ;
        }
    }

    public SeriesPlayerStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }

    public SeriesPlayerStructV2(int i, String str, Long l, UrlModel urlModel, String str2, String str3, Long l2, String str4, String str5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ER4.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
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
            this.LJFF = l2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str4;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str5;
        }
    }
}
