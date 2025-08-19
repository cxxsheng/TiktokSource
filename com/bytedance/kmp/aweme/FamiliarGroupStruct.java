package com.bytedance.kmp.aweme;

import X.C364180E9l;
import X.C364700EBl;
import X.C365140EDd;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FamiliarGroupStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI = {new ArrayListSerializer(C365140EDd.LIZ), null, null, new ArrayListSerializer(C364700EBl.LIZ), null, null};
    public final List<FamiliarGroupItemStruct> LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final List<FamiliarGroupIdStruct> LIZLLL;
    public final Integer LJ;
    public final String LJFF;

    public static final class Companion {
        public final KSerializer<FamiliarGroupStruct> serializer() {
            return C364180E9l.LIZ;
        }
    }

    public FamiliarGroupStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public FamiliarGroupStruct(int i, List list, Integer num, Integer num2, List list2, Integer num3, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364180E9l.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str;
        }
    }
}
