package com.ss.android.ugc.aweme.external;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.external.CommentParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CommentParams implements Parcelable {
    public static final Parcelable.Creator<CommentParams> CREATOR = new Parcelable.Creator<CommentParams>() { // from class: X.1AjB
        @Override // android.os.Parcelable.Creator
        public final CommentParams[] newArray(int i) {
            return new CommentParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CommentParams createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new CommentParams(string, z);
        }
    };
    public final String insertCid;
    public final boolean showComment;

    public final CommentParams copy(String str, boolean z) {
        return new CommentParams(str, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentParams)) {
            return false;
        }
        CommentParams commentParams = (CommentParams) obj;
        return Intrinsics.areEqual(this.insertCid, commentParams.insertCid) && this.showComment == commentParams.showComment;
    }

    public int hashCode() {
        String str = this.insertCid;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.showComment ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentParams(insertCid=");
        sb.append(this.insertCid);
        sb.append(", showComment=");
        sb.append(this.showComment);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.insertCid);
        dest.writeInt(this.showComment ? 1 : 0);
    }

    public final String getInsertCid() {
        return this.insertCid;
    }

    public final boolean getShowComment() {
        return this.showComment;
    }

    public CommentParams(String str, boolean z) {
        this.insertCid = str;
        this.showComment = z;
    }
}
