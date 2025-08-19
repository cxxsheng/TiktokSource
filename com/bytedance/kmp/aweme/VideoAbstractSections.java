package com.bytedance.kmp.aweme;

import X.C364010E8u;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class VideoAbstractSections {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI = {null, null, null, new ArrayListSerializer(TextExtraStructV2$$serializer.LIZ), null, null};
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<TextExtraStructV2> LIZLLL;
    public final Long LJ;
    public final Long LJFF;

    public static final class Companion {
        public final KSerializer<VideoAbstractSections> serializer() {
            return C364010E8u.LIZ;
        }
    }

    public VideoAbstractSections() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public VideoAbstractSections(int i, Integer num, String str, String str2, List list, Long l, Long l2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364010E8u.LIZIZ);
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
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l2;
        }
    }
}
