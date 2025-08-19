package com.ss.android.ugc.aweme.dislike.contentpref;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ContentPrefNoticeConfig implements Parcelable {
    public static final Parcelable.Creator<ContentPrefNoticeConfig> CREATOR = new C445510HSg(ContentPrefNoticeConfig.class);

    @SerializedName("ui")
    public final ContentPrefNoticeUI a;

    @SerializedName("strategy")
    public final ContentPrefNoticeStrategy b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentPrefNoticeConfig)) {
            return false;
        }
        ContentPrefNoticeConfig contentPrefNoticeConfig = (ContentPrefNoticeConfig) obj;
        return Intrinsics.areEqual(this.a, contentPrefNoticeConfig.a) && Intrinsics.areEqual(this.b, contentPrefNoticeConfig.b);
    }

    public final int hashCode() {
        ContentPrefNoticeUI contentPrefNoticeUI = this.a;
        int iHashCode = (contentPrefNoticeUI == null ? 0 : contentPrefNoticeUI.hashCode()) * 31;
        ContentPrefNoticeStrategy contentPrefNoticeStrategy = this.b;
        return iHashCode + (contentPrefNoticeStrategy != null ? contentPrefNoticeStrategy.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContentPrefNoticeConfig(ui=");
        sb.append(this.a);
        sb.append(", strategy=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeParcelable(this.b, i);
    }

    public final ContentPrefNoticeStrategy LIZ() {
        return this.b;
    }

    public final ContentPrefNoticeUI LIZIZ() {
        return this.a;
    }

    public ContentPrefNoticeConfig() {
        this(null, null);
    }

    public ContentPrefNoticeConfig(Parcel parcel) {
        this(null, null);
        this.a = (ContentPrefNoticeUI) parcel.readParcelable(ContentPrefNoticeUI.class.getClassLoader());
        this.b = (ContentPrefNoticeStrategy) parcel.readParcelable(ContentPrefNoticeStrategy.class.getClassLoader());
    }

    public ContentPrefNoticeConfig(ContentPrefNoticeUI contentPrefNoticeUI, ContentPrefNoticeStrategy contentPrefNoticeStrategy) {
        this.a = contentPrefNoticeUI;
        this.b = contentPrefNoticeStrategy;
    }
}
