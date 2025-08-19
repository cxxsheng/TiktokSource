package com.ss.android.ugc.aweme.payment.trackevent.mob.node;

import X.C03O2;
import X.InterfaceC1697150u9m;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IMobNodeExtension;
import com.ss.android.ugc.aweme.entertainment.util.EntertainmentConst$EntRightType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.GrantByStrategyConfig;
import com.ss.ugc.aweme.ItemEntRightDetail;
import com.ss.ugc.aweme.ItemEntRightInfo;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class IAAFeedFreeParamNodeService implements IMobNodeExtension {
    public static volatile IAAFeedFreeParamNodeService LIZ;

    public static IAAFeedFreeParamNodeService LIZIZ() {
        if (LIZ == null) {
            synchronized (IAAFeedFreeParamNodeService.class) {
                if (LIZ == null) {
                    LIZ = new IAAFeedFreeParamNodeService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IMobNodeExtension
    public final C03O2 LIZ(String eventName, InterfaceC1697150u9m interfaceC1697150u9m, final Aweme aweme, Object obj) {
        final String strKey;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (interfaceC1697150u9m == null || (strKey = interfaceC1697150u9m.key()) == null) {
            strKey = "";
        }
        return new C03O2(aweme, strKey) { // from class: X.0u4X
            public final Aweme LIZJ;

            @Override // X.C03O2
            public final Map<String, String> LIZIZ() {
                String str;
                ItemEntRightInfo itemEntRightInfo;
                List<ItemEntRightDetail> list;
                GrantByStrategyConfig grantByStrategyConfig;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Aweme aweme2 = this.LIZJ;
                if (aweme2 != null && (grantByStrategyConfig = aweme2.grantByStrategyConfig) != null) {
                    str = grantByStrategyConfig.grantStrategyType;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, "new_iaa_watch_free_btn")) {
                    Aweme aweme3 = this.LIZJ;
                    if (aweme3 != null && (itemEntRightInfo = aweme3.entRightInfo) != null && (list = itemEntRightInfo.entRights) != null && (!(list instanceof Collection) || !list.isEmpty())) {
                        for (ItemEntRightDetail itemEntRightDetail : list) {
                            if (itemEntRightDetail.rightType != EntertainmentConst$EntRightType.NEW_IAA_CLICK_FREE_WATCH_BTN.getValue() || itemEntRightDetail.rightStatus != 1) {
                            }
                        }
                    }
                    linkedHashMap.put("is_feed_freeinner", "0");
                    return linkedHashMap;
                }
                linkedHashMap.put("is_feed_freeinner", ProfileManager.VERSION);
                return linkedHashMap;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(strKey, CollectionsKt__CollectionsKt.emptyList());
                Intrinsics.checkNotNullParameter(strKey, "scene");
                this.LIZJ = aweme;
            }
        };
    }
}
