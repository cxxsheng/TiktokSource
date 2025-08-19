package com.bytedance.minigame.merge.app.minigame.live.module.entrance;

import X.AbstractC489280J0p;
import X.C0J9U;
import X.C0JJY;
import X.C0XNL;
import X.C482310Ip0;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.bi.GLiveEventUtil;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.titlemenu.MenuItemEventType;
import com.minigame.merge.miniapp.titlemenu.item.MenuItemOrder;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GLiveMenuItem extends AbstractC489280J0p<BdpAppContext> implements View.OnClickListener {
    public final C0JJY mItemView;
    public final Dialog menu;
    public final GameLiveServiceImpl service;

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public String getId() {
        return "game-live";
    }

    @Override // X.AbstractC489280J0p
    public void initView(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public boolean isInteractOperation() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_minigame_merge_app_minigame_live_module_entrance_GLiveMenuItem_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final Dialog getMenu() {
        return this.menu;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public C0JJY getView() {
        return this.mItemView;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public float getOrderId() {
        return MenuItemOrder.GLiveMenuItem.ordinal();
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public /* bridge */ /* synthetic */ View getView() {
        return getView();
    }

    public final void updateMenuVisibility() {
        updateMenuVisibility(this.mItemView);
    }

    public final void updateMenuStatus(boolean z) {
        updateMenuStatus(z, this.mItemView);
    }

    private final void updateMenuVisibility(C0JJY c0jjy) {
        int i;
        if (this.service.isLiveAllowed$minigame_ext_live_stream_release()) {
            i = 0;
        } else {
            i = 4;
        }
        c0jjy.setVisibility(i);
    }

    public void com_bytedance_minigame_merge_app_minigame_live_module_entrance_GLiveMenuItem__onClick$___twin___(View view) {
        C482310Ip0.LJJIIZ(getAppContext(), "mp_more_selected_btn_click", MenuItemEventType.LIVE.getTypeName(), this.isReady);
        if (!this.service.isLiving()) {
            GLiveEventUtil.INSTANCE.mpLiveStartClick(this.service.getAppContext());
            GLiveStartLiveUtil.INSTANCE.tryOpenLive(this.service, "menu_item", false, new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveMenuItem.onClick.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GLiveMenuItem.this.getMenu().dismiss();
                }
            }, AFLambdaS364S0000000_11.get$arr$(34));
        } else {
            this.service.getMGuideQuitHelper$minigame_ext_live_stream_release().handleLiveQuit(new ALambdaS895S0100000_11(this, 45));
            this.menu.dismiss();
        }
    }

    private final void updateMenuStatus(final boolean z, final C0JJY c0jjy) {
        C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveMenuItem.updateMenuStatus.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!z) {
                    c0jjy.setIcon(ResUtils.getDrawable(this.applicationContext, R.drawable.__res_0x7f0847d1));
                    c0jjy.setLabel(this.getAppContext().getApplicationContext().getString(R.string.__res_0x7f1158c6));
                } else {
                    c0jjy.setIcon(ResUtils.getDrawable(this.applicationContext, R.drawable.__res_0x7f0847d0));
                    c0jjy.setLabel(this.getAppContext().getApplicationContext().getString(R.string.__res_0x7f1158c5));
                }
            }
        }, true);
    }

    public static void com_bytedance_minigame_merge_app_minigame_live_module_entrance_GLiveMenuItem_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(GLiveMenuItem gLiveMenuItem, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_minigame_merge_app_minigame_live_module_entrance_GLiveMenuItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(gLiveMenuItem, view);
        } else {
            OperateMonitor.onClick(view, gLiveMenuItem.getClass().getName());
            com_bytedance_minigame_merge_app_minigame_live_module_entrance_GLiveMenuItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(gLiveMenuItem, view);
        }
    }

    public static void com_bytedance_minigame_merge_app_minigame_live_module_entrance_GLiveMenuItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(GLiveMenuItem gLiveMenuItem, View view) {
        String simpleName;
        gLiveMenuItem.com_bytedance_minigame_merge_app_minigame_live_module_entrance_GLiveMenuItem__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(gLiveMenuItem.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.ent.GLiveMenuItem", "com_bytedance_minigame_merge_app_minigame_live_module_entrance_GLiveMenuItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GLiveMenuItem(GameLiveServiceImpl service, Context context, MenuItemStyle style, Dialog menu) {
        super(service.getAppContext());
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(menu, "menu");
        this.service = service;
        this.menu = menu;
        C0JJY c0jjy = new C0JJY(context, style);
        updateMenuStatus(service.isLiving(), c0jjy);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0jjy, this);
        updateMenuVisibility(c0jjy);
        addEvent(c0jjy, "mp_more_selected_btn_show", MenuItemEventType.LIVE.getTypeName());
        this.mItemView = c0jjy;
    }
}
