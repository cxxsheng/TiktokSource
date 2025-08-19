package com.bytedance.minigame.merge.app.minigame.basic.volume;

import X.C0J9U;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolViewHelper;
import com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeLayout;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;

/* loaded from: classes48.dex */
public class GameVolUIManager {
    public static final int TAG_KEY_AFTER_HIDE_ANIM = 2131249126;
    public static final int TAG_KEY_AFTER_SHOW_ANIM = 2131249125;
    public static final int TAG_KEY_HIDE_ANIM = 2131843310;
    public static final int TAG_KEY_SHOW_ANIM = 2131843309;
    public static final int TAG_KEY_VISIBLE = 2131568019;
    public Runnable mHideUIRun;
    public Handler mMainHandler;
    public IVolController mVolController;
    public FrameLayout mVolumeRootLayout;
    public long mVolumeUpdateTs;
    public VolumeLayout mVolumeView;

    private void beforeShowAnim(View view) {
        view.setVisibility(0);
        view.invalidate();
    }

    private VolumeLayout createVolumeView(FrameLayout frameLayout) {
        return GameVolViewHelper.initView(this.mVolController, frameLayout, new GameVolViewHelper.OnVolumeSeekListener() { // from class: com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolUIManager.4
            @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolViewHelper.OnVolumeSeekListener
            public void onCallVolumeChange(int i, int i2, int i3) {
                IVolController iVolController = GameVolUIManager.this.mVolController;
                if (iVolController == null) {
                    return;
                }
                iVolController.setCallVolume(i);
                AppBrandLogger.d("_Volume_UI.Mgr", "onCallVolumeChange：", Integer.valueOf(i));
            }

            @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolViewHelper.OnVolumeSeekListener
            public void onMusicVolumeChange(int i, int i2, int i3) {
                IVolController iVolController = GameVolUIManager.this.mVolController;
                if (iVolController == null) {
                    return;
                }
                iVolController.setMusicVolume(i);
                AppBrandLogger.d("_Volume_UI.Mgr", "onMusicVolumeChang：", Integer.valueOf(i));
            }
        });
    }

