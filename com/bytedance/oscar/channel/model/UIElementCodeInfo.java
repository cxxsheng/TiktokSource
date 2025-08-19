package com.bytedance.oscar.channel.model;

/* loaded from: classes14.dex */
public final class UIElementCodeInfo {
    public boolean empty;
    public String text = "";
    public String label = "";
    public String cls = "";
    public String fullCls = "";
    public CodeInfoPresentation presentation = new CodeInfoPresentation();
    public boolean isVisible = true;

    public final String getCls() {
        return this.cls;
    }

    public final boolean getEmpty() {
        return this.empty;
    }

    public final String getFullCls() {
        return this.fullCls;
    }

    public final String getLabel() {
        return this.label;
    }

    public final CodeInfoPresentation getPresentation() {
        return this.presentation;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public final void setCls(String str) {
        this.cls = str;
    }

    public final void setEmpty(boolean z) {
        this.empty = z;
    }

    public final void setFullCls(String str) {
        this.fullCls = str;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setPresentation(CodeInfoPresentation codeInfoPresentation) {
        this.presentation = codeInfoPresentation;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setVisible(boolean z) {
        this.isVisible = z;
    }
}
