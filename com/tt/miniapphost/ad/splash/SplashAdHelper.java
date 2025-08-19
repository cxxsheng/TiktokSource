package com.tt.miniapphost.ad.splash;

import X.InterfaceC496340JRt;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tt.miniapp.ad.SplashAdConfigHelper;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.ad.service.BdpAdDependService;
import com.tt.miniapp.settings.keys.Settings;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SplashAdHelper {
    public static final SplashAdHelper INSTANCE = new SplashAdHelper();
    public static final Lazy bdpSplashAdConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(642));
    public static volatile InterfaceC496340JRt cacheManager;
    public static HashSet<LaunchFromModal> launchFromConfigs;

    public static final class InitResult {
        public final String failReason;
        public final InterfaceC496340JRt manager;
        public final boolean success;

        public final InitResult copy(boolean z, InterfaceC496340JRt interfaceC496340JRt, String str) {
            return new InitResult(z, interfaceC496340JRt, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InitResult)) {
                return false;
            }
            InitResult initResult = (InitResult) obj;
            return this.success == initResult.success && Intrinsics.areEqual(this.manager, initResult.manager) && Intrinsics.areEqual(this.failReason, initResult.failReason);
        }

        public int hashCode() {
            int i = (this.success ? 1231 : 1237) * 31;
            InterfaceC496340JRt interfaceC496340JRt = this.manager;
            int iHashCode = (i + (interfaceC496340JRt == null ? 0 : interfaceC496340JRt.hashCode())) * 31;
            String str = this.failReason;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InitResult(success=");
            sb.append(this.success);
            sb.append(", manager=");
            sb.append(this.manager);
            sb.append(", failReason=");
            sb.append(this.failReason);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getFailReason() {
            return this.failReason;
        }

        public final InterfaceC496340JRt getManager() {
            return this.manager;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public InitResult(boolean z, InterfaceC496340JRt interfaceC496340JRt, String str) {
            this.success = z;
            this.manager = interfaceC496340JRt;
            this.failReason = str;
        }
    }

    private final JSONObject getBdpSplashAdConfig() {
        return (JSONObject) bdpSplashAdConfig$delegate.getValue();
    }

    private final HashSet<LaunchFromModal> getLaunchFromConfigs() {
        HashSet<LaunchFromModal> hashSet = launchFromConfigs;
        if (hashSet == null) {
            return initLaunchFromConfigs();
        }
        return hashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final HashSet<LaunchFromModal> initLaunchFromConfigs() {
        HashSet<LaunchFromModal> hashSet = new HashSet<>();
        try {
            Gson gson = new Gson();
            JSONArray jSONArrayOptJSONArray = getBdpSplashAdConfig().optJSONArray(Settings.BdpSplashAdConfig.LAUNCH_FROM_CONFIG.toString());
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        hashSet.add(gson.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), new TypeToken<LaunchFromModal>() { // from class: com.tt.miniapphost.ad.splash.SplashAdHelper$initLaunchFromConfigs$1$1$1
                        }.getType()));
                    }
                }
            } else {
                LaunchFromModal launchFromModal = new LaunchFromModal();
                launchFromModal.setEntranceForm(SetsKt__SetsKt.setOf((Object[]) new String[]{"solid_entrance", "desktop"}));
                launchFromModal.setEnterFormMerge(SetsKt__SetsKt.setOf((Object[]) new String[]{"homepage", "main_function", "sidebar_function", "desktopicon"}));
                launchFromModal.setEnterPositionBlockList(SetsKt__SetsKt.setOf((Object[]) new String[]{"search", "search_recommend"}));
                hashSet.add(launchFromModal);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.spl.spl55", "inlaufcon21", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initLaunchFromConfigs:");
            sb.append(e.getMessage());
            BdpLogger.e("SplashAdHelper", StringBuilderCache.release(sb));
        }
        launchFromConfigs = hashSet;
        return hashSet;
    }

    public final synchronized InitResult initSplashSdk(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC496340JRt interfaceC496340JRt = cacheManager;
        if (interfaceC496340JRt != null) {
            return new InitResult(true, interfaceC496340JRt, null);
        }
        BdpLogger.i("SplashAdHelper", "do init splash sdk");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        return (InitResult) chainCreate.map(new ALambdaS948S0100000_11(context, 665)).getOrThrow();
    }

    public final boolean canShowSplashAd(BdpAppContext mAppContext) {
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        if (!SplashAdConfigHelper.INSTANCE.getOpen()) {
            BdpLogger.i("SplashAdHelper", "disabled by settings");
            return false;
        }
        BdpAdDependService bdpAdDependService = (BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class);
        AdType adType = AdType.APP_OPEN_SCREEN;
        if (!bdpAdDependService.isSupportAd(mAppContext, adType)) {
            BdpLogger.i("SplashAdHelper", "isSupportAd is false");
            return false;
        }
        if (TextUtils.isEmpty(((AdContextService) mAppContext.getService(AdContextService.class)).getFirstValidAdUnitId(adType))) {
            BdpLogger.i("SplashAdHelper", "ad is closed");
            return false;
        }
        if (!launchFromAccess(mAppContext)) {
            BdpLogger.i("SplashAdHelper", "launchFromAccess is false");
            return false;
        }
        if (!((MiniAppStatusService) mAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
            return true;
        }
        BdpLogger.i("SplashAdHelper", "isLaunchWithFloatStyle");
        return false;
    }

    private final boolean launchFromAccess(BdpAppContext bdpAppContext) {
        String entranceForm;
        String enterFromMerge;
        HashSet<LaunchFromModal> launchFromConfigs2 = getLaunchFromConfigs();
        if (launchFromConfigs2.size() == 0) {
            return true;
        }
        SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        String enterPosition = null;
        if (schemeInfo != null) {
            entranceForm = schemeInfo.getEntranceForm();
            enterFromMerge = schemeInfo.getEnterFromMerge();
            enterPosition = schemeInfo.getEnterPosition();
        } else {
            entranceForm = null;
            enterFromMerge = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launchFromAccess current entranceForm:");
        sb.append(entranceForm);
        sb.append(",enterFromMerge:");
        sb.append(enterFromMerge);
        sb.append(",enterPosition:");
        sb.append(enterPosition);
        BdpLogger.d("SplashAdHelper", StringBuilderCache.release(sb));
        Iterator<LaunchFromModal> it = launchFromConfigs2.iterator();
        while (it.hasNext()) {
            LaunchFromModal next = it.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("launchFromAccess target entranceForm:");
            sb2.append(next.getEntranceForm());
            sb2.append(",enterFromMerge:");
            sb2.append(next.getEnterFormMerge());
            sb2.append(",enterPosition:");
            sb2.append(next.getEnterPosition());
            BdpLogger.d("SplashAdHelper", StringBuilderCache.release(sb2));
            if (next.getEntranceForm() != null) {
                Set<String> entranceForm2 = next.getEntranceForm();
                Intrinsics.checkNotNull(entranceForm2);
                if (!CollectionsKt___CollectionsKt.contains(entranceForm2, entranceForm)) {
                    BdpLogger.d("SplashAdHelper", "launchFromAccess entranceForm is false");
                }
            }
            if (next.getEnterFormMerge() != null) {
                Set<String> enterFormMerge = next.getEnterFormMerge();
                Intrinsics.checkNotNull(enterFormMerge);
                if (!CollectionsKt___CollectionsKt.contains(enterFormMerge, enterFromMerge)) {
                    BdpLogger.d("SplashAdHelper", "launchFromAccess enterFromMerge is false");
                }
            }
            if (next.getEnterPosition() != null) {
                Set<String> enterPosition2 = next.getEnterPosition();
                Intrinsics.checkNotNull(enterPosition2);
                if (!CollectionsKt___CollectionsKt.contains(enterPosition2, enterPosition)) {
                    BdpLogger.d("SplashAdHelper", "launchFromAccess enterPosition is false");
                }
            }
            Set<String> entranceFormBlockList = next.getEntranceFormBlockList();
            if (entranceFormBlockList != null && CollectionsKt___CollectionsKt.contains(entranceFormBlockList, entranceForm)) {
                BdpLogger.d("SplashAdHelper", "launchFromAccess entranceFormBlockList is true");
            } else {
                Set<String> enterFormMergeBlockList = next.getEnterFormMergeBlockList();
                if (enterFormMergeBlockList != null && CollectionsKt___CollectionsKt.contains(enterFormMergeBlockList, enterFromMerge)) {
                    BdpLogger.d("SplashAdHelper", "launchFromAccess enterFormMergeBlockList is true");
                } else {
                    Set<String> enterPositionBlockList = next.getEnterPositionBlockList();
                    if (enterPositionBlockList == null || !CollectionsKt___CollectionsKt.contains(enterPositionBlockList, enterPosition)) {
                        return true;
                    }
                    BdpLogger.d("SplashAdHelper", "launchFromAccess enterPositionBlockList is true");
                }
            }
        }
        return false;
    }
}
