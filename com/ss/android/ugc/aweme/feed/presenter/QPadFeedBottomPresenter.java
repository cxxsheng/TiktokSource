package com.ss.android.ugc.aweme.feed.presenter;

import X.C1025120cfr;
import X.C1078920e4d;
import X.C202392141b;
import X.C814870Vr8;
import X.C818150VwQ;
import X.RunnableC1078840e4V;
import android.graphics.Outline;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class QPadFeedBottomPresenter extends C818150VwQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public FeedItemFragmentVM a;
    public C202392141b b;
    public FeedItemFragmentVM c;
    public View d;
    public View e;
    public final Function0<Unit> f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final C1078920e4d j;
    public final C1078920e4d k;

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        TimonTransmit.android_view_View_removeCallbacks(getView(), new RunnableC1078840e4V(this.f));
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(QPadFeedBottomPresenter.class, "width", "getWidth()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(QPadFeedBottomPresenter.class, "bottomBarShow", "getBottomBarShow()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        l = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Object layoutParams2;
        int iRoundToInt;
        int iIntValue;
        View view = this.d;
        RelativeLayout.LayoutParams layoutParams3 = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.leftMargin = ((Number) this.g.getValue()).intValue();
            }
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            if (C814870Vr8.LIZIZ(getView().getWidth()).isSmall()) {
                iIntValue = ((Number) this.h.getValue()).intValue();
            } else {
                iIntValue = 0;
            }
            marginLayoutParams.rightMargin = iIntValue;
        }
        if (marginLayoutParams != null) {
            if (((Boolean) this.k.getValue(this, l[1])).booleanValue()) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = 0;
            }
            marginLayoutParams.bottomMargin = iRoundToInt;
            marginLayoutParams.width = (((Number) this.j.getValue(this, l[0])).intValue() - ((Number) this.g.getValue()).intValue()) - marginLayoutParams.rightMargin;
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0e4X
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view3, Outline outline) {
                    if (view3 != null && outline != null) {
                        outline.setRoundRect(0, 0, view3.getWidth(), view3.getHeight(), ((Number) this.LIZ.i.getValue()).floatValue());
                    }
                }
            });
        }
        View view3 = this.d;
        if (view3 != null) {
            view3.setClipToOutline(true);
        }
        View view4 = this.e;
        if (view4 != null) {
            view4.setTranslationY(-UIUtils.dip2Px(getView().getContext(), 11.0f));
        }
        View view5 = this.e;
        if (view5 != null) {
            layoutParams2 = view5.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2) != null) {
            layoutParams3.removeRule(2);
            layoutParams3.addRule(8, R.id.b4a);
        }
        View view6 = this.e;
        if (view6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams3);
        }
        View view7 = this.d;
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, marginLayoutParams);
        }
    }

    public QPadFeedBottomPresenter(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.f = new ALambdaS855S0100000_24(this, 520);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(rootView, 241));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(rootView, 243));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(rootView, 242));
        this.j = new C1078920e4d(-1, new ALambdaS961S0100000_24(this, 53));
        this.k = new C1078920e4d(Boolean.FALSE, new ALambdaS961S0100000_24(this, 52));
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        boolean z;
        super.onBindSafe(qModel);
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        this.a = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        Intrinsics.checkNotNull(fragmentActivityActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.b = (C202392141b) ViewModelProviders.of(fragmentActivityActivity).get(C202392141b.class);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.b3i);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ihc);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (this.videoItemParams.LJJIJ() != null) {
                z = true;
            } else {
                z = false;
            }
            this.k.setValue(this, l[1], Boolean.valueOf(z));
            TimonTransmit.android_view_View_postDelayed(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new RunnableC1078840e4V(this.f), 1000L);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    @Override // X.C818150VwQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void observeVM(androidx.fragment.app.Fragment r6) {
        /*
            r5 = this;
            super.observeVM(r6)
            if (r6 != 0) goto L6
            return
        L6:
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r1 = r5.getQContext()
            java.lang.Class<com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM> r0 = com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM.class
            com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel r0 = r1.asyncVmOfFragment(r0, r6)
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = (com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM) r0
            r5.c = r0
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r5.a
            if (r0 == 0) goto L26
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<android.graphics.Rect> r2 = r0.C6
            if (r2 == 0) goto L26
            Y.AObserverS254S0100000_24 r1 = new Y.AObserverS254S0100000_24
            r0 = 7
            r1.<init>(r5, r0)
            r0 = 1
            r2.observe(r6, r1, r0)
        L26:
            Y.AObjectS162S0100000_24 r1 = new Y.AObjectS162S0100000_24
            r0 = 66
            r1.<init>(r5, r0)
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r5.c
            if (r0 == 0) goto L38
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r0 = r0.m6
            if (r0 == 0) goto L38
            r0.observe(r6, r1)
        L38:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            java.lang.String r4 = r0.getEventType()
            java.lang.String r0 = "homepage_fresh"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            r1 = 0
            if (r0 == 0) goto Lac
            X.141b r0 = r5.b
            if (r0 == 0) goto Lac
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r0.g
        L4d:
            java.lang.String r0 = "homepage_trending"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L5b
            X.141b r0 = r5.b
            if (r0 == 0) goto Laa
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r0.h
        L5b:
            java.lang.String r0 = "homepage_learn"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L69
            X.141b r0 = r5.b
            if (r0 == 0) goto L82
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r0.e
        L69:
            if (r3 == 0) goto L82
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r5.getQContext()
            androidx.fragment.app.FragmentActivity r2 = r0.activity()
            kotlin.jvm.internal.ALambdaS908S0100000_24 r1 = new kotlin.jvm.internal.ALambdaS908S0100000_24
            r0 = 465(0x1d1, float:6.52E-43)
            r1.<init>(r5, r0)
            X.0JzH r0 = new X.0JzH
            r0.<init>(r1)
            r3.observe(r2, r0)
        L82:
            java.lang.String r0 = "homepage_follow"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto La9
            X.141b r0 = r5.b
            if (r0 == 0) goto La9
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r0.f
            if (r3 == 0) goto La9
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r5.getQContext()
            androidx.fragment.app.FragmentActivity r2 = r0.activity()
            kotlin.jvm.internal.ALambdaS908S0100000_24 r1 = new kotlin.jvm.internal.ALambdaS908S0100000_24
            r0 = 466(0x1d2, float:6.53E-43)
            r1.<init>(r5, r0)
            X.0JzH r0 = new X.0JzH
            r0.<init>(r1)
            r3.observe(r2, r0)
        La9:
            return
        Laa:
            r3 = r1
            goto L5b
        Lac:
            r3 = r1
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.QPadFeedBottomPresenter.observeVM(androidx.fragment.app.Fragment):void");
    }
}
