package com.ss.android.ugc.aweme.openplatform.bulletjsb;

import X.AbstractC1506330pC0;
import X.C2334631GKc;
import X.InterfaceC537170KvI;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider;
import com.bytedance.caijing.sdk.infra.base.api.trip.ICJTripService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManagerKt;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.openplatform.viewmodel.LocalAuthorizedScopesManager;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.AFLambdaS495S0000000_42;
import kotlin.jvm.internal.ALambdaS324S0300000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class ShowOpenAuthHalf extends AbstractC1506330pC0 implements IAuthHalfResponseListener {
    public final String a;
    public InterfaceC537170KvI b;
    public String c;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowOpenAuthHalf(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "showOpenAuth";
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
    public final void onCancel(SendAuth$Response response, String isAutoAuth) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str = this.c;
        if (str == null) {
            str = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str);
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(response.errorCode));
        eventJsonBuilderNewBuilder.addValuePair("error_desc", response.errorMsg);
        eventJsonBuilderNewBuilder.addValuePair("auto_auth", isAutoAuth);
        eventJsonBuilderNewBuilder.addValuePair("type", "bullet_jsb");
        TerminalMonitor.monitorStatusRate("monitor_jsb_showOpenAuth", 1, eventJsonBuilderNewBuilder.build());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("errorCode", response.errorCode);
        jSONObject.put("errorMsg", response.errorMsg);
        InterfaceC537170KvI interfaceC537170KvI = this.b;
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onRawSuccess(jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
    public final void onError(SendAuth$Response response, String isAutoAuth) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str = this.c;
        if (str == null) {
            str = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str);
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(response.errorCode));
        eventJsonBuilderNewBuilder.addValuePair("error_desc", response.errorMsg);
        eventJsonBuilderNewBuilder.addValuePair("auto_auth", isAutoAuth);
        eventJsonBuilderNewBuilder.addValuePair("type", "bullet_jsb");
        TerminalMonitor.monitorStatusRate("monitor_jsb_showOpenAuth", 1, eventJsonBuilderNewBuilder.build());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("errorCode", response.errorCode);
        jSONObject.put("errorMsg", response.errorMsg);
        InterfaceC537170KvI interfaceC537170KvI = this.b;
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onRawSuccess(jSONObject);
        }
    }

    public final void LIZIZ(InterfaceC537170KvI interfaceC537170KvI, JSONObject jSONObject) {
        String bid;
        FragmentActivity fragmentActivity;
        ContextWrapper contextWrapper;
        FragmentActivity fragmentActivity2;
        IMonitorReportService iMonitorReportService;
        super.handle(jSONObject, interfaceC537170KvI);
        IBulletContainer kitContainerApi = getKitContainerApi();
        if (kitContainerApi != null && (iMonitorReportService = (IMonitorReportService) kitContainerApi.getBulletService(IMonitorReportService.class)) != null) {
            ReportInfo reportInfo = new ReportInfo("open_jsb_monitor", null, null, null, null, Boolean.FALSE, null, null);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("trigger", "open_jsb_invoke");
            jSONObject2.put("type", "jsb_bullet");
            jSONObject2.put("bridge_name", "showOpenAuth");
            jSONObject2.put("bridge_access", "true");
            jSONObject2.put("stage", "open_jsb_auth");
            reportInfo.setCategory(jSONObject2);
            iMonitorReportService.report(reportInfo);
        }
        this.b = interfaceC537170KvI;
        if (jSONObject.has("client_key")) {
            this.c = jSONObject.optString("client_key");
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str = this.c;
        if (str == null) {
            str = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str);
        TerminalMonitor.monitorStatusRate("open_jsb_showOpenAuth_invoke", 0, eventJsonBuilderNewBuilder.build());
        Bundle bundle = new Bundle();
        BulletContext bulletContext = (BulletContext) getContextProviderFactory().provideInstance(BulletContext.class);
        Context baseContext = null;
        if (bulletContext != null) {
            bid = bulletContext.getBid();
        } else {
            bid = null;
        }
        bundle.putBoolean("is_cj", Intrinsics.areEqual(bid, "cjpay"));
        C2334631GKc c2334631GKc = C2334631GKc.LIZ;
        AFLambdaS495S0000000_42 aFLambdaS495S0000000_42 = AFLambdaS495S0000000_42.get$arr$(1);
        c2334631GKc.getClass();
        C2334631GKc.LIZLLL(jSONObject, bundle, aFLambdaS495S0000000_42);
        if (getContext() != null) {
            Context context = getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context) != null) {
                fragmentActivity = fragmentActivity2;
            } else {
                Context context2 = getContext();
                if ((context2 instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context2) != null) {
                    baseContext = contextWrapper.getBaseContext();
                }
                if (!(baseContext instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) baseContext) == null) {
                    SendAuth$Response sendAuth$Response = new SendAuth$Response(new Bundle());
                    sendAuth$Response.errorCode = 20001;
                    sendAuth$Response.errorMsg = "Unknown";
                    onError(sendAuth$Response, "0");
                    return;
                }
            }
            OpenPlatformServiceImpl.LJJIII().openLoadingAuthDialog(bundle, this, fragmentActivity, AuthJsbType.AUTH_NORMAL);
        }
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        String string;
        String bid;
        BulletCardView bulletCardView;
        ContextProviderFactory providerFactory;
        ICJTripService iCJTripService;
        ICJContextProvider iCJContextProvider;
        BulletContext bulletContext;
        IBulletContainer iBulletContainer;
        Uri currentUri;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        ALambdaS324S0300000_51 aLambdaS324S0300000_51 = new ALambdaS324S0300000_51(this, params, iReturn, 35);
        ContextProviderFactory contextProviderFactory = getContextProviderFactory();
        ICJContextProvider iCJContextProvider2 = null;
        if (contextProviderFactory != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null && (currentUri = iBulletContainer.getCurrentUri()) != null) {
            string = currentUri.toString();
        } else {
            string = null;
        }
        ContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
        if (contextProviderFactory2 != null && (bulletContext = (BulletContext) contextProviderFactory2.provideInstance(BulletContext.class)) != null) {
            bid = bulletContext.getBid();
        } else {
            bid = null;
        }
        ContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
        if (contextProviderFactory3 != null && (iCJContextProvider = (ICJContextProvider) contextProviderFactory3.provideInstance(ICJContextProvider.class)) != null) {
            iCJContextProvider2 = iCJContextProvider;
        } else {
            ContextProviderFactory contextProviderFactory4 = getContextProviderFactory();
            if (contextProviderFactory4 != null && (bulletCardView = (BulletCardView) contextProviderFactory4.provideInstance(BulletContainerView.class)) != null && (providerFactory = bulletCardView.getProviderFactory()) != null) {
                iCJContextProvider2 = (ICJContextProvider) providerFactory.provideInstance(ICJContextProvider.class);
            }
        }
        if (Intrinsics.areEqual(bid, "cjpay") && (iCJTripService = (ICJTripService) CJServiceManagerKt.getCJService(ICJTripService.class)) != null && string != null && (!StringsKt__StringsKt.isBlank(string))) {
            ICJTripService.DefaultImpls.blockJSBInvoke$default(iCJTripService, string, iCJContextProvider2, aLambdaS324S0300000_51, null, 8, null);
        } else {
            aLambdaS324S0300000_51.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
    public final void onSuccess(SendAuth$Response response, String isAutoAuth) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str = this.c;
        String strRelease = "";
        if (str == null) {
            str = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str);
        eventJsonBuilderNewBuilder.addValuePair("type", "bullet_jsb");
        eventJsonBuilderNewBuilder.addValuePair("auto_auth", isAutoAuth);
        TerminalMonitor.monitorStatusRate("monitor_jsb_showOpenAuth", 0, eventJsonBuilderNewBuilder.build());
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ticket", response.authCode);
        String grantedPermissions = response.grantedPermissions;
        Intrinsics.checkNotNullExpressionValue(grantedPermissions, "grantedPermissions");
        String strRelease2 = "";
        for (String strRelease3 : StringsKt__StringsKt.split$default((CharSequence) grantedPermissions, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) {
            LocalAuthorizedScopesManager.LIZ.getValue();
            if (StringsKt__StringsJVMKt.startsWith$default(strRelease3, "openplatform.local.", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease2);
                if (!TextUtils.isEmpty(strRelease2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(',');
                    sb2.append(strRelease3);
                    strRelease3 = StringBuilderCache.release(sb2);
                }
                sb.append(strRelease3);
                strRelease2 = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                if (!TextUtils.isEmpty(strRelease)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(',');
                    sb4.append(strRelease3);
                    strRelease3 = StringBuilderCache.release(sb4);
                }
                sb3.append(strRelease3);
                strRelease = StringBuilderCache.release(sb3);
            }
        }
        jSONObject2.put("grant_permissions", strRelease);
        jSONObject2.put("grant_location_permissions", strRelease2);
        jSONObject.put("code", 1);
        jSONObject.put("response", jSONObject2);
        InterfaceC537170KvI interfaceC537170KvI = this.b;
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onRawSuccess(jSONObject);
        }
    }
}
