package com.bytedance.bdp.app.miniapp.pkg.base;

import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsPkgSource extends ContextService<BdpAppContext> {
    public abstract void asyncUpdateMiniAppMetaAndPkg(Context context, SchemaInfo schemaInfo, MiniAppMetaInfo miniAppMetaInfo, AsyncUpdateMetaCallback asyncUpdateMetaCallback);

    public abstract void checkAppConfigPreloadRule(String str);

    public abstract AppConfig getAppConfigCache();

    public abstract AppConfig getAppConfigCache(String str);

    public abstract MiniAppFileDao getMiniAppFileDaoCache();

    public abstract Chain<AppConfig> loadAppConfig(String str);

    public abstract Chain<List<PkgFileData>> loadFrameJs(String str);

    public abstract Chain<MiniAppFileDao> loadMiniAppFileDao();

    public abstract Chain<List<String>> loadPageDependAllAppService(String str);

    public abstract Chain<List<PkgReader>> loadPageDependAllPkgReader(String str);

    public abstract Chain<byte[]> loadPkgFileData(String str);

    public abstract Chain<PluginFileDao> loadPluginFileDao(String str);

    public abstract Chain<String> loadStartAppServicePath(String str);

    public abstract Chain<Throwable> pageOpenDependAllPkgUsable(String str);

    public abstract boolean syncCheckDirectoryOfPkg(String str);

    public abstract String syncExtractFile(String str);

    public abstract TTAPkgFile syncFindFile(String str);

    public abstract TTAPkgFile syncFindFileInMainPkg(String str);

    public abstract Set<String> syncGetPkgFileList(String str);

    public abstract byte[] syncLoadMainPkgFileDao(String str);

    public abstract byte[] syncLoadPkgFileDao(String str);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsPkgSource(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final Chain<Pair<MiniAppFileDao, AppConfig>> loadMiniAppFileDaoAndConfig(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        return loadMiniAppFileDao().join(new ALambdaS230S1100000_11(this, pageUrl, 19));
    }

    public final Chain<Pair<PluginFileDao, AppConfig>> loadPluginFileDaoAndConfig(String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        return loadPluginFileDao(pluginName).join(new ALambdaS948S0100000_11(this, 106));
    }

    public final void tryAddToAppConfig(AppConfig appConfig) {
        String str = appConfig.pluginName;
        if (str == null) {
            return;
        }
        loadMiniAppFileDaoAndConfig("").map(new ALambdaS230S1100000_11(str, appConfig, 20)).start(AFLambdaS364S0000000_11.get$arr$(12));
    }

    public static /* synthetic */ void asyncUpdateMiniAppMetaAndPkg$default(AbsPkgSource absPkgSource, Context context, SchemaInfo schemaInfo, MiniAppMetaInfo miniAppMetaInfo, AsyncUpdateMetaCallback asyncUpdateMetaCallback, int i, Object obj) {
        if (obj == null) {
            if ((i & 8) != 0) {
                asyncUpdateMetaCallback = null;
            }
            absPkgSource.asyncUpdateMiniAppMetaAndPkg(context, schemaInfo, miniAppMetaInfo, asyncUpdateMetaCallback);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: asyncUpdateMiniAppMetaAndPkg");
    }
}
