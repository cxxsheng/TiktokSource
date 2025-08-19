package com.ss.ugc.android.editor.core.api.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.editor.core.api.params.EditMedia;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditMedia implements Parcelable {
    public static final Parcelable.Creator<EditMedia> CREATOR = new Parcelable.Creator<EditMedia>() { // from class: X.0SHQ
        @Override // android.os.Parcelable.Creator
        public final EditMedia[] newArray(int i) {
            return new EditMedia[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditMedia createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new EditMedia(string, z, parcel.readString(), parcel.readString());
        }
    };
    public final String infiniComposerID;
    public final boolean isVideo;
    public final String originPath;
    public final String path;

    public final EditMedia copy(String path, boolean z, String str, String str2) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new EditMedia(path, z, str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditMedia)) {
            return false;
        }
        EditMedia editMedia = (EditMedia) obj;
        return Intrinsics.areEqual(this.path, editMedia.path) && this.isVideo == editMedia.isVideo && Intrinsics.areEqual(this.infiniComposerID, editMedia.infiniComposerID) && Intrinsics.areEqual(this.originPath, editMedia.originPath);
    }

    public int hashCode() {
        int iHashCode = ((this.path.hashCode() * 31) + (this.isVideo ? 1231 : 1237)) * 31;
        String str = this.infiniComposerID;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.originPath;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditMedia(path=");
        sb.append(this.path);
        sb.append(", isVideo=");
        sb.append(this.isVideo);
        sb.append(", infiniComposerID=");
        sb.append(this.infiniComposerID);
        sb.append(", originPath=");
        sb.append(this.originPath);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.path);
        dest.writeInt(this.isVideo ? 1 : 0);
        dest.writeString(this.infiniComposerID);
        dest.writeString(this.originPath);
    }

    public final String getInfiniComposerID() {
        return this.infiniComposerID;
    }

    public final String getOriginPath() {
        return this.originPath;
    }

    public final String getPath() {
        return this.path;
    }

    public final boolean isVideo() {
        return this.isVideo;
    }

    public EditMedia(String path, boolean z, String str, String str2) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.isVideo = z;
        this.infiniComposerID = str;
        this.originPath = str2;
    }
}
