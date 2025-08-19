package com.bytedance.kmp.aweme;

import X.C0E96;
import X.C0E9Q;
import X.C364660EBh;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RecommendChapterInfoV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {new ArrayListSerializer(C0E9Q.LIZ), null, null, null, null, null, new ArrayListSerializer(C364660EBh.LIZ)};
    public final List<ChapterInfoV2> LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final int[] LJFF;
    public final List<ChapterBarColorInfoV2> LJI;

    public static final class Companion {
        public final KSerializer<RecommendChapterInfoV2> serializer() {
            return C0E96.LIZ;
        }
    }

    public RecommendChapterInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public RecommendChapterInfoV2(int i, List list, Integer num, Integer num2, String str, Integer num3, int[] iArr, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E96.LIZIZ);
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
            this.LIZLLL = str;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = iArr;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = list2;
        }
    }
}
