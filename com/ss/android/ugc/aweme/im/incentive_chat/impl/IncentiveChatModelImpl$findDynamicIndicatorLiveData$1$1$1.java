package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C1855160yGd;
import X.C1855240yGl;
import X.C1855640yHP;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$findDynamicIndicatorLiveData$1$1$1", f = "IncentiveChatModelImpl.kt", i = {0, 1}, l = {1849, 1871}, m = "invokeSuspend", n = {"startTime", "startTime"}, s = {"J$0", "J$0"})
/* loaded from: classes5.dex */
public final class IncentiveChatModelImpl$findDynamicIndicatorLiveData$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ boolean $isGroup;
    public final /* synthetic */ MutableLiveData<C1855240yGl> $mutableLiveData;
    public final /* synthetic */ Conversation $this_apply;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ IncentiveChatModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatModelImpl$findDynamicIndicatorLiveData$1$1$1(boolean z, IncentiveChatModelImpl incentiveChatModelImpl, String str, MutableLiveData<C1855240yGl> mutableLiveData, Conversation conversation, Continuation<? super IncentiveChatModelImpl$findDynamicIndicatorLiveData$1$1$1> continuation) {
        super(2, continuation);
        this.$isGroup = z;
        this.this$0 = incentiveChatModelImpl;
        this.$conversationId = str;
        this.$mutableLiveData = mutableLiveData;
        this.$this_apply = conversation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveChatModelImpl$findDynamicIndicatorLiveData$1$1$1(this.$isGroup, this.this$0, this.$conversationId, this.$mutableLiveData, this.$this_apply, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$findDynamicIndicatorLiveData$1$1$1$1", f = "IncentiveChatModelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$findDynamicIndicatorLiveData$1$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1855240yGl>, Object> {
        public final /* synthetic */ Conversation $this_apply;
        public int label;
        public final /* synthetic */ IncentiveChatModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Conversation conversation, IncentiveChatModelImpl incentiveChatModelImpl, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_apply = conversation;
            this.this$0 = incentiveChatModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_apply, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1855240yGl> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Conversation conversation = this.$this_apply;
                this.this$0.getClass();
                String localKV = conversation.getLocalKV("incentive_chat_enter_chat_server_data");
                Conversation conversation2 = this.$this_apply;
                this.this$0.getClass();
                String localKV2 = conversation2.getLocalKV("incentive_chat_bytesync_server_data");
                String strLJIIL = this.this$0.LJ;
                if (strLJIIL == null) {
                    strLJIIL = C1855160yGd.LIZ().LJIIL();
                }
                Conversation conversation3 = this.$this_apply;
                this.this$0.getClass();
                return new C1855240yGl(strLJIIL, localKV, localKV2, conversation3.getLocalKV("incentive_chat_command_message_server_data"), 1);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$findDynamicIndicatorLiveData$1$1$1$2", f = "IncentiveChatModelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$findDynamicIndicatorLiveData$1$1$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1855240yGl>, Object> {
        public final /* synthetic */ Conversation $this_apply;
        public int label;
        public final /* synthetic */ IncentiveChatModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Conversation conversation, IncentiveChatModelImpl incentiveChatModelImpl, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_apply = conversation;
            this.this$0 = incentiveChatModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_apply, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1855240yGl> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Conversation conversation = this.$this_apply;
                this.this$0.getClass();
                String localKV = conversation.getLocalKV("incentive_chat_enter_chat_server_data");
                Conversation conversation2 = this.$this_apply;
                this.this$0.getClass();
                String localKV2 = conversation2.getLocalKV("incentive_chat_bytesync_server_data");
                String strLJIIL = this.this$0.LJ;
                if (strLJIIL == null) {
                    strLJIIL = C1855160yGd.LIZ().LJIIL();
                }
                return new C1855240yGl(strLJIIL, localKV, localKV2, (String) null, 17);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ChatRelation value;
        long jCurrentTimeMillis;
        LiveData liveData;
        ChatRelation value2;
        long jCurrentTimeMillis2;
        LiveData liveData2;
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    jCurrentTimeMillis = this.J$0;
                    liveData = (LiveData) this.L$0;
                    ResultKt.throwOnFailure(objWithContext);
                    liveData.setValue(objWithContext);
                    IMModuleTag iMModuleTag = IMModuleTag.DYNAMIC_INDICATOR;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("query dynamic indicator from db cost time:");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb.append("，isGroup=");
                    sb.append(this.$isGroup);
                    sb.append("，conversationId=");
                    sb.append(this.$conversationId);
                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                jCurrentTimeMillis2 = this.J$0;
                liveData2 = (LiveData) this.L$0;
                ResultKt.throwOnFailure(objWithContext);
                liveData2.setValue(objWithContext);
                IMModuleTag iMModuleTag2 = IMModuleTag.DYNAMIC_INDICATOR;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("query dynamic indicator from db cost time:");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                sb2.append("，isGroup=");
                sb2.append(this.$isGroup);
                sb2.append("，conversationId=");
                sb2.append(this.$conversationId);
                IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            }
        } else {
            ResultKt.throwOnFailure(objWithContext);
            boolean z = this.$isGroup;
            if (z) {
                MutableLiveData<ChatRelation> mutableLiveData = this.this$0.LJJJJIZL(z).get(this.$conversationId);
                if (mutableLiveData != null && (value2 = mutableLiveData.getValue()) != null && C1855640yHP.LIZLLL(value2)) {
                    jCurrentTimeMillis2 = System.currentTimeMillis();
                    liveData2 = this.$mutableLiveData;
                    CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_apply, this.this$0, null);
                    this.L$0 = liveData2;
                    this.J$0 = jCurrentTimeMillis2;
                    this.label = 1;
                    objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    liveData2.setValue(objWithContext);
                    IMModuleTag iMModuleTag22 = IMModuleTag.DYNAMIC_INDICATOR;
                    StringBuilder sb22 = StringBuilderCache.get();
                    sb22.append("query dynamic indicator from db cost time:");
                    sb22.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                    sb22.append("，isGroup=");
                    sb22.append(this.$isGroup);
                    sb22.append("，conversationId=");
                    sb22.append(this.$conversationId);
                    IMLog2.LIZ(iMModuleTag22, StringBuilderCache.release(sb22), null);
                } else {
                    MutableLiveData<C1855240yGl> mutableLiveData2 = this.$mutableLiveData;
                    String strLJIIL = this.this$0.LJ;
                    if (strLJIIL == null) {
                        strLJIIL = C1855160yGd.LIZ().LJIIL();
                    }
                    mutableLiveData2.setValue(new C1855240yGl(strLJIIL, (String) null, (String) null, (String) null, 1));
                }
            } else {
                MutableLiveData<ChatRelation> mutableLiveData3 = this.this$0.LJJJJIZL(z).get(this.$conversationId);
                if (mutableLiveData3 != null && (value = mutableLiveData3.getValue()) != null && C1855640yHP.LIZLLL(value)) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    liveData = this.$mutableLiveData;
                    CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_apply, this.this$0, null);
                    this.L$0 = liveData;
                    this.J$0 = jCurrentTimeMillis;
                    this.label = 2;
                    objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO2, anonymousClass2, this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    liveData.setValue(objWithContext);
                    IMModuleTag iMModuleTag3 = IMModuleTag.DYNAMIC_INDICATOR;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("query dynamic indicator from db cost time:");
                    sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb3.append("，isGroup=");
                    sb3.append(this.$isGroup);
                    sb3.append("，conversationId=");
                    sb3.append(this.$conversationId);
                    IMLog2.LIZ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
