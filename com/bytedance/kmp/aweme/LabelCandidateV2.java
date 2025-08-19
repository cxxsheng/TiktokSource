package com.bytedance.kmp.aweme;

import X.C364040E8x;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LabelCandidateV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Long LIZIZ;
    public final Integer LIZJ;
    public final StaticLabelInfoV2 LIZLLL;
    public final DynamicLabelsInfoV2 LJ;
    public final String LJFF;
    public final String LJI;

    public static final class Companion {
        public final KSerializer<LabelCandidateV2> serializer() {
            return C364040E8x.LIZ;
        }
    }

    public LabelCandidateV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public LabelCandidateV2(int i, String str, Long l, Integer num, StaticLabelInfoV2 staticLabelInfoV2, DynamicLabelsInfoV2 dynamicLabelsInfoV2, String str2, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364040E8x.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = staticLabelInfoV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = dynamicLabelsInfoV2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str3;
        }
    }
}
