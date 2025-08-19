package com.bytedance.android.livesdkapi.depend.live;

import X.InterfaceC277280An5;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import java.util.List;

@ServiceLookup("com.bytedance.android.live.revenue.service.gift.GiftServiceWrapper")
/* loaded from: classes27.dex */
public interface ILiveGiftService extends IService {
    List<InterfaceC277280An5> getGiftNitaViewList();

    List<InterfaceC277280An5> getGiftPanelNitaViewList();

    void initGiftResourceManager(Context context);

    void syncAssetsList(String str, int i);

    void syncGiftList();
}
