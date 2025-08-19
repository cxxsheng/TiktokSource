package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention;

import X.AbstractC1721230umc;
import X.C1710510uVK;
import X.C1722680uox;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C514400Jzf;
import X.C563670Lww;
import android.content.Context;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.internal.IMessageListService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes29.dex */
public final class HighIntentionLogic extends BasicRipsLogic<C1722680uox> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public final ReadOnlyProperty titleController$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        updateState(null);
    }

    private final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(HighIntentionLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(HighIntentionLogic.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MutableLiveData<C1710510uVK> mutableLiveData;
        super.onCreate();
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        ConversationInfoServiceLogic conversationInfoServiceLogic = getConversationInfoServiceLogic();
        if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514400Jzf(new ALambdaS507S0200000_34(this, sessionInfo, 21)));
        }
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass2(null), 3, null);
    }

    public final void handleClick() {
        Long lValueOf;
        Long lValueOf2 = null;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(((SessionInfo) getInjectionAware().get(SessionInfo.class, null)).getConversationId());
        if (Intrinsics.areEqual(C563670Lww.LIZ(conversationLJII), "6-已留资")) {
            C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), "当前用户已留资，可在已留资tab查看", 0, 12);
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("button_status", "不支持");
            C1866710yZG.LJFF("im_chat_setTagBtn_mc", c1849320y7D.builder());
            return;
        }
        if (Intrinsics.areEqual(C563670Lww.LIZ(conversationLJII), "6-高意向")) {
            IMessageListService iMessageListServiceLJI = C1754270vdu.LJI();
            if (conversationLJII != null) {
                lValueOf2 = Long.valueOf(conversationLJII.getConversationShortId());
            }
            iMessageListServiceLJI.LJIIJ(lValueOf2, false);
            C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), "已取消标记为待跟进用户", 0, 12);
            C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D2.LJJIFFI("button_status", "取消标记");
            C1866710yZG.LJFF("im_chat_setTagBtn_mc", c1849320y7D2.builder());
            return;
        }
        IMessageListService iMessageListServiceLJI2 = C1754270vdu.LJI();
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        iMessageListServiceLJI2.LJIIJ(lValueOf, true);
        if (C1754050vdY.LJ().LJI("sp_mark_high_intention_tips_show")) {
            C1754270vdu.LJI().LJI();
            C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), "已标记为待跟进用户", 0, 12);
        } else {
            C1754050vdY.LJ().LJJLJLI("sp_mark_high_intention_tips_show", true);
            C1754270vdu.LJI().LJJIII((Context) getInjectionAware().get(Context.class, null));
        }
        C1849320y7D c1849320y7D3 = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D3.LJJIFFI("button_status", "标记");
        C1866710yZG.LJFF("im_chat_setTagBtn_mc", c1849320y7D3.builder());
    }

    public final void updateState(Conversation conversation) {
        setState(new ALambdaS507S0200000_34(this, conversation, 22));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionLogic$onCreate$2", f = "HighIntentionLogic.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionLogic$onCreate$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HighIntentionLogic.this.new AnonymousClass2(continuation);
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
                StateFlow<AbstractC1721230umc> titleScene = HighIntentionLogic.this.getTitleController().getTitleScene();
                final HighIntentionLogic highIntentionLogic = HighIntentionLogic.this;
                FlowCollector<? super AbstractC1721230umc> flowCollector = new FlowCollector() { // from class: X.0KnT
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        highIntentionLogic.updateState(null);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HighIntentionLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
        this.titleController$delegate = getInjectionAware().LJIIIZ(this, TitleController.class, null);
    }
}
