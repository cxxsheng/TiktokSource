package com.bytedance.minigame.merge.appbase.service.shortcut.dialog;

import java.util.List;

/* loaded from: classes4.dex */
public class MultiSpanView {
    public int align;
    public List<TextSpan> spans;
    public boolean visibility;

    public int getAlign() {
        return this.align;
    }

    public List<TextSpan> getSpans() {
        return this.spans;
    }

    public boolean isVisibility() {
        return this.visibility;
    }

    public MultiSpanView() {
        this.visibility = true;
        this.align = 17;
    }

    public void setAlign(int i) {
        this.align = i;
    }

    public void setSpans(List<TextSpan> list) {
        this.spans = list;
    }

    public void setVisibility(boolean z) {
        this.visibility = z;
    }

    public MultiSpanView(List<TextSpan> list) {
        this.visibility = true;
        this.align = 17;
        this.spans = list;
    }

    public MultiSpanView(List<TextSpan> list, boolean z, int i) {
        this.spans = list;
        this.visibility = z;
        this.align = i;
    }
}
