package com.bytedance.ies.ugc.aweme.horizon.presenter;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ViewInfo {

    @SerializedName("alpha")
    public Object alpha;

    @SerializedName("clickable")
    public Object clickable;

    @SerializedName("layout")
    public Object layout;

    @SerializedName("layout_gravity")
    public Object layoutGravity;

    @SerializedName("margin")
    public Object margin;

    @SerializedName("matrix")
    public Object matrix;

    @SerializedName("view_name")
    public Object name;

    @SerializedName("padding")
    public Object padding;

    @SerializedName("pivot")
    public Object pivot;

    @SerializedName("scale")
    public Object scale;

    @SerializedName("scroll")
    public Object scroll;

    @SerializedName("translate")
    public Object translate;

    @SerializedName("visibility")
    public Object visibility;

    public final ViewInfo copy(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13) {
        return new ViewInfo(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewInfo)) {
            return false;
        }
        ViewInfo viewInfo = (ViewInfo) obj;
        return Intrinsics.areEqual(this.name, viewInfo.name) && Intrinsics.areEqual(this.matrix, viewInfo.matrix) && Intrinsics.areEqual(this.translate, viewInfo.translate) && Intrinsics.areEqual(this.visibility, viewInfo.visibility) && Intrinsics.areEqual(this.scale, viewInfo.scale) && Intrinsics.areEqual(this.clickable, viewInfo.clickable) && Intrinsics.areEqual(this.alpha, viewInfo.alpha) && Intrinsics.areEqual(this.padding, viewInfo.padding) && Intrinsics.areEqual(this.margin, viewInfo.margin) && Intrinsics.areEqual(this.layout, viewInfo.layout) && Intrinsics.areEqual(this.scroll, viewInfo.scroll) && Intrinsics.areEqual(this.pivot, viewInfo.pivot) && Intrinsics.areEqual(this.layoutGravity, viewInfo.layoutGravity);
    }

    public int hashCode() {
        Object obj = this.name;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.matrix;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.translate;
        int iHashCode3 = (iHashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Object obj4 = this.visibility;
        int iHashCode4 = (iHashCode3 + (obj4 == null ? 0 : obj4.hashCode())) * 31;
        Object obj5 = this.scale;
        int iHashCode5 = (iHashCode4 + (obj5 == null ? 0 : obj5.hashCode())) * 31;
        Object obj6 = this.clickable;
        int iHashCode6 = (iHashCode5 + (obj6 == null ? 0 : obj6.hashCode())) * 31;
        Object obj7 = this.alpha;
        int iHashCode7 = (iHashCode6 + (obj7 == null ? 0 : obj7.hashCode())) * 31;
        Object obj8 = this.padding;
        int iHashCode8 = (iHashCode7 + (obj8 == null ? 0 : obj8.hashCode())) * 31;
        Object obj9 = this.margin;
        int iHashCode9 = (iHashCode8 + (obj9 == null ? 0 : obj9.hashCode())) * 31;
        Object obj10 = this.layout;
        int iHashCode10 = (iHashCode9 + (obj10 == null ? 0 : obj10.hashCode())) * 31;
        Object obj11 = this.scroll;
        int iHashCode11 = (iHashCode10 + (obj11 == null ? 0 : obj11.hashCode())) * 31;
        Object obj12 = this.pivot;
        int iHashCode12 = (iHashCode11 + (obj12 == null ? 0 : obj12.hashCode())) * 31;
        Object obj13 = this.layoutGravity;
        return iHashCode12 + (obj13 != null ? obj13.hashCode() : 0);
    }

    public String toString() {
        return "ViewInfo(name=" + this.name + ", matrix=" + this.matrix + ", translate=" + this.translate + ", visibility=" + this.visibility + ", scale=" + this.scale + ", clickable=" + this.clickable + ", alpha=" + this.alpha + ", padding=" + this.padding + ", margin=" + this.margin + ", layout=" + this.layout + ", scroll=" + this.scroll + ", pivot=" + this.pivot + ", layoutGravity=" + this.layoutGravity + ')';
    }

    public final Object getAlpha() {
        return this.alpha;
    }

    public final Object getClickable() {
        return this.clickable;
    }

    public final Object getLayout() {
        return this.layout;
    }

    public final Object getLayoutGravity() {
        return this.layoutGravity;
    }

    public final Object getMargin() {
        return this.margin;
    }

    public final Object getMatrix() {
        return this.matrix;
    }

    public final Object getName() {
        return this.name;
    }

    public final Object getPadding() {
        return this.padding;
    }

    public final Object getPivot() {
        return this.pivot;
    }

    public final Object getScale() {
        return this.scale;
    }

    public final Object getScroll() {
        return this.scroll;
    }

    public final Object getTranslate() {
        return this.translate;
    }

    public final Object getVisibility() {
        return this.visibility;
    }

    public ViewInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAlpha(Object obj) {
        this.alpha = obj;
    }

    public final void setClickable(Object obj) {
        this.clickable = obj;
    }

    public final void setLayout(Object obj) {
        this.layout = obj;
    }

    public final void setLayoutGravity(Object obj) {
        this.layoutGravity = obj;
    }

    public final void setMargin(Object obj) {
        this.margin = obj;
    }

    public final void setMatrix(Object obj) {
        this.matrix = obj;
    }

    public final void setName(Object obj) {
        this.name = obj;
    }

    public final void setPadding(Object obj) {
        this.padding = obj;
    }

    public final void setPivot(Object obj) {
        this.pivot = obj;
    }

    public final void setScale(Object obj) {
        this.scale = obj;
    }

    public final void setScroll(Object obj) {
        this.scroll = obj;
    }

    public final void setTranslate(Object obj) {
        this.translate = obj;
    }

    public final void setVisibility(Object obj) {
        this.visibility = obj;
    }

    public ViewInfo(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13) {
        this.name = obj;
        this.matrix = obj2;
        this.translate = obj3;
        this.visibility = obj4;
        this.scale = obj5;
        this.clickable = obj6;
        this.alpha = obj7;
        this.padding = obj8;
        this.margin = obj9;
        this.layout = obj10;
        this.scroll = obj11;
        this.pivot = obj12;
        this.layoutGravity = obj13;
    }
}
