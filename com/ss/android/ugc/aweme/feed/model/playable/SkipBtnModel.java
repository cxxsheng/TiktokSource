package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SkipBtnModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<SkipBtnModel> CREATOR = new C445510HSg(SkipBtnModel.class);

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final SkipBtnModel copy(String str) {
        return new SkipBtnModel(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SkipBtnModel) && Intrinsics.areEqual(this.title, ((SkipBtnModel) obj).title);
    }

    public int hashCode() {
        String str = this.title;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkipBtnModel(title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
    }

    public final String getTitle() {
        return this.title;
    }

    public SkipBtnModel() {
        this((String) null);
    }

    public SkipBtnModel(String str) {
        this.title = str;
    }

    public SkipBtnModel(Parcel parcel) {
        this((String) null);
        this.title = parcel.readString();
    }
}
