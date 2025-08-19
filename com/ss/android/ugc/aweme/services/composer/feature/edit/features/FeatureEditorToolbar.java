package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureUploadImageDSL;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorToolbar implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorToolbar> CREATOR = new Creator();

    @SerializedName("auto_fold")
    public Boolean autoFold;

    @SerializedName("change_canvas_background")
    public FeatureChangeCanvasBg changeCanvasBg;

    @SerializedName("config_ui")
    public List<FeatureEditorToolbarUIConfig> configUI;

    @SerializedName("exposed_count")
    public Integer exposedCount;

    @SerializedName("force_all_text_not_disappear")
    public Boolean forceAllTextNotDisappear;

    @SerializedName("force_content_desc_under")
    public Boolean forceContentDescUnder;

    @SerializedName("lazy_load")
    public boolean lazyLoad;

    @SerializedName("note_style_mode")
    public Boolean noteStyleMode;

    @SerializedName("permanent_section_config")
    public List<String> permanentSectionConfig;

    @SerializedName("position_and_enable_list")
    public List<String> positionAndEnableList;

    @SerializedName("upload_image")
    public FeatureUploadImageDSL uploadImage;

    public static final class Creator implements Parcelable.Creator<FeatureEditorToolbar> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorToolbar createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf3 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            FeatureChangeCanvasBg featureChangeCanvasBg = (FeatureChangeCanvasBg) parcel.readParcelable(FeatureEditorToolbar.class.getClassLoader());
            FeatureUploadImageDSL featureUploadImageDSLCreateFromParcel = parcel.readInt() == 0 ? null : FeatureUploadImageDSL.CREATOR.createFromParcel(parcel);
            Boolean boolValueOf4 = parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null;
            boolean z = parcel.readInt() != 0;
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(FeatureEditorToolbar.class.getClassLoader()));
            }
            return new FeatureEditorToolbar(boolValueOf, boolValueOf2, boolValueOf3, numValueOf, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, featureChangeCanvasBg, featureUploadImageDSLCreateFromParcel, boolValueOf4, z, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorToolbar[] newArray(int i) {
            return new FeatureEditorToolbar[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.autoFold;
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
        dest.writeParcelable(this.changeCanvasBg, i);
        FeatureUploadImageDSL featureUploadImageDSL = this.uploadImage;
        if (featureUploadImageDSL == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            featureUploadImageDSL.writeToParcel(dest, i);
        }
        Boolean bool4 = this.noteStyleMode;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        dest.writeInt(this.lazyLoad ? 1 : 0);
        List<FeatureEditorToolbarUIConfig> list = this.configUI;
        dest.writeInt(list.size());
        Iterator<FeatureEditorToolbarUIConfig> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
    }

    public final Boolean getAutoFold() {
        return this.autoFold;
    }

    public final FeatureChangeCanvasBg getChangeCanvasBg() {
        return this.changeCanvasBg;
    }

    public final List<FeatureEditorToolbarUIConfig> getConfigUI() {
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

    public final boolean getLazyLoad() {
        return this.lazyLoad;
    }

    public final Boolean getNoteStyleMode() {
        return this.noteStyleMode;
    }

    public final List<String> getPermanentSectionConfig() {
        return this.permanentSectionConfig;
    }

    public final List<String> getPositionAndEnableList() {
        return this.positionAndEnableList;
    }

    public final FeatureUploadImageDSL getUploadImage() {
        return this.uploadImage;
    }

    public FeatureEditorToolbar() {
        this(null, null, null, null, null, null, null, null, null, true, new ArrayList());
    }

    public final void setAutoFold(Boolean bool) {
        this.autoFold = bool;
    }

    public final void setChangeCanvasBg(FeatureChangeCanvasBg featureChangeCanvasBg) {
        this.changeCanvasBg = featureChangeCanvasBg;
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

    public final void setLazyLoad(boolean z) {
        this.lazyLoad = z;
    }

    public final void setNoteStyleMode(Boolean bool) {
        this.noteStyleMode = bool;
    }

    public final void setPermanentSectionConfig(List<String> list) {
        this.permanentSectionConfig = list;
    }

    public final void setPositionAndEnableList(List<String> list) {
        this.positionAndEnableList = list;
    }

    public final void setUploadImage(FeatureUploadImageDSL featureUploadImageDSL) {
        this.uploadImage = featureUploadImageDSL;
    }

    public final void setConfigUI(List<FeatureEditorToolbarUIConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.configUI = list;
    }

    public FeatureEditorToolbar(Boolean bool, Boolean bool2, Boolean bool3, Integer num, List<String> list, List<String> list2, FeatureChangeCanvasBg featureChangeCanvasBg, FeatureUploadImageDSL featureUploadImageDSL, Boolean bool4, boolean z, List<FeatureEditorToolbarUIConfig> configUI) {
        Intrinsics.checkNotNullParameter(configUI, "configUI");
        this.autoFold = bool;
        this.forceContentDescUnder = bool2;
        this.forceAllTextNotDisappear = bool3;
        this.exposedCount = num;
        this.positionAndEnableList = list;
        this.permanentSectionConfig = list2;
        this.changeCanvasBg = featureChangeCanvasBg;
        this.uploadImage = featureUploadImageDSL;
        this.noteStyleMode = bool4;
        this.lazyLoad = z;
        this.configUI = configUI;
    }
}
