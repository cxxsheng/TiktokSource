package com.bytedance.bdp.app.interactgame.pkg;

import X.C0IWK;
import android.content.Context;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaSource;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgReader;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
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
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS71S0500000_11;
import kotlin.jvm.internal.ALambdaS85S2100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractPkgSourceImpl extends AbsPkgSource {
    public final String TAG;
    public final HashSet<String> a;
    public final AbsentValue<MiniAppFileDao> b;
    public final GroupConfig mAsyncPkgDownloadTaskGroup;

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public void checkAppConfigPreloadRule(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public AppConfig getAppConfigCache() {
        MiniAppFileDao v;
        AbsentValue<MiniAppFileDao>.Value<MiniAppFileDao> value = this.b.getValue();
        if (value != null && (v = value.getV()) != null) {
            return v.getAppConfig();
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public MiniAppFileDao getMiniAppFileDaoCache() {
        AbsentValue<MiniAppFileDao>.Value<MiniAppFileDao> value = this.b.getValue();
        if (value != null) {
            return value.getV();
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<MiniAppFileDao> loadMiniAppFileDao() {
        AbsentValue<MiniAppFileDao>.Value<MiniAppFileDao> value = this.b.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        Throwable error = this.b.getError();
        if (error != null) {
            Chain.Companion.create().map(new ALambdaS948S0100000_11(error, 68));
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("load fileDao from MiniAppSources");
        return chainCreate.joinIfAbsent(this.b, new ALambdaS948S0100000_11(this, 70));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<List<PkgFileData>> loadFrameJs(String str) {
        return Chain.Companion.simple(CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<List<String>> loadPageDependAllAppService(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        return Chain.Companion.simple(CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<String> loadStartAppServicePath(String schemaStartPage) {
        Intrinsics.checkNotNullParameter(schemaStartPage, "schemaStartPage");
        return Chain.Companion.simple("");
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<Throwable> pageOpenDependAllPkgUsable(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        return Chain.Companion.simple(null);
    }

    public final void reportMetaTimeline(MiniAppMetaInfo miniAppMetaInfo) {
        BdpPool.execute(new ALambdaS536S0200000_11(this, miniAppMetaInfo, 10));
    }

    public final void reportMiniAppPkgTimeline(PkgReader pkgReader) {
        BdpPool.execute(new ALambdaS536S0200000_11(pkgReader, this, 11));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public byte[] syncLoadPkgFileDao(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return loadPkgFileData(path).getOrNull();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<List<PkgReader>> loadPageDependAllPkgReader(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        return loadMiniAppFileDaoAndConfig(pageUrl).join(new ALambdaS85S2100000_11(MiniAppSources.regularPath(pageUrl), pageUrl, this, 0));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<PluginFileDao> loadPluginFileDao(String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        return PluginSources.loadFileDaoAndCached(getAppContext().getApplicationContext(), pluginName, TriggerType.start_page);
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public boolean syncCheckDirectoryOfPkg(String pathDir) {
        Intrinsics.checkNotNullParameter(pathDir, "pathDir");
        String strRegularPath = MiniAppSources.regularPath(pathDir);
        PkgReader pkgReaderSyncGetPkgReader = syncGetPkgReader(strRegularPath);
        if (pkgReaderSyncGetPkgReader == null) {
            return false;
        }
        return pkgReaderSyncGetPkgReader.checkDirectoryOfPkgSync(strRegularPath);
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public String syncExtractFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return (String) loadMiniAppFileDao().map(new ALambdaS142S1000000_11(MiniAppSources.regularPath(path), 3)).getOrNull();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public TTAPkgFile syncFindFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String strRegularPath = MiniAppSources.regularPath(path);
        PkgReader pkgReaderSyncGetPkgReader = syncGetPkgReader(strRegularPath);
        if (pkgReaderSyncGetPkgReader == null) {
            return null;
        }
        return pkgReaderSyncGetPkgReader.findFileSync(strRegularPath);
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Set<String> syncGetPkgFileList(String dirPath) {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        String strRegularPath = MiniAppSources.regularPath(dirPath);
        PkgReader pkgReaderSyncGetPkgReader = syncGetPkgReader(strRegularPath);
        if (pkgReaderSyncGetPkgReader == null) {
            return new HashSet();
        }
        return pkgReaderSyncGetPkgReader.getPkgFileListSync(strRegularPath);
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public byte[] syncLoadMainPkgFileDao(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return (byte[]) loadMiniAppFileDao().join(new ALambdaS142S1000000_11(MiniAppSources.regularPath(path), 0)).getOrNull();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractPkgSourceImpl(InteractGameContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.TAG = "InteractPkgSourceImpl";
        this.mAsyncPkgDownloadTaskGroup = BdpTask.Companion.produceGroup(1);
        this.a = new HashSet<>();
        this.b = new AbsentValue<>();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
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

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<AppConfig> loadAppConfig(String startPage) {
        Intrinsics.checkNotNullParameter(startPage, "startPage");
        String pluginName = PluginFileManager.getPluginName(startPage);
        if (pluginName != null) {
            return loadPluginFileDaoAndConfig(pluginName).map(AFLambdaS424S0000000_11.get$arr$(12));
        }
        return loadMiniAppFileDaoAndConfig(startPage).map(AFLambdaS424S0000000_11.get$arr$(13));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<byte[]> loadPkgFileData(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String strRegularPath = MiniAppSources.regularPath(path);
        String pluginName = PluginFileManager.getPluginName(strRegularPath);
        if (pluginName == null) {
            return loadMiniAppFileDao().join(new ALambdaS142S1000000_11(strRegularPath, 1));
        }
        return loadPluginFileDao(pluginName).join(new ALambdaS142S1000000_11(strRegularPath, 2));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public TTAPkgFile syncFindFileInMainPkg(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String strRegularPath = MiniAppSources.regularPath(path);
        PkgReader pkgReader = (PkgReader) loadMiniAppFileDao().map(AFLambdaS424S0000000_11.get$arr$(15)).getOrNull();
        if (pkgReader == null) {
            return null;
        }
        return pkgReader.findFileSync(strRegularPath);
    }

    public final PkgReader syncGetPkgReader(String str) {
        Chain map;
        String pluginName = PluginFileManager.getPluginName(MiniAppSources.regularPath(str));
        if (pluginName == null) {
            map = loadMiniAppFileDao().map(new ALambdaS142S1000000_11(str, 4));
        } else {
            map = loadPluginFileDao(pluginName).map(AFLambdaS424S0000000_11.get$arr$(16));
        }
        return (PkgReader) map.getOrNull();
    }

    public final void notifyV8LoadPkg(PkgReader pkgReader) {
        SchemaInfo schemaInfo;
        if ((pkgReader instanceof MiniAppPkgReader) && (schemaInfo = ((MiniAppPkgReader) pkgReader).fileDao.schema) != null && schemaInfo.isPushDebug()) {
            return;
        }
        synchronized (this.a) {
            if (this.a.contains(pkgReader.pkgMd5())) {
                return;
            }
            this.a.add(pkgReader.pkgMd5());
            Chain<Exception> chainWaitDecoderFinish = pkgReader.waitDecoderFinish();
            chainWaitDecoderFinish.postOnIO();
            chainWaitDecoderFinish.trace("notify pkg path set to v8");
            Chain map = chainWaitDecoderFinish.join(new ALambdaS948S0100000_11(this, 71)).map(new ALambdaS587S0200000_11(pkgReader, this, 18));
            final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(14);
            map.catchJava(Exception.class, new ICnCall() { // from class: X.0Hnw
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(Object param, Flow flow) {
                    Function2 function2 = aFLambdaS424S0000000_11;
                    Intrinsics.checkNotNullExpressionValue(flow, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return function2.invoke(flow, param);
                }
            }).start();
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public void asyncUpdateMiniAppMetaAndPkg(Context context, SchemaInfo schema, MiniAppMetaInfo curMetaInfo, AsyncUpdateMetaCallback asyncUpdateMetaCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(curMetaInfo, "curMetaInfo");
        if (schema.isLocalTest()) {
            return;
        }
        if (Intrinsics.areEqual(curMetaInfo.source, MetaSource.Net.INSTANCE)) {
            BdpAppContext appContext = getAppContext();
            String version = getAppContext().getAppInfo().getVersion();
            long versionCode = getAppContext().getAppInfo().getVersionCode();
            EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_version_info", appContext, null, null);
            builder.lazyParamsBuilder(new C0IWK(true, version, versionCode));
            builder.flush();
            return;
        }
        JsRuntimeService jsRuntimeService = (JsRuntimeService) getAppContext().getService(JsRuntimeService.class);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.join(new ALambdaS587S0200000_11(context, schema, 15)).map(new ALambdaS587S0200000_11(this, curMetaInfo, 16)).join(new ALambdaS71S0500000_11(context, curMetaInfo, asyncUpdateMetaCallback, this, jsRuntimeService, 0)).start();
    }
}
