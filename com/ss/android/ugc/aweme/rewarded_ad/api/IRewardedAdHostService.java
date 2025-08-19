package com.ss.android.ugc.aweme.rewarded_ad.api;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkInitTask;
import java.util.List;

/* loaded from: classes26.dex */
public interface IRewardedAdHostService {
    RewardedAdSdkInitTask LIZ();

    void LIZIZ(BulletContainerActivity bulletContainerActivity);

    void LIZJ();

    List<IBridgeMethod> LIZLLL(ContextProviderFactory contextProviderFactory);

    void LJ(DMTJsBridge dMTJsBridge);

    boolean LJFF(String str, String str2);

    void LJI();
}
