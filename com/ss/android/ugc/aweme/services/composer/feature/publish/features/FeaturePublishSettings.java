package com.ss.android.ugc.aweme.services.composer.feature.publish.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class FeaturePublishSettings implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeaturePublishSettings> CREATOR = new Creator();

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("enable_white_list")
    public Boolean enableWhiteList;

    @SerializedName("extension_config")
    public PublishExtensionConfig extensionConfig;

    @SerializedName("permission")
    public PublishPermissionConfig permission;

    @SerializedName("enable_expand")
    public List<? extends PublishSettingName> whiteList;

    public static final class Creator implements Parcelable.Creator<FeaturePublishSettings> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishSettings createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList arrayList = null;
            EnableMode enableModeValueOf = parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString());
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(PublishSettingName.valueOf(parcel.readString()));
                }
            }
            return new FeaturePublishSettings(enableModeValueOf, boolValueOf, arrayList, (PublishExtensionConfig) parcel.readParcelable(FeaturePublishSettings.class.getClassLoader()), (PublishPermissionConfig) parcel.readParcelable(FeaturePublishSettings.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishSettings[] newArray(int i) {
            return new FeaturePublishSettings[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        EnableMode enableMode = this.enable;
        if (enableMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode.name());
        }
        Boolean bool = this.enableWhiteList;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        List<? extends PublishSettingName> list = this.whiteList;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<? extends PublishSettingName> it = list.iterator();
            while (it.hasNext()) {
                dest.writeString(it.next().name());
            }
        }
        dest.writeParcelable(this.extensionConfig, i);
        dest.writeParcelable(this.permission, i);
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final Boolean getEnableWhiteList() {
        return this.enableWhiteList;
    }

    public final PublishExtensionConfig getExtensionConfig() {
        return this.extensionConfig;
    }

    public final PublishPermissionConfig getPermission() {
        return this.permission;
    }

    public final List<PublishSettingName> getWhiteList() {
        return this.whiteList;
    }

    public FeaturePublishSettings() {
        this(null, null, null, null, null);
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setEnableWhiteList(Boolean bool) {
        this.enableWhiteList = bool;
    }

    public final void setExtensionConfig(PublishExtensionConfig publishExtensionConfig) {
        this.extensionConfig = publishExtensionConfig;
    }

    public final void setPermission(PublishPermissionConfig publishPermissionConfig) {
        this.permission = publishPermissionConfig;
    }

    public final void setWhiteList(List<? extends PublishSettingName> list) {
        this.whiteList = list;
    }

    public FeaturePublishSettings(EnableMode enableMode, Boolean bool, List<? extends PublishSettingName> list, PublishExtensionConfig publishExtensionConfig, PublishPermissionConfig publishPermissionConfig) {
        this.enable = enableMode;
        this.enableWhiteList = bool;
        this.whiteList = list;
        this.extensionConfig = publishExtensionConfig;
        this.permission = publishPermissionConfig;
    }
}
