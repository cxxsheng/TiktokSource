package com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode;

import X.C23593096e;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("feed_player_ctrl_mode_config")
/* loaded from: classes18.dex */
public final class FeedVideoPlayerCtrlModeConfig {

    @Group(isDefault = true, value = "默认为空")
    public static final C23593096e LIZ = new C23593096e(1, new ArrayList(), new ArrayList(), 1, PageSessionHandleDelay.DEFAULT, 0, 1, CollectionsKt__CollectionsKt.emptyList(), 0);
    public static final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(AnchorBusinessType.SHOP.getTYPE()), Integer.valueOf(AnchorBusinessType.EC_SHOP_STORE_ANCHOR.getTYPE()), Integer.valueOf(AnchorBusinessType.POI.getTYPE()), Integer.valueOf(AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()), Integer.valueOf(AnchorBusinessType.POI_CITY.getTYPE())});
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(443));

    public static C23593096e LIZ() {
        return (C23593096e) LIZJ.getValue();
    }
}
