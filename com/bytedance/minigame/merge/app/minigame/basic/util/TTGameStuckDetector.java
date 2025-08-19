package com.bytedance.minigame.merge.app.minigame.basic.util;

import X.C0IZ9;
import X.C403870Flm;
import X.C473260IaP;
import X.C483820IrR;
import X.C484670Iso;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.monitor.timeline.GamePerfCollector;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TTGameStuckDetector extends TransmitTimerTask {
    public CallbackRunnable _d_p;
    public final C484670Iso mContext;
    public int mDrawCallBlockTimes;
    public long mFirstPaintTime;
    public long mLastResumeTime;
    public final IMglGameEngineAbility mPlatform;
    public Timer mTimer;
    public final Lock mTimerLock = new ReentrantLock();
    public AtomicInteger mUnCaughtJSErrorNum = new AtomicInteger(0);
    public boolean mIsLastDrawcallZero = false;
    public boolean mIsLastEnterFrameMsInvalid = false;
    public boolean mIsFirstPaint = false;
    public boolean mIsDoraPlatformPause = false;

    public enum StuckReason {
        NONE,
        JS_ERROR,
        THREAD_BLOCK,
        GL_ERROR,
        DRAWCALL_0
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        try {
            StackCarrier.replay(this);
            com_bytedance_minigame_merge_app_minigame_basic_util_TTGameStuckDetector_fork_by_async_run();
        } finally {
            StackCarrier.restore(this);
        }
    }

    public C484670Iso getContext() {
        return this.mContext;
    }

    public void addUnCaughtJSError() {
        this.mUnCaughtJSErrorNum.getAndIncrement();
    }

    private void setFirstPaint() {
        BdpLogger.d("TTGameStuckDetector", "setFirstPaint");
        this.mIsFirstPaint = true;
        this.mFirstPaintTime = System.currentTimeMillis();
    }

    public void destroy() {
        this.mTimerLock.lock();
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
            this.mTimer = null;
        }
        this.mTimerLock.unlock();
    }

    private int getMonitorDrawcall() {
        String monitorData = this.mPlatform.getMonitorData();
        if (monitorData != null && !monitorData.isEmpty()) {
            try {
                return JSONObjectProtectorUtils.getInt(new JSONObject(monitorData), "drawcall");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bas1.uti.ttg", "gmodra10", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return 0;
            }
        }
        return 0;
    }

    public void startDetect() {
        this.mTimerLock.lock();
        if (this.mTimer == null) {
            this.mPlatform.openMonitor();
            PthreadTimer pthreadTimer = new PthreadTimer("TTGameStuckDetector");
            this.mTimer = pthreadTimer;
            pthreadTimer.schedule(this, 0L, 5000L);
            BdpLogger.d("TTGameStuckDetector", "startDetect");
        }
        this.mTimerLock.unlock();
        setFirstPaint();
    }

    public void com_bytedance_minigame_merge_app_minigame_basic_util_TTGameStuckDetector_fork_by_async_run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.mIsDoraPlatformPause && jCurrentTimeMillis - this.mLastResumeTime >= 500) {
            int monitorDrawcall = getMonitorDrawcall();
            long jEnterFrameTimeMs = this.mPlatform.enterFrameTimeMs();
            boolean z = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterFrameTimeMs:");
            sb.append(jEnterFrameTimeMs);
            sb.append(",drawcall=");
            sb.append(monitorDrawcall);
            sb.append(", currentTimeMs=");
            sb.append(jCurrentTimeMillis);
            BdpLogger.d("TTGameStuckDetector", StringBuilderCache.release(sb));
            if (jEnterFrameTimeMs > 0) {
                this.mIsLastEnterFrameMsInvalid = false;
                if (jCurrentTimeMillis - jEnterFrameTimeMs > 8000) {
                    BdpLogger.d("TTGameStuckDetector", "Main thread is blocked.");
                    StuckReason stuckReason = StuckReason.THREAD_BLOCK;
                    showWarningDialog(stuckReason);
                    reportDrawBlock(stuckReason);
                    this.mTimerLock.lock();
                    Timer timer = this.mTimer;
                    if (timer != null) {
                        timer.cancel();
                        this.mTimer = null;
                    }
                    this.mTimerLock.unlock();
                    return;
                }
            }
            if (this.mUnCaughtJSErrorNum.get() > 200 && monitorDrawcall == 0) {
                BdpLogger.d("TTGameStuckDetector", "JS error may block the game.");
                StuckReason stuckReason2 = StuckReason.JS_ERROR;
                showWarningDialog(stuckReason2);
                reportDrawBlock(stuckReason2);
                return;
            }
            this.mUnCaughtJSErrorNum.set(0);
            if (this.mIsFirstPaint) {
                if (this.mIsLastDrawcallZero) {
                    if (monitorDrawcall == 0) {
                        BdpLogger.d("TTGameStuckDetector", "drawcall0 twice");
                        reportDrawBlock(StuckReason.DRAWCALL_0);
                        this.mIsFirstPaint = false;
                        C0IZ9.LIZ("mp_continuous_zero_drawcall", this.mContext, null, null).LIZ();
                        return;
                    }
                } else {
                    if (monitorDrawcall != 0) {
                    }
                    this.mIsLastDrawcallZero = z;
                }
                z = false;
                this.mIsLastDrawcallZero = z;
            }
        }
    }

    public void setPause(boolean z) {
        this.mIsDoraPlatformPause = z;
        if (!z) {
            this.mLastResumeTime = System.currentTimeMillis();
            this.mIsLastEnterFrameMsInvalid = false;
        }
    }

    private void showWarningDialog(final StuckReason stuckReason) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showWarningDialog: app_id=");
        sb.append(getContext().e.getAppId());
        BdpLogger.i("feed_minigame_y", StringBuilderCache.release(sb));
        if (!((FeedDirectPlayCardService) getContext().getService(FeedDirectPlayCardService.class)).getEnterFromFeedDirectPlay()) {
            MiniGameEventBridge.INSTANCE.dispatchEvent(getContext().e.getAppId(), "on_feed_game_stuck", null);
        }
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.basic.util.TTGameStuckDetector.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                final FragmentActivity currentActivity = TTGameStuckDetector.this.getContext().getCurrentActivity();
                if (currentActivity == null) {
                    return;
                }
                BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                builder.setParams(null);
                builder.setTitle(null);
                builder.setContent(ResUtils.getString(R.string.__res_0x7f115885));
                builder.showCancel(true);
                builder.setCancelText(ResUtils.getString(R.string.__res_0x7f115884));
                builder.setCancelColor(null);
                builder.setConfirmText(ResUtils.getString(R.string.__res_0x7f115886));
                builder.setConfirmColor(null);
                ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).showModal(currentActivity, builder.build(), new BdpShowModalCallback() { // from class: com.bytedance.minigame.merge.app.minigame.basic.util.TTGameStuckDetector.1.1
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onConfirmClickWithContent(String str) {
                        BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onShow() {
                        BdpShowModalCallback.CC.$default$onShow(this);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public void onCancelClick() {
                        dealModalCallback(false);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public void onConfirmClick() {
                        dealModalCallback(true);
                    }

                    private void dealModalCallback(boolean z) {
                        if (z) {
                            BdpLogger.d("TTGameStuckDetector", "yes");
                            C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_restart", TTGameStuckDetector.this.mContext, null, null);
                            c473260IaPLIZ.LIZ.kv("user_action", "restart");
                            c473260IaPLIZ.LIZ();
                            GameAppInfo gameAppInfo = TTGameStuckDetector.this.getContext().e;
                            C483820IrR.LJI(currentActivity.getApplicationContext(), gameAppInfo.getAppId(), gameAppInfo.getSchemeInfo().toSchema());
                            return;
                        }
                        BdpLogger.d("TTGameStuckDetector", "no");
                        C473260IaP c473260IaPLIZ2 = C0IZ9.LIZ("mp_restart", TTGameStuckDetector.this.mContext, null, null);
                        c473260IaPLIZ2.LIZ.kv("user_action", "close");
                        c473260IaPLIZ2.LIZ();
                    }
                });
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_restart_pop", TTGameStuckDetector.this.mContext, null, null);
                c473260IaPLIZ.LIZ.kv("stuck_reason", Integer.valueOf(stuckReason.ordinal()));
                c473260IaPLIZ.LIZ();
            }
        });
    }

    private void reportDrawBlock(StuckReason stuckReason) {
        int i = 1;
        this.mDrawCallBlockTimes++;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_drawcall_block", this.mContext, null, null);
        long jCurrentTimeMillis = 0;
        if (this.mFirstPaintTime != 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.mFirstPaintTime;
        }
        c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(jCurrentTimeMillis));
        c473260IaPLIZ.LIZ.kv("block_type", Integer.valueOf(stuckReason.ordinal()));
        if (this.mDrawCallBlockTimes != 1) {
            i = 0;
        }
        c473260IaPLIZ.LIZ.kv("is_first_time", Integer.valueOf(i));
        c473260IaPLIZ.LIZ();
        C484670Iso c484670Iso = this.mContext;
        if (c484670Iso != null) {
            ((GameTimeline) c484670Iso.getService(GameTimeline.class)).drawBlock(stuckReason.ordinal(), this.mDrawCallBlockTimes, System.currentTimeMillis());
            ((GamePerfCollector) this.mContext.getService(GamePerfCollector.class)).recordDrawCallInfo(new C403870Flm(stuckReason.ordinal(), this.mDrawCallBlockTimes, System.currentTimeMillis()));
        }
    }

    public TTGameStuckDetector(C484670Iso c484670Iso, IMglGameEngineAbility iMglGameEngineAbility) {
        this.mContext = c484670Iso;
        this.mPlatform = iMglGameEngineAbility;
    }
}