    private void showWithAnim(final View view) {
        int i = TAG_KEY_VISIBLE;
        if (view.getTag(i) == null && view.getVisibility() != 0) {
            view.setTag(i, Boolean.TRUE);
            view.clearAnimation();
            int i2 = TAG_KEY_SHOW_ANIM;
            Object tag = view.getTag(i2);
            if (tag instanceof Animation) {
                view.startAnimation((Animation) tag);
                beforeShowAnim(view);
                C0J9U.LIZJ((Runnable) view.getTag(TAG_KEY_AFTER_SHOW_ANIM), 300L);
                return;
            }
            Animation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setInterpolator(new DecelerateInterpolator(2.5f));
            view.setTag(i2, alphaAnimation);
            int i3 = TAG_KEY_AFTER_SHOW_ANIM;
            view.setTag(i3, new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolUIManager.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GameVolUIManager.this.afterAnim(true, view);
                }
            });
            view.startAnimation(alphaAnimation);
            beforeShowAnim(view);
            C0J9U.LIZJ((Runnable) view.getTag(i3), 300L);
        }
    }

    public void hideWithAnim(final View view) {
        int i = TAG_KEY_VISIBLE;
        if (view.getTag(i) == null && view.getVisibility() == 0) {
            view.setTag(i, Boolean.FALSE);
            view.clearAnimation();
            int i2 = TAG_KEY_HIDE_ANIM;
            Object tag = view.getTag(i2);
            if (tag instanceof Animation) {
                view.startAnimation((Animation) tag);
                C0J9U.LIZJ((Runnable) view.getTag(TAG_KEY_AFTER_HIDE_ANIM), 240L);
                return;
            }
            Animation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(240L);
            alphaAnimation.setInterpolator(new PathInterpolator(0.39f, 0.575f, 0.565f, 1.0f));
            view.setTag(i2, alphaAnimation);
            int i3 = TAG_KEY_AFTER_HIDE_ANIM;
            view.setTag(i3, new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolUIManager.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GameVolUIManager.this.afterAnim(false, view);
                }
            });
            view.startAnimation(alphaAnimation);
            C0J9U.LIZJ((Runnable) view.getTag(i3), 240L);
        }
    }

    public void afterAnim(boolean z, View view) {
        view.clearAnimation();
        view.setTag(TAG_KEY_VISIBLE, null);
        if (!z) {
            view.setVisibility(8);
        }
    }

    public void onVolumeChangeByKeepStep(int i, boolean z) {
        AppBrandLogger.d("_Volume_UI.Mgr", "onVolChangedByKeyEvent: VOL_UI_KEEP");
        GameVolViewHelper.refreshVolumeView(this.mVolumeView, this.mVolController, i, z);
    }

    public void refreshVolumeOnResume(int i, boolean z) {
        AppBrandLogger.d("_Volume_UI.Mgr", "refreshVolumeOnResume:");
        GameVolViewHelper.refreshVolumeView(this.mVolumeView, this.mVolController, i, z);
    }

    public void onVolumeChangedByKey(int i, boolean z) {
        this.mVolumeUpdateTs = TimeMeter.currentMillis();
        GameVolViewHelper.refreshVolumeView(this.mVolumeView, this.mVolController, i, z);
        if (this.mVolumeRootLayout.getVisibility() != 0) {
            showWithAnim(this.mVolumeRootLayout);
            QmiHandler.removeCallbacks2(this.mMainHandler, this.mHideUIRun);
            this.mMainHandler.postDelayed(this.mHideUIRun, 2000L);
            AppBrandLogger.d("_Volume_UI.Mgr", "onVolumeChangedByKey: VOL_UI_SHOW");
        }
    }

    public GameVolUIManager(IVolController iVolController, final FrameLayout frameLayout) {
        Handler handler;
        this.mVolController = iVolController;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new View.OnTouchListener() { // from class: com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolUIManager.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on Parent Touch: ");
                sb.append(motionEvent);
                AppBrandLogger.d("_Volume_UI.Mgr", StringBuilderCache.release(sb));
                if (motionEvent.getAction() == 0) {
                    GameVolUIManager.this.hideWithAnim(frameLayout);
                    AppBrandLogger.d("_Volume_UI.Mgr", "VOL_UI_HIDE: manual");
                    return false;
                }
                GameVolUIManager.this.mVolumeUpdateTs = TimeMeter.currentMillis();
                return false;
            }
        });
        VolumeLayout volumeLayoutCreateVolumeView = createVolumeView(frameLayout);
        this.mVolumeView = volumeLayoutCreateVolumeView;
        volumeLayoutCreateVolumeView.setInterceptTouchListener(new VolumeLayout.OnInterceptTouchListener() { // from class: com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolUIManager.2
            @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeLayout.OnInterceptTouchListener
            public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on Panel Touch: ");
                sb.append(motionEvent);
                AppBrandLogger.d("_Volume_UI.Mgr", StringBuilderCache.release(sb));
                GameVolUIManager.this.mVolumeUpdateTs = TimeMeter.currentMillis();
                if (frameLayout.getTag(GameVolUIManager.TAG_KEY_VISIBLE) != null) {
                    return true;
                }
                return false;
            }
        });
        FrameLayout frameLayout2 = this.mVolumeRootLayout;
        if (frameLayout2 != null) {
            ViewParent parent = frameLayout2.getParent();
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, frameLayout2);
            }
        }
        this.mVolumeRootLayout = frameLayout;
        Runnable runnable = this.mHideUIRun;
        if (runnable != null && (handler = this.mMainHandler) != null) {
            QmiHandler.removeCallbacks2(handler, runnable);
            return;
        }
        if (this.mMainHandler == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "GameVolUIManager_<init>_mMainHandler");
            this.mMainHandler = transmitHandler;
        }
        this.mHideUIRun = new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolUIManager.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                FrameLayout frameLayout3 = GameVolUIManager.this.mVolumeRootLayout;
                if (frameLayout3 != null && frameLayout3.isAttachedToWindow() && GameVolUIManager.this.mVolumeRootLayout.getVisibility() == 0) {
                    long jCurrentMillis = TimeMeter.currentMillis();
                    GameVolUIManager gameVolUIManager = GameVolUIManager.this;
                    long j = gameVolUIManager.mVolumeUpdateTs;
                    if (jCurrentMillis - j >= 2000) {
                        gameVolUIManager.hideWithAnim(gameVolUIManager.mVolumeRootLayout);
                        AppBrandLogger.d("_Volume_UI.Mgr", "VOL_UI_HIDE: auto");
                        return;
                    }
                    long j2 = (j + 2000) - jCurrentMillis;
                    long jMin = 0;
                    if (j2 >= 0) {
                        jMin = Math.min(j2, 2000L);
                    }
                    GameVolUIManager gameVolUIManager2 = GameVolUIManager.this;
                    gameVolUIManager2.mMainHandler.postDelayed(gameVolUIManager2.mHideUIRun, jMin);
                    AppBrandLogger.d("_Volume_UI.Mgr", "HideRun: correct delay=", Long.valueOf(jMin));
                    return;
                }
                AppBrandLogger.d("_Volume_UI.Mgr", "HideRun: not visible");
            }
        };
    }
}
