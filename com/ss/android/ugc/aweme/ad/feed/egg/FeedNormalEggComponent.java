package com.ss.android.ugc.aweme.ad.feed.egg;

import X.C1356440lIF;
import X.C1358360lLL;
import X.C1358410lLQ;
import X.C146D;
import X.C1569020qp7;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C21392118gu;
import X.C21392218gv;
import X.C929260aBF;
import X.C951690alQ;
import X.InterfaceC21392318gw;
import X.InterfaceC21406918jI;
import X.InterfaceC21407118jK;
import X.InterfaceC21407218jL;
import X.InterfaceC944310aZW;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS181S0100000_44;
import Y.AObjectS92S0200000_40;
import android.animation.Animator;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.feed.ad3dvideo.AdFeed3dVideoServiceImpl;
import com.ss.android.ugc.aweme.ad.feed.egg.FeedNormalEggComponent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CommerceConfigData;
import com.ss.android.ugc.aweme.feed.model.FeedNormalLikeEggData;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedNormalEggComponent extends BaseAdFeedComponent {
    public C1569020qp7 A;
    public final Lazy B;
    public FeedNormalLikeEggData C;
    public View D;
    public ViewGroup E;
    public DuxTextView F;
    public DuxTextView G;
    public View H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public View f8486J;
    public Animator K;
    public InterfaceC21392318gw L;
    public InterfaceC21407218jL M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final AObjectS181S0100000_44 f8487O;
    public final AObjectS181S0100000_44 P;
    public final AObjectS92S0200000_40 Q;
    public final C21392118gu R;
    public final C21392218gv S;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return CommonFeedComponentEnum.NORMALLIKEEGG;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() throws Resources.NotFoundException {
        super.LJJJJLI();
        LJJLIIIJJIZ(false);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<C929260aBF> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        super.LJJJJL();
        C1569020qp7 c1569020qp7 = this.A;
        if (c1569020qp7 != null && (c1673830tYA3 = c1569020qp7.a) != null) {
            c1673830tYA3.removeObserver(this.P);
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.j) != null) {
            c1673830tYA2.removeObserver(this.f8487O);
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA = c1673740tY12.l) != null) {
            c1673830tYA.removeObserver(this.Q);
        }
        View view = this.D;
        if (view != null) {
            ViewExtensionsKt.LJIIIZ(view);
        }
    }

    public final void LJJLIIIJL() {
        InterfaceC21407218jL interfaceC21407218jL;
        LJJLIIIJLLLLLLLZ(4);
        InterfaceC21407218jL interfaceC21407218jL2 = this.M;
        if (interfaceC21407218jL2 != null) {
            interfaceC21407218jL2.stop();
        }
        ViewGroup viewGroup = this.E;
        if (viewGroup != null && (interfaceC21407218jL = this.M) != null) {
            interfaceC21407218jL.LIZJ(viewGroup);
        }
        InterfaceC21407218jL interfaceC21407218jL3 = this.M;
        if (interfaceC21407218jL3 != null) {
            interfaceC21407218jL3.cancel();
        }
        InterfaceC21407218jL interfaceC21407218jL4 = this.M;
        if (interfaceC21407218jL4 != null) {
            interfaceC21407218jL4.reset();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() throws Throwable {
        C1569020qp7 c1569020qp7;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        ViewGroup viewGroup3;
        C1673830tYA<C929260aBF> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1569020qp7 = (C1569020qp7) viewModelProviderLIZ.get(C1569020qp7.class);
        } else {
            c1569020qp7 = null;
        }
        this.A = c1569020qp7;
        if (c1569020qp7 != null && (c1673830tYA2 = c1569020qp7.a) != null) {
            c1673830tYA2.observe(fragment, this.P, false);
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.j) != null) {
            c1673830tYA.observe(fragment, this.f8487O, false);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getContext()), R.layout.__res_0x7f0d1fdd, (ViewGroup) this.B.getValue(), false);
        this.D = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        }
        View view = this.D;
        if ((view == null || view.getParent() == null) && (viewGroup = (ViewGroup) this.B.getValue()) != null) {
            viewGroup.addView(this.D);
        }
        View view2 = this.D;
        if (view2 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.hku);
        } else {
            viewGroup2 = null;
        }
        this.E = viewGroup2;
        View view3 = this.D;
        if (view3 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.hkt);
        } else {
            duxTextView = null;
        }
        this.F = duxTextView;
        View view4 = this.D;
        if (view4 != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.hkq);
        } else {
            duxTextView2 = null;
        }
        this.G = duxTextView2;
        View view5 = this.D;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._4l__res_0x7f0ac697);
        }
        this.H = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LJJLIIIJLLLLLLLZ(4);
        View view6 = this.D;
        if (view6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS40S0100000_2(this, 1385));
        }
        if (this.L == null && (viewGroup3 = this.E) != null) {
            this.L = AdFeed3dVideoServiceImpl.LJFF().LIZJ(this.a.getContext(), this.a.getFragment(), viewGroup3);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        Unit unit;
        List<CommerceConfigData> commerceConfigDataList;
        C1673830tYA<Boolean> c1673830tYA;
        C1673740tY1 c1673740tY1;
        C1673830tYA<Boolean> c1673830tYA2;
        super.LJJJJJL();
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA = c1673740tY12.l) != null && Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE) && (c1673740tY1 = this.b) != null && (c1673830tYA2 = c1673740tY1.l) != null) {
            c1673830tYA2.observe(fragment, this.Q, false);
        }
        try {
            Aweme aweme = this.a.getAweme();
            if (aweme != null && (commerceConfigDataList = aweme.getCommerceConfigDataList()) != null) {
                for (CommerceConfigData commerceConfigData : commerceConfigDataList) {
                    if (commerceConfigData.getType() == 22 && !TextUtils.isEmpty(commerceConfigData.getData())) {
                        this.C = (FeedNormalLikeEggData) new Gson().fromJson(commerceConfigData.getData(), FeedNormalLikeEggData.class);
                    }
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.eg.fee80", "gres2ur", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.18gu] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.18gv] */
    public FeedNormalEggComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(provider, 115));
        this.f8487O = new AObjectS181S0100000_44(this, 26);
        this.P = new AObjectS181S0100000_44(this, 25);
        this.Q = new AObjectS92S0200000_40(provider, this, 4);
        this.R = new InterfaceC21407118jK() { // from class: X.18gu
            @Override // X.InterfaceC21407118jK
            public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZ() {
                this.LIZ.LJJLIIIJL();
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZLLL() {
                C1673830tYA<C929260aBF> c1673830tYA;
                C929260aBF value;
                C1673740tY1 c1673740tY1 = this.LIZ.b;
                if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.j) != null && (value = c1673830tYA.getValue()) != null && !value.LIZ) {
                    this.LIZ.LJJLIIIJL();
                    this.LIZ.LJJLIIIJLJLI("show_likeegg_ad_fail", "startAction ViewHolderVisible is false");
                } else {
                    this.LIZ.LJJLIIIJLJLI("show_likeegg_ad", null);
                }
            }
        };
        this.S = new InterfaceC21406918jI() { // from class: X.18gv
            @Override // X.InterfaceC21406918jI
            public final void LIZIZ(Exception exc, String str) {
            }

            @Override // X.InterfaceC21406918jI
            public final /* synthetic */ void LIZJ(Map map) {
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZ(int i, int i2, String str, String str2, boolean z) {
                if (!z) {
                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS875S0100000_44(this.LIZ, 114));
                    FeedNormalEggComponent feedNormalEggComponent = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("alphaVideoMonitor: ");
                    sb.append(str2);
                    feedNormalEggComponent.LJJLIIIJLJLI("show_likeegg_ad_fail", StringBuilderCache.release(sb));
                }
            }
        };
    }

    public final void LJJLIIIJJIZ(boolean z) throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams;
        if (z == this.N) {
            return;
        }
        this.N = z;
        View view = this.D;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        if (z) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.jm);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                return;
            }
            int statusBarHeight = ScreenUtils.getStatusBarHeight();
            int paddingBottom = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = statusBarHeight;
            marginLayoutParams.bottomMargin = paddingBottom;
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams2.topMargin = 0;
        marginLayoutParams2.bottomMargin = 0;
    }

    public final void LJJLIIIJLLLLLLLZ(int i) {
        View view = this.D;
        if (view != null) {
            view.setVisibility(i);
        }
        if (this.I != null && this.f8486J != null) {
            if (i == 0) {
                C1358360lLL c1358360lLLLIZ = C1358410lLQ.LIZ().LIZ(new C1356440lIF(this.I, 1.0f, 0.0f), new C1356440lIF(this.f8486J, 1.0f, 0.0f));
                c1358360lLLLIZ.LIZ(300L);
                c1358360lLLLIZ.LJI = new ALambdaS928S0100000_44(this, 47);
                c1358360lLLLIZ.LJII = new ALambdaS928S0100000_44(this, 48);
                Animator animatorLIZJ = c1358360lLLLIZ.LIZJ();
                this.K = animatorLIZJ;
                if (animatorLIZJ != null) {
                    animatorLIZJ.start();
                    return;
                }
                return;
            }
            Animator animator = this.K;
            if (animator != null) {
                animator.cancel();
            }
            View view2 = this.I;
            if (view2 != null) {
                view2.setAlpha(1.0f);
            }
            View view3 = this.I;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = this.f8486J;
            if (view4 != null) {
                view4.setAlpha(1.0f);
            }
            View view5 = this.f8486J;
            if (view5 == null) {
                return;
            }
            view5.setVisibility(0);
        }
    }

    public final void LJJLIIIJLJLI(String str, String str2) {
        String groupIdForMob;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            groupIdForMob = aweme.getGroupIdForMob();
        } else {
            groupIdForMob = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
        eventMapBuilderNewBuilder.appendParam("fail_reason", str2);
        eventMapBuilderNewBuilder.appendParam("sub_type", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ad.feed.egg.FeedNormalEggComponent", "com.ss.android.ugc.aweme.ad.feed.egg.FeedNormalEggComponent", "sendLog", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
