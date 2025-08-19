package com.ss.android.ugc.aweme.payment.util.paymentUtil;

import X.C1693080u3D;
import X.C1693090u3E;
import X.C1695250u6i;
import X.C1695330u6q;
import X.C1695370u6u;
import X.C1695380u6v;
import X.C1695400u6x;
import X.C2021807pF;
import X.C960000ayp;
import X.InterfaceC1695490u76;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.model.PreviewConfig;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.ItemEntRightDetail;
import com.ss.ugc.aweme.ItemEntRightInfo;
import com.ss.ugc.aweme.ItemEntVIPChargeInfo;
import com.ss.ugc.aweme.ItemEntVIPConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletAdsDataBuilder implements InterfaceC1695490u76 {
    public static final PlayletAdsDataBuilder LIZ = new PlayletAdsDataBuilder();

    @Override // X.InterfaceC1695490u76
    public final boolean LIZ(Set<? extends PaymentType> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        return types.contains(PaymentType.PLAYLET_IAA);
    }

    @Override // X.InterfaceC1695490u76
    public final C1695330u6q LIZIZ(Aweme aweme, C1695330u6q paymentData) {
        ArrayList arrayList;
        AdChargeConfig adChargeConfig;
        boolean z;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        boolean z2 = true;
        if (!C1693080u3D.LJFF(aweme) && (adChargeConfig = aweme.adChargeConfig) != null) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.LIZJ = new ALambdaS864S0100000_33(adChargeConfig, 854);
            previewConfig.LIZLLL = new ALambdaS864S0100000_33(adChargeConfig, 855);
            com.ss.ugc.aweme.PreviewConfig previewConfig2 = adChargeConfig.previewConfig;
            if (previewConfig2 != null && previewConfig2.isPreview) {
                z = true;
            } else {
                z = false;
            }
            previewConfig.LIZ = z;
            previewConfig.LIZIZ = 0;
            paymentData.LJFF = previewConfig;
        }
        EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
        if (entertainmentProductStruct != null) {
            paymentData.LJIIIZ = C1695400u6x.LIZIZ(entertainmentProductStruct);
        }
        paymentData.LJI = C1695400u6x.LIZ(aweme);
        if (C1693080u3D.LIZLLL(aweme)) {
            C1695380u6v c1695380u6v = new C1695380u6v();
            if (!C1693090u3E.LJIIJ(aweme)) {
                z2 = false;
            }
            c1695380u6v.LIZ = z2;
            paymentData.LJII = c1695380u6v;
        }
        ItemEntRightInfo itemEntRightInfo = aweme.entRightInfo;
        ArrayList arrayList2 = null;
        if (itemEntRightInfo != null) {
            C1695250u6i c1695250u6i = new C1695250u6i();
            List<ItemEntRightDetail> list = itemEntRightInfo.entRights;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (ItemEntRightDetail itemEntRightDetail : list) {
                    arrayList.add(new C960000ayp(itemEntRightDetail.rightType, itemEntRightDetail.rightStatus));
                }
            } else {
                arrayList = null;
            }
            c1695250u6i.LIZ = arrayList;
            paymentData.LJIIJJI = c1695250u6i;
        }
        ItemEntVIPChargeInfo itemEntVIPChargeInfo = aweme.entVipChargeInfo;
        if (itemEntVIPChargeInfo != null) {
            C1695370u6u c1695370u6u = new C1695370u6u(0);
            List<ItemEntVIPConfig> list2 = itemEntVIPChargeInfo.entVipConfigs;
            if (list2 != null) {
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (ItemEntVIPConfig itemEntVIPConfig : list2) {
                    arrayList2.add(new C2021807pF(itemEntVIPConfig.vipType, itemEntVIPConfig.hasPaid));
                }
            }
            c1695370u6u.LIZ = arrayList2;
            paymentData.LJIIJ = c1695370u6u;
        }
        return paymentData;
    }
}
