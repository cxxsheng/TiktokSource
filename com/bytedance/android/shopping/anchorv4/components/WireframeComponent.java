package com.bytedance.android.shopping.anchorv4.components;

import X.AbstractC333690Cvs;
import X.C0D3Q;
import X.C321390Cc2;
import X.C328290CnA;
import X.C331420CsD;
import X.C333680Cvr;
import X.C334280Cwp;
import X.C334320Cwt;
import X.C334970Cxw;
import X.C335180CyH;
import X.C335340CyX;
import X.C337140D3l;
import X.InterfaceC317730CQu;
import X.InterfaceC327280ClX;
import X.InterfaceC331830Css;
import Y.ACListenerS42S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.anchorv3.PdpTaskManager;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.shopping.anchorv4.monitor.PdpOpenMonitor;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.LengthenedCompatDraweeView;
import com.bytedance.android.shopping.anchorv4.voavhs.headgausee.HeadGaussItemView;
import com.bytedance.android.shopping.api.anchorv3.WireFrameSchemaInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class WireframeComponent extends AbstractC333690Cvs implements InterfaceC331830Css, InterfaceC317730CQu {
    public final ViewGroup c;
    public final AnchorV4VM d;
    public final InterfaceC327280ClX e;
    public final MutableLiveData f;
    public final String g;
    public final LengthenedCompatDraweeView h;
    public final View i;
    public View j;
    public final ViewGroup k;
    public final HeadGaussItemView l;

    /* renamed from: m, reason: collision with root package name */
    public final Pair<String, Boolean> f7040m;

    @Override // X.InterfaceC317730CQu
    public final void LJJJJJ() {
    }

    @Override // X.InterfaceC331830Css
    public final LiveData<Boolean> LJJJLIIL() {
        return this.f;
    }

    public final void LJJL() {
        View view = this.j;
        if (view == null || view.getVisibility() != 0 || this.d.pl1().LJJIIJ) {
            LJJIIZI();
            this.d.pl1().LJIIJJI = false;
        }
    }

    @Override // X.InterfaceC331830Css
    public final void LJJIIZI() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        if (this.d.jl1().LIZJ) {
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            LJJLIIIIJ(false);
            return;
        }
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 != null && viewGroup2.getVisibility() == 8) {
            return;
        }
        if (!C337140D3l.LJI()) {
            ViewGroup viewGroup3 = this.c;
            if (viewGroup3 != null && (viewPropertyAnimatorAnimate = viewGroup3.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null && (listener = duration.setListener(new AnimatorListenerAdapter() { // from class: X.0Cw4
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.c.setVisibility(8);
                    this.a.LJJLIIIIJ(false);
                }
            })) != null) {
                listener.start();
                return;
            }
            return;
        }
        ViewGroup viewGroup4 = this.c;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(8);
        }
        LJJLIIIIJ(false);
    }

    public final void LJJLIIIIJ(boolean z) {
        MutableLiveData mutableLiveData = this.f;
        if ((mutableLiveData instanceof MutableLiveData) && mutableLiveData != null) {
            mutableLiveData.setValue(Boolean.valueOf(z));
        }
    }

    @Override // X.InterfaceC317730CQu
    public final void LJJJJJL(final int i) {
        Lazy lazy = UIUtils.LIZ;
        if (UIUtils.LIZJ()) {
            LengthenedCompatDraweeView lengthenedCompatDraweeView = this.h;
            if (lengthenedCompatDraweeView != null) {
                lengthenedCompatDraweeView.setVisibility(4);
            }
            LJJLI(i);
            return;
        }
        UIUtils.LIZIZ().post(new Runnable() { // from class: X.0Cw6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LengthenedCompatDraweeView lengthenedCompatDraweeView2 = this.a.h;
                if (lengthenedCompatDraweeView2 != null) {
                    lengthenedCompatDraweeView2.setVisibility(4);
                }
                this.a.LJJLI(i);
            }
        });
    }

    public final void LJJJZ(Bitmap bitmap) {
        float heightRatio;
        if (bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
            float height = bitmap.getHeight() / bitmap.getWidth();
            LengthenedCompatDraweeView lengthenedCompatDraweeView = this.h;
            if (lengthenedCompatDraweeView != null) {
                heightRatio = lengthenedCompatDraweeView.getHeightRatio();
            } else {
                heightRatio = 1.0f;
            }
            if (Math.abs(height - heightRatio) < 0.2f) {
                LengthenedCompatDraweeView lengthenedCompatDraweeView2 = this.h;
                if (lengthenedCompatDraweeView2 != null) {
                    lengthenedCompatDraweeView2.setImageBitmap(bitmap);
                }
                HeadGaussItemView headGaussItemView = this.l;
                if (headGaussItemView != null) {
                    HeadGaussItemView.LIZIZ(headGaussItemView, bitmap);
                }
                C334970Cxw c334970CxwLIZ = C328290CnA.LIZ(this.d);
                if (c334970CxwLIZ != null) {
                    c334970CxwLIZ.LIZIZ.LJIILLIIL = Long.valueOf(System.currentTimeMillis());
                }
            }
        }
    }

    public final void LJJLI(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewInflate;
        ViewStub viewStub;
        if (!ECExperiments.LJIIIZ()) {
            return;
        }
        if (!this.d.pl1().LJJIIJ) {
            LJJLIIIIJ(true);
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
        }
        if (this.j == null) {
            ViewGroup viewGroup2 = this.c;
            if (viewGroup2 != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.asz)) != null) {
                viewInflate = viewStub.inflate();
            } else {
                viewInflate = null;
            }
            this.j = viewInflate;
        }
        View view = this.j;
        if (view != null) {
            view.setVisibility(0);
            ViewGroup viewGroup3 = this.k;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
            if (i != 0 && ECExperiments.LJJI().contains(Double.valueOf(i))) {
                View view2 = this.j;
                if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._17__res_0x7f0ab721)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
                }
                View view3 = this.j;
                if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._17__res_0x7f0ab722)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
                    return;
                }
                return;
            }
            View view4 = this.j;
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._17__res_0x7f0ab721)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            }
            View view5 = this.j;
            if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._17__res_0x7f0ab722)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
            View view6 = this.j;
            if (view6 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._17__res_0x7f0ab721)) == null) {
                return;
            }
            C321390Cc2.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, null, new ALambdaS891S0100000_7(this, 115));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0071  */
    @Override // X.InterfaceC331830Css
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(int r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.components.WireframeComponent.LJIILIIL(int, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0Cn4, java.lang.Runnable] */
    public WireframeComponent(ViewGroup viewGroup, AnchorV4VM anchorV4VM, RecyclerView recyclerView, InterfaceC327280ClX interfaceC327280ClX) {
        LengthenedCompatDraweeView lengthenedCompatDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup2;
        Pair<String, Boolean> pair;
        String frameCovImage;
        V4NativeParams nativeParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        V4NativeParams nativeParams2;
        WireFrameSchemaInfo wireFrameSchemaInfo;
        C335340CyX c335340CyX;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.c = viewGroup;
        this.d = anchorV4VM;
        this.e = interfaceC327280ClX;
        Boolean bool = Boolean.TRUE;
        this.f = new MutableLiveData(bool);
        if (viewGroup != null) {
            lengthenedCompatDraweeView = (LengthenedCompatDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.as5);
        } else {
            lengthenedCompatDraweeView = null;
        }
        this.h = lengthenedCompatDraweeView;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.as7);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.as4);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewGroup != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.as6);
        } else {
            viewGroup2 = null;
        }
        this.k = viewGroup2;
        anchorV4VM.um1(this);
        C334280Cwp c334280CwpLIZ = C333680Cvr.LIZ(anchorV4VM.c);
        if (c334280CwpLIZ != null && (c335340CyX = c334280CwpLIZ.LIZIZ) != null) {
            pair = c335340CyX.LIZ;
        } else {
            pair = null;
        }
        this.f7040m = pair;
        if (pair == null || (frameCovImage = (String) pair.first) == null) {
            AnchorV4Param anchorV4Param = anchorV4VM.e;
            if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
                frameCovImage = nativeParams.getFrameCovImage();
            } else {
                frameCovImage = null;
            }
        }
        this.g = frameCovImage;
        if (pair != null && Intrinsics.areEqual(pair.second, bool) && lengthenedCompatDraweeView != null) {
            lengthenedCompatDraweeView.setHeightRatio(1.33f);
        }
        AnchorV4Param anchorV4Param2 = anchorV4VM.e;
        if (anchorV4Param2 != null && (nativeParams2 = anchorV4Param2.getNativeParams()) != null && (wireFrameSchemaInfo = nativeParams2.getWireFrameSchemaInfo()) != null && wireFrameSchemaInfo.getHalPdpOptimizeStyle() == 1) {
            if (lengthenedCompatDraweeView != null) {
                lengthenedCompatDraweeView.setHeightRatio(0.6666667f);
                lengthenedCompatDraweeView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
        } else if (lengthenedCompatDraweeView != null) {
            lengthenedCompatDraweeView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        C335180CyH.LIZ.getClass();
        if (C335180CyH.LIZIZ() && !C334320Cwt.LIZ && recyclerView != null) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, marginLayoutParams);
            }
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(-657671);
        }
        if (anchorV4VM.sl1().LIZ && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS42S0100000_4(this, 35));
        }
        if (C337140D3l.LJI()) {
            if (recyclerView != null) {
                recyclerView.setItemAnimator(null);
            }
            anchorV4VM.P2.LJI(new C0D3Q() { // from class: X.0CwV
                @Override // X.C0D3Q
                public final void LIZLLL() {
                    this.LJ.LJJL();
                }

                {
                    super(3);
                }
            });
            PdpTaskManager pdpTaskManager = anchorV4VM.P2;
            C0D3Q c0d3q = new C0D3Q() { // from class: X.0CwW
                @Override // X.C0D3Q
                public final void LIZLLL() {
                    this.LJ.LJJL();
                }

                {
                    super(3);
                }
            };
            synchronized (pdpTaskManager) {
                if (pdpTaskManager.LIZJ) {
                    c0d3q.LIZIZ();
                } else {
                    pdpTaskManager.LIZ(c0d3q, 1);
                }
            }
        }
        Lazy<Boolean> lazy = TopGuideGaussComponent.e;
        if (C331420CsD.LIZ() && anchorV4VM.sl1().LIZ && viewGroup2 != null) {
            Context context = viewGroup2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            HeadGaussItemView headGaussItemView = new HeadGaussItemView(context);
            this.l = headGaussItemView;
            viewGroup2.addView(headGaussItemView, 0);
        }
        final PdpOpenMonitor pdpOpenMonitor = anchorV4VM.G3;
        final ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(this, 291);
        final ALambdaS838S0100000_7 aLambdaS838S0100000_72 = new ALambdaS838S0100000_7(this, 292);
        pdpOpenMonitor.getClass();
        if (PdpOpenMonitor.LJFF) {
            ?? r3 = new Runnable() { // from class: X.0Cn4
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws org.json.JSONException {
                    /*
                        r6 = this;
                        kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1
                        java.lang.Object r0 = r0.invoke()
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L72
                        com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager r1 = com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager.LIZ
                        com.bytedance.android.shopping.anchorv4.monitor.PdpOpenMonitor r0 = r2
                        java.lang.String r3 = r0.LIZIZ
                        r1.getClass()
                        r4 = 0
                        r2 = 1
                        if (r3 == 0) goto L73
                        java.util.HashMap<java.lang.String, com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam> r0 = com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager.LIZLLL
                        java.lang.Object r1 = r0.get(r3)
                        kotlin.Lazy r0 = com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager.LJIIJJI
                        java.lang.Object r0 = r0.getValue()
                        java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
                        java.lang.Object r0 = r0.get(r3)
                        if (r1 == 0) goto L73
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L73
                        r5 = 1
                    L36:
                        com.bytedance.android.shopping.anchorv4.monitor.PdpOpenMonitor r3 = r2
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "WireFrame=visible isLoadingPack="
                        r1.append(r0)
                        r1.append(r5)
                        java.lang.String r0 = " retryTimes="
                        r1.append(r0)
                        com.bytedance.android.shopping.anchorv4.monitor.PdpOpenMonitor r0 = r2
                        int r0 = r0.LIZLLL
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r3.LIZ(r0, r4)
                        if (r5 != 0) goto L72
                        com.bytedance.android.shopping.anchorv4.monitor.PdpOpenMonitor r1 = r2
                        int r0 = r1.LIZLLL
                        if (r0 != 0) goto L75
                        r0 = 1
                        r1.LIZLLL = r0
                        com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r1.LIZ
                        r0.Yl1()
                        kotlin.Lazy r0 = com.bytedance.android.ec.core.utils.UIUtils.LIZ
                        android.os.Handler r2 = com.bytedance.android.ec.core.utils.UIUtils.LIZIZ()
                        r0 = 1000(0x3e8, double:4.94E-321)
                        r2.postDelayed(r6, r0)
                    L72:
                        return
                    L73:
                        r5 = 0
                        goto L36
                    L75:
                        kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r3
                        r0.invoke()
                        com.bytedance.android.shopping.anchorv4.monitor.PdpOpenMonitor r1 = r2
                        java.lang.String r0 = "second time"
                        r1.LIZ(r0, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC328230Cn4.run():void");
                }
            };
            Lazy lazy2 = UIUtils.LIZ;
            UIUtils.LIZIZ().postDelayed(r3, 1500L);
            pdpOpenMonitor.LIZJ = r3;
        }
    }
}
