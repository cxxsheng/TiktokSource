package com.ss.ugc.aweme.large_font_mode_impl.view.opt;

import X.C041V;
import X.C042J;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class FontPreviewViewOpt extends RadiusLayout {
    public static final /* synthetic */ int r = 0;
    public final Map<View, C042J> h;
    public Boolean i;
    public FontMode j;
    public final View k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final Guideline f14177m;
    public final Guideline n;
    public final View o;
    public final List<FontPreviewFeedIconView> p;
    public final List<C041V> q;

    @Override // com.bytedance.dux.widget.RadiusLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.u.aw.lar.v.op.FontPreviewViewOpt", "com_ss_ugc_aweme_large_font_mode_impl_view_opt_FontPreviewViewOpt_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIL(View view) {
        if (view.getTag() != null && Intrinsics.areEqual(view.getTag(), "ignore")) {
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                LJIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
            return;
        }
        if (view instanceof TextView) {
            this.h.put(view, new C042J(0, 0, ((TextView) view).getTextSize(), 3));
        } else {
            if (!(view instanceof ImageView)) {
                return;
            }
            this.h.put(view, new C042J(view.getLayoutParams().width, view.getLayoutParams().height, 0.0f, 4));
        }
    }

    public final void LJIIJJI(Integer num) {
        if (num != null) {
            if (num.intValue() <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 286, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                this.o.setVisibility(8);
            } else {
                this.o.setVisibility(0);
            }
        }
        if (this.k.getTop() <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            this.k.setVisibility(4);
        } else {
            this.k.setVisibility(0);
        }
        int i = 0;
        for (FontPreviewFeedIconView fontPreviewFeedIconView : this.p) {
            if (fontPreviewFeedIconView.getTop() <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                fontPreviewFeedIconView.setVisibility(4);
            } else {
                fontPreviewFeedIconView.setVisibility(0);
                fontPreviewFeedIconView.setIconInfo(this.q.get(i));
                i++;
            }
        }
    }

    public final void LJIIJ(boolean z) {
        if (Intrinsics.areEqual(Boolean.valueOf(z), this.i)) {
            return;
        }
        this.i = Boolean.valueOf(z);
        if (z) {
            View feedLeft = this.l;
            Intrinsics.checkNotNullExpressionValue(feedLeft, "feedLeft");
            ViewGroup.LayoutParams layoutParams = feedLeft.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 372, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(feedLeft, layoutParams);
                this.f14177m.setGuidelineEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 70, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                this.n.setGuidelineEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                View avatar = this.k;
                Intrinsics.checkNotNullExpressionValue(avatar, "avatar");
                ViewGroup.LayoutParams layoutParams2 = avatar.getLayoutParams();
                if (layoutParams2 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    float f = 55;
                    marginLayoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 31, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avatar, marginLayoutParams);
                    Iterator<T> it = this.p.iterator();
                    while (it.hasNext()) {
                        ((FontPreviewFeedIconView) it.next()).LIZ(true);
                    }
                    LJIIJJI(null);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        } else {
            View feedLeft2 = this.l;
            Intrinsics.checkNotNullExpressionValue(feedLeft2, "feedLeft");
            ViewGroup.LayoutParams layoutParams3 = feedLeft2.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(feedLeft2, layoutParams3);
                this.f14177m.setGuidelineEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                this.n.setGuidelineEnd(0);
                View avatar2 = this.k;
                Intrinsics.checkNotNullExpressionValue(avatar2, "avatar");
                ViewGroup.LayoutParams layoutParams4 = avatar2.getLayoutParams();
                if (layoutParams4 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
                    float f2 = 48;
                    marginLayoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avatar2, marginLayoutParams2);
                    Iterator<T> it2 = this.p.iterator();
                    while (it2.hasNext()) {
                        ((FontPreviewFeedIconView) it2.next()).LIZ(false);
                    }
                    LJIIJJI(null);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        requestLayout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontPreviewViewOpt(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final C041V LJIIIZ(int i, int i2) {
        return new C041V(ContextCompat.getDrawable(getContext(), i), getContext().getString(i2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FontPreviewViewOpt(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = new LinkedHashMap();
        FrameLayout.inflate(context, R.layout.__res_0x7f0d1ec2, this);
        LJIIL(this);
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.042K
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                int i10 = i5 - i3;
                if (i10 != i9 - i7) {
                    this.a.LJIIJJI(Integer.valueOf(i10));
                }
            }
        });
        this.j = FontMode.Uninitialized;
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uh_);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uh__res_0x7f0a86aa);
        this.f14177m = (Guideline) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uia);
        this.n = (Guideline) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uib);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uh__res_0x7f0a86ab);
        this.p = CollectionsKt__CollectionsKt.listOf((Object[]) new FontPreviewFeedIconView[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kyn), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kyo), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kyp), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kyq)});
        this.q = CollectionsKt__CollectionsKt.listOf((Object[]) new C041V[]{LJIIIZ(R.drawable.__res_0x7f084219, R.string.__res_0x7f115007), LJIIIZ(R.drawable.__res_0x7f084216, R.string.__res_0x7f115006), LJIIIZ(R.drawable.__res_0x7f08419d, R.string.__res_0x7f115006), LJIIIZ(R.drawable.__res_0x7f084220, R.string.__res_0x7f115006)});
    }
}
