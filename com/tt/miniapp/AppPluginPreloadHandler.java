package com.tt.miniapp;

import X.InterfaceC471810IVk;
import android.app.Application;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager;
import com.tt.miniapp.process.manager.base.ProcessManager;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AppPluginPreloadHandler {
    public static final AppPluginPreloadHandler INSTANCE = new AppPluginPreloadHandler();

    /* JADX WARN: Type inference failed for: r0v6, types: [com.tt.miniapp.AppPluginPreloadHandler$silenceUpdate$stateListener$1] */
    @JvmStatic
    public static final void silenceUpdate(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!ProcessManager.hasGameProcessExist() && !ProcessManager.isAppXProcessExist()) {
            PluginSources.LJFF(context, new InterfaceC471810IVk() { // from class: com.tt.miniapp.AppPluginPreloadHandler$silenceUpdate$stateListener$1
                @Override // X.InterfaceC471810IVk
                public void onRefreshStart(String pluginName) {
                    Intrinsics.checkNotNullParameter(pluginName, "pluginName");
                    if (DebugUtil.DEBUG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("plugin refresh start:");
                        sb.append(pluginName);
                        BdpLogger.i("AppPluginPreloadHandler", StringBuilderCache.release(sb));
                    }
                }

                @Override // X.InterfaceC471810IVk
                public void onRefreshError(String pluginName, String errMsg) {
                    Intrinsics.checkNotNullParameter(pluginName, "pluginName");
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("plugin refresh error:");
                    sb.append(pluginName);
                    sb.append(" errMsg:");
                    sb.append(errMsg);
                    BdpLogger.e("AppPluginPreloadHandler", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC471810IVk
                public void onRefreshFinish(String pluginName, PluginFileDao fileDao, SchemaInfo schemaInfo, PkgReader pkgReader) {
                    Intrinsics.checkNotNullParameter(pluginName, "pluginName");
                    Intrinsics.checkNotNullParameter(fileDao, "fileDao");
                    Intrinsics.checkNotNullParameter(pkgReader, "pkgReader");
                    if (DebugUtil.DEBUG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("plugin refresh finish:");
                        sb.append(pluginName);
                        BdpLogger.i("AppPluginPreloadHandler", StringBuilderCache.release(sb));
                    }
                    AppPluginPreloadHandler.INSTANCE.prefetchTTRequestData(context, fileDao, pkgReader, schemaInfo);
                }
            });
        } else {
            BdpLogger.e("AppPluginPreloadHandler", "silenceUpdateForSdkLaunch fail: miniAppProcessExist");
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [com.tt.miniapp.AppPluginPreloadHandler$preloadUpdate$stateListener$1] */
    @JvmStatic
    public static final void preloadUpdate(final Context context, List<BdpAppPreloadEntity> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r6 = new InterfaceC471810IVk() { // from class: com.tt.miniapp.AppPluginPreloadHandler$preloadUpdate$stateListener$1
            @Override // X.InterfaceC471810IVk
            public void onRefreshStart(String pluginName) {
                Intrinsics.checkNotNullParameter(pluginName, "pluginName");
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("plugin refresh start:");
                    sb.append(pluginName);
                    BdpLogger.i("AppPluginPreloadHandler", StringBuilderCache.release(sb));
                }
            }

            @Override // X.InterfaceC471810IVk
            public void onRefreshError(String pluginName, String errMsg) {
                Intrinsics.checkNotNullParameter(pluginName, "pluginName");
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("plugin refresh error:");
                sb.append(pluginName);
                sb.append(" errMsg:");
                sb.append(errMsg);
                BdpLogger.e("AppPluginPreloadHandler", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC471810IVk
            public void onRefreshFinish(String pluginName, PluginFileDao fileDao, SchemaInfo schemaInfo, PkgReader pkgReader) {
                Intrinsics.checkNotNullParameter(pluginName, "pluginName");
                Intrinsics.checkNotNullParameter(fileDao, "fileDao");
                Intrinsics.checkNotNullParameter(pkgReader, "pkgReader");
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("plugin refresh finish:");
                    sb.append(pluginName);
                    BdpLogger.i("AppPluginPreloadHandler", StringBuilderCache.release(sb));
                }
                AppPluginPreloadHandler.INSTANCE.prefetchTTRequestData(context, fileDao, pkgReader, schemaInfo);
            }
        };
        Application application = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (list != null) {
            for (BdpAppPreloadEntity bdpAppPreloadEntity : list) {
                String startPagePath = bdpAppPreloadEntity.getSchemaInfo().getStartPagePath();
                String pluginName = PluginFileManager.getPluginName(startPagePath);
                if (pluginName != null && pluginName.length() != 0 && !MiniAppIndustrySdkManager.LJIILL(startPagePath)) {
                    Intrinsics.checkNotNullExpressionValue(application, "application");
                    PluginSources.LIZLLL(application, pluginName, bdpAppPreloadEntity.getSchemaInfo(), TriggerType.preload, r6);
                }
            }
        }
    }

    public final void prefetchTTRequestData(Context context, PluginFileDao pluginFileDao, PkgReader pkgReader, SchemaInfo schemaInfo) {
        if (schemaInfo != null) {
            PreTTRequestManager.INSTANCE.prefetchOnPreloadPkg(context, schemaInfo, pkgReader, 0, pluginFileDao.metaInfo.getVersion());
        }
    }
}
