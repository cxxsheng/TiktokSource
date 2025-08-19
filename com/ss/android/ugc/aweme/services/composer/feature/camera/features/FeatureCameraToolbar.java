package com.ss.android.ugc.aweme.services.composer.feature.camera.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.camera.ToolbarPrompt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class FeatureCameraToolbar implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureCameraToolbar> CREATOR = new Creator();

    @SerializedName("config_ui")
    public List<FeatureCameraToolbarUIConfig> configUI;

    @SerializedName("exposed_count")
    public Integer exposedCount;

    @SerializedName("force_all_text_not_disappear")
    public Boolean forceAllTextNotDisappear;

    @SerializedName("force_content_desc_under")
    public Boolean forceContentDescUnder;

    @SerializedName("force_disable_toolbar_items")
    public List<String> forceDisableToolbarItems;

    @SerializedName("force_expand")
    public Boolean forceExpand;

    @SerializedName("permanent_section_config")
    public List<String> permanentSectionConfig;

    @SerializedName("position_and_enable_list")
    public List<String> positionAndEnableList;

    @SerializedName("prompts")
    public List<ToolbarPrompt> prompts;

    /* loaded from: classes2.dex */
    public static final class Creator implements Parcelable.Creator<FeatureCameraToolbar> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraToolbar createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf3 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Integer numValueOf = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(FeatureCameraToolbar.class.getClassLoader()));
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(parcel.readParcelable(FeatureCameraToolbar.class.getClassLoader()));
            }
            return new FeatureCameraToolbar(boolValueOf, boolValueOf2, boolValueOf3, numValueOf, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, arrayListCreateStringArrayList3, arrayList, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraToolbar[] newArray(int i) {
            return new FeatureCameraToolbar[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.forceExpand;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.forceContentDescUnder;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.forceAllTextNotDisappear;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Integer num = this.exposedCount;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeStringList(this.positionAndEnableList);
        dest.writeStringList(this.permanentSectionConfig);
        dest.writeStringList(this.forceDisableToolbarItems);
        List<ToolbarPrompt> list = this.prompts;
        dest.writeInt(list.size());
        Iterator<ToolbarPrompt> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        List<FeatureCameraToolbarUIConfig> list2 = this.configUI;
        dest.writeInt(list2.size());
        Iterator<FeatureCameraToolbarUIConfig> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeParcelable(it2.next(), i);
        }
    }

    public final List<FeatureCameraToolbarUIConfig> getConfigUI() {
        return this.configUI;
    }

    public final Integer getExposedCount() {
        return this.exposedCount;
    }

    public final Boolean getForceAllTextNotDisappear() {
        return this.forceAllTextNotDisappear;
    }

    public final Boolean getForceContentDescUnder() {
        return this.forceContentDescUnder;
    }

    public final List<String> getForceDisableToolbarItems() {
        return this.forceDisableToolbarItems;
    }

    public final Boolean getForceExpand() {
        return this.forceExpand;
    }

    public final List<String> getPermanentSectionConfig() {
        return this.permanentSectionConfig;
    }

    public final List<String> getPositionAndEnableList() {
        return this.positionAndEnableList;
    }

    public final List<ToolbarPrompt> getPrompts() {
        return this.prompts;
    }

    public FeatureCameraToolbar() {
        this(null, null, null, null, null, null, null, new ArrayList(), new ArrayList());
    }

    public final void setExposedCount(Integer num) {
        this.exposedCount = num;
    }

    public final void setForceAllTextNotDisappear(Boolean bool) {
        this.forceAllTextNotDisappear = bool;
    }

    public final void setForceContentDescUnder(Boolean bool) {
        this.forceContentDescUnder = bool;
    }

    public final void setForceDisableToolbarItems(List<String> list) {
        this.forceDisableToolbarItems = list;
    }

    public final void setForceExpand(Boolean bool) {
        this.forceExpand = bool;
    }

    public final void setPermanentSectionConfig(List<String> list) {
        this.permanentSectionConfig = list;
    }

    public final void setPositionAndEnableList(List<String> list) {
        this.positionAndEnableList = list;
    }

    public final void setConfigUI(List<FeatureCameraToolbarUIConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.configUI = list;
    }

    public final void setPrompts(List<ToolbarPrompt> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.prompts = list;
    }

    public FeatureCameraToolbar(Boolean bool, Boolean bool2, Boolean bool3, Integer num, List<String> list, List<String> list2, List<String> list3, List<ToolbarPrompt> prompts, List<FeatureCameraToolbarUIConfig> configUI) {
        Intrinsics.checkNotNullParameter(prompts, "prompts");
        Intrinsics.checkNotNullParameter(configUI, "configUI");
        this.forceExpand = bool;
        this.forceContentDescUnder = bool2;
        this.forceAllTextNotDisappear = bool3;
        this.exposedCount = num;
        this.positionAndEnableList = list;
        this.permanentSectionConfig = list2;
        this.forceDisableToolbarItems = list3;
        this.prompts = prompts;
        this.configUI = configUI;
    }
}
