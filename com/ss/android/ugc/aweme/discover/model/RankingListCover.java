package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.commerce.service.models.DiscoveryTopGoods;
import com.ss.android.ugc.aweme.music.model.BrandBillboard;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RankingListCover extends BaseResponse implements Serializable {

    @SerializedName("top_brand")
    public BrandBillboard topBrand;

    @SerializedName("top_promotion")
    public DiscoveryTopGoods topGoods;

    @SerializedName("top_music")
    public Music topMusic;

    @SerializedName("top_star")
    public User topStar;

    public final BrandBillboard getTopBrand() {
        return this.topBrand;
    }

    public final DiscoveryTopGoods getTopGoods() {
        return this.topGoods;
    }

    public final Music getTopMusic() {
        return this.topMusic;
    }

    public final User getTopStar() {
        return this.topStar;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        Music music = this.topMusic;
        int iHashCode3 = 0;
        if (music != null) {
            iHashCode = music.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        User user = this.topStar;
        if (user != null) {
            iHashCode2 = user.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        DiscoveryTopGoods discoveryTopGoods = this.topGoods;
        if (discoveryTopGoods != null) {
            iHashCode3 = discoveryTopGoods.hashCode();
        }
        return i2 + iHashCode3;
    }

    public final void setTopBrand(BrandBillboard brandBillboard) {
        this.topBrand = brandBillboard;
    }

    public final void setTopGoods(DiscoveryTopGoods discoveryTopGoods) {
        this.topGoods = discoveryTopGoods;
    }

    public final void setTopMusic(Music music) {
        this.topMusic = music;
    }

    public final void setTopStar(User user) {
        this.topStar = user;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        Long lValueOf;
        Long lValueOf2;
        String uid;
        String uid2;
        String str;
        if (this == obj) {
            return true;
        }
        String str2 = null;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(RankingListCover.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.RankingListCover");
        RankingListCover rankingListCover = (RankingListCover) obj;
        Music music = this.topMusic;
        if (music != null) {
            lValueOf = Long.valueOf(music.getId());
        } else {
            lValueOf = null;
        }
        Music music2 = rankingListCover.topMusic;
        if (music2 != null) {
            lValueOf2 = Long.valueOf(music2.getId());
        } else {
            lValueOf2 = null;
        }
        if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
            return false;
        }
        User user = this.topStar;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        User user2 = rankingListCover.topStar;
        if (user2 != null) {
            uid2 = user2.getUid();
        } else {
            uid2 = null;
        }
        if (!Intrinsics.areEqual(uid, uid2)) {
            return false;
        }
        DiscoveryTopGoods discoveryTopGoods = this.topGoods;
        if (discoveryTopGoods != null) {
            str = discoveryTopGoods.title;
        } else {
            str = null;
        }
        DiscoveryTopGoods discoveryTopGoods2 = rankingListCover.topGoods;
        if (discoveryTopGoods2 != null) {
            str2 = discoveryTopGoods2.title;
        }
        if (Intrinsics.areEqual(str, str2)) {
            return true;
        }
        return false;
    }
}
