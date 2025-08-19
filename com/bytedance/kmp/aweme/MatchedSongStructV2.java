package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C958340aw9;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class MatchedSongStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIZ = {null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null};
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final UrlModel LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<MatchedSongStructV2> serializer() {
            return C958340aw9.LIZ;
        }
    }

    public MatchedSongStructV2() {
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

    public MatchedSongStructV2(int i, String str, String str2, String str3, String str4, UrlModel urlModel, String str5, String str6, String str7, String str8) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C958340aw9.LIZIZ);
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
            this.LIZLLL = str4;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = urlModel;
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
            this.LJII = str7;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str8;
        }
    }
}
