package com.bytedance.kmp.aweme;

import X.C0E95;
import X.C0EBG;
import X.C365130EDc;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CFGroupStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIZ = {new ArrayListSerializer(C365130EDc.LIZ), null, null, null, null, null, null, null, new ArrayListSerializer(C0EBG.LIZ)};
    public final List<CFStructV2> LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final String LJFF;
    public final Long LJI;
    public final Long LJII;
    public final List<CFIdStructV2> LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<CFGroupStructV2> serializer() {
            return C0E95.LIZ;
        }
    }

    public CFGroupStructV2() {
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

    public CFGroupStructV2(int i, List list, Integer num, Integer num2, Long l, Long l2, String str, Long l3, Long l4, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E95.LIZIZ);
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
            this.LIZLLL = l;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = l3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = l4;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = list2;
        }
    }
}
