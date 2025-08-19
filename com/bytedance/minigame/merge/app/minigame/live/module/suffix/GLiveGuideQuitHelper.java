package com.bytedance.minigame.merge.app.minigame.live.module.suffix;

import X.C0JJS;
import X.C1797280wlH;
import X.C483410Iqm;
import X.C496360JRv;
import X.InterfaceC1797330wlM;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCUtils;
import com.bytedance.minigame.merge.app.minigame.live.module.bi.GLiveEventUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.bi.GLiveMonitorUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveConfigHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.suffix.ui.GLiveRedeemDialog;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.minigame.merge.miniapp.popup.BdpPopupService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.util.TimeMeter;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GLiveGuideQuitHelper implements Runnable {
    public static final Companion Companion = new Companion();
    public static final String URL_RECOMMEND;
    public CallbackRunnable _d_p;
    public final BdpAppContext ctx;
    public TimeMeter mFetchMeter;
    public final ArrayList<GameAppInfo> mGameList;
    public boolean mIsPostedDelayRun;
    public final ArrayList<String> mLiveDataList;
    public Runnable mOnFetchedOrTimeout;
    public String mRedeemDesc;
    public final ConcurrentHashMap<String, Integer> mWeightMap;
    public final GameLiveServiceImpl service;

    public static final class Companion {
    }

    public final BdpAppContext getCtx() {
        return this.ctx;
    }

    public final GameLiveServiceImpl getService() {
        return this.service;
    }

    public final ArrayList<GameAppInfo> getRedeemGameList() {
        ArrayList<GameAppInfo> arrayList;
        synchronized (this) {
            arrayList = new ArrayList<>(this.mGameList);
        }
        return arrayList;
    }

    public final ArrayList<String> getRedeemLiveData() {
        ArrayList<String> arrayList;
        synchronized (this) {
            arrayList = new ArrayList<>(this.mLiveDataList);
        }
        return arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.mOnFetchedOrTimeout;
        if (runnable == null) {
            return;
        }
        this.mOnFetchedOrTimeout = null;
        runnable.run();
        this.mIsPostedDelayRun = false;
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C483410Iqm.LIZ().LIZ);
        sb.append("/api/apps/live/recommend_game");
        URL_RECOMMEND = StringBuilderCache.release(sb);
    }

    public final void requestGameList() {
        if (!this.service.getMGameConfigHelper$minigame_ext_live_stream_release().getEnableExitRecommendGame()) {
            this.mGameList.clear();
        } else {
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(this, 330));
        }
    }

    public final String getRedeemDesc() {
        String string = this.mRedeemDesc;
        if (string == null || TextUtils.isEmpty(string)) {
            String audienceCount = this.service.getMDataHelper$minigame_ext_live_stream_release().getAudienceCount();
            if (Intrinsics.areEqual("0", audienceCount)) {
                string = C496360JRv.LJIIJJI(R.string.__res_0x7f1158b5);
            } else {
                string = this.service.getAppContext().getApplicationContext().getString(R.string.__res_0x7f1158b6, audienceCount);
            }
            Intrinsics.checkNotNullExpressionValue(string, "{\n            val cnt = …ub_title1, cnt)\n        }");
        }
        return string;
    }

    public final void handleLiveQuit(final Function1<? super Boolean, Unit> handleRun) {
        Intrinsics.checkNotNullParameter(handleRun, "handleRun");
        fetchLiveData(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.suffix.GLiveGuideQuitHelper.handleLiveQuit.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final GLiveRedeemDialog gLiveRedeemDialogNewInst = GLiveRedeemDialog.Companion.newInst(GLiveGuideQuitHelper.this.getService(), "leave_live");
                final Function1<Boolean, Unit> function1 = handleRun;
                final GLiveGuideQuitHelper gLiveGuideQuitHelper = GLiveGuideQuitHelper.this;
                gLiveRedeemDialogNewInst.setOnBtnListener(new DialogInterface.OnClickListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.suffix.GLiveGuideQuitHelper.handleLiveQuit.1.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        boolean z;
                        String str;
                        gLiveRedeemDialogNewInst.dismissAllowingStateLoss();
                        Function1<Boolean, Unit> function12 = function1;
                        if (-2 == i) {
                            z = true;
                        } else {
                            z = false;
                        }
                        function12.invoke(Boolean.valueOf(z));
                        GLiveEventUtil gLiveEventUtil = GLiveEventUtil.INSTANCE;
                        BdpAppContext ctx = gLiveGuideQuitHelper.getCtx();
                        if (-2 == i) {
                            str = "leave";
                        } else {
                            str = "proceed";
                        }
                        gLiveEventUtil.mpPopupClick(ctx, "leave_live", str);
                    }
                });
                BdpPopupService bdpPopupService = (BdpPopupService) GLiveGuideQuitHelper.this.getService().getAppContext().getService(BdpPopupService.class);
                FragmentActivity mActivity$minigame_ext_live_stream_release = GLiveGuideQuitHelper.this.getService().getMActivity$minigame_ext_live_stream_release();
                InterfaceC1797330wlM.LLLZZ.getClass();
                int i = C0JJS.LJI;
                final GLiveGuideQuitHelper gLiveGuideQuitHelper2 = GLiveGuideQuitHelper.this;
                bdpPopupService.submit(new C1797280wlH(gLiveRedeemDialogNewInst, mActivity$minigame_ext_live_stream_release, i) { // from class: com.bytedance.minigame.merge.app.minigame.live.module.suffix.GLiveGuideQuitHelper.handleLiveQuit.1.2
                    @Override // X.C1797280wlH
                    public void onDialogShow(boolean z) {
                        super.onDialogShow(z);
                        if (z) {
                            GLiveEventUtil.INSTANCE.mpPopupShow(gLiveGuideQuitHelper2.getService().getAppContext(), "leave_live");
                        }
                    }
                });
            }
        });
    }

    public final boolean handleUserQuit(final Runnable handleRun) {
        Intrinsics.checkNotNullParameter(handleRun, "handleRun");
        fetchLiveData(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.suffix.GLiveGuideQuitHelper.handleUserQuit.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final GLiveRedeemDialog gLiveRedeemDialogNewInst = GLiveRedeemDialog.Companion.newInst(GLiveGuideQuitHelper.this.getService(), "leave_game");
                final Runnable runnable = handleRun;
                final GLiveGuideQuitHelper gLiveGuideQuitHelper = GLiveGuideQuitHelper.this;
                gLiveRedeemDialogNewInst.setOnBtnListener(new DialogInterface.OnClickListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.suffix.GLiveGuideQuitHelper.handleUserQuit.1.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        gLiveRedeemDialogNewInst.dismissAllowingStateLoss();
                        if (-2 == i) {
                            runnable.run();
                            GLiveEventUtil.INSTANCE.mpPopupClick(gLiveGuideQuitHelper.getCtx(), "leave_game", "leave");
                            gLiveGuideQuitHelper.getService().stopLive("leave_game");
                            return;
                        }
                        GLiveEventUtil.INSTANCE.mpPopupClick(gLiveGuideQuitHelper.getCtx(), "leave_game", "proceed");
                    }
                });
                BdpPopupService bdpPopupService = (BdpPopupService) GLiveGuideQuitHelper.this.getService().getAppContext().getService(BdpPopupService.class);
                FragmentActivity mActivity$minigame_ext_live_stream_release = GLiveGuideQuitHelper.this.getService().getMActivity$minigame_ext_live_stream_release();
                InterfaceC1797330wlM.LLLZZ.getClass();
                int i = C0JJS.LJI;
                final GLiveGuideQuitHelper gLiveGuideQuitHelper2 = GLiveGuideQuitHelper.this;
                bdpPopupService.submit(new C1797280wlH(gLiveRedeemDialogNewInst, mActivity$minigame_ext_live_stream_release, i) { // from class: com.bytedance.minigame.merge.app.minigame.live.module.suffix.GLiveGuideQuitHelper.handleUserQuit.1.2
                    @Override // X.C1797280wlH
                    public void onDialogShow(boolean z) {
                        super.onDialogShow(z);
                        if (z) {
                            GLiveEventUtil.INSTANCE.mpPopupShow(gLiveGuideQuitHelper2.getService().getAppContext(), "leave_game");
                        }
                    }
                });
            }
        });
        return true;
    }

    private final void fetchLiveData(Runnable runnable) {
        if (this.mIsPostedDelayRun) {
            BdpLogger.e("GLive.client.m.suffix.guide", "fetchLiveData: filter useless call");
            return;
        }
        this.mIsPostedDelayRun = true;
        this.mOnFetchedOrTimeout = runnable;
        this.mFetchMeter = TimeMeter.newAndStart();
        this.service.getMDataHelper$minigame_ext_live_stream_release().getMIPCClient$minigame_ext_live_stream_release().sendMethodPacket(IPCUtils.buildMethodPacket("method_fetch_live_data", null));
        GLiveConfigHelper mCfgHelper$minigame_ext_live_stream_release = this.service.getMCfgHelper$minigame_ext_live_stream_release();
        String string = GameSettings.BdpGameLiveConfig.STOP_REDEEM_DELAY.toString();
        Intrinsics.checkNotNullExpressionValue(string, "STOP_REDEEM_DELAY.toString()");
        BdpPool.postMain(mCfgHelper$minigame_ext_live_stream_release.getLong(string, 1000L), this);
    }

    public final void onLiveDataFetched(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        synchronized (this) {
            this.mRedeemDesc = json.optString("live_tips");
            this.mLiveDataList.clear();
            if (json.optBoolean("should_show")) {
                this.mLiveDataList.add(json.optString("watch_count", ""));
                this.mLiveDataList.add(json.optString("new_fans_count", ""));
                this.mLiveDataList.add(json.optString("comment_count", ""));
                this.mLiveDataList.add(json.optString("gift_count", ""));
            }
        }
        if (this.mOnFetchedOrTimeout != null) {
            BdpPool.runOnMain(this);
        }
        TimeMeter timeMeter = this.mFetchMeter;
        if (timeMeter != null) {
            this.mFetchMeter = null;
            GLiveMonitorUtil.INSTANCE.duration(this.service.getAppContext(), "fetch_income", timeMeter.stop());
        }
    }

    public GLiveGuideQuitHelper(GameLiveServiceImpl service, BdpAppContext ctx) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.service = service;
        this.ctx = ctx;
        this.mWeightMap = new ConcurrentHashMap<>();
        this.mGameList = new ArrayList<>();
        this.mLiveDataList = new ArrayList<>();
    }
}
