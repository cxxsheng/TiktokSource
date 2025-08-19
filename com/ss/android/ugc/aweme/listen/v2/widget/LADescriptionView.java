package com.ss.android.ugc.aweme.listen.v2.widget;

import X.C0XNL;
import X.C0YTW;
import X.C2285851ESm;
import X.C2285901ESr;
import X.InterfaceC2285871ESo;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS36S0102000_49;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes46.dex */
public final class LADescriptionView extends ConstraintLayout {
    public final Lazy a;
    public final CharSequence b;
    public final List<InterfaceC2285871ESo> c;
    public boolean d;
    public boolean e;
    public boolean f;
    public C2285851ESm g;
    public TextView h;
    public TextView i;
    public TextView j;
    public TextView k;
    public ScrollView l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11001m;

    public final CharSequence getText() {
        return this.b;
    }

    private final int getMaxHeightLimit() {
        return ((Number) this.a.getValue()).intValue();
    }

    public final float getDescTextSize() {
        TextView textView = this.h;
        if (textView != null) {
            return textView.getTextSize();
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2285851ESm c2285851ESm = this.g;
        if (c2285851ESm != null) {
            c2285851ESm.LIZ.LIZIZ.cancel();
        }
        this.g = null;
    }

    public final void setText(CharSequence field) {
        Intrinsics.checkNotNullParameter(field, "field");
        TextView textView = this.h;
        if (textView != null) {
            textView.setText(field);
        }
        TextView textView2 = this.i;
        if (textView2 != null) {
            textView2.setText(field);
        }
        this.f = true;
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.w.LADescriptionView", "com_ss_android_ugc_aweme_listen_v2_widget_LADescriptionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(boolean z) {
        Layout layout;
        TextView textView;
        Layout layout2;
        TextView textView2;
        Layout layout3;
        Layout layout4;
        TextView textView3;
        Layout layout5;
        TextView textView4;
        Layout layout6;
        TextView textView5;
        Layout layout7;
        C2285851ESm c2285851ESm;
        if (z) {
            TextView textView6 = this.h;
            if (textView6 != null && (layout5 = textView6.getLayout()) != null && (textView4 = this.i) != null && (layout6 = textView4.getLayout()) != null && (textView5 = this.j) != null && (layout7 = textView5.getLayout()) != null) {
                C2285851ESm c2285851ESm2 = this.g;
                if (c2285851ESm2 != null) {
                    c2285851ESm2.LIZ.LIZIZ.cancel();
                }
                if (!this.d) {
                    ALambdaS36S0102000_49 aLambdaS36S0102000_49 = new ALambdaS36S0102000_49(this, Math.min(layout6.getHeight() + layout7.getHeight(), getMaxHeightLimit() + layout7.getHeight()), layout5.getLineBottom(0), 2);
                    C2285901ESr c2285901ESr = new C2285901ESr();
                    aLambdaS36S0102000_49.invoke(c2285901ESr);
                    c2285851ESm = new C2285851ESm(c2285901ESr);
                    c2285851ESm.LIZ();
                } else {
                    ALambdaS36S0102000_49 aLambdaS36S0102000_492 = new ALambdaS36S0102000_49(this, layout5.getLineBottom(0), Math.min(layout6.getHeight() + layout7.getHeight(), getMaxHeightLimit() + layout7.getHeight()), 5);
                    C2285901ESr c2285901ESr2 = new C2285901ESr();
                    aLambdaS36S0102000_492.invoke(c2285901ESr2);
                    c2285851ESm = new C2285851ESm(c2285901ESr2);
                    c2285851ESm.LIZ();
                }
                this.g = c2285851ESm;
                return;
            }
            return;
        }
        C2285851ESm c2285851ESm3 = this.g;
        if (c2285851ESm3 != null) {
            c2285851ESm3.LIZ.LIZIZ.cancel();
        }
        this.g = null;
        if (!this.d) {
            TextView textView7 = this.h;
            if (textView7 != null) {
                C0YTW.LIZLLL(textView7);
            }
            TextView textView8 = this.h;
            if (textView8 != null && (layout4 = textView8.getLayout()) != null && layout4.getEllipsisCount(0) > 0 && (textView3 = this.k) != null) {
                C0YTW.LIZLLL(textView3);
            }
            TextView textView9 = this.j;
            if (textView9 != null) {
                C0YTW.LIZIZ(textView9);
            }
            TextView textView10 = this.i;
            if (textView10 != null) {
                C0YTW.LIZIZ(textView10);
            }
            ScrollView scrollView = this.l;
            if (scrollView != null) {
                C0YTW.LIZIZ(scrollView);
            }
        } else {
            TextView textView11 = this.h;
            if (textView11 != null) {
                C0YTW.LIZIZ(textView11);
            }
            TextView textView12 = this.k;
            if (textView12 != null) {
                C0YTW.LIZIZ(textView12);
            }
            TextView textView13 = this.j;
            if (textView13 != null) {
                C0YTW.LIZLLL(textView13);
            }
            TextView textView14 = this.i;
            if (textView14 != null) {
                C0YTW.LIZLLL(textView14);
            }
            ScrollView scrollView2 = this.l;
            if (scrollView2 != null) {
                C0YTW.LIZLLL(scrollView2);
            }
        }
        TextView textView15 = this.k;
        if (textView15 == null || (layout = textView15.getLayout()) == null || (textView = this.i) == null || (layout2 = textView.getLayout()) == null || (textView2 = this.j) == null || (layout3 = textView2.getLayout()) == null) {
            return;
        }
        if (!this.d) {
            int lineBottom = layout.getLineBottom(0);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = lineBottom;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        } else {
            int iMin = Math.min(layout2.getHeight() + layout3.getHeight(), getMaxHeightLimit() + layout3.getHeight());
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            layoutParams2.height = iMin;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams2);
        }
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC2285871ESo) it.next()).LIZ();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        TextView textView = this.k;
        if (textView == null) {
            super.onMeasure(i, i2);
            return;
        }
        if (this.f11001m) {
            this.f11001m = false;
            textView.measure(0, 0);
            i2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(textView.getMeasuredHeight()), 1073741824);
        }
        super.onMeasure(i, i2);
        if (this.f) {
            this.f = false;
            D1(false);
        } else {
            if (!this.e) {
                return;
            }
            this.d = !this.d;
            this.e = false;
            D1(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LADescriptionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 836));
        this.b = "";
        this.c = new ArrayList();
        this.f11001m = true;
        ViewGroup.inflate(getContext(), R.layout.__res_0x7f0d21db, this);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tmu);
        this.h = textView;
        if (textView != null) {
            ListenAwemeCommonExtKt.LJI(textView, null, null);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tmr);
        this.i = textView2;
        if (textView2 != null) {
            ListenAwemeCommonExtKt.LJI(textView2, null, null);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tmv);
        this.j = textView3;
        if (textView3 != null) {
            ListenAwemeCommonExtKt.LJI(textView3, null, null);
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tms);
        this.k = textView4;
        if (textView4 != null) {
            ListenAwemeCommonExtKt.LJI(textView4, null, null);
        }
        this.l = (ScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tmt);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        UIUtils.expandClickRegion(this.k, iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
        UIUtils.expandClickRegion(this.j, iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
        TextView textView5 = this.j;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS41S0100000_3(this, 361));
        }
        TextView textView6 = this.k;
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS41S0100000_3(this, 362));
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f) {
            this.f = false;
            D1(false);
        } else {
            if (!this.e) {
                return;
            }
            this.d = !this.d;
            this.e = false;
            D1(true);
        }
    }
}
