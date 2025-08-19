package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class GameInfo implements Serializable, Parcelable {

    @SerializedName("game_score")
    public int gameScore;

    @SerializedName("game_type")
    public int gameType;
    public static final Parcelable.Creator<GameInfo> CREATOR = new C445510HSg(GameInfo.class);
    public static final ProtoAdapter<GameInfo> ADAPTER = new ProtobufGameStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.gameType);
        parcel.writeInt(this.gameScore);
    }

    public GameInfo() {
    }

    public int getGameScore() {
        return this.gameScore;
    }

    public int getGameType() {
        return this.gameType;
    }

    public void setGameScore(int i) {
        this.gameScore = i;
    }

    public void setGameType(int i) {
        this.gameType = i;
    }

    public GameInfo(Parcel parcel) {
        this.gameType = parcel.readInt();
        this.gameScore = parcel.readInt();
    }
}
