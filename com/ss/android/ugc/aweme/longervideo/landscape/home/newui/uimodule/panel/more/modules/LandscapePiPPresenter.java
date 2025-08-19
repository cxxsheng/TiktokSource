package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules;

import X.AbstractC2228708hW;
import X.C09CR;
import X.C2298108si;
import X.C2299608sx;
import X.C2330508xw;
import Y.AObjectS144S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.service.PadPIPServiceImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.o.pip.OIPiPService;
import com.ss.android.ugc.aweme.o.pip.OPiPService;
import com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapePiPPresenter extends QPresenter {
    public final Fragment a;
    public boolean b;
    public final AObjectS144S0100000_4 c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        C2299608sx c2299608sx = (C2299608sx) C09CR.LIZ(getQContext().getUiManager(), C2299608sx.class);
        if (c2299608sx != null && (mutableLiveData = c2299608sx.a) != null) {
            mutableLiveData.removeObserver(this.c);
        }
    }

    public LandscapePiPPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = new AObjectS144S0100000_4(this, 118);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        final LandscapeFeedItem landscapeFeedItem;
        MutableLiveData<Boolean> mutableLiveData;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            final OIPiPService oIPiPServiceLJFF = OPiPService.LJFF();
            View view = getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.view.MPItemView");
            final AbstractC2228708hW abstractC2228708hW = (AbstractC2228708hW) view;
            final IPadPIPService iPadPIPServiceLIZIZ = PadPIPServiceImpl.LIZIZ();
            boolean zLIZ = iPadPIPServiceLIZIZ.LIZ();
            this.b = zLIZ;
            oIPiPServiceLJFF.LJJI(zLIZ);
            abstractC2228708hW.LIZ(this.b);
            final View view2 = getQuery().view();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.08sw
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, ViewOnClickListenerC2299508sw.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(ViewOnClickListenerC2299508sw viewOnClickListenerC2299508sw, View view3) {
                    String simpleName;
                    if (!NoDoubleClickUtils.isDoubleClick(view2) && oIPiPServiceLJFF.LJJIII(MapsKt__MapsKt.mapOf(TuplesKt.to("is_landscape_status", ProfileManager.VERSION), TuplesKt.to("is_landscape_first", String.valueOf(C2315108vS.LIZJ(Boolean.valueOf(landscapeFeedItem.isFirst()))))))) {
                        this.b = iPadPIPServiceLIZIZ.LIZ();
                        abstractC2228708hW.LIZ(this.b);
                        iPadPIPServiceLIZIZ.LJJIFFI();
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC2299508sw.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.uim.pa.mor.mod1.LandscapePiPPresenter$onBind$$inlined$debounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_uimodule_panel_more_modules_LandscapePiPPresenter$onBind$$inlined$debounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            C2330508xw c2330508xw = (C2330508xw) getQContext().vmOfActivity(C2330508xw.class);
            c2330508xw.f1304J.observe(getQContext().lifecycleOwner(), new C2298108si(new ALambdaS477S0200000_4(this, abstractC2228708hW, 66)));
            c2330508xw.i.observe(getQContext().lifecycleOwner(), new C2298108si(new ALambdaS227S0300000_4(this, iPadPIPServiceLIZIZ, abstractC2228708hW, 25)), true);
            C2299608sx c2299608sx = (C2299608sx) C09CR.LIZ(getQContext().getUiManager(), C2299608sx.class);
            if (c2299608sx != null && (mutableLiveData = c2299608sx.a) != null) {
                mutableLiveData.observe(this.a, this.c);
            }
        }
    }
}
