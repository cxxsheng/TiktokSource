package com.example.ug.explore.api.widget.guide.picture;

import X.C0XNL;
import X.C1116040f2V;
import X.C1117040f47;
import X.InterfaceC288470BCg;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.content.res.Resources;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import com.example.ug.explore.api.widget.guide.AppWidgetResourceManager;
import com.example.ug.explore.api.widget.guide.UGDotIndicatorView;
import com.example.ug.explore.api.widget.guide.picture.UGWidgetGuideLayout;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class UGWidgetGuideLayout extends FrameLayout {
    public final C1116040f2V a;
    public final C1117040f47 b;
    public final boolean c;
    public int d;
    public final int e;
    public View f;
    public ViewPager g;
    public AppCompatButton h;
    public UGDotIndicatorView i;
    public AppCompatTextView j;
    public AppCompatTextView k;
    public final InterfaceC288470BCg l;

    public final int getCurrentStep() {
        return this.d;
    }

    public final C1117040f47 getMonitorModel() {
        return this.b;
    }

    public final C1116040f2V getMultiPicGuideDialogConfig() {
        return this.a;
    }

    public final void LIZ() throws Resources.NotFoundException {
        AppCompatTextView appCompatTextView = this.j;
        if (appCompatTextView != null) {
            appCompatTextView.setText(this.a.LIZJ.get(this.d - 1).LJ);
        }
        AppCompatTextView appCompatTextView2 = this.k;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(this.a.LIZJ.get(this.d - 1).LJFF);
        }
        ViewPager viewPager = this.g;
        if (viewPager != null) {
            viewPager.setCurrentItem(this.d - 1, true);
        }
        int i = this.d;
        AppCompatButton appCompatButton = this.h;
        if (appCompatButton != null) {
            if (i == this.a.LIZJ.size()) {
                appCompatButton.setBackgroundResource(R.drawable.__res_0x7f08736a);
                appCompatButton.setTextColor(-1);
                appCompatButton.setText("现在去桌面添加");
            } else {
                appCompatButton.setBackgroundResource(R.drawable.__res_0x7f087369);
                appCompatButton.setTextColor(-119723);
                appCompatButton.setText("下一步");
            }
        }
        UGDotIndicatorView uGDotIndicatorView = this.i;
        if (uGDotIndicatorView != null) {
            uGDotIndicatorView.setSelectedIndex(this.d - 1);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        int i;
        int iMin;
        int i2;
        float fDip2Px;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        super.onFinishInflate();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        if (this.c) {
            i = R.layout.__res_0x7f0d43e7;
        } else {
            i = R.layout.__res_0x7f0d43e8;
        }
        View viewInflate = layoutInflaterFrom.inflate(i, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.close);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.c) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            viewInflate.getLayoutParams().width = -1;
        }
        this.g = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kbp);
        if (this.c) {
            iMin = Math.min((UIUtils.getScreenHeight(getContext()) * 390) / 375, (int) UIUtils.dip2Px(getContext(), 370.0f));
        } else {
            iMin = Math.min(UIUtils.getScreenWidth(getContext()), (int) UIUtils.dip2Px(getContext(), 375.0f));
        }
        if (this.c) {
            i2 = (iMin * 235) / 390;
            fDip2Px = UIUtils.dip2Px(getContext(), 220.0f);
        } else {
            i2 = (iMin * 272) / 375;
            fDip2Px = UIUtils.dip2Px(getContext(), 272.0f);
        }
        int iMin2 = Math.min(i2, (int) fDip2Px);
        ViewPager viewPager = this.g;
        if (viewPager != null && (layoutParams3 = viewPager.getLayoutParams()) != null) {
            layoutParams3.width = iMin;
        }
        ViewPager viewPager2 = this.g;
        if (viewPager2 != null && (layoutParams2 = viewPager2.getLayoutParams()) != null) {
            layoutParams2.height = iMin2;
        }
        ViewPager viewPager3 = this.g;
        if (viewPager3 != null) {
            viewPager3.requestLayout();
        }
        ViewPager viewPager4 = this.g;
        if (viewPager4 != null) {
            viewPager4.setOffscreenPageLimit(this.e);
        }
        ViewPager viewPager5 = this.g;
        if (viewPager5 != null) {
            viewPager5.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0B8z
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i3) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i3, float f, int i4) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i3) {
                    int i4 = i3 + 1;
                    UGWidgetGuideLayout uGWidgetGuideLayout = this.a;
                    int i5 = uGWidgetGuideLayout.d;
                    if (i4 == i5) {
                        return;
                    }
                    if (i4 > i5) {
                        uGWidgetGuideLayout.setStep(i5 + 1);
                    } else {
                        uGWidgetGuideLayout.setStep(i5 - 1);
                    }
                }
            });
        }
        ViewPager viewPager6 = this.g;
        if (viewPager6 != null) {
            viewPager6.setAdapter(new PagerAdapter() { // from class: com.example.ug.explore.api.widget.guide.picture.UGWidgetGuideLayout.onFinishInflate.2
                public final SparseArray<View> a = new SparseArray<>();
                public final Lazy b;

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    return UGWidgetGuideLayout.this.e;
                }

                {
                    this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(UGWidgetGuideLayout.this, 259));
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final boolean isViewFromObject(View p0, Object p1) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    Intrinsics.checkNotNullParameter(p1, "p1");
                    return Intrinsics.areEqual(p0, p1);
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final Object instantiateItem(ViewGroup container, int i3) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    View view = this.a.get(i3);
                    if (view != null && view.getParent() == null) {
                        container.addView(view);
                        return view;
                    }
                    ImageView imageView = new ImageView(UGWidgetGuideLayout.this.getContext());
                    UGWidgetGuideLayout uGWidgetGuideLayout = UGWidgetGuideLayout.this;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(-1, -1));
                    AppWidgetResourceManager.LIZJ(imageView, uGWidgetGuideLayout.getMultiPicGuideDialogConfig().LIZJ.get(i3), uGWidgetGuideLayout.getMonitorModel());
                    container.addView(imageView);
                    this.a.put(i3, imageView);
                    return imageView;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final void destroyItem(ViewGroup container, int i3, Object object) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    Intrinsics.checkNotNullParameter(object, "object");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
                }
            });
        }
        AppCompatButton appCompatButton = (AppCompatButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_g_res_0x7f0a785e);
        this.h = appCompatButton;
        if (appCompatButton != null && (layoutParams = appCompatButton.getLayoutParams()) != null) {
            layoutParams.width = iMin - (((int) UIUtils.dip2Px(getContext(), 12.0f)) * 2);
        }
        AppCompatButton appCompatButton2 = this.h;
        if (appCompatButton2 != null) {
            appCompatButton2.requestLayout();
        }
        UGDotIndicatorView uGDotIndicatorView = (UGDotIndicatorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f___res_0x7f0a2d0c);
        this.i = uGDotIndicatorView;
        if (uGDotIndicatorView != null) {
            uGDotIndicatorView.setCount(this.e);
            uGDotIndicatorView.setSelectedIndex(0);
        }
        this.j = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.k = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uun);
        AppCompatButton appCompatButton3 = this.h;
        if (appCompatButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatButton3, new ACListenerS43S0100000_6(this, 358));
        }
        View view = this.f;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS43S0100000_6(this, 359));
        }
        if (this.d != -1) {
            LIZ();
        }
    }

    public final void setStep(int i) {
        if (this.d != i && i <= this.a.LIZJ.size() && i >= 1) {
            int i2 = this.d;
            this.d = i;
            InterfaceC288470BCg interfaceC288470BCg = this.l;
            if (interfaceC288470BCg != null) {
                interfaceC288470BCg.LIZLLL(i2, i);
            }
            LIZ();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGWidgetGuideLayout(Context context, C1116040f2V multiPicGuideDialogConfig, C1117040f47 c1117040f47) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(multiPicGuideDialogConfig, "multiPicGuideDialogConfig");
        this.a = multiPicGuideDialogConfig;
        this.b = c1117040f47;
        this.c = multiPicGuideDialogConfig.LIZIZ;
        this.d = -1;
        this.e = multiPicGuideDialogConfig.LIZJ.size();
        this.l = multiPicGuideDialogConfig.LJ;
    }
}
