package com.ss.android.ugc.aweme.pad_impl.business.tab;

import X.AbstractC1075310dyo;
import X.C097P;
import X.C0X8P;
import X.C0XNL;
import X.C1025120cfr;
import X.C1690690tzM;
import X.C1694320u5D;
import X.C16EO;
import X.C1972707hK;
import X.C21600419Yp;
import X.C2338608zF;
import X.InterfaceC1072640duV;
import X.InterfaceC2232808iB;
import X.InterfaceC831630Wd4;
import Y.AObserverS254S0100000_24;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadBottomTabMultiScreenOpt;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PadBottomTabDanmakuHelper extends AbstractC1075310dyo {
    public final int LIZIZ;
    public final int LIZJ;
    public View LIZLLL;
    public DuxImageView LJ;
    public final String LJFF;
    public final Lazy LJI;
    public Integer LJII;

    public final void LIZJ() {
        String aid;
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        this.LIZ.getEnterFrom();
        if (iDanmakuServiceLIZ.v0(this.LIZ.getCurrentAweme())) {
            View view = this.LIZLLL;
            if (view != null) {
                view.setVisibility(0);
            }
            this.LJII = 0;
            IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
            String str = this.LJFF;
            Aweme currentAweme = this.LIZ.getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            if (iDanmakuServiceLIZ2.T(str, aid)) {
                DuxImageView duxImageView = this.LJ;
                if (duxImageView != null) {
                    duxImageView.setImageResource(R.drawable.__res_0x7f084b2c);
                    return;
                }
                return;
            }
            DuxImageView duxImageView2 = this.LJ;
            if (duxImageView2 == null) {
                return;
            }
            duxImageView2.setImageResource(R.drawable.__res_0x7f084b2b);
            return;
        }
        View view2 = this.LIZLLL;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.LJII = 8;
    }

    @Override // X.AbstractC1075310dyo, X.InterfaceC1318950kJm
    public final void LIZIZ() {
        FragmentActivity activityP;
        String accountType;
        String aid;
        Aweme currentAweme;
        Aweme currentAweme2;
        Aweme currentAweme3;
        IFeedViewHolder curFeedViewHolder;
        VideoItemParams videoItemParams;
        FeedParam feedParamLJJ;
        View view = this.LIZLLL;
        int i = 0;
        if (view == null || view.getVisibility() != 0 || (activityP = this.LIZ.getActivityP()) == null) {
            return;
        }
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(this.LIZ.getCurrentAweme()));
        BaseListFragmentPanel baseListFragmentPanelLIZJ = C21600419Yp.LIZJ(activityP);
        if (baseListFragmentPanelLIZJ == null || (curFeedViewHolder = baseListFragmentPanelLIZJ.getCurFeedViewHolder()) == null || (videoItemParams = curFeedViewHolder.getVideoItemParams()) == null || (feedParamLJJ = videoItemParams.LJJ()) == null || (accountType = feedParamLJJ.getAccountType()) == null) {
            accountType = "danmaku";
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("enter_from", "bottom_tab");
        InterfaceC1072640duV interfaceC1072640duV = this.LIZ;
        String authorUid = null;
        if (interfaceC1072640duV != null && (currentAweme3 = interfaceC1072640duV.getCurrentAweme()) != null) {
            aid = currentAweme3.getAid();
        } else {
            aid = null;
        }
        pairArr[1] = TuplesKt.to("group_id", aid);
        pairArr[2] = TuplesKt.to("account_type", accountType);
        InterfaceC1072640duV interfaceC1072640duV2 = this.LIZ;
        if (interfaceC1072640duV2 != null && (currentAweme2 = interfaceC1072640duV2.getCurrentAweme()) != null) {
            authorUid = currentAweme2.getAuthorUid();
        }
        pairArr[3] = TuplesKt.to("author_id", authorUid);
        pairArr[4] = TuplesKt.to("log_pb", strLIZIZ);
        pairArr[5] = TuplesKt.to("danmaku_pub_show_style", "3");
        InterfaceC1072640duV interfaceC1072640duV3 = this.LIZ;
        if (interfaceC1072640duV3 != null && (currentAweme = interfaceC1072640duV3.getCurrentAweme()) != null && currentAweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme);
            i = (awemeRawAdLIZIZ == null || !awemeRawAdLIZIZ.isHardAd()) ? this.LIZIZ : this.LIZJ;
        }
        pairArr[6] = TuplesKt.to("ad_type", String.valueOf(i));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_pub_show", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.pad_impl.business.tab.PadBottomTabDanmakuHelper", "com.ss.android.ugc.aweme.pad_impl.business.tab.PadBottomTabDanmakuHelper", "changeAweme", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadBottomTabDanmakuHelper(InterfaceC1072640duV tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.LIZIZ = 1;
        this.LIZJ = 2;
        this.LJFF = "pad";
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(tabContext, 667));
    }

    @Override // X.InterfaceC1318950kJm
    public final void update(int i) {
        NextLiveData<Boolean> nextLiveData;
        if (PadBottomTabMultiScreenOpt.LIZ() && (i == 2 || i == 3)) {
            return;
        }
        LIZJ();
        C1694320u5D c1694320u5D = (C1694320u5D) this.LJI.getValue();
        if (c1694320u5D != null && (nextLiveData = c1694320u5D.a) != null) {
            nextLiveData.postValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1318950kJm
    public final void LIZ(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        NextLiveData<Integer> nextLiveData;
        final FragmentActivity activityP = this.LIZ.getActivityP();
        if (activityP == null) {
            return;
        }
        DuxImageView duxImageView = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b62);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b63);
        }
        this.LJ = duxImageView;
        View view2 = this.LIZLLL;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.pad_impl.business.tab.PadBottomTabDanmakuHelper$init$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, PadBottomTabDanmakuHelper$init$1.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(PadBottomTabDanmakuHelper$init$1 padBottomTabDanmakuHelper$init$1, View view3) {
                    String aid;
                    C1025120cfr c1025120cfr;
                    String aid2;
                    String authorUid;
                    IFeedViewHolder curFeedViewHolder;
                    VideoItemParams videoItemParams;
                    VideoControl videoControl;
                    padBottomTabDanmakuHelper$init$1.getClass();
                    IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                    Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                    PadBottomTabDanmakuHelper padBottomTabDanmakuHelper = padBottomTabDanmakuHelper$init$1.a;
                    String str = padBottomTabDanmakuHelper.LJFF;
                    Aweme currentAweme = padBottomTabDanmakuHelper.LIZ.getCurrentAweme();
                    String simpleName = null;
                    if (currentAweme != null) {
                        aid = currentAweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (!iDanmakuServiceLIZ.T(str, aid)) {
                        IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
                        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
                        Aweme currentAweme2 = padBottomTabDanmakuHelper$init$1.a.LIZ.getCurrentAweme();
                        PadBottomTabDanmakuHelper padBottomTabDanmakuHelper2 = padBottomTabDanmakuHelper$init$1.a;
                        iDanmakuServiceLIZ2.X(currentAweme2, padBottomTabDanmakuHelper2.LJFF, padBottomTabDanmakuHelper2.LIZ.getEnterFrom(), "bottom_tab", null, true, true);
                        DuxToast.showText(activityP, "弹幕已开启");
                    } else {
                        Aweme currentAweme3 = padBottomTabDanmakuHelper$init$1.a.LIZ.getCurrentAweme();
                        if (currentAweme3 != null && (videoControl = currentAweme3.getVideoControl()) != null && videoControl.timerStatus == 0) {
                            DuxToast.showText(activityP, R.string.__res_0x7f11b733);
                        } else if (!AccountProxyService.userService().isLogin()) {
                            AccountProxyService.showLogin(activityP, "bottom_tab", "click");
                        } else {
                            IDanmakuService iDanmakuServiceLIZ3 = DanmakuService.LIZ();
                            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ3, "getService(...)");
                            InterfaceC2232808iB interfaceC2232808iBN = iDanmakuServiceLIZ3.N(C0X8P.LIZ(padBottomTabDanmakuHelper$init$1.a.LIZ.getCurrentAweme(), new ALambdaS904S0100000_20(padBottomTabDanmakuHelper$init$1.a, 262)));
                            BaseListFragmentPanel baseListFragmentPanelLIZJ = C21600419Yp.LIZJ(activityP);
                            if (baseListFragmentPanelLIZJ != null && (curFeedViewHolder = baseListFragmentPanelLIZJ.getCurFeedViewHolder()) != null && (videoItemParams = curFeedViewHolder.getVideoItemParams()) != null) {
                                c1025120cfr = videoItemParams.feedItemFragment;
                            } else {
                                c1025120cfr = null;
                            }
                            IDanmakuService iDanmakuServiceLIZ4 = DanmakuService.LIZ();
                            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ4, "getService(...)");
                            iDanmakuServiceLIZ4.Z(interfaceC2232808iBN, c1025120cfr);
                            int currentPosition = (int) ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
                            if (Long.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration()).longValue() >= currentPosition) {
                                int iLongValue = (int) ((currentPosition / r6.longValue()) * 100);
                                Aweme currentAweme4 = padBottomTabDanmakuHelper$init$1.a.LIZ.getCurrentAweme();
                                String enterFrom = padBottomTabDanmakuHelper$init$1.a.LIZ.getEnterFrom();
                                Aweme currentAweme5 = padBottomTabDanmakuHelper$init$1.a.LIZ.getCurrentAweme();
                                if (currentAweme5 != null) {
                                    aid2 = currentAweme5.getAid();
                                } else {
                                    aid2 = null;
                                }
                                Aweme currentAweme6 = padBottomTabDanmakuHelper$init$1.a.LIZ.getCurrentAweme();
                                if (currentAweme6 != null) {
                                    authorUid = currentAweme6.getAuthorUid();
                                } else {
                                    authorUid = null;
                                }
                                C2338608zF.LIZ(currentAweme4, enterFrom, null, aid2, null, authorUid, C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(padBottomTabDanmakuHelper$init$1.a.LIZ.getCurrentAweme())), currentPosition, iLongValue, false, null, null, 3072);
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(padBottomTabDanmakuHelper$init$1.toString());
                            sb.append(',');
                            if (view3 != null) {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.bu.tab.PadBottomTabDanmakuHelper$init$1", "com_ss_android_ugc_aweme_pad_impl_business_tab_PadBottomTabDanmakuHelper$init$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        InterfaceC831630Wd4 interfaceC831630Wd4B0 = iDanmakuServiceLIZ.b0(this.LJFF);
        if (interfaceC831630Wd4B0 != null) {
            interfaceC831630Wd4B0.LJIIIZ(activityP, new AObserverS254S0100000_24(this, 34), false);
        }
        C1694320u5D c1694320u5D = (C1694320u5D) this.LJI.getValue();
        if (c1694320u5D != null && (nextLiveData = c1694320u5D.b) != null) {
            nextLiveData.observe(activityP, new C097P(new ALambdaS908S0100000_24(this, 571)));
        }
    }
}
