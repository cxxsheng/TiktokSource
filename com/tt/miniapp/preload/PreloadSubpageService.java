package com.tt.miniapp.preload;

import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.util.PageUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PreloadSubpageService {
    public static final PreloadSubpageService INSTANCE = new PreloadSubpageService();
    public static final Lazy entranceFormWithFPConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(925));

    private final JSONObject getEntranceFormWithFPConfig() {
        return (JSONObject) entranceFormWithFPConfig$delegate.getValue();
    }

    public final boolean relaunchIfNeed(BdpAppContext bdpAppContext) {
        String entryPath;
        AbsPkgSource absPkgSource;
        AppConfig appConfigCache;
        IAppInfo appInfo;
        SchemaInfo schemeInfo;
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null && (schemeInfo = appInfo.getSchemeInfo()) != null) {
            entryPath = schemeInfo.getStartPage();
        } else {
            entryPath = null;
        }
        if (entryPath == null || entryPath.length() == 0 || bdpAppContext == null || (absPkgSource = (AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)) == null || (appConfigCache = absPkgSource.getAppConfigCache()) == null) {
            return false;
        }
        String currentPageUrl = ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPageUrl();
        if (!PageUtil.isPageValidate(appConfigCache, entryPath)) {
            entryPath = appConfigCache.getEntryPath();
        }
        if (!Intrinsics.areEqual(PageUtil.getCleanPath(entryPath), PageUtil.getCleanPath(currentPageUrl)) || !PageUtil.equalQuery(entryPath, currentPageUrl)) {
            return true;
        }
        return false;
    }

    public final long getFPDelayTime(String entranceForm, long j) {
        Intrinsics.checkNotNullParameter(entranceForm, "entranceForm");
        return getEntranceFormWithFPConfig().optLong(entranceForm, j);
    }

    public final void preloadPageFrame(BdpAppContext appContext, String preloadId, PreloadEntryType entryType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        BdpLogger.d("PreloadSubpageService", "preloadPageFrame");
        ((AbsPkgSource) appContext.getService(AbsPkgSource.class)).loadMiniAppFileDao().join(new ALambdaS180S1200000_11(appContext, preloadId, entryType, 48)).start();
    }
}
