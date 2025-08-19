package com.ss.android.ugc.aweme.rewarded_ad.jsbridge.bullet;

import X.AbstractC1506330pC0;
import X.InterfaceC537170KvI;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameECAdCallbackWrapper;
import com.ss.android.ugc.aweme.minigame_api.merge.utils.ECAdCallbackManager;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class IsRewardedMethod extends AbstractC1506330pC0 {
    public final MiniGameECAdCallbackWrapper a;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "isRewarded";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        getContextProviderFactory().removeProvider(MiniGameECAdCallbackWrapper.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IsRewardedMethod(ContextProviderFactory contextProviderFactory) {
        IKitViewService kitView;
        View viewRealView;
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        MiniGameECAdCallbackWrapper miniGameECAdCallbackWrapper = (MiniGameECAdCallbackWrapper) contextProviderFactory.provideInstance(MiniGameECAdCallbackWrapper.class);
        this.a = miniGameECAdCallbackWrapper;
        if (miniGameECAdCallbackWrapper == null) {
            ECAdCallbackManager eCAdCallbackManager = ECAdCallbackManager.INSTANCE;
            if (eCAdCallbackManager.getCallback() != null) {
                this.a = eCAdCallbackManager.getCallback();
                eCAdCallbackManager.setCallback(null);
                contextProviderFactory.registerProvider(MiniGameECAdCallbackWrapper.class, new ALambdaS881S0100000_50(this, 254));
                IBulletContainer iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class);
                if (iBulletContainer != null && (kitView = iBulletContainer.getKitView()) != null && (viewRealView = kitView.realView()) != null) {
                    viewRealView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1G2r
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            MiniGameECAdCallbackWrapper miniGameECAdCallbackWrapper2 = this.a.a;
                            if (miniGameECAdCallbackWrapper2 != null) {
                                miniGameECAdCallbackWrapper2.onLandingPageClosed();
                            }
                        }
                    });
                }
            }
        }
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        MiniGameECAdCallbackWrapper miniGameECAdCallbackWrapper = this.a;
        if (miniGameECAdCallbackWrapper != null) {
            miniGameECAdCallbackWrapper.onReward(params);
            iReturn.onSuccess(null, 1, null);
        } else {
            iReturn.onSuccess(null, 0, null);
        }
    }
}
