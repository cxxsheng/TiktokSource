package com.ss.android.ugc.aweme.editSticker.compile;

import X.C0T1R;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;

/* loaded from: classes10.dex */
public class TextStickerCompileResult extends C0T1R {
    public boolean innerTextImage;
    public float normalizedHeight;
    public float normalizedWidth;
    public TextStickerData textStickerData;

    public float getNormalizedHeight() {
        return this.normalizedHeight;
    }

    public float getNormalizedWidth() {
        return this.normalizedWidth;
    }

    public boolean isTextImage() {
        return this.innerTextImage;
    }

    public void setNormalizedHeight(float f) {
        this.normalizedHeight = f;
    }

    public void setNormalizedWidth(float f) {
        this.normalizedWidth = f;
    }

    public void setTextImage(boolean z) {
        this.innerTextImage = z;
    }

    public TextStickerCompileResult(TextStickerData textStickerData, C0T1R c0t1r) {
        super(c0t1r);
        this.textStickerData = textStickerData;
    }

    public TextStickerCompileResult(String str, int i, int i2) {
        super(str, i, i2);
    }

    public TextStickerCompileResult(String str, int i, int i2, TextStickerData textStickerData) {
        super(str, i, i2);
        this.textStickerData = textStickerData;
    }
}
