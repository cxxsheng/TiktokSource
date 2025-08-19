package com.ss.android.ugc.aweme.feed.presenter;

import X.C0K47;
import X.C1025120cfr;
import X.C1078920e4d;
import X.C202392141b;
import X.C814870Vr8;
import X.C818150VwQ;
import android.graphics.Outline;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.Deprecated;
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

@Deprecated(message = "legacy logic, to be removed soon")
/* loaded from: classes18.dex */
public final class QPadFeedBottomTempPresenter extends C818150VwQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public FeedItemFragmentVM a;
    public C202392141b b;
    public FeedItemFragmentVM c;
    public View d;
    public View e;
    public Runnable f;
    public final Function0<Unit> g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final C1078920e4d k;
    public final C1078920e4d l;

    /* renamed from: m, reason: collision with root package name */
    public final C1078920e4d f10007m;

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        if (this.f != null) {
            TimonTransmit.android_view_View_removeCallbacks(getView(), this.f);
            this.f = null;
        }
        View view = this.e;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, new C0K47(this.g));
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(QPadFeedBottomTempPresenter.class, "width", "getWidth()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(QPadFeedBottomTempPresenter.class, "bottomBarShow", "getBottomBarShow()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(QPadFeedBottomTempPresenter.class, "storySeekbarShow", "getStorySeekbarShow()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        n = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
    }

    public final void U() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int height;
        boolean z;
        View view;
        try {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.y9_);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.qpa", "gtarvwcat1", "java/lang/Exception", ProfileManager.VERSION);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        boolean z2 = false;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        } else {
            height = 0;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.isShown() && height > 0) {
            z = true;
        } else {
            z = false;
        }
        C1078920e4d c1078920e4d = this.f10007m;
        KProperty<?>[] kPropertyArr = n;
        c1078920e4d.setValue(this, kPropertyArr[2], Boolean.valueOf(z));
        View view2 = this.d;
        if (view2 != null && view2.isShown() && (view = this.d) != null && view.getHeight() > 0) {
            z2 = true;
        }
        this.l.setValue(this, kPropertyArr[1], Boolean.valueOf(z2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Object layoutParams2;
        AwemeRawAd awemeRawAdLIZIZ;
        Object layoutParams3;
        int iIntValue;
        int iRoundToInt;
        View view = this.d;
        RelativeLayout.LayoutParams layoutParams4 = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        C1078920e4d c1078920e4d = this.f10007m;
        KProperty<?>[] kPropertyArr = n;
        if (((Boolean) c1078920e4d.getValue(this, kPropertyArr[2])).booleanValue() || ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.videoItemParams.getAweme())) != null && awemeRawAdLIZIZ.getSearchAfterPushingEnable() == 1)) {
            if (marginLayoutParams != null) {
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.rightMargin = 0;
                marginLayoutParams.bottomMargin = 0;
                marginLayoutParams.width = -1;
            }
            View view2 = this.d;
            if (view2 != null) {
                view2.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            }
            View view3 = this.d;
            if (view3 != null) {
                view3.setClipToOutline(false);
            }
            View view4 = this.e;
            if (view4 != null) {
                view4.setTranslationY(0.0f);
            }
            View view5 = this.e;
            if (view5 != null) {
                layoutParams2 = view5.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams4 = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                layoutParams4.addRule(2, R.id.b4a);
                layoutParams4.removeRule(8);
            }
            View view6 = this.e;
            if (view6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams4);
            }
        } else {
            if (marginLayoutParams != null) {
                marginLayoutParams.leftMargin = ((Number) this.h.getValue()).intValue();
                if (C814870Vr8.LIZIZ(getView().getWidth()).isSmall()) {
                    iIntValue = ((Number) this.i.getValue()).intValue();
                } else {
                    iIntValue = 0;
                }
                marginLayoutParams.rightMargin = iIntValue;
                if (((Boolean) this.l.getValue(this, kPropertyArr[1])).booleanValue()) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = 0;
                }
                marginLayoutParams.bottomMargin = iRoundToInt;
                marginLayoutParams.width = (((Number) this.k.getValue(this, kPropertyArr[0])).intValue() - ((Number) this.h.getValue()).intValue()) - marginLayoutParams.rightMargin;
            }
            View view7 = this.d;
            if (view7 != null) {
                view7.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0e4Y
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view8, Outline outline) {
                        if (view8 != null && outline != null) {
                            outline.setRoundRect(0, 0, view8.getWidth(), view8.getHeight(), ((Number) this.LIZ.j.getValue()).floatValue());
                        }
                    }
                });
            }
            View view8 = this.d;
            if (view8 != null) {
                view8.setClipToOutline(true);
            }
            View view9 = this.e;
            if (view9 != null) {
                view9.setTranslationY(-UIUtils.dip2Px(getView().getContext(), 11.0f));
            }
            View view10 = this.e;
            if (view10 != null) {
                layoutParams3 = view10.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                layoutParams4.removeRule(2);
                layoutParams4.addRule(8, R.id.b4a);
            }
            View view11 = this.e;
            if (view11 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view11, layoutParams4);
            }
        }
        View view12 = this.d;
        if (view12 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view12, marginLayoutParams);
        }
    }

    public QPadFeedBottomTempPresenter(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.g = new ALambdaS855S0100000_24(this, 521);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(rootView, 244));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(rootView, 246));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(rootView, 245));
        this.k = new C1078920e4d(-1, new ALambdaS961S0100000_24(this, 56));
        Boolean bool = Boolean.FALSE;
        this.l = new C1078920e4d(bool, new ALambdaS961S0100000_24(this, 54));
        this.f10007m = new C1078920e4d(bool, new ALambdaS961S0100000_24(this, 55));
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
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
            TimonTransmit.android_view_View_postDelayed(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new C0K47(this.g), 1000L);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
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
            if (r0 == 0) goto L27
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<android.graphics.Rect> r2 = r0.C6
            if (r2 == 0) goto L27
            Y.AObserverS254S0100000_24 r1 = new Y.AObserverS254S0100000_24
            r0 = 8
            r1.<init>(r5, r0)
            r0 = 1
            r2.observe(r6, r1, r0)
        L27:
            Y.AObjectS162S0100000_24 r1 = new Y.AObjectS162S0100000_24
            r0 = 67
            r1.<init>(r5, r0)
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r5.c
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r0 = r0.m6
            if (r0 == 0) goto L39
            r0.observe(r6, r1)
        L39:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            java.lang.String r4 = r0.getEventType()
            java.lang.String r0 = "homepage_fresh"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            r1 = 0
            if (r0 == 0) goto Lad
            X.141b r0 = r5.b
            if (r0 == 0) goto Lad
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r0.g
        L4e:
            java.lang.String r0 = "homepage_trending"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L5c
            X.141b r0 = r5.b
            if (r0 == 0) goto Lab
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r0.h
        L5c:
            java.lang.String r0 = "homepage_learn"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L6a
            X.141b r0 = r5.b
            if (r0 == 0) goto L83
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r0.e
        L6a:
            if (r3 == 0) goto L83
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r5.getQContext()
            androidx.fragment.app.FragmentActivity r2 = r0.activity()
            kotlin.jvm.internal.ALambdaS908S0100000_24 r1 = new kotlin.jvm.internal.ALambdaS908S0100000_24
            r0 = 467(0x1d3, float:6.54E-43)
            r1.<init>(r5, r0)
            X.0JzI r0 = new X.0JzI
            r0.<init>(r1)
            r3.observe(r2, r0)
        L83:
            java.lang.String r0 = "homepage_follow"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto Laa
            X.141b r0 = r5.b
            if (r0 == 0) goto Laa
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r0.f
            if (r3 == 0) goto Laa
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r5.getQContext()
            androidx.fragment.app.FragmentActivity r2 = r0.activity()
            kotlin.jvm.internal.ALambdaS908S0100000_24 r1 = new kotlin.jvm.internal.ALambdaS908S0100000_24
            r0 = 468(0x1d4, float:6.56E-43)
            r1.<init>(r5, r0)
            X.0JzI r0 = new X.0JzI
            r0.<init>(r1)
            r3.observe(r2, r0)
        Laa:
            return
        Lab:
            r3 = r1
            goto L5c
        Lad:
            r3 = r1
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.QPadFeedBottomTempPresenter.observeVM(androidx.fragment.app.Fragment):void");
    }
}
