package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0EB5;
import X.C958480awN;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class ReplyToCommentStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJJI;
    public final Integer LIZ;
    public final String LIZIZ;
    public final UrlModel LIZJ;
    public final String LIZLLL;
    public final UrlModel LJ;
    public final UrlModel LJFF;
    public final String LJI;
    public final Boolean LJII;
    public final Integer LJIIIIZZ;
    public final List<ReplyAuthorInfoV2> LJIIIZ;
    public final Long LJIIJ;

    public static final class Companion {
        public final KSerializer<ReplyToCommentStructV2> serializer() {
            return C958480awN.LIZ;
        }
    }

    public ReplyToCommentStructV2() {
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
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJIIJJI = new KSerializer[]{null, null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, new ArrayListSerializer(C0EB5.LIZ), null};
    }

    public ReplyToCommentStructV2(int i, Integer num, String str, UrlModel urlModel, String str2, UrlModel urlModel2, UrlModel urlModel3, String str3, Boolean bool, Integer num2, List list, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C958480awN.LIZIZ);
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
            this.LJI = str3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = bool;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = list;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = l;
        }
    }
}
