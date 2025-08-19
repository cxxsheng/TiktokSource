package com.ss.android.ugc.aweme.miniluna.playpage.base;

import X.AbstractC2192671Akw;
import X.AbstractC2193471AmE;
import X.AbstractC2194381Anh;
import X.AnonymousClass0207;
import X.C1043940dAD;
import X.C1048150dH0;
import X.C1077350e26;
import X.C1078720e4J;
import X.C1288590jWo;
import X.C12P2;
import X.C12XE;
import X.C1363370lTQ;
import X.C1887190z6I;
import X.C18RH;
import X.C19873812ib;
import X.C1AVK;
import X.C21288818Ct;
import X.C21289318Cy;
import X.C2188411Ae4;
import X.C2189241AfP;
import X.C2189291AfU;
import X.C2191661AjJ;
import X.C2191671AjK;
import X.C2192401AkV;
import X.C2192411AkW;
import X.C2192441AkZ;
import X.C2192571Akm;
import X.C2192681Akx;
import X.C2192691Aky;
import X.C2192721Al1;
import X.C2192741Al3;
import X.C2192751Al4;
import X.C2193351Am2;
import X.C2193501AmH;
import X.C2194001An5;
import X.C2194521Anv;
import X.C2194531Anw;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.C2196311Aqo;
import X.C2196321Aqp;
import X.C2199171AvQ;
import X.C2322521Fot;
import X.C405820Fov;
import X.C564520LyJ;
import X.InterfaceC1077380e29;
import X.InterfaceC19814112Xo;
import X.InterfaceC2193541AmL;
import X.InterfaceC2193831Amo;
import X.InterfaceC2194801AoN;
import X.InterfaceC2197911AtO;
import X.InterfaceC2199061AvF;
import X.InterfaceC2199871AwY;
import Y.ACListenerS57S0100000_20;
import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.hunter.ability.IHunterLifecycle;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.optimize.statistics.FrescoMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DisableMiniDiversion;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.guider.CompleteMethod;
import com.ss.android.ugc.aweme.dsp.guider.DspTutorialType;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.LunaComplianceView;
import com.ss.android.ugc.aweme.dsp.luna.LunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.luna.ProgressLayout;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDBottomCtrlView;
import com.ss.android.ugc.aweme.dsp.playpage.widget.custom.ViewTooltip;
import com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDFilterScrollVerticalVPager;
import com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.ShowFeedDiversionBottomBarScene;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.media.VideoPlayable;
import com.ss.android.ugc.aweme.miniluna.playpage.MDLunaMainPlayerFragment;
import com.ss.android.ugc.aweme.miniluna.playpage.MDLunaMainPlayerViewModel;
import com.ss.android.ugc.aweme.miniluna.playpage.MDLunaSubPlayerViewModel;
import com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment;
import com.ss.android.ugc.aweme.miniluna.util.DiversionBottomBarAction;
import com.ss.android.ugc.aweme.miniluna.util.DiversionEntranceUtils;
import com.ss.android.ugc.aweme.miniluna.util.JSONUtil;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.miniluna.vip.ILunaPayService;
import com.ss.android.ugc.aweme.miniluna.vip.ILunaVipPopupTrigger;
import com.ss.android.ugc.aweme.miniluna.vip.LunaCommercializationAB;
import com.ss.android.ugc.aweme.miniluna.vip.MiniVipPopUpOptConfig;
import com.ss.android.ugc.aweme.miniluna.vip.UpsellInfoReresher;
import com.ss.android.ugc.aweme.minilunaplayer.views.seek.SeekContainerView;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes42.dex */
public abstract class MDLunaBasePlayerFragment extends MDBaseFragment implements InterfaceC2193541AmL, InterfaceC2199061AvF, ILunaVipPopupTrigger, InterfaceC2197911AtO {
    public int A;
    public int B;
    public C1288590jWo C;
    public LunaDownloadButton D;
    public final Lazy E;
    public final C2192681Akx F;
    public boolean G;
    public boolean H;
    public final C2192721Al1 I;

    /* renamed from: J, reason: collision with root package name */
    public final C2192751Al4 f11280J;
    public final C1078720e4J K;
    public final InterfaceC2193831Amo n;
    public DspScene o;
    public final PageContext p;
    public MDVerticalViewPager q;
    public ViewGroup r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public MDBottomCtrlView f11281t;
    public LottieAnimationView u;
    public C2192741Al3 v;
    public final Lazy w;
    public boolean x;
    public boolean y;
    public ViewTooltip z;

    public MDLunaBasePlayerFragment() {
        this((Page) null, 3);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public void CV() {
        this.G = true;
    }

    @Override // X.InterfaceC2193541AmL
    public final void Ia(C2194581Ao1 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
    }

    public boolean JV() {
        return true;
    }

    public abstract TabInfo KV();

    public String MV() {
        return "";
    }

    public abstract boolean OV();

    public abstract void RV();

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/miniluna/playpage/base/MDLunaBasePlayerFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MDLunaBasePlayerFragment";
    }

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    public void onClean() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC2193541AmL
    public final InterfaceC2193831Amo HN() {
        return this.n;
    }

    @Override // X.InterfaceC2193541AmL
    public final Boolean gU() {
        return Boolean.FALSE;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public boolean wV() {
        return this.G;
    }

    @Override // X.InterfaceC2193541AmL
    public final PageContext LJIILIIL() {
        PageContext pageContext = this.e;
        if (pageContext == null) {
            return this.p;
        }
        return pageContext;
    }

    @Override // X.InterfaceC2193541AmL
    public final FragmentManager Nq() {
        return getChildFragmentManager();
    }

    @Override // X.InterfaceC2193541AmL
    public final boolean oh() {
        return getUserVisibleHint();
    }

    public final AbstractC2192671Akw NV() {
        C1363370lTQ c1363370lTQ = this.f;
        if (c1363370lTQ instanceof AbstractC2192671Akw) {
            return (AbstractC2192671Akw) c1363370lTQ;
        }
        return null;
    }

    @Override // X.InterfaceC2193541AmL
    public final MiniLunaPage NL() {
        if (this instanceof MDLunaMainPlayerFragment) {
            MiniLunaPage.Companion.getClass();
            return MiniLunaPage.TRACK_RECOMMEND;
        }
        MiniLunaPage page = this.c.getPage();
        if (page != null) {
            return page;
        }
        MiniLunaPage.Companion.getClass();
        return MiniLunaPage.SUB_PLAY_PAGE;
    }

    @Override // X.InterfaceC2193541AmL
    public final C2189241AfP getPlayListType() {
        DspPlaylist dspPlaylistLJIILIIL;
        C2189241AfP c2189241AfPLJIIJJI;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL = LJLLLL();
        if (abstractC2194381AnhLJLLLL == null || (dspPlaylistLJIILIIL = abstractC2194381AnhLJLLLL.LJIILIIL()) == null || (c2189241AfPLJIIJJI = dspPlaylistLJIILIIL.LJIIJJI()) == null) {
            C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
            return C2189241AfP.LIZJ;
        }
        return c2189241AfPLJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final int layoutId() {
        if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).getMiniLunaDiversionRoadOpt()) {
            return R.layout.__res_0x7f0d240f;
        }
        return R.layout.__res_0x7f0d240e;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C2192691Aky c2192691Aky = (C2192691Aky) this.E.getValue();
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadUtils.LJIIZILJ(c2192691Aky);
        this.v = null;
        this.q = null;
        this.f11281t = null;
        this.g = null;
        this.s = null;
        this.D = null;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        QmiHandler.removeCallbacksAndMessages2((Handler) this.w.getValue(), null);
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        AbstractC2192671Akw abstractC2192671AkwNV = NV();
        if (abstractC2192671AkwNV != null) {
            abstractC2192671AkwNV.o = true;
        }
        AbstractC2194381Anh abstractC2194381AnhLJLLLL = LJLLLL();
        if (abstractC2194381AnhLJLLLL != null) {
            abstractC2194381AnhLJLLLL.LJII(this);
        }
    }

