package com.bytedance.kmp.aweme;

import X.C958250aw0;
import X.C958370awC;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class VoteStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {null, null, null, null, new ArrayListSerializer(C958250aw0.LIZ), null, null};
    public final Long LIZ;
    public final Long LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final List<VoteOptionStructV2> LJ;
    public final Long LJFF;
    public final Long LJI;

    public static final class Companion {
        public final KSerializer<VoteStructV2> serializer() {
            return C958370awC.LIZ;
        }
    }

    public VoteStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public VoteStructV2(int i, Long l, Long l2, Integer num, String str, List list, Long l3, Long l4) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C958370awC.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = list;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = l4;
        }
    }
}
