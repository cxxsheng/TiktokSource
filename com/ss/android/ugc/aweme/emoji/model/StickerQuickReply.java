package com.ss.android.ugc.aweme.emoji.model;

import X.C1733280v63;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.model.StickerQuickReply;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class StickerQuickReply implements Serializable, Parcelable {

    @SerializedName("display_name")
    public String displayName;

    @SerializedName("show_name")
    public String showName;

    @SerializedName("sticker_type")
    public Integer stickerType;

    @SerializedName("variant_display_name")
    public String variantDisplayName;

    /* renamed from: CREATOR, reason: collision with other field name */
    public static final Parcelable.Creator<StickerQuickReply> f33CREATOR = new C445510HSg(StickerQuickReply.class);
    public static final C1733280v63 CREATOR = new Parcelable.Creator<StickerQuickReply>() { // from class: X.0v63
        @Override // android.os.Parcelable.Creator
        public final StickerQuickReply[] newArray(int i) {
            return new StickerQuickReply[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StickerQuickReply createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StickerQuickReply(parcel);
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StickerQuickReply() {
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getShowName() {
        return this.showName;
    }

    public final Integer getStickerType() {
        return this.stickerType;
    }

    public final String getVariantDisplayName() {
        return this.variantDisplayName;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setShowName(String str) {
        this.showName = str;
    }

    public final void setStickerType(Integer num) {
        this.stickerType = num;
    }

    public final void setVariantDisplayName(String str) {
        this.variantDisplayName = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickerQuickReply(Parcel parcel) {
        Integer num;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.displayName = parcel.readString();
        Object value = parcel.readValue(Integer.TYPE.getClassLoader());
        if (value instanceof Integer) {
            num = (Integer) value;
        } else {
            num = null;
        }
        this.stickerType = num;
        this.showName = parcel.readString();
        this.variantDisplayName = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.displayName);
        parcel.writeValue(this.stickerType);
        parcel.writeString(this.showName);
        parcel.writeString(this.variantDisplayName);
    }
}
