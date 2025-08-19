package com.ss.android.ugc.aweme.feed.danmaku.ui.detail.child;

import X.C0XAI;
import X.C527380KfV;
import X.C829050WXk;
import X.C829080WXn;
import X.InterfaceC830620WbR;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.child.DDPReportModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DDPAbsModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DanmakuDetailPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.danmaku.utils.CommercializeTrack;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DDPReportModule extends DDPAbsModule {
    public final /* synthetic */ C527380KfV c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DDPReportModule";
    }

    public DDPReportModule() {
        super(0, 3);
        this.c = new C527380KfV("ddp");
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DDPAbsModule
    public final void LJIJJLI() {
        final String eventType;
        final DanmakuDetailPanelCommonItemView danmakuDetailPanelCommonItemView;
        final C829080WXn c829080WXn = this.b;
        if (c829080WXn == null) {
            return;
        }
        final InterfaceC830620WbR interfaceC830620WbR = c829080WXn.b;
        C0XAI c0xaiLIZ = c829080WXn.LIZ();
        if (c0xaiLIZ != null && (eventType = c0xaiLIZ.getEventType()) != null && (danmakuDetailPanelCommonItemView = (DanmakuDetailPanelCommonItemView) LJIIZILJ().viewNullable()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(danmakuDetailPanelCommonItemView, new View.OnClickListener() { // from class: X.0WYD
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C0WYD.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C0WYD c0wyd, View view) {
                    Context context;
                    Activity activityLIZ;
                    String eventType2;
                    Aweme aweme;
                    FragmentActivity activity;
                    InterfaceC830620WbR interfaceC830620WbR2;
                    C0XAI c0xaiLIZ2;
                    C0XAI c0xaiLIZIZ;
                    String simpleName = null;
                    if (!NoDoubleClickUtils.isDoubleClick(danmakuDetailPanelCommonItemView)) {
                        C527370KfU c527370KfU = this.c.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("弹幕举报，danmakuId=");
                        sb.append(interfaceC830620WbR.LIZLLL());
                        sb.append(", text=");
                        sb.append(interfaceC830620WbR.getText());
                        C527370KfU.LIZ(c527370KfU, StringBuilderCache.release(sb));
                        DDPReportModule dDPReportModule = this;
                        String str = eventType;
                        View viewViewNullable = dDPReportModule.LJIIZILJ().viewNullable();
                        boolean zIsLandScape = false;
                        int i = 1;
                        if (viewViewNullable != null && (context = viewViewNullable.getContext()) != null && (activityLIZ = C0WV9.LIZ(context)) != null) {
                            if (!AccountProxyService.userService().isLogin()) {
                                AccountProxyService.showLogin(activityLIZ, str, "report_danmaku", null, null);
                            } else {
                                DDPReportModule dDPReportModule2 = this;
                                C829080WXn c829080WXn2 = c829080WXn;
                                final IDanmakuController iDanmakuController = c829080WXn2.a;
                                final InterfaceC830620WbR interfaceC830620WbR3 = interfaceC830620WbR;
                                String str2 = c829080WXn2.c;
                                dDPReportModule2.getClass();
                                C0XAI c0xaiLIZIZ2 = iDanmakuController.LIZIZ();
                                C0WYE c0wye = new C0WYE();
                                if (c0xaiLIZIZ2 != null) {
                                    eventType2 = c0xaiLIZIZ2.getEventType();
                                } else {
                                    eventType2 = null;
                                }
                                c0wye.LIZIZ = eventType2;
                                c0wye.LIZJ = "danmaku_interact_more_panel";
                                c0wye.LJFF = interfaceC830620WbR3.LIZIZ();
                                if (c0xaiLIZIZ2 != null) {
                                    aweme = c0xaiLIZIZ2.getAweme();
                                } else {
                                    aweme = null;
                                }
                                c0wye.LIZ = aweme;
                                c0wye.LIZLLL = interfaceC830620WbR3.LIZLLL();
                                c0wye.LJ = interfaceC830620WbR3.LJFF();
                                c0wye.LJI = interfaceC830620WbR3.getText();
                                if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                                    i = 3;
                                }
                                c0wye.LJII = Integer.valueOf(i);
                                c0wye.LJIIIIZZ = str2;
                                c0wye.LJIIIZ = interfaceC830620WbR3.isAd();
                                CommercializeTrack.DanmakuPosition danmakuPosition = CommercializeTrack.DanmakuPosition.VIDEO;
                                Intrinsics.checkNotNullParameter(danmakuPosition, "<set-?>");
                                c0wye.LJIIJ = danmakuPosition;
                                iDanmakuController.LIZJ(IDanmakuController.Command.REPORT_DIALOG_SHOW, interfaceC830620WbR3);
                                C830640WbT.LIZ(iDanmakuController, interfaceC830620WbR3).LIZIZ(C832190Wdy.LIZ);
                                if (c0xaiLIZIZ2 != null) {
                                    activity = c0xaiLIZIZ2.getActivity();
                                } else {
                                    activity = null;
                                }
                                C832190Wdy.LIZ(activity, c0wye, new InterfaceC832170Wdw() { // from class: X.0WYF
                                    @Override // X.InterfaceC832170Wdw
                                    public final void LIZJ() {
                                    }

                                    @Override // X.InterfaceC832170Wdw
                                    public final void LIZIZ() {
                                        iDanmakuController.LIZJ(IDanmakuController.Command.REPORT_DIALOG_CLOSE, interfaceC830620WbR3);
                                        C830640WbT.LIZ(iDanmakuController, interfaceC830620WbR3).LIZ(C832190Wdy.LIZ);
                                    }

                                    @Override // X.InterfaceC832170Wdw
                                    public final void LIZ(boolean z) {
                                        if (z) {
                                            iDanmakuController.LIZJ(IDanmakuController.Command.REPORT, interfaceC830620WbR3);
                                        }
                                    }
                                });
                                DDPReportModule dDPReportModule3 = this;
                                C829080WXn c829080WXn3 = dDPReportModule3.b;
                                if (c829080WXn3 != null && (interfaceC830620WbR2 = c829080WXn3.b) != null && (c0xaiLIZ2 = c829080WXn3.LIZ()) != null) {
                                    String eventType3 = c0xaiLIZ2.getEventType();
                                    Aweme aweme2 = c0xaiLIZ2.getAweme();
                                    String strLIZLLL = interfaceC830620WbR2.LIZLLL();
                                    String strLJFF = interfaceC830620WbR2.LJFF();
                                    C829080WXn c829080WXn4 = dDPReportModule3.b;
                                    if (c829080WXn4 != null && (c0xaiLIZIZ = c829080WXn4.a.LIZIZ()) != null) {
                                        zIsLandScape = c0xaiLIZIZ.isLandScape();
                                    }
                                    TrackUtils.LJIIL(aweme2, eventType3, strLIZLLL, strLJFF, zIsLandScape);
                                }
                            }
                        }
                        this.LJIJ();
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(c0wyd.toString());
                            sb2.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.de.chi.DDPReportModule$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_detail_child_DDPReportModule$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = DanmakuDetailPanelCommonItemView.i;
        DanmakuDetailPanelCommonItemView danmakuDetailPanelCommonItemViewLIZ = C829050WXk.LIZ(context);
        danmakuDetailPanelCommonItemViewLIZ.H1("举报");
        DanmakuDetailPanelCommonItemView.E1(danmakuDetailPanelCommonItemViewLIZ, R.drawable.__res_0x7f082c5d);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(danmakuDetailPanelCommonItemViewLIZ.getResources(), R.color.__res_0x7f060156);
        TextView titleTextView = danmakuDetailPanelCommonItemViewLIZ.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
        DuxImageView iconImageView = danmakuDetailPanelCommonItemViewLIZ.getIconImageView();
        if (iconImageView != null) {
            iconImageView.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
        View arrowTailImageView = danmakuDetailPanelCommonItemViewLIZ.getArrowTailImageView();
        if (arrowTailImageView != null) {
            arrowTailImageView.setVisibility(8);
        }
        DuxSwitch switchTail = danmakuDetailPanelCommonItemViewLIZ.getSwitchTail();
        if (switchTail != null) {
            switchTail.setVisibility(8);
        }
        return danmakuDetailPanelCommonItemViewLIZ;
    }
}
