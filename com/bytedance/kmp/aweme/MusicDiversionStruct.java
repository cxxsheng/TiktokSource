package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0EHX;
import X.C958760awp;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class MusicDiversionStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIILL = {null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null, null, null, null, null, null, new ArrayListSerializer(C0EHX.LIZ), null, null, null};
    public final String LIZ;
    public final UrlModel LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Boolean LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public final Boolean LJIIIIZZ;
    public final LunaAuthorStruct LJIIIZ;
    public final Long LJIIJ;
    public final List<LunaColorKVV2> LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final AppendPlaylistStruct LJIILJJIL;

    public static final class Companion {
        public final KSerializer<MusicDiversionStruct> serializer() {
            return C958760awp.LIZ;
        }
    }

    public MusicDiversionStruct() {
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
    }

    public MusicDiversionStruct(int i, String str, UrlModel urlModel, Integer num, String str2, String str3, Boolean bool, Integer num2, Integer num3, Boolean bool2, LunaAuthorStruct lunaAuthorStruct, Long l, List list, String str4, String str5, AppendPlaylistStruct appendPlaylistStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C958760awp.LIZIZ);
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
            this.LIZJ = num;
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
            this.LJFF = bool;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = num3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = bool2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = lunaAuthorStruct;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = l;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = list;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = str4;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = str5;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = appendPlaylistStruct;
        }
    }
}
