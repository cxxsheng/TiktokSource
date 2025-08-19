package com.tt.miniapp;

import X.C0IX9;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.core.KernelInitFlag;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.XPluginPkgInfo;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.proto.plugin.PackageInfo;
import com.bytedance.unisus.uniservice.plugin.PluginInfo;
import com.coremedia.iso.boxes.MetaBox;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ttm.player.MediaPlayer;
import com.vivo.push.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS136S1100000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS484S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PluginManager {
    public static long checkBaseBundleVersion;
    public static Function0<Unit> dependInit;
    public static ExtraCacheData extraCacheData;
    public static final PluginManager INSTANCE = new PluginManager();
    public static final Lazy libraEnableGameEnginePlugin$delegate = LazyKt__LazyJVMKt.lazy((PluginManager$libraEnableGameEnginePlugin$2) new Function0<Boolean>() { // from class: com.tt.miniapp.PluginManager$libraEnableGameEnginePlugin$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("mgl_game_engine_plugin");
            if (settingJson != null && settingJson.optBoolean("enable", false)) {
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
    });
    public static final Lazy gameEnginePluginSettings$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(LivePhotoEditExperiments.DEFAULT));
    public static final Lazy enablePluginPredownload$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(499));
    public static final Lazy enableDomainSort$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(498));
    public static final Lazy libra$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(502));
    public static final Lazy curingEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(497));
    public static final Lazy curingConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(496));
    public static final Lazy hostConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(501));
    public static final Lazy libraAbEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(503));
    public static final Lazy preloadDependPlugins$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(506));
    public static final Lazy preDownloadCloudPlugins$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(BuildConfig.VERSION_CODE));
    public static final Lazy preDownloadIfNeeded$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(505));
    public static final Lazy pageTimelineSplitPointsSize$delegate = LazyKt__LazyJVMKt.lazy((PluginManager$pageTimelineSplitPointsSize$2) new Function0<Integer>() { // from class: com.tt.miniapp.PluginManager$pageTimelineSplitPointsSize$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            JSONObject libra = PluginManager.getLibra();
            int iOptInt = UserPublishActiveness.INVALID_VALUE;
            if (libra != null) {
                iOptInt = libra.optInt("ptl_split_points_size", UserPublishActiveness.INVALID_VALUE);
            }
            return Integer.valueOf(Math.max(1000, iOptInt));
        }
    });
    public static final Lazy preDownloadIfNeededExclude$delegate = LazyKt__LazyJVMKt.lazy((PluginManager$preDownloadIfNeededExclude$2) new Function0<Set<String>>() { // from class: com.tt.miniapp.PluginManager$preDownloadIfNeededExclude$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<String> invoke() {
            JSONArray jSONArrayOptJSONArray;
            JSONObject libra = PluginManager.getLibra();
            if (libra != null && (jSONArrayOptJSONArray = libra.optJSONArray("pre_download_if_needed_exclude")) != null) {
                HashSet hashSet = new HashSet();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    hashSet.add(jSONArrayOptJSONArray.optString(i));
                }
                return hashSet;
            }
            return Collections.emptySet();
        }
    });
    public static final Lazy cloudIndustrySdkPluginMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(495));
    public static final Lazy cloudCanDownloadPlugins$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(494));
    public static final AtomicBoolean initFlag = new AtomicBoolean(false);
    public static final Pattern rPluginPagePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(tt[0-9a-f]{16,})://([^?]+)");
    public static final Pattern rIndustryPagePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^bdp_industry_sdk(?:_sub)?/([^?]+)");

    @JvmStatic
    public static /* synthetic */ void getCheckBaseBundleVersion$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getCloudCanDownloadPlugins$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getCloudIndustrySdkPluginMap$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getCuringConfig$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getCuringEnable$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getDependInit$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEnableDomainSort$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEnablePluginPredownload$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getExtraCacheData$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getGameEnginePluginSettings$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getHostConfig$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getInitFlag$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLibra$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLibraAbEnable$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLibraEnableGameEnginePlugin$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPageTimelineSplitPointsSize$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPreDownloadCloudPlugins$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPreDownloadIfNeeded$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPreDownloadIfNeededExclude$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPreloadDependPlugins$annotations() {
    }

    public static final class ExtraCacheData {
        public final JSONObject data;
        public final long lastModifyMs;
        public final long length;

        private Object[] getObjects() {
            return new Object[]{Long.valueOf(this.lastModifyMs), Long.valueOf(this.length), this.data};
        }

        public final ExtraCacheData copy(long j, long j2, JSONObject data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new ExtraCacheData(j, j2, data);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ExtraCacheData) {
                return CheckNpe.checkEqual(((ExtraCacheData) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("PluginManager$ExtraCacheData:%s,%s,%s", getObjects());
        }

        public final JSONObject getData() {
            return this.data;
        }

        public final long getLastModifyMs() {
            return this.lastModifyMs;
        }

        public final long getLength() {
            return this.length;
        }

        public ExtraCacheData(long j, long j2, JSONObject data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.lastModifyMs = j;
            this.length = j2;
            this.data = data;
        }
    }

    public static final long getCheckBaseBundleVersion() {
        return checkBaseBundleVersion;
    }

    @JvmStatic
    public static final Chain<Boolean> clearDebugXPlugin() {
        return updateExtra(false, AFLambdaS362S0000000_9.get$arr$(634));
    }

    public static final Set<String> getCloudCanDownloadPlugins() {
        Object value = cloudCanDownloadPlugins$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-cloudCanDownloadPlugins>(...)");
        return (Set) value;
    }

    public static final JSONObject getCloudIndustrySdkPluginMap() {
        return (JSONObject) cloudIndustrySdkPluginMap$delegate.getValue();
    }

    public static final JSONObject getCuringConfig() {
        return (JSONObject) curingConfig$delegate.getValue();
    }

    public static final boolean getCuringEnable() {
        return ((Boolean) curingEnable$delegate.getValue()).booleanValue();
    }

    public static final boolean getEnableDomainSort() {
        return ((Boolean) enableDomainSort$delegate.getValue()).booleanValue();
    }

    public static final boolean getEnablePluginPredownload() {
        return ((Boolean) enablePluginPredownload$delegate.getValue()).booleanValue();
    }

    public static final JSONObject getGameEnginePluginSettings() {
        return (JSONObject) gameEnginePluginSettings$delegate.getValue();
    }

    public static final JSONObject getHostConfig() {
        return (JSONObject) hostConfig$delegate.getValue();
    }

    public static final JSONObject getLibra() {
        return (JSONObject) libra$delegate.getValue();
    }

    public static final boolean getLibraAbEnable() {
        return ((Boolean) libraAbEnable$delegate.getValue()).booleanValue();
    }

    public static final boolean getLibraEnableGameEnginePlugin() {
        return ((Boolean) libraEnableGameEnginePlugin$delegate.getValue()).booleanValue();
    }

    public static final int getPageTimelineSplitPointsSize() {
        return ((Number) pageTimelineSplitPointsSize$delegate.getValue()).intValue();
    }

    public static final boolean getPreDownloadCloudPlugins() {
        return ((Boolean) preDownloadCloudPlugins$delegate.getValue()).booleanValue();
    }

    public static final boolean getPreDownloadIfNeeded() {
        return ((Boolean) preDownloadIfNeeded$delegate.getValue()).booleanValue();
    }

    public static final Set<String> getPreDownloadIfNeededExclude() {
        Object value = preDownloadIfNeededExclude$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-preDownloadIfNeededExclude>(...)");
        return (Set) value;
    }

    public static final boolean getPreloadDependPlugins() {
        return ((Boolean) preloadDependPlugins$delegate.getValue()).booleanValue();
    }

    @JvmStatic
    public static final File getXPluginPkgDir() {
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        return com.bytedance.unisus.uniservice.plugin.PluginManager.INSTANCE.getDir(application);
    }

    public static final class PluginEntry {
        public final String id;
        public final String path;

        public final String component1() {
            return this.id;
        }

        public final String component2() {
            return this.path;
        }

        public final PluginEntry copy(String id, String path) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(path, "path");
            return new PluginEntry(id, path);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PluginEntry)) {
                return false;
            }
            PluginEntry pluginEntry = (PluginEntry) obj;
            return Intrinsics.areEqual(this.id, pluginEntry.id) && Intrinsics.areEqual(this.path, pluginEntry.path);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.path.hashCode();
        }

        public final String getXPluginPath() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.id);
            sb.append("://");
            sb.append(this.path);
            return StringBuilderCache.release(sb);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.id);
            sb.append("://");
            sb.append(this.path);
            return StringBuilderCache.release(sb);
        }

        public PluginEntry(String id, String path) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(path, "path");
            this.id = id;
            this.path = path;
        }
    }

    @JvmStatic
    public static final void initXPlugin() {
        AtomicBoolean atomicBoolean = initFlag;
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (atomicBoolean) {
            if (atomicBoolean.get()) {
                return;
            }
            Function0<Unit> function0 = dependInit;
            if (function0 != null) {
                function0.invoke();
            }
            getCloudIndustrySdkPluginMap();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(getHostConfig());
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "hostConfig.toString()");
            com.bytedance.unisus.uniservice.plugin.PluginManager.setHostConfig(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            atomicBoolean.set(true);
        }
    }

    public static final void setCheckBaseBundleVersion(long j) {
        checkBaseBundleVersion = j;
    }

    @JvmStatic
    public static final void injectDependInit(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        dependInit = block;
    }

    @JvmStatic
    public static final String getXPluginFileName(PackageInfo packageInfo) {
        return getXPluginFileName(packageInfo.id, packageInfo.version);
    }

    @JvmStatic
    public static final PluginEntry transferXPluginComponentToEntry(String component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return getXPluginIdAndPath(component);
    }

    @JvmStatic
    public static final Chain<List<C0IX9>> checkAndCleanPreloadRecord(PackageInfo pkgInfo) {
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        final ArrayList arrayList = new ArrayList();
        return updateExtra(false, new ALambdaS484S0200000_11(pkgInfo, (PackageInfo) arrayList, (ArrayList<C0IX9>) 22)).map(new Function2<Flow, Boolean, List<? extends C0IX9>>() { // from class: com.tt.miniapp.PluginManager.checkAndCleanPreloadRecord.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends C0IX9> invoke(Flow flow, Boolean bool) {
                Flow map = flow;
                bool.booleanValue();
                Intrinsics.checkNotNullParameter(map, "$this$map");
                return arrayList;
            }
        });
    }

    @JvmStatic
    public static final boolean isXPluginPkgExist(PackageInfo pkgInfo) {
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        return getXPluginPkgFile(pkgInfo.id, pkgInfo.version).exists();
    }

    @JvmStatic
    public static final JSONObject[] getDebugXPluginSync(String[] xPluginIds) {
        boolean z;
        Intrinsics.checkNotNullParameter(xPluginIds, "xPluginIds");
        if (xPluginIds.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        int length = xPluginIds.length;
        JSONObject[] jSONObjectArr = new JSONObject[length];
        for (int i = 0; i < length; i++) {
            jSONObjectArr[i] = null;
        }
        updateExtra(true, new ALambdaS482S0200000_9(xPluginIds, jSONObjectArr, 280)).start();
        return jSONObjectArr;
    }

    @JvmStatic
    public static final PluginEntry getXPluginIdAndPath(String str) {
        Matcher matcher = rPluginPagePath.matcher(str);
        if (matcher.find()) {
            String strGroup = matcher.group(1);
            Intrinsics.checkNotNull(strGroup, "null cannot be cast to non-null type kotlin.String");
            String strGroup2 = matcher.group(2);
            Intrinsics.checkNotNull(strGroup2, "null cannot be cast to non-null type kotlin.String");
            return new PluginEntry(strGroup, strGroup2);
        }
        return null;
    }

    @JvmStatic
    public static final String pkgTypeToString(PackageInfo.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == PackageInfo.Type.Debug) {
            return "debug";
        }
        if (type == PackageInfo.Type.Embed) {
            return "embed";
        }
        if (type == PackageInfo.Type.Cloud) {
            return "cloud";
        }
        if (type == PackageInfo.Type.Meta) {
            return MetaBox.TYPE;
        }
        if (type == PackageInfo.Type.Preview) {
            return "preview";
        }
        return "unknown";
    }

    @JvmStatic
    public static final boolean isGamePluginEnable(String appID) {
        long jOptLong;
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(appID, "appID");
        if (!getLibraEnableGameEnginePlugin()) {
            BdpLogger.i("PluginManager", "disable gamePlugin due to libra config is false");
            return false;
        }
        JSONObject gameEnginePluginSettings = getGameEnginePluginSettings();
        if (gameEnginePluginSettings != null && !gameEnginePluginSettings.optBoolean("enable", false)) {
            BdpLogger.i("PluginManager", "disable gamePlugin due to settings config is false");
            return false;
        }
        JSONObject gameEnginePluginSettings2 = getGameEnginePluginSettings();
        if (gameEnginePluginSettings2 != null) {
            jOptLong = gameEnginePluginSettings2.optLong("min_lib_version");
        } else {
            jOptLong = 0;
        }
        MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        miniAppBaseBundleManager.getClass();
        long updateVersionInt = MiniAppBaseBundleManager.LIZJ(application, false).getBaseBundleModel().getVersionInfo().getUpdateVersionInt();
        if (jOptLong != 0 && jOptLong <= updateVersionInt) {
            JSONObject gameEnginePluginSettings3 = getGameEnginePluginSettings();
            if (gameEnginePluginSettings3 != null && (jSONArrayOptJSONArray = gameEnginePluginSettings3.optJSONArray("allow_mp_list")) != null && jSONArrayOptJSONArray.length() != 0) {
                if (Intrinsics.areEqual(jSONArrayOptJSONArray.optString(0), "*")) {
                    return true;
                }
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    if (Intrinsics.areEqual(jSONArrayOptJSONArray.optString(i), appID)) {
                        return true;
                    }
                }
                BdpLogger.i("PluginManager", "disable gamePlugin due to appid is not match");
                return false;
            }
            BdpLogger.i("PluginManager", "disable gamePlugin due to allow_mp_list is null");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disable gamePlugin due to min_tmg_version is not match, currentTmgVersion:");
        sb.append(updateVersionInt);
        sb.append(", minTmgVersion:");
        sb.append(jOptLong);
        BdpLogger.i("PluginManager", StringBuilderCache.release(sb));
        return false;
    }

    @JvmStatic
    public static final String getXPluginFileName(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        sb.append(".tpkg");
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final File getXPluginPkgFile(String xPluginId, String version) {
        Intrinsics.checkNotNullParameter(xPluginId, "xPluginId");
        Intrinsics.checkNotNullParameter(version, "version");
        return new File(getXPluginPkgDir(), getXPluginFileName(xPluginId, version));
    }

    @JvmStatic
    public static final Chain<Boolean> updateExtra(boolean z, Function1<? super JSONObject, Boolean> function1) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock("_xplugin_extra__");
        if (!z) {
            chainCreate.postOnCPU();
        }
        Chain map = chainCreate.map(new ALambdaS948S0100000_11((Function1) function1, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        map.unlock("_xplugin_extra__");
        return map;
    }

    @JvmStatic
    public static final void setPreloadRecord(String preloadId, List<XPluginPkgInfo> updateXPluginList) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(updateXPluginList, "updateXPluginList");
        if (preloadId.length() == 0 || updateXPluginList.isEmpty()) {
            return;
        }
        updateExtra(false, new ALambdaS136S1100000_11(preloadId, (String) updateXPluginList, (List<XPluginPkgInfo>) 3)).start();
    }

    @JvmStatic
    public static final PluginEntry matchXPluginComponentFromIndustry(String component, MiniAppMetaInfo metaInfo) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        PluginEntry xPluginIdAndPath = getXPluginIdAndPath(component);
        if (xPluginIdAndPath != null) {
            return xPluginIdAndPath;
        }
        if (KernelInitFlag.LIZ() && !metaInfo.LJIIJ()) {
            return null;
        }
        Matcher matcher = rIndustryPagePath.matcher(component);
        if (!matcher.find() || !metaInfo.LJIIJ()) {
            return null;
        }
        String strGroup = matcher.group(1);
        Intrinsics.checkNotNull(strGroup, "null cannot be cast to non-null type kotlin.String");
        String strMapIndustrySdkComponent = com.bytedance.unisus.uniservice.plugin.PluginManager.mapIndustrySdkComponent(strGroup);
        if (strMapIndustrySdkComponent == null || !((Set) metaInfo.LJJJJL.getValue()).contains(strMapIndustrySdkComponent) || !metaInfo.LJIIIZ().pluginGroup.checkIndustryPluginVersion(strMapIndustrySdkComponent)) {
            return null;
        }
        return new PluginEntry(strMapIndustrySdkComponent, strGroup);
    }

    @JvmStatic
    public static final PluginEntry matchXPluginPage(String pagePath, MiniAppMetaInfo metaInfo) {
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        PluginEntry xPluginIdAndPath = getXPluginIdAndPath(pagePath);
        if (xPluginIdAndPath != null) {
            return xPluginIdAndPath;
        }
        if (KernelInitFlag.LIZ() && !metaInfo.LJIIJ()) {
            return null;
        }
        Matcher matcher = rIndustryPagePath.matcher(pagePath);
        if (!matcher.find() || !metaInfo.LJIIJ()) {
            return null;
        }
        String strGroup = matcher.group(1);
        Intrinsics.checkNotNull(strGroup, "null cannot be cast to non-null type kotlin.String");
        String strMapIndustrySdkPath = com.bytedance.unisus.uniservice.plugin.PluginManager.mapIndustrySdkPath(strGroup);
        if (strMapIndustrySdkPath == null || !((Set) metaInfo.LJJJJL.getValue()).contains(strMapIndustrySdkPath) || !metaInfo.LJIIIZ().pluginGroup.checkIndustryPluginVersion(strMapIndustrySdkPath)) {
            return null;
        }
        return new PluginEntry(strMapIndustrySdkPath, strGroup);
    }

    @JvmStatic
    public static final Chain<Boolean> saveDebugXPlugin(final String xPluginId, final String url, final String version, final int i) {
        Intrinsics.checkNotNullParameter(xPluginId, "xPluginId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(version, "version");
        if (xPluginId.length() != 0 && url.length() != 0) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            return updateExtra(false, new Function1<JSONObject, Boolean>() { // from class: com.tt.miniapp.PluginManager.saveDebugXPlugin.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r4v0, types: [T, java.lang.Object, org.json.JSONObject] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(JSONObject jSONObject) throws JSONException {
                    JSONObject extraObj = jSONObject;
                    Intrinsics.checkNotNullParameter(extraObj, "extraObj");
                    JSONObject jSONObjectOptJSONObject = extraObj.optJSONObject("_debug_plugin_list_");
                    JSONObject jSONObject2 = jSONObjectOptJSONObject;
                    if (jSONObjectOptJSONObject == null) {
                        JSONObject jSONObject3 = new JSONObject();
                        extraObj.put("_debug_plugin_list_", jSONObject3);
                        jSONObject2 = jSONObject3;
                    }
                    ?? jSONObject4 = new JSONObject();
                    jSONObject4.put("pluginId", xPluginId).put("version", version).put("urls", new JSONArray().put(url)).put("expirationDateSec", (System.currentTimeMillis() / 1000) + Math.max(60, i));
                    jSONObject2.put(xPluginId, (Object) jSONObject4);
                    objectRef.element = jSONObject4;
                    return Boolean.TRUE;
                }
            }).map(new ALambdaS230S1100000_11(objectRef, (Ref.ObjectRef<JSONObject>) xPluginId, (String) 79));
        }
        return Chain.Companion.simple(Boolean.FALSE);
    }

    @JvmStatic
    public static final void reportJsLoad(final MiniAppMetaInfo miniAppMetaInfo, final String id, final PluginInfo pluginInfo, final String str, final String fileName, final float f, final String str2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_pluginsdk_load_result", null, null, miniAppMetaInfo);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.PluginManager.reportJsLoad.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                if (str2 == null) {
                    kv("result", "success");
                } else {
                    kv("result", "fail");
                    kv("err_msg", str2);
                }
                kv("plugin_id", id);
                PluginInfo pluginInfo2 = pluginInfo;
                if (pluginInfo2 != null) {
                    kv("plugin_pkg_type", Integer.valueOf(pluginInfo2.type.id));
                    kv("version", pluginInfo2.version);
                }
                kv("duration", Float.valueOf(f));
                kv("fileName", fileName);
                MiniAppMetaInfo miniAppMetaInfo2 = miniAppMetaInfo;
                if (miniAppMetaInfo2 != null) {
                    kv("stage", 1);
                    kv("mp_id", miniAppMetaInfo2.appId);
                } else {
                    kv("stage", 0);
                }
                String str3 = str;
                if (str3 != null) {
                    kv("pagePath", str3);
                }
            }
        });
        builder.flush();
    }
}
