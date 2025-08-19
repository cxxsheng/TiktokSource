package com.ss.android.ugc.aweme.im.business.duoshan.rips.titlebar.search;

import X.C1857510yKQ;
import X.C1865690yXc;
import X.InterfaceC1728110uxi;
import Y.ACListenerS46S0200000_34;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.duoshan.rips.titlebar.search.DuoShanSessionSearchUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search.SearchUI;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class DuoShanSessionSearchUI extends SearchUI implements DuoShanSessionSearchApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public View fakeStatusBarView;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public DuxLineInputView inputSearchView;
    public DuxSearchBar sessionSearchBar;
    public FrameLayout sessionSearchBarContainer;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search.SearchUI, com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d17c0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search.SearchUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DuoShanSessionSearchUI.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.duoshan.rips.titlebar.search.DuoShanSessionSearchApi
    public int searchContainerHeight() {
        FrameLayout frameLayout = this.sessionSearchBarContainer;
        if (frameLayout != null) {
            return frameLayout.getMeasuredHeight();
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    private final void initFakeStatusBar() {
        ViewGroup viewGroup;
        View view = new View(getMyView().getContext());
        view.setVisibility(8);
        view.setBackgroundResource(R.color.__res_0x7f0610ac);
        this.fakeStatusBarView = view;
        View rootView = getFragmentCompactApi().getRootView();
        ViewParent parent = null;
        if (rootView != null) {
            parent = rootView.getParent();
        }
        if ((parent instanceof FrameLayout) && (viewGroup = (ViewGroup) parent) != null) {
            viewGroup.addView(this.fakeStatusBarView, new FrameLayout.LayoutParams(-1, StatusBarUtils.getStatusBarHeight(getMyView().getContext())));
        }
    }

    private final void initSearchBar() {
        DuxLineInputView duxInputView;
        DuxSearchBar duxSearchBar = this.sessionSearchBar;
        if (duxSearchBar != null && (duxInputView = duxSearchBar.getDuxInputView()) != null) {
            this.inputSearchView = duxInputView;
            DuxLineInputView.Config config = duxInputView.getConfig();
            config.LJIILJJIL = new ACListenerS46S0200000_34(this, duxInputView, 10);
            config.setMode(3);
            duxInputView.P1(config);
            duxInputView.getEditText().setTextSize(1, 16.0f);
            duxInputView.getEditText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.__res_0x7f060187));
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxInputView.getPrefixContainer(), R.id.ka__res_0x7f0a4648);
            if (imageView != null) {
                imageView.setImageTintList(ContextCompat.getColorStateList((Context) getInjectionAware().get(Context.class, null), R.color.__res_0x7f060187));
            }
            if (IMMessageTabBigFontOpt.LIZ()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxInputView.getPrefixContainer(), R.id.ka__res_0x7f0a4648);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if (layoutParams != null) {
                        AhaUtil.Companion.getClass();
                        layoutParams.width = C1865690yXc.LJFF(20.0f, (Context) getInjectionAware().get(Context.class, null));
                    }
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if (layoutParams2 != null) {
                        AhaUtil.Companion.getClass();
                        layoutParams2.height = C1865690yXc.LJFF(20.0f, (Context) getInjectionAware().get(Context.class, null));
                    }
                }
                duxInputView.getInputContainer().getLayoutParams().height = -2;
                duxInputView.getEditText().setTextSize(2, 16.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = duxInputView.getLayoutParams();
            if (layoutParams3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams.setMargins(0, 0, 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxInputView, marginLayoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBackFromSearchPage(C1857510yKQ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZIZ, "click_message_tab") && Intrinsics.areEqual(event.LIZJ, Boolean.TRUE)) {
            searchViewAnim(event.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search.SearchUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.sessionSearchBar = (DuxSearchBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.gn8);
        this.sessionSearchBarContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.gn9);
        initSearchBar();
        initFakeStatusBar();
        EventBusWrapper.register(this);
    }

    private final void searchViewAnim(final boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        final View rootView = getFragmentCompactApi().getRootView();
        try {
            if (!z) {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            } else {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0yKV
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    View view = this.fakeStatusBarView;
                    if (view != null) {
                        C1707880uR5.LJFF(view);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    if (z) {
                        final View view = rootView;
                        if (view != null) {
                            final DuoShanSessionSearchUI duoShanSessionSearchUI = this;
                            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0yKW
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    view.setTranslationY(0.0f);
                                    View view2 = duoShanSessionSearchUI.fakeStatusBarView;
                                    if (view2 != null) {
                                        C1707880uR5.LIZLLL(view2);
                                    }
                                }
                            }, 200L);
                            return;
                        }
                        return;
                    }
                    View view2 = this.fakeStatusBarView;
                    if (view2 == null) {
                        return;
                    }
                    C1707880uR5.LIZLLL(view2);
                }
            });
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.03cO
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animation) {
                    ViewGroup.LayoutParams layoutParams;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Object animatedValue = animation.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    View view = rootView;
                    if (view != null) {
                        view.setTranslationY(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (-32) * fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    DuxLineInputView duxLineInputView = this.inputSearchView;
                    if (duxLineInputView != null) {
                        layoutParams = duxLineInputView.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46 * fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    if (z && fFloatValue == 1.0f) {
                        marginLayoutParams.rightMargin = 0;
                    }
                    DuxLineInputView duxLineInputView2 = this.inputSearchView;
                    if (duxLineInputView2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxLineInputView2, marginLayoutParams);
                    }
                }
            });
            valueAnimatorOfFloat.start();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.duoshan.ri.tit.sea.DuoShanSessionSearchUI", "searchViewAnim", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuoShanSessionSearchUI(InterfaceC1728110uxi ripsContext, int i) {
        super(ripsContext, i);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
    }
}
