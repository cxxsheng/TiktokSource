package com.bytedance.ies.ugc.aweme.photos.ab;

import X.C1BKS;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("photos_detail_widget_bar_style")
/* loaded from: classes44.dex */
public final class PhotosDetailWidgetStyleAB {
    public static final BarStyleConfig LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final String LIZLLL;
    public static final String LJ;

    public static final class BarStyleConfig {

        @SerializedName("dark_icon")
        public final String darkIcon;

        @SerializedName("enable_hangout_scene")
        public final boolean hangoutEnable;

        @SerializedName("light_icon")
        public final String lightIcon;

        @SerializedName("enable_other_scene")
        public final boolean otherSceneEnable;

        @SerializedName("sub_title")
        public final List<String> subTitle;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public final String title;

        @SerializedName("type")
        public final int type;

        public final BarStyleConfig copy(int i, String str, boolean z, boolean z2, String str2, String str3, List<String> list) {
            return new BarStyleConfig(i, str, z, z2, str2, str3, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BarStyleConfig)) {
                return false;
            }
            BarStyleConfig barStyleConfig = (BarStyleConfig) obj;
            return this.type == barStyleConfig.type && Intrinsics.areEqual(this.title, barStyleConfig.title) && this.hangoutEnable == barStyleConfig.hangoutEnable && this.otherSceneEnable == barStyleConfig.otherSceneEnable && Intrinsics.areEqual(this.lightIcon, barStyleConfig.lightIcon) && Intrinsics.areEqual(this.darkIcon, barStyleConfig.darkIcon) && Intrinsics.areEqual(this.subTitle, barStyleConfig.subTitle);
        }

        public int hashCode() {
            int i = this.type * 31;
            String str = this.title;
            int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.hangoutEnable ? 1231 : 1237)) * 31) + (this.otherSceneEnable ? 1231 : 1237)) * 31;
            String str2 = this.lightIcon;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.darkIcon;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            List<String> list = this.subTitle;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BarStyleConfig(type=");
            sb.append(this.type);
            sb.append(", title=");
            sb.append(this.title);
            sb.append(", hangoutEnable=");
            sb.append(this.hangoutEnable);
            sb.append(", otherSceneEnable=");
            sb.append(this.otherSceneEnable);
            sb.append(", lightIcon=");
            sb.append(this.lightIcon);
            sb.append(", darkIcon=");
            sb.append(this.darkIcon);
            sb.append(", subTitle=");
            sb.append(this.subTitle);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDarkIcon() {
            return this.darkIcon;
        }

        public final boolean getHangoutEnable() {
            return this.hangoutEnable;
        }

        public final String getLightIcon() {
            return this.lightIcon;
        }

        public final boolean getOtherSceneEnable() {
            return this.otherSceneEnable;
        }

        public final List<String> getSubTitle() {
            return this.subTitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getType() {
            return this.type;
        }

        public BarStyleConfig() {
            this(0, "抖音经验", false, false, "https://lf3-static.bytednsdoc.com/obj/eden-cn/7402eh7pldpgbe/hangout_widget.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/7402eh7pldpgbe/hangout_widget_dark.png", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"获取有用的生活攻略", "无需下载，不占内存"}));
        }

        public BarStyleConfig(int i, String str, boolean z, boolean z2, String str2, String str3, List<String> list) {
            this.type = i;
            this.title = str;
            this.hangoutEnable = z;
            this.otherSceneEnable = z2;
            this.lightIcon = str2;
            this.darkIcon = str3;
            this.subTitle = list;
        }
    }

    static {
        boolean z;
        String lightIcon;
        BarStyleConfig barStyleConfig = new BarStyleConfig(0, "抖音经验", false, false, "https://lf3-static.bytednsdoc.com/obj/eden-cn/7402eh7pldpgbe/hangout_widget.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/7402eh7pldpgbe/hangout_widget_dark.png", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"获取有用的生活攻略", "无需下载，不占内存"}));
        boolean z2 = true;
        BarStyleConfig barStyleConfig2 = (BarStyleConfig) ABManager.getInstance().getValueSafely(true, "photos_detail_widget_bar_style", 31744, BarStyleConfig.class, barStyleConfig);
        if (barStyleConfig2 != null) {
            barStyleConfig = barStyleConfig2;
        }
        LIZ = barStyleConfig;
        if (barStyleConfig.getType() > 0 && C1BKS.b.LJIIJJI()) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (barStyleConfig.getType() != 2) {
            z2 = false;
        }
        LIZJ = z2;
        if (TiktokSkinHelper.isNightMode()) {
            lightIcon = barStyleConfig.getDarkIcon();
        } else {
            lightIcon = barStyleConfig.getLightIcon();
        }
        LIZLLL = lightIcon;
        LJ = barStyleConfig.getTitle();
    }
}
