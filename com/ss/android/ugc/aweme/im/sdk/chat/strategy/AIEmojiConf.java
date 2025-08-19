package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.ArtStyleSingle;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import java.util.List;

/* loaded from: classes29.dex */
public final class AIEmojiConf extends IBusinessData {
    public static final Parcelable.Creator<AIEmojiConf> CREATOR = new C445510HSg(AIEmojiConf.class);

    @SerializedName("style_list")
    public List<ArtStyleSingle> a;

    public AIEmojiConf(Parcel parcel) {
        super(parcel);
        this.a = parcel.createTypedArrayList(ArtStyleSingle.CREATOR);
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.a);
    }

    public AIEmojiConf() {
    }

    public final List<ArtStyleSingle> LIZ() {
        return this.a;
    }
}
