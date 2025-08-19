package com.bytedance.minigame.merge.appbase.service.protocol.ad;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AdApiService extends ContextService<BdpAppContext> {
    public abstract void createBannerAd(GameAdModel gameAdModel, AdCallback adCallback);

    public abstract void createVideoAd(GameAdModel gameAdModel, AdCallback adCallback);

    public abstract Boolean isNewUser();

    public abstract void operateBannerAd(GameAdModel gameAdModel, AdCallback adCallback);

    public abstract void operateInterstitialAd(GameAdModel gameAdModel, AdCallback adCallback);

    public abstract void operateVideoAd(GameAdModel gameAdModel, AdCallback adCallback);

    public abstract void showECommerceAd(String str, int i, JSONObject jSONObject, AdCallback adCallback);

    public abstract void updateBannerAd(GameAdModel gameAdModel, AdCallback adCallback);

    public AdApiService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
