package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.AIEditorConflictsModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class AIEditorConflictsModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIEditorConflictsModel> CREATOR = new Parcelable.Creator<AIEditorConflictsModel>() { // from class: X.0zy7
        @Override // android.os.Parcelable.Creator
        public final AIEditorConflictsModel[] newArray(int i) {
            return new AIEditorConflictsModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIEditorConflictsModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIEditorConflictsModel(parcel.readString());
        }
    };

    @SerializedName("conflict_node_list")
    public String conflictNodeList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.conflictNodeList);
    }

    public final String getConflictNodeList() {
        return this.conflictNodeList;
    }

    public AIEditorConflictsModel() {
        this(null);
    }

    public final void setConflictNodeList(String str) {
        this.conflictNodeList = str;
    }

    public AIEditorConflictsModel(String str) {
        this.conflictNodeList = str;
    }
}
