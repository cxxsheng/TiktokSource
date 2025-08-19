package com.ss.android.ugc.aweme.ad.feed.egg;

import X.C1356440lIF;
import X.C1358360lLL;
import X.C1358410lLQ;
import X.C146D;
import X.C1569020qp7;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C21392418gx;
import X.C21392518gy;
import X.C929260aBF;
import X.C951690alQ;
import X.InterfaceC21392318gw;
import X.InterfaceC21406918jI;
import X.InterfaceC21407118jK;
import X.InterfaceC21407218jL;
import X.InterfaceC944310aZW;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS181S0100000_44;
import android.animation.Animator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.feed.ad3dvideo.AdFeed3dVideoServiceImpl;
import com.ss.android.ugc.aweme.ad.feed.egg.FeedCNYFireWorksComponent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CommerceConfigData;
import com.ss.android.ugc.aweme.feed.model.ItemLikeEggData;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedCNYFireWorksComponent extends BaseAdFeedComponent {
    public C1569020qp7 A;
    public final Lazy B;
    public View C;
    public DuxImageView D;
    public DuxTextView E;
    public View F;
    public View G;
    public Animator H;
    public InterfaceC21392318gw I;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC21407218jL f8480J;
    public String K;
    public String L;
    public final AObjectS181S0100000_44 M;
    public final AObjectS181S0100000_44 N;

    /* renamed from: O, reason: collision with root package name */
    public final C21392418gx f8481O;
    public final C21392518gy P;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return CommonFeedComponentEnum.CNYFIREWORKSEGG;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<C929260aBF> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        super.LJJJJL();
        C1569020qp7 c1569020qp7 = this.A;
        if (c1569020qp7 != null && (c1673830tYA2 = c1569020qp7.a) != null) {
            c1673830tYA2.removeObserver(this.N);
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.j) != null) {
            c1673830tYA.removeObserver(this.M);
        }
        View view = this.C;
        if (view != null) {
            ViewExtensionsKt.LJIIIZ(view);
        }
    }

    public final void LJJLIIIJJIZ() {
        ViewGroup viewGroup;
        InterfaceC21407218jL interfaceC21407218jL;
        LJJLIIIJLJLI(4);
        InterfaceC21407218jL interfaceC21407218jL2 = this.f8480J;
        if (interfaceC21407218jL2 != null) {
            interfaceC21407218jL2.stop();
        }
        View view = this.C;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && (interfaceC21407218jL = this.f8480J) != null) {
            interfaceC21407218jL.LIZJ(viewGroup);
        }
        InterfaceC21407218jL interfaceC21407218jL3 = this.f8480J;
        if (interfaceC21407218jL3 != null) {
            interfaceC21407218jL3.cancel();
        }
        InterfaceC21407218jL interfaceC21407218jL4 = this.f8480J;
        if (interfaceC21407218jL4 != null) {
            interfaceC21407218jL4.reset();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        List<CommerceConfigData> commerceConfigDataList;
        ItemLikeEggData itemLikeEggData;
        String str;
        super.LJJJJJL();
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (commerceConfigDataList = aweme.getCommerceConfigDataList()) != null) {
            for (CommerceConfigData commerceConfigData : commerceConfigDataList) {
                if (commerceConfigData.getType() == 1 && (itemLikeEggData = commerceConfigData.getItemLikeEggData()) != null && itemLikeEggData.subType == 2) {
                    ItemLikeEggData itemLikeEggData2 = commerceConfigData.getItemLikeEggData();
                    String str2 = null;
                    if (itemLikeEggData2 != null) {
                        str = itemLikeEggData2.likeEggAlphaVideo;
                    } else {
                        str = null;
                    }
                    this.K = str;
                    ItemLikeEggData itemLikeEggData3 = commerceConfigData.getItemLikeEggData();
                    if (itemLikeEggData3 != null) {
                        str2 = itemLikeEggData3.logoIconUrl;
                    }
                    this.L = str2;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() throws Throwable {
        C1569020qp7 c1569020qp7;
        ViewGroup viewGroup;
        DuxImageView duxImageView;
        ViewGroup viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1673830tYA<C929260aBF> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        DuxTextView duxTextView = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1569020qp7 = (C1569020qp7) viewModelProviderLIZ.get(C1569020qp7.class);
        } else {
            c1569020qp7 = null;
        }
        this.A = c1569020qp7;
        if (c1569020qp7 != null && (c1673830tYA2 = c1569020qp7.a) != null) {
            c1673830tYA2.observe(fragment, this.N, false);
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.j) != null) {
            c1673830tYA.observe(fragment, this.M, false);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getContext()), R.layout.__res_0x7f0d1fda, (ViewGroup) this.B.getValue(), false);
        this.C = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        }
        View view = this.C;
        if ((view == null || view.getParent() == null) && (viewGroup = (ViewGroup) this.B.getValue()) != null) {
            viewGroup.addView(this.C);
        }
        View view2 = this.C;
        if (view2 != null) {
            view2.setClickable(true);
        }
        LJJLIIIJLJLI(4);
        View view3 = this.C;
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.wa6)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1384));
        }
        View view4 = this.C;
        if (view4 != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.lgc);
        } else {
            duxImageView = null;
        }
        this.D = duxImageView;
        View view5 = this.C;
        if (view5 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._0b__res_0x7f0aabc0);
        }
        this.E = duxTextView;
        if (this.I == null) {
            View view6 = this.C;
            if ((view6 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view6) != null) {
                this.I = AdFeed3dVideoServiceImpl.LJFF().LIZJ(this.a.getContext(), this.a.getFragment(), viewGroup2);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.18gx] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.18gy] */
    public FeedCNYFireWorksComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(provider, 110));
        this.M = new AObjectS181S0100000_44(this, 22);
        this.N = new AObjectS181S0100000_44(this, 21);
        this.f8481O = new InterfaceC21407118jK() { // from class: X.18gx
            @Override // X.InterfaceC21407118jK
            public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZ() {
                this.LIZ.LJJLIIIJJIZ();
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZLLL() {
                C1673830tYA<C929260aBF> c1673830tYA;
                C929260aBF value;
                C1673740tY1 c1673740tY1 = this.LIZ.b;
                if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.j) != null && (value = c1673830tYA.getValue()) != null && !value.LIZ) {
                    this.LIZ.LJJLIIIJJIZ();
                    this.LIZ.LJJLIIIJL("show_likeegg_ad_fail", "startAction ViewHolderVisible is false");
                } else {
                    this.LIZ.LJJLIIIJL("show_likeegg_ad", null);
                }
            }
        };
        this.P = new InterfaceC21406918jI() { // from class: X.18gy
            @Override // X.InterfaceC21406918jI
            public final void LIZIZ(Exception exc, String str) {
            }

            @Override // X.InterfaceC21406918jI
            public final /* synthetic */ void LIZJ(Map map) {
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZ(int i, int i2, String str, String str2, boolean z) {
                if (!z) {
                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS875S0100000_44(this.LIZ, 109));
                    FeedCNYFireWorksComponent feedCNYFireWorksComponent = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("alphaVideoMonitor: ");
                    sb.append(str2);
                    feedCNYFireWorksComponent.LJJLIIIJL("show_likeegg_ad_fail", StringBuilderCache.release(sb));
                }
            }
        };
    }

    public final void LJJLIIIJLJLI(int i) {
        View view = this.C;
        if (view != null) {
            view.setVisibility(i);
        }
        if (this.F != null && this.G != null) {
            if (i == 0) {
                C1358360lLL c1358360lLLLIZ = C1358410lLQ.LIZ().LIZ(new C1356440lIF(this.F, 1.0f, 0.0f), new C1356440lIF(this.G, 1.0f, 0.0f));
                c1358360lLLLIZ.LIZ(300L);
                c1358360lLLLIZ.LJI = new ALambdaS928S0100000_44(this, 42);
                c1358360lLLLIZ.LJII = new ALambdaS928S0100000_44(this, 43);
                Animator animatorLIZJ = c1358360lLLLIZ.LIZJ();
                this.H = animatorLIZJ;
                if (animatorLIZJ != null) {
                    animatorLIZJ.start();
                    return;
                }
                return;
            }
            Animator animator = this.H;
            if (animator != null) {
                animator.cancel();
            }
            View view2 = this.F;
            if (view2 != null) {
                view2.setAlpha(1.0f);
            }
            View view3 = this.F;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = this.G;
            if (view4 != null) {
                view4.setAlpha(1.0f);
            }
            View view5 = this.G;
            if (view5 == null) {
                return;
            }
            view5.setVisibility(0);
        }
    }

    public final void LJJLIIIJL(String str, String str2) {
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
        eventMapBuilderNewBuilder.appendParam("sub_type", 2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ad.feed.egg.FeedCNYFireWorksComponent", "com.ss.android.ugc.aweme.ad.feed.egg.FeedCNYFireWorksComponent", "sendLog", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
