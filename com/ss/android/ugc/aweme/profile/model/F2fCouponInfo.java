package com.ss.android.ugc.aweme.profile.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2fCouponInfo implements Serializable {

    @SerializedName("background_color")
    public final String backgroudColor;

    @SerializedName("btn_txt")
    public final String btnTxt;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("emoji_switch")
    public final Boolean emojiSwitch;

    @SerializedName("emoji_url")
    public final List<String> emojiUrl;

    @SerializedName("emoji_animate")
    public final EmojiAnimate emoji_animate;

    @SerializedName("img_url")
    public final String imageUrl;

    @SerializedName("info")
    public final String info;

    @SerializedName("name")
    public final String name;

    @SerializedName("schema")
    public final String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("token")
    public final String token;

    public final F2fCouponInfo copy(String str, String str2, String str3, String str4, List<String> list, Boolean bool, String str5, String str6, String str7, String str8, EmojiAnimate emojiAnimate, String str9) {
        return new F2fCouponInfo(str, str2, str3, str4, list, bool, str5, str6, str7, str8, emojiAnimate, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F2fCouponInfo)) {
            return false;
        }
        F2fCouponInfo f2fCouponInfo = (F2fCouponInfo) obj;
        return Intrinsics.areEqual(this.name, f2fCouponInfo.name) && Intrinsics.areEqual(this.desc, f2fCouponInfo.desc) && Intrinsics.areEqual(this.info, f2fCouponInfo.info) && Intrinsics.areEqual(this.schema, f2fCouponInfo.schema) && Intrinsics.areEqual(this.emojiUrl, f2fCouponInfo.emojiUrl) && Intrinsics.areEqual(this.emojiSwitch, f2fCouponInfo.emojiSwitch) && Intrinsics.areEqual(this.imageUrl, f2fCouponInfo.imageUrl) && Intrinsics.areEqual(this.backgroudColor, f2fCouponInfo.backgroudColor) && Intrinsics.areEqual(this.btnTxt, f2fCouponInfo.btnTxt) && Intrinsics.areEqual(this.token, f2fCouponInfo.token) && Intrinsics.areEqual(this.emoji_animate, f2fCouponInfo.emoji_animate) && Intrinsics.areEqual(this.title, f2fCouponInfo.title);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.desc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.info;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.schema;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.emojiUrl;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.emojiSwitch;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.imageUrl;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.backgroudColor;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.btnTxt;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.token;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        EmojiAnimate emojiAnimate = this.emoji_animate;
        int iHashCode11 = (iHashCode10 + (emojiAnimate == null ? 0 : emojiAnimate.hashCode())) * 31;
        String str9 = this.title;
        return iHashCode11 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "F2fCouponInfo(name=" + this.name + ", desc=" + this.desc + ", info=" + this.info + ", schema=" + this.schema + ", emojiUrl=" + this.emojiUrl + ", emojiSwitch=" + this.emojiSwitch + ", imageUrl=" + this.imageUrl + ", backgroudColor=" + this.backgroudColor + ", btnTxt=" + this.btnTxt + ", token=" + this.token + ", emoji_animate=" + this.emoji_animate + ", title=" + this.title + ')';
    }

    public static final class EmojiAnimate implements Serializable {

        @SerializedName("particle_alpha")
        public final List<Double> particle_alpha;

        @SerializedName("particle_alpha_start")
        public final Double particle_alpha_start;

        @SerializedName("particle_fall_curve")
        public final List<Double> particle_fall_curve;

        @SerializedName("particle_fall_speed")
        public final List<Integer> particle_fall_speed;

        @SerializedName("particle_fall_x")
        public final List<Integer> particle_fall_x;

        @SerializedName("particle_fall_y")
        public final List<Double> particle_fall_y;

        @SerializedName("particle_num")
        public final Integer particle_num;

        @SerializedName("particle_pro_delay")
        public final Integer particle_pro_delay;

        @SerializedName("particle_size")
        public final List<Integer> particle_size;

        @SerializedName("resource_id")
        public final String resource_id;

        @SerializedName("resource_url")
        public final List<String> resource_url;

        public final EmojiAnimate copy(String str, List<String> list, Integer num, List<Integer> list2, Integer num2, List<Integer> list3, List<Double> list4, List<Double> list5, List<Integer> list6, List<Double> list7, Double d) {
            return new EmojiAnimate(str, list, num, list2, num2, list3, list4, list5, list6, list7, d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EmojiAnimate)) {
                return false;
            }
            EmojiAnimate emojiAnimate = (EmojiAnimate) obj;
            return Intrinsics.areEqual(this.resource_id, emojiAnimate.resource_id) && Intrinsics.areEqual(this.resource_url, emojiAnimate.resource_url) && Intrinsics.areEqual(this.particle_num, emojiAnimate.particle_num) && Intrinsics.areEqual(this.particle_size, emojiAnimate.particle_size) && Intrinsics.areEqual(this.particle_pro_delay, emojiAnimate.particle_pro_delay) && Intrinsics.areEqual(this.particle_fall_x, emojiAnimate.particle_fall_x) && Intrinsics.areEqual(this.particle_fall_y, emojiAnimate.particle_fall_y) && Intrinsics.areEqual(this.particle_fall_curve, emojiAnimate.particle_fall_curve) && Intrinsics.areEqual(this.particle_fall_speed, emojiAnimate.particle_fall_speed) && Intrinsics.areEqual(this.particle_alpha, emojiAnimate.particle_alpha) && Intrinsics.areEqual((Object) this.particle_alpha_start, (Object) emojiAnimate.particle_alpha_start);
        }

        public int hashCode() {
            String str = this.resource_id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<String> list = this.resource_url;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            Integer num = this.particle_num;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            List<Integer> list2 = this.particle_size;
            int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
            Integer num2 = this.particle_pro_delay;
            int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
            List<Integer> list3 = this.particle_fall_x;
            int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
            List<Double> list4 = this.particle_fall_y;
            int iHashCode7 = (iHashCode6 + (list4 == null ? 0 : list4.hashCode())) * 31;
            List<Double> list5 = this.particle_fall_curve;
            int iHashCode8 = (iHashCode7 + (list5 == null ? 0 : list5.hashCode())) * 31;
            List<Integer> list6 = this.particle_fall_speed;
            int iHashCode9 = (iHashCode8 + (list6 == null ? 0 : list6.hashCode())) * 31;
            List<Double> list7 = this.particle_alpha;
            int iHashCode10 = (iHashCode9 + (list7 == null ? 0 : list7.hashCode())) * 31;
            Double d = this.particle_alpha_start;
            return iHashCode10 + (d != null ? d.hashCode() : 0);
        }

        public String toString() {
            return "EmojiAnimate(resource_id=" + this.resource_id + ", resource_url=" + this.resource_url + ", particle_num=" + this.particle_num + ", particle_size=" + this.particle_size + ", particle_pro_delay=" + this.particle_pro_delay + ", particle_fall_x=" + this.particle_fall_x + ", particle_fall_y=" + this.particle_fall_y + ", particle_fall_curve=" + this.particle_fall_curve + ", particle_fall_speed=" + this.particle_fall_speed + ", particle_alpha=" + this.particle_alpha + ", particle_alpha_start=" + this.particle_alpha_start + ')';
        }

        public final List<Double> getParticle_alpha() {
            return this.particle_alpha;
        }

        public final Double getParticle_alpha_start() {
            return this.particle_alpha_start;
        }

        public final List<Double> getParticle_fall_curve() {
            return this.particle_fall_curve;
        }

        public final List<Integer> getParticle_fall_speed() {
            return this.particle_fall_speed;
        }

        public final List<Integer> getParticle_fall_x() {
            return this.particle_fall_x;
        }

        public final List<Double> getParticle_fall_y() {
            return this.particle_fall_y;
        }

        public final Integer getParticle_num() {
            return this.particle_num;
        }

        public final Integer getParticle_pro_delay() {
            return this.particle_pro_delay;
        }

        public final List<Integer> getParticle_size() {
            return this.particle_size;
        }

        public final String getResource_id() {
            return this.resource_id;
        }

        public final List<String> getResource_url() {
            return this.resource_url;
        }

        public EmojiAnimate() {
            this(null, null, null, null, null, null, null, null, null, null, null);
        }

        public EmojiAnimate(String str, List<String> list, Integer num, List<Integer> list2, Integer num2, List<Integer> list3, List<Double> list4, List<Double> list5, List<Integer> list6, List<Double> list7, Double d) {
            this.resource_id = str;
            this.resource_url = list;
            this.particle_num = num;
            this.particle_size = list2;
            this.particle_pro_delay = num2;
            this.particle_fall_x = list3;
            this.particle_fall_y = list4;
            this.particle_fall_curve = list5;
            this.particle_fall_speed = list6;
            this.particle_alpha = list7;
            this.particle_alpha_start = d;
        }
    }

    public final String getBackgroudColor() {
        return this.backgroudColor;
    }

    public final String getBtnTxt() {
        return this.btnTxt;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final Boolean getEmojiSwitch() {
        return this.emojiSwitch;
    }

    public final List<String> getEmojiUrl() {
        return this.emojiUrl;
    }

    public final EmojiAnimate getEmoji_animate() {
        return this.emoji_animate;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getInfo() {
        return this.info;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getToken() {
        return this.token;
    }

    public F2fCouponInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public F2fCouponInfo(String str, String str2, String str3, String str4, List<String> list, Boolean bool, String str5, String str6, String str7, String str8, EmojiAnimate emojiAnimate, String str9) {
        this.name = str;
        this.desc = str2;
        this.info = str3;
        this.schema = str4;
        this.emojiUrl = list;
        this.emojiSwitch = bool;
        this.imageUrl = str5;
        this.backgroudColor = str6;
        this.btnTxt = str7;
        this.token = str8;
        this.emoji_animate = emojiAnimate;
        this.title = str9;
    }
}
