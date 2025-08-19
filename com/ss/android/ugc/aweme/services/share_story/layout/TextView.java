package com.ss.android.ugc.aweme.services.share_story.layout;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class TextView extends View {
    public static final Parcelable.Creator<TextView> CREATOR = new Creator();

    @SerializedName("type")
    public final String type = "text";

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content = "";

    public static final class Creator implements Parcelable.Creator<TextView> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TextView createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new TextView();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TextView[] newArray(int i) {
            return new TextView[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.services.share_story.layout.View
    public String getType() {
        return this.type;
    }

    public final void setContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }
}
