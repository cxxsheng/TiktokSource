package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniWorkspaceModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class InfiniWorkspaceModel implements Parcelable {
    public static final Parcelable.Creator<InfiniWorkspaceModel> CREATOR = new Parcelable.Creator<InfiniWorkspaceModel>() { // from class: X.0zyL
        @Override // android.os.Parcelable.Creator
        public final InfiniWorkspaceModel[] newArray(int i) {
            return new InfiniWorkspaceModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniWorkspaceModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InfiniWorkspaceModel((Workspace) parcel.readParcelable(InfiniWorkspaceModel.class.getClassLoader()));
        }
    };

    @SerializedName("record_workspace")
    public Workspace a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.a, i);
    }

    public InfiniWorkspaceModel() {
        this(null);
    }

    public InfiniWorkspaceModel(Workspace workspace) {
        this.a = workspace;
    }
}
