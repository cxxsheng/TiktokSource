package com.ss.android.ugc.aweme.socialnotice.view.diyview;

import X.C0XNL;
import X.C159Q;
import X.C1CUJ;
import X.C1CUO;
import X.C1CUU;
import X.InterfaceC1229990i0I;
import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.InteractiveTabLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class InteractiveTabLayout extends FrameLayout {
    public final DuxTabLayout a;
    public final List<C159Q> b;
    public final List<C1CUU> c;

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        final DuxTabLayout duxTabLayout = this.a;
        if (duxTabLayout != null) {
            TimonTransmit.android_view_View_post(duxTabLayout, new Runnable() { // from class: X.1CUS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1CUU c1cuu;
                    int tabCount = duxTabLayout.getTabCount();
                    for (int i = 0; i < tabCount; i++) {
                        InteractiveTabLayout interactiveTabLayout = this;
                        DuxTabLayout.Tab tabLJIIJ = duxTabLayout.LJIIJ(i);
                        interactiveTabLayout.getClass();
                        DuxTextView duxTextViewLIZ = InteractiveTabLayout.LIZ(tabLJIIJ);
                        if (duxTextViewLIZ != null && (c1cuu = (C1CUU) CollectionsKt___CollectionsKt.getOrNull(this.c, i)) != null) {
                            c1cuu.LIZ(duxTextViewLIZ);
                        }
                    }
                }
            });
        }
    }

    public static DuxTextView LIZ(DuxTabLayout.Tab tab) {
        C1CUJ view;
        if (tab != null && (view = tab.getView()) != null) {
            return (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.text1);
        }
        return null;
    }

    public final void setOnTabClickListener(final Function1<? super DuxTabLayout.Tab, Unit> tabClick) {
        Intrinsics.checkNotNullParameter(tabClick, "tabClick");
        DuxTabLayout duxTabLayout = this.a;
        if (duxTabLayout != null) {
            duxTabLayout.setOnTabClickListener(new InterfaceC1229990i0I() { // from class: X.1CUQ
                @Override // X.InterfaceC1229990i0I
                public final void LIZ(DuxTabLayout.Tab tab) {
                    tabClick.invoke(tab);
                    if (tab != null) {
                        tab.LIZ();
                    }
                }
            });
        }
    }

    public final void setUpWithViewPager(ViewPager viewPager) {
        final DuxTabLayout duxTabLayout;
        if (viewPager != null && (duxTabLayout = this.a) != null) {
            duxTabLayout.setupWithViewPager(viewPager);
            TimonTransmit.android_view_View_post(duxTabLayout, new Runnable() { // from class: X.1CUR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int tabCount = duxTabLayout.getTabCount();
                    for (int i = 0; i < tabCount; i++) {
                        InteractiveTabLayout interactiveTabLayout = this;
                        DuxTabLayout.Tab tabLJIIJ = duxTabLayout.LJIIJ(i);
                        interactiveTabLayout.getClass();
                        DuxTextView duxTextViewLIZ = InteractiveTabLayout.LIZ(tabLJIIJ);
                        if (duxTextViewLIZ != null) {
                            InteractiveTabLayout interactiveTabLayout2 = this;
                            C1CUU c1cuu = (C1CUU) CollectionsKt___CollectionsKt.getOrNull(interactiveTabLayout2.c, i);
                            if (c1cuu != null) {
                                c1cuu.LIZ(duxTextViewLIZ);
                                interactiveTabLayout2.addView(c1cuu.LIZ);
                            }
                        }
                    }
                }
            });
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
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.diy.InteractiveTabLayout", "com_ss_android_ugc_aweme_socialnotice_view_diyview_InteractiveTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractiveTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ArrayList();
        this.c = new ArrayList();
        FrameLayout.inflate(context, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0530, this);
        DuxTabLayout duxTabLayout = (DuxTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.wn6);
        this.a = duxTabLayout;
        if (duxTabLayout != null) {
            duxTabLayout.setTabGravity(0);
            duxTabLayout.setCustomTabViewResId(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0534);
            duxTabLayout.LIZIZ(new C1CUO() { // from class: X.1CUT
                @Override // X.C1CUO
                public final void LIZIZ(DuxTabLayout.Tab tab) {
                }

                @Override // X.C1CUO
                public final void LIZ(DuxTabLayout.Tab tab) {
                    this.LIZ.getClass();
                    DuxTextView duxTextViewLIZ = InteractiveTabLayout.LIZ(tab);
                    if (duxTextViewLIZ != null) {
                        duxTextViewLIZ.setTypeface(Typeface.defaultFromStyle(0));
                    }
                }

                @Override // X.C1CUO
                public final void LIZJ(DuxTabLayout.Tab tab) {
                    this.LIZ.getClass();
                    DuxTextView duxTextViewLIZ = InteractiveTabLayout.LIZ(tab);
                    if (duxTextViewLIZ != null) {
                        duxTextViewLIZ.setTypeface(Typeface.defaultFromStyle(1));
                    }
                }
            });
        }
    }
}
