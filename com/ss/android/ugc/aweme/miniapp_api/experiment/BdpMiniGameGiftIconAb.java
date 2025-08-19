package com.ss.android.ugc.aweme.miniapp_api.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

@ABKey("mg_game_gift_icon")
/* loaded from: classes33.dex */
public final class BdpMiniGameGiftIconAb {
    public static final BdpMiniGameGiftIconAb INSTANCE = new BdpMiniGameGiftIconAb();

    @Group(isDefault = true, value = "打开侧边栏后进行小程序预加载的策略配置")
    public static final Config DEFAULT = new Config("", "https://lf3-mgsdk.dailygn.com/obj/minigame-developer-public/static/images/gift/game_gift_icon_linear.png", "https://lf3-mgsdk.dailygn.com/obj/minigame-developer-public/static/images/gift/game_gift_icon_linear_dark.png", "https://lf3-mgsdk.dailygn.com/obj/minigame-developer-public/static/images/game_center_gameing_con_icon_xyg.png", "https://lf3-mgsdk.dailygn.com/obj/minigame-developer-public/static/images/game_center_gameing_con_icon_xyg_dark.png");
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(447));

    @JvmStatic
    public static /* synthetic */ void getValue$annotations() {
    }

    public static final class Config {

        @SerializedName("game_center_url")
        public final String gameCenterIcon;

        @SerializedName("game_center_url_dark")
        public final String gameCenterIconDark;

        @SerializedName("gift_icon_url")
        public final String giftIcon;

        @SerializedName("gift_icon_url_dark")
        public final String giftIconDark;

        @SerializedName("recommend_type")
        public final String type;

        private Object[] getObjects() {
            return new Object[]{this.type, this.giftIcon, this.giftIconDark, this.gameCenterIcon, this.gameCenterIconDark};
        }

        public final Config copy(String type, String giftIcon, String giftIconDark, String gameCenterIcon, String gameCenterIconDark) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(giftIcon, "giftIcon");
            Intrinsics.checkNotNullParameter(giftIconDark, "giftIconDark");
            Intrinsics.checkNotNullParameter(gameCenterIcon, "gameCenterIcon");
            Intrinsics.checkNotNullParameter(gameCenterIconDark, "gameCenterIconDark");
            return new Config(type, giftIcon, giftIconDark, gameCenterIcon, gameCenterIconDark);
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
            return CheckNpe.toStringFormat("BdpMiniGameGiftIconAb$Config:%s,%s,%s,%s,%s", getObjects());
        }

        public final String getGameCenterIcon() {
            return this.gameCenterIcon;
        }

        public final String getGameCenterIconDark() {
            return this.gameCenterIconDark;
        }

        public final String getGiftIcon() {
            return this.giftIcon;
        }

        public final String getGiftIconDark() {
            return this.giftIconDark;
        }

        public final String getType() {
            return this.type;
        }

        public Config() {
            this("", "https://lf3-mgsdk.dailygn.com/obj/minigame-developer-public/static/images/gift/game_gift_icon_linear.png", "https://lf3-mgsdk.dailygn.com/obj/minigame-developer-public/static/images/gift/game_gift_icon_linear_dark.png", "https://lf3-mgsdk.dailygn.com/obj/minigame-developer-public/static/images/game_center_gameing_con_icon_xyg.png", "https://lf3-mgsdk.dailygn.com/obj/minigame-developer-public/static/images/game_center_gameing_con_icon_xyg_dark.png");
        }

        public Config(String type, String giftIcon, String giftIconDark, String gameCenterIcon, String gameCenterIconDark) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(giftIcon, "giftIcon");
            Intrinsics.checkNotNullParameter(giftIconDark, "giftIconDark");
            Intrinsics.checkNotNullParameter(gameCenterIcon, "gameCenterIcon");
            Intrinsics.checkNotNullParameter(gameCenterIconDark, "gameCenterIconDark");
            this.type = type;
            this.giftIcon = giftIcon;
            this.giftIconDark = giftIconDark;
            this.gameCenterIcon = gameCenterIcon;
            this.gameCenterIconDark = gameCenterIconDark;
        }
    }

    public static final Config getValue() {
        return (Config) value$delegate.getValue();
    }
}
