package com.ss.ugc.aweme.creation.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.camera.ToolsBar;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ToolsBar implements Parcelable, Serializable {
    public static final Parcelable.Creator<ToolsBar> CREATOR = new Parcelable.Creator<ToolsBar>() { // from class: X.0LCD
        @Override // android.os.Parcelable.Creator
        public final ToolsBar[] newArray(int i) {
            return new ToolsBar[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ToolsBar createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ToolsBar(parcel.createStringArrayList(), parcel.createStringArrayList());
        }
    };

    @SerializedName("allow_list")
    public List<String> allowList;

    @SerializedName("block_list")
    public List<String> blockList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.allowList);
        dest.writeStringList(this.blockList);
    }

    public final List<String> getAllowList() {
        return this.allowList;
    }

    public final List<String> getBlockList() {
        return this.blockList;
    }

    public ToolsBar() {
        this(new ArrayList(), new ArrayList());
    }

    public final void setAllowList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.allowList = list;
    }

    public final void setBlockList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.blockList = list;
    }

    public ToolsBar(List<String> allowList, List<String> blockList) {
        Intrinsics.checkNotNullParameter(allowList, "allowList");
        Intrinsics.checkNotNullParameter(blockList, "blockList");
        this.allowList = allowList;
        this.blockList = blockList;
    }
}
