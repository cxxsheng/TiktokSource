package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class EditInsertPropParam implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditInsertPropParam> CREATOR = new Parcelable.Creator<EditInsertPropParam>() { // from class: X.0GpL
        @Override // android.os.Parcelable.Creator
        public final EditInsertPropParam[] newArray(int i) {
            return new EditInsertPropParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditInsertPropParam createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            return new EditInsertPropParam(string, z, z2, parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.createStringArrayList());
        }
    };

    @SerializedName("auto_apply")
    public boolean autoApply;

    @SerializedName("auto_open_panel")
    public boolean autoOpenPanel;

    @SerializedName("custom_prop_ids")
    public List<String> customPropIds;

    @SerializedName("insert_edit_prop_ids")
    public List<String> insertEditPropIds;

    @SerializedName("insert_template_ids")
    public List<String> insertTemplateIds;

    @SerializedName("prop_id")
    public String propId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.propId);
        dest.writeInt(this.autoOpenPanel ? 1 : 0);
        dest.writeInt(this.autoApply ? 1 : 0);
        dest.writeStringList(this.customPropIds);
        dest.writeStringList(this.insertEditPropIds);
        dest.writeStringList(this.insertTemplateIds);
    }

    public final boolean getAutoApply() {
        return this.autoApply;
    }

    public final boolean getAutoOpenPanel() {
        return this.autoOpenPanel;
    }

    public final List<String> getCustomPropIds() {
        return this.customPropIds;
    }

    public final List<String> getInsertEditPropIds() {
        return this.insertEditPropIds;
    }

    public final List<String> getInsertTemplateIds() {
        return this.insertTemplateIds;
    }

    public final String getPropId() {
        return this.propId;
    }

    public EditInsertPropParam() {
        this("", false, false, new ArrayList(), new ArrayList(), new ArrayList());
    }

    public final void setAutoApply(boolean z) {
        this.autoApply = z;
    }

    public final void setAutoOpenPanel(boolean z) {
        this.autoOpenPanel = z;
    }

    public final void setCustomPropIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.customPropIds = list;
    }

    public final void setInsertEditPropIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.insertEditPropIds = list;
    }

    public final void setInsertTemplateIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.insertTemplateIds = list;
    }

    public final void setPropId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.propId = str;
    }

    public EditInsertPropParam(String propId, boolean z, boolean z2, List<String> customPropIds, List<String> insertEditPropIds, List<String> insertTemplateIds) {
        Intrinsics.checkNotNullParameter(propId, "propId");
        Intrinsics.checkNotNullParameter(customPropIds, "customPropIds");
        Intrinsics.checkNotNullParameter(insertEditPropIds, "insertEditPropIds");
        Intrinsics.checkNotNullParameter(insertTemplateIds, "insertTemplateIds");
        this.propId = propId;
        this.autoOpenPanel = z;
        this.autoApply = z2;
        this.customPropIds = customPropIds;
        this.insertEditPropIds = insertEditPropIds;
        this.insertTemplateIds = insertTemplateIds;
    }
}
