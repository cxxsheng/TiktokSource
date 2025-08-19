package com.minigame.merge.miniapp.pkg;

import X.C482310Ip0;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaSource;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.base.AsyncUpdateMetaCallback;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.base.TTAPkgFile;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.service.IBdpUnityGamePkgManagerService;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnCheckForUpdateApiInvokeParamBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.streamloader.FileAccessLogger;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS101S0100100_11;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class PkgSources extends ContextService<BdpAppContext> {
    public final String TAG;
    public final GroupConfig a;
    public final AbsentValue<MiniAppFileDao> b;
    public final Lazy c;

    public final AbsSCPkgSource getSCPkgService() {
        return (AbsSCPkgSource) this.c.getValue();
    }

    public final Chain<MiniAppFileDao> waitMiniGameFileDaoResult() {
        return Chain.Companion.create().waitIfAbsent(this.b);
    }

    public final AppConfig getAppConfigCache() {
        MiniAppFileDao v;
        AbsentValue<MiniAppFileDao>.Value<MiniAppFileDao> value = this.b.getValue();
        if (value != null && (v = value.getV()) != null) {
            return v.getAppConfig();
        }
        return null;
    }

    public final MiniAppFileDao getMiniGameFileDaoCache() {
        AbsentValue<MiniAppFileDao>.Value<MiniAppFileDao> value = this.b.getValue();
        if (value != null) {
            return value.getV();
        }
        return null;
    }

    public final Chain<MiniAppFileDao> loadMiniGameFileDao() {
        AbsentValue<MiniAppFileDao>.Value<MiniAppFileDao> value = this.b.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        Throwable error = this.b.getError();
        if (error != null) {
            Chain.Companion.create().map(new ALambdaS948S0100000_11(error, 471));
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("load minigame fileDao from MiniAppSources");
        return chainCreate.joinIfAbsent(this.b, new ALambdaS948S0100000_11(this, 473));
    }

    public final void reportAppConfigEvent() {
        String startPage;
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null && InteractionSdkKt.openGameUseInteractionSdk(schemeInfo)) {
            BdpLogger.e(this.TAG, "reportAppConfigEvent(abort) because interactionGame");
            return;
        }
        SchemaInfo schemeInfo2 = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo2 == null || (startPage = schemeInfo2.getStartPage()) == null) {
            startPage = "";
        }
        loadMiniGameFileDaoAndConfig(startPage).map(AFLambdaS424S0000000_11.get$arr$(170)).certain(new ALambdaS101S0100100_11(SystemClock.elapsedRealtime(), this, 3)).start();
    }

    public final void onUpdateFailed() {
        BdpLogger.i(this.TAG, "async update mini app meta failed");
        try {
            if (!Intrinsics.areEqual(getAppContext().getAppInfo().getGameEngineType(), "Unity") && !Intrinsics.areEqual(getAppContext().getAppInfo().getGameEngineType(), "UnityInstantGame")) {
                ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(((CpApiService) getAppContext().getService(CpApiService.class)).getApiRuntime(), "onUpdateFailed", BdpCpApiInvokeParam.EMPTY).build());
            } else {
                ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).cacheNativeEvent(getAppContext(), "onUpdateFailed", BdpCpApiInvokeParam.EMPTY.getData().toJson());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pk.pkg1", "oufai", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("onUpdateVersionFailed", e);
        }
    }

    public final void onUpdateReady() {
        BdpLogger.i(this.TAG, "onPkgAsyncSuccess");
        try {
            if (!Intrinsics.areEqual(getAppContext().getAppInfo().getGameEngineType(), "Unity") && !Intrinsics.areEqual(getAppContext().getAppInfo().getGameEngineType(), "UnityInstantGame")) {
                ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(((CpApiService) getAppContext().getService(CpApiService.class)).getApiRuntime(), "onUpdateReady", BdpCpApiInvokeParam.EMPTY).build());
            } else {
                ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).cacheNativeEvent(getAppContext(), "onUpdateReady", BdpCpApiInvokeParam.EMPTY.getData().toJson());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pk.pkg1", "ourea2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("onCheckForUpdate", e);
        }
    }

    public final Chain<Pair<MiniAppFileDao, AppConfig>> loadMiniGameFileDaoAndConfig(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        return loadMiniGameFileDao().join(new ALambdaS142S1000000_11(pageUrl, 34));
    }

    public final Set<String> syncGetPkgFileList(String dirPath) {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        String strRegularPath = MiniAppSources.regularPath(dirPath);
        PkgReader pkgReaderSyncGetPkgReader = syncGetPkgReader(strRegularPath);
        if (pkgReaderSyncGetPkgReader == null) {
            return new HashSet();
        }
        return pkgReaderSyncGetPkgReader.getPkgFileListSync(strRegularPath);
    }

    public final PkgReader syncGetPkgReader(String str) {
        return (PkgReader) loadMiniGameFileDao().map(new ALambdaS142S1000000_11(str, 38)).getOrNull();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PkgSources(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.TAG = "PkgSources";
        this.a = BdpTask.Companion.produceGroup(1);
        this.b = new AbsentValue<>();
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 438));
    }

    public final Chain<List<PkgReader>> loadPageDependAllPkgReader(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        if (getAppContext().getAppInfo().isSCGame()) {
            return getSCPkgService().loadPageDependAllPkgReader(pageUrl);
        }
        return loadMiniGameFileDao().map(new ALambdaS142S1000000_11(MiniAppSources.regularPath(pageUrl), 35));
    }

    public final Chain<byte[]> loadPkgFileData(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (getAppContext().getAppInfo().isSCGame()) {
            return getSCPkgService().loadPkgFileData(path);
        }
        return loadMiniGameFileDao().join(new ALambdaS142S1000000_11(MiniAppSources.regularPath(path), 36));
    }

    public final boolean syncCheckDirectoryOfPkg(String pathDir) {
        Intrinsics.checkNotNullParameter(pathDir, "pathDir");
        if (getAppContext().getAppInfo().isSCGame()) {
            return getSCPkgService().syncCheckDirectoryOfPkg(pathDir);
        }
        String strRegularPath = MiniAppSources.regularPath(pathDir);
        PkgReader pkgReaderSyncGetPkgReader = syncGetPkgReader(strRegularPath);
        if (pkgReaderSyncGetPkgReader == null) {
            return false;
        }
        return pkgReaderSyncGetPkgReader.checkDirectoryOfPkgSync(strRegularPath);
    }

    public final String syncExtractFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (getAppContext().getAppInfo().isSCGame()) {
            return getSCPkgService().syncExtractFile(path);
        }
        return (String) loadMiniGameFileDao().map(new ALambdaS142S1000000_11(MiniAppSources.regularPath(path), 37)).getOrNull();
    }

    public final TTAPkgFile syncFindFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (getAppContext().getAppInfo().isSCGame()) {
            return getSCPkgService().syncFindFile(path);
        }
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

    public final byte[] syncLoadPkgFileDao(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (getAppContext().getAppInfo().isSCGame()) {
            return getSCPkgService().syncLoadPkgFileDao(path);
        }
        return loadPkgFileData(path).getOrNull();
    }

    public final void onCheckForUpdate(boolean z) {
        try {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCheckForUpdate:");
            sb.append(z);
            BdpLogger.i(str, StringBuilderCache.release(sb));
            if (!Intrinsics.areEqual(getAppContext().getAppInfo().getGameEngineType(), "Unity") && !Intrinsics.areEqual(getAppContext().getAppInfo().getGameEngineType(), "UnityInstantGame")) {
                IApiRuntime apiRuntime = ((CpApiService) getAppContext().getService(CpApiService.class)).getApiRuntime();
                JsRuntimeService jsRuntimeService = (JsRuntimeService) getAppContext().getService(JsRuntimeService.class);
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                OnCheckForUpdateApiInvokeParamBuilder onCheckForUpdateApiInvokeParamBuilderCreate = OnCheckForUpdateApiInvokeParamBuilder.create();
                onCheckForUpdateApiInvokeParamBuilderCreate.hasUpdate(Boolean.valueOf(z));
                BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onCheckForUpdateApiInvokeParamBuilderCreate.build();
                Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …                 .build()");
                jsRuntimeService.handleApiInvoke(companion.create(apiRuntime, "onCheckForUpdate", bdpCpApiInvokeParamBuild).build());
                return;
            }
            IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
            BdpAppContext appContext = getAppContext();
            OnCheckForUpdateApiInvokeParamBuilder onCheckForUpdateApiInvokeParamBuilderCreate2 = OnCheckForUpdateApiInvokeParamBuilder.create();
            onCheckForUpdateApiInvokeParamBuilderCreate2.hasUpdate(Boolean.valueOf(z));
            iBdpScGameService.cacheNativeEvent(appContext, "onCheckForUpdate", onCheckForUpdateApiInvokeParamBuilderCreate2.build().getData().toJson());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pk.pkg1", "ochfou", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("onCheckForUpdate", e);
        }
    }

    public final void asyncUpdateMiniAppMetaAndPkg(Context context, SchemaInfo schema, MiniAppMetaInfo curMetaInfo, AsyncUpdateMetaCallback asyncUpdateMetaCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(curMetaInfo, "curMetaInfo");
        if (schema.isLocalTest()) {
            return;
        }
        if (Intrinsics.areEqual(curMetaInfo.source, MetaSource.Net.INSTANCE)) {
            BdpLogger.i(this.TAG, "curMetaInfo.source==net");
            C482310Ip0.LJJJJLI(getAppContext(), true, getAppContext().getAppInfo().getVersion(), getAppContext().getAppInfo().getVersionCode());
        } else {
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.postOnIO();
            chainCreate.join(new ALambdaS587S0200000_11(context, schema, 197)).map(new ALambdaS948S0100000_11(curMetaInfo, 468)).join(new ALambdaS172S0400000_11(context, curMetaInfo, asyncUpdateMetaCallback, this, 29)).start();
        }
    }

    public final void asyncUpdatePkg(Context context, MiniAppMetaInfo miniAppMetaInfo, final Function0<Unit> function0, final Function0<Unit> function02) {
        if (getAppContext().getAppInfo().isSCGame()) {
            IBdpUnityGamePkgManagerService iBdpUnityGamePkgManagerService = (IBdpUnityGamePkgManagerService) BdpManager.getInst().getService(IBdpUnityGamePkgManagerService.class);
            SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
            Intrinsics.checkNotNull(schemeInfo);
            iBdpUnityGamePkgManagerService.refresh(context, schemeInfo, false, TriggerType.async, miniAppMetaInfo, function0, function02).start();
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Chain<N> map = Chain.Companion.create().map(new ALambdaS331S0300000_11(context, (Context) miniAppMetaInfo, (MiniAppMetaInfo) objectRef, (Ref.ObjectRef<MiniAppFileDao>) 149));
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onIO();
        builder.group(this.a);
        map.postOnTask(builder);
        Chain map2 = map.asList((AnonymousClass2) new Function2<Flow, List<? extends MiniAppPkgInfo>, List<? extends MiniAppPkgInfo>>() { // from class: com.minigame.merge.miniapp.pkg.PkgSources.asyncUpdatePkg.2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends MiniAppPkgInfo> invoke(Flow flow, List<? extends MiniAppPkgInfo> list) {
                Flow asList = flow;
                List<? extends MiniAppPkgInfo> it = list;
                Intrinsics.checkNotNullParameter(asList, "$this$asList");
                Intrinsics.checkNotNullParameter(it, "it");
                return it;
            }
        }).eachJoin(new ALambdaS948S0100000_11(objectRef, (Ref.ObjectRef<MiniAppFileDao>) 470)).map(new Function2<Flow, List<? extends Exception>, Unit>() { // from class: com.minigame.merge.miniapp.pkg.PkgSources.asyncUpdatePkg.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, List<? extends Exception> list) {
                Flow map3 = flow;
                List<? extends Exception> it = list;
                Intrinsics.checkNotNullParameter(map3, "$this$map");
                Intrinsics.checkNotNullParameter(it, "it");
                function0.invoke();
                return Unit.INSTANCE;
            }
        });
        final Function2<Flow, Exception, Unit> function2 = new Function2<Flow, Exception, Unit>() { // from class: com.minigame.merge.miniapp.pkg.PkgSources.asyncUpdatePkg.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Exception exc) {
                Exception it = exc;
                Intrinsics.checkNotNullParameter(flow, "$this$catch");
                Intrinsics.checkNotNullParameter(it, "it");
                function02.invoke();
                return Unit.INSTANCE;
            }
        };
        map2.catchJava(Exception.class, new ICnCall() { // from class: X.0HpD
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function22 = function2;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function22.invoke(flow, param);
            }
        }).start();
    }
}
