package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.sayhello;

import X.AbstractC1712810uZ2;
import X.C0K03;
import X.C0MP3;
import X.C1713000uZL;
import X.C1713010uZM;
import X.C1720520ulT;
import X.C1722330uoO;
import X.C558270LoE;
import X.C575760MbL;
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
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.im.widget.MsgTimeLayout;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SayHelloBarUI extends RipsUI<SayHelloLogic, C1713000uZL> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1713010uZM Companion;
    public final int BG_PRIMARY;
    public final Drawable DRAWABLE_ORIGIN_ROOT_BG;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public C575760MbL mView;
    public final SessionInfo sessionInfo;
    public View uiView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d19a8;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1713000uZL initialState() {
        return new C1713000uZL(2);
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

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        C575760MbL c575760MbL = this.mView;
        if (c575760MbL != null) {
            c575760MbL.unbind();
        }
    }

    /* loaded from: classes6.dex */
    public final class SayHelloBarViewHolder extends C575760MbL {
        public final View P4;
        public final Lazy Q4;
        public final /* synthetic */ SayHelloBarUI R4;

        @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
        public final void unbind() {
            super.unbind();
            ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.R4.getChatRoomStateServiceLogic();
            if (chatRoomStateServiceLogic != null) {
                chatRoomStateServiceLogic.LJIJJLI((Observer) this.Q4.getValue());
            }
            EventBusWrapper.unregister(this);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SayHelloBarViewHolder(SayHelloBarUI sayHelloBarUI, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.R4 = sayHelloBarUI;
            this.P4 = itemView;
            this.Q4 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 289));
        }

        @Override // X.C575760MbL
        public final boolean q4(Message message, SayHelloContent sayHelloContent) {
            boolean zQ4 = super.q4(message, sayHelloContent);
            AbstractC1712810uZ2 abstractC1712810uZ2 = this.N4;
            if (abstractC1712810uZ2 != null) {
                abstractC1712810uZ2.LJII = new ALambdaS897S0100000_13(this, 189);
            }
            return zQ4;
        }

        @Override // X.C575760MbL, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
        public final /* bridge */ /* synthetic */ void r2(SplitDataEx splitDataEx, int i, List list) {
            r2((C0MP3) splitDataEx, i, list);
        }

        @Override // X.C575760MbL
        /* renamed from: o4 */
        public final void r2(C0MP3 item, int i, List<Object> payloads) {
            MsgTimeLayout msgTimeLayout;
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(payloads, "payloads");
            super.r2(item, i, payloads);
            EventBusWrapper.register(this);
            ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.R4.getChatRoomStateServiceLogic();
            if (chatRoomStateServiceLogic != null) {
                chatRoomStateServiceLogic.LJIILLIIL((Observer) this.Q4.getValue());
            }
            if (this.M4 != null) {
                InterceptTouchLinearLayout interceptTouchLinearLayoutP4 = p4();
                if (interceptTouchLinearLayoutP4 != null) {
                    interceptTouchLinearLayoutP4.setVisibility(0);
                }
                InterceptTouchLinearLayout interceptTouchLinearLayoutP42 = p4();
                if (interceptTouchLinearLayoutP42 != null && (msgTimeLayout = (MsgTimeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(interceptTouchLinearLayoutP42, R.id.k_8_res_0x7f0a4cb1)) != null) {
                    msgTimeLayout.setVisibility(8);
                }
            }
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

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0uZM] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SayHelloBarUI.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SayHelloBarUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0uZM
        };
    }

    private final void listenChatBGChange() {
        LiveData<C558270LoE> chatBgChange;
        ChatRoomRootUIApi chatRoomRootUIApi = getChatRoomRootUIApi();
        if (chatRoomRootUIApi != null && (chatBgChange = chatRoomRootUIApi.getChatBgChange()) != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K03(new ALambdaS918S0100000_34(this, 228)));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.sayhello.SayHelloBarUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1713000uZL) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(322)).observe(getLifecycleOwner(), new C0K03(new ALambdaS918S0100000_34(this, 229)));
    }

    public final void showWithAnimation() {
        InterceptTouchLinearLayout interceptTouchLinearLayoutP4;
        C575760MbL c575760MbL = this.mView;
        if (c575760MbL != null && (interceptTouchLinearLayoutP4 = c575760MbL.p4()) != null) {
            interceptTouchLinearLayoutP4.setVisibility(8);
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition(new Slide(80));
            transitionSet.addTransition(new Fade(1));
            transitionSet.setDuration(1000 / 2);
            transitionSet.addTarget((View) interceptTouchLinearLayoutP4);
            View myView = getMyView();
            Intrinsics.checkNotNull(myView, "null cannot be cast to non-null type android.view.ViewGroup");
            TransitionManager.beginDelayedTransition((ViewGroup) myView, transitionSet);
            interceptTouchLinearLayoutP4.setVisibility(0);
        }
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SayHelloBarUI(InterfaceC1728110uxi ripsContext) {
        Drawable drawable;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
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

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            listenChatBGChange();
        }
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.sayhello.SayHelloBarUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1713000uZL) obj).b;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K03(new ALambdaS486S0200000_13(this, myView, 39)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.sayhello.SayHelloBarUI.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1713000uZL) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K03(new ALambdaS507S0200000_34(this, myView, 34)));
    }
}
