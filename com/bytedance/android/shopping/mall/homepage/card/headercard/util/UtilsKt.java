package com.bytedance.android.shopping.mall.homepage.card.headercard.util;

import X.C0N3M;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelCID;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ECCommonCard;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class UtilsKt {
    public static final Map<String, String> LIZIZ(ChannelVO channel, int i, int i2) {
        String strJoinToString$default;
        String strJoinToString$default2;
        ChannelVO.Data data;
        List<ECCommonCard> items;
        List listLJ;
        ChannelVO.Data data2;
        List<ECCommonCard> items2;
        List listLJ2;
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (!Intrinsics.areEqual(channel.getComponentId(), ChannelCID.SECKILL.getValue()) || (data2 = channel.getData()) == null || (items2 = data2.getItems()) == null || (listLJ2 = C0N3M.LJ(i, i2, items2)) == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLJ2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS368S0000000_14.get$arr$(122), 30, null)) == null) {
            strJoinToString$default = "";
        }
        if (!Intrinsics.areEqual(channel.getComponentId(), ChannelCID.SUBSIDE.getValue()) || (data = channel.getData()) == null || (items = data.getItems()) == null || (listLJ = C0N3M.LJ(i, i2, items)) == null || (strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(listLJ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS368S0000000_14.get$arr$(123), 30, null)) == null) {
            strJoinToString$default2 = "";
        }
        return MapsKt__MapsKt.mapOf(TuplesKt.to("seckill_filters", strJoinToString$default), TuplesKt.to("allowance_filters", strJoinToString$default2), TuplesKt.to("filters", ""));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, java.lang.String> LIZ(com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO r11, boolean r12, int r13) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.card.headercard.util.UtilsKt.LIZ(com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO, boolean, int):java.util.Map");
    }
}
