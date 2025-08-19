package com.ss.android.ugc.aweme.reward.ui;

import X.C1053270dPG;
import X.C1066690dku;
import X.C1174404br;
import X.C242700py;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.reward.ui.RewardPanelDelegate;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class RewardPanelDelegate {
    public static Map<String, String> LIZ;
    public static final C1053270dPG LIZIZ = new IBulletUILifecycleListener() { // from class: X.0dPG
        @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
        public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
        }

        @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
        public final void onOpen(IBulletUIComponent component) {
            Intrinsics.checkNotNullParameter(component, "component");
        }

        @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
        public final void onClose(IBulletUIComponent component) {
            Intrinsics.checkNotNullParameter(component, "component");
            Map<String, String> map = RewardPanelDelegate.LIZ;
        }

        @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
        public final void onLoadSuccess(IBulletUIComponent component) {
            Intrinsics.checkNotNullParameter(component, "component");
            Map<String, String> map = RewardPanelDelegate.LIZ;
        }
    };

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0dPG] */
    static {
        EventCenter.registerJsEventSubscriber("openRewardRecharge", new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.reward.ui.RewardPanelDelegate$mCompletionSubscriber$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                int iHashCode;
                Lifecycle lifecycle;
                Map<String, Object> map;
                Map map2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                Uri.Builder builderBuildUpon = Uri.parse(C242700py.LIZ).buildUpon();
                Map<String, String> map3 = RewardPanelDelegate.LIZ;
                if (map3 != null && (map2 = MapsKt__MapsKt.toMap(map3)) != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        if (entry.getValue() != null) {
                            builderBuildUpon.appendQueryParameter((String) entry.getKey(), String.valueOf(entry.getValue()));
                        }
                    }
                }
                XReadableMap params = jsEvent.getParams();
                if (params != null && (map = params.toMap()) != null) {
                    for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                        if (entry2.getValue() != null) {
                            builderBuildUpon.appendQueryParameter(entry2.getKey(), String.valueOf(entry2.getValue()));
                        }
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("should open reward panel ");
                sb.append(builderBuildUpon.build());
                sb.append(' ');
                Map<String, String> map4 = RewardPanelDelegate.LIZ;
                if (map4 != null) {
                    iHashCode = map4.hashCode();
                } else {
                    iHashCode = 0;
                }
                sb.append(iHashCode);
                sb.append(' ');
                StringBuilderCache.release(sb);
                C1066690dku c1066690dku = new C1066690dku();
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == 0) {
                    return;
                }
                c1066690dku.LIZIZ.observe((LifecycleOwner) currentActivity, new C1174404br(new ALambdaS908S0100000_24(builderBuildUpon, 591)));
                Bundle bundle = new Bundle();
                bundle.putString("charge_reason", "zanshang");
                bundle.putString("request_page", "video_play");
                bundle.putInt("KEY_CHARGE_ORDER_SOURCE", 18);
                DialogFragment dialogFragmentShowRechargeDialogExternal = LiveOuterService.LLLLLLIL().getLive().showRechargeDialogExternal(currentActivity, bundle, c1066690dku.LIZJ);
                Intrinsics.checkNotNull(dialogFragmentShowRechargeDialogExternal, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                c1066690dku.LIZ = dialogFragmentShowRechargeDialogExternal;
                if (dialogFragmentShowRechargeDialogExternal != null && (lifecycle = dialogFragmentShowRechargeDialogExternal.getLifecycle()) != null) {
                    lifecycle.addObserver(c1066690dku.LIZLLL);
                }
            }
        });
    }

    public static void LIZ(Uri uri) {
        Activity currentActivity;
        IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
        if (iBulletServiceCreateIBulletServicebyMonsterPlugin != null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
            BulletSdk bulletSdk = BulletSdk.INSTANCE;
            RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
            routerOpenConfig.setUiLifecycleListener(LIZIZ);
            if (!bulletSdk.open(currentActivity, uri, routerOpenConfig, "default_bid")) {
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                iBulletServiceCreateIBulletServicebyMonsterPlugin.open(currentActivity, string);
            }
        }
    }
}
