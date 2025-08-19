package com.tt.miniapp.view.webcore;

import X.C483300Iqb;
import com.byted.cast.linkcommon.cybergarage.http.HTTP;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.defaults.map.BdpMapService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapphost.AppbrandHostConstants;
import com.tt.miniapphost.EventHelper;
import com.tt.miniapphost.util.JsonBuilder;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ComponentConfig {
    public String appId;
    public final HashMap<String, String> configMap;
    public String path;
    public final BaseWebView webView;
    public static final Companion Companion = new Companion();
    public static final Lazy<JSONObject> bdpComponentConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(286));
    public static final Lazy<Boolean> enableDebounce$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(290));
    public static final Lazy<Boolean> rollbackVideoStuckFix$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(298));
    public static final Lazy<Boolean> rollbackVideoSurfaceFix$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(299));
    public static final Lazy<Boolean> rollbackVideoSeekFix$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(297));
    public static final Lazy<Boolean> rollbackVideoBindSurfaceFix$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(296));
    public static final Lazy<Boolean> rollbackVideoSwitchSurfaceFix$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(300));
    public static final Lazy<Boolean> disableComponentApiOptimize$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(288));
    public static final Lazy<Boolean> videoAsync$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(303));
    public static final Lazy<Boolean> videoStateBugfix$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(305));
    public static final Lazy<Boolean> videoSeekDirtyReportBugfix$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(304));
    public static final Lazy<Boolean> rollbackBdAudioFix$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(295));
    public static final Lazy<Boolean> usingTranslationToMove$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(302));
    public static final Lazy<Boolean> mediaPlaybackRequiresUserGesture$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(294));
    public static final Lazy<Boolean> ignoreTextAreaOffsetWithoutKeyboard$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(293));
    public static final Lazy<JSONObject> ignoreRepeatedlyCreateRtc$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(292));
    public static final Lazy<Boolean> globalIgnoreRepeatedlyCreateRtc$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(291));
    public static final Lazy<ArrayList<String>> appListIgnoreRepeatedlyCreateRtc$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(285));
    public static final Lazy<HashSet<String>> enableAdLayoutFix$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(289));
    public static final Lazy<Boolean> supportDig11$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(301));
    public static final Lazy<JSONObject> digType$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(287));

    public static final class Component {
        public static final Component INSTANCE = new Component();
    }

    public static final class RenderType {
        public static final RenderType INSTANCE = new RenderType();
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getPath() {
        return this.path;
    }

    public final BaseWebView getWebView() {
        return this.webView;
    }

    public static final class Companion {
        public final String getInputRenderType(boolean z) {
            return z ? "new" : "web";
        }

        public final String getRenderType(boolean z, boolean z2) {
            return z ? "new" : z2 ? "web" : "old";
        }

        private final List<String> getAppListIgnoreRepeatedlyCreateRtc() {
            return ComponentConfig.appListIgnoreRepeatedlyCreateRtc$delegate.getValue();
        }

        private final JSONObject getDigType() {
            return ComponentConfig.digType$delegate.getValue();
        }

        private final boolean getGlobalIgnoreRepeatedlyCreateRtc() {
            return ComponentConfig.globalIgnoreRepeatedlyCreateRtc$delegate.getValue().booleanValue();
        }

        private final boolean getSupportDig11() {
            return ComponentConfig.supportDig11$delegate.getValue().booleanValue();
        }

        public final JSONObject getBdpComponentConfig() {
            return ComponentConfig.bdpComponentConfig$delegate.getValue();
        }

        public final boolean getDisableComponentApiOptimize() {
            return ComponentConfig.disableComponentApiOptimize$delegate.getValue().booleanValue();
        }

        public final HashSet<String> getEnableAdLayoutFix() {
            return ComponentConfig.enableAdLayoutFix$delegate.getValue();
        }

        public final boolean getEnableDebounce() {
            return ComponentConfig.enableDebounce$delegate.getValue().booleanValue();
        }

        public final JSONObject getIgnoreRepeatedlyCreateRtc() {
            return ComponentConfig.ignoreRepeatedlyCreateRtc$delegate.getValue();
        }

        public final boolean getIgnoreTextAreaOffsetWithoutKeyboard() {
            return ComponentConfig.ignoreTextAreaOffsetWithoutKeyboard$delegate.getValue().booleanValue();
        }

        public final boolean getMediaPlaybackRequiresUserGesture() {
            return ComponentConfig.mediaPlaybackRequiresUserGesture$delegate.getValue().booleanValue();
        }

        public final boolean getRollbackBdAudioFix() {
            return ComponentConfig.rollbackBdAudioFix$delegate.getValue().booleanValue();
        }

        public final boolean getRollbackVideoBindSurfaceFix() {
            return ComponentConfig.rollbackVideoBindSurfaceFix$delegate.getValue().booleanValue();
        }

        public final boolean getRollbackVideoSeekFix() {
            return ComponentConfig.rollbackVideoSeekFix$delegate.getValue().booleanValue();
        }

        public final boolean getRollbackVideoStuckFix() {
            return ComponentConfig.rollbackVideoStuckFix$delegate.getValue().booleanValue();
        }

        public final boolean getRollbackVideoSurfaceFix() {
            return ComponentConfig.rollbackVideoSurfaceFix$delegate.getValue().booleanValue();
        }

        public final boolean getRollbackVideoSwitchSurfaceFix() {
            return ComponentConfig.rollbackVideoSwitchSurfaceFix$delegate.getValue().booleanValue();
        }

        public final boolean getUsingTranslationToMove() {
            return ComponentConfig.usingTranslationToMove$delegate.getValue().booleanValue();
        }

        public final boolean getVideoAsync() {
            return ComponentConfig.videoAsync$delegate.getValue().booleanValue();
        }

        public final boolean getVideoSeekDirtyReportBugfix() {
            return ComponentConfig.videoSeekDirtyReportBugfix$delegate.getValue().booleanValue();
        }

        public final boolean getVideoStateBugfix() {
            return ComponentConfig.videoStateBugfix$delegate.getValue().booleanValue();
        }

        public final boolean shouldIgnoreRepeatedlyCreateRtc(String str) {
            if (!getGlobalIgnoreRepeatedlyCreateRtc() && !CollectionsKt___CollectionsKt.contains(getAppListIgnoreRepeatedlyCreateRtc(), str)) {
                return false;
            }
            return true;
        }

        public final boolean useSurfaceCamera(boolean z) {
            if (z && C483300Iqb.b.isFeatureSupport(5) && getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ENABLE_CAMERA_EMBED_MODE.toString(), true)) {
                return true;
            }
            return false;
        }

        public final boolean useSurfaceCanvas(boolean z) {
            if (z && getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ENABLE_CANVAS_EMBED_MODE.toString(), true)) {
                return true;
            }
            return false;
        }

        public final boolean useSurfaceInput(boolean z) {
            if (z && getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ENABLE_INPUT_EMBED_MODE.toString(), true)) {
                return true;
            }
            return false;
        }

        public final boolean useSurfaceLivePlayer(boolean z) {
            if (!z || !C483300Iqb.b.isFeatureSupport(7) || !getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ENABLE_LIVEPLAYER_EMBED_MODE.toString(), false)) {
                return false;
            }
            return true;
        }

        public final boolean useSurfaceMap(boolean z) {
            if (z && getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ENABLE_MAP_EMBED_MODE.toString(), true)) {
                return true;
            }
            return false;
        }

        public final boolean useSurfaceTextarea(boolean z) {
            if (z && getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ENABLE_TEXTAREA_EMBED_MODE.toString(), true)) {
                return true;
            }
            return false;
        }

        public final boolean useSurfaceVideo(boolean z) {
            if (z && C483300Iqb.b.isFeatureSupport(7) && getBdpComponentConfig().optBoolean(Settings.BdpComponentConfig.ENABLE_VIDEO_EMBED_MODE.toString(), true)) {
                return true;
            }
            return false;
        }

        private final String getDigTypeByAppId(String str) {
            List<String> listOptListString;
            JSONObject digType = getDigType();
            List<String> listOptListString2 = null;
            if (digType != null) {
                listOptListString2 = MiniAppSettingsHelper.optListString(digType, HTTP.VERSION);
            }
            if (listOptListString2 != null) {
                if (listOptListString2.contains("*") || listOptListString2.contains(str)) {
                    return HTTP.VERSION;
                }
                return "1.0";
            }
            JSONObject digType2 = getDigType();
            if (digType2 != null && (listOptListString = MiniAppSettingsHelper.optListString(digType2, "1.0")) != null && !listOptListString.contains("*") && !listOptListString.contains(str)) {
                return HTTP.VERSION;
            }
            return "1.0";
        }

        public final String getMapRenderType(boolean z) {
            boolean z2;
            BdpMapService bdpMapService = (BdpMapService) BdpManager.getInst().getService(BdpMapService.class);
            if (bdpMapService.support3DMap() && bdpMapService.use3DMap()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 || !z) {
                return "old";
            }
            return "new";
        }

        public final String getDigTypeByAppIdAndInitSandwich(String appId, NestWebView webview) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(webview, "webview");
            if (!getSupportDig11()) {
                return "1.0";
            }
            String digTypeByAppId = getDigTypeByAppId(appId);
            if (Intrinsics.areEqual(digTypeByAppId, HTTP.VERSION) && !webview.initSandWich()) {
                EventHelper.reportComponentError(null, "webview.initSandWich failed", "");
                return "1.0";
            }
            return digTypeByAppId;
        }
    }

    private final JSONObject parseConfigMapToJson() throws JSONException {
        JsonBuilder jsonBuilder = new JsonBuilder();
        for (Map.Entry<String, String> entry : this.configMap.entrySet()) {
            jsonBuilder.put(entry.getKey(), entry.getValue());
        }
        JSONObject jSONObjectBuild = jsonBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "jsonBuilder.build()");
        return jSONObjectBuild;
    }

    private final void checkRuleMatchedAndReplace() {
        JSONArray jSONArrayOptJSONArray = Companion.getBdpComponentConfig().optJSONArray(Settings.BdpComponentConfig.MATCH_RULES.toString());
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rules");
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("result");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null && checkRuleMatched(jSONObjectOptJSONObject)) {
                    BdpLogger.i("ComponentConfig", "match rule: ", jSONObject);
                    replaceDefaultResult(jSONObjectOptJSONObject2);
                }
            }
        }
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    private final boolean checkRuleMatched(JSONObject jSONObject) {
        if (isOptionMatch(jSONObject.optJSONArray("appId"), this.appId) && isOptionMatch(jSONObject.optJSONArray("model"), DevicesUtil.getModel()) && isOptionMatch(jSONObject.optJSONArray(Constants.PHONE_BRAND), DevicesUtil.getBrand()) && isOptionRexMatch(jSONObject.optJSONArray(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), this.path)) {
            return true;
        }
        return false;
    }

    private final void replaceDefaultResult(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "matchResult.keys()");
        while (itKeys.hasNext()) {
            String it = itKeys.next();
            String type = jSONObject.optString(it);
            if (Intrinsics.areEqual("new", type) && !this.webView.isEmbedModeEnabled()) {
                return;
            }
            HashMap<String, String> map = this.configMap;
            Intrinsics.checkNotNullExpressionValue(it, "it");
            Intrinsics.checkNotNullExpressionValue(type, "type");
            map.put(it, type);
        }
    }

    public final JSONObject getJsonConfig(BaseWebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (webView.isUseWebVideo()) {
            this.configMap.put(UGCMonitor.TYPE_VIDEO, "web");
        }
        if (webView.isUseWebLivePlayer()) {
            this.configMap.put("live-player", "web");
        }
        BdpLogger.i("ComponentConfig", "final component config: ", this.configMap);
        return parseConfigMapToJson();
    }

    public ComponentConfig(BaseWebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.webView = webView;
        HashMap<String, String> map = new HashMap<>();
        this.configMap = map;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, webViewId: ");
        sb.append(webView.webviewId);
        BdpLogger.i("ComponentConfig", StringBuilderCache.release(sb));
        Companion companion = Companion;
        map.put("input", companion.getInputRenderType(companion.useSurfaceInput(webView.isEmbedModeEnabled())));
        map.put("textarea", companion.getInputRenderType(companion.useSurfaceTextarea(webView.isEmbedModeEnabled())));
        map.put("camera", companion.getRenderType(companion.useSurfaceCamera(webView.isEmbedModeEnabled()), false));
        map.put("canvas", companion.getRenderType(companion.useSurfaceCanvas(webView.isEmbedModeEnabled()), false));
        map.put("map", companion.getMapRenderType(companion.useSurfaceMap(webView.isEmbedModeEnabled())));
        map.put(UGCMonitor.TYPE_VIDEO, companion.getRenderType(companion.useSurfaceVideo(webView.isEmbedModeEnabled()), false));
        map.put("live-player", companion.getRenderType(companion.useSurfaceLivePlayer(webView.isEmbedModeEnabled()), false));
        BdpLogger.i("ComponentConfig", "buildDefaultRenderType: ", map);
    }

    private final boolean isOptionMatch(JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return true;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(jSONArray.optString(i), str)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isOptionRexMatch(JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return true;
        }
        if (str == null) {
            return false;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArray.optString(i);
            Intrinsics.checkNotNullExpressionValue(strOptString, "options.optString(index)");
            if (new Regex(strOptString).matches(str)) {
                return true;
            }
        }
        return false;
    }

    public final void setUpEnv(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUpEnv, webViewId: ");
        sb.append(this.webView.webviewId);
        sb.append(", appId: ");
        sb.append(str);
        sb.append(", path: ");
        sb.append(str2);
        BdpLogger.i("ComponentConfig", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(this.appId, str) || Intrinsics.areEqual(this.path, str2)) {
            this.appId = str;
            this.path = str2;
            checkRuleMatchedAndReplace();
        }
    }
}
