package com.bytedance.minigame.bdp.unitycontainer.game.impl;

import X.C472290IXg;
import X.C472300IXh;
import X.C484670Iso;
import android.content.Context;
import android.net.Uri;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.base.AsyncUpdateMetaCallback;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.base.TTAPkgFile;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.minigame.merge.miniapphost.game.IUnityGameManagerService;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscLoader;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ScGamePkgSourceImpl extends AbsSCPkgSource {
    public final String TAG;
    public final GroupConfig mAsyncPkgDownloadTaskGroup;
    public final AbsentValue<MiniAppFileDao> mFileDaoResult;
    public volatile C472300IXh mGameEngineInfo;

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public void checkAppConfigPreloadRule(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public AppConfig getAppConfigCache() {
        MiniAppFileDao v;
        AbsentValue<MiniAppFileDao>.Value<MiniAppFileDao> value = this.mFileDaoResult.getValue();
        if (value != null && (v = value.getV()) != null) {
            return v.getAppConfig();
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public MiniAppFileDao getMiniAppFileDaoCache() {
        AbsentValue<MiniAppFileDao>.Value<MiniAppFileDao> value = this.mFileDaoResult.getValue();
        if (value != null) {
            return value.getV();
        }
        return null;
    }

    public final boolean isWebGLEngine() {
        return !((IUnityGameManagerService) getAppContext().getService(IUnityGameManagerService.class)).isNativeGame();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public Chain<MiniAppFileDao> loadMiniAppFileDao() {
        AbsentValue<MiniAppFileDao>.Value<MiniAppFileDao> value = this.mFileDaoResult.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        Throwable error = this.mFileDaoResult.getError();
        if (error != null) {
            Chain.Companion.create().map(new ALambdaS948S0100000_11(error, 230));
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("load fileDao from MiniAppSources");
        chainCreate.runOnAsync();
        return chainCreate.joinIfAbsent(this.mFileDaoResult, new ALambdaS948S0100000_11(this, 232));
    }

    private final void reportMiniAppPkgTimeline(PkgReader pkgReader) {
        BdpPool.execute(new ALambdaS536S0200000_11(pkgReader, this, 51));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public Chain<List<PkgFileData>> loadFrameJs(String str) {
        return Chain.Companion.simple(CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public Chain<List<String>> loadPageDependAllAppService(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        return Chain.Companion.simple(CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public Chain<List<PkgReader>> loadPageDependAllPkgReader(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        return Chain.Companion.simple(CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public Chain<String> loadStartAppServicePath(String schemaStartPage) {
        Intrinsics.checkNotNullParameter(schemaStartPage, "schemaStartPage");
        return Chain.Companion.simple("");
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public void reportMetaTimeline(MiniAppMetaInfo newMetaInfo) {
        Intrinsics.checkNotNullParameter(newMetaInfo, "newMetaInfo");
        BdpPool.execute(new ALambdaS536S0200000_11(this, newMetaInfo, 50));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public boolean syncCheckDirectoryOfPkg(String pathDir) {
        Intrinsics.checkNotNullParameter(pathDir, "pathDir");
        if (syncLoadPkgFileDao(pathDir) != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public String syncExtractFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return getAbsolutePath(path, 3).toString();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public TTAPkgFile syncFindFileInMainPkg(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return syncFindFile(path);
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public Set<String> syncGetPkgFileList(String dirPath) {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        return SetsKt__SetsKt.emptySet();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public byte[] syncLoadMainPkgFileDao(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return syncLoadPkgFileDao(path);
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public byte[] syncLoadPkgFileDao(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return loadPkgFileData(path).getOrNull();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public Chain<JsLoaderBase.AsyncLoadData> asyncLoadPkgFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("asyncLoadPkgFile sc");
        chainCreate.runOnIO();
        return chainCreate.join(new ALambdaS230S1100000_11(this, path, 57));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public Chain<JsLoaderBase.AsyncLoadData> asyncLoadUrl(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("asyncLoadUrl sc");
        chainCreate.runOnIO();
        return chainCreate.join(new ALambdaS230S1100000_11(this, path, 58));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public Chain<Pair<MiniAppFileDao, AppConfig>> loadMiniAppFileDaoAndConfig(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        return loadMiniAppFileDao().join(new ALambdaS142S1000000_11(pageUrl, 22));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public Chain<byte[]> loadPkgFileData(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return asyncLoadPkgFile(path).map(AFLambdaS424S0000000_11.get$arr$(99));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public Chain<PluginFileDao> loadPluginFileDao(String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        return PluginSources.loadFileDaoAndCached(getAppContext().getApplicationContext(), pluginName, TriggerType.start_page);
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public Chain<Pair<PluginFileDao, AppConfig>> loadPluginFileDaoAndConfig(String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        return loadPluginFileDao(pluginName).join(new ALambdaS948S0100000_11(this, 234));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public void setFileDao(MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        this.mFileDaoResult.setValueIfAbsent(fileDao);
        this.mGameEngineInfo = C472290IXg.LIZIZ(fileDao);
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public TTAPkgFile syncFindFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String strRegularPath = MiniAppSources.regularPath(path);
        byte[] bArrSyncLoadPkgFileDao = syncLoadPkgFileDao(strRegularPath);
        if (bArrSyncLoadPkgFileDao == null) {
            return null;
        }
        return new TTAPkgFile(strRegularPath, 0, bArrSyncLoadPkgFileDao.length);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScGamePkgSourceImpl(C484670Iso appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.TAG = "ScGamePkgSourceImpl";
        this.mFileDaoResult = new AbsentValue<>();
        this.mAsyncPkgDownloadTaskGroup = BdpTask.Companion.produceGroup(1);
        C472300IXh c472300IXh = C472290IXg.LIZ;
        this.mGameEngineInfo = C472290IXg.LIZ;
    }

    private final PkgReader syncGetPkgReader(String str) {
        Chain map;
        String pluginName = PluginFileManager.getPluginName(MiniAppSources.regularPath(str));
        if (pluginName == null) {
            map = loadMiniAppFileDao().map(new ALambdaS142S1000000_11(str, 23));
        } else {
            map = loadPluginFileDao(pluginName).map(AFLambdaS424S0000000_11.get$arr$(100));
        }
        return (PkgReader) map.getOrNull();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public AppConfig getAppConfigCache(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        String pluginName = PluginFileManager.getPluginName(pageUrl);
        if (pluginName == null) {
            return getAppConfigCache();
        }
        PluginFileDao fileDao = PluginSources.getFileDao(pluginName);
        if (fileDao != null) {
            return fileDao.getAppConfig();
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public Chain<AppConfig> loadAppConfig(String startPage) {
        Intrinsics.checkNotNullParameter(startPage, "startPage");
        String pluginName = PluginFileManager.getPluginName(startPage);
        if (pluginName != null) {
            return loadPluginFileDaoAndConfig(pluginName).map(AFLambdaS424S0000000_11.get$arr$(97));
        }
        return loadMiniAppFileDaoAndConfig(startPage).map(AFLambdaS424S0000000_11.get$arr$(98));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public Uri loadMedia(String str) {
        JsRuntime orNull;
        JscLoader jscLoader;
        if (!isWebGLEngine() || (orNull = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull()) == null || (jscLoader = orNull.getJscLoader()) == null) {
            return null;
        }
        return jscLoader.loadMedia(str);
    }

    public final void tryAddToAppConfig(AppConfig appConfig) {
        String str = appConfig.pluginName;
        if (str == null) {
            return;
        }
        loadMiniAppFileDaoAndConfig("").map(new ALambdaS230S1100000_11(str, appConfig, 59)).start(AFLambdaS364S0000000_11.get$arr$(27));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public Uri getAbsolutePath(String str, int i) {
        Uri absolutePath;
        JscLoader jscLoader;
        if (isWebGLEngine()) {
            JsRuntime orNull = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
            if (orNull == null || (jscLoader = orNull.getJscLoader()) == null || (absolutePath = jscLoader.getAbsolutePath(str, i)) == null) {
                absolutePath = Uri.EMPTY;
            }
            Intrinsics.checkNotNullExpressionValue(absolutePath, "{\n            appContext…e) ?: Uri.EMPTY\n        }");
            return absolutePath;
        }
        Uri uri = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(uri, "{\n            Uri.EMPTY\n        }");
        return uri;
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource
    public void asyncUpdateMiniAppMeta(Context context, SchemaInfo schema, MiniAppMetaInfo curMetaInfo, AsyncUpdateMetaCallback asyncUpdateMetaCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(curMetaInfo, "curMetaInfo");
        if (schema.isLocalTest()) {
            return;
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.join(new ALambdaS587S0200000_11(context, schema, 104)).map(new ALambdaS587S0200000_11(this, curMetaInfo, 105)).start();
    }
}
