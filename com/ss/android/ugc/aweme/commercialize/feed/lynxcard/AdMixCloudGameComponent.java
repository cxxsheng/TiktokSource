package com.ss.android.ugc.aweme.commercialize.feed.lynxcard;

import X.C146D;
import X.C197271120c;
import X.InterfaceC944310aZW;
import Y.AConsumerS127S0100000_40;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class AdMixCloudGameComponent extends BaseAdFeedComponent {
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.CLOUD_GAME;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        LifecycleOwner lifecycleOwner;
        IGameCPService gameCPService;
        IGameCpCloudGameService cloudGameService;
        Observable<C197271120c> observableRegisterCloudGameLaunchResult;
        Observable<C197271120c> observableObserveOn;
        Disposable disposableSubscribe;
        super.LJJIJLIJ();
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (lifecycleOwner = ContextExtKt.getLifecycleOwner(this.a.getContext())) != null && (gameCPService = GameCPManager.getGameCPService()) != null && (cloudGameService = gameCPService.getCloudGameService()) != null && (observableRegisterCloudGameLaunchResult = cloudGameService.registerCloudGameLaunchResult()) != null && (observableObserveOn = observableRegisterCloudGameLaunchResult.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS923S0100000_39(aweme, 461), 16))) != null) {
            RxExtKt.lifecycle(disposableSubscribe, lifecycleOwner);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMixCloudGameComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }
}
