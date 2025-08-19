package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention;

import X.C1720910um6;
import X.C1720930um8;
import X.C1722670uow;
import X.C1722680uox;
import X.C1723450uqC;
import X.C1754050vdY;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C393590FOo;
import X.InterfaceC1720920um7;
import X.InterfaceC1728110uxi;
import X.InterfaceC559030LpS;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import java.util.HashSet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes29.dex */
public final class HighIntentionUI extends RipsUI<HighIntentionLogic, C1722680uox> implements InterfaceC1720920um7 {
    public final C1722680uox initState;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1528;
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
    public C1722680uox initialState() {
        return this.initState;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1722680uox provideInitialState() {
        return this.initState;
    }

    public void refreshSlot() {
        C1720930um8.LIZ(this);
    }

    @Override // X.InterfaceC1720920um7
    public C1720910um6 provideSize() {
        return new C1720910um6(-2, -2);
    }

    @Override // X.InterfaceC1720920um7
    public boolean needShow() {
        C1722680uox state = getLogic().getState();
        if (state == null) {
            state = this.initState;
        }
        return state.a;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        String str;
        super.onResume();
        C1722680uox value = getUiState().getValue();
        if (value != null && value.a) {
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            C1722680uox value2 = getUiState().getValue();
            if (value2 != null) {
                str = value2.b;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "6-已留资")) {
                ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("button_status", "不支持");
            } else if (Intrinsics.areEqual(str, "6-高意向")) {
                ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("button_status", "已打标");
            } else {
                ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("button_status", "未打标");
            }
            C1866710yZG.LJFF("im_chat_setTagBtn_mv", ((C1849320y7D) interfaceC559030LpSLIZLLL).builder());
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionUI$onViewCreated$5", f = "HighIntentionUI.kt", i = {2}, l = {91, 92, 97}, m = "invokeSuspend", n = {"popWindow"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionUI$onViewCreated$5, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $key;
        public final /* synthetic */ View $myView;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(String str, View view, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$myView = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HighIntentionUI.this.new AnonymousClass5(this.$key, this.$myView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionUI$onViewCreated$5$1", f = "HighIntentionUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionUI$onViewCreated$5$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<C1722680uox, Continuation<? super Boolean>, Object> {
            public /* synthetic */ Object L$0;
            public int label;

            public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(C1722680uox c1722680uox, Continuation<? super Boolean> continuation) {
                return ((BaseContinuationImpl) create(c1722680uox, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(((C1722680uox) this.L$0).a);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x007d A[RETURN] */
        /* JADX WARN: Type inference failed for: r3v4, types: [android.widget.PopupWindow] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r7.label
                r4 = 3
                r5 = 2
                r6 = 1
                if (r0 == 0) goto L26
                if (r0 == r6) goto L42
                if (r0 == r5) goto L50
                if (r0 != r4) goto L7e
                java.lang.Object r3 = r7.L$0
                android.widget.PopupWindow r3 = (android.widget.PopupWindow) r3
                kotlin.ResultKt.throwOnFailure(r8)
            L18:
                com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionUI r0 = com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionUI.this
                boolean r0 = r0.isDestroyed()
                if (r0 != 0) goto L23
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(r3)
            L23:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L26:
                kotlin.ResultKt.throwOnFailure(r8)
                com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionUI r0 = com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionUI.this
                androidx.lifecycle.LiveData r0 = r0.getUiState()
                kotlinx.coroutines.flow.Flow r3 = com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt.LIZ(r0)
                com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionUI$onViewCreated$5$1 r1 = new com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionUI$onViewCreated$5$1
                r0 = 0
                r1.<init>(r0)
                r7.label = r6
                java.lang.Object r0 = kotlinx.coroutines.flow.FlowKt.first(r3, r1, r7)
                if (r0 != r2) goto L45
                return r2
            L42:
                kotlin.ResultKt.throwOnFailure(r8)
            L45:
                r7.label = r5
                r0 = 100
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r7)
                if (r0 != r2) goto L53
                return r2
            L50:
                kotlin.ResultKt.throwOnFailure(r8)
            L53:
                X.0vdY r1 = X.C1754050vdY.LJ()
                java.lang.String r0 = r7.$key
                r1.LJJLJLI(r0, r6)
                X.0yVW r3 = new X.0yVW
                android.view.View r0 = r7.$myView
                android.content.Context r1 = r0.getContext()
                java.lang.String r0 = "getContext(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                r3.<init>(r5, r1)
                android.view.View r0 = r7.$myView
                r3.LJII(r0)
                r7.L$0 = r3
                r7.label = r4
                r0 = 3000(0xbb8, double:1.482E-320)
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r7)
                if (r0 != r2) goto L18
                return r2
            L7e:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionUI.AnonymousClass5.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HighIntentionUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = sessionInfo;
        this.initState = C1722670uow.LIZ(sessionInfo, sessionInfo.getSelectMsgType() == 1, null);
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

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Conversation conversationLJII;
        HashSet labelSet;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1722680uox) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C393590FOo(new ALambdaS918S0100000_34(this, 125)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionUI.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1722680uox) obj).b;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C393590FOo(new ALambdaS897S0100000_13(myView, 188)));
        if (!C1754050vdY.LJ().LJI("sp_key_b2c_high_intention_tips_show") && ((conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId())) == null || (labelSet = conversationLJII.getLabelSet()) == null || !labelSet.contains("6-高意向"))) {
            BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass5("sp_key_b2c_high_intention_tips_show", myView, null), 3, null);
        }
        ViewExtensionKt.LIZJ(myView, new ALambdaS918S0100000_34(this, 126));
    }
}
