package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorToolbarUIConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorToolbarUIConfig> CREATOR = new Creator();

    @SerializedName("config_name")
    public String configName;

    @SerializedName("item_Name")
    public Integer itemNameRes;

    @SerializedName("item_visible")
    public Boolean itemVisible;

    public static final class Creator implements Parcelable.Creator<FeatureEditorToolbarUIConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorToolbarUIConfig createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureEditorToolbarUIConfig(string, boolValueOf, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorToolbarUIConfig[] newArray(int i) {
            return new FeatureEditorToolbarUIConfig[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.configName);
        Boolean bool = this.itemVisible;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Integer num = this.itemNameRes;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public final String getConfigName() {
        return this.configName;
    }

    public final Integer getItemNameRes() {
        return this.itemNameRes;
    }

    public final Boolean getItemVisible() {
        return this.itemVisible;
    }

    public FeatureEditorToolbarUIConfig() {
        this("", null, null);
    }

    public final void setItemNameRes(Integer num) {
        this.itemNameRes = num;
    }

    public final void setItemVisible(Boolean bool) {
        this.itemVisible = bool;
    }

    public final void setConfigName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.configName = str;
    }

    public FeatureEditorToolbarUIConfig(String configName, Boolean bool, Integer num) {
        Intrinsics.checkNotNullParameter(configName, "configName");
        this.configName = configName;
        this.itemVisible = bool;
        this.itemNameRes = num;
    }
}
