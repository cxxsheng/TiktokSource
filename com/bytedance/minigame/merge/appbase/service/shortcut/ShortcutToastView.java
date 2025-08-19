package com.bytedance.minigame.merge.appbase.service.shortcut;

import X.C0J50;
import X.C0XNL;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ShortcutToastView extends FrameLayout {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;

    public boolean com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutToastView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutToastView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public static final class Companion {
        public final void showAddDesktopSuccessToast(BdpAppContext appContext) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            BdpPool.runOnMain(new ALambdaS837S0100000_6(appContext, 257));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutToastView(BdpAppContext appContext) throws Throwable {
        super(appContext.getApplicationContext(), null, 0);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d247f, this, true);
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(appContext.getAppInfo().getIcon());
        bdpLoadImageOptions.into(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._41_res_0x7f0a052c));
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
        String appName = appContext.getAppInfo().getAppName();
        if (appContext.getAppInfo().getAppName().length() > 5) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = appContext.getAppInfo().getAppName().substring(0, 5);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            appName = StringBuilderCache.release(sb);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._42_res_0x7f0a052d);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("「 ");
        sb2.append(appName);
        sb2.append(" 」已添加到桌面");
        textView.setText(StringBuilderCache.release(sb2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._40_res_0x7f0a052b), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutToastView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutToastView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutToastView$1__onClick$___twin___(View view) {
                C0J50 miniAppContainerView = ((MiniAppStatusService) ShortcutToastView.this.getAppContext().getService(MiniAppStatusService.class)).getMiniAppContainerView();
                if (miniAppContainerView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(miniAppContainerView, ShortcutToastView.this);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutToastView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutToastView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutToastView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutToastView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutToastView$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(System.currentTimeMillis());
                        sb3.append(",2,");
                        sb3.append(anonymousClass1.toString());
                        sb3.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb3.append(simpleName);
                        sb3.append(',');
                        sb3.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb3.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.ShortcutToastView$1", "com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutToastView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        BdpPool.postMain(PageSessionHandleDelay.DEFAULT, new ALambdaS837S0100000_6(this, 256));
    }

    public static boolean com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutToastView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ShortcutToastView shortcutToastView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(shortcutToastView.com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutToastView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, shortcutToastView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.ShortcutToastView", "com_bytedance_minigame_merge_appbase_service_shortcut_ShortcutToastView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
