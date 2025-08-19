package com.bytedance.bdp.app.miniapp.se.video;

/* loaded from: classes30.dex */
public final class StickerIdAndCutTemplateIdBothExistError extends VideoProcessError {
    public StickerIdAndCutTemplateIdBothExistError() {
        super("stickerId and cutTemplateId are mutually exclusive");
    }
}
