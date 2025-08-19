package com.ss.android.ugc.aweme.xsearch.commoditygrid;

import X.InterfaceC873960YAd;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

/* loaded from: classes46.dex */
public interface ILynxCommodityGrid extends InterfaceC873960YAd {
    public static final Companion M1 = Companion.LIZ;

    /* loaded from: classes15.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<Set<String>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(613));
    }

    public static final class ActiveArea implements Serializable {

        @SerializedName("height")
        public float height;

        @SerializedName("width")
        public float width;

        @SerializedName("x")
        public float x;

        @SerializedName("y")
        public float y;

        public final float getHeight() {
            return this.height;
        }

        public final float getWidth() {
            return this.width;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }

        public ActiveArea() {
            this(0.0f, 0.0f, 0.0f, 0.0f);
        }

        public final void clear() {
            this.x = 0.0f;
            this.y = 0.0f;
            this.width = 0.0f;
            this.height = 0.0f;
        }

        public final void setHeight(float f) {
            this.height = f;
        }

        public final void setWidth(float f) {
            this.width = f;
        }

        public final void setX(float f) {
            this.x = f;
        }

        public final void setY(float f) {
            this.y = f;
        }

        public ActiveArea(float f, float f2, float f3, float f4) {
            this.x = f;
            this.y = f2;
            this.width = f3;
            this.height = f4;
        }
    }

    /* loaded from: classes15.dex */
    public static final class PlayConfig implements Serializable {

        @SerializedName("delay_start_play_time")
        public Long delayStartPlay;

        @SerializedName("play_next_time")
        public Long playNextTime;

        @SerializedName("play_without_cover")
        public Integer playWithoutCover;

        @SerializedName("play_session")
        public Integer session;

        public final Long getDelayStartPlay() {
            return this.delayStartPlay;
        }

        public final Long getPlayNextTime() {
            return this.playNextTime;
        }

        public final Integer getPlayWithoutCover() {
            return this.playWithoutCover;
        }

        public final Integer getSession() {
            return this.session;
        }

        public PlayConfig() {
            this(null, null, null, null);
        }

        public final void setDelayStartPlay(Long l) {
            this.delayStartPlay = l;
        }

        public final void setPlayNextTime(Long l) {
            this.playNextTime = l;
        }

        public final void setPlayWithoutCover(Integer num) {
            this.playWithoutCover = num;
        }

        public final void setSession(Integer num) {
            this.session = num;
        }

        public PlayConfig(Integer num, Integer num2, Long l, Long l2) {
            this.session = num;
            this.playWithoutCover = num2;
            this.delayStartPlay = l;
            this.playNextTime = l2;
        }
    }

    public static final class ScrollAnchorInfo implements Serializable {

        @SerializedName("anchormargin")
        public int anchorMargin;

        @SerializedName("anchortype")
        public String anchorType;

        @SerializedName("index")
        public Integer index;

        public final int getAnchorMargin() {
            return this.anchorMargin;
        }

        public final String getAnchorType() {
            return this.anchorType;
        }

        public final Integer getIndex() {
            return this.index;
        }

        public ScrollAnchorInfo() {
            this(null, "left", 0);
        }

        public final void setAnchorMargin(int i) {
            this.anchorMargin = i;
        }

        public final void setAnchorType(String str) {
            this.anchorType = str;
        }

        public final void setIndex(Integer num) {
            this.index = num;
        }

        public ScrollAnchorInfo(Integer num, String str, int i) {
            this.index = num;
            this.anchorType = str;
            this.anchorMargin = i;
        }
    }
}
