package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.PublishVideoSyncAppModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class PublishVideoSyncAppModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<PublishVideoSyncAppModel> CREATOR = new Parcelable.Creator<PublishVideoSyncAppModel>() { // from class: X.0Fm3
        @Override // android.os.Parcelable.Creator
        public final PublishVideoSyncAppModel[] newArray(int i) {
            return new PublishVideoSyncAppModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishVideoSyncAppModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new PublishVideoSyncAppModel(string, string2, arrayListCreateStringArrayList, linkedHashMap, z, parcel.readString());
        }
    };

    @SerializedName("client_keys")
    public List<String> clientKeys;

    @SerializedName("icon")
    public String icon;

    @SerializedName("name")
    public String name;

    @SerializedName("old_version_field")
    public Map<String, String> oldVersionField;

    @SerializedName("selected")
    public boolean selected;

    @SerializedName("tag_name")
    public String tagName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.name);
        dest.writeString(this.icon);
        dest.writeStringList(this.clientKeys);
        Map<String, String> map = this.oldVersionField;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        dest.writeInt(this.selected ? 1 : 0);
        dest.writeString(this.tagName);
    }

    public final List<String> getClientKeys() {
        return this.clientKeys;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final Map<String, String> getOldVersionField() {
        return this.oldVersionField;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final String getTagName() {
        return this.tagName;
    }

    public PublishVideoSyncAppModel() {
        this(null, null, new ArrayList(), new LinkedHashMap(), false, null);
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public final void setTagName(String str) {
        this.tagName = str;
    }

    public final void setClientKeys(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.clientKeys = list;
    }

    public final void setOldVersionField(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.oldVersionField = map;
    }

    public PublishVideoSyncAppModel(String str, String str2, List<String> clientKeys, Map<String, String> oldVersionField, boolean z, String str3) {
        Intrinsics.checkNotNullParameter(clientKeys, "clientKeys");
        Intrinsics.checkNotNullParameter(oldVersionField, "oldVersionField");
        this.name = str;
        this.icon = str2;
        this.clientKeys = clientKeys;
        this.oldVersionField = oldVersionField;
        this.selected = z;
        this.tagName = str3;
    }
}
