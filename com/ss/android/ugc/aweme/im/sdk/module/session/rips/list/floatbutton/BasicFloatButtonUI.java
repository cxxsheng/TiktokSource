package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.floatbutton;

import X.C1849320y7D;
import X.C1862450ySO;
import X.C1866680yZD;
import X.C1866710yZG;
import X.InterfaceC1728110uxi;
import X.InterpolatorC827910WTa;
import Y.ACListenerS57S0100000_20;
import Y.ASListenerS11S0100000_20;
import Y.ATListenerS626S0100000_20;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUIApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.floatbutton.BasicFloatButtonUI;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public abstract class BasicFloatButtonUI<Logic extends BasicRipsLogic<State>, State extends State> extends RipsUI<Logic, State> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public TextView goToTargetBtn;
    public ImageView goToTargetBtnImg;
    public View goToTargetBtnRoot;
    public final ReadOnlyProperty sessionListUIApi$delegate;

    public int getLayoutId() {
        return R.layout.__res_0x7f0d1871;
    }

    public abstract void goToTargetView();

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final TextView getGoToTargetBtn() {
        return this.goToTargetBtn;
    }

    public final ImageView getGoToTargetBtnImg() {
        return this.goToTargetBtnImg;
    }

    public final View getGoToTargetBtnRoot() {
        return this.goToTargetBtnRoot;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return getLayoutId();
    }

    private final SessionListUIApi getSessionListUIApi() {
        return (SessionListUIApi) this.sessionListUIApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void hideGoToChatButton() {
        View view = this.goToTargetBtnRoot;
        if (view != null) {
            view.setAlpha(0.0f);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BasicFloatButtonUI.class, "sessionListUIApi", "getSessionListUIApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/SessionListUIApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public void mobClick() {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action_type", "click");
        C1866710yZG.LJFF("go_chat_guide", c1849320y7D.builder());
        C1862450ySO.LIZIZ(1, "tab_change", "click");
    }

    public final void postGoToChatPageShow() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BasicFloatButtonUI_postGoToChatPageShow");
        transmitHandler.postDelayed(new Runnable(this) { // from class: X.0WDH
            public CallbackRunnable _d_p;
            public final /* synthetic */ BasicFloatButtonUI<Logic, State> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setButtonShowAnima();
            }
        }, 500L);
    }

    public final void restoreBtnColor() {
        TextView textView = this.goToTargetBtn;
        if (textView != null) {
            textView.setAlpha(1.0f);
        }
        ImageView imageView = this.goToTargetBtnImg;
        if (imageView != null) {
            imageView.setAlpha(1.0f);
        }
    }

    public final void setBtnPressColor() {
        TextView textView = this.goToTargetBtn;
        if (textView != null) {
            textView.setAlpha(0.75f);
        }
        ImageView imageView = this.goToTargetBtnImg;
        if (imageView != null) {
            imageView.setAlpha(0.75f);
        }
    }

    public final void hideGoToChatButtonWithAnima() {
        View view;
        View view2 = this.goToTargetBtnRoot;
        if ((view2 != null && view2.getVisibility() == 8) || (view = this.goToTargetBtnRoot) == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.8f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.8f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new InterpolatorC827910WTa(0.15f, 0.12f, 0.0f, 1.0f));
        animatorSet.setDuration(150L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        animatorSet.start();
    }

    public final void setButtonShowAnima() {
        View view;
        View view2 = this.goToTargetBtnRoot;
        if ((view2 != null && view2.getVisibility() == 8) || (view = this.goToTargetBtnRoot) == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 0.8f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 0.8f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new InterpolatorC827910WTa(0.15f, 0.12f, 0.0f, 1.0f));
        animatorSet.setDuration(150L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        animatorSet.start();
    }

    public final void setGoToTargetBtn(TextView textView) {
        this.goToTargetBtn = textView;
    }

    public final void setGoToTargetBtnImg(ImageView imageView) {
        this.goToTargetBtnImg = imageView;
    }

    public final void setGoToTargetBtnRoot(View view) {
        this.goToTargetBtnRoot = view;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.goToTargetBtnRoot = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.ci0);
        this.goToTargetBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.ciz);
        this.goToTargetBtnImg = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.ciy);
        View view = this.goToTargetBtnRoot;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = UnitUtils.dp2px(13.0d);
        }
        View view2 = this.goToTargetBtnRoot;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        }
        View view3 = this.goToTargetBtnRoot;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS57S0100000_20(this, NitaOptAB.OPEN_ALL));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view3, new ATListenerS626S0100000_20(this, 11));
        }
        getSessionListUIApi().addOnScrollListener(new ASListenerS11S0100000_20(this, 8));
        C1866680yZD c1866680yZD = (C1866680yZD) getInjectionAware().LIZ(C1866680yZD.class, null);
        if (c1866680yZD != null) {
            c1866680yZD.setOnScrollChangeListener(new View.OnScrollChangeListener(this) { // from class: X.0X3S
                public final /* synthetic */ BasicFloatButtonUI<Logic, State> LIZ;

                {
                    this.LIZ = this;
                }

                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view4, int i, int i2, int i3, int i4) {
                    if (i2 == 0) {
                        this.LIZ.postGoToChatPageShow();
                    } else {
                        this.LIZ.hideGoToChatButton();
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicFloatButtonUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, displayTiming, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(displayTiming, "displayTiming");
        this.sessionListUIApi$delegate = getInjectionAware().LJIIIZ(this, SessionListUIApi.class, null);
    }
}
