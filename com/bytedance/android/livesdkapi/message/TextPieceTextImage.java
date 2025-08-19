package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.message.ITextPieceTextImage;

/* loaded from: classes27.dex */
public class TextPieceTextImage extends TextPieceImage implements ITextPieceTextImage {
    public int textColor;
    public String textContent;
    public float textSizeRate;
    public int textType;

    @Override // com.bytedance.android.live.base.model.message.ITextPieceTextImage
    public int getTextColor() {
        return this.textColor;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceTextImage
    public String getTextContent() {
        return this.textContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceTextImage
    public float getTextSizeRate() {
        return this.textSizeRate;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceTextImage
    public int getTextType() {
        return this.textType;
    }

    public TextPieceTextImage() {
        this.extraOpt = ITextPieceImage.ExtraOpt.OTHER;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceTextImage
    public void setTextColor(int i) {
        this.textColor = i;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceTextImage
    public void setTextContent(String str) {
        this.textContent = str;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceTextImage
    public void setTextSizeRate(float f) {
        this.textSizeRate = f;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceTextImage
    public void setTextType(int i) {
        this.textType = i;
    }
}
