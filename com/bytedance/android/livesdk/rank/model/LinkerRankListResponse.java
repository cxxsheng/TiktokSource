package com.bytedance.android.livesdk.rank.model;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes27.dex */
public class LinkerRankListResponse {

    @SerializedName("self_info")
    public Rank LIZ;

    @SerializedName("currency")
    public String LIZIZ;

    @SerializedName("ranks")
    public List<Rank> ranks = new ArrayList();

    public class Rank {

        @SerializedName("gap_description")
        public String LIZ;

        @SerializedName("rank")
        public int rank;

        @SerializedName("score")
        public long score;

        @SerializedName("user")
        public IBaseUser user;

        public Rank(LinkerRankListResponse linkerRankListResponse) {
        }
    }
}
