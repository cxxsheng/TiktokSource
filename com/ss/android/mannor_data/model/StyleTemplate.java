package com.ss.android.mannor_data.model;

import X.C215120190p;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes40.dex */
public final class StyleTemplate implements Serializable, Parcelable {
    public static final Parcelable.Creator<StyleTemplate> CREATOR = new C445510HSg(StyleTemplate.class);
    public static final C215120190p Companion = new Object() { // from class: X.190p
    };

    @SerializedName("component_data")
    public Map<String, ComponentData> componentDataMap;

    @SerializedName("component_relation")
    public Map<String, ComponentRelation> componentRelationMap;

    @SerializedName("template_id")
    public int templateId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.templateId);
        parcel.writeMap(this.componentRelationMap);
        parcel.writeMap(this.componentDataMap);
    }

    public StyleTemplate() {
    }

    public final Map<String, ComponentData> getComponentDataMap() {
        return this.componentDataMap;
    }

    public final Map<String, ComponentRelation> getComponentRelationMap() {
        return this.componentRelationMap;
    }

    public final int getTemplateId() {
        return this.templateId;
    }

    public final void setComponentDataMap(Map<String, ComponentData> map) {
        this.componentDataMap = map;
    }

    public final void setComponentRelationMap(Map<String, ComponentRelation> map) {
        this.componentRelationMap = map;
    }

    public final void setTemplateId(int i) {
        this.templateId = i;
    }

    public StyleTemplate(Parcel parcel) {
        this.templateId = parcel.readInt();
        this.componentRelationMap = parcel.readHashMap(StyleTemplate.class.getClassLoader());
        this.componentDataMap = parcel.readHashMap(StyleTemplate.class.getClassLoader());
    }
}
