package com.bytedance.ies.ugc.aweme.photos.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("PhotosFlowPageOpenOpt3")
/* loaded from: classes18.dex */
public final class PhotosFlowPageOpenOpt3AB {
    public static final Config LIZ;

    public static final class Config {

        @SerializedName("card_shoot_opt")
        public final boolean cardShootOpt;

        @SerializedName("coin_endant_view")
        public final boolean coinEndantView;

        @SerializedName("delay_basic_anchor")
        public final boolean delayBasicAnchor;

        @SerializedName("delay_comment_ignore_height")
        public final boolean delayCommentIgnoreHeight;

        @SerializedName("delay_comment_list")
        public final boolean delayCommentList;

        @SerializedName("delay_init_fragment_scene")
        public final List<String> delayInitFragmentScene;

        @SerializedName("delay_music_play")
        public final boolean delayMusicPlay;

        @SerializedName("delay_poi_anchor")
        public final boolean delayPoiAnchor;

        @SerializedName("goods_anchor_opt")
        public final boolean goodsAnchorOpt;

        @SerializedName("nita_preload_inflate_opt")
        public final boolean nitaPreloadInflateOpt;

        @SerializedName("poi_anchor_layout_opt")
        public final boolean poiAnchorLayoutOpt;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.delayCommentList), Boolean.valueOf(this.delayCommentIgnoreHeight), Boolean.valueOf(this.nitaPreloadInflateOpt), this.delayInitFragmentScene, Boolean.valueOf(this.cardShootOpt), Boolean.valueOf(this.delayBasicAnchor), Boolean.valueOf(this.delayMusicPlay), Boolean.valueOf(this.poiAnchorLayoutOpt), Boolean.valueOf(this.delayPoiAnchor), Boolean.valueOf(this.goodsAnchorOpt), Boolean.valueOf(this.coinEndantView)};
        }

        public final Config copy(boolean z, boolean z2, boolean z3, List<String> delayInitFragmentScene, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
            Intrinsics.checkNotNullParameter(delayInitFragmentScene, "delayInitFragmentScene");
            return new Config(z, z2, z3, delayInitFragmentScene, z4, z5, z6, z7, z8, z9, z10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Config) {
                return CheckNpe.checkEqual(((Config) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("PhotosFlowPageOpenOpt3AB$Config:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final boolean getCardShootOpt() {
            return this.cardShootOpt;
        }

        public final boolean getCoinEndantView() {
            return this.coinEndantView;
        }

        public final boolean getDelayBasicAnchor() {
            return this.delayBasicAnchor;
        }

        public final boolean getDelayCommentIgnoreHeight() {
            return this.delayCommentIgnoreHeight;
        }

        public final boolean getDelayCommentList() {
            return this.delayCommentList;
        }

        public final List<String> getDelayInitFragmentScene() {
            return this.delayInitFragmentScene;
        }

        public final boolean getDelayMusicPlay() {
            return this.delayMusicPlay;
        }

        public final boolean getDelayPoiAnchor() {
            return this.delayPoiAnchor;
        }

        public final boolean getGoodsAnchorOpt() {
            return this.goodsAnchorOpt;
        }

        public final boolean getNitaPreloadInflateOpt() {
            return this.nitaPreloadInflateOpt;
        }

        public final boolean getPoiAnchorLayoutOpt() {
            return this.poiAnchorLayoutOpt;
        }

        public Config() {
            this(false, false, false, CollectionsKt__CollectionsKt.emptyList(), false, false, false, false, false, false, false);
        }

        public Config(boolean z, boolean z2, boolean z3, List<String> delayInitFragmentScene, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
            Intrinsics.checkNotNullParameter(delayInitFragmentScene, "delayInitFragmentScene");
            this.delayCommentList = z;
            this.delayCommentIgnoreHeight = z2;
            this.nitaPreloadInflateOpt = z3;
            this.delayInitFragmentScene = delayInitFragmentScene;
            this.cardShootOpt = z4;
            this.delayBasicAnchor = z5;
            this.delayMusicPlay = z6;
            this.poiAnchorLayoutOpt = z7;
            this.delayPoiAnchor = z8;
            this.goodsAnchorOpt = z9;
            this.coinEndantView = z10;
        }
    }

    static {
        Config config = new Config(false, false, false, CollectionsKt__CollectionsKt.emptyList(), false, false, false, false, false, false, false);
        Config config2 = (Config) ABManager.getInstance().getValueSafely(true, "PhotosFlowPageOpenOpt3", 31744, Config.class, config);
        if (config2 != null) {
            config = config2;
        }
        LIZ = config;
    }

    public static boolean LIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return LIZ.getDelayInitFragmentScene().contains(enterFrom);
    }
}
