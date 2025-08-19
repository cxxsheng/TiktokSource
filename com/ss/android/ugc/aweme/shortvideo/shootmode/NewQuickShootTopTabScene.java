package com.ss.android.ugc.aweme.shortvideo.shootmode;

import X.C1108904Fg;
import X.C2276541Dwv;
import X.C687020QqP;
import X.C687030QqQ;
import X.C687160Qqd;
import X.C687690QrU;
import X.C689040Qtf;
import X.InterfaceC687050QqS;
import X.InterfaceC687120QqZ;
import Y.AUListenerS23S0101000_16;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.property.RecordTopTabPaddingOpt;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.landing.ToolsRecordTabConfig;
import com.ss.android.ugc.aweme.shortvideo.widget.TabHost;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import io.reactivex.subjects.ReplaySubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class NewQuickShootTopTabScene extends UIScene<C687030QqQ, C687020QqP> {
    public final List<InterfaceC687120QqZ> a;
    public final C689040Qtf<Pair<Boolean, Boolean>> b;
    public final ReplaySubject<Pair<InterfaceC687120QqZ, Boolean>> c;
    public TabHost d;
    public View e;
    public View f;
    public boolean g;
    public int h;
    public final Lazy i;
    public final Lazy j;
    public final List<InterfaceC687050QqS> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12537m;
    public final int n;
    public final int o;
    public final int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f12538t;
    public float u;

    public final C1108904Fg LLJJL() {
        return (C1108904Fg) this.i.getValue();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        TabHost tabHost = this.d;
        if (tabHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost = null;
        }
        tabHost.setSelectedBGUpdateListener(null);
    }

    public final int LLJJJIL(Object obj) {
        TabHost tabHost = this.d;
        if (tabHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost = null;
        }
        int tabCount = tabHost.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabHost tabHost2 = this.d;
            if (tabHost2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                tabHost2 = null;
            }
            if (Intrinsics.areEqual(obj, tabHost2.LIZ(i))) {
                return i;
            }
        }
        return -1;
    }

    public final int LLJJJ(int i) {
        int iDip2Px;
        float fDip2Px;
        boolean z;
        float fDip2Px2;
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            if (LargeFontModeService.LIZ().getFontMode().getFontScale() >= 1.15f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                fDip2Px2 = UIUtils.dip2Px(getActivity(), 76.0f) * 1.15f;
            } else {
                fDip2Px2 = UIUtils.dip2Px(getActivity(), 76.0f);
            }
            iDip2Px = i + ((int) fDip2Px2) + ((int) UIUtils.dip2Px(getActivity(), 16.0f));
            fDip2Px = UIUtils.dip2Px(getActivity(), -12.5f);
        } else {
            iDip2Px = i + ((int) UIUtils.dip2Px(getActivity(), 100.0f));
            fDip2Px = UIUtils.dip2Px(getActivity(), -12.5f);
        }
        return iDip2Px + ((int) fDip2Px);
    }

    public final void LLJLIL(boolean z) {
        TabHost tabHost = this.d;
        if (tabHost == null) {
            return;
        }
        TabHost tabHost2 = null;
        int currentIndex = tabHost.getCurrentIndex();
        if (z) {
            if (currentIndex > 0) {
                FamiliarRecordPageUtil.LJIIZILJ(20L);
                TabHost tabHost3 = this.d;
                if (tabHost3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                } else {
                    tabHost2 = tabHost3;
                }
                tabHost2.LJ(currentIndex - 1, 3, true, false);
                return;
            }
            return;
        }
        TabHost tabHost4 = this.d;
        if (tabHost4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost4 = null;
        }
        if (currentIndex >= tabHost4.getTabCount() - 1) {
            return;
        }
        FamiliarRecordPageUtil.LJIIZILJ(20L);
        TabHost tabHost5 = this.d;
        if (tabHost5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
        } else {
            tabHost2 = tabHost5;
        }
        tabHost2.LJ(currentIndex + 1, 3, true, false);
    }

    public final void LLJJIJIL(String str) {
        if (str.length() <= 2 && !this.g) {
            return;
        }
        if (str.length() > 2 && this.g) {
            return;
        }
        if (str.length() <= 2 && this.g) {
            this.g = false;
            int i = this.q - this.s;
            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1 - ((LLJJL().LIZJ - this.s) / i), 1.0f);
            valueAnimatorOfFloat.setDuration(150L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS23S0101000_16(this, i, 2));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0Qqg
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LLJJL().LIZ(this.a.s);
                    View view = this.a.f;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selectedBg");
                        view = null;
                    }
                    view.invalidate();
                    valueAnimatorOfFloat.removeAllListeners();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LLJJL().LIZ(this.a.s);
                    View view = this.a.f;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selectedBg");
                        view = null;
                    }
                    view.invalidate();
                    valueAnimatorOfFloat.removeAllListeners();
                }
            });
            valueAnimatorOfFloat.start();
            return;
        }
        if (str.length() <= 2 || this.g) {
            return;
        }
        this.g = true;
        int i2 = this.q - this.s;
        final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1 - ((r1 - LLJJL().LIZJ) / i2), 1.0f);
        valueAnimatorOfFloat2.setDuration(150L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS23S0101000_16(this, i2, 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0Qqf
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LLJJL().LIZ(this.a.q);
                View view = this.a.f;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedBg");
                    view = null;
                }
                view.invalidate();
                valueAnimatorOfFloat2.removeAllListeners();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LLJJL().LIZ(this.a.q);
                View view = this.a.f;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedBg");
                    view = null;
                }
                view.invalidate();
                valueAnimatorOfFloat2.removeAllListeners();
            }
        });
        valueAnimatorOfFloat2.start();
    }

    public final void LLJJIJIIJIL(InterfaceC687120QqZ interfaceC687120QqZ) {
        C687160Qqd c687160Qqd = new C687160Qqd(C687690QrU.LIZ(), ((View) this.j.getValue()).getContext());
        String tag = interfaceC687120QqZ.LIZIZ().getLabel();
        Intrinsics.checkNotNullParameter(tag, "tag");
        String strLJ = ToolsRecordTabConfig.LIZ().getTabName().get(tag);
        if (strLJ == null) {
            strLJ = "";
        }
        if (!StringExtKt.isNotNullOrEmpty(strLJ)) {
            strLJ = interfaceC687120QqZ.LJ();
        }
        c687160Qqd.setText(strLJ);
        interfaceC687120QqZ.LIZ();
        Integer num = 0;
        if (num.intValue() != 0) {
            Drawable drawable = c687160Qqd.getContext().getResources().getDrawable(num.intValue());
            drawable.setBounds(0, 1, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight() + 1);
            c687160Qqd.getTextView().setCompoundDrawables(drawable, null, null, null);
            c687160Qqd.getTextView().setCompoundDrawablePadding((int) UIUtils.dip2Px(c687160Qqd.getContext(), 3.0f));
        }
        c687160Qqd.setTag(interfaceC687120QqZ.LIZIZ().getUiTag());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c687160Qqd, new ViewGroup.LayoutParams(-2, -1));
        if (RecordTopTabPaddingOpt.LIZ()) {
            if (this.f12538t > 0) {
                c687160Qqd.getTextView().setPadding(c687160Qqd.getTextView().getPaddingLeft(), c687160Qqd.getTextView().getPaddingTop() - this.f12538t, c687160Qqd.getTextView().getPaddingRight(), c687160Qqd.getTextView().getPaddingBottom());
            }
            if (this.u == 0.0f) {
                this.u = c687160Qqd.getTextView().getPaint().measureText(c687160Qqd.getTextView().getText().toString()) / c687160Qqd.getTextView().getText().length();
            }
        }
        ((ViewGroup) this.j.getValue()).addView(c687160Qqd);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0272  */
    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityCreated(android.os.Bundle r19) {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.shootmode.NewQuickShootTopTabScene.onActivityCreated(android.os.Bundle):void");
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e54, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public NewQuickShootTopTabScene(List<InterfaceC687120QqZ> tabList, C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf, ShortVideoContext shortVideoContext, ReplaySubject<Pair<InterfaceC687120QqZ, Boolean>> asyncRegisterShootModeUIEvent) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(asyncRegisterShootModeUIEvent, "asyncRegisterShootModeUIEvent");
        this.a = tabList;
        this.b = c689040Qtf;
        this.c = asyncRegisterShootModeUIEvent;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(861));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 650));
        this.k = new ArrayList();
        this.f12537m = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(595));
        this.n = C2276541Dwv.LIZIZ();
        this.o = C2276541Dwv.LIZJ();
        this.p = C2276541Dwv.LIZ();
        this.q = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.r = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.s = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
