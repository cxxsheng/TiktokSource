package com.ss.android.ugc.aweme.bullet.initialize;

import X.C1542610q8W;
import X.C555301zI;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.anniex.ability.service.IAnnieXPropsProvider;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.bullet.BulletHostProxy;
import com.ss.android.ugc.aweme.bullet.api.IBulletHostProxy;
import com.ss.android.ugc.aweme.bullet.utils.JsonExtKt;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.language.RegionHelper;
import com.ss.android.ugc.aweme.local.LocaleBusinessUtils;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class DefaultAnnieXPropsProvider extends BaseBulletService implements IAnnieXPropsProvider {
    public final boolean a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public DefaultAnnieXPropsProvider() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        this.a = ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXPropsProvider
    public final Map<String, Object> getAppCommonProps(String bid, KitType kitType) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        linkedHashMap.put("channel", appContextManager.getChannel());
        linkedHashMap.put("aid", Integer.valueOf(appContextManager.getAppId()));
        linkedHashMap.put("appName", appContextManager.getAppName());
        linkedHashMap.put("appVersion", appContextManager.getBussinessVersionName());
        linkedHashMap.put("updateVersionCode", String.valueOf(appContextManager.getUpdateVersionCode()));
        String currentRegionCode = RegionHelper.getCurrentRegionCode();
        Intrinsics.checkNotNullExpressionValue(currentRegionCode, "getCurrentRegionCode(...)");
        linkedHashMap.put("region", currentRegionCode);
        String serverDeviceId = TeaAgent.getServerDeviceId();
        Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
        linkedHashMap.put("deviceId", serverDeviceId);
        boolean zIsPad = PadCommonServiceImpl.LIZJ().isPad();
        linkedHashMap.put("isPad", Integer.valueOf(zIsPad ? 1 : 0));
        linkedHashMap.put("is_pad", Integer.valueOf(zIsPad ? 1 : 0));
        Float fLIZ = C555301zI.LIZ();
        if (fLIZ != null) {
            linkedHashMap.put("deviceScore", Float.valueOf(fLIZ.floatValue()));
        }
        if (this.a) {
            linkedHashMap.put("lifesdk_app_id", "505741");
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXPropsProvider
    public final Map<String, Object> getPageCommonProps(String bid, KitType kitType) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Locale currentLocale = LocaleBusinessUtils.getCurrentLocale();
        String language = currentLocale.getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        linkedHashMap.put("appLang", language);
        String string = currentLocale.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        linkedHashMap.put("language", string);
        linkedHashMap.put("appLanguage", "zh-Hans");
        String language2 = LocaleBusinessUtils.getCurrentSystemLocale().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language2, "getLanguage(...)");
        linkedHashMap.put("lang", language2);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPageCommonProps appTheme : ");
        sb.append(TiktokSkinHelper.currentSkinName());
        hybridLogger.i("AnnieX", StringBuilderCache.release(sb), null, null);
        String strCurrentSkinName = TiktokSkinHelper.currentSkinName();
        Intrinsics.checkNotNullExpressionValue(strCurrentSkinName, "currentSkinName(...)");
        linkedHashMap.put("appTheme", strCurrentSkinName);
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null) {
            FontMode fontMode = iLargeFontModeServiceLIZ.getFontMode();
            linkedHashMap.put("font_scale", Float.valueOf(fontMode.getFontScale()));
            linkedHashMap.put("fontScale", Float.valueOf(fontMode.getFontScale()));
            linkedHashMap.put("viewZoom", Float.valueOf(fontMode.getViewZoom()));
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXPropsProvider
    public final Map<String, Object> getPropsByActivity(String bid, KitType kitType, Context context) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        if (Intrinsics.areEqual(bid, "webcast")) {
            Map<String, Object> pageGlobalPropsByActivity = GlobalPropsHelper.INSTANCE.getPageGlobalPropsByActivity(context);
            if (pageGlobalPropsByActivity != null) {
                Object obj = pageGlobalPropsByActivity.get("statusBarHeight");
                Object obj2 = pageGlobalPropsByActivity.get("screenWidth");
                Object obj3 = pageGlobalPropsByActivity.get("screenHeight");
                Object obj4 = pageGlobalPropsByActivity.get("safeAreaHeight");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(pageGlobalPropsByActivity);
                if (obj != null) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    Integer num = (Integer) obj;
                    linkedHashMap.put("statusBarHeight", Float.valueOf(num.intValue()));
                    linkedHashMap.put("status_bar_height", Float.valueOf(num.intValue()));
                }
                if (obj2 != null) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    linkedHashMap.put("screenWidth", Float.valueOf(((Integer) obj2).intValue()));
                }
                if (obj3 != null) {
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                    linkedHashMap.put("screenHeight", Float.valueOf(((Integer) obj3).intValue()));
                }
                if (obj4 != null) {
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                    linkedHashMap.put("safeAreaHeight", Float.valueOf(((Integer) obj4).intValue()));
                }
                return linkedHashMap;
            }
            return null;
        }
        return GlobalPropsHelper.INSTANCE.getPageGlobalPropsByActivity(context);
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXPropsProvider
    public final Map<String, Object> getPageDynamicProps(String bid, KitType kitType, Uri uri, String str) {
        IBulletHostProxy iBulletHostProxyLIZ;
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        Intrinsics.checkNotNullParameter(uri, "uri");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!Intrinsics.areEqual(bid, "webcast") && IMExtensionsKt.isNonNullOrEmpty(uri.getQueryParameter("ab_params")) && (iBulletHostProxyLIZ = BulletHostProxy.LIZ()) != null) {
            String string = uri.toString();
            if (string == null) {
                string = "";
            }
            JSONObject allABValues = iBulletHostProxyLIZ.getAllABValues(string);
            if (allABValues != null) {
                linkedHashMap.put("abParams", JsonExtKt.toMap(allABValues));
            }
        }
        C1542610q8W.LIZ.getClass();
        linkedHashMap.put("storageValues", C1542610q8W.LIZIZ(uri));
        C1542610q8W.LIZLLL(uri, linkedHashMap);
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            linkedHashMap.put("isLogin", Integer.valueOf(iAccountUserServiceUserService.isLogin() ? 1 : 0));
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPageDynamicProps appTheme : ");
        sb.append(TiktokSkinHelper.currentSkinName());
        hybridLogger.i("AnnieX", StringBuilderCache.release(sb), null, null);
        String strCurrentSkinName = TiktokSkinHelper.currentSkinName();
        Intrinsics.checkNotNullExpressionValue(strCurrentSkinName, "currentSkinName(...)");
        linkedHashMap.put("appTheme", strCurrentSkinName);
        String strCurrentSkinName2 = TiktokSkinHelper.currentSkinName();
        Intrinsics.checkNotNullExpressionValue(strCurrentSkinName2, "currentSkinName(...)");
        linkedHashMap.put("appTheme", strCurrentSkinName2);
        linkedHashMap.put("isTeenMode", Integer.valueOf(TeenModeServiceProxy.INSTANCE.isTeenModeON() ? 1 : 0));
        return linkedHashMap;
    }
}
