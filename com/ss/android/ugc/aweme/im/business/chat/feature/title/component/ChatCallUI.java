package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.AbstractC1721230umc;
import X.AbstractC1721480un1;
import X.C1435805cv;
import X.C1708080uRP;
import X.C1720910um6;
import X.C1720930um8;
import X.C1721240umd;
import X.C1721450umy;
import X.C1721460umz;
import X.C1721470un0;
import X.C1721490un2;
import X.InterfaceC1720920um7;
import X.InterfaceC1728110uxi;
import Y.ACListenerS53S0100000_16;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatUILogicStartOptExp;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class ChatCallUI extends RipsUI<ChatCallLogical, C1708080uRP> implements InterfaceC1720920um7 {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public ChatCallLogical chatCallLogical;
    public final ReadOnlyProperty titleController$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d066c;
    }

    @Override // X.InterfaceC1720920um7
    public void onHide() {
    }

    @Override // X.InterfaceC1720920um7
    public void onShow() {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void doUILogicAfterFirstFrame() {
        observerChange();
    }

    public final ChatCallLogical getChatCallLogical() {
        return this.chatCallLogical;
    }

    public void refreshSlot() {
        C1720930um8.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public boolean needDoFirstFrameOpt() {
        return ImEnterChatUILogicStartOptExp.LIZ();
    }

    @Override // X.InterfaceC1720920um7
    public C1720910um6 provideSize() {
        return new C1720910um6(-2, -1);
    }

    private final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatCallUI.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final void checkIMActionDisable() {
        if (ABIMDisableActionExp.LIZ() && ImBanInfoManager.LIZIZ()) {
            getMyView().setAlpha(0.5f);
        }
    }

    private final void observerChange() {
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass1(null), 7);
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass2(null), 7);
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass3(null), 7);
    }

    public final C1721470un0 getBinding() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.c0t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.c0u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.c0r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        return new C1721470un0((ImImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (ImImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (ImImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
    }

    @Override // X.InterfaceC1720920um7
    public boolean needShow() {
        Object value;
        AbstractC1721480un1 value2;
        StateFlow<AbstractC1721480un1> callIcon;
        if (getViewInstalled()) {
            value = getTitleController().getTitleScene().getValue();
        } else {
            value = getInjectionAware().get(AbstractC1721230umc.class, "title_init_scene");
        }
        value.getClass();
        if (!(value instanceof C1721240umd)) {
            ChatCallLogical chatCallLogical = this.chatCallLogical;
            if (chatCallLogical != null && (callIcon = chatCallLogical.getCallIcon()) != null) {
                value2 = callIcon.getValue();
            } else {
                value2 = null;
            }
            if (!Intrinsics.areEqual(value2, C1721490un2.LIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void setChatCallLogical(ChatCallLogical chatCallLogical) {
        this.chatCallLogical = chatCallLogical;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI$observerChange$1", f = "ChatCallUI.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI$observerChange$1, reason: invalid class name */
    /* loaded from: classes9.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatCallUI.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                StateFlow<AbstractC1721480un1> callIcon = ChatCallUI.this.getLogic().getCallIcon();
                final ChatCallUI chatCallUI = ChatCallUI.this;
                FlowCollector<? super AbstractC1721480un1> flowCollector = new FlowCollector() { // from class: X.0QVt
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        ChatCallUI chatCallUI2 = chatCallUI;
                        chatCallUI2.updateCallIcon(chatCallUI2.getBinding(), (AbstractC1721480un1) obj2);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (callIcon.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI$observerChange$2", f = "ChatCallUI.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI$observerChange$2, reason: invalid class name */
    /* loaded from: classes9.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatCallUI.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Flow flowDrop = FlowKt.drop(ChatCallUI.this.getLogic().getOnlineState(), 0);
                final ChatCallUI chatCallUI = ChatCallUI.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0QVu
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Object obj3 = chatCallUI.toggleGreenDot(((Boolean) obj2).booleanValue(), true, continuation);
                        if (obj3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return Unit.INSTANCE;
                        }
                        return obj3;
                    }
                };
                this.label = 1;
                if (flowDrop.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatCallUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.titleController$delegate = getInjectionAware().LJIIIZ(this, TitleController.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = (Context) getInjectionAware().LIZ(Context.class, "title_zoom_context");
        if (context != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), layoutResource(), parent, false)) != null) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return super.onCreateView(parent);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI$observerChange$3", f = "ChatCallUI.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI$observerChange$3, reason: invalid class name */
    /* loaded from: classes9.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatCallUI.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                final StateFlow<AbstractC1721480un1> callIcon = ChatCallUI.this.getLogic().getCallIcon();
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<Boolean>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI$observerChange$3$invokeSuspend$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                        Object objCollect = callIcon.collect(new AnonymousClass2(flowCollector), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI$observerChange$3$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI$observerChange$3$invokeSuspend$$inlined$map$1$2", f = "ChatCallUI.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI$observerChange$3$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            public Object L$0;
                            public int label;
                            public /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.a = flowCollector;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                            /*
                                r5 = this;
                                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI$observerChange$3$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L39
                                r4 = r7
                                com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI$observerChange$3$invokeSuspend$$inlined$map$1$2$1 r4 = (com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI$observerChange$3$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                                int r2 = r4.label
                                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                r0 = r2 & r1
                                if (r0 == 0) goto L39
                                int r2 = r2 - r1
                                r4.label = r2
                            L12:
                                java.lang.Object r1 = r4.result
                                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r4.label
                                r2 = 1
                                if (r0 == 0) goto L25
                                if (r0 != r2) goto L3f
                                kotlin.ResultKt.throwOnFailure(r1)
                            L22:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L25:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                                boolean r0 = r6 instanceof X.C1721490un2
                                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
                                r4.label = r2
                                java.lang.Object r0 = r1.emit(r0, r4)
                                if (r0 != r3) goto L22
                                return r3
                            L39:
                                com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI$observerChange$3$invokeSuspend$$inlined$map$1$2$1 r4 = new com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI$observerChange$3$invokeSuspend$$inlined$map$1$2$1
                                r4.<init>(r7)
                                goto L12
                            L3f:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI$observerChange$3$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                });
                final ChatCallUI chatCallUI = ChatCallUI.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0QVv
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        ((Boolean) obj2).booleanValue();
                        chatCallUI.refreshSlot();
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        int i;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        C1721470un0 binding = getBinding();
        updateCallIcon(binding, getLogic().getCallIcon().getValue());
        ImImageView imImageView = binding.LIZJ;
        if (getLogic().getOnlineState().getValue().booleanValue()) {
            i = 0;
        } else {
            i = 8;
        }
        imImageView.setVisibility(i);
        observerChange();
        checkIMActionDisable();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreatedOpt(View myView) {
        int i;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreatedOpt(myView);
        C1721470un0 binding = getBinding();
        updateCallIcon(binding, getLogic().getCallIcon().getValue());
        ImImageView imImageView = binding.LIZJ;
        if (getLogic().getOnlineState().getValue().booleanValue()) {
            i = 0;
        } else {
            i = 8;
        }
        imImageView.setVisibility(i);
        checkIMActionDisable();
    }

    public final void updateCallIcon(C1721470un0 c1721470un0, AbstractC1721480un1 abstractC1721480un1) {
        if (!Intrinsics.areEqual(abstractC1721480un1, C1721490un2.LIZ)) {
            if (abstractC1721480un1 instanceof C1721450umy) {
                C1721450umy c1721450umy = (C1721450umy) abstractC1721480un1;
                if (c1721450umy.LIZIZ == null) {
                    c1721470un0.LIZ.setVisibility(8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1721470un0.LIZ, new View.OnClickListener() { // from class: X.04jH
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1220404jH.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1220404jH viewOnClickListenerC1220404jH, View view) {
                            String simpleName;
                            viewOnClickListenerC1220404jH.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1220404jH.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.tit1.com3.ChatCallUI$updateCallIcon$1$1", "com_ss_android_ugc_aweme_im_business_chat_feature_title_component_ChatCallUI$updateCallIcon$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                } else {
                    c1721470un0.LIZ.setVisibility(0);
                    c1721470un0.LIZ.setImageResource(c1721450umy.LIZIZ.intValue());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1721470un0.LIZ, new ACListenerS53S0100000_16(this, 77));
                    C1435805cv.LIZJ(c1721470un0.LIZ, ((Context) getInjectionAware().get(Context.class, null)).getString(R.string.__res_0x7f113b51));
                }
                if (c1721450umy.LIZ == null) {
                    c1721470un0.LIZIZ.setVisibility(8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1721470un0.LIZIZ, new View.OnClickListener() { // from class: X.04jI
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1220504jI.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1220504jI viewOnClickListenerC1220504jI, View view) {
                            String simpleName;
                            viewOnClickListenerC1220504jI.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1220504jI.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.tit1.com3.ChatCallUI$updateCallIcon$1$3", "com_ss_android_ugc_aweme_im_business_chat_feature_title_component_ChatCallUI$updateCallIcon$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    return;
                } else {
                    c1721470un0.LIZIZ.setVisibility(0);
                    c1721470un0.LIZIZ.setImageResource(c1721450umy.LIZ.intValue());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1721470un0.LIZIZ, new ACListenerS53S0100000_16(this, 78));
                    C1435805cv.LIZJ(c1721470un0.LIZIZ, ((Context) getInjectionAware().get(Context.class, null)).getString(R.string.__res_0x7f114cae));
                    return;
                }
            }
            if (abstractC1721480un1 instanceof C1721460umz) {
                c1721470un0.LIZ.setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1721470un0.LIZ, new View.OnClickListener() { // from class: X.04jJ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1220604jJ.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1220604jJ viewOnClickListenerC1220604jJ, View view) {
                        String simpleName;
                        viewOnClickListenerC1220604jJ.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1220604jJ.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.tit1.com3.ChatCallUI$updateCallIcon$1$5", "com_ss_android_ugc_aweme_im_business_chat_feature_title_component_ChatCallUI$updateCallIcon$1$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                c1721470un0.LIZIZ.setVisibility(0);
                c1721470un0.LIZIZ.setImageResource(((C1721460umz) abstractC1721480un1).LIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1721470un0.LIZIZ, new ACListenerS53S0100000_16(this, 79));
                C1435805cv.LIZJ(c1721470un0.LIZIZ, ((Context) getInjectionAware().get(Context.class, null)).getString(R.string.__res_0x7f113b65));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public final Object toggleGreenDot(final boolean z, boolean z2, Continuation<? super Unit> continuation) {
        boolean z3;
        float f;
        final ImImageView imImageView = getBinding().LIZJ;
        int i = 0;
        if (imImageView.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 == z) {
            return Unit.INSTANCE;
        }
        if (z2) {
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
            cancellableContinuationImpl.initCancellability();
            AnimatorSet animatorSet = new AnimatorSet();
            float f2 = 0.0f;
            if (z) {
                f = 0.0f;
                f2 = 1.0f;
            } else {
                f = 1.0f;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(imImageView, (Property<ImImageView, Float>) View.ALPHA, f, f2), ObjectAnimator.ofFloat(imImageView, (Property<ImImageView, Float>) View.SCALE_X, f, f2), ObjectAnimator.ofFloat(imImageView, (Property<ImImageView, Float>) View.SCALE_Y, f, f2));
            animatorSet.setDuration(300L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.097k
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    imImageView.setVisibility(0);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    int i2;
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    ImImageView imImageView2 = imImageView;
                    if (z) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    imImageView2.setVisibility(i2);
                    ExtensionsKt.LIZLLL(cancellableContinuationImpl, new Object());
                }
            });
            animatorSet.start();
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return result;
            }
            return Unit.INSTANCE;
        }
        if (!z) {
            i = 8;
        }
        imImageView.setVisibility(i);
        return Unit.INSTANCE;
    }
}
