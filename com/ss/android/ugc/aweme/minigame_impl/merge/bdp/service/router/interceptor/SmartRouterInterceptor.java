package com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.router.interceptor;

import X.InterfaceC290330BJk;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.RouterService_extension;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class SmartRouterInterceptor implements InterfaceC290330BJk {
    public final Set<String> LIZ = SetsKt__SetsKt.mutableSetOf("cjpay");

    @Override // X.InterfaceC290330BJk
    public final boolean match(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return true;
    }

    @Override // X.InterfaceC290330BJk
    public final boolean LIZ(Activity activity, String schema, String str, boolean z, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        LIZIZ(activity, schema, str, (SmartRouterInterceptor$onIntercept$1) new Function2<Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.router.interceptor.SmartRouterInterceptor$onIntercept$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str2) {
                boolean zBooleanValue = bool.booleanValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("intercept result, result=");
                sb.append(zBooleanValue);
                sb.append(", msg=");
                sb.append(str2);
                BdpLogger.i("SmartRouterInterceptor", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, jSONObject);
        return true;
    }

    @Override // X.InterfaceC290330BJk
    public final void LIZIZ(Activity activity, String str, String str2, final Function2 function2, JSONObject jSONObject) {
        String schema = str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        String host = Uri.parse(schema).getHost();
        if (host == null) {
            host = "";
        }
        Object[] objArr = (Object[]) SettingsManager.getInstance().getValueSafely("bdp_openSchema_replace_scheme_blacklist", String[].class, null);
        if (objArr != null) {
            CollectionsKt__MutableCollectionsKt.addAll(this.LIZ, objArr);
        }
        boolean z = false;
        for (String str3 : this.LIZ) {
            if (!TextUtils.isEmpty(host) && StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) str3, false, 2, (Object) null)) {
                z = true;
            }
        }
        OpenResultCallback openResultCallback = new OpenResultCallback() { // from class: X.03hp
            @Override // com.bytedance.router.OpenResultCallback
            public final void onActionResult(Object obj) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onIntercept(String str4) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMatched(String str4) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMissed(String str4) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onSuccess() {
                Function2<Boolean, String, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Boolean.TRUE, null);
                }
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onFail(String str4, String str5) {
                Function2<Boolean, String, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Boolean.FALSE, str5);
                }
            }
        };
        if (!z) {
            schema = StringsKt__StringsJVMKt.replace$default(schema, "sslocal", "aweme", false, 4, (Object) null);
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, schema);
        smartRouteBuildRoute.withCallback(openResultCallback);
        RouterService_extension.open(smartRouteBuildRoute, new OfgAppIdToken(ClientKey.MicroApp, str2));
    }
}
