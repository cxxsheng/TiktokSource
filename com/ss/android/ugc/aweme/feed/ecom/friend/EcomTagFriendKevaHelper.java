package com.ss.android.ugc.aweme.feed.ecom.friend;

import com.bytedance.ies.abmock.ABManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class EcomTagFriendKevaHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(533));

    public static int LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        int iHashCode = scene.hashCode();
        if (iHashCode != -1984292196) {
            if (iHashCode != 700528372) {
                if (iHashCode != 1313117668 || !scene.equals("window_anchor")) {
                    return 5;
                }
                return ABManager.getInstance().getIntValue(true, "ec_community_share_friend_buy_frequency_config_for_window", 31744, 5);
            }
            if (!scene.equals("shop_component")) {
                return 5;
            }
            return ABManager.getInstance().getIntValue(true, "ec_community_share_friend_buy_frequency_config_for_shop", 31744, 5);
        }
        if (!scene.equals("cart_video")) {
            return 5;
        }
        return ABManager.getInstance().getIntValue(true, "ec_community_share_friend_buy_frequency_config", 31744, 3);
    }
}
