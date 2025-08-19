package com.bytedance.minigame.merge.app.minigame.live.module.living;

import X.C0JJS;
import X.C0XNL;
import X.C1797280wlH;
import X.C496360JRv;
import X.InterfaceC1797330wlM;
import android.app.Application;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCUtils;
import com.bytedance.minigame.merge.app.minigame.live.module.bi.GLiveEventUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.living.dialog.GLiveAudienceDialog;
import com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIContainer;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.popup.BdpPopupService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS124S0110000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GLiveUIHelper {
    public static final Companion Companion = new Companion();
    public final BdpAppContext ctx;
    public WeakReference<GLiveAudienceDialog> mAudienceDialogRef;
    public final Runnable mGuideRun;
    public LruCache<String, SoftReference<Drawable>> mMsgBitmapPool;
    public volatile boolean mNeedUpdateUI;
    public GLiveUIContainer mUIContainer;
    public final GameLiveServiceImpl service;

    public static final class Companion {
    }

    public final BdpAppContext getCtx() {
        return this.ctx;
    }

    public final WeakReference<GLiveAudienceDialog> getMAudienceDialogRef$minigame_ext_live_stream_release() {
        return this.mAudienceDialogRef;
    }

    public final LruCache<String, SoftReference<Drawable>> getMMsgBitmapPool$minigame_ext_live_stream_release() {
        return this.mMsgBitmapPool;
    }

    public final boolean getMNeedUpdateUI$minigame_ext_live_stream_release() {
        return this.mNeedUpdateUI;
    }

    public final GLiveUIContainer getMUIContainer$minigame_ext_live_stream_release() {
        return this.mUIContainer;
    }

    public final GameLiveServiceImpl getService() {
        return this.service;
    }

    public final void notifyUpdateAudienceList() {
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 326));
    }

    public final void onBackground() {
        this.mNeedUpdateUI = false;
        this.service.isLiving();
    }

    public final void onLiveStopped() {
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 327));
        this.mMsgBitmapPool.evictAll();
    }

    public final void onForeground() {
        GLiveUIContainer gLiveUIContainer;
        this.mNeedUpdateUI = true;
        if (this.service.isLiving() && (gLiveUIContainer = this.mUIContainer) != null) {
            gLiveUIContainer.notifyNormalMsgUpdated(-1L, false);
        }
    }

    public final void removeLiveUI() {
        GLiveUIContainer gLiveUIContainer = this.mUIContainer;
        if (gLiveUIContainer == null) {
            return;
        }
        gLiveUIContainer.removeFromParent(this.service.getMLayout$minigame_ext_live_stream_release());
        this.mUIContainer = null;
        this.mNeedUpdateUI = false;
    }

    public final void addLiveUI() {
        FragmentManager supportFragmentManager = this.service.getMActivity$minigame_ext_live_stream_release().getSupportFragmentManager();
        if (this.service.getMActivity$minigame_ext_live_stream_release().isFinishing() || this.service.getMActivity$minigame_ext_live_stream_release().isDestroyed() || supportFragmentManager == null || supportFragmentManager.isDestroyed() || this.mUIContainer != null) {
            return;
        }
        Rect menuButtonBoundingClientRect = ((TitleBarService) this.ctx.getService(TitleBarService.class)).getMenuButtonBoundingClientRect();
        GLiveUIContainer gLiveUIContainer = new GLiveUIContainer(this.service);
        gLiveUIContainer.getMUIBar$minigame_ext_live_stream_release().setOnAudienceClickListener(new View.OnClickListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveUIHelper.addLiveUI.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_app_minigame_live_module_living_GLiveUIHelper$addLiveUI$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_bytedance_minigame_merge_app_minigame_live_module_living_GLiveUIHelper$addLiveUI$1__onClick$___twin___(View view) {
                AppBrandLogger.d("GLive.client.m.living.ui", "onAudienceEntrance Clicked");
                GLiveUIHelper.this.getService().getMDataHelper$minigame_ext_live_stream_release().getMIPCClient$minigame_ext_live_stream_release().sendMethodPacket(IPCUtils.buildMethodPacket("method_fetch_audience", null));
                GLiveAudienceDialog gLiveAudienceDialogNewInst = GLiveAudienceDialog.Companion.newInst(GLiveUIHelper.this.getService(), GLiveUIHelper.this.getService().getAppContext().getAppInfo().isLandScape());
                GLiveUIHelper.this.setMAudienceDialogRef$minigame_ext_live_stream_release(new WeakReference<>(gLiveAudienceDialogNewInst));
                BdpPopupService bdpPopupService = (BdpPopupService) GLiveUIHelper.this.getCtx().getService(BdpPopupService.class);
                FragmentActivity mActivity$minigame_ext_live_stream_release = GLiveUIHelper.this.getService().getMActivity$minigame_ext_live_stream_release();
                InterfaceC1797330wlM.LLLZZ.getClass();
                bdpPopupService.submit(new C1797280wlH(gLiveAudienceDialogNewInst, mActivity$minigame_ext_live_stream_release, C0JJS.LIZLLL));
                GLiveEventUtil.INSTANCE.mpLiveAudienceClick(GLiveUIHelper.this.getService().getAppContext(), GLiveUIHelper.this.getService().getMDataHelper$minigame_ext_live_stream_release().getMAudienceNum$minigame_ext_live_stream_release());
            }

            public static void com_bytedance_minigame_merge_app_minigame_live_module_living_GLiveUIHelper$addLiveUI$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_app_minigame_live_module_living_GLiveUIHelper$addLiveUI$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_bytedance_minigame_merge_app_minigame_live_module_living_GLiveUIHelper$addLiveUI$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_bytedance_minigame_merge_app_minigame_live_module_living_GLiveUIHelper$addLiveUI$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_bytedance_minigame_merge_app_minigame_live_module_living_GLiveUIHelper$addLiveUI$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.liv114.GLiveUIHelper$addLiveUI$1", "com_bytedance_minigame_merge_app_minigame_live_module_living_GLiveUIHelper$addLiveUI$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        gLiveUIContainer.add2Parent(this.service.getMLayout$minigame_ext_live_stream_release(), menuButtonBoundingClientRect);
        this.mUIContainer = gLiveUIContainer;
        this.mNeedUpdateUI = true;
    }

    public final void showFloatGuide() throws Throwable {
        if (!this.service.isLiving()) {
            return;
        }
        FragmentManager supportFragmentManager = this.service.getMActivity$minigame_ext_live_stream_release().getSupportFragmentManager();
        if (!this.service.getMActivity$minigame_ext_live_stream_release().isFinishing() && !this.service.getMActivity$minigame_ext_live_stream_release().isDestroyed() && supportFragmentManager != null && !supportFragmentManager.isStateSaved()) {
            Application applicationContext = this.ctx.getApplicationContext();
            AppBrandLogger.d("GLive.client.m.living.ui", "showFloatGuide:", ((TitleBarService) this.ctx.getService(TitleBarService.class)).getMenuButtonBoundingClientRect());
            final FrameLayout mLayout$minigame_ext_live_stream_release = this.service.getMLayout$minigame_ext_live_stream_release();
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(applicationContext), R.layout.__res_0x7f0d2566, mLayout$minigame_ext_live_stream_release, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qzq), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveUIHelper.showFloatGuide.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_bytedance_minigame_merge_app_minigame_live_module_living_GLiveUIHelper$showFloatGuide$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_bytedance_minigame_merge_app_minigame_live_module_living_GLiveUIHelper$showFloatGuide$1__onClick$___twin___(View view) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(mLayout$minigame_ext_live_stream_release, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                public static void com_bytedance_minigame_merge_app_minigame_live_module_living_GLiveUIHelper$showFloatGuide$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2429211 viewOnClickListenerC2429211, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_app_minigame_live_module_living_GLiveUIHelper$showFloatGuide$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2429211, view);
                    } else {
                        OperateMonitor.onClick(view, viewOnClickListenerC2429211.getClass().getName());
                        com_bytedance_minigame_merge_app_minigame_live_module_living_GLiveUIHelper$showFloatGuide$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2429211, view);
                    }
                }

                public static void com_bytedance_minigame_merge_app_minigame_live_module_living_GLiveUIHelper$showFloatGuide$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2429211 viewOnClickListenerC2429211, View view) {
                    String simpleName;
                    viewOnClickListenerC2429211.com_bytedance_minigame_merge_app_minigame_live_module_living_GLiveUIHelper$showFloatGuide$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC2429211.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.liv114.GLiveUIHelper$showFloatGuide$1", "com_bytedance_minigame_merge_app_minigame_live_module_living_GLiveUIHelper$showFloatGuide$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388661;
            layoutParams.topMargin = (int) C496360JRv.LIZIZ(r7.bottom);
            layoutParams.rightMargin = (int) C496360JRv.LIZIZ(17.0f);
            mLayout$minigame_ext_live_stream_release.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
            AppBrandLogger.d("GLive.client.m.living.ui", "showFloatGuide");
            BdpPool.postMain(5000L, new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveUIHelper.showFloatGuide.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(mLayout$minigame_ext_live_stream_release, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
            });
        }
    }

    public final void setMAudienceDialogRef$minigame_ext_live_stream_release(WeakReference<GLiveAudienceDialog> weakReference) {
        this.mAudienceDialogRef = weakReference;
    }

    public final void setMNeedUpdateUI$minigame_ext_live_stream_release(boolean z) {
        this.mNeedUpdateUI = z;
    }

    public final void setMUIContainer$minigame_ext_live_stream_release(GLiveUIContainer gLiveUIContainer) {
        this.mUIContainer = gLiveUIContainer;
    }

    public final void setMMsgBitmapPool$minigame_ext_live_stream_release(LruCache<String, SoftReference<Drawable>> lruCache) {
        Intrinsics.checkNotNullParameter(lruCache, "<set-?>");
        this.mMsgBitmapPool = lruCache;
    }

    public final void onLiveStart(String type) {
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual("menu_item", type) && this.service.getMSpHelper$minigame_ext_live_stream_release().needShowDeepenDialog()) {
            z = true;
        } else {
            z = false;
        }
        BdpPool.runOnMain(new ALambdaS124S0110000_11(this, z, 1));
        if (this.service.getMSpHelper$minigame_ext_live_stream_release().needShowFloatGuide()) {
            BdpPool.postMain(ImSdkSlowDbOpCostLimitSettings.DEFAULT, this.mGuideRun);
        }
    }

    public GLiveUIHelper(GameLiveServiceImpl service, BdpAppContext ctx) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.service = service;
        this.ctx = ctx;
        this.mGuideRun = new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveUIHelper$mGuideRun$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.this$0.showFloatGuide();
            }
        };
        this.mMsgBitmapPool = new LruCache<>(128);
    }
}
