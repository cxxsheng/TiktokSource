package com.bytedance.bdp.app.miniapp.pkg.base;

import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaSource;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgReader;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.config.SubPackageItem;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.PluginContext;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.streamloader.FileAccessLogger;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS101S0100100_11;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS71S0500000_11;
import kotlin.jvm.internal.ALambdaS85S2100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class MiniAppPkgSourcesImpl extends AbsPkgSource {
    public final String TAG;
    public final int a;
    public final Object b;
    public final HashSet<String> c;
    public final AbsentValue<MiniAppFileDao> d;
    public final GroupConfig mAsyncPkgDownloadTaskGroup;

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public AppConfig getAppConfigCache() {
        MiniAppFileDao v;
        AbsentValue<MiniAppFileDao>.Value<MiniAppFileDao> value = this.d.getValue();
        if (value != null && (v = value.getV()) != null) {
            return v.getAppConfig();
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public MiniAppFileDao getMiniAppFileDaoCache() {
        AbsentValue<MiniAppFileDao>.Value<MiniAppFileDao> value = this.d.getValue();
        if (value != null) {
            return value.getV();
        }
        return null;
    }

    public final void reportAppConfigEvent() {
        String startPage;
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (startPage = schemeInfo.getStartPage()) == null) {
            startPage = "";
        }
        loadAppConfig(startPage).certain(new ALambdaS101S0100100_11(this, System.currentTimeMillis(), 0)).start();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<MiniAppFileDao> loadMiniAppFileDao() {
        AbsentValue<MiniAppFileDao>.Value<MiniAppFileDao> value = this.d.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        Throwable error = this.d.getError();
        if (error != null) {
            Chain.Companion.create().map(new ALambdaS948S0100000_11(error, 110));
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("load fileDao from MiniAppSources");
        return chainCreate.joinIfAbsent(this.d, new ALambdaS948S0100000_11(this, 111));
    }

    public final void reportMiniAppPkgTimeline(PkgReader pkgReader) {
        BdpPool.execute(new ALambdaS536S0200000_11(pkgReader, this, 24));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public byte[] syncLoadPkgFileDao(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return loadPkgFileData(path).getOrNull();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<AppConfig> loadAppConfig(String startPage) {
        Intrinsics.checkNotNullParameter(startPage, "startPage");
        return loadMiniAppFileDao().join(new ALambdaS85S2100000_11(startPage, AppConfigParser.getPagePath(startPage), this, 6));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<List<String>> loadPageDependAllAppService(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        return loadMiniAppFileDao().join(new ALambdaS230S1100000_11(MiniAppSources.regularPath(pageUrl), this, 25));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<List<PkgReader>> loadPageDependAllPkgReader(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        return loadMiniAppFileDao().join(new ALambdaS85S2100000_11(MiniAppSources.regularPath(pageUrl), pageUrl, this, 7));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<PluginFileDao> loadPluginFileDao(String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        return PluginSources.loadFileDaoAndCached(getAppContext().getApplicationContext(), pluginName, TriggerType.start_page);
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<String> loadStartAppServicePath(String schemaStartPage) {
        Intrinsics.checkNotNullParameter(schemaStartPage, "schemaStartPage");
        return loadMiniAppFileDao().join(new ALambdaS230S1100000_11(MiniAppSources.regularPath(schemaStartPage), this, 30));
    }

    public final void reportMetaTimeline(MiniAppMetaInfo miniAppMetaInfo) {
        if (!((MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class)).isJsEnableTrace()) {
            return;
        }
        BdpPool.execute(new ALambdaS536S0200000_11(this, miniAppMetaInfo, 23));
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
        return (byte[]) loadMiniAppFileDao().join(new ALambdaS142S1000000_11(MiniAppSources.regularPath(path), 9)).getOrNull();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppPkgSourcesImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.TAG = "MiniAppPkgSourcesImpl";
        this.a = 2;
        this.mAsyncPkgDownloadTaskGroup = BdpTask.Companion.produceGroup(1);
        this.b = new Object();
        this.c = new HashSet<>();
        this.d = new AbsentValue<>();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public void checkAppConfigPreloadRule(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Chain<N> map = loadMiniAppFileDaoAndConfig(pageUrl).map(new ALambdaS230S1100000_11(pageUrl, this, 21));
        map.lock(this.b, this.a);
        Chain chainEachJoin = map.asList(AFLambdaS424S0000000_11.get$arr$(41)).eachJoin(AFLambdaS424S0000000_11.get$arr$(42));
        chainEachJoin.unlock(this.b);
        chainEachJoin.start();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<byte[]> loadPkgFileData(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String strRegularPath = MiniAppSources.regularPath(path);
        String pluginName = PluginFileManager.getPluginName(strRegularPath);
        if (pluginName == null) {
            return loadMiniAppFileDao().join(new ALambdaS142S1000000_11(strRegularPath, 11));
        }
        return loadPluginFileDao(pluginName).join(new ALambdaS142S1000000_11(strRegularPath, 12));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<Throwable> pageOpenDependAllPkgUsable(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        String pagePath = AppConfigParser.getPagePath(MiniAppSources.regularPath(pageUrl));
        return Chain.Companion.create().asMulti().appendJoin(new ALambdaS230S1100000_11(this, pagePath, 33)).appendJoin(new ALambdaS230S1100000_11(this, pagePath, 35)).combine(AFLambdaS424S0000000_11.get$arr$(50));
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public String syncExtractFile(String path) {
        Chain map;
        Intrinsics.checkNotNullParameter(path, "path");
        String strRegularPath = MiniAppSources.regularPath(path);
        String pluginName = PluginFileManager.getPluginName(strRegularPath);
        if (pluginName == null) {
            map = loadMiniAppFileDao().map(new ALambdaS142S1000000_11(strRegularPath, 13));
        } else {
            map = loadPluginFileDao(pluginName).map(new ALambdaS142S1000000_11(strRegularPath, 14));
        }
        return (String) map.getOrNull();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public TTAPkgFile syncFindFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String strRegularPath = MiniAppSources.regularPath(path);
        PkgReader pkgReaderSyncGetPkgReader = syncGetPkgReader(strRegularPath);
        if (pkgReaderSyncGetPkgReader == null) {
            return null;
        }
        TTAPkgFile tTAPkgFileFindFileSync = pkgReaderSyncGetPkgReader.findFileSync(strRegularPath);
        if (tTAPkgFileFindFileSync != null) {
            ((FileAccessLogger) getAppContext().getService(FileAccessLogger.class)).logFileAccess(tTAPkgFileFindFileSync.fileName);
        }
        return tTAPkgFileFindFileSync;
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public TTAPkgFile syncFindFileInMainPkg(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String strRegularPath = MiniAppSources.regularPath(path);
        PkgReader pkgReader = (PkgReader) loadMiniAppFileDao().map(AFLambdaS424S0000000_11.get$arr$(51)).getOrNull();
        if (pkgReader == null) {
            return null;
        }
        TTAPkgFile tTAPkgFileFindFileSync = pkgReader.findFileSync(strRegularPath);
        if (tTAPkgFileFindFileSync != null) {
            ((FileAccessLogger) getAppContext().getService(FileAccessLogger.class)).logFileAccess(tTAPkgFileFindFileSync.fileName);
        }
        return tTAPkgFileFindFileSync;
    }

    public final PkgReader syncGetPkgReader(String str) {
        Chain map;
        String pluginName = PluginFileManager.getPluginName(MiniAppSources.regularPath(str));
        if (pluginName == null) {
            map = loadMiniAppFileDao().map(new ALambdaS142S1000000_11(str, 15));
        } else {
            map = loadPluginFileDao(pluginName).map(AFLambdaS424S0000000_11.get$arr$(52));
        }
        return (PkgReader) map.getOrNull();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public AppConfig getAppConfigCache(String pageUrl) {
        MiniAppMetaInfo miniAppMetaInfo;
        PluginManager.PluginEntry pluginEntryLJIILJJIL;
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo != null && (metaInfo instanceof MiniAppMetaInfo) && (miniAppMetaInfo = (MiniAppMetaInfo) metaInfo) != null && (pluginEntryLJIILJJIL = miniAppMetaInfo.LJIILJJIL(pageUrl)) != null) {
            return miniAppMetaInfo.LJIILIIL(pluginEntryLJIILJJIL.id).getOrNull();
        }
        String pluginName = PluginFileManager.getPluginName(pageUrl);
        if (pluginName != null) {
            PluginFileDao fileDao = PluginSources.getFileDao(pluginName);
            if (fileDao == null) {
                return null;
            }
            return fileDao.getAppConfig();
        }
        return getAppConfigCache();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource
    public Chain<List<PkgFileData>> loadFrameJs(String str) {
        String strRegularPath;
        BdpAppContextLogger log = getAppContext().getLog();
        String str2 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#loadFrameJs pageUrl=");
        sb.append(str);
        log.i(str2, StringBuilderCache.release(sb));
        if (str != null) {
            strRegularPath = MiniAppSources.regularPath(str);
        } else {
            strRegularPath = null;
        }
        MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class);
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.LongRef longRef2 = new Ref.LongRef();
        return loadMiniAppFileDao().join(new ALambdaS180S1200000_11(longRef, longRef2, strRegularPath, 18)).map(new ALambdaS331S0300000_11(mpTimeLineReporterService, longRef, longRef2, 16));
    }

    public final void notifyV8LoadPkg(PkgReader pkgReader) {
        SchemaInfo schemaInfo;
        if ((pkgReader instanceof MiniAppPkgReader) && (schemaInfo = ((MiniAppPkgReader) pkgReader).fileDao.schema) != null && schemaInfo.isPushDebug()) {
            return;
        }
        synchronized (this.c) {
            if (this.c.contains(pkgReader.pkgMd5())) {
                return;
            }
            this.c.add(pkgReader.pkgMd5());
            Chain<Exception> chainWaitDecoderFinish = pkgReader.waitDecoderFinish();
            chainWaitDecoderFinish.postOnIO();
            chainWaitDecoderFinish.trace("notify pkg path set to v8");
            Chain map = chainWaitDecoderFinish.join(new ALambdaS948S0100000_11(this, 113)).map(new ALambdaS587S0200000_11(pkgReader, this, 48));
            final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(47);
            map.catchJava(Exception.class, new ICnCall() { // from class: X.0HoE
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

    public final void reportLoadTimeLineParseAppConfigJson(Flow flow) {
        Long l = (Long) flow.get("PARSE_JSON_BEGIN_TS");
        Long l2 = (Long) flow.get("PARSE_JSON_BEGIN_CPU_TIME");
        if (l != null && l2 != null) {
            MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class);
            mpTimeLineReporterService.addPoint("parse_json_begin", l.longValue(), l2.longValue(), null);
            Long l3 = (Long) flow.get("PARSE_JSON_END_TS");
            Long l4 = (Long) flow.get("PARSE_JSON_END_CPU_TIME");
            if (l3 != null && l4 != null) {
                mpTimeLineReporterService.addPoint("parse_json_end", l3.longValue(), l4.longValue(), null);
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("解析app-config.json耗时：");
                sb.append(l3.longValue() - l.longValue());
                BdpLogger.i(str, StringBuilderCache.release(sb));
            }
        }
    }

    public final void savePackageNameToFlow(Flow flow, String str) {
        flow.put("__packageName__", str);
    }

    public final Chain<String> loadXPluginServicePath(PluginContext pluginContext, String str) {
        return Chain.Companion.create().join(new ALambdaS230S1100000_11(pluginContext, str, 32));
    }

    public final String matchRoot(AppConfig appConfig, String str) {
        boolean z = true;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "matchRootRaw", str);
        }
        if (str.length() != 0) {
            z = false;
        }
        if (z) {
            return null;
        }
        if (Intrinsics.areEqual(str, "__APP__")) {
            return "__APP__";
        }
        List<SubPackageItem> subPackageConfigList = appConfig.getSubPackageConfigList();
        for (SubPackageItem subPackageItem : subPackageConfigList) {
            if (Intrinsics.areEqual(str, subPackageItem.getName())) {
                return subPackageItem.getRoot();
            }
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(str, "/", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('/');
            str = StringBuilderCache.release(sb);
        }
        for (SubPackageItem subPackageItem2 : subPackageConfigList) {
            if (Intrinsics.areEqual(str, subPackageItem2.getRoot())) {
                return subPackageItem2.getRoot();
            }
        }
        return null;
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
            InnerEventHelper.mpVersionInfo(getAppContext(), true, getAppContext().getAppInfo().getVersion(), getAppContext().getAppInfo().getVersionCode());
            return;
        }
        BdpLogger.i(this.TAG, "#asyncUpdateMiniAppMetaAndPkg");
        JsRuntimeService jsRuntimeService = (JsRuntimeService) getAppContext().getService(JsRuntimeService.class);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.join(new ALambdaS587S0200000_11(context, schema, 43)).map(new ALambdaS587S0200000_11(this, curMetaInfo, 44)).join(new ALambdaS71S0500000_11(context, curMetaInfo, this, asyncUpdateMetaCallback, jsRuntimeService, 6)).start();
    }
}
