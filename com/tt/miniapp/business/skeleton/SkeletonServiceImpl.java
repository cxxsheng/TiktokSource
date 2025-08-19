package com.tt.miniapp.business.skeleton;

import X.C0IXY;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SkeletonServiceImpl extends SkeletonService {
    public final BdpAppContext context;
    public boolean enableSkeleton;
    public boolean isLoadedEnableSkeleton;
    public final Lazy strategyConfig$delegate;

    public final BdpAppContext getContext() {
        return this.context;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService
    public int getSkeletonStrategy() {
        return getStrategyConfig();
    }

    private final int getStrategyConfig() {
        return ((Number) this.strategyConfig$delegate.getValue()).intValue();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService
    public void removeSkeleton() {
        ((LoadStateManager) getAppContext().getService(LoadStateManager.class)).pageSkeletonShowing = 0;
        ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getMiniAppView().removeLoadingViewByExp();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService
    public boolean isSkeletonShowLoadingIcon() {
        Boolean bool;
        String pagePath = ((LoadStateManager) getAppContext().getService(LoadStateManager.class)).currentSkeletonPage;
        AppConfig appConfigCache = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache == null) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue(pagePath, "pagePath");
        PathConfig pathConfig = appConfigCache.getPathConfig(pagePath);
        if (pathConfig != null && (bool = (Boolean) pathConfig.LJIILJJIL.getValue()) != null) {
            return bool.booleanValue();
        }
        JSONObject jSONObject = (JSONObject) appConfigCache.LJIIL.getValue();
        if (jSONObject == null) {
            return false;
        }
        return jSONObject.optBoolean("showEntranceLoading");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService
    public boolean isStartPageSkeleton() {
        String str;
        List<String> listLIZLLL;
        int skeletonStrategy = getSkeletonStrategy();
        if ((skeletonStrategy != 2 && skeletonStrategy != 3 && skeletonStrategy != 4) || !this.enableSkeleton) {
            return false;
        }
        C0IXY startPageVerifyResult = ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).getStartPageVerifyResult();
        if (startPageVerifyResult != null) {
            str = startPageVerifyResult.LIZIZ;
        } else {
            str = null;
        }
        AppConfig appConfigCache = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache == null || (listLIZLLL = appConfigCache.LIZLLL()) == null || !CollectionsKt___CollectionsKt.contains(listLIZLLL, str)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService
    public void loadSkeleton() {
        String str;
        LoadStateManager loadStateManager = (LoadStateManager) getAppContext().getService(LoadStateManager.class);
        loadStateManager.isLoadedSkeleton = 1;
        loadStateManager.pageSkeletonShowing = 1;
        String str2 = loadStateManager.currentSkeletonPage;
        C0IXY startPageVerifyResult = ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).getStartPageVerifyResult();
        if (startPageVerifyResult != null) {
            str = startPageVerifyResult.LIZIZ;
        } else {
            str = null;
        }
        boolean zEquals = TextUtils.equals(str2, str);
        if (zEquals && getShowLoading()) {
            ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).removeLoadingWithAnimator();
        }
        InnerEventHelper.mpSkeletonShow(this.context, zEquals, str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkeletonServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.strategyConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 516));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService
    public boolean enableSkeleton(SchemaInfo schemaInfo) {
        List<String> listOptListString;
        if (this.isLoadedEnableSkeleton) {
            return this.enableSkeleton;
        }
        boolean z = false;
        if (schemaInfo == null) {
            return false;
        }
        JSONObject jSONObject = SettingsDAO.getJSONObject(this.context.getApplicationContext(), Settings.BDP_SKELETON_CONFIG);
        if (jSONObject != null && (listOptListString = MiniAppSettingsHelper.optListString(jSONObject, "skeleton_scene_block_list")) != null && listOptListString.contains(schemaInfo.getScene())) {
            z = true;
        }
        boolean z2 = !z;
        this.enableSkeleton = z2;
        this.isLoadedEnableSkeleton = true;
        return z2;
    }
}
