package com.bytedance.minigame.merge.appbase.service.shortcut.dialog;

/* loaded from: classes4.dex */
public class SingleSpanView {
    public int align;
    public TextSpan span;
    public boolean visibility;

    public int getAlign() {
        return this.align;
    }

    public TextSpan getSpan() {
        return this.span;
    }

    public boolean isVisibility() {
        return this.visibility;
    }

    public SingleSpanView() {
        this.visibility = true;
        this.align = 17;
    }

    public void setAlign(int i) {
        this.align = i;
    }

    public void setSpan(TextSpan textSpan) {
        this.span = textSpan;
    }

    public void setVisibility(boolean z) {
        this.visibility = z;
    }

    public SingleSpanView(TextSpan textSpan) {
        this.visibility = true;
        this.align = 17;
        this.span = textSpan;
    }

    public SingleSpanView(TextSpan textSpan, boolean z, int i) {
        this.span = textSpan;
        this.visibility = z;
        this.align = i;
    }
}
