package com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice;

import X.C0W64;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.CommerceLabelStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ECShareEventDataService implements C0W64 {
    public static final Lazy<ECShareEventDataService> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(272));

    @Override // X.C0W64
    public final String LJII(Aweme aweme) {
        CommerceLabelStruct commerceLabelStruct;
        String str;
        JSONObject jSONObjectOrNull;
        if (aweme != null && (commerceLabelStruct = aweme.commerceBelowLabel) != null && (str = commerceLabelStruct.extra) != null && (jSONObjectOrNull = AnchorV3ParamKt.toJSONObjectOrNull(str)) != null) {
            return jSONObjectOrNull.optString("shop_id");
        }
        return null;
    }

    @Override // X.C0W64
    public final String LIZ(Aweme aweme) {
        Integer type;
        if (aweme != null && aweme.getEcomFriendBoughtLabel() != null) {
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null) {
                type = anchorInfo.getType();
            } else {
                type = null;
            }
            CommerceLabelStruct commerceLabelStruct = aweme.commerceBelowLabel;
            int type2 = AnchorBusinessType.SHOP.getTYPE();
            if (type != null && type.intValue() == type2) {
                return "friends_ecom_tag_cart_video";
            }
            int type3 = AnchorBusinessType.EC_SHOP_STORE_ANCHOR.getTYPE();
            if (type != null && type.intValue() == type3) {
                return "friends_ecom_tag_window_anchor";
            }
            if (commerceLabelStruct != null) {
                return "friends_ecom_tag_shop_component";
            }
        }
        return null;
    }

    @Override // X.C0W64
    public final String LJIIJJI(Aweme aweme) {
        Integer type;
        if (aweme != null && aweme.getEcomFriendBoughtLabel() != null) {
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null) {
                type = anchorInfo.getType();
            } else {
                type = null;
            }
            CommerceLabelStruct commerceLabelStruct = aweme.commerceBelowLabel;
            int type2 = AnchorBusinessType.SHOP.getTYPE();
            if (type != null && type.intValue() == type2) {
                return "cart_video";
            }
            int type3 = AnchorBusinessType.EC_SHOP_STORE_ANCHOR.getTYPE();
            if (type != null && type.intValue() == type3) {
                return "window_anchor";
            }
            if (commerceLabelStruct != null) {
                return "shop_component";
            }
            return "";
        }
        return "";
    }
}
