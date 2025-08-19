package com.bytedance.bdp.app.miniapp.pkg.base;

import android.content.Context;
import android.net.Uri;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsSCPkgSource extends ContextService<BdpAppContext> {
    public abstract Chain<JsLoaderBase.AsyncLoadData> asyncLoadPkgFile(String str);

    public abstract Chain<JsLoaderBase.AsyncLoadData> asyncLoadUrl(String str);

    public abstract void asyncUpdateMiniAppMeta(Context context, SchemaInfo schemaInfo, MiniAppMetaInfo miniAppMetaInfo, AsyncUpdateMetaCallback asyncUpdateMetaCallback);

    public abstract void checkAppConfigPreloadRule(String str);

    public abstract Uri getAbsolutePath(String str, int i);

    public abstract AppConfig getAppConfigCache();

    public abstract AppConfig getAppConfigCache(String str);

    public abstract MiniAppFileDao getMiniAppFileDaoCache();

    public abstract Chain<AppConfig> loadAppConfig(String str);

    public abstract Chain<List<PkgFileData>> loadFrameJs(String str);

    public abstract Uri loadMedia(String str);

    public abstract Chain<MiniAppFileDao> loadMiniAppFileDao();

    public abstract Chain<Pair<MiniAppFileDao, AppConfig>> loadMiniAppFileDaoAndConfig(String str);

    public abstract Chain<List<String>> loadPageDependAllAppService(String str);

    public abstract Chain<List<PkgReader>> loadPageDependAllPkgReader(String str);

    public abstract Chain<byte[]> loadPkgFileData(String str);

    public abstract Chain<PluginFileDao> loadPluginFileDao(String str);

    public abstract Chain<Pair<PluginFileDao, AppConfig>> loadPluginFileDaoAndConfig(String str);

    public abstract Chain<String> loadStartAppServicePath(String str);

    public abstract void reportMetaTimeline(MiniAppMetaInfo miniAppMetaInfo);

    public abstract void setFileDao(MiniAppFileDao miniAppFileDao);

    public abstract boolean syncCheckDirectoryOfPkg(String str);

    public abstract String syncExtractFile(String str);

    public abstract TTAPkgFile syncFindFile(String str);

    public abstract TTAPkgFile syncFindFileInMainPkg(String str);

    public abstract Set<String> syncGetPkgFileList(String str);

    public abstract byte[] syncLoadMainPkgFileDao(String str);

    public abstract byte[] syncLoadPkgFileDao(String str);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsSCPkgSource(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
