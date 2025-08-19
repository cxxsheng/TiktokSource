package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren;

import X.C1713080uZT;
import X.C1720520ulT;
import X.C1722330uoO;
import X.C1754050vdY;
import X.C514410Jzg;
import X.C558270LoE;
import X.InterfaceC1728110uxi;
import X.InterpolatorC827910WTa;
import Y.ACListenerS71S0100000_34;
import Y.AUListenerS25S0201000_34;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class PigeonDarenTipUI extends RipsUI<PigeonDarenTipLogic, C1713080uZT> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public int cardHeight;
    public final ReadOnlyProperty chatBottomApi$delegate;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public ImageView closeView;
    public final ReadOnlyProperty inputApi$delegate;
    public View.OnClickListener onClickListener;
    public final SessionInfo sessionInfo;
    public TextView tvTitle;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1bcc;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1713080uZT initialState() {
        return new C1713080uZT(false);
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final ChatBottomApi getChatBottomApi() {
        return (ChatBottomApi) this.chatBottomApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InputApi getInputApi() {
        return (InputApi) this.inputApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final View.OnClickListener obtainClickHandle() {
        if (this.onClickListener == null) {
            this.onClickListener = new ACListenerS71S0100000_34(this, 13);
        }
        View.OnClickListener onClickListener = this.onClickListener;
        Intrinsics.checkNotNull(onClickListener);
        return onClickListener;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PigeonDarenTipUI.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PigeonDarenTipUI.class, "chatBottomApi", "getChatBottomApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/bottomarea/ChatBottomApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PigeonDarenTipUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void hide() {
        setVisibilityWithAnim$default(this, 8, null, 2, null);
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            getChatBottomApi().setDividerVisibility(8);
        } else {
            getInputApi().setDividerVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1713080uZT) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(310)).observe(getLifecycleOwner(), new C514410Jzg(new ALambdaS918S0100000_34(this, 130)));
    }

    public final void show() {
        if (this.cardHeight == 0) {
            return;
        }
        setVisibilityWithAnim$default(this, 0, null, 2, null);
        C1754050vdY.LJ().LJJLIIIJLLLLLLLZ(this.sessionInfo.getConversationId());
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            getChatBottomApi().setDividerVisibility(0);
        } else {
            getInputApi().setDividerVisibility(0);
        }
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipUI.observeUIState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1713080uZT) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514410Jzg(new ALambdaS918S0100000_34(this, 128)));
        LiveData<C558270LoE> chatBgChange = getChatRoomRootUIApi().getChatBgChange();
        if (chatBgChange != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514410Jzg(new ALambdaS918S0100000_34(this, 129)));
        }
    }

    private final void initView() {
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.k5q);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.tdd);
        this.closeView = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, obtainClickHandle());
        }
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZIZ(getMyView());
        getMyView().setVisibility(4);
        if (C1722330uoO.LIZ(Boolean.valueOf(((SessionInfo) getInjectionAware().get(SessionInfo.class, null)).getFromHalfScreen()), ((SessionInfo) getInjectionAware().get(SessionInfo.class, null)).getConversationId())) {
            getMyView().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getMyView().getResources(), R.color.__res_0x7f060eb0));
        } else if (ABIMExperienceOptPart1.LJIILJJIL()) {
            getMyView().setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
        }
        getMyView().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0uZV
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = i4 - i2;
                if (i9 > 0) {
                    PigeonDarenTipUI pigeonDarenTipUI = this.a;
                    pigeonDarenTipUI.cardHeight = i9;
                    pigeonDarenTipUI.getMyView().removeOnLayoutChangeListener(this);
                    C1713080uZT value = this.a.getUiState().getValue();
                    if (value != null && value.a) {
                        this.a.show();
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        viewOnCreateView.setVisibility(8);
        return viewOnCreateView;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView();
        observeUIState();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PigeonDarenTipUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.inputApi$delegate = getInjectionAware().LJIIIZ(this, InputApi.class, null);
        this.chatBottomApi$delegate = getInjectionAware().LJIIIZ(this, ChatBottomApi.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
    }

    private final void optionAnimIfNeed(Animator animator, boolean z) {
        long j;
        if (animator != null) {
            animator.setInterpolator(new InterpolatorC827910WTa(0.32f, 0.94f, 0.6f, 1.0f));
            if (z) {
                j = 300;
            } else {
                j = 250;
            }
            animator.setDuration(j);
        }
    }

    private final void setVisibilityWithAnim(int i, final Function0<Unit> function0) {
        final View myView = getMyView();
        if (myView == null || i == myView.getVisibility()) {
            return;
        }
        final int i2 = this.cardHeight;
        if (i2 == 0) {
            IMLog.i("PigeonDarenTip", "targetHeight=0");
            return;
        }
        if (i != 0) {
            if (i == 8) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i2, 0.0f);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS25S0201000_34(myView, i2, this, 1));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03aP
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        myView.setAlpha(1.0f);
                        myView.setVisibility(0);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        myView.setAlpha(0.0f);
                        myView.getLayoutParams().height = 0;
                        myView.setVisibility(8);
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                });
                optionAnimIfNeed(valueAnimatorOfFloat, false);
                valueAnimatorOfFloat.start();
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, i2);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS25S0201000_34(myView, i2, this, 0));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0uZU
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                myView.setAlpha(0.0f);
                myView.setVisibility(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                myView.setAlpha(1.0f);
                myView.getLayoutParams().height = i2;
                myView.requestLayout();
                this.getLogic().updateInputPanelHeight();
            }
        });
        optionAnimIfNeed(valueAnimatorOfFloat2, true);
        valueAnimatorOfFloat2.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setVisibilityWithAnim$default(PigeonDarenTipUI pigeonDarenTipUI, int i, Function0 function0, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                function0 = null;
            }
            pigeonDarenTipUI.setVisibilityWithAnim(i, function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setVisibilityWithAnim");
    }
}
