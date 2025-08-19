package com.ss.android.ugc.aweme.ad.feed.feedback;

import X.AbstractAnimationAnimationListenerC21540319Bm;
import X.AbstractC1518490pVc;
import X.C0XNL;
import X.C1561650qdE;
import X.C19818112Zc;
import X.C19BY;
import X.C619150OAc;
import X.C823730WCy;
import X.InterfaceC1092580eQf;
import X.InterfaceC848470XAc;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.feedback.AdFeedbackManager;
import com.ss.android.ugc.aweme.ad.feed.feedback.AdFeedbackManagerV3;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdFeedbackManager implements InterfaceC1092580eQf {
    public static final String K;
    public boolean A;
    public boolean B;
    public final ViewGroup C;
    public final View D;
    public final View E;
    public final View F;
    public final View G;
    public boolean H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public int f8488J;
    public final View a;
    public final AwemeRawAd b;
    public final String c;
    public final ViewGroup d;
    public final ViewGroup e;
    public FrameLayout f;
    public GridView g;
    public GridView h;
    public C19BY i;
    public C19BY j;
    public ViewGroup k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f8489m;
    public DmtTextView n;
    public DmtTextView o;
    public ImageView p;
    public ImageView q;
    public Button r;
    public final List<AdFeedbackTag> s;

    /* renamed from: t, reason: collision with root package name */
    public final List<AdFeedbackTag> f8490t;
    public AdFeedbackTag u;
    public View v;
    public int w;
    public final Context x;
    public final int y;
    public boolean z;

    public final String LJFF() {
        if (this.I.length() == 0) {
            return "long_press";
        }
        if (Intrinsics.areEqual(this.I, "more_button")) {
            return "share_sign";
        }
        return this.I;
    }

    @Override // X.InterfaceC1092580eQf
    public final void LLJI() {
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", this.b, "othershow", null);
        c19818112ZcLJ.LIZLLL(LJFF(), "refer");
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // X.InterfaceC1092580eQf
    public final boolean T0() {
        AwemeRawAd awemeRawAd = this.b;
        if (awemeRawAd == null) {
            return false;
        }
        if ((awemeRawAd.getAdFeedbackPanelStyle() != 1 && awemeRawAd.getAdFeedbackPanelStyle() != 5) || !AwemeRawAdExtensions.getHasAdFeedbackTags(awemeRawAd)) {
            return false;
        }
        return true;
    }

    static {
        String str = AppContextManager.getApiHost().API_HOST_I_SNSSDK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("/api/ad/v1/dislike/?feedback_type=2");
        K = StringBuilderCache.release(sb2);
    }

    public final void LJIIJ() {
        if (this.A && this.B) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
            this.d.addView(this.e);
            this.d.setAlpha(1.0f);
            this.z = false;
            this.A = false;
            this.B = false;
        }
    }

    public final void LIZIZ() {
        GridView gridView = null;
        LJIILIIL(null);
        this.v = null;
        this.d.setAlpha(0.0f);
        this.z = true;
        int i = this.w;
        if (i != 1) {
            if (i == 2) {
                View view = this.F;
                if (view != null) {
                    view.setVisibility(4);
                }
                ViewGroup viewGroup = this.k;
                if (viewGroup != null) {
                    viewGroup.setBackground(this.x.getResources().getDrawable(R.drawable.__res_0x7f0812aa));
                }
                ViewGroup viewGroup2 = this.l;
                if (viewGroup2 != null) {
                    viewGroup2.setBackground(this.x.getResources().getDrawable(R.drawable.__res_0x7f0812ab));
                }
                AwemeRawAd awemeRawAd = this.b;
                if (awemeRawAd != null && awemeRawAd.getAdFeedbackPanelStyle() == 5) {
                    DmtTextView dmtTextView = this.f8489m;
                    if (dmtTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvDesc");
                        dmtTextView = null;
                    }
                    dmtTextView.setText(this.x.getResources().getString(R.string.__res_0x7f111985));
                } else {
                    DmtTextView dmtTextView2 = this.f8489m;
                    if (dmtTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvDesc");
                        dmtTextView2 = null;
                    }
                    dmtTextView2.setText(this.x.getResources().getString(R.string.__res_0x7f111984));
                }
                int iLJI = LJI(this.d);
                FrameLayout frameLayout = this.f;
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFlFeedbackTags");
                    frameLayout = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                FrameLayout frameLayout2 = this.f;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFlFeedbackTags");
                    frameLayout2 = null;
                }
                GridView gridView2 = this.h;
                if (gridView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNegativeGridView");
                } else {
                    gridView = gridView2;
                }
                frameLayout2.addView(gridView);
                LIZJ(iLJI, LJI(this.e), new Runnable() { // from class: X.19Bk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view2 = this.a.E;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                    }
                });
                return;
            }
            return;
        }
        View view2 = this.E;
        if (view2 != null) {
            view2.setVisibility(4);
        }
        ViewGroup viewGroup3 = this.k;
        if (viewGroup3 != null) {
            viewGroup3.setBackground(this.x.getResources().getDrawable(R.drawable.__res_0x7f0812ab));
        }
        ViewGroup viewGroup4 = this.l;
        if (viewGroup4 != null) {
            viewGroup4.setBackground(this.x.getResources().getDrawable(R.drawable.__res_0x7f0812aa));
        }
        AwemeRawAd awemeRawAd2 = this.b;
        if (awemeRawAd2 != null && awemeRawAd2.getAdFeedbackPanelStyle() == 5) {
            DmtTextView dmtTextView3 = this.f8489m;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDesc");
                dmtTextView3 = null;
            }
            dmtTextView3.setText(this.x.getResources().getString(R.string.__res_0x7f111987));
        } else {
            DmtTextView dmtTextView4 = this.f8489m;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDesc");
                dmtTextView4 = null;
            }
            dmtTextView4.setText(this.x.getResources().getString(R.string.__res_0x7f111986));
        }
        int iLJI2 = LJI(this.d);
        FrameLayout frameLayout3 = this.f;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFlFeedbackTags");
            frameLayout3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout3);
        FrameLayout frameLayout4 = this.f;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFlFeedbackTags");
            frameLayout4 = null;
        }
        GridView gridView3 = this.g;
        if (gridView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPositiveGridView");
        } else {
            gridView = gridView3;
        }
        frameLayout4.addView(gridView);
        LIZJ(iLJI2, LJI(this.e), new Runnable() { // from class: X.19Bl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view3 = this.a.F;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
            }
        });
    }

    public final void LJIIJJI(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (enterMethod.length() == 0) {
            this.I = "long_press";
        } else {
            this.I = enterMethod;
        }
    }

    public final int LJI(View view) {
        if (view == null) {
            return 0;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(this.d.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
        return view.getMeasuredHeight();
    }

    public final String LJII(boolean z) {
        if (this.I.length() != 0 && !Intrinsics.areEqual(this.I, "long_press")) {
            if (z) {
                return "feelgood_sharesign";
            }
            return "dislike_sharesign";
        }
        if (z) {
            return "feelgood_longpress";
        }
        return "dislike_longpress";
    }

    public final void LJIIIIZZ(String str) {
        HashMap map = new HashMap();
        map.put("enter_method", LJFF());
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", this.b, "otherclick", null);
        c19818112ZcLJ.LIZLLL(str, "refer");
        c19818112ZcLJ.LIZLLL(GsonProtectorUtils.toJson(new Gson(), map), "ad_extra_data");
        c19818112ZcLJ.LJIIIZ();
    }

    public final void LJIIL(int i) {
        this.w = i;
        AwemeRawAd awemeRawAd = this.b;
        if (awemeRawAd != null && awemeRawAd.getAdFeedbackPanelStyle() == 5) {
            AdFeedbackManagerV3 adFeedbackManagerV3 = AdFeedbackManagerV3.LIZ;
            int i2 = this.w;
            String str = this.I;
            String str2 = this.c;
            if (str2 == null) {
                str2 = "";
            }
            AwemeRawAd awemeRawAd2 = this.b;
            adFeedbackManagerV3.getClass();
            AdFeedbackManagerV3.LJFF(i2, str, str2, awemeRawAd2);
        }
    }

    public final void LJIILIIL(AdFeedbackTag adFeedbackTag) {
        this.u = adFeedbackTag;
        AwemeRawAd awemeRawAd = this.b;
        if (awemeRawAd != null && awemeRawAd.getAdFeedbackPanelStyle() == 5) {
            AdFeedbackManagerV3 adFeedbackManagerV3 = AdFeedbackManagerV3.LIZ;
            AdFeedbackTag adFeedbackTag2 = this.u;
            String str = this.I;
            String str2 = this.c;
            if (str2 == null) {
                str2 = "";
            }
            AwemeRawAd awemeRawAd2 = this.b;
            adFeedbackManagerV3.getClass();
            AdFeedbackManagerV3.LJI(adFeedbackTag2, str, str2, awemeRawAd2);
        }
    }

    public final void LJ(boolean z) {
        int i;
        this.H = true;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        LJIIL(i);
        this.z = true;
        C619150OAc.LIZ(this.x, this.G);
        C619150OAc.LIZ(this.x, this.D);
        if (z) {
            AwemeRawAd awemeRawAd = this.b;
            if (awemeRawAd != null && awemeRawAd.getAdFeedbackPanelStyle() == 1) {
                View view = this.F;
                if (view != null) {
                    view.setVisibility(0);
                }
            } else {
                View view2 = this.E;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
            ViewGroup viewGroup = this.k;
            if (viewGroup != null) {
                viewGroup.setBackground(this.x.getResources().getDrawable(R.drawable.__res_0x7f0812ab));
            }
            ViewGroup viewGroup2 = this.l;
            if (viewGroup2 != null) {
                viewGroup2.setBackground(this.x.getResources().getDrawable(R.drawable.__res_0x7f0812aa));
            }
            AwemeRawAd awemeRawAd2 = this.b;
            if (awemeRawAd2 != null && awemeRawAd2.getAdFeedbackPanelStyle() == 5) {
                DmtTextView dmtTextView = this.f8489m;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDesc");
                    dmtTextView = null;
                }
                dmtTextView.setText(this.x.getResources().getString(R.string.__res_0x7f111987));
            } else {
                DmtTextView dmtTextView2 = this.f8489m;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDesc");
                    dmtTextView2 = null;
                }
                dmtTextView2.setText(this.x.getResources().getString(R.string.__res_0x7f111986));
            }
            GridView gridView = this.g;
            if (gridView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPositiveGridView");
                gridView = null;
            }
            if (gridView.getParent() == null) {
                FrameLayout frameLayout = this.f;
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFlFeedbackTags");
                    frameLayout = null;
                }
                GridView gridView2 = this.g;
                if (gridView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPositiveGridView");
                    gridView2 = null;
                }
                frameLayout.addView(gridView2);
            }
        } else {
            AwemeRawAd awemeRawAd3 = this.b;
            if (awemeRawAd3 != null && awemeRawAd3.getAdFeedbackPanelStyle() == 1) {
                View view3 = this.E;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
            } else {
                View view4 = this.F;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
            }
            ViewGroup viewGroup3 = this.l;
            if (viewGroup3 != null) {
                viewGroup3.setBackground(this.x.getResources().getDrawable(R.drawable.__res_0x7f0812ab));
            }
            ViewGroup viewGroup4 = this.k;
            if (viewGroup4 != null) {
                viewGroup4.setBackground(this.x.getResources().getDrawable(R.drawable.__res_0x7f0812aa));
            }
            AwemeRawAd awemeRawAd4 = this.b;
            if (awemeRawAd4 != null && awemeRawAd4.getAdFeedbackPanelStyle() == 5) {
                DmtTextView dmtTextView3 = this.f8489m;
                if (dmtTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDesc");
                    dmtTextView3 = null;
                }
                dmtTextView3.setText(this.x.getResources().getString(R.string.__res_0x7f111985));
            } else {
                DmtTextView dmtTextView4 = this.f8489m;
                if (dmtTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDesc");
                    dmtTextView4 = null;
                }
                dmtTextView4.setText(this.x.getResources().getString(R.string.__res_0x7f111984));
            }
            GridView gridView3 = this.h;
            if (gridView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNegativeGridView");
                gridView3 = null;
            }
            if (gridView3.getParent() == null) {
                FrameLayout frameLayout2 = this.f;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFlFeedbackTags");
                    frameLayout2 = null;
                }
                GridView gridView4 = this.h;
                if (gridView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNegativeGridView");
                    gridView4 = null;
                }
                frameLayout2.addView(gridView4);
            }
        }
        this.d.setAlpha(1.0f);
        if (this.e.getParent() == null) {
            this.d.addView(this.e);
        }
        int iLJI = LJI(this.e);
        int height = this.y - this.a.getHeight();
        if (height >= iLJI) {
            LIZ(this.d, iLJI, iLJI, null);
        } else {
            this.f8488J = iLJI - height;
            LIZ(this.d, height, iLJI, null);
        }
    }

    @Override // X.InterfaceC1092580eQf
    public final void V(final InterfaceC848470XAc adFeedbackCallback) {
        AwemeRawAd awemeRawAd;
        float f;
        Integer numValueOf;
        List<AdFeedbackTag> adFeedbackTags;
        Intrinsics.checkNotNullParameter(adFeedbackCallback, "adFeedbackCallback");
        AwemeRawAd awemeRawAd2 = this.b;
        if (awemeRawAd2 != null && (adFeedbackTags = awemeRawAd2.getAdFeedbackTags()) != null) {
            for (AdFeedbackTag adFeedbackTag : adFeedbackTags) {
                if (adFeedbackTag.isPositive()) {
                    ((ArrayList) this.s).add(adFeedbackTag);
                } else {
                    ((ArrayList) this.f8490t).add(adFeedbackTag);
                }
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id._2rj_res_0x7f0abacf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.o = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id._2zc_res_0x7f0abc0b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.n = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.m_t_res_0x7f0a5949);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.q = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.nc7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.p = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.l = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.po7);
        this.k = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.pm6);
        ImageView imageView = this.p;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivNegative");
            imageView = null;
        }
        imageView.setImageResource(R.drawable.__res_0x7f081283);
        DmtTextView dmtTextView = this.n;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNegative");
            dmtTextView = null;
        }
        dmtTextView.setText(R.string.__res_0x7f111989);
        ImageView imageView2 = this.q;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPositive");
            imageView2 = null;
        }
        imageView2.setImageResource(R.drawable.__res_0x7f081284);
        DmtTextView dmtTextView2 = this.o;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPositive");
            dmtTextView2 = null;
        }
        dmtTextView2.setText(R.string.__res_0x7f11198a);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f8489m = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.zz5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.r = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.blr);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.x);
        FrameLayout frameLayout = this.f;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFlFeedbackTags");
            frameLayout = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d07c9, frameLayout, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.GridView");
        this.g = (GridView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.i = new C19BY(this.x, this.s);
        GridView gridView = this.g;
        if (gridView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPositiveGridView");
            gridView = null;
        }
        C19BY c19by = this.i;
        if (c19by == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPositiveAdapter");
            c19by = null;
        }
        gridView.setAdapter((ListAdapter) c19by);
        GridView gridView2 = this.g;
        if (gridView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPositiveGridView");
            gridView2 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(gridView2, new C823730WCy(new AdapterView.OnItemClickListener() { // from class: X.19Bh
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                Context applicationContext;
                C19BY c19by2 = this.a.i;
                if (c19by2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPositiveAdapter");
                    c19by2 = null;
                }
                AdFeedbackTag adFeedbackTag2 = c19by2.b.get(i);
                if (view != null && adFeedbackTag2 != null) {
                    this.a.LIZLLL((DmtTextView) view, true);
                    View view2 = this.a.v;
                    if (view2 != null && !Intrinsics.areEqual(view2, view)) {
                        AdFeedbackManager adFeedbackManager = this.a;
                        adFeedbackManager.LIZLLL((DmtTextView) adFeedbackManager.v, false);
                    }
                    this.a.LJIILIIL(adFeedbackTag2);
                    AwemeRawAd awemeRawAd3 = this.a.b;
                    if (awemeRawAd3 != null && awemeRawAd3.getAdFeedbackPanelStyle() == 1) {
                        AdFeedbackManager adFeedbackManager2 = this.a;
                        String id = adFeedbackTag2.getId();
                        String str = "";
                        if (id == null) {
                            id = "";
                        }
                        String name = adFeedbackTag2.getName();
                        if (name != null) {
                            str = name;
                        }
                        adFeedbackManager2.LJIIIZ(id, str, true);
                    }
                    AwemeRawAd awemeRawAd4 = this.a.b;
                    if (awemeRawAd4 != null && awemeRawAd4.getAdFeedbackPanelStyle() == 5) {
                        InterfaceC848470XAc interfaceC848470XAc = adFeedbackCallback;
                        if (interfaceC848470XAc != null) {
                            interfaceC848470XAc.LIZIZ();
                        }
                        AppMonitor appMonitor = AppMonitor.INSTANCE;
                        if (appMonitor.getCurrentActivity() != null) {
                            applicationContext = appMonitor.getCurrentActivity();
                        } else {
                            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        }
                        DmtToast.makeNeutralToast(applicationContext, R.string.__res_0x7f111993).show();
                    }
                }
                this.a.v = view;
            }
        }));
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(this.x);
        FrameLayout frameLayout2 = this.f;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFlFeedbackTags");
            frameLayout2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom2, R.layout.__res_0x7f0d07c9, frameLayout2, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "null cannot be cast to non-null type android.widget.GridView");
        this.h = (GridView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        this.j = new C19BY(this.x, this.f8490t);
        GridView gridView3 = this.h;
        if (gridView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNegativeGridView");
            gridView3 = null;
        }
        C19BY c19by2 = this.j;
        if (c19by2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNegativeAdapter");
            c19by2 = null;
        }
        gridView3.setAdapter((ListAdapter) c19by2);
        GridView gridView4 = this.h;
        if (gridView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNegativeGridView");
            gridView4 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(gridView4, new C823730WCy(new AdapterView.OnItemClickListener() { // from class: X.19Bg
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                Context applicationContext;
                C19BY c19by3 = this.a.j;
                if (c19by3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNegativeAdapter");
                    c19by3 = null;
                }
                AdFeedbackTag adFeedbackTag2 = c19by3.b.get(i);
                if (view != null && adFeedbackTag2 != null) {
                    boolean z = true;
                    this.a.LIZLLL((DmtTextView) view, true);
                    View view2 = this.a.v;
                    if (view2 != null && !Intrinsics.areEqual(view2, view)) {
                        AdFeedbackManager adFeedbackManager = this.a;
                        adFeedbackManager.LIZLLL((DmtTextView) adFeedbackManager.v, false);
                    }
                    this.a.LJIILIIL(adFeedbackTag2);
                    AwemeRawAd awemeRawAd3 = this.a.b;
                    if (awemeRawAd3 != null && awemeRawAd3.getAdFeedbackPanelStyle() == 1) {
                        AdFeedbackManager adFeedbackManager2 = this.a;
                        String id = adFeedbackTag2.getId();
                        String str = "";
                        if (id == null) {
                            id = "";
                        }
                        String name = adFeedbackTag2.getName();
                        if (name != null) {
                            str = name;
                        }
                        adFeedbackManager2.LJIIIZ(id, str, false);
                    }
                    AwemeRawAd awemeRawAd4 = this.a.b;
                    if (awemeRawAd4 != null && awemeRawAd4.getAdFeedbackPanelStyle() == 5) {
                        AdFeedbackManagerV3.LIZ.getClass();
                        AdFeedbackManagerV3.LIZJ();
                        InterfaceC848470XAc interfaceC848470XAc = adFeedbackCallback;
                        if (interfaceC848470XAc != null) {
                            if (this.a.w != 1) {
                                z = false;
                            }
                            interfaceC848470XAc.LIZ(z);
                        }
                        AppMonitor appMonitor = AppMonitor.INSTANCE;
                        if (appMonitor.getCurrentActivity() != null) {
                            applicationContext = appMonitor.getCurrentActivity();
                        } else {
                            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        }
                        DmtToast.makeNeutralToast(applicationContext, R.string.__res_0x7f11198f).show();
                    }
                }
                this.a.v = view;
            }
        }));
        ViewGroup viewGroup = this.k;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS57S0100000_20(this, 60));
        }
        ViewGroup viewGroup2 = this.l;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.ad.feed.feedback.AdFeedbackManager$showAdFeedback$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AdFeedbackManager$showAdFeedback$2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AdFeedbackManager$showAdFeedback$2 adFeedbackManager$showAdFeedback$2, View view) {
                    String creativeIdStr;
                    adFeedbackManager$showAdFeedback$2.getClass();
                    IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                    AwemeRawAd awemeRawAd3 = adFeedbackManager$showAdFeedback$2.a.b;
                    String simpleName = null;
                    if (awemeRawAd3 != null) {
                        creativeIdStr = awemeRawAd3.getCreativeIdStr();
                    } else {
                        creativeIdStr = null;
                    }
                    Aweme awemeLJIIJJI = iAwemeServiceLJIJI.LJIIJJI(creativeIdStr);
                    IAdHintPersonalRecommendService iAdHintPersonalRecommendServiceLJ = AdHintPersonalRecommendService.LJ();
                    if (iAdHintPersonalRecommendServiceLJ.LIZIZ(awemeLJIIJJI)) {
                        adFeedbackCallback.LIZIZ();
                        iAdHintPersonalRecommendServiceLJ.LIZLLL(awemeLJIIJJI, new ALambdaS888S0100000_4(awemeLJIIJJI, 128));
                    } else {
                        AdFeedbackManager adFeedbackManager = adFeedbackManager$showAdFeedback$2.a;
                        if (!adFeedbackManager.H) {
                            adFeedbackManager.LJ(false);
                        } else if (!adFeedbackManager.z && adFeedbackManager.w != 2) {
                            adFeedbackManager.LJIIL(2);
                            adFeedbackManager$showAdFeedback$2.a.LIZIZ();
                        }
                    }
                    AdFeedbackManager adFeedbackManager2 = adFeedbackManager$showAdFeedback$2.a;
                    adFeedbackManager2.LJIIIIZZ(adFeedbackManager2.LJII(false));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(adFeedbackManager$showAdFeedback$2.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.fee2.AdFeedbackManager$showAdFeedback$2", "com_ss_android_ugc_aweme_ad_feed_feedback_AdFeedbackManager$showAdFeedback$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        AwemeRawAd awemeRawAd3 = this.b;
        if (awemeRawAd3 != null && awemeRawAd3.getAdFeedbackPanelStyle() == 5) {
            Button button = this.r;
            if (button != null) {
                button.setVisibility(8);
            }
        } else {
            Button button2 = this.r;
            if (button2 != null) {
                button2.setVisibility(0);
            }
        }
        Button button3 = this.r;
        if (button3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, new ACListenerS33S0200000_20(adFeedbackCallback, this, 27));
        }
        int i = this.a.getLayoutParams().height;
        IntRange intRange = new IntRange(1, 2);
        AwemeRawAd awemeRawAd4 = this.b;
        if ((awemeRawAd4 != null && (numValueOf = Integer.valueOf(awemeRawAd4.getAdFeedbackPanelStyle())) != null && intRange.contains(numValueOf.intValue())) || ((awemeRawAd = this.b) != null && awemeRawAd.getAdFeedbackPanelStyle() == 5)) {
            f = 56.0f;
        } else {
            f = 148.0f;
        }
        int iDip2Px = i + ((int) UIUtils.dip2Px(this.x, f + 18.0f));
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = Math.min(iDip2Px, this.y);
        }
        this.a.requestLayout();
        this.C.setVisibility(0);
    }

    public final void LIZLLL(DmtTextView dmtTextView, boolean z) {
        if (dmtTextView == null) {
            return;
        }
        if (z) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.x.getResources(), R.color.__res_0x7f060941));
            dmtTextView.setBackgroundResource(R.drawable.__res_0x7f0812af);
        } else {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.x.getResources(), R.color.__res_0x7f060750));
            dmtTextView.setBackgroundResource(R.drawable.__res_0x7f0812ae);
        }
    }

    @Override // X.InterfaceC1092580eQf
    public final String LLLZL(AwemeRawAd awemeRawAd, String enterMethod) throws JSONException {
        int i;
        String id;
        String name;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (awemeRawAd == null) {
            return "";
        }
        AdFeedbackTag adFeedbackTag = this.u;
        if (adFeedbackTag != null && adFeedbackTag.isPositive()) {
            i = 1;
        } else {
            i = 0;
        }
        if (i == 0) {
            SplashAdServices.getSplashAdService().LJJIIZ(awemeRawAd, "draw_ad", "topview_splash_dislike", null, null);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tag", "draw_ad");
        jSONObject.put("enter_method", LJFF());
        jSONObject.put("refer", LJFF());
        jSONObject.put("ad_id", awemeRawAd.getAdId());
        jSONObject.put("creative_id", awemeRawAd.getCreativeId());
        String[] strArr = new String[1];
        AdFeedbackTag adFeedbackTag2 = this.u;
        if (adFeedbackTag2 == null || (id = adFeedbackTag2.getId()) == null) {
            id = "";
        }
        strArr[0] = id;
        jSONObject.put("dislike_id", CollectionsKt__CollectionsKt.arrayListOf(strArr));
        AdFeedbackTag adFeedbackTag3 = this.u;
        if (adFeedbackTag3 == null || (name = adFeedbackTag3.getName()) == null) {
            name = "";
        }
        jSONObject.put("dislike_name", name);
        jSONObject.put("log_extra", awemeRawAd.getLogExtra());
        jSONObject.put("dislike_ad_type", this.c);
        jSONObject.put("is_positive", i);
        try {
            C1561650qdE c1561650qdE = new C1561650qdE(K);
            c1561650qdE.LJFF = "application/json";
            c1561650qdE.LIZJ = true;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            c1561650qdE.LJ = bytes;
            AbstractC1518490pVc abstractC1518490pVcLIZIZ = c1561650qdE.LIZIZ();
            if (abstractC1518490pVcLIZIZ != null) {
                return abstractC1518490pVcLIZIZ.LJ();
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.fee2.adf4", "readfee", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public final void LIZJ(int i, int i2, Runnable runnable) {
        int i3 = i2 - i;
        int height = this.y - this.a.getHeight();
        if (i3 < 0) {
            LIZ(this.d, Math.min(0, this.f8488J + i3), i3, runnable);
            this.f8488J = 0;
        } else if (height >= i3) {
            LIZ(this.d, i3, i3, runnable);
        } else {
            this.f8488J = i3 - height;
            LIZ(this.d, height, i3, runnable);
        }
    }

    public final void LJIIIZ(String str, String str2, boolean z) {
        HashMap map = new HashMap();
        map.put("enter_method", LJFF());
        map.put("id", str);
        map.put("name", str2);
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", this.b, "otherclick", null);
        c19818112ZcLJ.LIZLLL(LJII(z), "refer");
        c19818112ZcLJ.LIZLLL(GsonProtectorUtils.toJson(new Gson(), map), "ad_extra_data");
        c19818112ZcLJ.LJIIIZ();
    }

    public final void LIZ(final View view, final int i, final int i2, final Runnable runnable) {
        if (i != 0) {
            final View view2 = this.a;
            AbstractAnimationAnimationListenerC21540319Bm abstractAnimationAnimationListenerC21540319Bm = new AbstractAnimationAnimationListenerC21540319Bm() { // from class: X.19Bj
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    AdFeedbackManager adFeedbackManager = this.a;
                    adFeedbackManager.A = true;
                    adFeedbackManager.LJIIJ();
                }
            };
            if (view2 != null) {
                final int measuredHeight = view2.getMeasuredHeight();
                Animation animation = new Animation() { // from class: X.0OAd
                    @Override // android.view.animation.Animation
                    public final void applyTransformation(float f, Transformation transformation) {
                        view2.getLayoutParams().height = measuredHeight + ((int) (i * f));
                        view2.requestLayout();
                    }
                };
                animation.setDuration(300L);
                view2.startAnimation(animation);
                animation.setAnimationListener(abstractAnimationAnimationListenerC21540319Bm);
            }
        } else {
            this.A = true;
            LJIIJ();
        }
        if (i2 != 0) {
            AbstractAnimationAnimationListenerC21540319Bm abstractAnimationAnimationListenerC21540319Bm2 = new AbstractAnimationAnimationListenerC21540319Bm() { // from class: X.19Bi
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation2) {
                    AdFeedbackManager adFeedbackManager = this.a;
                    adFeedbackManager.B = true;
                    adFeedbackManager.LJIIJ();
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            };
            if (view != null) {
                final int measuredHeight2 = view.getMeasuredHeight();
                Animation animation2 = new Animation() { // from class: X.0OAd
                    @Override // android.view.animation.Animation
                    public final void applyTransformation(float f, Transformation transformation) {
                        view.getLayoutParams().height = measuredHeight2 + ((int) (i2 * f));
                        view.requestLayout();
                    }
                };
                animation2.setDuration(300L);
                view.startAnimation(animation2);
                animation2.setAnimationListener(abstractAnimationAnimationListenerC21540319Bm2);
                return;
            }
            return;
        }
        this.B = true;
        LJIIJ();
        if (runnable == null) {
            return;
        }
        runnable.run();
    }

    public AdFeedbackManager(View rootView, ViewStub viewStub, AwemeRawAd awemeRawAd, String str) throws Throwable {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        this.a = rootView;
        this.b = awemeRawAd;
        this.c = str;
        this.s = new ArrayList();
        this.f8490t = new ArrayList();
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() != null) {
            applicationContext = appMonitor.getCurrentActivity();
            Intrinsics.checkNotNull(applicationContext);
        } else {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        this.x = applicationContext;
        this.y = (int) (UIUtils.getScreenHeight(applicationContext) * 0.73d);
        this.I = "long_press";
        viewStub.setLayoutResource(R.layout.__res_0x7f0d07c7);
        View viewInflate = viewStub.inflate();
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.C = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i_o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(applicationContext), R.layout.__res_0x7f0d07c5, viewGroup2, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.e = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.zf);
        this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.zc);
        this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.zd);
        this.G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.zg);
    }
}
