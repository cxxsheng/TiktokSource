package com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice;

import X.C0J9U;
import X.C482310Ip0;
import X.C484070Irq;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class LoadStateManager extends ContextService<BdpAppContext> {
    public RequestType basePkgSource;
    public GameEngineType curGameEngineType;
    public String gameEngineVersion;
    public boolean isDomready;
    public boolean isIndependentPkg;
    public boolean isLocalBasePkg;
    public boolean isLocalMeta;
    public boolean isLocalPlugPkg;
    public boolean isLocalSubPkg;
    public boolean isMglPluginReadyBeforeOpen;
    public volatile TimeMeter mBeginRenderTime;
    public volatile TimeMeter mEntranceClickMeterTime;
    public volatile C484070Irq mLaunchProfileTime;
    public volatile TimeMeter mLoadStartTime;
    public volatile String mLoadState;
    public volatile String mLoadingBgState;
    public volatile String mRenderType;
    public volatile JSONObject mUnityLoadResultParams;
    public int pkgConfigCount;
    public int startUpAbFlag;
    public int startUpSubPkgCount;
    public RequestType subPkgSource;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public String getLoadState() {
        return this.mLoadState;
    }

    public String getLoadingBgState() {
        return this.mLoadingBgState;
    }

    public String getRenderType() {
        return this.mRenderType;
    }

    public JSONObject getUnityLoadResultParams() {
        return this.mUnityLoadResultParams;
    }

    public boolean isMglPluginReadyBeforeOpen() {
        return this.isMglPluginReadyBeforeOpen;
    }

    public long getDuration() {
        return TimeMeter.nowAfterStart(this.mLoadStartTime);
    }

    public long getTotalDuration() {
        return TimeMeter.nowAfterStart(this.mEntranceClickMeterTime);
    }

    public void resetRenderType() {
        this.mRenderType = "standard";
    }

    public void startRenderTime() {
        this.mBeginRenderTime = TimeMeter.newAndStart();
    }

    public void stopRenderTime() {
        TimeMeter.stop(this.mBeginRenderTime);
    }

    public long getOpenDuration() {
        if (this.mLaunchProfileTime != null) {
            return this.mLaunchProfileTime.LIZ();
        }
        return 0L;
    }

    private void updateLoadResult() {
        final BdpAppContext appContext = getAppContext();
        final long duration = getDuration();
        final long openDuration = getOpenDuration();
        final long totalDuration = getTotalDuration();
        int i = C482310Ip0.LIZIZ;
        C0J9U.LJFF(new Runnable() { // from class: X.0IbG
            public CallbackRunnable _d_p;
            public final /* synthetic */ String c = "cancel";
            public final /* synthetic */ String d = "process killed";

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaPLJFF = C482310Ip0.LJFF(appContext, duration, this.c, this.d, openDuration, totalDuration, false, false);
                c473260IaPLJFF.LIZ.kv("__inner_handled", Boolean.TRUE);
                c473260IaPLJFF.LIZ();
            }
        }, ThreadPools.backGround(), true);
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

    public void setEntranceClickMeterTime(TimeMeter timeMeter) {
        this.mEntranceClickMeterTime = timeMeter;
    }

    public void setLaunchProfileTime(C484070Irq c484070Irq) {
        this.mLaunchProfileTime = c484070Irq;
    }

    public void setLoadStartTime(TimeMeter timeMeter) {
        this.mLoadStartTime = timeMeter;
    }

    public void setMglPluginReadyBeforeOpen(boolean z) {
        this.isMglPluginReadyBeforeOpen = z;
    }

    public void setRenderType(String str) {
        this.mRenderType = str;
    }

    public void setLoadingBgState(String str) {
        this.mLoadingBgState = str;
        updateLoadResult();
    }

    public void setPkgSourceState(RequestType requestType) {
        if (this.basePkgSource == null) {
            this.basePkgSource = requestType;
            this.subPkgSource = requestType;
        }
    }

    public LoadStateManager(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mLoadState = "mini_process_unknown";
        this.mLoadingBgState = "no_image";
        this.mUnityLoadResultParams = new JSONObject();
        this.mRenderType = "standard";
    }

    public void reportPreloadResult(final String str) {
        final BdpAppContext appContext = getAppContext();
        final long jStop = TimeMeter.stop(this.mBeginRenderTime);
        int i = C482310Ip0.LIZIZ;
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0IZ3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_preload_result", appContext, null, null);
                c473260IaPLIZ.LIZ.kv("result_type", str);
                c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(jStop));
                c473260IaPLIZ.LIZ();
            }
        });
    }

    public void setLoadState(String str) {
        this.mLoadState = str;
        if (this.mLoadStartTime == null) {
            return;
        }
        updateLoadResult();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("r60508: updateLoadState: ");
        sb.append(str);
        AppBrandLogger.i("LoadStateManager", StringBuilderCache.release(sb));
    }

    public void updateUnityGameState(Map<String, Object> map) {
        int iIntValue;
        boolean zBooleanValue;
        int iIntValue2;
        Object obj = map.get("localPkgCount");
        if (obj instanceof Integer) {
            iIntValue = ((Integer) obj).intValue();
        } else {
            iIntValue = 0;
        }
        Object obj2 = map.get("downMainPkg");
        if (obj2 instanceof Boolean) {
            zBooleanValue = ((Boolean) obj2).booleanValue();
        } else {
            zBooleanValue = true;
        }
        Object obj3 = map.get("netPkgCount");
        if (obj3 instanceof Integer) {
            iIntValue2 = ((Integer) obj3).intValue();
        } else {
            iIntValue2 = 0;
        }
        this.pkgConfigCount = iIntValue + iIntValue2;
        this.startUpSubPkgCount = 1;
        this.isIndependentPkg = false;
        this.isLocalBasePkg = !zBooleanValue;
        this.isLocalSubPkg = false;
    }

    public void setCurGameEngine(GameEngineType gameEngineType, String str) {
        this.curGameEngineType = gameEngineType;
        this.gameEngineVersion = str;
    }

    public void reportRenderTime(String str, String str2) {
        C482310Ip0.LJJIJL(getAppContext(), str, TimeMeter.stop(this.mBeginRenderTime), str2);
    }

    public LoadStateManager addUnityLoadResultParam(String str, Object obj) throws JSONException {
        try {
            this.mUnityLoadResultParams.putOpt(str, obj);
            return this;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.bu.lau.con8.loa27", "auni1lorespar", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("LoadStateManager", "addUnityLoadResultParam error", e);
            return this;
        }
    }
}
