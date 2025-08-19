package com.ss.ugc.aweme.sharetostory;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.sharetostory.StickerTextMapValue;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class StickerTextMapValue implements Parcelable, Serializable {
    public static final Parcelable.Creator<StickerTextMapValue> CREATOR = new Parcelable.Creator<StickerTextMapValue>() { // from class: X.0Fzl
        @Override // android.os.Parcelable.Creator
        public final StickerTextMapValue[] newArray(int i) {
            return new StickerTextMapValue[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StickerTextMapValue createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StickerTextMapValue(parcel.createStringArrayList());
        }
    };

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public List<String> content;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.content);
    }

    public final List<String> getContent() {
        return this.content;
    }

    public StickerTextMapValue() {
        this(new ArrayList());
    }

    public final void setContent(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.content = list;
    }

    public StickerTextMapValue(List<String> content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
    }
}
