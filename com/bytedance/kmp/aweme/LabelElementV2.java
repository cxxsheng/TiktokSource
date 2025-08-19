package com.bytedance.kmp.aweme;

import X.C365770EFo;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LabelElementV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final LabelTextInfoV2 LIZIZ;
    public final LabelMultiTextsInfoV2 LIZJ;
    public final LabelMultiImagesInfoV2 LIZLLL;
    public final String LJ;
    public final String LJFF;

    public static final class Companion {
        public final KSerializer<LabelElementV2> serializer() {
            return C365770EFo.LIZ;
        }
    }

    public LabelElementV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public LabelElementV2(int i, Integer num, LabelTextInfoV2 labelTextInfoV2, LabelMultiTextsInfoV2 labelMultiTextsInfoV2, LabelMultiImagesInfoV2 labelMultiImagesInfoV2, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365770EFo.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = labelTextInfoV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = labelMultiTextsInfoV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = labelMultiImagesInfoV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str2;
        }
    }
}
