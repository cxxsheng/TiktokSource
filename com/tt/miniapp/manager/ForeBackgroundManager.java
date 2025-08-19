package com.tt.miniapp.manager;

import android.app.Activity;
import android.app.Application;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.memory.ResidentMemoryManager;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.secrecy.MiniAppSecrecyService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ForeBackgroundManager {
    public final BdpAppContext mAppContext;
    public BackgroundOverKillTimeCallback mBackgroundOverKillTimeCallback;
    public boolean mGoingBackground;
    public boolean mIsForeground;
    public volatile boolean mPauseBackgroundOverLimitTimeStrategy;
    public long mBeginBackgroundTime = -1;
    public long mLastForegroundTime = System.currentTimeMillis();
    public int mEnterBackgroundCount = 0;
    public boolean mHasKilledByUrgent = false;
    public final GroupConfig mForeBackgroundTaskGroup = BdpTask.produceGroup(1);
    public final List<ForeBackgroundService.ForeBackgroundListener> mForeBackgroundListener = new CopyOnWriteArrayList();
    public boolean mEnableBackgroundOverLimitTimeStrategy = true;
    public JSONObject mRemoteDebugConfig = MiniAppSettingsHelper.getSettings("bdp_remote_debug_config");
    public final Runnable mNotifyBackgroundOverLimitTimeRunnable = new Runnable() { // from class: com.tt.miniapp.manager.ForeBackgroundManager.4
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            ForeBackgroundManager.this.onBackgroundOverLimitTime();
        }
    };
    public final Runnable mNotifyBackgroundOverKillTimeRunnable = new Runnable() { // from class: com.tt.miniapp.manager.ForeBackgroundManager.5
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            if (ForeBackgroundManager.this.isBackground() && !ForeBackgroundManager.this.mPauseBackgroundOverLimitTimeStrategy) {
                ForeBackgroundManager foreBackgroundManager = ForeBackgroundManager.this;
                if (foreBackgroundManager.mEnableBackgroundOverLimitTimeStrategy) {
                    if (((BackgroundAudioService) foreBackgroundManager.mAppContext.getService(BackgroundAudioService.class)).bgAudioNeedKeepAliveCommand()) {
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("ForeBackgroundManager", "The littleapp has entered the background for more than a limited time.，But he was kept alive for bg audio.，Will not be killed.");
                            return;
                        }
                        return;
                    } else {
                        BackgroundOverKillTimeCallback backgroundOverKillTimeCallback = ForeBackgroundManager.this.mBackgroundOverKillTimeCallback;
                        if (backgroundOverKillTimeCallback != null && !backgroundOverKillTimeCallback.shouldKillApp()) {
                            return;
                        }
                        BdpLogger.i("ForeBackgroundManager", "notifyBackgroundOverKillTime", ForeBackgroundManager.this.mAppContext.getAppInfo().getAppId());
                        AppContextManager.finishAppContext(ForeBackgroundManager.this.mAppContext, CameraPositionSearchWaitTime.DEFAULT);
                        return;
                    }
                }
            }
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("ForeBackgroundManager", "not is background or pauseBackgroundOverLimitTIme");
            }
        }
    };
    public final Runnable mForbidShowShareFlowRunnable = new Runnable() { // from class: com.tt.miniapp.manager.ForeBackgroundManager.6
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(false);
        }
    };
    public final Runnable mRecoverShowShareFlowRunnable = new Runnable() { // from class: com.tt.miniapp.manager.ForeBackgroundManager.7
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(true);
        }
    };

    public interface BackgroundOverKillTimeCallback {
        boolean shouldKillApp();
    }

    public boolean isBackground() {
        return !this.mIsForeground;
    }

    private BdpTask.Builder getForeBackTaskBuilder() {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(this.mForeBackgroundTaskGroup);
        builder.onOWN();
        return builder;
    }

    public void clear() {
        this.mForeBackgroundListener.clear();
        BdpPool.cancelRunnable(this.mNotifyBackgroundOverLimitTimeRunnable);
        BdpPool.cancelRunnable(this.mNotifyBackgroundOverKillTimeRunnable);
    }

    public boolean isBackgroundOrGoingBackground() {
        if (!this.mGoingBackground && this.mIsForeground) {
            return false;
        }
        return true;
    }

    private long getStayBackgroundTime() {
        if (this.mBeginBackgroundTime == -1) {
            return -1L;
        }
        return System.currentTimeMillis() - this.mBeginBackgroundTime;
    }

    public boolean isStayBackgroundOverLimitTime() {
        if (this.mPauseBackgroundOverLimitTimeStrategy || getStayBackgroundTime() <= 5000) {
            return false;
        }
        return true;
    }

    public void resumeBackgroundOverLimitTimeStrategy() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ForeBackgroundManager", "resumeBackgroundOverLimitTimeStrategy mPauseBackgroundOverLimitTimeStrategy", Boolean.valueOf(this.mPauseBackgroundOverLimitTimeStrategy));
        }
        this.mPauseBackgroundOverLimitTimeStrategy = false;
    }

    private void checkShouldPauseOverLimitStrategy() {
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null) {
            Activity currentActivity = bdpAppContext.getCurrentActivity();
            if ((currentActivity instanceof FragmentActivity) && (currentActivity.getFragmentManager().findFragmentById(0) instanceof BdpActivityResultRequest.OnActivityResultFragment)) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("ForeBackgroundManager", "pauseBackgroundOverLimit for startActivityForResult");
                }
                pauseBackgroundOverLimitTimeStrategy();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBackground$0() {
        BdpLogger.i("ForeBackgroundManager", "JsRuntimeCache onBackground KillApp by urgentBaseBundle", this.mAppContext.getAppInfo().getAppId());
        AppContextManager.finishAppContext(this.mAppContext, 202);
    }

    public void onBackgroundOverLimitTime() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ForeBackgroundManager", "onBackgroundOverLimitTime");
        }
        BdpTask.Builder foreBackTaskBuilder = getForeBackTaskBuilder();
        foreBackTaskBuilder.runnable(new Runnable() { // from class: com.tt.miniapp.manager.ForeBackgroundManager.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                synchronized (ForeBackgroundManager.this) {
                    if (ForeBackgroundManager.this.isBackground() && !ForeBackgroundManager.this.mPauseBackgroundOverLimitTimeStrategy) {
                        BdpLogger.i("ForeBackgroundManager", "notifyOnBackgroundOverLimitTime");
                        Iterator<ForeBackgroundService.ForeBackgroundListener> it = ForeBackgroundManager.this.mForeBackgroundListener.iterator();
                        while (it.hasNext()) {
                            it.next().onBackgroundOverLimitTime();
                        }
                    }
                }
            }
        });
        foreBackTaskBuilder.build().start();
    }

    public void pauseBackgroundOverLimitTimeStrategy() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ForeBackgroundManager", "pauseBackgroundOverLimitTimeStrategy mPauseBackgroundOverLimitTimeStrategy", Boolean.valueOf(this.mPauseBackgroundOverLimitTimeStrategy));
        }
        this.mPauseBackgroundOverLimitTimeStrategy = true;
        BdpPool.cancelRunnable(this.mNotifyBackgroundOverLimitTimeRunnable);
    }

    public void onForeground() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ForeBackgroundManager", "onForeground");
        }
        setWebContentsDebuggingEnabled(true);
        setIsForeground(true);
        this.mLastForegroundTime = System.currentTimeMillis();
        this.mBeginBackgroundTime = -1L;
        this.mPauseBackgroundOverLimitTimeStrategy = false;
        BdpPool.cancelRunnable(this.mNotifyBackgroundOverLimitTimeRunnable);
        BdpPool.cancelRunnable(this.mNotifyBackgroundOverKillTimeRunnable);
        BdpTask.Builder foreBackTaskBuilder = getForeBackTaskBuilder();
        foreBackTaskBuilder.runnable(new Runnable() { // from class: com.tt.miniapp.manager.ForeBackgroundManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                synchronized (ForeBackgroundManager.this) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("ForeBackgroundManager", "notifyOnForeground");
                    }
                    Iterator<ForeBackgroundService.ForeBackgroundListener> it = ForeBackgroundManager.this.mForeBackgroundListener.iterator();
                    while (it.hasNext()) {
                        it.next().onForeground();
                    }
                    BdpTask.Builder builder = new BdpTask.Builder();
                    builder.runnable(ForeBackgroundManager.this.mForbidShowShareFlowRunnable);
                    builder.delayedMillis(1000L);
                    BdpPool.execute(builder.build());
                }
            }
        });
        foreBackTaskBuilder.build().start();
    }

    public int[] onBackground() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ForeBackgroundManager", "onBackground");
        }
        setWebContentsDebuggingEnabled(false);
        setIsForeground(false);
        this.mEnterBackgroundCount++;
        this.mBeginBackgroundTime = System.currentTimeMillis();
        checkShouldPauseOverLimitStrategy();
        if (!this.mAppContext.isDestroyed()) {
            if (!this.mHasKilledByUrgent) {
                MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
                Application application = BdpBaseApp.getApplication();
                BaseBundleModel baseBundle = ((JsRuntimeService) this.mAppContext.getService(JsRuntimeService.class)).getBaseBundle();
                miniAppBaseBundleManager.getClass();
                if (MiniAppBaseBundleManager.LJII(application, baseBundle, null)) {
                    this.mHasKilledByUrgent = true;
                    BdpPool.postMain(new Runnable() { // from class: X.0Iw8
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$onBackground$0();
                        }
                    });
                    return new int[]{this.mEnterBackgroundCount, (int) (this.mBeginBackgroundTime - this.mLastForegroundTime)};
                }
            }
            if (!this.mPauseBackgroundOverLimitTimeStrategy) {
                BdpPool.postMain(5000L, this.mNotifyBackgroundOverLimitTimeRunnable);
                BdpPool.postMain(ResidentMemoryManager.INSTANCE.getMiniAppKillMs(this.mAppContext), this.mNotifyBackgroundOverKillTimeRunnable);
            }
            BdpTask.Builder foreBackTaskBuilder = getForeBackTaskBuilder();
            foreBackTaskBuilder.runnable(new Runnable() { // from class: com.tt.miniapp.manager.ForeBackgroundManager.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    synchronized (ForeBackgroundManager.this) {
                        BdpLogger.i("ForeBackgroundManager", "notifyOnBackground");
                        Iterator<ForeBackgroundService.ForeBackgroundListener> it = ForeBackgroundManager.this.mForeBackgroundListener.iterator();
                        while (it.hasNext()) {
                            it.next().onBackground();
                        }
                        if (!TextUtils.isEmpty(ForeBackgroundManager.this.mAppContext.getAppInfo().getAppId())) {
                            ((MiniAppSecrecyService) ForeBackgroundManager.this.mAppContext.getService(MiniAppSecrecyService.class)).onBackground();
                        }
                        BdpTask.Builder builder = new BdpTask.Builder();
                        builder.runnable(ForeBackgroundManager.this.mRecoverShowShareFlowRunnable);
                        builder.delayedMillis(1000L);
                        BdpPool.execute(builder.build());
                    }
                }
            });
            foreBackTaskBuilder.build().start();
        }
        return new int[]{this.mEnterBackgroundCount, (int) (this.mBeginBackgroundTime - this.mLastForegroundTime)};
    }

    public void setBackgroundOverKillTimeCallback(BackgroundOverKillTimeCallback backgroundOverKillTimeCallback) {
        this.mBackgroundOverKillTimeCallback = backgroundOverKillTimeCallback;
    }

    public void unregisterForeBackgroundListener(ForeBackgroundService.ForeBackgroundListener foreBackgroundListener) {
        if (foreBackgroundListener == null) {
            return;
        }
        this.mForeBackgroundListener.remove(foreBackgroundListener);
    }

    private void setIsForeground(boolean z) {
        LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(this.mAppContext.getAppInfo().getSchemeInfo());
        if (bindLaunchInfo != null) {
            bindLaunchInfo.setForeBackground(z);
        }
        this.mIsForeground = z;
        this.mGoingBackground = false;
    }

    public void registerForeBackgroundListener(ForeBackgroundService.ForeBackgroundListener foreBackgroundListener) {
        if (foreBackgroundListener != null && !this.mForeBackgroundListener.contains(foreBackgroundListener)) {
            this.mForeBackgroundListener.add(foreBackgroundListener);
        }
    }

    public void setGoingBackground(boolean z) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ForeBackgroundManager", "setGoingBackground", Boolean.valueOf(z));
        }
        this.mGoingBackground = z;
    }

    public ForeBackgroundManager(BdpAppContext bdpAppContext) {
        this.mAppContext = bdpAppContext;
    }

    private void setWebContentsDebuggingEnabled(final boolean z) {
        if (this.mRemoteDebugConfig != null && !DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setWebContentsDebuggingEnabled: ");
            sb.append(z);
            BdpLogger.i("ForeBackgroundManager", StringBuilderCache.release(sb));
            if (this.mRemoteDebugConfig.optBoolean("need_change_web_debugging_state", false) && ((RemoteDebugManager) this.mAppContext.getService(RemoteDebugManager.class)).getMIsRemoteDebug()) {
                BdpPool.runOnMainQuickly(new Runnable() { // from class: com.tt.miniapp.manager.ForeBackgroundManager.8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        WebView.setWebContentsDebuggingEnabled(z);
                    }
                });
            }
        }
    }
}
