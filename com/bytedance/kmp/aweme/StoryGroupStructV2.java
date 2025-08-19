package com.bytedance.kmp.aweme;

import X.C0EJQ;
import X.C0EJR;
import X.C366130EGy;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class StoryGroupStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIILIIL = {new ArrayListSerializer(C0EJR.LIZ), null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(C366130EGy.LIZ)};
    public final List<StoryStructV2> LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final String LJFF;
    public final Long LJI;
    public final Long LJII;
    public final Boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final Integer LJIIJ;
    public final String LJIIJJI;
    public final List<NewStoryIdStructV2> LJIIL;

    public static final class Companion {
        public final KSerializer<StoryGroupStructV2> serializer() {
            return C0EJQ.LIZ;
        }
    }

    public StoryGroupStructV2() {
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
    }

    public StoryGroupStructV2(int i, List list, Integer num, Integer num2, Long l, Long l2, String str, Long l3, Long l4, Boolean bool, String str2, Integer num3, String str3, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EJQ.LIZIZ);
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
            this.LJIIIIZZ = bool;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str2;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = num3;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = str3;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = list2;
        }
    }
}
