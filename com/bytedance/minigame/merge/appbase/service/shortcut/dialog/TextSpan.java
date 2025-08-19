package com.bytedance.minigame.merge.appbase.service.shortcut.dialog;

import com.bytedance.minigame.merge.appbase.service.shortcut.dialog.DialogConfig;

/* loaded from: classes4.dex */
public class TextSpan {
    public Builder builder;
    public String text;
    public DialogConfig.TextClickListener textClickListener;
    public int textColor;
    public float textSize;
    public int typeFace;

    public Builder getBuilder() {
        return this.builder;
    }

    public String getText() {
        return this.text;
    }

    public DialogConfig.TextClickListener getTextClickListener() {
        return this.textClickListener;
    }

    public int getTextColor() {
        return this.textColor;
    }

    public float getTextSize() {
        return this.textSize;
    }

    public int getTypeFace() {
        return this.typeFace;
    }

    public static class Builder {
        public TextSpan mTextSpan = new TextSpan();

        public TextSpan build() {
            TextSpan textSpan = this.mTextSpan;
            textSpan.builder = this;
            return textSpan;
        }

        public Builder setClickCallback(DialogConfig.TextClickListener textClickListener) {
            this.mTextSpan.textClickListener = textClickListener;
            return this;
        }

        public Builder setText(String str) {
            this.mTextSpan.text = str;
            return this;
        }

        public Builder setTextColor(int i) {
            this.mTextSpan.textColor = i;
            return this;
        }

        public Builder setTextSize(float f) {
            this.mTextSpan.textSize = f;
            return this;
        }

        public Builder setTypeFace(int i) {
            this.mTextSpan.typeFace = i;
            return this;
        }
    }
}
