package com.bytedance.bdp.app.miniapp.pkg.config;

import android.app.Application;
import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.tt.miniapp.PluginManager;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AppConfig {
    public static final Lazy<HashMap<String, List<String>>> LJJIL = LazyKt__LazyJVMKt.lazy((AppConfig$Companion$sReplaceKeyPartWithExtMap$2) new Function0<HashMap<String, List<? extends String>>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.config.AppConfig$Companion$sReplaceKeyPartWithExtMap$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashMap<String, List<? extends String>> invoke() {
            HashMap<String, List<? extends String>> map = new HashMap<>();
            map.put("tabBar", CollectionsKt__CollectionsKt.arrayListOf("list"));
            return map;
        }
    });
    public final JSONObject LIZ;
    public final MiniAppMetaInfo LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public final ArrayList<String> LJ;
    public final ConcurrentHashMap<String, AppConfig> LJFF;
    public TabBar LJI;
    public JSONObject LJII;
    public final String LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final ConcurrentHashMap<String, PathConfig> LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public final Lazy LJJIFFI;
    public final Lazy LJJII;
    public final Lazy LJJIII;
    public final Lazy LJJIIJ;
    public final Lazy LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public final Lazy LJJIIZI;
    public final Lazy LJJIJ;
    public final Lazy LJJIJIIJI;
    public final Lazy LJJIJIIJIL;
    public final Object LJJIJIL;
    public Map<String, MiniAppMetaInfo> LJJIJL;
    public final Lazy LJJIJLIJ;
    public final JSONObject appConfigJson;
    public final String pluginName;

    public final ArrayList<String> LIZ() {
        return (ArrayList) this.LJIIIZ.getValue();
    }

    public final RefererPolicy LIZJ() {
        return (RefererPolicy) this.LJJIJIIJIL.getValue();
    }

    public final List<String> LIZLLL() {
        Object value = this.LJIIJJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-skeletonPaths>(...)");
        return (List) value;
    }

    public final ConcurrentHashMap<String, ArrayList<String>> getAllWhiteDomains() {
        return (ConcurrentHashMap) this.LJIILLIIL.getValue();
    }

    public final AuthorizeDescription getAuthorizeDescription() {
        return (AuthorizeDescription) this.LJJIIJ.getValue();
    }

    public final boolean getCookieConfigEnableStore() {
        return ((Boolean) this.LJJIII.getValue()).booleanValue();
    }

    public final String getEntryPath() {
        return (String) this.LJIIJ.getValue();
    }

    public final Window getGlobalWindow() {
        return (Window) this.LJIJ.getValue();
    }

    public final LaunchApp getLaunchApp() {
        return (LaunchApp) this.LJJIIJZLJL.getValue();
    }

    public final JSONObject getLiveConfig() {
        return (JSONObject) this.LJJIJIIJI.getValue();
    }

    public final Set<String> getNaviToAppList() {
        Object value = this.LJIIZILJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-naviToAppList>(...)");
        return (Set) value;
    }

    public final NetworkTimeout getNetworkTimeout() {
        return (NetworkTimeout) this.LJJIIZ.getValue();
    }

    public final JSONObject getPrefetchRules() {
        return (JSONObject) this.LJJIJ.getValue();
    }

    public final String getScreenOrientation() {
        return (String) this.LJJ.getValue();
    }

    public final List<SubPackageItem> getSubPackageConfigList() {
        Object value = this.LJIILIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-subPackageConfigList>(...)");
        return (List) value;
    }

    public final TabBar getTabBar() {
        JSONObject jSONObjectOptJSONObject;
        TabBar tabBar = this.LJI;
        if (tabBar != null) {
            return tabBar;
        }
        JSONObject appConfigJson = this.appConfigJson;
        JSONObject jSONObject = this.LIZ;
        Intrinsics.checkNotNullParameter(appConfigJson, "appConfigJson");
        JSONObject jSONObjectOptJSONObject2 = appConfigJson.optJSONObject("tabBar");
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("tabBar");
        } else {
            jSONObjectOptJSONObject = null;
        }
        TabBar tabBar2 = new TabBar((JSONObject) AppConfigParser.LIZLLL("tabBar", jSONObjectOptJSONObject2, "tabBar", jSONObjectOptJSONObject));
        this.LJI = tabBar2;
        return tabBar2;
    }

    public final Chain<Map<String, MiniAppMetaInfo>> loadNaviAppsMetaTask() {
        Map<String, MiniAppMetaInfo> map = this.LJJIJL;
        if (map != null) {
            return Chain.Companion.simple(map);
        }
        if (getNaviToAppList().isEmpty()) {
            Map<String, MiniAppMetaInfo> it = Collections.emptyMap();
            this.LJJIJL = it;
            Chain.Companion companion = Chain.Companion;
            Intrinsics.checkNotNullExpressionValue(it, "it");
            return companion.simple(it);
        }
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it2 = getNaviToAppList().iterator();
        while (it2.hasNext()) {
            jSONArray.put(it2.next());
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.lock(this.LJJIJIL);
        Chain<Map<String, MiniAppMetaInfo>> map2 = chainCreate.map(new Function2<Flow, Object, Map<String, ? extends MiniAppMetaInfo>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.config.AppConfig.loadNaviAppsMetaTask.4
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Map<String, ? extends MiniAppMetaInfo> invoke(Flow flow, Object obj) {
                Flow map3 = flow;
                Intrinsics.checkNotNullParameter(map3, "$this$map");
                return AppConfig.this.LJJIJL;
            }
        }).nullJoin(new ALambdaS587S0200000_11(hostApplication, jSONArray, 51)).map(new Function2<Flow, Map<String, MiniAppMetaInfo>, Map<String, MiniAppMetaInfo>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.config.AppConfig.loadNaviAppsMetaTask.6
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Map<String, MiniAppMetaInfo> invoke(Flow flow, Map<String, MiniAppMetaInfo> map3) {
                Flow map4 = flow;
                Map<String, MiniAppMetaInfo> mapEmptyMap = map3;
                Intrinsics.checkNotNullParameter(map4, "$this$map");
                if (mapEmptyMap == null) {
                    mapEmptyMap = Collections.emptyMap();
                }
                AppConfig.this.LJJIJL = mapEmptyMap;
                return mapEmptyMap;
            }
        });
        map2.unlock(this.LJJIJIL);
        return map2;
    }

    public final void LJI() {
        Window window;
        Window window2;
        Window window3;
        TabBar tabBar = getTabBar();
        tabBar.LIZ();
        tabBar.getColor();
        tabBar.getSelectedColor();
        tabBar.getBorderStyle();
        tabBar.getBackgroundColor();
        tabBar.getTabs();
        LIZ();
        getEntryPath();
        for (SubPackageItem subPackageItem : getSubPackageConfigList()) {
            subPackageItem.getRoot();
            subPackageItem.getName();
            ((Boolean) subPackageItem.LIZLLL.getValue()).booleanValue();
            Intrinsics.checkNotNullExpressionValue(subPackageItem.LJ.getValue(), "<get-pages>(...)");
        }
        Object value = this.LJIILJJIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-preloadRuleMap>(...)");
        Iterator it = ((Map) value).entrySet().iterator();
        while (it.hasNext()) {
            PreloadRuleItem preloadRuleItem = (PreloadRuleItem) ((Map.Entry) it.next()).getValue();
            ((Boolean) preloadRuleItem.LIZIZ.getValue()).booleanValue();
            Intrinsics.checkNotNullExpressionValue(preloadRuleItem.LIZJ.getValue(), "<get-packages>(...)");
        }
        getAllWhiteDomains();
        getNaviToAppList();
        Window globalWindow = getGlobalWindow();
        globalWindow.LIZJ();
        globalWindow.LIZLLL();
        Boolean bool = (Boolean) globalWindow.LJI.getValue();
        if (bool != null || ((window3 = globalWindow.LIZJ) != null && (bool = (Boolean) window3.LJI.getValue()) != null)) {
            bool.booleanValue();
        }
        globalWindow.navigationBarBackgroundColor();
        globalWindow.navigationBarTextStyle();
        globalWindow.navigationBarTitleText();
        globalWindow.enablePullDownRefresh();
        globalWindow.backgroundColor();
        globalWindow.backgroundTextStyle();
        globalWindow.navigationStyle();
        globalWindow.LJ();
        globalWindow.disableScroll();
        globalWindow.disableSwipeBack();
        globalWindow.showFavoriteIcon();
        globalWindow.transparentTitle();
        if (globalWindow.LJIJJLI.getValue() == null && (window2 = globalWindow.LIZJ) != null) {
            window2.LJIJJLI.getValue();
        }
        globalWindow.LIZ();
        if (globalWindow.LJJI.getValue() == null && (window = globalWindow.LIZJ) != null) {
            window.LJJI.getValue();
        }
        Intrinsics.checkNotNullExpressionValue(this.LJIL.getValue(), "<get-redirectMap>(...)");
        getLaunchApp();
        getNetworkTimeout();
        this.LJJIIZI.getValue();
        getPrefetchRules();
        getLiveConfig();
    }

    public final boolean hasAddedPluginConfig(String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        return this.LJFF.contains(pluginName);
    }

    public final AppConfig LJ(String pluginId) {
        Chain<AppConfig> chainLJIILIIL;
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        AppConfig orNull = this.LJFF.get(pluginId);
        if (orNull == null) {
            MiniAppMetaInfo miniAppMetaInfo = this.LIZIZ;
            if (miniAppMetaInfo != null && (chainLJIILIIL = miniAppMetaInfo.LJIILIIL(pluginId)) != null && (orNull = chainLJIILIIL.getOrNull()) != null) {
                addPluginConfig(orNull);
            } else {
                return null;
            }
        }
        return orNull;
    }

    public final boolean LJFF(String pagePath) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        JSONObject jSONObjectOptJSONObject3 = this.appConfigJson.optJSONObject("global");
        if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("prelaunch")) == null || jSONObjectOptJSONObject.optInt("enable", 0) != 0) {
            return true;
        }
        JSONObject jSONObjectOptJSONObject4 = ((JSONObject) this.LJIJI.getValue()).optJSONObject(pagePath);
        if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject4.optJSONObject("prelaunch")) != null && jSONObjectOptJSONObject2.optInt("enable", 0) == 1) {
            return true;
        }
        return false;
    }

    public final String getMenuBarTheme(String defaultVal) {
        Intrinsics.checkNotNullParameter(defaultVal, "defaultVal");
        String str = (String) this.LJJI.getValue();
        if (str != null && str.length() != 0) {
            String str2 = (String) this.LJJI.getValue();
            Intrinsics.checkNotNull(str2);
            return str2;
        }
        return defaultVal;
    }

    public final AppConfig LIZIZ(String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        AppConfig appConfig = this.LJFF.get(pluginName);
        if (appConfig == null) {
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
            appConfig = (AppConfig) PluginSources.loadFileDaoAndCached(hostApplication, pluginName, TriggerType.start_page).join(AFLambdaS424S0000000_11.get$arr$(53)).getOrNull();
            if (appConfig != null) {
                addPluginConfig(appConfig);
            } else {
                return null;
            }
        }
        return appConfig;
    }

    public final void addPluginConfig(AppConfig pluginConfig) {
        String str;
        Intrinsics.checkNotNullParameter(pluginConfig, "pluginConfig");
        if (this.pluginName != null || (str = pluginConfig.pluginName) == null || this.LJFF.putIfAbsent(str, pluginConfig) != null) {
            return;
        }
        for (Map.Entry<String, ArrayList<String>> entry : pluginConfig.getAllWhiteDomains().entrySet()) {
            ArrayList<String> arrayList = getAllWhiteDomains().get(entry.getKey());
            if (arrayList != null) {
                arrayList.addAll(entry.getValue());
            } else {
                getAllWhiteDomains().put(entry.getKey(), new ArrayList<>(entry.getValue()));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3 A[PHI: r2
      0x00a3: PHI (r2v2 com.bytedance.bdp.app.miniapp.pkg.config.PathConfig) = (r2v1 com.bytedance.bdp.app.miniapp.pkg.config.PathConfig), (r2v3 com.bytedance.bdp.app.miniapp.pkg.config.PathConfig) binds: [B:33:0x0089, B:35:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.app.miniapp.pkg.config.PathConfig getPathConfig(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = r5.pluginName
            r4 = 0
            if (r0 != 0) goto L36
            com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo r0 = r5.LIZIZ
            if (r0 == 0) goto L25
            com.tt.miniapp.PluginManager$PluginEntry r2 = r0.LJIILJJIL(r6)
            if (r2 == 0) goto L25
            java.lang.String r0 = r2.id
            com.bytedance.bdp.app.miniapp.pkg.config.AppConfig r1 = r5.LJ(r0)
            if (r1 == 0) goto L24
            java.lang.String r0 = r2.getXPluginPath()
            com.bytedance.bdp.app.miniapp.pkg.config.PathConfig r4 = r1.getPathConfig(r0)
        L24:
            return r4
        L25:
            java.lang.String r0 = com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager.getPluginName(r6)
            if (r0 == 0) goto L36
            com.bytedance.bdp.app.miniapp.pkg.config.AppConfig r0 = r5.LIZIZ(r0)
            if (r0 == 0) goto L35
            com.bytedance.bdp.app.miniapp.pkg.config.PathConfig r4 = r0.getPathConfig(r6)
        L35:
            return r4
        L36:
            boolean r0 = com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager.LJIILL(r6)
            if (r0 == 0) goto L44
            com.bytedance.bdp.app.miniapp.industrysdk.IndustrySdkDao r0 = com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager.getCurIndustrySdkDao()
            java.lang.String r6 = r0.LJ(r6)
        L44:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.bdp.app.miniapp.pkg.config.PathConfig> r0 = r5.LJIJJLI
            java.lang.Object r0 = r0.get(r6)
            com.bytedance.bdp.app.miniapp.pkg.config.PathConfig r0 = (com.bytedance.bdp.app.miniapp.pkg.config.PathConfig) r0
            if (r0 == 0) goto L4f
            return r0
        L4f:
            kotlin.Lazy r0 = r5.LJIJI
            java.lang.Object r0 = r0.getValue()
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            org.json.JSONObject r3 = r0.optJSONObject(r6)
            if (r3 != 0) goto L5e
            return r4
        L5e:
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 24
            if (r1 < r0) goto L81
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.bdp.app.miniapp.pkg.config.PathConfig> r1 = r5.LJIJJLI
            X.0IVT r0 = new X.0IVT
            r0.<init>()
            java.lang.Object r3 = r1.computeIfAbsent(r6, r0)
            com.bytedance.bdp.app.miniapp.pkg.config.PathConfig r3 = (com.bytedance.bdp.app.miniapp.pkg.config.PathConfig) r3
        L71:
            java.lang.String r0 = "fun getPathConfig(path: …  return pathConfig\n    }"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            kotlin.jvm.internal.ALambdaS842S0100000_11 r1 = new kotlin.jvm.internal.ALambdaS842S0100000_11
            r0 = 122(0x7a, float:1.71E-43)
            r1.<init>(r3, r0)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.execute(r1)
            return r3
        L81:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.bdp.app.miniapp.pkg.config.PathConfig> r0 = r5.LJIJJLI
            java.lang.Object r2 = r0.get(r6)
            com.bytedance.bdp.app.miniapp.pkg.config.PathConfig r2 = (com.bytedance.bdp.app.miniapp.pkg.config.PathConfig) r2
            if (r2 != 0) goto La3
            com.bytedance.bdp.app.miniapp.pkg.config.PathConfig r2 = new com.bytedance.bdp.app.miniapp.pkg.config.PathConfig
            java.lang.String r1 = r5.LJIIIIZZ
            java.lang.String r0 = "hostAppName"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo r0 = r5.LIZIZ
            r2.<init>(r1, r5, r0, r3)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.bdp.app.miniapp.pkg.config.PathConfig> r0 = r5.LJIJJLI
            java.lang.Object r3 = r0.putIfAbsent(r6, r2)
            com.bytedance.bdp.app.miniapp.pkg.config.PathConfig r3 = (com.bytedance.bdp.app.miniapp.pkg.config.PathConfig) r3
            if (r3 != 0) goto L71
        La3:
            r3 = r2
            goto L71
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.pkg.config.AppConfig.getPathConfig(java.lang.String):com.bytedance.bdp.app.miniapp.pkg.config.PathConfig");
    }

    public final boolean isPagePathValid(String path) {
        String extend;
        PluginManager.PluginEntry pluginEntryLJIILJJIL;
        PluginManager.PluginEntry pluginEntryLJIILJJIL2;
        Intrinsics.checkNotNullParameter(path, "path");
        ArrayList<String> arrayList = this.LJ;
        if (arrayList != null && arrayList.contains(path)) {
            return true;
        }
        MiniAppMetaInfo miniAppMetaInfo = this.LIZIZ;
        if (miniAppMetaInfo != null && (pluginEntryLJIILJJIL2 = miniAppMetaInfo.LJIILJJIL(path)) != null) {
            if (!Intrinsics.areEqual(pluginEntryLJIILJJIL2.id, this.pluginName)) {
                AppConfig appConfigLJ = LJ(pluginEntryLJIILJJIL2.id);
                if (appConfigLJ == null) {
                    return false;
                }
                return appConfigLJ.isPagePathValid(pluginEntryLJIILJJIL2.getXPluginPath());
            }
            return LIZ().contains(path);
        }
        String pluginName = PluginFileManager.getPluginName(path);
        if (pluginName != null && !Intrinsics.areEqual(pluginName, this.pluginName)) {
            AppConfig appConfigLIZIZ = LIZIZ(pluginName);
            if (appConfigLIZIZ == null) {
                return false;
            }
            return appConfigLIZIZ.isPagePathValid(path);
        }
        if (MiniAppIndustrySdkManager.LJIILL(pluginName)) {
            return LIZ().contains(MiniAppIndustrySdkManager.getCurIndustrySdkDao().LJ(path));
        }
        PathConfig pathConfig = getPathConfig(path);
        if (pathConfig != null && (extend = pathConfig.getExtend()) != null && extend.length() != 0) {
            MiniAppMetaInfo miniAppMetaInfo2 = this.LIZIZ;
            if (miniAppMetaInfo2 != null && (pluginEntryLJIILJJIL = miniAppMetaInfo2.LJIILJJIL(extend)) != null) {
                AppConfig appConfigLJ2 = LJ(pluginEntryLJIILJJIL.id);
                if (appConfigLJ2 == null) {
                    return false;
                }
                return appConfigLJ2.isPagePathValid(pluginEntryLJIILJJIL.getXPluginPath());
            }
            String pluginName2 = PluginFileManager.getPluginName(extend);
            if (pluginName2 != null && pluginName2.length() != 0) {
                AppConfig appConfigLIZIZ2 = LIZIZ(pluginName2);
                if (appConfigLIZIZ2 == null) {
                    return false;
                }
                return appConfigLIZIZ2.isPagePathValid(extend);
            }
            return LIZ().contains(extend);
        }
        return LIZ().contains(path);
    }

    public AppConfig(JSONObject appConfigJson, JSONObject jSONObject, String str, MiniAppMetaInfo miniAppMetaInfo) {
        Intrinsics.checkNotNullParameter(appConfigJson, "appConfigJson");
        this.appConfigJson = appConfigJson;
        this.LIZ = jSONObject;
        this.pluginName = str;
        this.LIZIZ = miniAppMetaInfo;
        ArrayList<String> arrayList = null;
        if (miniAppMetaInfo != null && (!miniAppMetaInfo.LJII().isEmpty())) {
            arrayList = new ArrayList<>(miniAppMetaInfo.LJII().keySet());
        }
        this.LJ = arrayList;
        this.LJFF = new ConcurrentHashMap<>();
        this.LJIIIIZZ = BdpAppInfoUtil.getInstance().getAppName();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 130));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, BuildConfig.VERSION_CODE));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 139));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 138));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 140));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 133));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 142));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new Function0<ConcurrentHashMap<String, ArrayList<String>>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.config.AppConfig$allWhiteDomains$2
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ConcurrentHashMap<String, ArrayList<String>> invoke() {
                ConcurrentHashMap<String, ArrayList<String>> concurrentHashMap = new ConcurrentHashMap<>();
                for (Map.Entry entry : ((Map) this.this$0.LJIILL.getValue()).entrySet()) {
                    concurrentHashMap.put(entry.getKey(), new ArrayList((Collection) entry.getValue()));
                }
                return concurrentHashMap;
            }
        });
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 128));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 123));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 117));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 136));
        this.LJIJJLI = new ConcurrentHashMap<>();
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 134));
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 137));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, NitaOptAB.OPEN_ALL));
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 119));
        this.LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 124));
        this.LJJIII = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 120));
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 118));
        this.LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 125));
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 129));
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 132));
        this.LJJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 131));
        this.LJJIJIIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 126));
        this.LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 135));
        this.LJJIJIL = new Object();
        this.LJJIJLIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 141));
    }
}
