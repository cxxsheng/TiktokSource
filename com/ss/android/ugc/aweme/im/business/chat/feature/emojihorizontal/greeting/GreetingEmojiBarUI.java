package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting;

import X.C0K02;
import X.C1712840uZ5;
import X.C1712920uZD;
import X.C1712980uZJ;
import X.C1720520ulT;
import X.C1722330uoO;
import X.C558270LoE;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.transition.Fade;
import androidx.transition.Slide;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.ImActionBarErrorFix;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class GreetingEmojiBarUI extends RipsUI<GreetingEmojiBarLogic, C1712980uZJ> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final int BG_PRIMARY;
    public final Drawable DRAWABLE_ORIGIN_ROOT_BG;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public final Lazy mSessionInfo$delegate;
    public C1712840uZ5 mView;
    public final SessionInfo sessionInfo;
    public View uiView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1902;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final class GreetingEmojiBarViewHolder extends C1712840uZ5 {
        public final View LJIILIIL;
        public final Lazy LJIILJJIL;
        public final Function0<Unit> LJIILL;
        public final /* synthetic */ GreetingEmojiBarUI LJIILLIIL;

        @Override // X.C1712840uZ5
        public final Function0<Unit> LIZIZ() {
            return this.LJIILL;
        }

        @Override // X.C1712840uZ5
        public final void LIZJ() {
            EventBusWrapper.unregister(this);
            ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.LJIILLIIL.getChatRoomStateServiceLogic();
            if (chatRoomStateServiceLogic != null) {
                chatRoomStateServiceLogic.LJIJJLI((Observer) this.LJIILJJIL.getValue());
            }
        }

        @Override // X.C1712840uZ5
        public final void LIZ(C1712920uZD data) {
            Intrinsics.checkNotNullParameter(data, "data");
            super.LIZ(data);
            ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.LJIILLIIL.getChatRoomStateServiceLogic();
            if (chatRoomStateServiceLogic != null) {
                chatRoomStateServiceLogic.LJIILLIIL((Observer) this.LJIILJJIL.getValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GreetingEmojiBarViewHolder(GreetingEmojiBarUI greetingEmojiBarUI, View itemView) {
            super(itemView, greetingEmojiBarUI.getMSessionInfo());
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.LJIILLIIL = greetingEmojiBarUI;
            this.LJIILIIL = itemView;
            this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 251));
            this.LJIILL = new ALambdaS865S0100000_34(greetingEmojiBarUI, 252);
        }
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1712980uZJ initialState() {
        return new C1712980uZJ(2);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        installUI();
    }

    private final void adjustWallpaper() {
        View view = this.uiView;
        if (view != null) {
            view.setBackgroundColor(0);
        }
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final SessionInfo getMSessionInfo() {
        return (SessionInfo) this.mSessionInfo$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        C1712840uZ5 c1712840uZ5 = this.mView;
        if (c1712840uZ5 != null) {
            c1712840uZ5.LIZJ();
        }
    }

    private final void resetToNoWallpaper() {
        int i;
        View view = this.uiView;
        if (view != null) {
            String str = C1720520ulT.LIZ;
            if (C1720520ulT.LIZJ) {
                i = C1720520ulT.LIZLLL;
            } else {
                i = this.BG_PRIMARY;
            }
            view.setBackgroundColor(i);
        }
        View view2 = this.uiView;
        if (view2 != null) {
            view2.setBackground(this.DRAWABLE_ORIGIN_ROOT_BG);
        }
    }

    public final void checkRootColor() {
        if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
            adjustWallpaper();
        } else {
            resetToNoWallpaper();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GreetingEmojiBarUI.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GreetingEmojiBarUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    private final void listenChatBGChange() {
        LiveData<C558270LoE> chatBgChange;
        ChatRoomRootUIApi chatRoomRootUIApi = getChatRoomRootUIApi();
        if (chatRoomRootUIApi != null && (chatBgChange = chatRoomRootUIApi.getChatBgChange()) != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K02(new ALambdaS918S0100000_34(this, 227)));
        }
    }

    public void installUI() {
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarUI.installUI.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1712980uZJ) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(321)).observe(getLifecycleOwner(), new C0K02(new ALambdaS918S0100000_34(this, 226)));
    }

    public final void showWithAnimation() {
        InterceptTouchLinearLayout interceptTouchLinearLayout;
        C1712840uZ5 c1712840uZ5 = this.mView;
        if (c1712840uZ5 == null || (interceptTouchLinearLayout = c1712840uZ5.LJIIIIZZ) == null || interceptTouchLinearLayout.getVisibility() == 0) {
            return;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new Slide(80));
        transitionSet.addTransition(new Fade(1));
        transitionSet.setDuration(1000 / 2);
        transitionSet.addTarget((View) interceptTouchLinearLayout);
        View myView = getMyView();
        Intrinsics.checkNotNull(myView, "null cannot be cast to non-null type android.view.ViewGroup");
        TransitionManager.beginDelayedTransition((ViewGroup) myView, transitionSet);
        interceptTouchLinearLayout.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.uiView = super.onCreateView(parent);
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            checkRootColor();
        }
        View view = this.uiView;
        Intrinsics.checkNotNull(view);
        return view;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            listenChatBGChange();
        }
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1712980uZJ) obj).b;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K02(new ALambdaS507S0200000_34(this, myView, 32)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarUI.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1712980uZJ) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K02(new ALambdaS507S0200000_34(this, myView, 33)));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GreetingEmojiBarUI(InterfaceC1728110uxi ripsContext) {
        DisplayTiming displayTiming;
        Drawable drawable;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        if (ImActionBarErrorFix.LIZ()) {
            displayTiming = DisplayTiming.WithFirstFrame;
        } else {
            displayTiming = DisplayTiming.Lazy;
        }
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, displayTiming, false);
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.mSessionInfo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 253));
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.BG_PRIMARY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) getInjectionAware().get(Context.class, null)).getResources(), R.color.BGPrimary);
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(ABIMExperienceOptPart1.LIZIZ());
            drawable = gradientDrawable;
        } else {
            drawable = AppCompatResources.getDrawable((Context) getInjectionAware().get(Context.class, null), R.drawable.im_bg_layout_chat_foot_unselected);
        }
        this.DRAWABLE_ORIGIN_ROOT_BG = drawable;
    }
}
