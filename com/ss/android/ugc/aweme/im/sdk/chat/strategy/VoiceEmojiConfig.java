package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.AudioEmojiResource;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import java.util.List;

/* loaded from: classes29.dex */
public final class VoiceEmojiConfig extends IBusinessData {
    public static final Parcelable.Creator<VoiceEmojiConfig> CREATOR = new C445510HSg(VoiceEmojiConfig.class);

    @SerializedName("voice_emoji_resources")
    public List<AudioEmojiResource> a;

    public VoiceEmojiConfig(Parcel parcel) {
        super(parcel);
        this.a = parcel.createTypedArrayList(AudioEmojiResource.CREATOR);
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

    public VoiceEmojiConfig() {
    }

    public final List<AudioEmojiResource> LIZ() {
        return this.a;
    }
}
