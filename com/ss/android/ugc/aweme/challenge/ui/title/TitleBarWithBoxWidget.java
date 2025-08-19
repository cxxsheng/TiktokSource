package com.ss.android.ugc.aweme.challenge.ui.title;

import X.C03Y6;
import X.C1190360gyN;
import X.C1330160kbr;
import X.C1330300kc5;
import X.C282360AvH;
import X.C851803Ej;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS131S0300000_28;
import Y.AObjectS165S0100000_28;
import android.animation.Animator;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.GlobalProxyLancet;
import com.bytedance.dux.titlebar.DuxContainerTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.ui.header.ChallengeHeaderWidget;
import com.ss.android.ugc.aweme.challenge.ui.title.blurview.BlurView;
import com.ss.android.ugc.aweme.challenge.ui.viewholder.ChallengeShareDelegate;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS72S0110000_1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TitleBarWithBoxWidget extends AbsTitleBarWidget {

    /* renamed from: J, reason: collision with root package name */
    public static final int f8882J = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#e6ffffff");
    public static final int K = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
    public DuxContainerTitleBar A;
    public LinearLayout B;
    public C1330160kbr C;
    public boolean D;
    public ChallengeHeaderWidget E;
    public Animator F;
    public boolean G;
    public ChallengeShareDelegate H;
    public final Lazy I;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Unit> f8883m;
    public AppCompatImageView n;
    public AppCompatImageView o;
    public AppCompatImageView p;
    public FrameLayout q;
    public FrameLayout r;
    public DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public DmtTextView f8884t;
    public BlurView u;
    public Challenge v;
    public ChallengeDetailParam w;
    public DmtTextView x;
    public View y;
    public View z;

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d065e;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.title.AbsTitleBarWidget, com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1330370kcC
    public final void onPause() {
        Activity activityLJIILL;
        super.onPause();
        if (this.C != null && (activityLJIILL = LJIILL()) != null && activityLJIILL.isFinishing()) {
            C1330160kbr c1330160kbr = this.C;
            if (c1330160kbr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCollectButtonBlock");
                c1330160kbr = null;
            }
            EventBusWrapper.unregister(c1330160kbr);
        }
    }

    public final void LJJIII(boolean z) {
        if (z) {
            LJJIFFI(1.0f);
        } else {
            LJJIFFI(0.0f);
        }
    }

    public TitleBarWithBoxWidget(MutableLiveData<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f8883m = listener;
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 67));
    }

    public final void LJJIFFI(float f) {
        FrameLayout frameLayout = null;
        if (this.G) {
            DuxContainerTitleBar duxContainerTitleBar = this.A;
            if (duxContainerTitleBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar = null;
            }
            duxContainerTitleBar.getBackground().setAlpha((int) (255 * f));
        } else {
            FrameLayout frameLayout2 = this.q;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBackground");
                frameLayout2 = null;
            }
            frameLayout2.setAlpha(f);
        }
        FrameLayout frameLayout3 = this.r;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusBar");
        } else {
            frameLayout = frameLayout3;
        }
        frameLayout.setAlpha(f);
    }

    public final void LJJII(int i) {
        FrameLayout frameLayout = null;
        if (this.G) {
            DuxContainerTitleBar duxContainerTitleBar = this.A;
            if (duxContainerTitleBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar = null;
            }
            duxContainerTitleBar.setBackground(new ColorDrawable(i));
        } else {
            FrameLayout frameLayout2 = this.q;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBackground");
                frameLayout2 = null;
            }
            frameLayout2.setBackground(new ColorDrawable(i));
        }
        FrameLayout frameLayout3 = this.r;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusBar");
        } else {
            frameLayout = frameLayout3;
        }
        frameLayout.setBackground(new ColorDrawable(i));
    }

    public final void LJJIIJZLJL(boolean z) {
        DmtTextView dmtTextView = this.s;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("namedTitleText");
            dmtTextView = null;
        }
        CharSequence text = dmtTextView.getText();
        if (text != null && text.length() == 0) {
            DmtTextView dmtTextView3 = this.s;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("namedTitleText");
                dmtTextView3 = null;
            }
            dmtTextView3.setVisibility(8);
            DmtTextView dmtTextView4 = this.f8884t;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultTitleText");
            } else {
                dmtTextView2 = dmtTextView4;
            }
            dmtTextView2.setVisibility(0);
            return;
        }
        Animator animator = this.F;
        if (animator != null) {
            animator.removeAllListeners();
        }
        Animator animator2 = this.F;
        if (animator2 != null) {
            animator2.cancel();
        }
        if (z) {
            this.F = C03Y6.LIZ(200L, new ALambdaS885S0100000_1(this, 68));
        } else {
            this.F = C03Y6.LIZ(200L, new ALambdaS885S0100000_1(this, 72));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b8  */
    /* JADX WARN: Type inference failed for: r0v11, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r0v26, types: [android.widget.LinearLayout] */
    @Override // com.ss.android.ugc.aweme.challenge.ui.title.AbsTitleBarWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(int r10) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.ui.title.TitleBarWithBoxWidget.LJJI(int):void");
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0oi_res_0x7f0aadae);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c___res_0x7f0a19ba);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 1536));
        }
        FrameLayout frameLayout = null;
        C1190360gyN.LIZIZ.onSearchEntranceShow("tag_detail", null, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.n = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x1q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.o = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.search_btn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.p = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0n2_res_0x7f0aad9a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.q = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.status_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.r = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rye);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.s = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fug);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.f8884t = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.azy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.u = (BlurView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v02);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.x = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0nq_res_0x7f0aad8e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.B = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_j_res_0x7f0a19c5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x1t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gox);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.A = (DuxContainerTitleBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        DmtTextView dmtTextView = this.x;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleText");
            dmtTextView = null;
        }
        dmtTextView.setVisibility(4);
        LinearLayout linearLayout = this.B;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleBarCollectButtonContainer");
            linearLayout = null;
        }
        linearLayout.setVisibility(4);
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(LJIILL());
        FrameLayout frameLayout2 = this.r;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusBar");
        } else {
            frameLayout = frameLayout2;
        }
        frameLayout.getLayoutParams().height = statusBarHeight;
        LJIJI().o.observe(getLifecycleOwner(), new AObjectS165S0100000_28(this, 30));
        Transformations.map(LJIJI().j, AFLambdaS386S0000000_28.get$arr$(24)).observe(getLifecycleOwner(), new AObjectS131S0300000_28(this, view, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 2));
        C282360AvH.LIZ(LJIJI().p).observe(getLifecycleOwner(), new AObjectS165S0100000_28(this, 29));
        LJIJI().D.observe(getLifecycleOwner(), new C851803Ej(new ALambdaS912S0100000_28(this, 39)));
        this.f8883m.setValue(Unit.INSTANCE);
        this.D = true;
    }

    public final void LJJIIJ(boolean z, boolean z2) {
        if (!z2) {
            LJJIIZ((Map) this.I.getValue(), z);
        } else {
            C03Y6.LIZ(50L, new ALambdaS72S0110000_1(this, z, 3));
        }
        Activity activity = ViewUtils.getActivity(this.a);
        if (activity != null) {
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow())) & (-8193));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow())) | 8192);
            }
        }
    }

    public static void LJJIIZ(Map map, boolean z) {
        Drawable drawable;
        int i;
        Drawable drawable2;
        int i2;
        int i3;
        for (Map.Entry entry : map.entrySet()) {
            View view = (View) entry.getKey();
            C1330300kc5 info = (C1330300kc5) entry.getValue();
            if (view instanceof ImageView) {
                ImageView view2 = (ImageView) view;
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(info, "info");
                if (z) {
                    drawable = info.LIZJ;
                } else {
                    drawable = info.LIZLLL;
                }
                if (!TiktokSkinHelper.isNightMode() && drawable != null) {
                    if (z) {
                        drawable2 = info.LIZJ;
                    } else {
                        drawable2 = info.LIZLLL;
                    }
                    if (drawable2 != null) {
                        view2.setImageDrawable(drawable2);
                    }
                } else {
                    Drawable drawable3 = view2.getDrawable();
                    drawable3.mutate();
                    if (z) {
                        i = info.LIZIZ;
                    } else {
                        i = info.LIZ;
                    }
                    DrawableCompat.setTint(drawable3, i);
                    view2.setImageDrawable(drawable3);
                }
            } else if (view instanceof BlurView) {
                BlurView blurView = (BlurView) view;
                if (z) {
                    i2 = info.LIZIZ;
                } else {
                    i2 = info.LIZ;
                }
                if (i2 != blurView.c) {
                    blurView.c = i2;
                    blurView.invalidate();
                }
            } else if (view instanceof DmtTextView) {
                TextView textView = (TextView) view;
                if (!TiktokSkinHelper.isNightMode()) {
                    if (z) {
                        textView.setShadowLayer(2.0f, 0.0f, 1.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"));
                        i3 = info.LIZIZ;
                    } else {
                        textView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                        i3 = info.LIZ;
                    }
                } else if (z) {
                    i3 = info.LIZIZ;
                } else {
                    i3 = info.LIZ;
                }
                textView.setTextColor(i3);
            }
        }
    }
}
