package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoDigitAvatarBgConfig {
    public static final Companion Companion = new Companion();

    @SerializedName("female_bg")
    public final String femaleBg;

    @SerializedName("male_bg")
    public final String maleBg;

    @SerializedName("small_bg_list")
    public final List<String> smallBgList;

    @JvmStatic
    public static final VideoDigitAvatarBgConfig defaultInstance() {
        return Companion.defaultInstance();
    }

    public final String getFemaleBg() {
        return this.femaleBg;
    }

    public final String getMaleBg() {
        return this.maleBg;
    }

    public final List<String> getSmallBgList() {
        return this.smallBgList;
    }

    public static final class Companion {
        @JvmStatic
        public final VideoDigitAvatarBgConfig defaultInstance() {
            return new VideoDigitAvatarBgConfig("https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/video_avatar_bg_male.png", "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/video_avatar_bg_female.png", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/equal_bg_feng.png", "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/equeal_bg_lv.png", "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/equal_bg_zi.png", "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/equal_bg_lan.png"}));
        }
    }

    public VideoDigitAvatarBgConfig(String maleBg, String femaleBg, List<String> smallBgList) {
        Intrinsics.checkNotNullParameter(maleBg, "maleBg");
        Intrinsics.checkNotNullParameter(femaleBg, "femaleBg");
        Intrinsics.checkNotNullParameter(smallBgList, "smallBgList");
        this.maleBg = maleBg;
        this.femaleBg = femaleBg;
        this.smallBgList = smallBgList;
    }
}
