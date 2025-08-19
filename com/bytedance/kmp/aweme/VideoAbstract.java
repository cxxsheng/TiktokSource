package com.bytedance.kmp.aweme;

import X.C0E8T;
import X.C364010E8u;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class VideoAbstract {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJ = {null, null, null, new ArrayListSerializer(TextExtraStructV2$$serializer.LIZ), null, new ArrayListSerializer(C364010E8u.LIZ), null, null, null, null};
    public final Integer LIZ;
    public final Long LIZIZ;
    public final String LIZJ;
    public final List<TextExtraStructV2> LIZLLL;
    public final Integer LJ;
    public final List<VideoAbstractSections> LJFF;
    public final String LJI;
    public final Integer LJII;
    public final VideoAbstractPrefix LJIIIIZZ;
    public final VideoShortAnswer LJIIIZ;

    public static final class Companion {
        public final KSerializer<VideoAbstract> serializer() {
            return C0E8T.LIZ;
        }
    }

    public VideoAbstract() {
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
    }

    public VideoAbstract(int i, Integer num, Long l, String str, List list, Integer num2, List list2, String str2, Integer num3, VideoAbstractPrefix videoAbstractPrefix, VideoShortAnswer videoShortAnswer) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E8T.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = num3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = videoAbstractPrefix;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = videoShortAnswer;
        }
    }
}
