package com.bytedance.kmp.aweme;

import X.C368660EQr;
import X.C368670EQs;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RelationReasonExtraStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI = {null, null, new ArrayListSerializer(C368670EQs.LIZ), null, null, null};
    public final String LIZ;
    public final Integer LIZIZ;
    public final List<UserLiteStruct> LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final String LJFF;

    public static final class Companion {
        public final KSerializer<RelationReasonExtraStruct> serializer() {
            return C368660EQr.LIZ;
        }
    }

    public RelationReasonExtraStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public RelationReasonExtraStruct(int i, String str, Integer num, List list, Integer num2, Integer num3, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368660EQr.LIZIZ);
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
            this.LIZJ = list;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str2;
        }
    }
}
