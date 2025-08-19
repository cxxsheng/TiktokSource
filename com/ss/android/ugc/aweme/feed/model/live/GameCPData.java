package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class GameCPData implements Serializable, Parcelable {
    public static final Parcelable.Creator<GameCPData> CREATOR = new C445510HSg(GameCPData.class);
    public static final Companion Companion = new Companion();

    @SerializedName("game_id")
    public String gameId;

    @SerializedName("game_name")
    public String gameName;

    @SerializedName("is_live_a_promoted_a")
    public int isAPromotedA;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.isAPromotedA);
        parcel.writeString(this.gameId);
        parcel.writeString(this.gameName);
    }

    public GameCPData() {
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getGameName() {
        return this.gameName;
    }

    public final int isAPromotedA() {
        return this.isAPromotedA;
    }

    public final void setAPromotedA(int i) {
        this.isAPromotedA = i;
    }

    public final void setGameId(String str) {
        this.gameId = str;
    }

    public final void setGameName(String str) {
        this.gameName = str;
    }

    public GameCPData(Parcel parcel) {
        this.isAPromotedA = parcel.readInt();
        this.gameId = parcel.readString();
        this.gameName = parcel.readString();
    }
}
