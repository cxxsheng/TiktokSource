package com.bytedance.android.livesdk.rank.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes27.dex */
public class PopularCardResponse {

    @SerializedName("total")
    public long LIZ;

    @SerializedName("total_enter_number")
    public long LIZIZ;

    @SerializedName("cards")
    public List<PopularCard> LIZJ;

    public class PopularCard {

        @SerializedName("card_id")
        public long LIZ;

        @SerializedName("room_id")
        public long LIZIZ;

        @SerializedName("user_id")
        public long LIZJ;

        @SerializedName("start_time")
        public long LIZLLL;

        @SerializedName("end_time")
        public long LJ;

        @SerializedName("amount")
        public int LJFF;

        @SerializedName("enter_number")
        public int LJI;

        @SerializedName("status")
        public int LJII;

        public long getEndTime() {
            return this.LJ;
        }

        public int getStatus() {
            return this.LJII;
        }

        public PopularCard(PopularCardResponse popularCardResponse) {
        }
    }

    public List<PopularCard> getCards() {
        return this.LIZJ;
    }
}
