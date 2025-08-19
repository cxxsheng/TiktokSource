package com.bytedance.kmp.aweme;

import X.C0EJ5;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TagInteractionStickerStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final CustomTagInteractionStickerStructV2 LIZLLL;
    public final UserTagInteractionStickerStructV2 LJ;
    public final PoiTagInteractionStickerStructV2 LJFF;
    public final ProductTagInteractionStickerStructV2 LJI;
    public final BrandTagInteractionStickerStructV2 LJII;
    public final String LJIIIIZZ;
    public final AdTagInteractionStickerStructV2 LJIIIZ;
    public final LifeCardTagInteractionStickerStructV2 LJIIJ;
    public final ShootPositionTagInteractionStickerStructV2 LJIIJJI;

    public static final class Companion {
        public final KSerializer<TagInteractionStickerStructV2> serializer() {
            return C0EJ5.LIZ;
        }
    }

    public TagInteractionStickerStructV2() {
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
    }

    public TagInteractionStickerStructV2(int i, Integer num, Integer num2, String str, CustomTagInteractionStickerStructV2 customTagInteractionStickerStructV2, UserTagInteractionStickerStructV2 userTagInteractionStickerStructV2, PoiTagInteractionStickerStructV2 poiTagInteractionStickerStructV2, ProductTagInteractionStickerStructV2 productTagInteractionStickerStructV2, BrandTagInteractionStickerStructV2 brandTagInteractionStickerStructV2, String str2, AdTagInteractionStickerStructV2 adTagInteractionStickerStructV2, LifeCardTagInteractionStickerStructV2 lifeCardTagInteractionStickerStructV2, ShootPositionTagInteractionStickerStructV2 shootPositionTagInteractionStickerStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EJ5.LIZIZ);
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
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = customTagInteractionStickerStructV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = userTagInteractionStickerStructV2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = poiTagInteractionStickerStructV2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = productTagInteractionStickerStructV2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = brandTagInteractionStickerStructV2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = adTagInteractionStickerStructV2;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = lifeCardTagInteractionStickerStructV2;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = shootPositionTagInteractionStickerStructV2;
        }
    }
}
