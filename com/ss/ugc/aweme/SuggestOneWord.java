package com.ss.ugc.aweme;

import X.C445510HSg;
import X.InterfaceC21579719Qq;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class SuggestOneWord implements InterfaceC21579719Qq, Serializable, Parcelable {
    public static final long serialVersionUID = 0;

    @SerializedName("info")
    public String info;

    @SerializedName("word")
    public String word;

    @SerializedName("word_id")
    public String wordId;
    public static final Parcelable.Creator<SuggestOneWord> CREATOR = new C445510HSg(SuggestOneWord.class);
    public static final ProtoAdapter<SuggestOneWord> ADAPTER = new ProtobufSuggestOneWordV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.word);
        parcel.writeString(this.wordId);
        parcel.writeString(this.info);
    }

    public SuggestOneWord() {
    }

    @Override // X.InterfaceC21579719Qq
    public String getInfoOfOneWord() {
        return this.info;
    }

    @Override // X.InterfaceC21579719Qq
    public String getWordIdOfOneWord() {
        return this.wordId;
    }

    @Override // X.InterfaceC21579719Qq
    public String getWordOfOneWord() {
        return this.word;
    }

    public SuggestOneWord(Parcel parcel) {
        this.word = parcel.readString();
        this.wordId = parcel.readString();
        this.info = parcel.readString();
    }
}
