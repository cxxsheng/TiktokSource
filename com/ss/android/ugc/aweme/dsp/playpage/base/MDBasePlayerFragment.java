package com.ss.android.ugc.aweme.dsp.playpage.base;

import X.AbstractC2194381Anh;
import X.AnonymousClass0207;
import X.C0WF2;
import X.C1077350e26;
import X.C1078730e4K;
import X.C1094410eTc;
import X.C1288590jWo;
import X.C1363370lTQ;
import X.C1384590m1e;
import X.C1384640m1j;
import X.C1887190z6I;
import X.C18RH;
import X.C1DRP;
import X.C21629419e5;
import X.C2188411Ae4;
import X.C2189241AfP;
import X.C2192411AkW;
import X.C2192441AkZ;
import X.C2192531Aki;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.InterfaceC1077380e29;
import X.InterfaceC2192601Akp;
import X.InterfaceC2193541AmL;
import X.InterfaceC2193831Amo;
import X.InterfaceC2194801AoN;
import X.InterfaceC2197911AtO;
import X.InterfaceC2199871AwY;
import X.InterfaceC2238708j8;
import Y.ACListenerS82S0100000_46;
import Y.AConsumerS133S0100000_46;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.optimize.statistics.FrescoMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.guider.CompleteMethod;
import com.ss.android.ugc.aweme.dsp.guider.DspTutorialType;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel;
import com.ss.android.ugc.aweme.dsp.playpage.mainpage.MainPlayerViewModel;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDBottomCtrlView;
import com.ss.android.ugc.aweme.dsp.playpage.queuedialog.MDPlayQueueDialog;
import com.ss.android.ugc.aweme.dsp.playpage.singlepage.subpage.SubPlayerViewModel;
import com.ss.android.ugc.aweme.dsp.playpage.widget.custom.ViewTooltip;
import com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDFilterScrollVerticalVPager;
import com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.musicdsp.MDAweme;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.musicdsp.MusicPermission;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class MDBasePlayerFragment extends MDBaseFragment implements InterfaceC2193541AmL, InterfaceC2197911AtO {
    public C1DRP A;
    public DoubleBallLoadingDialog B;
    public boolean C;
    public C1288590jWo D;
    public final C0WF2 E;
    public final C2192531Aki F;
    public final C1078730e4K G;
    public DspScene n;
    public final PageContext o;
    public MDVerticalViewPager p;
    public MDBottomCtrlView q;
    public LottieAnimationView r;
    public C1384640m1j s;

    /* renamed from: t, reason: collision with root package name */
    public final TransmitHandler f9629t;
    public boolean u;
    public boolean v;
    public ViewTooltip w;
    public int x;
    public int y;
    public MDPlayQueueDialog z;

    @Override // X.InterfaceC2193541AmL
    public final void Ge(boolean z) {
    }

    @Override // X.InterfaceC2193541AmL
    public final InterfaceC2193831Amo HN() {
        return null;
    }

    public boolean IV() {
        return false;
    }

    public boolean JV() {
        return true;
    }

    public abstract TabInfo KV();

    public String MV() {
        return "";
    }

    @Override // X.InterfaceC2193541AmL
    public final MiniLunaPage NL() {
        return null;
    }

    @Override // X.InterfaceC2193541AmL
    public final FragmentManager Nq() {
        return null;
    }

    public abstract boolean PV();

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/playpage/base/MDBasePlayerFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MDBasePlayerFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final int layoutId() {
        return R.layout.__res_0x7f0d2410;
    }

    @Override // X.InterfaceC2197911AtO
    public void onClean() {
    }

    @Override // X.InterfaceC2193541AmL
    public final Boolean gU() {
        return Boolean.FALSE;
    }

    @Override // X.InterfaceC2193541AmL
    public final PageContext LJIILIIL() {
        PageContext pageContext = this.e;
        if (pageContext == null) {
            return this.o;
        }
        return pageContext;
    }

    @Override // X.InterfaceC2193541AmL
    public final boolean oh() {
        return getUserVisibleHint();
    }

    public final MDPlayerBaseViewModel NV() {
        C1363370lTQ c1363370lTQ = this.f;
        if (c1363370lTQ instanceof MDPlayerBaseViewModel) {
            return (MDPlayerBaseViewModel) c1363370lTQ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        MDPlayerBaseViewModel mDPlayerBaseViewModelNV = NV();
        if (mDPlayerBaseViewModelNV != null) {
            mDPlayerBaseViewModelNV.o = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        MDPlayerBaseViewModel mDPlayerBaseViewModelNV = NV();
        if (mDPlayerBaseViewModelNV != null) {
            mDPlayerBaseViewModelNV.o = false;
        }
    }

    @Override // X.InterfaceC2193541AmL
    public C2189241AfP getPlayListType() {
        DspPlaylist dspPlaylistLJIILIIL;
        C2189241AfP c2189241AfPLJIIJJI;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL = LJLLLL();
        if (abstractC2194381AnhLJLLLL == null || (dspPlaylistLJIILIIL = abstractC2194381AnhLJLLLL.LJIILIIL()) == null || (c2189241AfPLJIIJJI = dspPlaylistLJIILIIL.LJIIJJI()) == null) {
            C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
            return C2189241AfP.LIZJ;
        }
        return c2189241AfPLJIIJJI;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.s = null;
        this.p = null;
        this.q = null;
        this.g = null;
        C1DRP c1drp = this.A;
        if (c1drp != null) {
            c1drp.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        QmiHandler.removeCallbacksAndMessages2(this.f9629t, null);
        MDPlayQueueDialog mDPlayQueueDialog = this.z;
        if (mDPlayQueueDialog != null) {
            mDPlayQueueDialog.dismiss();
        }
        this.z = null;
        this.B = null;
        super.onDestroyView();
    }

    @Override // X.InterfaceC2193541AmL
    public final boolean yg() {
        Boolean boolValueOf;
        MDPlayerBaseViewModel mDPlayerBaseViewModelNV = NV();
        if (mDPlayerBaseViewModelNV != null && (boolValueOf = Boolean.valueOf(mDPlayerBaseViewModelNV.dl1())) != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final void RV() {
        if (getContext() != null) {
            TransmitHandler mainHandler = this.f9629t;
            ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(this, 384);
            ALambdaS877S0100000_46 aLambdaS877S0100000_462 = new ALambdaS877S0100000_46(this, 385);
            Intrinsics.checkNotNullParameter(mainHandler, "mainHandler");
            mainHandler.postDelayed(new AnonymousClass0207(aLambdaS877S0100000_46, aLambdaS877S0100000_462), 15000L);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0WF2] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1Aki] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0e4K] */
    public MDBasePlayerFragment() {
        super(0);
        this.n = DspScene.FULL_SONG;
        this.o = new PageContext(new MDPageKey(""), "");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MDBasePlayerFragment_<init>_mHandler");
        this.f9629t = transmitHandler;
        this.x = 1;
        this.E = new InterfaceC2199871AwY() { // from class: X.0WF2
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
                Resources resources;
                Resources resources2;
                MDBasePlayerFragment mDBasePlayerFragment = this.LIZ;
                String string = null;
                if (!NetworkUtils.isNetworkAvailable(mDBasePlayerFragment.getContext())) {
                    Context context = mDBasePlayerFragment.getContext();
                    Context context2 = mDBasePlayerFragment.getContext();
                    if (context2 != null && (resources2 = context2.getResources()) != null) {
                        string = resources2.getString(R.string.__res_0x7f115738);
                    }
                    UIUtils.displayToast(context, string);
                    return;
                }
                Context context3 = mDBasePlayerFragment.getContext();
                Context context4 = mDBasePlayerFragment.getContext();
                if (context4 != null && (resources = context4.getResources()) != null) {
                    string = resources.getString(R.string.__res_0x7f11573c);
                }
                UIUtils.displayToast(context3, string);
            }
        };
        this.F = new ViewPager.OnPageChangeListener() { // from class: X.1Aki
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                MDPlayerBaseViewModel mDPlayerBaseViewModelNV;
                MDBasePlayerFragment mDBasePlayerFragment = this.a;
                mDBasePlayerFragment.x = i;
                if (mDBasePlayerFragment.y != 0 && (mDPlayerBaseViewModelNV = mDBasePlayerFragment.NV()) != null) {
                    mDPlayerBaseViewModelNV.q = true;
                }
                MDBasePlayerFragment mDBasePlayerFragment2 = this.a;
                if (mDBasePlayerFragment2.y == 0 && mDBasePlayerFragment2.x != 1) {
                    mDBasePlayerFragment2.HV();
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                MDBasePlayerFragment mDBasePlayerFragment = this.a;
                mDBasePlayerFragment.y = i;
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        return;
                    }
                    if (mDBasePlayerFragment.D == null) {
                        mDBasePlayerFragment.D = new C1288590jWo("dsp_scroll");
                    }
                    C1288590jWo c1288590jWo = this.a.D;
                    if (c1288590jWo == null) {
                        return;
                    }
                    c1288590jWo.LIZ();
                    return;
                }
                MDPlayerBaseViewModel mDPlayerBaseViewModelNV = mDBasePlayerFragment.NV();
                if (mDPlayerBaseViewModelNV != null) {
                    mDPlayerBaseViewModelNV.q = false;
                }
                this.a.HV();
                C1288590jWo c1288590jWo2 = this.a.D;
                if (c1288590jWo2 == null) {
                    return;
                }
                c1288590jWo2.LIZIZ();
            }
        };
        this.G = new InterfaceC1077380e29() { // from class: X.0e4K
            @Override // X.InterfaceC1077380e29
            public final void LIZ(C1077350e26 view, ViewTooltip.HideReason hideReason) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(hideReason, "hideReason");
                int i = C1078680e4F.LIZ[hideReason.ordinal()];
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

    public final void HV() {
        C1384590m1e c1384590m1eLJJI;
        C1384590m1e c1384590m1eLJJIFFI;
        C1384590m1e c1384590m1eLJJI2;
        if (!C2192411AkW.LIZ()) {
            Lazy lazy = MusicKVUtils.LIZ;
            MusicKVUtils.LJI(Boolean.TRUE, "switch_song");
        }
        MDVerticalViewPager mDVerticalViewPager = this.p;
        if (mDVerticalViewPager != null) {
            mDVerticalViewPager.setAutoScroll(Boolean.FALSE);
        }
        if (this.u) {
            this.u = false;
            AbstractC2194381Anh abstractC2194381AnhLJLLLL = LJLLLL();
            if (abstractC2194381AnhLJLLLL != null) {
                abstractC2194381AnhLJLLLL.LJJII(new C18RH("FROM_FINISH_TO_NEXT"));
            }
            C1384640m1j c1384640m1j = this.s;
            if (c1384640m1j != null && (c1384590m1eLJJI2 = c1384640m1j.LJJI()) != null) {
                c1384590m1eLJJI2.LIZ();
                return;
            }
            return;
        }
        int i = this.x;
        if (i != 1) {
            if (i == 0) {
                AbstractC2194381Anh abstractC2194381AnhLJLLLL2 = LJLLLL();
                if (abstractC2194381AnhLJLLLL2 != null) {
                    C18RH c18rh = new C18RH("FROM_SLIDE_PREV");
                    InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = abstractC2194381AnhLJLLLL2.LJIILLIIL();
                    if (interfaceC2194801AoNLJIILLIIL != null) {
                        interfaceC2194801AoNLJIILLIIL.LJJII(c18rh);
                    }
                }
                C1384640m1j c1384640m1j2 = this.s;
                if (c1384640m1j2 != null && (c1384590m1eLJJIFFI = c1384640m1j2.LJJIFFI()) != null) {
                    c1384590m1eLJJIFFI.LIZ();
                    return;
                }
                return;
            }
            AbstractC2194381Anh abstractC2194381AnhLJLLLL3 = LJLLLL();
            if (abstractC2194381AnhLJLLLL3 != null) {
                abstractC2194381AnhLJLLLL3.LJJII(new C18RH("FROM_SLIDE_NEXT"));
            }
            C1384640m1j c1384640m1j3 = this.s;
            if (c1384640m1j3 == null || (c1384590m1eLJJI = c1384640m1j3.LJJI()) == null) {
                return;
            }
            c1384590m1eLJJI.LIZ();
            return;
        }
        MDVerticalViewPager mDVerticalViewPager2 = this.p;
        if (mDVerticalViewPager2 == null) {
            return;
        }
        mDVerticalViewPager2.f9642J = (int) (mDVerticalViewPager2.getResources().getDisplayMetrics().density * 25.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x012a  */
    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void observeLiveData() {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment.observeLiveData():void");
    }

    @Override // X.InterfaceC2193541AmL
    public Object uO(CollectStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return Unit.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        C2194581Ao1 current;
        super.setUserVisibleHint(z);
        if (z) {
            AbstractC2194381Anh abstractC2194381AnhLJLLLL = LJLLLL();
            if (abstractC2194381AnhLJLLLL != null) {
                current = abstractC2194381AnhLJLLLL.getCurrent();
            } else {
                current = null;
            }
            OV(current);
        }
    }

    public final void GV(CompleteMethod completeMethod) {
        Intrinsics.checkNotNullParameter(completeMethod, "completeMethod");
        ViewTooltip viewTooltip = this.w;
        if (viewTooltip != null && viewTooltip.LIZJ.getMIsShowing()) {
            C2192441AkZ.LIZIZ(KV(), DspTutorialType.COLLECT_SONG, completeMethod);
        }
        ViewTooltip viewTooltip2 = this.w;
        if (viewTooltip2 != null) {
            C1077350e26 c1077350e26 = viewTooltip2.LIZJ;
            c1077350e26.getClass();
            c1077350e26.E1(ViewTooltip.HideReason.USER_CLOSE);
        }
        this.w = null;
        TransmitHandler mainHandler = this.f9629t;
        Intrinsics.checkNotNullParameter(mainHandler, "mainHandler");
        QmiHandler.removeCallbacksAndMessages2(mainHandler, null);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        SubPlayerViewModel subPlayerViewModel;
        super.onCreate(bundle);
        MDPlayerBaseViewModel mDPlayerBaseViewModelNV = NV();
        if ((mDPlayerBaseViewModelNV instanceof SubPlayerViewModel) && (subPlayerViewModel = (SubPlayerViewModel) mDPlayerBaseViewModelNV) != null) {
            subPlayerViewModel.v = MV();
        }
        MDPlayerBaseViewModel mDPlayerBaseViewModelNV2 = NV();
        if (mDPlayerBaseViewModelNV2 != null) {
            mDPlayerBaseViewModelNV2.cl1(this.n, this.d);
        }
        this.A = new C1DRP(true, false, false, "dsp_music");
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public void initView(View view) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        this.q = (MDBottomCtrlView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.th1);
        this.r = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d6k);
        MDBottomCtrlView mDBottomCtrlView = this.q;
        if (mDBottomCtrlView != null) {
            mDBottomCtrlView.setPlayPage(this);
        }
        MDBottomCtrlView mDBottomCtrlView2 = this.q;
        if (mDBottomCtrlView2 != null) {
            mDBottomCtrlView2.setPlaylistListener(new ACListenerS82S0100000_46(this, 25));
        }
        MDBottomCtrlView mDBottomCtrlView3 = this.q;
        if (mDBottomCtrlView3 != null) {
            mDBottomCtrlView3.setEnablePlayModeSwitch(JV());
        }
        MDVerticalViewPager mDVerticalViewPager = (MDVerticalViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._39m_res_0x7f0ac3f9);
        this.p = mDVerticalViewPager;
        if (mDVerticalViewPager != null) {
            mDVerticalViewPager.setAdapter(this.s);
        }
        final MDVerticalViewPager mDVerticalViewPager2 = this.p;
        if (mDVerticalViewPager2 != null) {
            mDVerticalViewPager2.setBackground(null);
            mDVerticalViewPager2.setOnPageChangeListener(this.F);
            mDVerticalViewPager2.LJIJI(1, false);
            MDFilterScrollVerticalVPager mDFilterScrollVerticalVPager = (MDFilterScrollVerticalVPager) mDVerticalViewPager2;
            mDFilterScrollVerticalVPager.setFilterScrollInterceptor(this.E);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(mDFilterScrollVerticalVPager.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1Akg
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    MainPlayerViewModel mainPlayerViewModel;
                    if (C2191341Ain.LIZJ != 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(mDVerticalViewPager2.getViewTreeObserver(), this);
                    }
                    C1363370lTQ c1363370lTQ = this.f;
                    if ((c1363370lTQ instanceof MainPlayerViewModel) && (mainPlayerViewModel = (MainPlayerViewModel) c1363370lTQ) != null) {
                        MusicLoggerUtil.LJJIIJZLJL(mainPlayerViewModel.f9633t);
                    }
                }
            });
        }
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
        this.n = C2188411Ae4.LIZ(numValueOf);
        this.s = new C1384640m1j(context, this);
        try {
            C1887190z6I c1887190z6I = C1887190z6I.LIZ;
            synchronized (c1887190z6I) {
                if (!C1887190z6I.LIZIZ) {
                    FrescoMonitor.LIZ(c1887190z6I);
                    C1887190z6I.LIZIZ = true;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla9.ba.mdb", "oatt", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("DspImageMonitor registration failed");
        }
        MDPlayerBaseViewModel mDPlayerBaseViewModelNV = NV();
        if (mDPlayerBaseViewModelNV != null) {
            PageContext pageContext = this.e;
            if (pageContext == null) {
                pageContext = this.o;
            }
            mDPlayerBaseViewModelNV.b = pageContext;
        }
    }

    @Override // X.InterfaceC2193541AmL
    public final void Ia(C2194581Ao1 dataSource) {
        C2194521Anv c2194521Anv;
        final MDMusic music;
        boolean zBooleanValue;
        Boolean storyEnable;
        MDAweme aweme;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if ((dataSource instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) dataSource) != null) {
            SecApiImpl.LIZ().reportData("douyin_music_share");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_more_button", MusicLoggerUtil.LJ(LJIILIIL(), dataSource), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logShareClick", "(Lcom/ss/android/ugc/aweme/player/player/PageContext;Lcom/ss/android/ugc/aweme/dsp/playerservice/datasource/MDDataSource;)V", "0");
            AbstractC2194381Anh abstractC2194381AnhLJLLLL = LJLLLL();
            if (abstractC2194381AnhLJLLLL != null) {
                ServiceCenter serviceCenter = ServiceCenter.LIZ;
                String str = abstractC2194381AnhLJLLLL.a;
                serviceCenter.getClass();
                InterfaceC2192601Akp interfaceC2192601Akp = (InterfaceC2192601Akp) ServiceCenter.LIZLLL(InterfaceC2192601Akp.class, str);
                if (interfaceC2192601Akp != null) {
                    interfaceC2192601Akp.LJJJJ();
                }
            }
            if (Intrinsics.areEqual(c2194521Anv.LIZLLL, "2")) {
                MDMediaStruct mDMediaStruct = c2194521Anv.LIZ;
                if (mDMediaStruct != null && (aweme = mDMediaStruct.getAweme()) != null) {
                    ShareService shareServiceLIZIZ = ShareServiceImpl.LIZIZ();
                    FragmentActivity activity = getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
                    InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = new InterfaceC2238708j8<C21629419e5>() { // from class: X.07rf
                        @Override // X.InterfaceC2238708j8
                        public void onInternalEvent(C21629419e5 c21629419e5) {
                        }
                    };
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("is_dsp", true);
                    bundle.putBoolean("show_success_toast", true);
                    bundle.putString("event_type", MusicLoggerUtil.LJJLJLI(LJIILIIL()));
                    shareServiceLIZIZ.shareAweme(activity, this, aweme, false, interfaceC2238708j8, bundle);
                    return;
                }
                return;
            }
            MDMediaStruct mDMediaStruct2 = c2194521Anv.LIZ;
            if (mDMediaStruct2 == null || (music = mDMediaStruct2.getMusic()) == null) {
                return;
            }
            ShareService shareServiceLIZIZ2 = ShareServiceImpl.LIZIZ();
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type android.app.Activity");
            C1094410eTc c1094410eTc = new C1094410eTc() { // from class: X.1Aku
                @Override // X.C1094410eTc, X.InterfaceC1093650eSO
                public final void LIZ(Context context, SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // X.C1094410eTc, X.InterfaceC1093660eSP
                public final void LIZJ(InterfaceC1094210eTI channel, boolean z, SharePackage sharePackage, Context context) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.LIZJ(channel, z, sharePackage, context);
                    if (!TextUtils.equals("share_to_story", channel.key())) {
                        return;
                    }
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("enter_from", MusicLoggerUtil.LJJLJLI(this.LIZ.LJIILIIL()));
                    eventMapBuilder.appendParam("music_id", music.getMid());
                    eventMapBuilder.appendParam("group_type", "music");
                    eventMapBuilder.appendParam("enter_method", "click_share_button");
                    eventMapBuilder.appendParam("share_to_story_type", "music");
                    Map<String, String> mapBuilder = eventMapBuilder.builder();
                    C1093580eSH.LIZIZ.LJFF().cacheMob(this.LIZ.getActivity(), mapBuilder);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_share_to_diary", mapBuilder, "com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment", "com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment$onShareClicked$2$1", "onChannelShare", "(Lcom/ss/android/ugc/aweme/sharer/Channel;ZLcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Landroid/content/Context;)V", "0");
                    if (AccountProxyService.userService().isLogin()) {
                        MDBasePlayerFragment mDBasePlayerFragment = this.LIZ;
                        C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
                        FragmentActivity activity3 = mDBasePlayerFragment.getActivity();
                        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type android.app.Activity");
                        DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE;
                        final MDBasePlayerFragment mDBasePlayerFragment2 = this.LIZ;
                        InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.1Akv
                            @Override // X.InterfaceC1655406Tl
                            public final void LIZ() {
                                mDBasePlayerFragment2.C = true;
                            }
                        };
                        c1345490l0a.getClass();
                        mDBasePlayerFragment.B = C1345490l0a.LIZIZ(activity3, cancelType, interfaceC1655406Tl);
                        DoubleBallLoadingDialog doubleBallLoadingDialog = this.LIZ.B;
                        if (doubleBallLoadingDialog != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleBallLoadingDialog);
                        }
                        MDPlayerBaseViewModel mDPlayerBaseViewModelNV = this.LIZ.NV();
                        if (mDPlayerBaseViewModelNV != null) {
                            String mid = music.getMid();
                            if (mid == null) {
                                mid = "";
                            }
                            Disposable disposableSubscribe = C19883912kE.LIZ.queryMusic(mid, 10, 401).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(mDPlayerBaseViewModelNV, 361), 59), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(mDPlayerBaseViewModelNV, 362), 59));
                            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                            C2189431Afi.LIZ(disposableSubscribe, mDPlayerBaseViewModelNV);
                        }
                    }
                }
            };
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("is_dsp", true);
            bundle2.putBoolean("is_dsp_music", true);
            MusicPermission permission = music.getPermission();
            if (permission != null && (storyEnable = permission.getStoryEnable()) != null) {
                zBooleanValue = storyEnable.booleanValue();
            } else {
                zBooleanValue = false;
            }
            bundle2.putBoolean("share_to_daily", zBooleanValue);
            bundle2.putBoolean("show_success_toast", true);
            bundle2.putString("event_type", MusicLoggerUtil.LJJLJLI(LJIILIIL()));
            shareServiceLIZIZ2.shareDspMusic(activity2, music, c1094410eTc, bundle2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void OV(X.C2194581Ao1 r10) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment.OV(X.1Ao1):void");
    }
}
