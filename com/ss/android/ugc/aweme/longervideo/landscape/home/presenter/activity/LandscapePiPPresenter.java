package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C09C5;
import X.C09CE;
import X.C09DR;
import X.C0XNL;
import X.C1318380kIr;
import X.C1669080tQV;
import X.C1671290tU4;
import X.C1683250tnM;
import X.C1683440tnf;
import X.C20106213ez;
import X.C2298008sh;
import X.C2315108vS;
import X.C2372909Bk;
import X.InterfaceC1654450t2u;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import X.InterfaceC1689750txq;
import X.InterfaceC1971307h6;
import Y.AObjectS144S0100000_4;
import Y.AObjectS170S0100000_33;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlaySwitchOptConfig;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewpager.QViewPager2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.mute.api.IMuteModeService;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.pip.OIPiPService;
import com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class LandscapePiPPresenter extends LandscapeActivityBasePresenter implements InterfaceC1971307h6, View.OnClickListener {
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C09C5 f11101m;
    public QViewPager2 n;
    public AbstractDialog o;
    public long q;
    public final Lazy g = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(470));
    public final Lazy h = FeedDescExternalKt.LIZLLL(AFLambdaS326S0000000_28.get$arr$(377));
    public final Lazy i = FeedDescExternalKt.LIZLLL(AFLambdaS326S0000000_28.get$arr$(378));
    public final Lazy j = FeedDescExternalKt.LIZLLL(AFLambdaS322S0000000_24.get$arr$(547));
    public final Lazy k = FeedDescExternalKt.LIZLLL(new ALambdaS835S0100000_4(this, 400));
    public final Lazy p = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 496));

    public final IPadPIPService d0() {
        return (IPadPIPService) this.j.getValue();
    }

    public final OIPiPService e0() {
        return (OIPiPService) this.g.getValue();
    }

    public final void k0() {
        C09DR player;
        C09DR player2;
        InterfaceC1684230tow interfaceC1684230towLIZLLL = e0().LIZLLL();
        if (interfaceC1684230towLIZLLL != null && (player2 = interfaceC1684230towLIZLLL.getPlayer()) != null) {
            player2.seek(0.0f);
        }
        InterfaceC1684230tow interfaceC1684230towLIZLLL2 = e0().LIZLLL();
        if (interfaceC1684230towLIZLLL2 != null && (player = interfaceC1684230towLIZLLL2.getPlayer()) != null) {
            player.resume();
        }
        C09C5 c09c5 = this.f11101m;
        if (c09c5 != null) {
            c09c5.LIZLLL = false;
        }
    }

    public final void m0() {
        C09DR player;
        C09DR player2;
        InterfaceC1684230tow interfaceC1684230towLIZLLL = e0().LIZLLL();
        if (interfaceC1684230towLIZLLL != null && (player2 = interfaceC1684230towLIZLLL.getPlayer()) != null) {
            player2.setLoop(false);
        }
        InterfaceC1684230tow interfaceC1684230towLIZLLL2 = e0().LIZLLL();
        if (interfaceC1684230towLIZLLL2 != null && (player = interfaceC1684230towLIZLLL2.getPlayer()) != null) {
            player.pause();
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        if (e0().LJJIFFI()) {
            OIPiPService oIPiPServiceE0 = e0();
            Bundle bundle = new Bundle();
            bundle.putString("close_type", "destroy_view");
            oIPiPServiceE0.LJIJJ(bundle);
        }
        U().f.removeObserver((Observer) this.p.getValue());
        FeedRecallHelper.LIZ.getClass();
        FeedRecallHelper.LJIIIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        this.n = (QViewPager2) getQuery().find(R.id.p7_).viewNullable();
        U().f.observeForever((Observer) this.p.getValue());
        Y(U().i, new AObjectS170S0100000_33(this, 254));
        Y(U().g, new AObjectS144S0100000_4(this, 134));
        e0().LJIL();
        FeedRecallHelper.LIZ.getClass();
        FeedRecallHelper.LJII(this);
    }

    public final void i0() {
        ViewPager2 viewPager2;
        LandscapeFeedItem landscapeFeedItem = W().d;
        int currentItem = 0;
        if (landscapeFeedItem == null) {
            if (V().hasNext()) {
                V().E4 = 1;
                QViewPager2 qViewPager2 = this.n;
                if (qViewPager2 != null && (viewPager2 = qViewPager2.getViewPager2()) != null) {
                    currentItem = viewPager2.getCurrentItem();
                }
                f0(currentItem, true, true);
                return;
            }
            k0();
            return;
        }
        if (!V().xl1()) {
            U().Zk1();
        }
        e0().LJJII(c0(this, landscapeFeedItem, null, false, 6));
        W().d = null;
        V().E4 = 2;
        V().Ql1(landscapeFeedItem);
        V().Ll1(C09CE.LJII(V().E4));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            b0(this, view);
        } else {
            OperateMonitor.onClick(view, LandscapePiPPresenter.class.getName());
            b0(this, view);
        }
    }

    @Override // X.InterfaceC1971307h6
    public final void LLLLLJLJLL(Set<String> aidSet) {
        Aweme aweme;
        String aid;
        Intrinsics.checkNotNullParameter(aidSet, "aidSet");
        LandscapeFeedItem landscapeFeedItem = V().A;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && (aid = aweme.getAid()) != null && aidSet.contains(aid)) {
            V().jl1().LJJII(new Runnable() { // from class: X.0tnO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.V().Il1();
                }
            }, aid);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final HashMap<String, String> T(LandscapeFeedItem landscapeFeedItem) {
        int iIntValue;
        HashMap<String, String> mapT = super.T(landscapeFeedItem);
        Integer value = U().L.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        mapT.put("is_small_window", ProfileManager.VERSION);
        String strLIZ = C1669080tQV.LIZ(Integer.valueOf(iIntValue));
        if (strLIZ == null) {
            strLIZ = "";
        }
        mapT.put("window_size", strLIZ);
        mapT.put("small_window_enter_method", "switch_to_background");
        mapT.put("small_window_type", "landscape");
        return mapT;
    }

    public static void b0(LandscapePiPPresenter landscapePiPPresenter, View view) {
        Integer numValueOf;
        int currentItem;
        ViewPager2 viewPager2;
        int currentItem2;
        ViewPager2 viewPager22;
        landscapePiPPresenter.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.smh) {
                landscapePiPPresenter.V().E4 = 2;
                QViewPager2 qViewPager2 = landscapePiPPresenter.n;
                if (qViewPager2 != null && (viewPager22 = qViewPager2.getViewPager2()) != null) {
                    currentItem2 = viewPager22.getCurrentItem();
                } else {
                    currentItem2 = 0;
                }
                landscapePiPPresenter.f0(currentItem2, false, false);
            } else if (numValueOf.intValue() == R.id.smm) {
                landscapePiPPresenter.V().E4 = 2;
                QViewPager2 qViewPager22 = landscapePiPPresenter.n;
                if (qViewPager22 != null && (viewPager2 = qViewPager22.getViewPager2()) != null) {
                    currentItem = viewPager2.getCurrentItem();
                } else {
                    currentItem = 0;
                }
                landscapePiPPresenter.f0(currentItem, true, false);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(landscapePiPPresenter.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.pre.act.LandscapePiPPresenter", "com_ss_android_ugc_aweme_longervideo_landscape_home_presenter_activity_LandscapePiPPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void f0(int i, boolean z, boolean z2) {
        List<T> list;
        int i2;
        String str;
        String id;
        C09DR player;
        QViewPager2 qViewPager2 = this.n;
        if (qViewPager2 == null) {
            return;
        }
        C1318380kIr c1318380kIrLJIJI = ComplianceServiceProvider.antiAddictionService().LJIJI();
        if (PortraitSupportTimingCloseExp.LIZ() && c1318380kIrLJIJI.LIZJ && c1318380kIrLJIJI.LIZLLL == TimingCloseType.PLAY_OVER && z && z2) {
            InterfaceC1684230tow interfaceC1684230towLIZLLL = e0().LIZLLL();
            if (interfaceC1684230towLIZLLL != null && (player = interfaceC1684230towLIZLLL.getPlayer()) != null) {
                player.pause();
                return;
            }
            return;
        }
        LandscapeFeedItem landscapeFeedItem = V().A;
        if (landscapeFeedItem != null && landscapeFeedItem.getNeedDelete()) {
            C2372909Bk c2372909BkJl1 = V().jl1();
            LandscapeFeedItem landscapeFeedItem2 = V().A;
            if (landscapeFeedItem2 == null || (id = landscapeFeedItem2.getId()) == null) {
                id = "";
            }
            c2372909BkJl1.LJJII(new Runnable() { // from class: X.0tnN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.V().Il1();
                }
            }, id);
        }
        InterfaceC1654450t2u<?> dataCenter = qViewPager2.getDataCenter();
        if (dataCenter != null && (list = dataCenter.getList()) != 0) {
            if (z) {
                i2 = i + 1;
            } else {
                i2 = i - 1;
            }
            if (i2 >= 0 && i2 < list.size()) {
                Object obj = list.get(i2);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
                LandscapeFeedItem landscapeFeedItem3 = (LandscapeFeedItem) obj;
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("moveToNext = ");
                    sb.append(i);
                    sb.append(", item = ");
                    sb.append(landscapeFeedItem3);
                    StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("moveToPre = ");
                    sb2.append(i);
                    sb2.append(", item = ");
                    sb2.append(landscapeFeedItem3);
                    StringBuilderCache.release(sb2);
                }
                if (d0().LJIJI(landscapeFeedItem3.getAweme())) {
                    qViewPager2.LIZ(i2);
                    if (!V().xl1()) {
                        U().Zk1();
                    }
                    OIPiPService oIPiPServiceE0 = e0();
                    if (z2) {
                        str = "auto";
                    } else {
                        str = "click";
                    }
                    oIPiPServiceE0.LJJII(c0(this, landscapeFeedItem3, str, false, 4));
                    V().Jl1(landscapeFeedItem3);
                    V().Ll1(C09CE.LJII(V().E4));
                    return;
                }
                f0(i2, z, z2);
            }
        }
    }

    public static C1683250tnM c0(final LandscapePiPPresenter landscapePiPPresenter, final LandscapeFeedItem landscapeFeedItem, String str, boolean z, int i) {
        C20106213ez c20106213ezLIZ;
        boolean z2;
        boolean z3;
        String authorUid;
        String aid;
        if ((i & 2) != 0) {
            str = "click";
        }
        if ((i & 4) != 0) {
            z = false;
        }
        landscapePiPPresenter.getClass();
        C1683250tnM c1683250tnM = new C1683250tnM(landscapeFeedItem);
        boolean zIsHorizontal = LongerVideoSizeUtils.isHorizontal(landscapeFeedItem.getAweme());
        Float fValueOf = Float.valueOf(1.1f);
        Float fValueOf2 = Float.valueOf(1.0f);
        if (zIsHorizontal) {
            int i2 = (int) (((C2298008sh) landscapePiPPresenter.k.getValue()).LIZIZ * 0.56f);
            c1683250tnM.LJIIJJI = new C1683440tnf(i2, (int) (i2 / 1.7777778f));
            List<Float> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf2, fValueOf, Float.valueOf(Float.MAX_VALUE)});
            Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
            c1683250tnM.LJIIJ = listListOf;
        } else {
            int i3 = (int) (((C2298008sh) landscapePiPPresenter.k.getValue()).LIZIZ * 0.35f);
            c1683250tnM.LJIIJJI = new C1683440tnf(i3, (int) (i3 / 0.5625f));
            List<Float> listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf2, fValueOf, Float.valueOf(1.35f)});
            Intrinsics.checkNotNullParameter(listListOf2, "<set-?>");
            c1683250tnM.LJIIJ = listListOf2;
        }
        c1683250tnM.LJIILJJIL = Integer.valueOf((((C2298008sh) landscapePiPPresenter.k.getValue()).LIZIZ - c1683250tnM.LJIIJJI.LIZ) - c1683250tnM.LJIILIIL);
        c1683250tnM.LJIILL = Integer.valueOf(c1683250tnM.LJIILIIL);
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme != null) {
            c20106213ezLIZ = InterfaceC1685040tqF.LIZIZ.LIZ(aweme, landscapeFeedItem.getSourceId(), new ALambdaS256S0300000_33(landscapePiPPresenter, landscapeFeedItem, aweme, 14));
        } else {
            c20106213ezLIZ = null;
        }
        c1683250tnM.LIZJ = c20106213ezLIZ;
        c1683250tnM.LJ = new InterfaceC1689750txq() { // from class: X.0tnH
            @Override // X.InterfaceC1689750txq
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJJZZIII(boolean z4) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLJ(float f) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLLLLL(float f, int i4) {
            }

            @Override // X.InterfaceC1689750txq
            public final void O0(BarrageMaskData barrageMaskData) {
            }

            @Override // X.InterfaceC1689750txq
            public final void X0() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // X.InterfaceC1689750txq
            public final void j1() {
            }

            @Override // X.InterfaceC1689750txq
            public final void jr(int i4, long j) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str2, long j, int i4) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str2, j, i4);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str2, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str2, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str2, boolean z4) {
                OnUIPlayListener.CC.$default$onBuffering(this, str2, z4);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str2, boolean z4, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str2, z4, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z4) {
                OnUIPlayListener.CC.$default$onBuffering(this, z4);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str2, boolean z4) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str2, z4);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str2, boolean z4) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str2, z4);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str2, boolean z4, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str2, z4, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z4) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z4);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i4, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i4, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i4) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str2, manualResolution, i4);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str2, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str2, barrageMaskData);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPause() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str2) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str2) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str2, int i4) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str2, i4);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str2) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str2, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str2, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str2) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str2) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str2) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str2, long j, long j2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str2, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str2, long j, long j2, boolean z4) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str2, j, j2, z4);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str2) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str2);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayStop() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, boolean z4) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, z4);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str2, int i4, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str2, i4, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str2) {
                OnUIPlayListener.CC.$default$onPlaying(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str2, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreRenderReady(String str2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str2) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str2) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str2, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPrepared() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreparing() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str2, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str2, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str2) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onReplay() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str2) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str2, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str2, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str2, boolean z4) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str2, z4);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str2, int i4, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str2, i4, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str2, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str2, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str2, IResolution iResolution, int i4) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str2, iResolution, i4);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str2, int i4, int i5) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str2, i4, i5);
            }

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
                this.a.V().Sl1(landscapeFeedItem.getAweme(), this.a.V().p1);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayCompleted() {
                String aid2;
                LandscapePiPPresenter landscapePiPPresenter2 = this.a;
                LandscapeFeedItem landscapeFeedItem2 = landscapeFeedItem;
                if (landscapePiPPresenter2.V().al1(landscapeFeedItem2)) {
                    landscapePiPPresenter2.i0();
                } else if (landscapePiPPresenter2.V().Fl1(landscapeFeedItem2)) {
                    landscapePiPPresenter2.m0();
                } else {
                    int iLIZIZ = BgPIPPlayOptConfig.LIZIZ();
                    if (iLIZIZ != 1) {
                        if (iLIZIZ != 2) {
                            landscapePiPPresenter2.k0();
                        } else {
                            landscapePiPPresenter2.m0();
                        }
                    } else {
                        landscapePiPPresenter2.i0();
                    }
                }
                LandscapeActivityVM landscapeActivityVMV = this.a.V();
                Aweme aweme2 = landscapeFeedItem.getAweme();
                if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                    aid2 = "";
                }
                landscapeActivityVMV.getClass();
                landscapeActivityVMV.w4.remove(aid2);
            }

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            @Override // X.InterfaceC1689750txq
            public final void LLILZ(long j, long j2) {
                String aid2;
                if (j2 > 0 && j >= 0) {
                    LandscapeActivityVM landscapeActivityVMV = this.a.V();
                    Aweme aweme2 = landscapeFeedItem.getAweme();
                    if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                        aid2 = "";
                    }
                    landscapeActivityVMV.Rl1((j * 100.0f) / j2, aid2);
                    LandscapePiPPresenter landscapePiPPresenter2 = this.a;
                    LandscapeFeedItem landscapeFeedItem2 = landscapeFeedItem;
                    if (landscapePiPPresenter2.V().al1(landscapeFeedItem2) && landscapePiPPresenter2.V().tl1() && C2315108vS.LJFF(landscapeFeedItem2.getAweme()) && j - landscapePiPPresenter2.q >= 1000) {
                        landscapePiPPresenter2.q = j;
                        long j3 = j2 - (j % j2);
                        if (j2 > 30000 && j3 < 30000 && landscapePiPPresenter2.W().bl1(landscapeFeedItem2) == null) {
                            landscapePiPPresenter2.W().cl1(landscapeFeedItem2, false);
                        }
                        if (landscapePiPPresenter2.V().tl1() && C2315108vS.LJFF(landscapeFeedItem2.getAweme()) && landscapePiPPresenter2.W().bl1(landscapeFeedItem2) != null && !landscapePiPPresenter2.W().e) {
                            LandscapeFeedItem landscapeFeedItemBl1 = landscapePiPPresenter2.W().bl1(landscapeFeedItem2);
                            if (!Intrinsics.areEqual(landscapePiPPresenter2.W().d, landscapeFeedItemBl1)) {
                                landscapePiPPresenter2.W().d = landscapeFeedItemBl1;
                            }
                        }
                    }
                }
            }
        };
        c1683250tnM.LJIJJLI = true;
        c1683250tnM.LJIIZILJ = new ALambdaS864S0100000_33(landscapePiPPresenter, 497);
        IMuteModeService iMuteModeServiceLJJ = MuteModeServiceImpl.LJJ();
        if (iMuteModeServiceLJJ.LJIJJLI() && iMuteModeServiceLJJ.LIZIZ()) {
            z2 = false;
        } else {
            z2 = true;
        }
        c1683250tnM.LJIJJ = z2;
        c1683250tnM.LJIJ = new ALambdaS506S0200000_33(landscapePiPPresenter, landscapeFeedItem, 32);
        c1683250tnM.LJIJI = new ALambdaS888S0100000_4(landscapePiPPresenter, 475);
        C09C5 c09c5 = new C09C5(landscapeFeedItem, landscapePiPPresenter.V(), landscapePiPPresenter.T(landscapeFeedItem));
        landscapePiPPresenter.f11101m = c09c5;
        c1683250tnM.LIZLLL = c09c5;
        c1683250tnM.LJI = landscapePiPPresenter.V().C3;
        c1683250tnM.LJII = landscapePiPPresenter.V().C3;
        c1683250tnM.LJIIIIZZ = landscapePiPPresenter;
        c1683250tnM.LJIIIZ = landscapePiPPresenter;
        c1683250tnM.LJJIFFI = "landscape_mode";
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1683250tnM.LJJ = z;
        landscapePiPPresenter.V().al1(landscapeFeedItem);
        if (BgPlaySwitchOptConfig.LIZIZ() && !C1671290tU4.LJFF()) {
            z3 = true;
        } else {
            z3 = false;
        }
        c1683250tnM.LJJIII = z3;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("is_landscape_status", ProfileManager.VERSION);
        pairArr[1] = TuplesKt.to("is_landscape_first", String.valueOf(C2315108vS.LIZJ(Boolean.valueOf(landscapeFeedItem.isFirst()))));
        Aweme aweme2 = landscapeFeedItem.getAweme();
        String str2 = "";
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        pairArr[2] = TuplesKt.to("author_id", authorUid);
        Aweme aweme3 = landscapeFeedItem.getAweme();
        if (aweme3 != null && (aid = aweme3.getAid()) != null) {
            str2 = aid;
        }
        pairArr[3] = TuplesKt.to("group_id", str2);
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        Intrinsics.checkNotNullParameter(mapMapOf, "<set-?>");
        c1683250tnM.LJJII = mapMapOf;
        return c1683250tnM;
    }
}
