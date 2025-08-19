package com.relax.runtime.gen;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MeasureOptions {
    public ArrayList<Integer> attributeKeys;
    public ArrayList<Object> attributeValues;
    public Double maxWidth;
    public Boolean showContent;
    public ArrayList<Integer> textModifierIds;

    public final MeasureOptions copy(Boolean bool, Double d, ArrayList<Integer> arrayList, ArrayList<Integer> arrayList2, ArrayList<Object> arrayList3) {
        return new MeasureOptions(bool, d, arrayList, arrayList2, arrayList3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MeasureOptions)) {
            return false;
        }
        MeasureOptions measureOptions = (MeasureOptions) obj;
        return Intrinsics.areEqual(this.showContent, measureOptions.showContent) && Intrinsics.areEqual((Object) this.maxWidth, (Object) measureOptions.maxWidth) && Intrinsics.areEqual(this.textModifierIds, measureOptions.textModifierIds) && Intrinsics.areEqual(this.attributeKeys, measureOptions.attributeKeys) && Intrinsics.areEqual(this.attributeValues, measureOptions.attributeValues);
    }

    public int hashCode() {
        Boolean bool = this.showContent;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d = this.maxWidth;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        ArrayList<Integer> arrayList = this.textModifierIds;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<Integer> arrayList2 = this.attributeKeys;
        int iHashCode4 = (iHashCode3 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        ArrayList<Object> arrayList3 = this.attributeValues;
        return iHashCode4 + (arrayList3 != null ? arrayList3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MeasureOptions(showContent=");
        sb.append(this.showContent);
        sb.append(", maxWidth=");
        sb.append(this.maxWidth);
        sb.append(", textModifierIds=");
        sb.append(this.textModifierIds);
        sb.append(", attributeKeys=");
        sb.append(this.attributeKeys);
        sb.append(", attributeValues=");
        sb.append(this.attributeValues);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<Integer> getAttributeKeys() {
        return this.attributeKeys;
    }

    public final ArrayList<Object> getAttributeValues() {
        return this.attributeValues;
    }

    public final Double getMaxWidth() {
        return this.maxWidth;
    }

    public final Boolean getShowContent() {
        return this.showContent;
    }

    public final ArrayList<Integer> getTextModifierIds() {
        return this.textModifierIds;
    }

    public final void setAttributeKeys(ArrayList<Integer> arrayList) {
        this.attributeKeys = arrayList;
    }

    public final void setAttributeValues(ArrayList<Object> arrayList) {
        this.attributeValues = arrayList;
    }

    public final void setMaxWidth(Double d) {
        this.maxWidth = d;
    }

    public final void setShowContent(Boolean bool) {
        this.showContent = bool;
    }

    public final void setTextModifierIds(ArrayList<Integer> arrayList) {
        this.textModifierIds = arrayList;
    }

    public MeasureOptions(Boolean bool, Double d, ArrayList<Integer> arrayList, ArrayList<Integer> arrayList2, ArrayList<Object> arrayList3) {
        this.showContent = bool;
        this.maxWidth = d;
        this.textModifierIds = arrayList;
        this.attributeKeys = arrayList2;
        this.attributeValues = arrayList3;
    }
}
