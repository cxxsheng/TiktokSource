package com.bytedance.oscar.channel.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes14.dex */
public final class NewBDRRUIElement {

    @SerializedName("idx")
    public int idx;

    @SerializedName("parent")
    public int parent;

    @SerializedName("cls")
    public String cls = "";

    @SerializedName("label")
    public String label = "";

    @SerializedName("text")
    public String text = "";

    @SerializedName("bbox")
    public List<Integer> bbox = CollectionsKt__CollectionsKt.emptyList();

    public final List<Integer> getBbox() {
        return this.bbox;
    }

    public final String getCls() {
        return this.cls;
    }

    public final int getIdx() {
        return this.idx;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getParent() {
        return this.parent;
    }

    public final String getText() {
        return this.text;
    }

    public final void setBbox(List<Integer> list) {
        this.bbox = list;
    }

    public final void setCls(String str) {
        this.cls = str;
    }

    public final void setIdx(int i) {
        this.idx = i;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setParent(int i) {
        this.parent = i;
    }

    public final void setText(String str) {
        this.text = str;
    }
}
