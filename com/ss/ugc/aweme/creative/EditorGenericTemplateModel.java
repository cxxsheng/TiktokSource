package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.EditorGenericTemplateModel;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class EditorGenericTemplateModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditorGenericTemplateModel> CREATOR = new Parcelable.Creator<EditorGenericTemplateModel>() { // from class: X.03Vy
        @Override // android.os.Parcelable.Creator
        public final EditorGenericTemplateModel[] newArray(int i) {
            return new EditorGenericTemplateModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditorGenericTemplateModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string2 = parcel.readString();
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            int i2 = 0;
            while (true) {
                String string3 = parcel.readString();
                if (i2 != i) {
                    linkedHashMap.put(string3, parcel.readString());
                    i2++;
                } else {
                    return new EditorGenericTemplateModel(string, numValueOf, string2, linkedHashMap, string3);
                }
            }
        }
    };

    @SerializedName("asset_identifier_map")
    public Map<String, String> assetIdentifierMap;

    @SerializedName("project_uuid")
    public String projectUuid;

    @SerializedName("template_id")
    public String templateId;

    @SerializedName("template_json")
    public String templateJson;

    @SerializedName("template_type")
    public Integer templateType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.templateId);
        Integer num = this.templateType;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.templateJson);
        Map<String, String> map = this.assetIdentifierMap;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        dest.writeString(this.projectUuid);
    }

    public final Map<String, String> getAssetIdentifierMap() {
        return this.assetIdentifierMap;
    }

    public final String getProjectUuid() {
        return this.projectUuid;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final String getTemplateJson() {
        return this.templateJson;
    }

    public final Integer getTemplateType() {
        return this.templateType;
    }

    public EditorGenericTemplateModel() {
        this(null, null, null, new LinkedHashMap(), null);
    }

    public final void setProjectUuid(String str) {
        this.projectUuid = str;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public final void setTemplateJson(String str) {
        this.templateJson = str;
    }

    public final void setTemplateType(Integer num) {
        this.templateType = num;
    }

    public final void setAssetIdentifierMap(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.assetIdentifierMap = map;
    }

    public EditorGenericTemplateModel(String str, Integer num, String str2, Map<String, String> assetIdentifierMap, String str3) {
        Intrinsics.checkNotNullParameter(assetIdentifierMap, "assetIdentifierMap");
        this.templateId = str;
        this.templateType = num;
        this.templateJson = str2;
        this.assetIdentifierMap = assetIdentifierMap;
        this.projectUuid = str3;
    }
}
