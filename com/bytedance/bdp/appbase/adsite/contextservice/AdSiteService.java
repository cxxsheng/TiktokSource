package com.bytedance.bdp.appbase.adsite.contextservice;

import X.C21557919Ig;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.event.ICallHostEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteCallback;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppListener;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppManager;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteOpenListener;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdTrackUrlsHandler;
import com.bytedance.bdp.serviceapi.hostimpl.ad.BdpAdService;
import com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteDxppModel;
import com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteOpenModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdSiteService extends ContextService<BdpAppContext> {
    public static final C21557919Ig Companion = new Object() { // from class: X.19Ig
    };
    public final Lazy callHostEvent$delegate;
    public Boolean hasCreatedAdTrackUrlsHandler;
    public AdSiteDxppManager mDxppManager;
    public int pageType;

    public void onOpenAdLandPageLinks() {
    }

    public final int getPageType() {
        return this.pageType;
    }

    private final ICallHostEvent getCallHostEvent() {
        return (ICallHostEvent) this.callHostEvent$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        AdSiteDxppManager adSiteDxppManager = this.mDxppManager;
        if (adSiteDxppManager != null) {
            Intrinsics.checkNotNull(adSiteDxppManager);
            adSiteDxppManager.unsubscribeAppAds();
            this.mDxppManager = null;
        }
    }

    private final boolean hasAdTrackUrlsHandler() {
        boolean z;
        if (this.hasCreatedAdTrackUrlsHandler == null) {
            if (createAdTrackUrlsHandler() != null) {
                z = true;
            } else {
                z = false;
            }
            this.hasCreatedAdTrackUrlsHandler = Boolean.valueOf(z);
        }
        return Intrinsics.areEqual(this.hasCreatedAdTrackUrlsHandler, Boolean.TRUE);
    }

    public AdSiteDxppManager createAdSiteDxppManager() {
        BdpAdService bdpAdService = (BdpAdService) BdpManager.getInst().getService(BdpAdService.class);
        if (bdpAdService != null) {
            return bdpAdService.createAdSiteDxppManager();
        }
        return null;
    }

    public AdTrackUrlsHandler createAdTrackUrlsHandler() {
        BdpAdService bdpAdService = (BdpAdService) BdpManager.getInst().getService(BdpAdService.class);
        if (bdpAdService != null) {
            return bdpAdService.createAdTrackUrlsHandler();
        }
        return null;
    }

    public final JSONObject getAdParams() {
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            return schemeInfo.getAdParams();
        }
        return null;
    }

    public final boolean isSupportDxppManager() {
        if (this.mDxppManager == null) {
            this.mDxppManager = createAdSiteDxppManager();
        }
        if (this.mDxppManager != null) {
            return true;
        }
        return false;
    }

    public final void setPageType(int i) {
        this.pageType = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdSiteService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.pageType = 6;
        this.callHostEvent$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS307S0000000_11.get$arr$(176));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:5|(1:7)(1:18)|8|(1:10)(2:12|(3:14|(1:16)|17)(11:19|36|20|23|38|24|(1:28)|34|29|32|33))|11|36|20|23|38|24|(0)|34|29|32|33) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0098, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0099, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r12, "c.b.bd.app.ads4.con8.ads5", "senadl", "java/lang/NumberFormatException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.bdp.appbase.base.log.BdpLogger.e("AdSiteService", r12);
        r17 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ad, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ae, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, "c.b.bd.app.ads4.con8.ads5", "senadl", "java/lang/NumberFormatException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.bdp.appbase.base.log.BdpLogger.e("AdSiteService", r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c4, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c5, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.bd.app.ads4.con8.ads5", "senadl", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.bdp.appbase.base.log.BdpLogger.e("AdSiteService", r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean sendAdLog(org.json.JSONObject r23) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            r22 = this;
            java.lang.String r10 = "java/lang/NumberFormatException"
            java.lang.String r8 = "1"
            java.lang.String r7 = "senadl"
            java.lang.String r6 = "c.b.bd.app.ads4.con8.ads5"
            java.lang.String r0 = "params"
            r11 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.bytedance.bdp.appbase.base.event.ICallHostEvent r0 = r22.getCallHostEvent()
            r1 = 0
            if (r0 != 0) goto L17
            return r1
        L17:
            java.lang.String r0 = "tag"
            java.lang.String r15 = r11.optString(r0)
            java.lang.String r0 = "label"
            java.lang.String r16 = r11.optString(r0)
            java.lang.String r0 = "extParam"
            org.json.JSONObject r5 = r11.optJSONObject(r0)
            if (r5 == 0) goto L8e
            java.lang.String r0 = "category"
            java.lang.String r14 = r5.optString(r0)
        L31:
            java.lang.String r0 = "has_ad_info"
            boolean r0 = r11.optBoolean(r0, r1)
            java.lang.String r12 = "group_id"
            java.lang.String r4 = "log_extra"
            java.lang.String r3 = "AdSiteService"
            r2 = 1
            if (r0 == 0) goto L60
            java.lang.String r0 = "creative_id"
            java.lang.String r0 = r11.optString(r0)
            java.lang.String r1 = "params.optString(\"creative_id\")"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.String r1 = r11.optString(r4)
            java.lang.String r9 = "params.optString(\"log_extra\")"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r9)
            java.lang.String r12 = r11.optString(r12)
            java.lang.String r9 = "params.optString(\"group_id\")"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r9)
        L5d:
            r9 = r0
            r0 = r12
            goto L93
        L60:
            org.json.JSONObject r11 = r22.getAdParams()
            java.lang.String r0 = ""
            if (r11 == 0) goto L91
            java.lang.String r1 = "cid"
            java.lang.String r1 = r11.optString(r1)
            if (r1 == 0) goto L71
            r0 = r1
        L71:
            java.lang.String r1 = r11.optString(r4)
            java.lang.String r9 = "it.optString(\"log_extra\")"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r9)
            java.lang.String r12 = r11.optString(r12)
            java.lang.String r9 = "it.optString(\"group_id\")"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r9)
            java.lang.Object[] r11 = new java.lang.Object[r2]
            java.lang.String r13 = "getAdParams return null..."
            r9 = 0
            r11[r9] = r13
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r3, r11)
            goto L5d
        L8e:
            java.lang.String r14 = "umeng"
            goto L31
        L91:
            r9 = r0
            r1 = r0
        L93:
            long r17 = java.lang.Long.parseLong(r9)     // Catch: java.lang.NumberFormatException -> L98
            goto La6
        L98:
            r12 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r12, r6, r7, r10, r8)
            java.lang.Object[] r11 = new java.lang.Object[r2]
            r9 = 0
            r11[r9] = r12
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r3, r11)
            r17 = 0
        La6:
            r19 = 0
            long r17 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> Lad
            goto Lb9
        Lad:
            r9 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r6, r7, r10, r8)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r10 = 0
            r0[r10] = r9
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r3, r0)
        Lb9:
            if (r5 != 0) goto Lc0
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
        Lc0:
            r5.put(r4, r1)     // Catch: org.json.JSONException -> Lc4
            goto Ld2
        Lc4:
            r4 = move-exception
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r6, r7, r0, r8)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            r0 = 0
            r1[r0] = r4
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r3, r1)
        Ld2:
            com.bytedance.bdp.appbase.base.event.ICallHostEvent r13 = r22.getCallHostEvent()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13)
            java.lang.String r21 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r5)
            r0 = 1
            r13.sendEventV1(r14, r15, r16, r17, r19, r21)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.adsite.contextservice.AdSiteService.sendAdLog(org.json.JSONObject):boolean");
    }

    public final boolean sendLogV3(String event, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(event, "event");
        ICallHostEvent callHostEvent = getCallHostEvent();
        if (callHostEvent != null) {
            if (jSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            callHostEvent.sendEventV3Async(event, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return true;
        }
        return false;
    }

    public final boolean adTrackUrls(List<String> urls, JSONObject params) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(params, "params");
        if (isSupportDxppManager() && hasAdTrackUrlsHandler()) {
            AdSiteDxppManager adSiteDxppManager = this.mDxppManager;
            Intrinsics.checkNotNull(adSiteDxppManager);
            adSiteDxppManager.adTrackUrls(urls, params);
            return true;
        }
        return false;
    }

    public final void cancelDxppAd(AdSiteDxppModel model, AdSiteCallback<?> callback) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isSupportDxppManager()) {
            model.currentMicroAppId = getAppContext().getAppInfo().getAppId();
            AdSiteDxppManager adSiteDxppManager = this.mDxppManager;
            Intrinsics.checkNotNull(adSiteDxppManager);
            adSiteDxppManager.cancelDxppAd(model, callback);
            return;
        }
        callback.onFailure(-1, "not supported");
    }

    public final void dxppAd(AdSiteDxppModel model, AdSiteCallback<?> callback) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isSupportDxppManager()) {
            model.currentMicroAppId = getAppContext().getAppInfo().getAppId();
            AdSiteDxppManager adSiteDxppManager = this.mDxppManager;
            Intrinsics.checkNotNull(adSiteDxppManager);
            adSiteDxppManager.dxppAd(model, callback);
            return;
        }
        callback.onFailure(-1, "not supported");
    }

    public final void openAdLandPageLinks(AdSiteOpenModel model, AdSiteOpenListener listener) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (isSupportDxppManager()) {
            onOpenAdLandPageLinks();
            AdSiteDxppManager adSiteDxppManager = this.mDxppManager;
            Intrinsics.checkNotNull(adSiteDxppManager);
            adSiteDxppManager.openAdLandPageLinks(getAppContext().getCurrentActivity(), model, listener);
            return;
        }
        listener.onFailure();
    }

    public final void unsubscribeAppAd(AdSiteDxppModel model, AdSiteCallback<?> callback) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isSupportDxppManager()) {
            model.currentMicroAppId = getAppContext().getAppInfo().getAppId();
            AdSiteDxppManager adSiteDxppManager = this.mDxppManager;
            Intrinsics.checkNotNull(adSiteDxppManager);
            adSiteDxppManager.unsubscribeAppAd(model, callback);
            return;
        }
        callback.onFailure(-1, "not supported");
    }

    public final void subscribeAppAd(AdSiteDxppModel model, AdSiteDxppListener listener, AdSiteCallback<?> callback) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isSupportDxppManager()) {
            model.currentMicroAppId = getAppContext().getAppInfo().getAppId();
            AdSiteDxppManager adSiteDxppManager = this.mDxppManager;
            Intrinsics.checkNotNull(adSiteDxppManager);
            adSiteDxppManager.subscribeAppAd(model, listener, callback);
            return;
        }
        callback.onFailure(-1, "not supported");
    }

    public final boolean sendLogV1(String category, String tag, String label, long j, long j2, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        if (getCallHostEvent() == null) {
            return false;
        }
        ICallHostEvent callHostEvent = getCallHostEvent();
        Intrinsics.checkNotNull(callHostEvent);
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        callHostEvent.sendEventV1(category, tag, label, j, j2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return true;
    }
}
