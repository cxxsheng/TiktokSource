package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.bean.AnimateIcon;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.SpecialResources;
import com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import java.util.List;

/* loaded from: classes29.dex */
public final class InteractiveResourceConfig extends IBusinessData {
    public static final Parcelable.Creator<InteractiveResourceConfig> CREATOR = new C445510HSg(InteractiveResourceConfig.class);

    @SerializedName("icon_url")
    public String a;

    @SerializedName("interactive_resources")
    public List<InteractiveEmojiResource> b;

    @SerializedName("special_resources")
    public List<SpecialResources> c;

    @SerializedName("animate_icon")
    public AnimateIcon d;

    public InteractiveResourceConfig(Parcel parcel) {
        super(parcel);
        this.a = parcel.readString();
        this.b = parcel.createTypedArrayList(InteractiveEmojiResource.CREATOR);
        this.c = parcel.createTypedArrayList(SpecialResources.CREATOR);
        this.d = (AnimateIcon) parcel.readParcelable(AnimateIcon.class.getClassLoader());
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.a);
        parcel.writeTypedList(this.b);
        parcel.writeTypedList(this.c);
        parcel.writeParcelable(this.d, i);
    }

    public InteractiveResourceConfig() {
    }

    public final AnimateIcon LIZ() {
        return this.d;
    }

    public final String LIZIZ() {
        return this.a;
    }

    public final List<InteractiveEmojiResource> LIZJ() {
        return this.b;
    }

    public final List<SpecialResources> LIZLLL() {
        return this.c;
    }
}
