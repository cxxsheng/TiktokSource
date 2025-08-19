package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.utils.ReplaceLineEndAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class ChallengeDisclaimer implements Serializable, Parcelable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    @JsonAdapter(ReplaceLineEndAdapter.class)
    public String content;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;
    public static final Parcelable.Creator<ChallengeDisclaimer> CREATOR = new C445510HSg(ChallengeDisclaimer.class);
    public static final ProtoAdapter<ChallengeDisclaimer> ADAPTER = new ProtobufDisclaimerStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.content);
    }

    public ChallengeDisclaimer() {
    }

    public String getContent() {
        return this.content;
    }

    public String getTitle() {
        return this.title;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public ChallengeDisclaimer(Parcel parcel) {
        this.title = parcel.readString();
        this.content = parcel.readString();
    }
}
