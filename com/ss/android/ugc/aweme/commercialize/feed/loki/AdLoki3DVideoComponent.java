package com.ss.android.ugc.aweme.commercialize.feed.loki;

import X.C146D;
import X.C1568270qnu;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C1690690tzM;
import X.C19818112Zc;
import X.C21392718h0;
import X.C21392818h1;
import X.C21393118h4;
import X.C21406618jF;
import X.C824790WHa;
import X.C824800WHb;
import X.C929260aBF;
import X.C951690alQ;
import X.C951810alc;
import X.InterfaceC21392318gw;
import X.InterfaceC21406918jI;
import X.InterfaceC21407118jK;
import X.InterfaceC21407218jL;
import X.InterfaceC944310aZW;
import Y.AObjectS181S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.feed.ad3dvideo.AdFeed3dVideoServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.loki.AdLoki3DVideoComponent;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.AlphaVideoPlayable;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedAdPreloadData;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdLoki3DVideoComponent extends BaseAdFeedComponent {
    public C1568270qnu A;
    public InterfaceC21392318gw B;
    public InterfaceC21407218jL C;
    public IPlayerManager D;
    public String E;
    public String F;
    public boolean G;
    public int H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public View f9144J;
    public ViewGroup K;
    public ViewGroup L;
    public ViewGroup M;
    public ViewGroup N;

    /* renamed from: O, reason: collision with root package name */
    public ViewGroup f9145O;
    public List<AlphaVideoPlayable> P;
    public final ArrayList<C21393118h4> Q;
    public final Handler R;
    public final AObjectS181S0100000_44 S;
    public final AObjectS181S0100000_44 T;
    public final AObjectS181S0100000_44 U;
    public final AObjectS181S0100000_44 V;
    public final C21392718h0 W;

    /* renamed from: X, reason: collision with root package name */
    public final C21392818h1 f9146X;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.LOKI_3D_VIDEO;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        this.Q.clear();
        LJJLIIIJJIZ();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        C21406618jF c21406618jFObtain;
        super.LJJJJJL();
        InterfaceC21392318gw interfaceC21392318gw = this.B;
        if (interfaceC21392318gw != null) {
            c21406618jFObtain = interfaceC21392318gw.obtain();
        } else {
            c21406618jFObtain = null;
        }
        this.C = c21406618jFObtain;
        if (c21406618jFObtain != null) {
            c21406618jFObtain.LIZ(this.f9145O);
        }
    }

    public final void LJJLIIIJJIZ() {
        if (this.G) {
            ViewGroup viewGroup = this.f9145O;
            if (viewGroup != null) {
                viewGroup.setClickable(false);
            }
            InterfaceC21407218jL interfaceC21407218jL = this.C;
            if (interfaceC21407218jL != null) {
                interfaceC21407218jL.stop();
            }
            InterfaceC21407218jL interfaceC21407218jL2 = this.C;
            if (interfaceC21407218jL2 != null) {
                interfaceC21407218jL2.LIZJ(this.f9145O);
            }
            InterfaceC21407218jL interfaceC21407218jL3 = this.C;
            if (interfaceC21407218jL3 != null) {
                interfaceC21407218jL3.cancel();
            }
            InterfaceC21407218jL interfaceC21407218jL4 = this.C;
            if (interfaceC21407218jL4 != null) {
                interfaceC21407218jL4.reset();
            }
            this.G = false;
            Pair[] pairArr = new Pair[2];
            String str = this.F;
            if (str == null) {
                str = "";
            }
            pairArr[0] = TuplesKt.to("video_url", str);
            pairArr[1] = TuplesKt.to("is_fullscreen", Boolean.valueOf(this.I));
            LJJLIIIJL("feed_ad_alpha_video_player_dismiss", MapsKt__MapsKt.mutableMapOf(pairArr));
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        C1673830tYA<C929260aBF> c1673830tYA;
        C1673830tYA<C951810alc> c1673830tYA2;
        super.LJJJJL();
        C1568270qnu c1568270qnu = this.A;
        if (c1568270qnu != null) {
            c1568270qnu.d.removeObserver(this.S);
            c1568270qnu.e.removeObserver(this.T);
        }
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA2 = adFeedPlayerVM.i) != null) {
            c1673830tYA2.removeObserver(this.V);
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.j) != null) {
            c1673830tYA.removeObserver(this.U);
        }
        ViewGroup viewGroup5 = this.f9145O;
        if (viewGroup5 != null) {
            viewGroup5.setClickable(false);
        }
        ViewParent parent = null;
        if (this.I) {
            ViewGroup viewGroup6 = this.f9145O;
            if (viewGroup6 != null && viewGroup6.getParent() != null) {
                ViewGroup viewGroup7 = this.f9145O;
                if (viewGroup7 != null) {
                    parent = viewGroup7.getParent();
                }
                if (Intrinsics.areEqual(parent, this.L) && (viewGroup4 = this.L) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup4, this.f9145O);
                }
            }
            ViewGroup viewGroup8 = this.M;
            if (viewGroup8 != null) {
                LayoutParamExtensionsKt.LJIIIZ(viewGroup8, 17);
                LayoutParamExtensionsKt.LJIIJJI(viewGroup8, 0);
                viewGroup8.invalidate();
            }
            if (this.H > 0 && (viewGroup2 = this.M) != null && viewGroup2.getChildCount() > 0 && (viewGroup3 = this.M) != null) {
                Iterator<View> it = new C824800WHb(viewGroup3).iterator();
                while (true) {
                    C824790WHa c824790WHa = (C824790WHa) it;
                    if (c824790WHa.hasNext()) {
                        View view = (View) c824790WHa.next();
                        view.getLayoutParams().height = this.H;
                        view.invalidate();
                    } else {
                        return;
                    }
                }
            }
        } else {
            ViewGroup viewGroup9 = this.f9145O;
            if (viewGroup9 != null && viewGroup9.getParent() != null) {
                ViewGroup viewGroup10 = this.f9145O;
                if (viewGroup10 != null) {
                    parent = viewGroup10.getParent();
                }
                if (Intrinsics.areEqual(parent, this.N) && (viewGroup = this.N) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.f9145O);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        AwemeRawAd awemeRawAdLIZIZ;
        C1568270qnu c1568270qnu;
        boolean zIsRealFullScreen;
        List<AlphaVideoPlayable> alphaVideoResource;
        ViewGroup viewGroup;
        View viewFindViewById;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        Activity activity;
        Activity activity2;
        Activity activity3;
        C1673830tYA<C929260aBF> c1673830tYA;
        C1673830tYA<C951810alc> c1673830tYA2;
        super.LJJIJLIJ();
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            this.D = C1690690tzM.LIZJ();
            Fragment fragment = this.a.getFragment();
            if (fragment == null) {
                return;
            }
            ViewGroup viewGroup4 = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1568270qnu = (C1568270qnu) viewModelProviderLIZ.get(C1568270qnu.class);
            } else {
                c1568270qnu = null;
            }
            this.A = c1568270qnu;
            int height = 0;
            if (c1568270qnu != null) {
                c1568270qnu.d.observe(fragment, this.S, false);
                c1568270qnu.e.observe(fragment, this.T, false);
            }
            AdFeedPlayerVM adFeedPlayerVM = this.d;
            if (adFeedPlayerVM != null && (c1673830tYA2 = adFeedPlayerVM.i) != null) {
                c1673830tYA2.observe(fragment, this.V, false);
            }
            C1673740tY1 c1673740tY1 = this.b;
            if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.j) != null) {
                c1673830tYA.observe(fragment, this.U, false);
            }
            FeedAdPreloadData feedAdPreloadData = awemeRawAdLIZIZ.getFeedAdPreloadData();
            if (feedAdPreloadData != null) {
                zIsRealFullScreen = feedAdPreloadData.isRealFullScreen();
            } else {
                zIsRealFullScreen = false;
            }
            this.I = zIsRealFullScreen;
            FeedAdPreloadData feedAdPreloadData2 = awemeRawAdLIZIZ.getFeedAdPreloadData();
            if (feedAdPreloadData2 != null) {
                alphaVideoResource = feedAdPreloadData2.getAlphaVideoResource();
            } else {
                alphaVideoResource = null;
            }
            this.P = alphaVideoResource;
            if (this.I) {
                Context context = this.a.getContext();
                if ((context instanceof Activity) && (activity3 = (Activity) context) != null) {
                    viewFindViewById = activity3.findViewById(R.id._00y_res_0x7f0aafb6);
                } else {
                    viewFindViewById = null;
                }
                this.f9144J = viewFindViewById;
                Context context2 = this.a.getContext();
                if ((context2 instanceof Activity) && (activity2 = (Activity) context2) != null) {
                    viewGroup2 = (ViewGroup) activity2.findViewById(R.id.b_b_res_0x7f0a12fa);
                } else {
                    viewGroup2 = null;
                }
                this.K = viewGroup2;
                Context context3 = this.a.getContext();
                if ((context3 instanceof Activity) && (activity = (Activity) context3) != null) {
                    viewGroup4 = (ViewGroup) activity.findViewById(R.id.qd__res_0x7f0a6d04);
                }
                this.L = viewGroup4;
                this.M = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.pr2);
                View view = this.f9144J;
                if (view != null) {
                    height = view.getHeight();
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.topMargin = height;
                FrameLayout frameLayout = new FrameLayout(this.a.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
                this.f9145O = frameLayout;
                if (frameLayout.getParent() == null && (viewGroup3 = this.L) != null) {
                    viewGroup3.addView(this.f9145O);
                }
                ViewGroup viewGroup5 = this.f9145O;
                if (viewGroup5 != null) {
                    viewGroup5.invalidate();
                }
                this.R.post(new Runnable() { // from class: X.18h2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int height2;
                        ViewGroup viewGroup6;
                        ViewGroup viewGroup7;
                        int height3;
                        int height4;
                        AdLoki3DVideoComponent adLoki3DVideoComponent = this.a;
                        ViewGroup viewGroup8 = adLoki3DVideoComponent.M;
                        if (viewGroup8 != null) {
                            height2 = viewGroup8.getHeight();
                        } else {
                            height2 = 0;
                        }
                        adLoki3DVideoComponent.H = height2;
                        AdLoki3DVideoComponent adLoki3DVideoComponent2 = this.a;
                        ViewGroup viewGroup9 = adLoki3DVideoComponent2.M;
                        if (viewGroup9 != null) {
                            LayoutParamExtensionsKt.LJIIIZ(viewGroup9, 48);
                            ViewGroup viewGroup10 = adLoki3DVideoComponent2.K;
                            if (viewGroup10 != null) {
                                height4 = viewGroup10.getHeight();
                            } else {
                                height4 = 0;
                            }
                            LayoutParamExtensionsKt.LJIIJJI(viewGroup9, -height4);
                            viewGroup9.invalidate();
                        }
                        AdLoki3DVideoComponent adLoki3DVideoComponent3 = this.a;
                        if (adLoki3DVideoComponent3.H > 0 && (viewGroup6 = adLoki3DVideoComponent3.M) != null && viewGroup6.getChildCount() > 0 && (viewGroup7 = this.a.M) != null) {
                            Iterator<View> it = new C641302Vk(viewGroup7).iterator();
                            while (it.hasNext()) {
                                View next = it.next();
                                AdLoki3DVideoComponent adLoki3DVideoComponent4 = this.a;
                                ViewGroup.LayoutParams layoutParams2 = next.getLayoutParams();
                                int i = adLoki3DVideoComponent4.H;
                                ViewGroup viewGroup11 = adLoki3DVideoComponent4.K;
                                if (viewGroup11 != null) {
                                    height3 = viewGroup11.getHeight();
                                } else {
                                    height3 = 0;
                                }
                                layoutParams2.height = i + height3;
                                next.invalidate();
                            }
                        }
                    }
                });
            } else {
                this.N = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.ig_);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                FrameLayout frameLayout2 = new FrameLayout(this.a.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams2);
                this.f9145O = frameLayout2;
                if (frameLayout2.getParent() == null && (viewGroup = this.N) != null) {
                    viewGroup.addView(this.f9145O);
                }
                ViewGroup viewGroup6 = this.f9145O;
                if (viewGroup6 != null) {
                    viewGroup6.invalidate();
                }
            }
            if (this.B == null) {
                this.B = AdFeed3dVideoServiceImpl.LJFF().LIZJ(this.a.getContext(), this.a.getFragment(), this.f9145O);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        String aid;
        super.LJJJJI(str);
        this.E = str;
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            this.R.sendEmptyMessageDelayed(0, 50L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.18h1] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.18h0] */
    public AdLoki3DVideoComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.Q = new ArrayList<>();
        this.R = provider.LJIIIIZZ(0, new ALambdaS928S0100000_44(this, 67));
        this.S = new AObjectS181S0100000_44(this, 98);
        this.T = new AObjectS181S0100000_44(this, 100);
        this.U = new AObjectS181S0100000_44(this, 101);
        this.V = new AObjectS181S0100000_44(this, 99);
        this.W = new InterfaceC21407118jK() { // from class: X.18h0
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
                ViewGroup viewGroup = this.LIZ.f9145O;
                if (viewGroup != null) {
                    viewGroup.setClickable(true);
                }
                AdLoki3DVideoComponent adLoki3DVideoComponent = this.LIZ;
                Pair[] pairArr = new Pair[3];
                String str = adLoki3DVideoComponent.F;
                if (str == null) {
                    str = "";
                }
                pairArr[0] = TuplesKt.to("video_url", str);
                pairArr[1] = TuplesKt.to("is_fullscreen", Boolean.valueOf(this.LIZ.I));
                pairArr[2] = TuplesKt.to("show", Boolean.TRUE);
                adLoki3DVideoComponent.LJJLIIIJL("feed_ad_alpha_video_show_result", MapsKt__MapsKt.mutableMapOf(pairArr));
                C1673740tY1 c1673740tY1 = this.LIZ.b;
                if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.j) != null && (value = c1673830tYA.getValue()) != null && !value.LIZ) {
                    this.LIZ.LJJLIIIJJIZ();
                }
            }
        };
        this.f9146X = new InterfaceC21406918jI() { // from class: X.18h1
            @Override // X.InterfaceC21406918jI
            public final void LIZIZ(Exception exc, String str) {
            }

            @Override // X.InterfaceC21406918jI
            public final /* synthetic */ void LIZJ(Map map) {
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZ(int i, int i2, String str, String str2, boolean z) {
                if (!z) {
                    this.LIZ.LJJLIIIJJIZ();
                    AdLoki3DVideoComponent adLoki3DVideoComponent = this.LIZ;
                    Pair[] pairArr = new Pair[3];
                    String str3 = adLoki3DVideoComponent.F;
                    if (str3 == null) {
                        str3 = "";
                    }
                    pairArr[0] = TuplesKt.to("video_url", str3);
                    pairArr[1] = TuplesKt.to("is_fullscreen", Boolean.valueOf(this.LIZ.I));
                    pairArr[2] = TuplesKt.to("show", Boolean.FALSE);
                    adLoki3DVideoComponent.LJJLIIIJL("feed_ad_alpha_video_show_result", MapsKt__MapsKt.mutableMapOf(pairArr));
                }
            }
        };
    }

    public final void LJJLIIIJL(String str, Map<String, ? extends Object> map) {
        AwemeRawAd awemeRawAdLIZIZ;
        String string;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            Long groupId = awemeRawAdLIZIZ.getGroupId();
            if (groupId == null || (string = groupId.toString()) == null) {
                string = "";
            }
            C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", str, creativeIdStr, logExtra, string, null);
            c19818112ZcLIZ.LIZLLL("fs_lynx", "refer");
            c19818112ZcLIZ.LIZ(map);
            c19818112ZcLIZ.LJIIIZ();
        }
    }
}