    @Override // X.InterfaceC2193541AmL
    public final boolean yg() {
        Boolean boolValueOf;
        AbstractC2192671Akw abstractC2192671AkwNV = NV();
        if (abstractC2192671AkwNV != null && (boolValueOf = Boolean.valueOf(abstractC2192671AkwNV.dl1())) != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final void SV() {
        if (getContext() != null) {
            Handler mainHandler = (Handler) this.w.getValue();
            ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(this, 853);
            ALambdaS877S0100000_46 aLambdaS877S0100000_462 = new ALambdaS877S0100000_46(this, 854);
            Intrinsics.checkNotNullParameter(mainHandler, "mainHandler");
            mainHandler.postDelayed(new AnonymousClass0207(aLambdaS877S0100000_46, aLambdaS877S0100000_462), 15000L);
        }
    }

    public final void PV() {
        C2194581Ao1 current;
        ViewGroup viewGroup;
        MDPlayerBaseViewModel mDPlayerBaseViewModel;
        C2194581Ao1 current2;
        IPlayable lunaOriginData;
        TrackPlayable trackPlayable;
        MDLunaDataSource mDLunaDataSource;
        C2192741Al3 c2192741Al3;
        C2194581Ao1 current3;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL = LJLLLL();
        if (abstractC2194381AnhLJLLLL != null) {
            current = abstractC2194381AnhLJLLLL.getCurrent();
        } else {
            current = null;
        }
        if ((current instanceof C2194001An5) && (c2192741Al3 = this.v) != null) {
            C2193351Am2 c2193351Am2 = c2192741Al3.b[1];
            Intrinsics.checkNotNull(c2193351Am2);
            AbstractC2194381Anh abstractC2194381AnhLJLLLL2 = LJLLLL();
            if (abstractC2194381AnhLJLLLL2 != null) {
                current3 = abstractC2194381AnhLJLLLL2.getCurrent();
            } else {
                current3 = null;
            }
            C2192741Al3.LJJ(c2193351Am2, current3);
        }
        if (getUserVisibleHint() && (viewGroup = this.r) != null && viewGroup.getVisibility() == 0) {
            C1363370lTQ c1363370lTQ = this.f;
            if ((c1363370lTQ instanceof AbstractC2192671Akw) && (mDPlayerBaseViewModel = (MDPlayerBaseViewModel) c1363370lTQ) != null) {
                AbstractC2194381Anh abstractC2194381AnhAl1 = mDPlayerBaseViewModel.al1();
                if (abstractC2194381AnhAl1 != null) {
                    current2 = abstractC2194381AnhAl1.getCurrent();
                } else {
                    current2 = null;
                }
                if ((current2 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current2) != null) {
                    lunaOriginData = mDLunaDataSource.getLunaOriginData();
                } else {
                    lunaOriginData = null;
                }
                if (lunaOriginData instanceof TrackPlayable) {
                    trackPlayable = (TrackPlayable) lunaOriginData;
                } else {
                    trackPlayable = null;
                }
                MiniLunaLoggerUtil.LJIJJ(C2189291AfU.LIZ(mDPlayerBaseViewModel.b, DspType.MINI), C2192571Akm.LIZ(trackPlayable, null), null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        DiversionEntranceParam diversionEntranceParam;
        C2194581Ao1 c2194581Ao1LJIILL;
        C2194581Ao1 next;
        super.onResume();
        AbstractC2192671Akw abstractC2192671AkwNV = NV();
        boolean z = false;
        if (abstractC2192671AkwNV != null) {
            abstractC2192671AkwNV.o = false;
        }
        C2192741Al3 c2192741Al3 = this.v;
        C2194581Ao1 current = null;
        if (c2192741Al3 != null) {
            C2193351Am2 c2193351Am2LJJIFFI = c2192741Al3.LJJIFFI();
            AbstractC2194381Anh abstractC2194381AnhLJLLLL = LJLLLL();
            if (abstractC2194381AnhLJLLLL != null) {
                c2194581Ao1LJIILL = abstractC2194381AnhLJLLLL.LJIILL();
            } else {
                c2194581Ao1LJIILL = null;
            }
            C2192741Al3.LJJ(c2193351Am2LJJIFFI, c2194581Ao1LJIILL);
            C2192741Al3 c2192741Al32 = this.v;
            if (c2192741Al32 != null) {
                C2193351Am2 c2193351Am2LJJI = c2192741Al32.LJJI();
                AbstractC2194381Anh abstractC2194381AnhLJLLLL2 = LJLLLL();
                if (abstractC2194381AnhLJLLLL2 != null) {
                    next = abstractC2194381AnhLJLLLL2.getNext();
                } else {
                    next = null;
                }
                C2192741Al3.LJJ(c2193351Am2LJJI, next);
            }
        }
        PV();
        AbstractC2194381Anh abstractC2194381AnhLJLLLL3 = LJLLLL();
        if (abstractC2194381AnhLJLLLL3 != null) {
            abstractC2194381AnhLJLLLL3.LJIJ(this);
        }
        if (this.H) {
            this.H = false;
            AbstractC2194381Anh abstractC2194381AnhLJLLLL4 = LJLLLL();
            if (abstractC2194381AnhLJLLLL4 != null) {
                current = abstractC2194381AnhLJLLLL4.getCurrent();
            }
            if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null && C2193501AmH.LIZJ(lunaOriginData)) {
                PageContext pageContext = this.e;
                if (pageContext != null && (diversionEntranceParam = pageContext.e) != null && diversionEntranceParam.LIZ()) {
                    z = true;
                }
                IV(z);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final HashMap<String, String> xV() {
        String id;
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL = LJLLLL();
        C2194581Ao1 current = null;
        if (abstractC2194381AnhLJLLLL != null) {
            current = abstractC2194381AnhLJLLLL.getCurrent();
        }
        HashMap<String, String> map = new HashMap<>();
        String str = "";
        if (current == null || (id = current.getId()) == null) {
            id = "";
        }
        map.put("group_id", id);
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null) {
            if (lunaOriginData instanceof TrackPlayable) {
                str = "track";
            } else if (lunaOriginData instanceof VideoPlayable) {
                str = UGCMonitor.TYPE_VIDEO;
            }
        }
        map.put("group_type", str);
        return map;
    }

    public final void HV() {
        C2193351Am2 c2193351Am2LJJI;
        C2193351Am2 c2193351Am2LJJI2;
        C2193351Am2 c2193351Am2LJJIFFI;
        C2193351Am2 c2193351Am2LJJIFFI2;
        C2193351Am2 c2193351Am2LJJI3;
        C2193351Am2 c2193351Am2LJJI4;
        if (!C2192411AkW.LIZ()) {
            Lazy lazy = MusicKVUtils.LIZ;
            MusicKVUtils.LJI(Boolean.TRUE, "switch_song");
        }
        MDVerticalViewPager mDVerticalViewPager = this.q;
        if (mDVerticalViewPager != null) {
            mDVerticalViewPager.setAutoScroll(Boolean.FALSE);
        }
        C2194521Anv mCurDataSource = null;
        if (this.x) {
            this.x = false;
            C2192741Al3 c2192741Al3 = this.v;
            if (c2192741Al3 != null && (c2193351Am2LJJI4 = c2192741Al3.LJJI()) != null) {
                mCurDataSource = c2193351Am2LJJI4.getMCurDataSource();
            }
            TV(mCurDataSource);
            AbstractC2194381Anh abstractC2194381AnhLJLLLL = LJLLLL();
            if (abstractC2194381AnhLJLLLL != null) {
                abstractC2194381AnhLJLLLL.LJJII(new C18RH("FROM_FINISH_TO_NEXT"));
            }
            C2192741Al3 c2192741Al32 = this.v;
            if (c2192741Al32 != null && (c2193351Am2LJJI3 = c2192741Al32.LJJI()) != null) {
                c2193351Am2LJJI3.f4590m.requestFocus();
                AbstractC2193471AmE abstractC2193471AmE = c2193351Am2LJJI3.c;
                if (abstractC2193471AmE != null) {
                    abstractC2193471AmE.LJIL();
                    return;
                }
                return;
            }
            return;
        }
        int i = this.A;
        if (i != 1) {
            if (i == 0) {
                C2192741Al3 c2192741Al33 = this.v;
                if (c2192741Al33 != null && (c2193351Am2LJJIFFI2 = c2192741Al33.LJJIFFI()) != null) {
                    mCurDataSource = c2193351Am2LJJIFFI2.getMCurDataSource();
                }
                TV(mCurDataSource);
                AbstractC2194381Anh abstractC2194381AnhLJLLLL2 = LJLLLL();
                if (abstractC2194381AnhLJLLLL2 != null) {
                    C18RH c18rh = new C18RH("FROM_SLIDE_PREV");
                    InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = abstractC2194381AnhLJLLLL2.LJIILLIIL();
                    if (interfaceC2194801AoNLJIILLIIL != null) {
                        interfaceC2194801AoNLJIILLIIL.LJJII(c18rh);
                    }
                }
                C2192741Al3 c2192741Al34 = this.v;
                if (c2192741Al34 != null && (c2193351Am2LJJIFFI = c2192741Al34.LJJIFFI()) != null) {
                    c2193351Am2LJJIFFI.f4590m.requestFocus();
                    AbstractC2193471AmE abstractC2193471AmE2 = c2193351Am2LJJIFFI.c;
                    if (abstractC2193471AmE2 != null) {
                        abstractC2193471AmE2.LJIL();
                        return;
                    }
                    return;
                }
                return;
            }
            C2192741Al3 c2192741Al35 = this.v;
            if (c2192741Al35 != null && (c2193351Am2LJJI2 = c2192741Al35.LJJI()) != null) {
                mCurDataSource = c2193351Am2LJJI2.getMCurDataSource();
            }
            TV(mCurDataSource);
            AbstractC2194381Anh abstractC2194381AnhLJLLLL3 = LJLLLL();
            if (abstractC2194381AnhLJLLLL3 != null) {
                abstractC2194381AnhLJLLLL3.LJJII(new C18RH("FROM_SLIDE_NEXT"));
            }
            C2192741Al3 c2192741Al36 = this.v;
            if (c2192741Al36 == null || (c2193351Am2LJJI = c2192741Al36.LJJI()) == null) {
                return;
            }
            c2193351Am2LJJI.f4590m.requestFocus();
            AbstractC2193471AmE abstractC2193471AmE3 = c2193351Am2LJJI.c;
            if (abstractC2193471AmE3 == null) {
                return;
            }
            abstractC2193471AmE3.LJIL();
            return;
        }
        C2192741Al3 c2192741Al37 = this.v;
        if (c2192741Al37 != null) {
            C2193351Am2 c2193351Am2 = c2192741Al37.b[1];
            Intrinsics.checkNotNull(c2193351Am2);
            if (c2193351Am2 != null) {
                mCurDataSource = c2193351Am2.getMCurDataSource();
            }
        }
        TV(mCurDataSource);
        MDVerticalViewPager mDVerticalViewPager2 = this.q;
        if (mDVerticalViewPager2 == null) {
            return;
        }
        mDVerticalViewPager2.f9642J = (int) (mDVerticalViewPager2.getResources().getDisplayMetrics().density * 25.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x013f  */
    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void observeLiveData() {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment.observeLiveData():void");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    public Object uO(CollectStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return Unit.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    @Deprecated(message = "deprecated in super class")
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z && isAdded()) {
            PV();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLongLyricFragmentStatusChange(C405820Fov event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            MDVerticalViewPager mDVerticalViewPager = this.q;
            if (mDVerticalViewPager != null) {
                mDVerticalViewPager.setImportantForAccessibility(4);
                return;
            }
            return;
        }
        MDVerticalViewPager mDVerticalViewPager2 = this.q;
        if (mDVerticalViewPager2 == null) {
            return;
        }
        mDVerticalViewPager2.setImportantForAccessibility(0);
    }

    public final void GV(CompleteMethod completeMethod) {
        Intrinsics.checkNotNullParameter(completeMethod, "completeMethod");
        ViewTooltip viewTooltip = this.z;
        if (viewTooltip != null && viewTooltip.LIZJ.getMIsShowing()) {
            C2192441AkZ.LIZIZ(KV(), DspTutorialType.COLLECT_SONG, completeMethod);
        }
        ViewTooltip viewTooltip2 = this.z;
        if (viewTooltip2 != null) {
            C1077350e26 c1077350e26 = viewTooltip2.LIZJ;
            c1077350e26.getClass();
            c1077350e26.E1(ViewTooltip.HideReason.USER_CLOSE);
        }
        this.z = null;
        Handler mainHandler = (Handler) this.w.getValue();
        Intrinsics.checkNotNullParameter(mainHandler, "mainHandler");
        QmiHandler.removeCallbacksAndMessages2(mainHandler, null);
    }

    @Override // X.InterfaceC2193541AmL
    public final void Ge(boolean z) {
        C2192741Al3 c2192741Al3;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (z && (c2192741Al3 = this.v) != null) {
            for (C2193351Am2 c2193351Am2 : c2192741Al3.b) {
                SeekContainerView seekContainerView = c2193351Am2.j;
                if (seekContainerView != null) {
                    ViewGroup.LayoutParams layoutParams = seekContainerView.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        i = marginLayoutParams.bottomMargin;
                    } else {
                        i = 0;
                    }
                    LayoutParamExtensionsKt.setLayoutMarginBottom(seekContainerView, i + ((int) UIUtils.dip2Px(seekContainerView.getContext(), 20.0f)));
                    seekContainerView.invalidate();
                }
            }
        }
    }

    public final void TV(C2194521Anv c2194521Anv) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (c2194521Anv instanceof C2194001An5) {
            ViewGroup viewGroup3 = this.r;
            if (viewGroup3 != null && viewGroup3.getVisibility() == 0 && (viewGroup2 = this.r) != null) {
                viewGroup2.setVisibility(4);
                return;
            }
            return;
        }
        ViewGroup viewGroup4 = this.r;
        if (viewGroup4 == null || viewGroup4.getVisibility() != 4 || (viewGroup = this.r) == null) {
            return;
        }
        viewGroup.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        C2188411Ae4 c2188411Ae4 = DspScene.Companion;
        Bundle arguments = getArguments();
        if (arguments != null) {
            numValueOf = Integer.valueOf(arguments.getInt("EXTRA_KEY_SCENE"));
        } else {
            numValueOf = null;
        }
        c2188411Ae4.getClass();
        this.o = C2188411Ae4.LIZ(numValueOf);
        this.v = new C2192741Al3(context, this);
        try {
            C1887190z6I c1887190z6I = C1887190z6I.LIZ;
            synchronized (c1887190z6I) {
                if (!C1887190z6I.LIZIZ) {
                    FrescoMonitor.LIZ(c1887190z6I);
                    C1887190z6I.LIZIZ = true;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.pla9.ba.mdl", "oatt", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("DspImageMonitor registration failed");
        }
        try {
            if (ImagePipelineFactory.hasBeenInitialized()) {
                Fresco.getImagePipeline().clearMemoryCaches();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min4.pla9.ba.mdl", "oatt", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        AbstractC2192671Akw abstractC2192671AkwNV = NV();
        if (abstractC2192671AkwNV != null) {
            PageContext pageContext = this.e;
            if (pageContext == null) {
                pageContext = this.p;
            }
            abstractC2192671AkwNV.b = pageContext;
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        MDLunaSubPlayerViewModel mDLunaSubPlayerViewModel;
        super.onCreate(bundle);
        AbstractC2192671Akw abstractC2192671AkwNV = NV();
        if ((abstractC2192671AkwNV instanceof MDLunaSubPlayerViewModel) && (mDLunaSubPlayerViewModel = (MDLunaSubPlayerViewModel) abstractC2192671AkwNV) != null) {
            mDLunaSubPlayerViewModel.G = MV();
        }
        AbstractC2192671Akw abstractC2192671AkwNV2 = NV();
        if (abstractC2192671AkwNV2 != null) {
            abstractC2192671AkwNV2.cl1(this.o, this.d);
        }
        AbstractC2192671Akw abstractC2192671AkwNV3 = NV();
        if ((abstractC2192671AkwNV3 instanceof AbstractC2192671Akw) && abstractC2192671AkwNV3 != null) {
            abstractC2192671AkwNV3.z = new ALambdaS923S0100000_39(this, 480);
        }
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJ();
        C1048150dH0.LIZ.LIZJ(this, new AObjectS182S0100000_46(this, 172));
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        AbstractC2192671Akw abstractC2192671Akw;
        boolean z;
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        DiversionEntranceParam diversionEntranceParam;
        AbstractC2192671Akw abstractC2192671Akw2;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        C1363370lTQ c1363370lTQ = this.f;
        boolean z2 = c1363370lTQ instanceof AbstractC2192671Akw;
        C2194581Ao1 current = null;
        if (z2) {
            abstractC2192671Akw = (AbstractC2192671Akw) c1363370lTQ;
        } else {
            abstractC2192671Akw = null;
        }
        boolean z3 = true;
        if (abstractC2192671Akw != null && abstractC2192671Akw.C) {
            z = true;
        } else {
            z = false;
        }
        if (currentState == PlaybackState.PLAYBACK_STATE_START) {
            if (z2 && (abstractC2192671Akw2 = (AbstractC2192671Akw) c1363370lTQ) != null) {
                abstractC2192671Akw2.C = false;
            }
            AbstractC2194381Anh abstractC2194381AnhLJLLLL = LJLLLL();
            if (abstractC2194381AnhLJLLLL != null) {
                current = abstractC2194381AnhLJLLLL.getCurrent();
            }
            if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null && C2193501AmH.LIZJ(lunaOriginData) && !z) {
                PageContext pageContext = this.e;
                if (pageContext == null || (diversionEntranceParam = pageContext.e) == null || !diversionEntranceParam.LIZ()) {
                    z3 = false;
                }
                IV(z3);
            }
            RV();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSongListLoadMore(C1043940dAD event) {
        int iHashCode;
        int iHashCode2;
        AbstractC2192671Akw abstractC2192671AkwNV;
        Intrinsics.checkNotNullParameter(event, "event");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        if (iHashCode == event.LIZJ && event.LIZ == 1 && (abstractC2192671AkwNV = NV()) != null) {
            abstractC2192671AkwNV.r = true;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            iHashCode2 = activity2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        if (iHashCode2 == event.LIZJ && event.LIZ == 0) {
            AbstractC2192671Akw abstractC2192671AkwNV2 = NV();
            if (abstractC2192671AkwNV2 != null) {
                abstractC2192671AkwNV2.r = false;
            }
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity3, -1);
            }
        }
    }

    public void IV(boolean z) {
        AbstractC2192671Akw abstractC2192671Akw;
        C2194581Ao1 current;
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        C2194581Ao1 current2;
        IPlayable lunaOriginData2;
        MDLunaDataSource mDLunaDataSource2;
        C1363370lTQ c1363370lTQ = this.f;
        MiniLunaPlayParams miniLunaPlayParamsLJIIJJI = null;
        if (c1363370lTQ instanceof AbstractC2192671Akw) {
            abstractC2192671Akw = (AbstractC2192671Akw) c1363370lTQ;
        } else {
            abstractC2192671Akw = null;
        }
        if ((abstractC2192671Akw != null && !abstractC2192671Akw.A && abstractC2192671Akw.B) || !LunaCommercializationAB.LIZ()) {
            return;
        }
        AbstractC2194381Anh abstractC2194381AnhLJLLLL = LJLLLL();
        if (abstractC2194381AnhLJLLLL != null) {
            current = abstractC2194381AnhLJLLLL.getCurrent();
        } else {
            current = null;
        }
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null && C2193501AmH.LIZJ(lunaOriginData)) {
            AbstractC2194381Anh abstractC2194381AnhLJLLLL2 = LJLLLL();
            if (abstractC2194381AnhLJLLLL2 != null) {
                current2 = abstractC2194381AnhLJLLLL2.getCurrent();
            } else {
                current2 = null;
            }
            if ((current2 instanceof MDLunaDataSource) && (mDLunaDataSource2 = (MDLunaDataSource) current2) != null) {
                lunaOriginData2 = mDLunaDataSource2.getLunaOriginData();
            } else {
                lunaOriginData2 = null;
            }
            if (z) {
                ILunaPayService iLunaPayService = (ILunaPayService) ServiceManagerExt.getOrNull(ILunaPayService.class);
                if (iLunaPayService != null) {
                    AbstractC2194381Anh abstractC2194381AnhLJLLLL3 = LJLLLL();
                    if (abstractC2194381AnhLJLLLL3 != null) {
                        miniLunaPlayParamsLJIIJJI = abstractC2194381AnhLJLLLL3.LJIIJJI();
                    }
                    iLunaPayService.LIZ(this, C2194531Anw.LJIILLIIL(lunaOriginData2, miniLunaPlayParamsLJIIJJI));
                    return;
                }
                return;
            }
            ILunaPayService iLunaPayService2 = (ILunaPayService) ServiceManagerExt.getOrNull(ILunaPayService.class);
            if (iLunaPayService2 == null) {
                return;
            }
            AbstractC2194381Anh abstractC2194381AnhLJLLLL4 = LJLLLL();
            if (abstractC2194381AnhLJLLLL4 != null) {
                miniLunaPlayParamsLJIIJJI = abstractC2194381AnhLJLLLL4.LJIIJJI();
            }
            iLunaPayService2.LIZIZ(this, C2194531Anw.LJIILLIIL(lunaOriginData2, miniLunaPlayParamsLJIIJJI));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public void initView(final View view) {
        PageContext pageContext;
        DiversionEntranceParam diversionEntranceParam;
        String str;
        String method;
        DiversionEntranceParam diversionEntranceParam2;
        C2194581Ao1 current;
        IPlayable lunaOriginData;
        boolean z;
        TrackPlayable trackPlayable;
        Track track;
        MDLunaDataSource mDLunaDataSource;
        EnterMiniMethod enterMiniMethod;
        Intrinsics.checkNotNullParameter(view, "view");
        this.f11281t = (MDBottomCtrlView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.th1);
        this.u = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d6k);
        MDBottomCtrlView mDBottomCtrlView = this.f11281t;
        if (mDBottomCtrlView != null) {
            mDBottomCtrlView.setPlayPage(this);
        }
        MDBottomCtrlView mDBottomCtrlView2 = this.f11281t;
        if (mDBottomCtrlView2 != null) {
            mDBottomCtrlView2.setPlaylistListener(new ACListenerS57S0100000_20(this, 132));
        }
        MDBottomCtrlView mDBottomCtrlView3 = this.f11281t;
        if (mDBottomCtrlView3 != null) {
            mDBottomCtrlView3.setEnablePlayModeSwitch(JV());
        }
        MDVerticalViewPager mDVerticalViewPager = (MDVerticalViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._39m_res_0x7f0ac3f9);
        this.q = mDVerticalViewPager;
        if (mDVerticalViewPager != null) {
            mDVerticalViewPager.setAdapter(this.v);
        }
        final MDVerticalViewPager mDVerticalViewPager2 = this.q;
        if (mDVerticalViewPager2 != null) {
            mDVerticalViewPager2.setBackground(null);
            mDVerticalViewPager2.setOnPageChangeListener(this.f11280J);
            mDVerticalViewPager2.LJIJI(1, false);
            MDFilterScrollVerticalVPager mDFilterScrollVerticalVPager = (MDFilterScrollVerticalVPager) mDVerticalViewPager2;
            mDFilterScrollVerticalVPager.setFilterScrollInterceptor(this.I);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(mDFilterScrollVerticalVPager.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1Akh
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    MDLunaMainPlayerViewModel mDLunaMainPlayerViewModel;
                    if (C2191341Ain.LIZJ != 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(mDVerticalViewPager2.getViewTreeObserver(), this);
                    }
                    C1363370lTQ c1363370lTQ = this.f;
                    if ((c1363370lTQ instanceof MDLunaMainPlayerViewModel) && (mDLunaMainPlayerViewModel = (MDLunaMainPlayerViewModel) c1363370lTQ) != null) {
                        MusicLoggerUtil.LJJIIJZLJL(mDLunaMainPlayerViewModel.E);
                    }
                }
            });
        }
        Lazy<VipRefresher> lazy = VipRefresher.f;
        C2191661AjJ.LIZ().getClass();
        boolean miniLunaDiversionRoadOpt = MusicABTest.createIMusicABTestbyMonsterPlugin(false).getMiniLunaDiversionRoadOpt();
        this.r = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p_e_res_0x7f0a6c42);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p_f_res_0x7f0a6c43);
        ViewGroup viewGroup = this.r;
        if (viewGroup != null && (pageContext = this.e) != null && (diversionEntranceParam = pageContext.e) != null && diversionEntranceParam.c && !DisableMiniDiversion.LIZIZ()) {
            if (miniLunaDiversionRoadOpt) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.pl0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    LayoutParamExtensionsKt.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 54, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                LayoutParamExtensionsKt.setLayoutMarginBottom(viewGroup, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                LayoutParamExtensionsKt.LIZLLL(viewGroup, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 54, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                LayoutParamExtensionsKt.setLayoutMarginBottom(viewGroup, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            ViewGroup viewGroup2 = this.r;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            String string = DirectToLunaType.BUTTON.toString();
            MiniLunaEnterData miniLunaEnterData = C2189291AfU.LIZ(this.e, DspType.MINI).LIZ;
            if (miniLunaEnterData != null) {
                str = miniLunaEnterData.a;
            } else {
                str = null;
            }
            MiniLunaEnterData miniLunaEnterData2 = C2189291AfU.LIZ(this.e, DspType.MINI).LIZ;
            if (miniLunaEnterData2 != null && (enterMiniMethod = miniLunaEnterData2.b) != null) {
                method = enterMiniMethod.getMethod();
            } else {
                method = null;
            }
            C2196321Aqp c2196321Aqp = new C2196321Aqp(str, method, "mini", null, null, null, null, null, string, null, null, null, 7928);
            MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(this.e, DspType.MINI);
            HashMap map = new HashMap();
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            MiniLunaLoggerUtil.LIZ(eventMapBuilder, miniLunaCommonParamsLIZ);
            map.putAll(eventMapBuilder.builder());
            C2196311Aqo c2196311Aqo = new C2196311Aqo(c2196321Aqp, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, map, 1022);
            View view2 = this.s;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment$initDiversionView$1$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ViewEventTracker.onViewClick(view3);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view3);
                        } else {
                            OperateMonitor.onClick(view3, MDLunaBasePlayerFragment$initDiversionView$1$2.class.getName());
                            LIZ(this, view3);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public static void LIZ(com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment$initDiversionView$1$2 r9, android.view.View r10) {
                        /*
                            Method dump skipped, instructions count: 236
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment$initDiversionView$1$2.LIZ(com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment$initDiversionView$1$2, android.view.View):void");
                    }
                });
            }
            LunaDownloadUtils.LJII().LIZIZ = Integer.valueOf(GuideUseLunaUtils.LJIL(false) ? 1 : 0);
            ProgressLayout progressLayout = (ProgressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i15);
            LunaComplianceView lunaComplianceView = (LunaComplianceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.evs);
            LunaDownloadButton lunaDownloadButton = (LunaDownloadButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.pl2);
            this.D = lunaDownloadButton;
            C564520LyJ.LIZ(lunaDownloadButton);
            getContext();
            if (progressLayout != null) {
                progressLayout.setLifecycleOwner(this);
            }
            LunaDownloadButton lunaDownloadButton2 = this.D;
            if (lunaDownloadButton2 != null) {
                lunaDownloadButton2.setLifecycleOwner(this);
            }
            if (lunaComplianceView != null) {
                lunaComplianceView.setLifecycleOwner(this);
            }
            ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i12);
            LunaDownloadButton lunaDownloadButton3 = this.D;
            if (lunaDownloadButton3 != null) {
                lunaDownloadButton3.LIZIZ(viewGroup3, new ALambdaS930S0100000_46(this, 552));
            }
            LunaDownloadButton lunaDownloadButton4 = this.D;
            if (lunaDownloadButton4 != null) {
                lunaDownloadButton4.setLogParams(c2196311Aqo);
            }
            LunaDownloadButton lunaDownloadButton5 = this.D;
            if (lunaDownloadButton5 != null) {
                ILunaDownloadButton.GuideSceneStyle guideSceneStyle = ILunaDownloadButton.GuideSceneStyle.MINI_BOTTOM_BAR;
                PageContext pageContext2 = this.e;
                if (pageContext2 != null) {
                    diversionEntranceParam2 = pageContext2.e;
                } else {
                    diversionEntranceParam2 = null;
                }
                DiversionBottomBarAction diversionBottomBarAction = DiversionBottomBarAction.Init;
                AbstractC2194381Anh abstractC2194381AnhLJLLLL = LJLLLL();
                if (abstractC2194381AnhLJLLLL != null) {
                    current = abstractC2194381AnhLJLLLL.getCurrent();
                } else {
                    current = null;
                }
                if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
                    lunaOriginData = mDLunaDataSource.getLunaOriginData();
                } else {
                    lunaOriginData = null;
                }
                if ((lunaOriginData instanceof TrackPlayable) && (trackPlayable = (TrackPlayable) lunaOriginData) != null && (track = trackPlayable.getTrack()) != null && track.getOnlyVipPlayable()) {
                    z = true;
                } else {
                    z = false;
                }
                lunaDownloadButton5.LJII(guideSceneStyle, DiversionEntranceUtils.LIZ(diversionEntranceParam2, diversionBottomBarAction, true, z), null, null);
            }
            if (GuideUseLunaUtils.LJIL(false)) {
                LunaDownloadButton lunaDownloadButton6 = this.D;
                if (lunaDownloadButton6 != null) {
                    lunaDownloadButton6.LJ(ILunaDownloadButton.DownloadState.GUIDE_TO_LUNA, null);
                }
                View view3 = this.s;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                if (lunaComplianceView != null) {
                    lunaComplianceView.setVisibility(8);
                }
            } else {
                String str2 = C12P2.LIZ;
                if (C12P2.LIZLLL() != null) {
                    LunaDownloadButton lunaDownloadButton7 = this.D;
                    if (lunaDownloadButton7 != null) {
                        lunaDownloadButton7.LJ(ILunaDownloadButton.DownloadState.RESUME_AND_NEW_DIALOG, null);
                    }
                    View view4 = this.s;
                    if (view4 != null) {
                        view4.setVisibility(8);
                    }
                } else {
                    LunaDownloadButton lunaDownloadButton8 = this.D;
                    if (lunaDownloadButton8 != null) {
                        lunaDownloadButton8.LJ(ILunaDownloadButton.DownloadState.READY, null);
                    }
                }
                LunaDownloadButton lunaDownloadButton9 = this.D;
                if (lunaDownloadButton9 != null && lunaComplianceView != null) {
                    lunaComplianceView.LIZIZ(lunaDownloadButton9, C2199171AvQ.LIZ(GuideUseLunaScene.MINI_LUNA_PLAYER_DIVERSION_BOTTOM_BAR), AFLambdaS405S0000000_46.get$arr$(119));
                }
            }
            LunaDownloadButton lunaDownloadButton10 = this.D;
            if (lunaDownloadButton10 != null) {
                lunaDownloadButton10.setGuideZlinkParams(C12XE.LIZLLL(C2199171AvQ.LIZ(GuideUseLunaScene.MINI_LUNA_PLAYER_DIVERSION_BOTTOM_BAR)));
            }
            LunaDownloadButton lunaDownloadButton11 = this.D;
            if (lunaDownloadButton11 != null) {
                lunaDownloadButton11.setLunaGuideExecutor(this.F);
            }
            LunaDownloadButton lunaDownloadButton12 = this.D;
            if (lunaDownloadButton12 != null) {
                lunaDownloadButton12.setLunaGuideAction(new ALambdaS877S0100000_46(this, 850));
            }
            if (progressLayout != null) {
                progressLayout.setupGuideSceneStyle(ILunaDownloadButton.GuideSceneStyle.MINI_BOTTOM_BAR);
                progressLayout.LIZLLL();
                progressLayout.LJFF(this.D);
                progressLayout.setShowProgressInBg(false);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MDLunaBasePlayerFragment(Page page, int i) {
        if ((i & 2) != 0) {
            Page.Companion.getClass();
            page = Page.Null;
        }
        this((InterfaceC2193831Amo) null, page);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EventBusWrapper.register(this);
        LunaComplianceView lunaComplianceView = (LunaComplianceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.evs);
        if (lunaComplianceView != null) {
            lunaComplianceView.setIPlayPage(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.1Al4] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0e4J] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1Akx] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1Al1] */
    public MDLunaBasePlayerFragment(InterfaceC2193831Amo interfaceC2193831Amo, Page page) {
        super(page);
        Intrinsics.checkNotNullParameter(page, "page");
        this.n = interfaceC2193831Amo;
        this.o = DspScene.FULL_SONG;
        this.p = new PageContext(new MDPageKey(""), "");
        this.w = LazyKt__LazyJVMKt.lazy((MDLunaBasePlayerFragment$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "MDLunaBasePlayerFragment$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.A = 1;
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 848));
        this.F = new InterfaceC19814112Xo() { // from class: X.1Akx
            @Override // X.InterfaceC19814112Xo
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC19814112Xo
            public final void LIZJ() {
                AbstractC2192671Akw abstractC2192671Akw;
                C1363370lTQ c1363370lTQ = this.LIZ.f;
                if ((c1363370lTQ instanceof AbstractC2192671Akw) && (abstractC2192671Akw = (AbstractC2192671Akw) c1363370lTQ) != null) {
                    abstractC2192671Akw.il1(DirectToLunaClickArea.CONFIRM, "0");
                }
            }

            @Override // X.InterfaceC19814112Xo
            public final void LJ() {
                String sceneName;
                GuideUseLunaScene guideUseLunaScene;
                AbstractC2192671Akw abstractC2192671Akw;
                MiniLunaSceneName miniLunaSceneName = C2189291AfU.LIZ(this.LIZ.e, DspType.MINI).LIZIZ;
                if (miniLunaSceneName == null || (sceneName = miniLunaSceneName.getSceneName()) == null) {
                    sceneName = "";
                }
                if (Intrinsics.areEqual(sceneName, ShowFeedDiversionBottomBarScene.EXCITATION.getValue())) {
                    if (C12YL.LIZIZ) {
                        guideUseLunaScene = GuideUseLunaScene.DY_LITE_EXCITATION_TASK;
                    } else {
                        guideUseLunaScene = GuideUseLunaScene.DY_LITE_EXCITATION_WITHOUT_COIN_TASK;
                    }
                } else {
                    guideUseLunaScene = GuideUseLunaScene.MINI_LUNA_PLAYER_DIVERSION_BOTTOM_BAR;
                }
                C1363370lTQ c1363370lTQ = this.LIZ.f;
                if ((c1363370lTQ instanceof AbstractC2192671Akw) && (abstractC2192671Akw = (AbstractC2192671Akw) c1363370lTQ) != null) {
                    abstractC2192671Akw.hl1(guideUseLunaScene, true);
                }
            }

            @Override // X.InterfaceC19814112Xo
            public final void LIZ(Function0<Unit> function0) {
                AbstractC2192671Akw abstractC2192671Akw;
                C1363370lTQ c1363370lTQ = this.LIZ.f;
                if ((c1363370lTQ instanceof AbstractC2192671Akw) && (abstractC2192671Akw = (AbstractC2192671Akw) c1363370lTQ) != null) {
                    abstractC2192671Akw.il1(DirectToLunaClickArea.INSTALL, "0");
                }
            }

            @Override // X.InterfaceC19814112Xo
            public final void LIZIZ(ILunaDownloadButton.DownloadState curState) {
                C1363370lTQ c1363370lTQ;
                boolean z;
                AbstractC2192671Akw abstractC2192671Akw;
                Intrinsics.checkNotNullParameter(curState, "curState");
                if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).getMiniLunaDiversionRoadOpt() && ((z = (c1363370lTQ = this.LIZ.f) instanceof AbstractC2192671Akw))) {
                    AbstractC2192671Akw abstractC2192671Akw2 = (AbstractC2192671Akw) c1363370lTQ;
                    if ((abstractC2192671Akw2 == null || abstractC2192671Akw2.y == null) && z && (abstractC2192671Akw = (AbstractC2192671Akw) c1363370lTQ) != null) {
                        abstractC2192671Akw.kl1();
                    }
                }
            }

            @Override // X.InterfaceC19814112Xo
            public final void LJFF(Function0 function0, boolean z) {
                AbstractC2192671Akw abstractC2192671Akw;
                AbstractC2192671Akw abstractC2192671Akw2;
                if (z) {
                    LunaDownloadUtils.LJII().LIZJ = "bottom_guide_bar";
                    if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).getMiniLunaDiversionRoadOpt()) {
                        C1363370lTQ c1363370lTQ = this.LIZ.f;
                        if ((c1363370lTQ instanceof AbstractC2192671Akw) && (abstractC2192671Akw2 = (AbstractC2192671Akw) c1363370lTQ) != null) {
                            abstractC2192671Akw2.il1(DirectToLunaClickArea.DOWNLOAD, "0");
                        }
                    }
                } else {
                    C1363370lTQ c1363370lTQ2 = this.LIZ.f;
                    if ((c1363370lTQ2 instanceof AbstractC2192671Akw) && (abstractC2192671Akw = (AbstractC2192671Akw) c1363370lTQ2) != null) {
                        abstractC2192671Akw.il1(DirectToLunaClickArea.DOWNLOAD, "0");
                    }
                }
                function0.invoke();
            }
        };
        this.G = true;
        this.H = true;
        this.I = new InterfaceC2199871AwY() { // from class: X.1Al1
            @Override // X.InterfaceC2199871AwY
            public final void LIZJ() {
            }

            @Override // X.InterfaceC2199871AwY
            public final boolean LIZ() {
                AbstractC2194381Anh abstractC2194381AnhLJLLLL = this.LIZ.LJLLLL();
                if (abstractC2194381AnhLJLLLL != null) {
                    return AbstractC2194381Anh.LJ(abstractC2194381AnhLJLLLL);
                }
                return false;
            }

            @Override // X.InterfaceC2199871AwY
            public final boolean LIZLLL() {
                AbstractC2194381Anh abstractC2194381AnhLJLLLL = this.LIZ.LJLLLL();
                if (abstractC2194381AnhLJLLLL != null) {
                    return abstractC2194381AnhLJLLLL.LJI(-1);
                }
                return false;
            }

            @Override // X.InterfaceC2199871AwY
            public final void LIZIZ() throws Resources.NotFoundException {
                C2194581Ao1 current;
                DspPlaylist dspPlaylistLJIILIIL;
                DspDataLoader dspDataLoaderLJI;
                DspPlaylist dspPlaylistLJIILIIL2;
                DspDataLoader dspDataLoaderLJI2;
                MDLunaBasePlayerFragment mDLunaBasePlayerFragment = this.LIZ;
                mDLunaBasePlayerFragment.getClass();
                try {
                    String string = null;
                    if (!NetworkUtils.isNetworkAvailable(mDLunaBasePlayerFragment.getContext())) {
                        Toast toast = DuxToast.lastShownToast.get();
                        if (toast != null) {
                            toast.cancel();
                        }
                        Context context = mDLunaBasePlayerFragment.getContext();
                        if (context != null) {
                            Resources resources = context.getResources();
                            if (resources != null) {
                                string = resources.getString(R.string.__res_0x7f115738);
                            }
                            DuxToast.showText(context, string);
                            return;
                        }
                        return;
                    }
                    AbstractC2194381Anh abstractC2194381AnhLJLLLL = mDLunaBasePlayerFragment.LJLLLL();
                    if (abstractC2194381AnhLJLLLL != null && (dspPlaylistLJIILIIL2 = abstractC2194381AnhLJLLLL.LJIILIIL()) != null && (dspDataLoaderLJI2 = dspPlaylistLJIILIIL2.LJI()) != null && dspDataLoaderLJI2.LIZJ) {
                        return;
                    }
                    AbstractC2194381Anh abstractC2194381AnhLJLLLL2 = mDLunaBasePlayerFragment.LJLLLL();
                    if (abstractC2194381AnhLJLLLL2 != null && (dspPlaylistLJIILIIL = abstractC2194381AnhLJLLLL2.LJIILIIL()) != null && (dspDataLoaderLJI = dspPlaylistLJIILIIL.LJI()) != null && dspDataLoaderLJI.LIZLLL) {
                        return;
                    }
                    AbstractC2194381Anh abstractC2194381AnhLJLLLL3 = mDLunaBasePlayerFragment.LJLLLL();
                    if (abstractC2194381AnhLJLLLL3 != null) {
                        current = abstractC2194381AnhLJLLLL3.getCurrent();
                    } else {
                        current = null;
                    }
                    if (!(current instanceof C2194001An5)) {
                        Toast toast2 = DuxToast.lastShownToast.get();
                        if (toast2 != null) {
                            toast2.cancel();
                        }
                        Context context2 = mDLunaBasePlayerFragment.getContext();
                        if (context2 != null) {
                            Resources resources2 = context2.getResources();
                            if (resources2 != null) {
                                string = resources2.getString(R.string.__res_0x7f11573c);
                            }
                            DuxToast.showText(context2, string);
                        }
                    }
                } catch (Resources.NotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.pla9.ba.mdl", "hlimplnexwhscr1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere("Resource not found");
                }
            }
        };
        this.f11280J = new ViewPager.OnPageChangeListener() { // from class: X.1Al4
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                AbstractC2192671Akw abstractC2192671AkwNV;
                MDLunaBasePlayerFragment mDLunaBasePlayerFragment = this.a;
                mDLunaBasePlayerFragment.A = i;
                if (mDLunaBasePlayerFragment.B != 0 && (abstractC2192671AkwNV = mDLunaBasePlayerFragment.NV()) != null) {
                    abstractC2192671AkwNV.q = true;
                }
                MDLunaBasePlayerFragment mDLunaBasePlayerFragment2 = this.a;
                if (mDLunaBasePlayerFragment2.B == 0 && mDLunaBasePlayerFragment2.A != 1) {
                    mDLunaBasePlayerFragment2.HV();
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                MDLunaBasePlayerFragment mDLunaBasePlayerFragment = this.a;
                mDLunaBasePlayerFragment.B = i;
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        return;
                    }
                    if (mDLunaBasePlayerFragment.C == null) {
                        mDLunaBasePlayerFragment.C = new C1288590jWo("dsp_scroll");
                    }
                    C1288590jWo c1288590jWo = this.a.C;
                    if (c1288590jWo == null) {
                        return;
                    }
                    c1288590jWo.LIZ();
                    return;
                }
                AbstractC2192671Akw abstractC2192671AkwNV = mDLunaBasePlayerFragment.NV();
                if (abstractC2192671AkwNV != null) {
                    abstractC2192671AkwNV.q = false;
                }
                this.a.HV();
                C1288590jWo c1288590jWo2 = this.a.C;
                if (c1288590jWo2 == null) {
                    return;
                }
                c1288590jWo2.LIZIZ();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                C2194521Anv mCurDataSource;
                ViewGroup viewGroup;
                C2193351Am2 c2193351Am2LJJI;
                ViewGroup viewGroup2 = this.a.r;
                if (viewGroup2 != null && viewGroup2.getVisibility() == 0 && i == 1 && 0.1f <= f && f <= 0.2f) {
                    C2192741Al3 c2192741Al3 = this.a.v;
                    if (c2192741Al3 != null && (c2193351Am2LJJI = c2192741Al3.LJJI()) != null) {
                        mCurDataSource = c2193351Am2LJJI.getMCurDataSource();
                    } else {
                        mCurDataSource = null;
                    }
                    if ((mCurDataSource instanceof C2194001An5) && (viewGroup = this.a.r) != null) {
                        viewGroup.setVisibility(4);
                    }
                }
            }
        };
        this.K = new InterfaceC1077380e29() { // from class: X.0e4J
            @Override // X.InterfaceC1077380e29
            public final void LIZ(C1077350e26 view, ViewTooltip.HideReason hideReason) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(hideReason, "hideReason");
                int i = C1078690e4G.LIZ[hideReason.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        C2192441AkZ.LIZIZ(this.LIZ.KV(), DspTutorialType.COLLECT_SONG, CompleteMethod.CLICK_PAGE);
                        return;
                    }
                    return;
                }
                C2192441AkZ.LIZIZ(this.LIZ.KV(), DspTutorialType.COLLECT_SONG, CompleteMethod.AUTO_COMPLETE);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.miniluna.vip.ILunaVipPopupTrigger
    public final void ho(ILunaVipPopupTrigger.Type type, String str, String str2, Map<String, String> map) {
        String strLIZLLL;
        C2194581Ao1 current;
        MDLunaDataSource mDLunaDataSource;
        String playableId;
        C2194581Ao1 current2;
        String str3;
        MDLunaDataSource mDLunaDataSource2;
        IPlayable lunaOriginData;
        IPlayable lunaOriginData2;
        C2192741Al3 c2192741Al3;
        Intrinsics.checkNotNullParameter(type, "type");
        HunterConfig hunterConfig = null;
        Boolean bool = (Boolean) C2192401AkV.LIZ(new ALambdaS877S0100000_46(this, 852), null);
        if (bool != null && bool.booleanValue()) {
            return;
        }
        int i = C19873812ib.LIZIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (getUserVisibleHint() && (c2192741Al3 = this.v) != null) {
                    C2193351Am2 c2193351Am2 = c2192741Al3.b[1];
                    Intrinsics.checkNotNull(c2193351Am2);
                    if (c2193351Am2 != null) {
                        c2193351Am2.LIZLLL();
                        return;
                    }
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!getUserVisibleHint() || getActivity() == null) {
            return;
        }
        C21288818Ct.LIZ.getClass();
        C21289318Cy c21289318CyLIZIZ = C21288818Ct.LIZIZ().LIZIZ();
        if (c21289318CyLIZIZ != null) {
            strLIZLLL = c21289318CyLIZIZ.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Lazy<VipRefresher> lazy = VipRefresher.f;
        linkedHashMap.put("subscription", C2191661AjJ.LIZ().LJ());
        Lazy lazy2 = JSONUtil.LIZ;
        Lazy<UpsellInfoReresher> lazy3 = UpsellInfoReresher.c;
        linkedHashMap.put("upsells", JSONUtil.LIZJ(C2191671AjK.LIZ().b, ""));
        linkedHashMap.put("commerce_info", C2191661AjJ.LIZ().LIZLLL());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PageContext pageContext = this.e;
        if (pageContext != null) {
            MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContext, DspType.MINI);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            MiniLunaLoggerUtil.LIZ(eventMapBuilderNewBuilder, miniLunaCommonParamsLIZ);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNull(mapBuilder);
        mapBuilder.put("from_action", str2);
        if (str != null) {
            mapBuilder.put("purchase_id", str);
        }
        if (map != null) {
            mapBuilder.putAll(map);
        }
        linkedHashMap.put("eventParams", mapBuilder);
        AbstractC2194381Anh abstractC2194381AnhLJLLLL = LJLLLL();
        if (abstractC2194381AnhLJLLLL != null) {
            current = abstractC2194381AnhLJLLLL.getCurrent();
        } else {
            current = null;
        }
        if (current instanceof MDLunaDataSource) {
            mDLunaDataSource = (MDLunaDataSource) current;
        } else {
            mDLunaDataSource = null;
        }
        String strLJ = "";
        if (mDLunaDataSource == null || (lunaOriginData2 = mDLunaDataSource.getLunaOriginData()) == null || (playableId = lunaOriginData2.getPlayableId()) == null) {
            playableId = "";
        }
        linkedHashMap.put("groupId", playableId);
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2 = LJLLLL();
        if (abstractC2194381AnhLJLLLL2 != null) {
            current2 = abstractC2194381AnhLJLLLL2.getCurrent();
        } else {
            current2 = null;
        }
        if ((current2 instanceof MDLunaDataSource) && (mDLunaDataSource2 = (MDLunaDataSource) current2) != null && (lunaOriginData = mDLunaDataSource2.getLunaOriginData()) != null) {
            strLJ = C2194531Anw.LJ(lunaOriginData);
        }
        if (Intrinsics.areEqual(strLJ, "track")) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("groupType", str3);
        linkedHashMap.put("disableMiniDiversion", Long.valueOf(DisableMiniDiversion.LIZ()));
        C1AVK c1avk = C1AVK.LIZ;
        Uri uri = Uri.parse(strLIZLLL);
        HunterDynamicData hunterDynamicData = new HunterDynamicData(null, null, null, null, null, null, linkedHashMap, null, 959);
        if (((Boolean) MiniVipPopUpOptConfig.LIZ.getValue()).booleanValue()) {
            hunterConfig = new HunterConfig(null, null, null, null, false, null, null, NitaOptAB.OPEN_ALL);
            List<IHunterLifecycle> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(C2322521Fot.a);
            Intrinsics.checkNotNullParameter(listMutableListOf, "<set-?>");
            hunterConfig.LJIIIZ = listMutableListOf;
        }
        c1avk.getClass();
        C1AVK.LIZ(uri, hunterDynamicData, hunterConfig);
    }
}
