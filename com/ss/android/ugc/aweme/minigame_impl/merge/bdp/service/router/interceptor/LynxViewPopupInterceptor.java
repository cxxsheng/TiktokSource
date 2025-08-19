package com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.router.interceptor;

import X.C543870LEo;
import X.C961720b1b;
import X.InterfaceC290330BJk;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.byted.mgl.merge.service.api.aweme.BdpOpenSchemaTimelineManageService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment.MicroGamePayOptExp;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.BdpTransferActivity;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class LynxViewPopupInterceptor implements InterfaceC290330BJk {
    @Override // X.InterfaceC290330BJk
    public final boolean match(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        String host = Uri.parse(schema).getHost();
        if (host == null) {
            host = "";
        }
        if (!Intrinsics.areEqual(host, "lynxview_popup") && (!Intrinsics.areEqual(host, "webview_popup") || !StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "miniapp_open_webview_popup=1", false, 2, (Object) null))) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC290330BJk
    public final boolean LIZ(Activity activity, String schema, String str, boolean z, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        LIZIZ(activity, schema, str, (LynxViewPopupInterceptor$onIntercept$1) new Function2<Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.router.interceptor.LynxViewPopupInterceptor$onIntercept$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str2) {
                boolean zBooleanValue = bool.booleanValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("intercept result, result=");
                sb.append(zBooleanValue);
                sb.append(", msg=");
                sb.append(str2);
                BdpLogger.i("LynxViewPopupInterceptor", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, jSONObject);
        return true;
    }

    @Override // X.InterfaceC290330BJk
    public final void LIZIZ(Activity activity, String schema, final String str, final Function2 function2, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        final String queryParameter = Uri.parse(schema).getQueryParameter("container_event_extra_id");
        if (queryParameter != null) {
            ((BdpOpenSchemaTimelineManageService) BdpManager.getInst().getService(BdpOpenSchemaTimelineManageService.class)).addTimelineData(str, queryParameter, "mg_android_lynx_view_popup_intercept", System.currentTimeMillis());
        }
        if (((C961720b1b) MicroGamePayOptExp.LIZIZ.getValue()).LIZ()) {
            RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
            routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.0fdD
                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onOpen(IBulletUIComponent component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    this.a.getClass();
                    BdpLogger.i("LynxViewPopupInterceptor", "onOpen");
                }

                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onClose(IBulletUIComponent component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    this.a.getClass();
                    BdpLogger.i("LynxViewPopupInterceptor", "onClose");
                    EventCenter.enqueueEvent(new Event("onLynxViewPopupClose", System.currentTimeMillis(), new DefaultXReadableMapImpl(new JSONObject())));
                }

                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadSuccess(IBulletUIComponent component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    this.a.getClass();
                    BdpLogger.i("LynxViewPopupInterceptor", "onLoadSuccess");
                    String str2 = queryParameter;
                    if (str2 != null) {
                        ((BdpOpenSchemaTimelineManageService) BdpManager.getInst().getService(BdpOpenSchemaTimelineManageService.class)).addTimelineData(str, str2, "mg_android_bullet_sdk_load_success", System.currentTimeMillis());
                    }
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.TRUE, null);
                    }
                }

                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    this.a.getClass();
                    BdpLogger.i("LynxViewPopupInterceptor", "onLoadFailed");
                    EventCenter.enqueueEvent(new Event("onLynxViewPopupClose", System.currentTimeMillis(), new DefaultXReadableMapImpl(new JSONObject())));
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, throwable.getMessage());
                    }
                }
            });
            BulletSdk bulletSdk = BulletSdk.INSTANCE;
            Uri uri = Uri.parse(schema);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            bulletSdk.open(activity, uri, routerOpenConfig, "default_bid");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("schema", schema);
        intent.putExtra("appId", str);
        if (jSONObject != null) {
            intent.putExtra("openInPost", jSONObject.optBoolean("openInPost", false));
            intent.putExtra("isLandscape", jSONObject.optBoolean("isLandscape", false));
            intent.putExtra("appIcon", jSONObject.optString("appIcon"));
            intent.putExtra("appName", jSONObject.optString("appName"));
        }
        BdpTransferActivity.X3(activity, intent, 2, new BdpActivityResultRequest.Callback() { // from class: X.0wMA
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i, int i2, Intent intent2) {
                Function2 function22 = function2;
                if (function22 != null) {
                    String stringExtra = null;
                    if (i2 == 0) {
                        function22.invoke(Boolean.TRUE, null);
                        return;
                    }
                    if (intent2 != null) {
                        stringExtra = intent2.getStringExtra(BgAudioManagerClient.API_CALLBACK_ERRMSG);
                    }
                    function22.invoke(Boolean.FALSE, stringExtra);
                }
            }
        });
    }
}
