package com.bytedance.kmp.aweme;

import X.C0EB5;
import X.C368510EQc;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class QuestionStickerStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJJI = {null, null, null, null, new ArrayListSerializer(C0EB5.LIZ), null, null, null, null, null, null};
    public final String LIZ;
    public final Integer LIZIZ;
    public final QaUserInfoV2 LIZJ;
    public final QaUserInfoV2 LIZLLL;
    public final List<ReplyAuthorInfoV2> LJ;
    public final Integer LJFF;
    public final String LJI;
    public final Boolean LJII;
    public final Integer LJIIIIZZ;
    public final Integer LJIIIZ;
    public final QaCommentStructV2 LJIIJ;

    public static final class Companion {
        public final KSerializer<QuestionStickerStructV2> serializer() {
            return C368510EQc.LIZ;
        }
    }

    public QuestionStickerStructV2() {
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

    public QuestionStickerStructV2(int i, String str, Integer num, QaUserInfoV2 qaUserInfoV2, QaUserInfoV2 qaUserInfoV22, List list, Integer num2, String str2, Boolean bool, Integer num3, Integer num4, QaCommentStructV2 qaCommentStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368510EQc.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = qaUserInfoV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = qaUserInfoV22;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = list;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = bool;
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
            this.LJIIJ = qaCommentStructV2;
        }
    }
}
