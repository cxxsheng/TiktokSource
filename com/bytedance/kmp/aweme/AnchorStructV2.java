package com.bytedance.kmp.aweme;

import X.C0E92;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AnchorStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final AnchorWikipediaStructV2 LIZJ;
    public final AnchorShopLinkStructV2 LIZLLL;
    public final AnchorCommonStructV2 LJ;
    public final String LJFF;

    public static final class Companion {
        public final KSerializer<AnchorStructV2> serializer() {
            return C0E92.LIZ;
        }
    }

    public AnchorStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public AnchorStructV2(int i, Integer num, Integer num2, AnchorWikipediaStructV2 anchorWikipediaStructV2, AnchorShopLinkStructV2 anchorShopLinkStructV2, AnchorCommonStructV2 anchorCommonStructV2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E92.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = anchorWikipediaStructV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = anchorShopLinkStructV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = anchorCommonStructV2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str;
        }
    }
}
