package com.ss.ugc.aweme.creation.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.camera.Mode;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class Mode implements Parcelable, Serializable {
    public static final Parcelable.Creator<Mode> CREATOR = new Parcelable.Creator<Mode>() { // from class: X.0Fmf
        @Override // android.os.Parcelable.Creator
        public final Mode[] newArray(int i) {
            return new Mode[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Mode createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            int i3 = parcel.readInt();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                linkedHashMap2.put(parcel.readString(), parcel.readString());
            }
            return new Mode(string, linkedHashMap, boolValueOf, linkedHashMap2, parcel.createStringArrayList(), parcel.createStringArrayList());
        }
    };

    @SerializedName("allow_mode")
    public List<String> allowMode;

    @SerializedName("block_mode")
    public List<String> blockMode;

    @SerializedName("current_mode")
    public String currentMode;

    @SerializedName("mode_name")
    public Map<String, String> modeName;

    @SerializedName("sub_mode_indicator")
    public Map<String, String> subModeIndicator;

    @SerializedName("sub_mode_ui_visible")
    public Boolean subModeUiVisible;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.currentMode);
        Map<String, String> map = this.modeName;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        Boolean bool = this.subModeUiVisible;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
        Map<String, String> map2 = this.subModeIndicator;
        dest.writeInt(map2.size());
        for (Map.Entry<String, String> entry2 : map2.entrySet()) {
            dest.writeString(entry2.getKey());
            dest.writeString(entry2.getValue());
        }
        dest.writeStringList(this.allowMode);
        dest.writeStringList(this.blockMode);
    }

    public final List<String> getAllowMode() {
        return this.allowMode;
    }

    public final List<String> getBlockMode() {
        return this.blockMode;
    }

    public final String getCurrentMode() {
        return this.currentMode;
    }

    public final Map<String, String> getModeName() {
        return this.modeName;
    }

    public final Map<String, String> getSubModeIndicator() {
        return this.subModeIndicator;
    }

    public final Boolean getSubModeUiVisible() {
        return this.subModeUiVisible;
    }

    public Mode() {
        this(null, new LinkedHashMap(), null, new LinkedHashMap(), new ArrayList(), new ArrayList());
    }

    public final void setCurrentMode(String str) {
        this.currentMode = str;
    }

    public final void setSubModeUiVisible(Boolean bool) {
        this.subModeUiVisible = bool;
    }

    public final void setAllowMode(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.allowMode = list;
    }

    public final void setBlockMode(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.blockMode = list;
    }

    public final void setModeName(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.modeName = map;
    }

    public final void setSubModeIndicator(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.subModeIndicator = map;
    }

    public Mode(String str, Map<String, String> modeName, Boolean bool, Map<String, String> subModeIndicator, List<String> allowMode, List<String> blockMode) {
        Intrinsics.checkNotNullParameter(modeName, "modeName");
        Intrinsics.checkNotNullParameter(subModeIndicator, "subModeIndicator");
        Intrinsics.checkNotNullParameter(allowMode, "allowMode");
        Intrinsics.checkNotNullParameter(blockMode, "blockMode");
        this.currentMode = str;
        this.modeName = modeName;
        this.subModeUiVisible = bool;
        this.subModeIndicator = subModeIndicator;
        this.allowMode = allowMode;
        this.blockMode = blockMode;
    }
}
