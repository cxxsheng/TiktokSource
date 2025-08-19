package com.bytedance.bdp.app.miniapp.business.security;

import X.InterfaceC475250Idc;
import android.webkit.ValueCallback;
import com.bytedance.bdp.app.miniapp.business.security.Policy;
import com.bytedance.bdp.app.miniapp.business.security.SecuritySensitiveWordCheck;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService;
import com.bytedance.bdp.app.miniapp.business.smartclient.PageFeatures;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS109S1300000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SecuritySensitiveWordCheck implements InterfaceC475250Idc {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(71));
    public final SensitiveService LIZIZ = (SensitiveService) BdpManager.getInst().getService(SensitiveService.class);
    public final BdpHostInfo LIZJ = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 55));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((SecuritySensitiveWordCheck$enablePremiumDetectCombo$2) new Function0<Boolean>() { // from class: com.bytedance.bdp.app.miniapp.business.security.SecuritySensitiveWordCheck$enablePremiumDetectCombo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson;
            JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_sensitive_detect");
            boolean z = false;
            if ((settings != null && settings.optInt("enable_premium_detect", 1) == 1) || ((settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_client_ai_lite_ab")) != null && settingJson.optBoolean("miniapp_premium_detect_combo"))) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(69));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(70));

    @Override // X.InterfaceC475250Idc
    public final String LIZ() {
        return "sensitive_word";
    }

    @Override // X.InterfaceC475250Idc
    public final void LIZIZ(final MiniAppContext appContext, final Map<String, ? extends Object> extraParams) {
        final AppbrandSinglePage appbrandSinglePage;
        final Policy policy;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        if (!((Boolean) this.LJ.getValue()).booleanValue() && !this.LIZIZ.isServiceEnable()) {
            return;
        }
        Object obj = extraParams.get("page");
        if ((obj instanceof AppbrandSinglePage) && (appbrandSinglePage = (AppbrandSinglePage) obj) != null) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            Object obj2 = extraParams.get("policy");
            if (obj2 instanceof Policy) {
                policy = (Policy) obj2;
            } else {
                policy = null;
            }
            final FeatureCenterService featureCenterService = (FeatureCenterService) BdpManager.getInst().getService(FeatureCenterService.class);
            final String appId = appContext.getAppInfo().getAppId();
            final PageFeatures.PageFeature featureForPage = featureCenterService.getFeatureForPage(appId, appbrandSinglePage.getWebId());
            featureCenterService.getScriptFeature(appContext, appbrandSinglePage, "var jsonResult = { \"full_text\" : document.getElementsByTagName(\"*\")[0].getElementsByTagName(\"body\")[0].innerText }\njsonResult\n", new ValueCallback() { // from class: X.0Ics
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj3) {
                    final String str = (String) obj3;
                    final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("提取文本耗时 ");
                    sb.append(jCurrentTimeMillis2);
                    BdpLogger.d("SecuritySensitiveWordCheck", StringBuilderCache.release(sb));
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    Chain<N> chainJoin = Chain.Companion.create().join(new ALambdaS109S1300000_11(appId, appbrandSinglePage, featureCenterService, appContext, 3));
                    chainJoin.runOnIO();
                    final AppbrandSinglePage appbrandSinglePage2 = appbrandSinglePage;
                    final SecuritySensitiveWordCheck securitySensitiveWordCheck = this;
                    final String str2 = appId;
                    final MiniAppContext miniAppContext = appContext;
                    final Policy policy2 = policy;
                    final Map<String, Object> map = extraParams;
                    final PageFeatures.PageFeature pageFeature = featureForPage;
                    chainJoin.map(new Function2<Flow, String, Unit>() { // from class: com.bytedance.bdp.app.miniapp.business.security.SecuritySensitiveWordCheck$check$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:45:0x01c1  */
                        /* JADX WARN: Removed duplicated region for block: B:53:0x027b  */
                        /* JADX WARN: Removed duplicated region for block: B:56:0x028d  */
                        /* JADX WARN: Removed duplicated region for block: B:57:0x02a0  */
                        @Override // kotlin.jvm.functions.Function2
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.bdp.appbase.chain.Flow r24, java.lang.String r25) throws org.json.JSONException, java.lang.InterruptedException {
                            /*
                                Method dump skipped, instructions count: 692
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.business.security.SecuritySensitiveWordCheck$check$1$2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                        }
                    }).start();
                }
            }, true);
        }
    }
}
