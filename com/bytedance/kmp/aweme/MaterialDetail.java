package com.bytedance.kmp.aweme;

import X.C368050EOi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MaterialDetail {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final NewFaceStickerStructV2 LIZIZ;
    public final UlikeTemplateStruct LIZJ;
    public final AwemeStructV2 LIZLLL;
    public final TemplateInfoV2 LJ;
    public final Integer LJFF;

    public static final class Companion {
        public final KSerializer<MaterialDetail> serializer() {
            return C368050EOi.LIZ;
        }
    }

    public MaterialDetail() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public MaterialDetail(int i, Integer num, NewFaceStickerStructV2 newFaceStickerStructV2, UlikeTemplateStruct ulikeTemplateStruct, AwemeStructV2 awemeStructV2, TemplateInfoV2 templateInfoV2, Integer num2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368050EOi.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = newFaceStickerStructV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = ulikeTemplateStruct;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = awemeStructV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = templateInfoV2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num2;
        }
    }
}
