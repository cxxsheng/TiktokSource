package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import android.app.Activity;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.pendant.IPendant;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class bullet_Creator_openAdShoppingTaskPage {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0faG
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "openAdShoppingTaskPage";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openAdShoppingTaskPage: ");
                sb.append(params);
                C1131050fQi.LIZIZ(StringBuilderCache.release(sb));
                String strOptString = params.optString("schema");
                if (strOptString != null && strOptString.length() != 0) {
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity == null) {
                        iReturn.onFailed(0, "context is null");
                        return;
                    }
                    BulletSdk bulletSdk = BulletSdk.INSTANCE;
                    Uri uri = Uri.parse(strOptString);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                    routerOpenConfig.setUiLifecycleListener(new IBulletUILifecycleListener() { // from class: X.0faF
                        @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                        public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                        }

                        @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                        public final void onLoadSuccess(IBulletUIComponent component) {
                            Intrinsics.checkNotNullParameter(component, "component");
                        }

                        @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                        public final void onClose(IBulletUIComponent component) {
                            Intrinsics.checkNotNullParameter(component, "component");
                            sendEvent("onShow", new JSONObject());
                            IPendant iPendant = C1131050fQi.LIZ().g;
                            if (iPendant != null) {
                                iPendant.showPendant(false, true);
                            }
                        }

                        @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                        public final void onOpen(IBulletUIComponent component) {
                            Intrinsics.checkNotNullParameter(component, "component");
                            sendEvent("onHide", new JSONObject());
                            IPendant iPendant = C1131050fQi.LIZ().g;
                            if (iPendant != null) {
                                iPendant.hidePendant(false, true);
                            }
                        }
                    });
                    bulletSdk.open(currentActivity, uri, routerOpenConfig, "default_bid");
                    return;
                }
                iReturn.onFailed(0, "params is invalid");
            }
        };
    }
}
