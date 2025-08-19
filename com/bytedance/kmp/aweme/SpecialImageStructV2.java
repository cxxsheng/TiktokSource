package com.bytedance.kmp.aweme;

import X.C0E8X;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SpecialImageStructV2 {
    public static final Companion Companion = new Companion();
    public final ImageDescInfoV2 LIZ;
    public final ProductImagePriceInfoV2 LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final LifeEvaluationImageInfoV2 LJ;
    public final String LJFF;
    public final ProductCommentImageInfoV2 LJI;
    public final LifeCardTransImageInfoStructV2 LJII;

    public static final class Companion {
        public final KSerializer<SpecialImageStructV2> serializer() {
            return C0E8X.LIZ;
        }
    }

    public SpecialImageStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }

    public SpecialImageStructV2(int i, ImageDescInfoV2 imageDescInfoV2, ProductImagePriceInfoV2 productImagePriceInfoV2, String str, Integer num, LifeEvaluationImageInfoV2 lifeEvaluationImageInfoV2, String str2, ProductCommentImageInfoV2 productCommentImageInfoV2, LifeCardTransImageInfoStructV2 lifeCardTransImageInfoStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E8X.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = imageDescInfoV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = productImagePriceInfoV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = lifeEvaluationImageInfoV2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = productCommentImageInfoV2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = lifeCardTransImageInfoStructV2;
        }
    }
}
