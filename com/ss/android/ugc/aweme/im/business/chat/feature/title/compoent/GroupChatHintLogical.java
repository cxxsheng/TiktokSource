package com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent;

import X.AbstractC1721230umc;
import X.C1710500uVJ;
import X.C1723450uqC;
import X.C1745020vOz;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C514670K0g;
import X.C568800MCl;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.cache.LIRSCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatHintLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupConversationQueryServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatUILogicStartOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.ActiveType;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes29.dex */
public final class GroupChatHintLogical extends ChatHintLogical {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatAvatarApi$delegate;
    public final ReadOnlyProperty conversationQueryServiceLogic$delegate;
    public final ReadOnlyProperty groupMemberServiceLogic$delegate;
    public boolean isGroupOnlineCntHasShow;
    public Pair<Boolean, String> mLastActiveStatus;
    public final StringBuilder mLogBuilder;
    public final GroupSessionInfo sessionInfo;
    public final ReadOnlyProperty titleController$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public boolean needFirstFrameOpt() {
        return ImEnterChatUILogicStartOptExp.LIZ();
    }

    private final ChatAvatarApi getChatAvatarApi() {
        return (ChatAvatarApi) this.chatAvatarApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final GroupConversationQueryServiceLogic getConversationQueryServiceLogic() {
        return (GroupConversationQueryServiceLogic) this.conversationQueryServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final GroupMemberServiceLogic getGroupMemberServiceLogic() {
        return (GroupMemberServiceLogic) this.groupMemberServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void observerDataAfterBootFinish() {
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass1(null), 3, null);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupChatHintLogical.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupChatHintLogical.class, "conversationQueryServiceLogic", "getConversationQueryServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GroupChatHintLogical.class, "groupMemberServiceLogic", "getGroupMemberServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupMemberServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GroupChatHintLogical.class, "chatAvatarApi", "getChatAvatarApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/component/ChatAvatarApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatHintLogical
    public void onClickHint() {
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.CHAT_PULL, this.sessionInfo.getConversationId());
        if (groupActiveInfoLJIIIZ != null) {
            Integer activeType = groupActiveInfoLJIIIZ.getActiveType();
            int value = ActiveType.GROUP_MEMBER_ACTIVE.getValue();
            if (activeType != null && activeType.intValue() == value) {
                C1745020vOz.LJIIIIZZ((Context) getInjectionAware().get(Context.class, null), ((Context) getInjectionAware().get(Context.class, null)).getString(R.string.__res_0x7f111279), 0, 12);
                C1866710yZG.LJFF("group_online_cnt_click", ((C1849320y7D) C1866710yZG.LIZLLL()).builder());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MutableLiveData<C1710500uVJ> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        super.onCreate();
        GroupMemberServiceLogic groupMemberServiceLogic = getGroupMemberServiceLogic();
        if (groupMemberServiceLogic != null && (mutableLiveData2 = groupMemberServiceLogic.g) != null) {
            mutableLiveData2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514670K0g(new ALambdaS896S0100000_12(this, 375)));
        }
        GroupConversationQueryServiceLogic conversationQueryServiceLogic = getConversationQueryServiceLogic();
        if (conversationQueryServiceLogic != null && (mutableLiveData = conversationQueryServiceLogic.d) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514670K0g(new ALambdaS918S0100000_34(this, 448)));
        }
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass3(null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onCreateOpt() {
        MutableLiveData<C1710500uVJ> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        GroupMemberServiceLogic groupMemberServiceLogic = getGroupMemberServiceLogic();
        if (groupMemberServiceLogic != null && (mutableLiveData2 = groupMemberServiceLogic.g) != null) {
            mutableLiveData2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514670K0g(new ALambdaS896S0100000_12(this, 376)));
        }
        GroupConversationQueryServiceLogic conversationQueryServiceLogic = getConversationQueryServiceLogic();
        if (conversationQueryServiceLogic != null && (mutableLiveData = conversationQueryServiceLogic.d) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514670K0g(new ALambdaS918S0100000_34(this, 449)));
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$observerDataAfterBootFinish$1", f = "GroupChatHintUI.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$observerDataAfterBootFinish$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupChatHintLogical.this.new AnonymousClass1(continuation);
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
                final StateFlow<AbstractC1721230umc> titleScene = GroupChatHintLogical.this.getTitleController().getTitleScene();
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<Boolean>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$observerDataAfterBootFinish$1$invokeSuspend$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                        Object objCollect = titleScene.collect(new AnonymousClass2(flowCollector), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$observerDataAfterBootFinish$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$observerDataAfterBootFinish$1$invokeSuspend$$inlined$map$1$2", f = "GroupChatHintUI.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$observerDataAfterBootFinish$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
                                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$observerDataAfterBootFinish$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L3d
                                r4 = r7
                                com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$observerDataAfterBootFinish$1$invokeSuspend$$inlined$map$1$2$1 r4 = (com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$observerDataAfterBootFinish$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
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
                                boolean r0 = r6.LIZIZ()
                                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
                                r4.label = r2
                                java.lang.Object r0 = r1.emit(r0, r4)
                                if (r0 != r3) goto L22
                                return r3
                            L3d:
                                com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$observerDataAfterBootFinish$1$invokeSuspend$$inlined$map$1$2$1 r4 = new com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$observerDataAfterBootFinish$1$invokeSuspend$$inlined$map$1$2$1
                                r4.<init>(r7)
                                goto L12
                            L43:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$observerDataAfterBootFinish$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                });
                final GroupChatHintLogical groupChatHintLogical = GroupChatHintLogical.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0Knb
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        ((Boolean) obj2).booleanValue();
                        groupChatHintLogical.updateHint(false);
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$onCreate$3", f = "GroupChatHintUI.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$onCreate$3, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupChatHintLogical.this.new AnonymousClass3(continuation);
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
                final StateFlow<AbstractC1721230umc> titleScene = GroupChatHintLogical.this.getTitleController().getTitleScene();
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<Boolean>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$onCreate$3$invokeSuspend$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                        Object objCollect = titleScene.collect(new AnonymousClass2(flowCollector), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$onCreate$3$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$onCreate$3$invokeSuspend$$inlined$map$1$2", f = "GroupChatHintUI.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$onCreate$3$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
                                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$onCreate$3$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L3d
                                r4 = r7
                                com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$onCreate$3$invokeSuspend$$inlined$map$1$2$1 r4 = (com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$onCreate$3$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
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
                                boolean r0 = r6.LIZIZ()
                                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
                                r4.label = r2
                                java.lang.Object r0 = r1.emit(r0, r4)
                                if (r0 != r3) goto L22
                                return r3
                            L3d:
                                com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$onCreate$3$invokeSuspend$$inlined$map$1$2$1 r4 = new com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$onCreate$3$invokeSuspend$$inlined$map$1$2$1
                                r4.<init>(r7)
                                goto L12
                            L43:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical$onCreate$3$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                });
                final GroupChatHintLogical groupChatHintLogical = GroupChatHintLogical.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0Knc
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        ((Boolean) obj2).booleanValue();
                        groupChatHintLogical.updateHint(false);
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

    public final void onGetConversation(Conversation conversation) {
        if (conversation == null) {
            return;
        }
        this.mLogBuilder.append(((LIRSCache) C1723450uqC.LIZ().LJIILIIL()).size());
        this.mLogBuilder.append(" ");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("conversation_id", this.sessionInfo.getConversationId());
        String string = this.mLogBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        int length = string.length();
        if (length > 200) {
            String strSubstring = string.substring(length - 200, length);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            linkedHashMap.put("tag", strSubstring);
        } else {
            linkedHashMap.put("tag", string);
        }
        linkedHashMap.put("error", String.valueOf(this.sessionInfo.getEnterFrom()));
        C568800MCl.LJIIJ("empty_conversation", linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateHint(boolean r19) {
        /*
            r18 = this;
            com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager r0 = com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager.LIZ
            com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene r1 = com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene.CHAT_PULL
            r2 = r18
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r0 = r2.sessionInfo
            java.lang.String r0 = r0.getConversationId()
            com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo r6 = com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager.LJIIIZ(r1, r0)
            if (r6 == 0) goto Lfa
            java.lang.String r8 = r6.getToastContent()
        L16:
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r0 = r2.sessionInfo
            java.lang.String r13 = r0.getGroupDescription()
            r10 = 1
            r15 = 0
            r11 = r19
            if (r13 == 0) goto Lcf
            int r0 = r13.length()
            if (r0 == 0) goto Lcf
            boolean r0 = r2.isGroupOnlineCntHasShow
            if (r0 != 0) goto L51
            if (r6 == 0) goto L51
            java.lang.Integer r3 = r6.getActiveType()
            com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.ActiveType r0 = com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.ActiveType.GROUP_MEMBER_ACTIVE
            int r1 = r0.getValue()
            if (r3 == 0) goto L51
            int r0 = r3.intValue()
            if (r0 != r1) goto L51
            X.0LpS r0 = X.C1866710yZG.LIZLLL()
            X.0y7D r0 = (X.C1849320y7D) r0
            java.util.Map r1 = r0.builder()
            java.lang.String r0 = "group_online_cnt_show"
            X.C1866710yZG.LJFF(r0, r1)
            r2.isGroupOnlineCntHasShow = r10
        L51:
            kotlin.Pair r5 = new kotlin.Pair
            if (r6 == 0) goto Lcd
            boolean r0 = r6.getOnline()
        L59:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r5.<init>(r0, r8)
            kotlin.Pair<java.lang.Boolean, java.lang.String> r0 = r2.mLastActiveStatus
            if (r0 == 0) goto Lb1
            if (r6 == 0) goto Lb1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            boolean r0 = r6.getOnline()
            if (r1 != r0) goto Lb1
        L79:
            r2.mLastActiveStatus = r5
            X.0umv r7 = new X.0umv
            com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController r0 = r2.getTitleController()
            kotlinx.coroutines.flow.StateFlow r0 = r0.getTitleScene()
            java.lang.Object r0 = r0.getValue()
            X.0umc r0 = (X.AbstractC1721230umc) r0
            boolean r14 = r0.LIZIZ()
            r17 = 44
            r12 = r7
            r16 = r11
            r12.<init>(r13, r14, r15, r16, r17)
        L97:
            com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarApi r1 = r2.getChatAvatarApi()
            if (r6 == 0) goto La1
            boolean r15 = r6.getOnline()
        La1:
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r0 = r2.sessionInfo
            r1.updateActiveView(r15, r0)
            kotlin.jvm.internal.ALambdaS918S0100000_34 r1 = new kotlin.jvm.internal.ALambdaS918S0100000_34
            r0 = 450(0x1c2, float:6.3E-43)
            r1.<init>(r7, r0)
            r2.setState(r1)
            return
        Lb1:
            java.lang.Object r0 = r5.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r4 = r0.booleanValue()
            java.lang.Object r3 = r5.getSecond()
            java.lang.String r3 = (java.lang.String) r3
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r0 = r2.sessionInfo
            java.lang.String r1 = r0.getConversationId()
            java.lang.String r0 = "online_status_chat_show"
            X.C1848800y6N.LLFF(r0, r3, r1, r10, r4)
            goto L79
        Lcd:
            r0 = 0
            goto L59
        Lcf:
            X.0umv r7 = new X.0umv
            if (r8 == 0) goto Lf8
            int r0 = r8.length()
            if (r0 == 0) goto Lf8
            com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController r0 = r2.getTitleController()
            kotlinx.coroutines.flow.StateFlow r0 = r0.getTitleScene()
            java.lang.Object r0 = r0.getValue()
            X.0umc r0 = (X.AbstractC1721230umc) r0
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto Lf8
            r9 = 1
        Lee:
            if (r8 != 0) goto Lf2
            java.lang.String r8 = ""
        Lf2:
            r12 = 36
            r7.<init>(r8, r9, r10, r11, r12)
            goto L97
        Lf8:
            r9 = 0
            goto Lee
        Lfa:
            r8 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintLogical.updateHint(boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatHintLogical(InjectionAware injectionAware, GroupSessionInfo sessionInfo) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.sessionInfo = sessionInfo;
        this.titleController$delegate = getInjectionAware().LJIIIZ(this, TitleController.class, null);
        this.conversationQueryServiceLogic$delegate = getInjectionAware().LJI(this, GroupConversationQueryServiceLogic.class, null);
        this.groupMemberServiceLogic$delegate = getInjectionAware().LJI(this, GroupMemberServiceLogic.class, null);
        this.chatAvatarApi$delegate = getInjectionAware().LJIIIZ(this, ChatAvatarApi.class, null);
        this.mLogBuilder = new StringBuilder();
    }
}
