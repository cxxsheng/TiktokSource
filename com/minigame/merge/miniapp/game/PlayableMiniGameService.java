package com.minigame.merge.miniapp.game;

import X.C040W;
import X.C0J5K;
import X.C0JK8;
import X.C496360JRv;
import X.InterfaceC480990Ims;
import Y.ACListenerS48S0100000_11;
import Y.ATListenerS619S0100000_11;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.MiniGameView;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.util.CountDownTimer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS39S0100100_11;
import kotlin.jvm.internal.ALambdaS78S0210000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PlayableMiniGameService extends ContextService<BdpAppContext> {
    public final String TAG;
    public CountDownTimer a;
    public boolean b;
    public JSONObject c;
    public C0JK8 fullGameEntryView;

    public final void onGameContinue() {
        CountDownTimer countDownTimer = this.a;
        if (countDownTimer != null) {
            countDownTimer.resume();
        }
    }

    public final void onGameInterrupt() {
        CountDownTimer countDownTimer = this.a;
        if (countDownTimer != null) {
            countDownTimer.pause();
        }
    }

    public final void onActivityDestroy() {
        if (!isPlayableGameLaunchedFromFeed()) {
            return;
        }
        LIZ("othershow_over");
    }

    public final boolean isPlayableGameLaunchedFromFeed() {
        if (getAppContext().getAppInfo().isPlayableGame() && ((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.a;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        if (getAppContext().getAppInfo().isPlayableGame()) {
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0Iqu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String appId = this.a.getAppContext().getAppInfo().getAppId();
                    if (appId != null) {
                        MiniAppPkgCleaner.cleanMiniAppCache(this.a.getAppContext().getApplicationContext(), appId);
                    }
                }
            });
        }
    }

    public final void onCountdownFinish() {
        C040W playableCountDownView = ((MiniGameViewService) getAppContext().getService(MiniGameViewService.class)).getMiniGameView().getPlayableCountDownView();
        if (playableCountDownView != null) {
            playableCountDownView.a.setText("0s后结束试玩");
        }
        CountDownTimer countDownTimer = this.a;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        if (!((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay()) {
            return;
        }
        ALambdaS39S0100100_11 aLambdaS39S0100100_11 = new ALambdaS39S0100100_11(this, System.currentTimeMillis(), 1);
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS78S0210000_11((InterfaceC480990Ims) ((MiniGameViewService) getAppContext().getService(MiniGameViewService.class)).getMiniGameActivityProxy(), (InterfaceC480990Ims) false, (boolean) aLambdaS39S0100100_11, (Function1<? super Bitmap, Unit>) 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayableMiniGameService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.TAG = "PlayableMiniGameService";
    }

    public final void LIZ(String str) {
        if (!getAppContext().getAppInfo().isPlayableGame()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("type", "show");
        bundle.putString("tag", "game_ad");
        bundle.putString("label", str);
        MiniGameEventBridge.INSTANCE.dispatchEvent(getAppContext().getAppInfo().getAppId(), "on_report_commerce_event", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d A[PHI: r7
      0x003d: PHI (r7v4 java.lang.String) = (r7v0 java.lang.String), (r7v5 java.lang.String) binds: [B:19:0x003b, B:17:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0043 A[PHI: r7
      0x0043: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:19:0x003b, B:21:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0046 A[PHI: r7 r8
      0x0046: PHI (r7v1 java.lang.String) = (r7v3 java.lang.String), (r7v4 java.lang.String) binds: [B:23:0x0044, B:21:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r8v0 java.lang.String) = (r8v2 java.lang.String), (r8v3 java.lang.String) binds: [B:23:0x0044, B:21:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void reportFullGameEntryEvent(boolean r11) {
        /*
            r10 = this;
            org.json.JSONObject r1 = r10.c
            if (r1 == 0) goto L5b
            java.lang.String r0 = "jump_schema"
            java.lang.String r2 = r1.optString(r0)
            if (r2 == 0) goto L5b
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r10.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r1 = r0.getAppInfo()
            com.bytedance.bdp.bdpbase.schema.SchemaInfo$Builder r0 = new com.bytedance.bdp.bdpbase.schema.SchemaInfo$Builder
            r0.<init>(r2)
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r3 = r0.build()
            if (r11 == 0) goto L58
            java.lang.String r2 = "mp_show"
        L21:
            java.lang.String r4 = "micro_game"
            java.lang.String r9 = ""
            if (r3 == 0) goto L2d
            java.lang.String r5 = r3.getAppId()
            if (r5 != 0) goto L2e
        L2d:
            r5 = r9
        L2e:
            java.lang.String r6 = r1.getAppName()
            if (r3 == 0) goto L3a
            java.lang.String r7 = r3.getLaunchFrom()
            if (r7 != 0) goto L3d
        L3a:
            r7 = r9
            if (r3 == 0) goto L43
        L3d:
            java.lang.String r8 = r3.getLocation()
            if (r8 != 0) goto L46
        L43:
            r8 = r9
            if (r3 == 0) goto L4d
        L46:
            java.lang.String r0 = r3.getScene()
            if (r0 == 0) goto L4d
            r9 = r0
        L4d:
            com.bytedance.bdp.appbase.base.bdptask.BdpTask$TaskType r0 = com.bytedance.bdp.appbase.base.bdptask.BdpTask.TaskType.CPU
            com.minigame.merge.miniapp.game.PlayableMiniGameService$reportFullGameEntryEvent$1 r1 = new com.minigame.merge.miniapp.game.PlayableMiniGameService$reportFullGameEntryEvent$1
            r1.<init>()
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.execute(r0, r1)
            return
        L58:
            java.lang.String r2 = "mp_click"
            goto L21
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.game.PlayableMiniGameService.reportFullGameEntryEvent(boolean):void");
    }

    public final void onCreateContainerActivity(LaunchData launchData) {
        float f;
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        if (!isPlayableGameLaunchedFromFeed()) {
            return;
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayableMiniGameService init success hasInit=");
        sb.append(this.b);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        LIZ("othershow");
        if (this.b) {
            C0JK8 c0jk8 = this.fullGameEntryView;
            if (c0jk8 != null) {
                c0jk8.I1();
                return;
            }
            return;
        }
        this.b = true;
        try {
            String string = launchData.bundleData.getString("open_from_feed_direct_play", "");
            if (!TextUtils.isEmpty(string)) {
                this.c = new JSONObject(string);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.PlayableMiniGameService", "occon4ac", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("hotLaunch exception: ");
            sb2.append(e.getMessage());
            BdpLogger.i("FeedDirectPlayCardService", StringBuilderCache.release(sb2));
        }
        new ALambdaS842S0100000_11(this, 392);
        MiniGameView miniGameView = ((MiniGameViewService) getAppContext().getService(MiniGameViewService.class)).getMiniGameView();
        miniGameView.getClass();
        if (((PlayableMiniGameService) miniGameView.a.getService(PlayableMiniGameService.class)).isPlayableGameLaunchedFromFeed()) {
            C040W c040w = new C040W(miniGameView.a.getApplicationContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c040w, new ACListenerS48S0100000_11(miniGameView, 17));
            C0J5K rootLayout = miniGameView.getRootLayout();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, (int) C496360JRv.LIZJ(30.0f));
            layoutParams.gravity = 8388661;
            if (miniGameView.a.getAppInfo().isLandScape()) {
                layoutParams.rightMargin = (int) C496360JRv.LIZJ(50.0f);
                layoutParams.topMargin = (int) C496360JRv.LIZJ(22.0f);
            } else {
                layoutParams.rightMargin = (int) C496360JRv.LIZJ(16.0f);
                layoutParams.topMargin = (int) C496360JRv.LIZJ(52.0f);
            }
            rootLayout.addView(c040w, layoutParams);
            miniGameView.k = c040w;
        }
        JSONObject jSONObject = this.c;
        final int iOptInt = 30;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("timeout_sec", 30);
        }
        CountDownTimer countDownTimer = new CountDownTimer(iOptInt * 1000, 1000L, new CountDownTimer.CountDownTimerListener() { // from class: X.0J3b
            @Override // com.tt.miniapp.util.CountDownTimer.CountDownTimerListener
            public final void onFinish() {
                this.LIZ.onCountdownFinish();
            }

            @Override // com.tt.miniapp.util.CountDownTimer.CountDownTimerListener
            public final void onStart() {
                String str2 = this.LIZ.TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("startPlayableTimer, timeoutSec=");
                sb3.append(iOptInt);
                BdpLogger.i(str2, StringBuilderCache.release(sb3));
            }

            @Override // com.tt.miniapp.util.CountDownTimer.CountDownTimerListener
            public final void onTick(long j) {
                int iCeil = (int) Math.ceil(j / 1000.0d);
                C040W playableCountDownView = ((MiniGameViewService) this.LIZ.getAppContext().getService(MiniGameViewService.class)).getMiniGameView().getPlayableCountDownView();
                if (playableCountDownView != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(iCeil);
                    sb3.append("s后结束试玩");
                    playableCountDownView.a.setText(StringBuilderCache.release(sb3));
                }
            }
        });
        this.a = countDownTimer;
        countDownTimer.start();
        JSONObject jSONObject2 = this.c;
        if (jSONObject2 != null) {
            boolean zIsLandScape = getAppContext().getAppInfo().isLandScape();
            MiniGameView miniGameView2 = ((MiniGameViewService) getAppContext().getService(MiniGameViewService.class)).getMiniGameView();
            Context context = miniGameView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "gameView.context");
            C0JK8 c0jk82 = new C0JK8(context, null, 0);
            String strOptString = jSONObject2.optString("jump_icon");
            String strOptString2 = jSONObject2.optString("mp_name");
            TextView textView = c0jk82.l;
            if (textView != null) {
                textView.setText(strOptString2);
            }
            if (strOptString != null && strOptString.length() != 0 && c0jk82.k != null) {
                BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(strOptString);
                bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0J3c
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                    public final void onFail(Exception exc) {
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                    public final void onSuccess() {
                    }
                });
                bdpLoadImageOptions.into(c0jk82.k);
                BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
                if (bdpImageService != null) {
                    bdpImageService.loadImage(c0jk82.getContext(), bdpLoadImageOptions);
                }
            }
            c0jk82.setOnClickJumpListener(new ALambdaS842S0100000_11(this, 390));
            c0jk82.setOnExpandListener(new ALambdaS842S0100000_11(this, 391));
            int screenHeight = ScreenUtils.INSTANCE.getScreenHeight(c0jk82.getContext().getApplicationContext());
            c0jk82.setEnableHorizontalMove(false);
            c0jk82.setEnableVerticalMove(true);
            if (zIsLandScape) {
                c0jk82.setDraggableArea(new RectF(0.0f, C496360JRv.LIZJ(72.0f), 0.0f, screenHeight - C496360JRv.LIZJ(20.0f)));
            } else {
                c0jk82.setDraggableArea(new RectF(0.0f, C496360JRv.LIZJ(102.0f), 0.0f, screenHeight - C496360JRv.LIZJ(20.0f)));
            }
            this.fullGameEntryView = c0jk82;
            View view = new View(miniGameView2.getContext());
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS619S0100000_11(this, 0));
            miniGameView2.addView(view, new FrameLayout.LayoutParams(-1, -1));
            C0JK8 c0jk83 = this.fullGameEntryView;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 8388661;
            if (zIsLandScape) {
                f = 92.0f;
            } else {
                f = 140.0f;
            }
            layoutParams2.topMargin = (int) C496360JRv.LIZJ(f);
            miniGameView2.addView(c0jk83, layoutParams2);
            C0JK8 c0jk84 = this.fullGameEntryView;
            if (c0jk84 != null) {
                c0jk84.I1();
            }
        }
    }

    public final void reportCommerceActionEvent(String tag, String label, String refer) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        Bundle bundle = new Bundle();
        bundle.putString("type", "click");
        bundle.putString("tag", tag);
        bundle.putString("label", label);
        bundle.putString("refer", refer);
        MiniGameEventBridge.INSTANCE.dispatchEvent(getAppContext().getAppInfo().getAppId(), "on_report_commerce_event", bundle);
    }
}
