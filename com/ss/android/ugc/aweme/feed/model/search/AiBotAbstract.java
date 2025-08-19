package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AiBotAbstract implements Serializable, Parcelable {
    public static final Parcelable.Creator<AiBotAbstract> CREATOR = new C445510HSg(AiBotAbstract.class);

    @SerializedName("ai_search_external_content_id")
    public final String aiSearchExternalContentId;

    public final AiBotAbstract copy(String str) {
        return new AiBotAbstract(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AiBotAbstract) && Intrinsics.areEqual(this.aiSearchExternalContentId, ((AiBotAbstract) obj).aiSearchExternalContentId);
    }

    public int hashCode() {
        String str = this.aiSearchExternalContentId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiBotAbstract(aiSearchExternalContentId=");
        sb.append(this.aiSearchExternalContentId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.aiSearchExternalContentId);
    }

    public final String getAiSearchExternalContentId() {
        return this.aiSearchExternalContentId;
    }

    public AiBotAbstract() {
        this((String) null);
    }

    public AiBotAbstract(String str) {
        this.aiSearchExternalContentId = str;
    }

    public AiBotAbstract(Parcel parcel) {
        this((String) null);
        this.aiSearchExternalContentId = parcel.readString();
    }
}
