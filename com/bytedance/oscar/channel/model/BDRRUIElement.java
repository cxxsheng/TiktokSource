package com.bytedance.oscar.channel.model;

/* loaded from: classes14.dex */
public final class BDRRUIElement {
    public boolean empty;
    public int idx;
    public boolean isUserInteractionEnabled;
    public int parent;
    public UIElementCodeInfo codeInfo = new UIElementCodeInfo();
    public UIElementFrameRoot frameRoot = new UIElementFrameRoot();
    public String snapshot = "";

    public final UIElementCodeInfo getCodeInfo() {
        return this.codeInfo;
    }

    public final boolean getEmpty() {
        return this.empty;
    }

    public final UIElementFrameRoot getFrameRoot() {
        return this.frameRoot;
    }

    public final int getIdx() {
        return this.idx;
    }

    public final int getParent() {
        return this.parent;
    }

    public final String getSnapshot() {
        return this.snapshot;
    }

    public final boolean isUserInteractionEnabled() {
        return this.isUserInteractionEnabled;
    }

    public final void setCodeInfo(UIElementCodeInfo uIElementCodeInfo) {
        this.codeInfo = uIElementCodeInfo;
    }

    public final void setEmpty(boolean z) {
        this.empty = z;
    }

    public final void setFrameRoot(UIElementFrameRoot uIElementFrameRoot) {
        this.frameRoot = uIElementFrameRoot;
    }

    public final void setIdx(int i) {
        this.idx = i;
    }

    public final void setParent(int i) {
        this.parent = i;
    }

    public final void setSnapshot(String str) {
        this.snapshot = str;
    }

    public final void setUserInteractionEnabled(boolean z) {
        this.isUserInteractionEnabled = z;
    }
}
