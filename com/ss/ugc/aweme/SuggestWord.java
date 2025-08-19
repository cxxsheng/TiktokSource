package com.ss.ugc.aweme;

import X.C445510HSg;
import X.InterfaceC20352514dc;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes37.dex */
public final class SuggestWord implements InterfaceC20352514dc, Serializable, Parcelable {

    @SerializedName("extra_info")
    public String extraInfo;

    @SerializedName("hint_text")
    public String hintText;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("words")
    public List<SuggestOneWord> words;
    public static final Parcelable.Creator<SuggestWord> CREATOR = new C445510HSg(SuggestWord.class);
    public static final ProtoAdapter<SuggestWord> ADAPTER = new ProtobufSuggestWordV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.words);
        parcel.writeString(this.scene);
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.hintText);
        parcel.writeString(this.extraInfo);
    }

    public SuggestWord() {
    }

    public SuggestWord(Parcel parcel) {
        this.words = parcel.createTypedArrayList(SuggestOneWord.CREATOR);
        this.scene = parcel.readString();
        this.iconUrl = parcel.readString();
        this.hintText = parcel.readString();
        this.extraInfo = parcel.readString();
    }
}
