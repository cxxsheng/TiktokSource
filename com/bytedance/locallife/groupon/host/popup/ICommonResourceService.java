package com.bytedance.locallife.groupon.host.popup;

import X.InterfaceC2399391Ipa;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;

/* loaded from: classes50.dex */
public interface ICommonResourceService {
    void endMallResourceRequest(NearbyPageType nearbyPageType);

    InterfaceC2399391Ipa getClickThroughDialogHandler();

    InterfaceC2399391Ipa getCommonPendantHandler(Object obj, Object obj2);

    InterfaceC2399391Ipa getPopUpHandler(Object obj, Object obj2, Object obj3);

    void onCreate(NearbyPageType nearbyPageType);

    void onGrouponHide(NearbyPageType nearbyPageType);

    void onGrouponShow(NearbyPageType nearbyPageType);

    void startMallResourceRequest(NearbyPageType nearbyPageType);
}
