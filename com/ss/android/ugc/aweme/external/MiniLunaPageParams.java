package com.ss.android.ugc.aweme.external;

import X.C2191051AiK;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.external.MiniLunaPageParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MiniLunaPageParams implements Parcelable {
    public static final C2191051AiK CREATOR = new Parcelable.Creator<MiniLunaPageParams>() { // from class: X.1AiK
        @Override // android.os.Parcelable.Creator
        public final MiniLunaPageParams[] newArray(int i) {
            return new MiniLunaPageParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MiniLunaPageParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MiniLunaPageParams(parcel);
        }
    };
    public String groupId;
    public String groupType;
    public String miniPage;
    public String miniSubPage;
    public String sceneName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final String getMiniPage() {
        return this.miniPage;
    }

    public final String getMiniSubPage() {
        return this.miniSubPage;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public MiniLunaPageParams() {
        this.sceneName = "";
        this.miniPage = "";
        this.miniSubPage = "";
        this.groupId = "";
        this.groupType = "";
    }

    public final void setGroupId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupId = str;
    }

    public final void setGroupType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupType = str;
    }

    public final void setMiniPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.miniPage = str;
    }

    public final void setMiniSubPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.miniSubPage = str;
    }

    public final void setSceneName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sceneName = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MiniLunaPageParams(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        this.sceneName = string == null ? "" : string;
        String string2 = parcel.readString();
        this.miniPage = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this.miniSubPage = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        this.groupId = string4 == null ? "" : string4;
        String string5 = parcel.readString();
        this.groupType = string5 != null ? string5 : "";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.sceneName);
        dest.writeString(this.miniPage);
        dest.writeString(this.miniSubPage);
        dest.writeString(this.groupId);
        dest.writeString(this.groupType);
    }
}
