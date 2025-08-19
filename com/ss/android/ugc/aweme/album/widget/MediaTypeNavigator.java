package com.ss.android.ugc.aweme.album.widget;

import X.C0RKJ;
import X.C0XNL;
import Y.ACListenerS18S0101000_46;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.internal.Preconditions;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.widget.MediaTypeNavigator;
import com.ss.android.ugc.aweme.property.ToolsAlbumFirstFrameOptPreloadLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class MediaTypeNavigator extends RelativeLayout {
    public static final /* synthetic */ int j = 0;
    public LinearLayout a;
    public LinearLayout b;
    public ImageView c;
    public float d;
    public ViewPager e;
    public int f;
    public int g;
    public DmtTextView h;
    public SparseArray<Float> i;

    public ViewGroup getTabContainerViewGroup() {
        return this.a;
    }

    public ImageView getTabIndicator() {
        return this.c;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.b = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pka);
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u3y);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m62);
    }

    public MediaTypeNavigator(Context context) {
        super(context);
        this.f = 3;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.w.MediaTypeNavigator", "com_ss_android_ugc_aweme_album_widget_MediaTypeNavigator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        LIZ(this.e, null, false);
        float f = this.d * this.g;
        if (C0RKJ.LIZ(getContext())) {
            f = -f;
        }
        this.b.setTranslationX(f);
        if (this.g < this.i.size()) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.c.getLayoutParams();
            layoutParams.width = this.i.get(this.g).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams);
        }
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.a, this.g), R.id._3c__res_0x7f0abedd);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.a, this.g), R.id._3___res_0x7f0ac43a);
        DmtTextView dmtTextView2 = this.h;
        if (dmtTextView2 != null) {
            dmtTextView2.setSelected(false);
            this.h.getPaint().setFakeBoldText(false);
        }
        if (dmtTextView != null) {
            dmtTextView.setSelected(true);
            dmtTextView.getPaint().setFakeBoldText(true);
            this.h = dmtTextView;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() != 8) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    public MediaTypeNavigator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = 3;
    }

    public final void LIZ(final ViewPager viewPager, ColorStateList colorStateList, boolean z) {
        boolean z2;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Preconditions.checkNotNull(viewPager);
        Preconditions.checkNotNull(viewPager.getAdapter());
        this.e = viewPager;
        PagerAdapter adapter = viewPager.getAdapter();
        if (adapter.getCount() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        Preconditions.checkNotNull(Boolean.valueOf(z2));
        this.d = UIUtils.getScreenWidth(getContext()) / adapter.getCount();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = (int) this.d;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
        this.f = adapter.getCount();
        this.i = new SparseArray<>();
        for (final int i2 = 0; i2 < this.f; i2++) {
            if (z) {
                i = R.layout.__res_0x7f0d449f;
            } else {
                i = R.layout.__res_0x7f0d449e;
            }
            LinearLayout.LayoutParams layoutParams2 = null;
            if (ToolsAlbumFirstFrameOptPreloadLayout.LIZ() && Nita.INSTANCE.hasNitaView("AlbumMediaTypeNavigator") && Nita.LJIIJJI(i, null, "AlbumMediaTypeNavigator") && (getContext() instanceof Activity)) {
                Activity context = (Activity) getContext();
                Intrinsics.checkNotNullParameter(context, "context");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) Nita.INSTANCE.getNitaView("AlbumMediaTypeNavigator"), i, context, false, 4, null);
                layoutParams2 = new LinearLayout.LayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getWidth(), -1, 1.0f);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), i, this.a, false);
            }
            DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3c__res_0x7f0abedd);
            if (colorStateList != null) {
                dmtTextView.setTextColor(colorStateList);
            }
            if (i2 == 0) {
                this.h = dmtTextView;
                dmtTextView.setSelected(true);
                dmtTextView.getPaint().setFakeBoldText(true);
            }
            final CharSequence pageTitle = adapter.getPageTitle(i2);
            if (pageTitle != null && !TextUtils.isEmpty(pageTitle)) {
                this.i.put(i2, Float.valueOf(this.d));
                dmtTextView.setText(pageTitle);
                dmtTextView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0Wqf
                    @Override // android.view.View.AccessibilityDelegate
                    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                        if (accessibilityNodeInfo == null) {
                            return;
                        }
                        accessibilityNodeInfo.setClassName(Button.class.getName());
                        boolean z3 = true;
                        accessibilityNodeInfo.setCheckable(true);
                        if (viewPager.getCurrentItem() != i2) {
                            z3 = false;
                        }
                        accessibilityNodeInfo.setChecked(z3);
                        accessibilityNodeInfo.setText(pageTitle);
                    }
                });
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS18S0101000_46(viewPager, i2, 1));
            if (layoutParams2 != null) {
                this.a.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams2);
            } else {
                this.a.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        }
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.1ARQ
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i3) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i3) {
                if (i3 < this.a.i.size()) {
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.a.c.getLayoutParams();
                    layoutParams3.width = this.a.i.get(i3).intValue();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.c, layoutParams3);
                }
                DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.a.a, i3), R.id._3c__res_0x7f0abedd);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.a.a, i3), R.id._3___res_0x7f0ac43a);
                DmtTextView dmtTextView3 = this.a.h;
                if (dmtTextView3 != null) {
                    dmtTextView3.setSelected(false);
                    this.a.h.getPaint().setFakeBoldText(false);
                }
                if (dmtTextView2 != null) {
                    dmtTextView2.setSelected(true);
                    dmtTextView2.getPaint().setFakeBoldText(true);
                    this.a.h = dmtTextView2;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() != 8) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                this.a.g = i3;
                if (dmtTextView2 != null) {
                    dmtTextView2.sendAccessibilityEvent(4);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i3, float f, int i4) {
                MediaTypeNavigator mediaTypeNavigator = this.a;
                float f2 = mediaTypeNavigator.d * (i3 + f);
                if (C0RKJ.LIZ(mediaTypeNavigator.getContext())) {
                    f2 = -f2;
                }
                this.a.b.setTranslationX(f2);
                int i5 = i3 + 1;
                if (i5 < this.a.i.size()) {
                    float fFloatValue = this.a.i.get(i5).floatValue() - this.a.i.get(i3).floatValue();
                    if (f > 0.0f && fFloatValue != 0.0f) {
                        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.a.c.getLayoutParams();
                        layoutParams3.width = this.a.i.get(i3).intValue() + ((int) (fFloatValue * f));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.c, layoutParams3);
                    }
                }
            }
        });
    }
}
