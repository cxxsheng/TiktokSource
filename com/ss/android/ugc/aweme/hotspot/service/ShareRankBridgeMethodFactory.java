package com.ss.android.ugc.aweme.hotspot.service;

import X.AbstractC1506330pC0;
import android.app.Activity;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.bullet.BridgeMethodFactory;
import com.ss.android.ugc.aweme.hotspot.share.HotspotShareAbility;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ShareRankBridgeMethodFactory implements BridgeMethodFactory {
    public static volatile ShareRankBridgeMethodFactory LIZ;

    public static ShareRankBridgeMethodFactory LIZIZ() {
        if (LIZ == null) {
            synchronized (ShareRankBridgeMethodFactory.class) {
                if (LIZ == null) {
                    LIZ = new ShareRankBridgeMethodFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bullet.BridgeMethodFactory
    public final String getName() {
        return "shareRank";
    }

    @Override // com.ss.android.ugc.aweme.bullet.BridgeMethodFactory
    public final IBridgeMethod LIZ(final ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.15vO
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
                if (event == Lifecycle.Event.ON_START) {
                    onStart();
                } else if (event == Lifecycle.Event.ON_STOP) {
                    onStop();
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onStart() {
                EventBusWrapper.register(this);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onStop() {
                EventBusWrapper.unregister(this);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "shareRank";
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                ILynxKitViewService iLynxKitViewService;
                View viewRealView;
                Activity activity;
                LifecycleOwner lifecycleOwner;
                Lifecycle lifecycle;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                try {
                    IBulletContainer iBulletContainer = (IBulletContainer) getContextProviderFactory().provideInstance(IBulletContainer.class);
                    IKitViewService kitView = null;
                    if (iBulletContainer != null) {
                        kitView = iBulletContainer.getKitView();
                    }
                    if ((kitView instanceof ILynxKitViewService) && (iLynxKitViewService = (ILynxKitViewService) kitView) != null && (viewRealView = iLynxKitViewService.realView()) != null) {
                        IBulletActivityWrapper activityWrapper = getActivityWrapper();
                        if (activityWrapper != null && (activity = activityWrapper.getActivity()) != 0) {
                            if ((activity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) activity) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                                lifecycle.addObserver(this);
                            }
                            ShareInfo shareInfo = new ShareInfo();
                            shareInfo.setShareUrl(params.optString("share_url"));
                            shareInfo.setShareTitle(params.optString("share_title"));
                            shareInfo.setShareLinkDesc(params.optString("share_link_desc"));
                            String strOptString = params.optString("active_time");
                            String strOptString2 = params.optString("edition_id");
                            HashMap map = new HashMap();
                            map.put("type", "0");
                            map.put("update_time", strOptString);
                            map.put("aweme_type", 1801);
                            map.put("edition_uid", strOptString2);
                            if (new HotspotShareAbility(viewRealView, activity, shareInfo, map).LJI()) {
                                iReturn.onSuccess("success");
                                EventBusWrapper.register(this);
                                return;
                            } else {
                                iReturn.onFailed(1, "unknown error");
                                return;
                            }
                        }
                        iReturn.onFailed(1, "Fail to find activity");
                        return;
                    }
                    iReturn.onFailed(1, "Fail to findLynxView");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.js.sha158", "h", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Exception occurs: ");
                    sb.append(e.getClass());
                    sb.append(", ");
                    sb.append(e.getMessage());
                    iReturn.onFailed(1, StringBuilderCache.release(sb));
                }
            }
        };
    }
}
