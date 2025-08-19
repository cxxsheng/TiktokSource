package com.ss.android.ugc.aweme.services.social.composer.slabs;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TextSticker extends InteractSticker {
    public String fontType;
    public Pair<Float, Float> offsetFromCanvas;
    public TextInteractInfo textInteractInfo;
    public boolean useVE;
    public String text = "";
    public int textColor = -1;
    public int fontSize = 28;
    public float alpha = 1.0f;
    public int align = 2;
    public int mode = -1;
    public int maxWidth = -1;
    public boolean editable = true;

    public final int getAlign() {
        return this.align;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final boolean getEditable() {
        return this.editable;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final String getFontType() {
        return this.fontType;
    }

    public final int getMaxWidth() {
        return this.maxWidth;
    }

    public final int getMode() {
        return this.mode;
    }

    public final Pair<Float, Float> getOffsetFromCanvas() {
        return this.offsetFromCanvas;
    }

    public final String getText() {
        return this.text;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final TextInteractInfo getTextInteractInfo() {
        return this.textInteractInfo;
    }

    public final boolean getUseVE() {
        return this.useVE;
    }

    public final void setAlign(int i) {
        this.align = i;
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setEditable(boolean z) {
        this.editable = z;
    }

    public final void setFontSize(int i) {
        this.fontSize = i;
    }

    public final void setFontType(String str) {
        this.fontType = str;
    }

    public final void setMaxWidth(int i) {
        this.maxWidth = i;
    }

    public final void setMode(int i) {
        this.mode = i;
    }

    public final void setOffsetFromCanvas(Pair<Float, Float> pair) {
        this.offsetFromCanvas = pair;
    }

    public final void setTextColor(int i) {
        this.textColor = i;
    }

    public final void setUseVE(boolean z) {
        this.useVE = z;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public final TextInteractInfo interactInfo(Function1<? super TextInteractInfo, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        TextInteractInfo textInteractInfo = new TextInteractInfo();
        this.textInteractInfo = textInteractInfo;
        Intrinsics.checkNotNull(textInteractInfo);
        init.invoke(textInteractInfo);
        TextInteractInfo textInteractInfo2 = this.textInteractInfo;
        Intrinsics.checkNotNull(textInteractInfo2);
        return textInteractInfo2;
    }
}
