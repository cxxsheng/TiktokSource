package com.bytedance.bdp.app.miniapp.business.launch.contextservice;

import X.C0IZT;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.time.CustomizeTimer;
import com.tt.miniapphost.util.TimeMeter;

/* loaded from: classes4.dex */
public class LoadStateManager extends ContextService<BdpAppContext> {
    public volatile String a;
    public volatile String b;
    public RequestType basePkgSource;
    public volatile TimeMeter c;
    public String currentSkeletonPage;
    public volatile TimeMeter d;
    public long downloadTTWebViewCost;
    public volatile TimeMeter e;
    public volatile CustomizeTimer f;
    public PluginFileDao fileDao;
    public volatile String g;
    public Long hotReloadDuration;
    public String hotReloadResult;
    public boolean isIndependentPkg;
    public int isLoadedSkeleton;
    public boolean isLocalBasePkg;
    public boolean isLocalMeta;
    public boolean isLocalSubPkg;
    public int isPreloadHtml;
    public int isPreloadJsSdk;
    public int isShowedLoading;
    public int pageSkeletonShowing;
    public int pkgConfigCount;
    public int startUpSubPkgCount;
    public RequestType subPkgSource;
    public String ttwebViewLoadResult;
    public int usePredefineJsc;
    public int usePreloadFrame;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public String getBulletLoadState() {
        return this.b;
    }

    public String getLoadState() {
        return this.a;
    }

    public String getLoadingBgState() {
        return this.g;
    }

    public long getDuration() {
        return TimeMeter.nowAfterStart(this.c);
    }

    public long getTotalDuration() {
        return TimeMeter.nowAfterStart(this.d);
    }

    public final boolean isPageSkeletonShowing() {
        if (this.pageSkeletonShowing == 1) {
            return true;
        }
        return false;
    }

    public void startRenderTime() {
        this.e = TimeMeter.newAndStart();
    }

    public void stopRenderTime() {
        TimeMeter.stop(this.e);
    }

    public long getOpenDuration() {
        if (this.f != null) {
            return this.f.getTime();
        }
        return 0L;
    }

    public int getStartUpSubPkgCacheType() {
        if (!this.isLocalBasePkg) {
            if (!this.isLocalSubPkg) {
                return 0;
            }
            if (this.isLocalSubPkg) {
                return 2;
            }
            return 3;
        }
        if (!this.isLocalSubPkg) {
            return 1;
        }
        return 3;
    }

    public String getStartUpSubPkgType() {
        if (this.isIndependentPkg) {
            return "independent";
        }
        if (this.startUpSubPkgCount > 1) {
            return "part";
        }
        if (this.pkgConfigCount == 1) {
            return "no_subpkg";
        }
        return "main";
    }

    public final void updateLoadResult() {
        InnerEventHelper.mpLoadResultInner(getAppContext(), new ErrorCodeEvent(C0IZT.d, "process killed", null, null), getDuration(), "cancel", getOpenDuration(), getTotalDuration());
    }

    public void setEntranceClickMeterTime(TimeMeter timeMeter) {
        this.d = timeMeter;
    }

    public void setLaunchProfileTime(CustomizeTimer customizeTimer) {
        this.f = customizeTimer;
    }

    public void setLoadStartTime(TimeMeter timeMeter) {
        this.c = timeMeter;
    }

    public void setLoadingBgState(String str) {
        this.g = str;
        updateLoadResult();
    }

    public void reportPreloadResult(String str) {
        InnerEventHelper.mpPreloadResult(getAppContext(), str, TimeMeter.stop(this.e));
    }

    public void setPkgSourceState(RequestType requestType) {
        if (this.basePkgSource == null) {
            this.basePkgSource = requestType;
            this.subPkgSource = requestType;
        }
    }

    public void setBulletLoadState(String str) {
        this.b = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("r60508: setBulletLoadState: ");
        sb.append(str);
        BdpLogger.i("LoadStateManager", StringBuilderCache.release(sb));
    }

    public LoadStateManager(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.a = "mini_process_unknown";
        this.b = "unknown";
        this.downloadTTWebViewCost = -2L;
        this.ttwebViewLoadResult = "";
        this.hotReloadResult = "";
        this.hotReloadDuration = 0L;
        this.usePreloadFrame = 0;
        this.isPreloadHtml = 0;
        this.isPreloadJsSdk = 0;
        this.usePredefineJsc = 0;
        this.isLocalMeta = false;
        this.pkgConfigCount = 0;
        this.startUpSubPkgCount = 0;
        this.isIndependentPkg = false;
        this.isLocalBasePkg = false;
        this.isLocalSubPkg = false;
        this.isLoadedSkeleton = 0;
        this.isShowedLoading = 0;
        this.pageSkeletonShowing = 0;
        this.currentSkeletonPage = "";
        this.g = "no_image";
    }

    public void setLoadState(String str) {
        this.a = str;
        if (this.c == null) {
            return;
        }
        updateLoadResult();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("r60508: updateLoadState: ");
        sb.append(str);
        BdpLogger.i("LoadStateManager", StringBuilderCache.release(sb));
    }

    public void reportRenderTime(String str, String str2) {
        InnerEventHelper.mpRenderResult(getAppContext(), str, TimeMeter.stop(this.e), str2);
    }
}
