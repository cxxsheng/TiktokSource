package com.ss.android.ugc.aweme.shortvideo.WorkSpace;

import X.C1ANL;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.tools.CukaieManifest;
import java.io.File;

/* loaded from: classes42.dex */
public final class Workspace implements Parcelable {
    public static final Parcelable.Creator<Workspace> CREATOR = new Parcelable.Creator<Workspace>() { // from class: X.0zyd
        @Override // android.os.Parcelable.Creator
        public final Workspace[] newArray(int i) {
            return new Workspace[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Workspace createFromParcel(Parcel parcel) {
            return new Workspace(parcel);
        }
    };
    public final WorkspaceImpl a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final File KR() {
        return this.a.KR();
    }

    public final File M4() {
        return this.a.M4();
    }

    public final File NR() {
        return this.a.NR();
    }

    public final File Qn() {
        return this.a.Qn();
    }

    public final void V3() {
        this.a.V3();
    }

    public final File cv() {
        return this.a.cv();
    }

    public final String getMusicPath() {
        return this.a.getMusicPath();
    }

    public final File sv() {
        return this.a.sv();
    }

    public Workspace(WorkspaceImpl workspaceImpl) {
        this.a = workspaceImpl;
    }

    public final void xm(String str) {
        this.a.xm(str);
    }

    public Workspace(Parcel parcel) {
        WorkspaceImpl workspaceImpl = (WorkspaceImpl) parcel.readParcelable(CukaieManifest.LIZ().getClassLoader());
        this.a = workspaceImpl;
        if (workspaceImpl instanceof C1ANL) {
            ((C1ANL) workspaceImpl).LIZ();
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
    }
}
