package com.ss.android.ugc.aweme.im.business.chat.feature.title;

import X.AbstractC1721230umc;
import X.C0UUS;
import X.C1708080uRP;
import X.C1711170uWO;
import X.C1720520ulT;
import X.C1720940um9;
import X.C1721020umH;
import X.C1721170umW;
import X.C1721190umY;
import X.C1721210uma;
import X.C1721340umn;
import X.C1722330uoO;
import X.C1881430yx0;
import X.C559630LqQ;
import X.C575160MaN;
import X.InterfaceC1728110uxi;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.LeaveHalfUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.container.FunctionContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.container.LeftContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.container.RightContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.container.TitleContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.NothingNestedLogical;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.root.thread.ThreadTitleContainerUI;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.root.thread.ThreadTitleLogical;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class TitleUI2 extends NestedRipsUI<TitleLogical, C0UUS> implements TitleApi {
    public static final C1721210uma Companion = new Object() { // from class: X.0uma
    };
    public final C1721190umY actionParam;
    public final LiveData<Boolean> halfModeChange;
    public final ViewTreeObserver.OnGlobalLayoutListener rootLayoutListener;
    public final SessionInfo sessionInfo;
    public final Runnable spaceAdjust;
    public boolean spaceAdjustPending;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d3705;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final void addDebugTag() {
    }

    public C1721190umY getActionParam() {
        return this.actionParam;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleApi
    public LiveData<Boolean> getHalfModeChange() {
        return this.halfModeChange;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C0UUS initialState() {
        return new C0UUS(false);
    }

    private final void startInjection() {
        RipsDslKt.scopedData(this, new ALambdaS918S0100000_34(this, 446));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleApi
    public void onHalfChatExpandFinish() {
        LiveData<Boolean> halfModeChange = getHalfModeChange();
        Intrinsics.checkNotNull(halfModeChange, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.Boolean>");
        halfModeChange.setValue(Boolean.TRUE);
        ((TitleLogical) getLogic()).onSetFullScreen();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onStop() {
        super.onStop();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getMyView().getViewTreeObserver(), this.rootLayoutListener);
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2.observeUIState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0UUS) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881430yx0(new ALambdaS918S0100000_34(this, 445)));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleApi
    public void closeHalfChatRoom() {
        RipsChatRoomFragment ripsChatRoomFragment;
        C1721020umH c1721020umH = LeaveHalfUI.Companion;
        Object obj = getInjectionAware().get(Fragment.class, null);
        if (obj instanceof RipsChatRoomFragment) {
            ripsChatRoomFragment = (RipsChatRoomFragment) obj;
        } else {
            ripsChatRoomFragment = null;
        }
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        c1721020umH.getClass();
        C1721020umH.LIZ(ripsChatRoomFragment, sessionInfo);
    }

    public final C1721170umW getBinding() {
        return new C1721170umW(getBindingView(R.id.lnf), getBindingView(R.id.vx1), getBindingView(R.id.function_container), getBindingView(R.id.r5__res_0x7f0a77b1), (FrameLayout) getBindingView(R.id._0pv_res_0x7f0aade3));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void resetTitleBg() {
        /*
            r5 = this;
            boolean r0 = r5.getViewInstalled()
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.sessionInfo
            java.lang.String r0 = r0.getConversationId()
            boolean r0 = X.C575160MaN.LIZ(r0)
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.sessionInfo
            boolean r0 = r0.isGroupChat()
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.sessionInfo
            boolean r0 = r0.isInPadMode()
            if (r0 != 0) goto L71
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r5.sessionInfo
            android.view.View r4 = r5.getMyView()
            android.view.View r0 = r5.getMyView()
            android.graphics.drawable.Drawable r0 = r0.getBackground()
            r3 = 0
            if (r0 == 0) goto L89
            android.graphics.drawable.Drawable$ConstantState r0 = r0.getConstantState()
            if (r0 == 0) goto L89
            android.graphics.drawable.Drawable r2 = r0.newDrawable()
        L3d:
            java.lang.String r0 = "titleBar"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r1 == 0) goto L72
            boolean r0 = r1.getFromHalfScreen()
            if (r0 != 0) goto L72
            java.lang.String r1 = r1.getConversationId()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = X.C1722330uoO.LIZ(r0, r1)
            if (r0 == 0) goto L72
            java.lang.String r0 = "#00000000"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
        L5c:
            X.C1721340umn.LJ(r0, r4, r2)
            java.lang.String r2 = X.C1721340umn.LIZ(r0)
            android.content.Context r1 = r4.getContext()
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L6e
            r3 = r1
            android.app.Activity r3 = (android.app.Activity) r3
        L6e:
            X.C1721340umn.LIZLLL(r3, r2)
        L71:
            return
        L72:
            boolean r0 = X.C1720520ulT.LIZJ
            if (r0 == 0) goto L7d
            java.lang.String r0 = X.C1720520ulT.LIZ
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            goto L5c
        L7d:
            android.content.Context r1 = r4.getContext()
            r0 = 2131099720(0x7f060048, float:1.7811801E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            goto L5c
        L89:
            r2 = r3
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2.resetTitleBg():void");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        startInjection();
        C1721190umY actionParam = getActionParam();
        boolean z = true;
        boolean z2 = false;
        if (actionParam != null && actionParam.b) {
            return;
        }
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo instanceof SingleSessionInfo) {
            IMUser fromUser = ((SingleSessionInfo) sessionInfo).getFromUser();
            if (fromUser == null || fromUser.isOverSeaUser() != 1) {
                z = false;
            }
            z2 = z;
        }
        if (!PlatformAbility.LIZIZ.getAccount().getCurUser().isOverseaNewUser() && !z2) {
            LeftContainerUI leftContainerUI = new LeftContainerUI(getRipsContext());
            linkToParent(leftContainerUI);
            getRipsContext().LJFF(new C1720940um9(this, R.id.lnf), leftContainerUI, LeftContainerUI.class, NothingNestedLogical.class, C1708080uRP.class);
            if (this.sessionInfo.isThreadChat()) {
                ThreadTitleContainerUI threadTitleContainerUI = new ThreadTitleContainerUI(getRipsContext());
                linkToParent(threadTitleContainerUI);
                getRipsContext().LJFF(new C1720940um9(this, R.id.vx1), threadTitleContainerUI, ThreadTitleContainerUI.class, ThreadTitleLogical.class, C1711170uWO.class);
            } else {
                TitleContainerUI titleContainerUI = new TitleContainerUI(getRipsContext());
                linkToParent(titleContainerUI);
                getRipsContext().LJFF(new C1720940um9(this, R.id.vx1), titleContainerUI, TitleContainerUI.class, NothingNestedLogical.class, C1708080uRP.class);
                FunctionContainerUI functionContainerUI = new FunctionContainerUI(getRipsContext());
                linkToParent(functionContainerUI);
                getRipsContext().LJFF(new C1720940um9(this, R.id.function_container), functionContainerUI, FunctionContainerUI.class, NothingNestedLogical.class, C1708080uRP.class);
            }
            RightContainerUI rightContainerUI = new RightContainerUI(getRipsContext());
            linkToParent(rightContainerUI);
            getRipsContext().LJFF(new C1720940um9(this, R.id.r5__res_0x7f0a77b1), rightContainerUI, RightContainerUI.class, NothingNestedLogical.class, C1708080uRP.class);
            return;
        }
        LeftContainerUI leftContainerUI2 = new LeftContainerUI(getRipsContext());
        linkToParent(leftContainerUI2);
        getRipsContext().LJFF(new C1720940um9(this, R.id.lnf), leftContainerUI2, LeftContainerUI.class, NothingNestedLogical.class, C1708080uRP.class);
        TitleContainerUI titleContainerUI2 = new TitleContainerUI(getRipsContext());
        linkToParent(titleContainerUI2);
        getRipsContext().LJFF(new C1720940um9(this, R.id.vx1), titleContainerUI2, TitleContainerUI.class, NothingNestedLogical.class, C1708080uRP.class);
    }

    private final <T extends View> T getBindingView(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), i);
        if (t2 == null || (t2 instanceof ViewStub)) {
            return null;
        }
        return t2;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2$onViewCreated$2", f = "TitleUI2.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2$onViewCreated$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TitleUI2.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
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
                MutableStateFlow<AbstractC1721230umc> titleScene = ((TitleLogical) TitleUI2.this.getLogic()).getTitleScene();
                final TitleUI2 titleUI2 = TitleUI2.this;
                FlowCollector<? super AbstractC1721230umc> flowCollector = new FlowCollector() { // from class: X.0umZ
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        titleUI2.updateContainer((AbstractC1721230umc) obj2);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (titleScene.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2$onViewCreated$3", f = "TitleUI2.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2$onViewCreated$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TitleUI2.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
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
                MutableStateFlow<Boolean> customBackground = ((TitleLogical) TitleUI2.this.getLogic()).getCustomBackground();
                final MutableStateFlow<AbstractC1721230umc> titleScene = ((TitleLogical) TitleUI2.this.getLogic()).getTitleScene();
                Flow flowCombine = FlowKt.combine(customBackground, new Flow<Boolean>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2$onViewCreated$3$invokeSuspend$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                        Object objCollect = titleScene.collect(new AnonymousClass2(flowCollector), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2$onViewCreated$3$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2$onViewCreated$3$invokeSuspend$$inlined$map$1$2", f = "TitleUI2.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2$onViewCreated$3$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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

                        /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                            /*
                                r5 = this;
                                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2$onViewCreated$3$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L3d
                                r4 = r7
                                com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2$onViewCreated$3$invokeSuspend$$inlined$map$1$2$1 r4 = (com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2$onViewCreated$3$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                                int r2 = r4.label
                                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                r0 = r2 & r1
                                if (r0 == 0) goto L3d
                                int r2 = r2 - r1
                                r4.label = r2
                            L12:
                                java.lang.Object r1 = r4.result
                                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r4.label
                                r2 = 1
                                if (r0 == 0) goto L25
                                if (r0 != r2) goto L43
                                kotlin.ResultKt.throwOnFailure(r1)
                            L22:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L25:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                                X.0umc r6 = (X.AbstractC1721230umc) r6
                                boolean r0 = r6.LIZ()
                                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
                                r4.label = r2
                                java.lang.Object r0 = r1.emit(r0, r4)
                                if (r0 != r3) goto L22
                                return r3
                            L3d:
                                com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2$onViewCreated$3$invokeSuspend$$inlined$map$1$2$1 r4 = new com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2$onViewCreated$3$invokeSuspend$$inlined$map$1$2$1
                                r4.<init>(r7)
                                goto L12
                            L43:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2$onViewCreated$3$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                }, C02733.INSTANCE);
                final TitleUI2 titleUI2 = TitleUI2.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0umV
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Pair pair = (Pair) obj2;
                        titleUI2.updateBackground(((Boolean) pair.getFirst()).booleanValue(), ((Boolean) pair.getSecond()).booleanValue());
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowCombine.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2$onViewCreated$3$3, reason: invalid class name and collision with other inner class name */
        public /* synthetic */ class C02733 extends AdaptedFunctionReference implements Function3<Boolean, Boolean, Continuation<? super Pair<? extends Boolean, ? extends Boolean>>, Object>, SuspendFunction {
            public static final C02733 INSTANCE = new C02733();

            public C02733() {
                super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
            }

            public final Object invoke(boolean z, boolean z2, Continuation<? super Pair<Boolean, Boolean>> continuation) {
                return AnonymousClass3.invokeSuspend$lambda$1(z, z2, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Boolean bool2, Continuation<? super Pair<? extends Boolean, ? extends Boolean>> continuation) {
                return invoke(bool.booleanValue(), bool2.booleanValue(), (Continuation<? super Pair<Boolean, Boolean>>) continuation);
            }
        }

        public static final /* synthetic */ Object invokeSuspend$lambda$1(boolean z, boolean z2, Continuation continuation) {
            return new Pair(Boxing.boxBoolean(z), Boxing.boxBoolean(z2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateContainer(X.AbstractC1721230umc r6) {
        /*
            r5 = this;
            X.0umW r2 = r5.getBinding()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.sessionInfo
            boolean r0 = r0.isThreadChat()
            r3 = 8
            if (r0 == 0) goto L57
            android.view.View r0 = r2.LIZJ
            if (r0 == 0) goto L15
            r0.setVisibility(r3)
        L15:
            r6.getClass()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.sessionInfo
            boolean r0 = r0.isThreadChat()
            if (r0 == 0) goto L53
            r4 = 17
        L22:
            android.view.View r0 = r2.LIZIZ
            r3 = 0
            if (r0 == 0) goto L51
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
        L2b:
            boolean r0 = r1 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto L38
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            if (r1 == 0) goto L38
            int r0 = r1.gravity
            if (r0 != r4) goto L38
        L37:
            return
        L38:
            android.view.View r2 = r2.LIZIZ
            if (r2 == 0) goto L37
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            boolean r0 = r1 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto L4d
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            if (r1 == 0) goto L4d
            r0 = r4 | 16
            r1.gravity = r0
            r3 = r1
        L4d:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r3)
            return
        L51:
            r1 = r3
            goto L2b
        L53:
            r4 = 8388611(0x800003, float:1.1754948E-38)
            goto L22
        L57:
            android.view.View r1 = r2.LIZJ
            if (r1 == 0) goto L15
            boolean r0 = r6 instanceof X.C1721240umd
            if (r0 != 0) goto L6d
            boolean r0 = r6 instanceof X.C1721220umb
            if (r0 == 0) goto L72
            r6.getClass()
            r0 = r6
            X.0umb r0 = (X.C1721220umb) r0
            boolean r0 = r0.LIZIZ
            if (r0 != 0) goto L6e
        L6d:
            r3 = 0
        L6e:
            r1.setVisibility(r3)
            goto L15
        L72:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2.updateContainer(X.0umc):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleApi
    public Animator getTitleBgAnimator(boolean z) {
        final Drawable drawableNewDrawable;
        final Activity activity;
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        final int i;
        Drawable.ConstantState constantState;
        if (getViewInstalled() && C575160MaN.LIZ(this.sessionInfo.getConversationId()) && this.sessionInfo.isGroupChat()) {
            SessionInfo sessionInfo = this.sessionInfo;
            final View titleBar = getMyView();
            Drawable background = getMyView().getBackground();
            if (background != null && (constantState = background.getConstantState()) != null) {
                drawableNewDrawable = constantState.newDrawable();
            } else {
                drawableNewDrawable = null;
            }
            Intrinsics.checkNotNullParameter(titleBar, "titleBar");
            if (sessionInfo != null) {
                try {
                    if (!sessionInfo.getFromHalfScreen() && C1722330uoO.LIZ(Boolean.FALSE, sessionInfo.getConversationId())) {
                        return C1721340umn.LIZIZ(z, titleBar, drawableNewDrawable);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.tit1.uti.TitleBarHelper", "gstatitbarbgani3", "java/lang/Throwable", ProfileManager.VERSION);
                    C559630LqQ.LJFF(String.valueOf(th.getMessage()), false, false, false, 14);
                    IMLog.LIZJ(String.valueOf(th.getMessage()));
                    return null;
                }
            }
            Context context = titleBar.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (C1720520ulT.LIZJ) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C1720520ulT.LIZ);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(titleBar.getContext(), R.color.BGPrimary);
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(titleBar.getContext(), R.color.__res_0x7f060eb8);
            if (!z) {
                i = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            } else {
                i = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
            }
            if (!z) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
            }
            final ArgbEvaluator argbEvaluator = new ArgbEvaluator();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            final int i2 = i;
            final int i3 = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            final Activity activity2 = activity;
            final Drawable drawable = drawableNewDrawable;
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0umS
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Float f;
                    Integer num;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null && f.floatValue() >= 0.0f && f.floatValue() <= 1.0f) {
                        Object objEvaluate = argbEvaluator.evaluate(f.floatValue(), Integer.valueOf(i2), Integer.valueOf(i3));
                        if ((objEvaluate instanceof Integer) && (num = (Integer) objEvaluate) != null) {
                            C1721340umn.LIZLLL(activity2, C1721340umn.LIZ(num.intValue()));
                            C1721340umn.LJ(num.intValue(), titleBar, drawable);
                        }
                    }
                }
            });
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            final Activity activity3 = activity;
            final Drawable drawable2 = drawableNewDrawable;
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0umU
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
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    C1721340umn.LIZLLL(activity, C1721340umn.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
                    C1721340umn.LJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, titleBar, drawableNewDrawable);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    C1721340umn.LIZLLL(activity3, C1721340umn.LIZ(i));
                    C1721340umn.LJ(i, titleBar, drawable2);
                }
            });
            return valueAnimatorOfFloat;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        addDebugTag();
        ViewGroup.LayoutParams layoutParams = myView.getLayoutParams();
        if (layoutParams != null) {
            Context context = myView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.height = ZoomUtils.LJI(context, 44);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(myView, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(myView.getViewTreeObserver(), this.rootLayoutListener);
            checkTitleSpace(getBinding(), true);
            AbstractC1721230umc abstractC1721230umc = (AbstractC1721230umc) getInjectionAware().get(AbstractC1721230umc.class, "title_init_scene");
            updateContainer(abstractC1721230umc);
            ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass2(null), 7);
            updateBackground(((TitleLogical) getLogic()).getCustomBackground().getValue().booleanValue(), abstractC1721230umc.LIZ());
            BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass3(null), 3, null);
            observeUIState();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TitleUI2(InterfaceC1728110uxi ripsContext, C1721190umY c1721190umY) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        TaskPriority taskPriority = TaskPriority.High;
        super(ripsContext, false, false, taskPriority, taskPriority, DisplayTiming.WithFirstFrame);
        this.actionParam = c1721190umY;
        this.rootLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0umT
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                TitleUI2 titleUI2 = this.a;
                if (!titleUI2.spaceAdjustPending && titleUI2.checkTitleSpace(titleUI2.getBinding(), false)) {
                    TitleUI2 titleUI22 = this.a;
                    titleUI22.spaceAdjustPending = true;
                    TimonTransmit.android_view_View_post(titleUI22.getMyView(), this.a.spaceAdjust);
                }
            }
        };
        this.spaceAdjust = new Runnable() { // from class: X.0umX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TitleUI2 titleUI2 = this.a;
                titleUI2.checkTitleSpace(titleUI2.getBinding(), true);
                this.a.spaceAdjustPending = false;
            }
        };
        this.halfModeChange = new MutableLiveData();
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    private final /* synthetic */ <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindWithId(T t2, int i) {
        linkToParent(t2);
        InterfaceC1728110uxi ripsContext = getRipsContext();
        C1720940um9 c1720940um9 = new C1720940um9(this, i);
        Intrinsics.reifiedOperationMarker(4, "T");
        Intrinsics.reifiedOperationMarker(4, "L");
        Intrinsics.reifiedOperationMarker(4, "S");
        ripsContext.LJFF(c1720940um9, t2, RipsUI.class, BasicRipsLogic.class, State.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean checkTitleSpace(C1721170umW c1721170umW, boolean z) {
        Pair pair;
        LinearLayout.LayoutParams layoutParams;
        int width;
        int width2;
        int width3;
        int width4;
        ((TitleLogical) getLogic()).getTitleScene().getValue().getClass();
        ViewGroup.LayoutParams layoutParams2 = null;
        boolean z2 = false;
        if (this.sessionInfo.isThreadChat()) {
            View view = c1721170umW.LIZ;
            if (view != null) {
                width = view.getWidth();
            } else {
                width = 0;
            }
            View view2 = c1721170umW.LIZLLL;
            if (view2 != null) {
                width2 = view2.getWidth();
            } else {
                width2 = 0;
            }
            int iMax = Math.max(width, width2);
            View view3 = c1721170umW.LIZ;
            if (view3 != null) {
                width3 = view3.getWidth();
            } else {
                width3 = 0;
            }
            Integer numValueOf = Integer.valueOf(iMax - width3);
            View view4 = c1721170umW.LIZLLL;
            if (view4 != null) {
                width4 = view4.getWidth();
            } else {
                width4 = 0;
            }
            pair = new Pair(numValueOf, Integer.valueOf(iMax - width4));
        } else {
            pair = new Pair(0, Integer.valueOf(ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 4)));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        FrameLayout frameLayout = c1721170umW.LJ;
        if (frameLayout != null) {
            layoutParams2 = frameLayout.getLayoutParams();
        }
        if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null && (layoutParams.leftMargin != iIntValue || layoutParams.rightMargin != iIntValue2)) {
            z2 = true;
            if (z) {
                layoutParams.leftMargin = iIntValue;
                layoutParams.rightMargin = iIntValue2;
                FrameLayout frameLayout2 = c1721170umW.LJ;
                if (frameLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
                }
            }
        }
        return z2;
    }

    public final void updateBackground(boolean z, boolean z2) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        GradientDrawable gradientDrawable;
        float fLJI;
        if (z) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = 0;
        } else if (ABIMExperienceOptPart1.LJIILJJIL()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = ABIMExperienceOptPart1.LJIILL();
        } else if (C1720520ulT.LIZJ) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C1720520ulT.LIZ);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.BGPrimary);
        }
        View myView = getMyView();
        Drawable background = getMyView().getBackground();
        if (!(background instanceof GradientDrawable) || (gradientDrawable = (GradientDrawable) background) == null) {
            gradientDrawable = new GradientDrawable();
        }
        gradientDrawable.mutate();
        gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        if (z2) {
            fLJI = ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 8);
        } else {
            fLJI = 0.0f;
        }
        gradientDrawable.setCornerRadii(new float[]{fLJI, fLJI, fLJI, fLJI, 0.0f, 0.0f, 0.0f, 0.0f});
        myView.setBackground(gradientDrawable);
    }
}
