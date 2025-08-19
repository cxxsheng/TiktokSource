package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import X.C1719260ujR;
import X.C1723450uqC;
import X.C1750190vXK;
import X.C23604096p;
import X.InterfaceC1728110uxi;
import X.InterfaceC373650Ee8;
import Y.AConsumerS121S0100000_34;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarPrioritySetting;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApiDyeHelper;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips2.ConfigableRipsServiceLogic;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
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

/* loaded from: classes29.dex */
public final class ChatStickTopBarServiceLogic extends ConfigableRipsServiceLogic<C1719260ujR> implements ChatStickTopBarServiceApi {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final SessionInfo d;
    public final ReadOnlyProperty e;
    public final MutableLiveData<Conversation> f;
    public List<GeneralFloatingBarConfig> g;
    public Set<String> h;
    public final MutableLiveData<Boolean> i;
    public final MutableLiveData<List<GeneralFloatingBar>> j;
    public final MutableLiveData k;
    public Map<String, Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final ConcurrentHashMap<Integer, InterfaceC373650Ee8> f10477m;
    public final Type n;
    public final Type o;
    public Disposable p;

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceApi
    public final LiveData<List<GeneralFloatingBar>> getBarList() {
        return this.k;
    }

    public final Conversation LJIJ() {
        return this.f.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatStickTopBarServiceLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        q = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        Disposable disposable2 = this.p;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.p) != null) {
            disposable.dispose();
        }
        this.f10477m.clear();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
        if (Intrinsics.areEqual(this.i.getValue(), Boolean.TRUE) && LJIJ() != null) {
            LJIIZILJ("onResume");
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        final String localKV;
        super.onCreate();
        final ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(this, 492);
        Conversation conversationLJIJ = LJIJ();
        if (conversationLJIJ != null) {
            localKV = conversationLJIJ.getLocalKV("KEY_FLOATING_BAR_CANCEL_RECORD");
        } else {
            localKV = null;
        }
        if (localKV != null && localKV.length() != 0) {
            Observable.create(new ObservableOnSubscribe() { // from class: X.0246
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Set<String>> it) {
                    Set<String> setEmptySet;
                    Intrinsics.checkNotNullParameter(it, "it");
                    try {
                        setEmptySet = (Set) GsonUtil.LIZIZ(localKV, this.o);
                        if (setEmptySet == null) {
                            setEmptySet = SetsKt__SetsKt.emptySet();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fou.chatsticktopbar.ChatStickTopBarServiceLogic$loadLocalCancelRecord$ob$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog2.LIZJ(IMModuleTag.NewFloatingBar, "parse localCancelJson error:" + e + ", localCancelJson:" + localKV);
                        setEmptySet = SetsKt__SetsKt.emptySet();
                    }
                    it.onNext(setEmptySet);
                }
            }).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new Function1<Set<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$loadLocalCancelRecord$ob$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Set<? extends String> set) {
                    Set<? extends String> set2 = set;
                    Function1<Set<String>, Unit> function1 = aLambdaS918S0100000_34;
                    Intrinsics.checkNotNull(set2);
                    function1.invoke(set2);
                    return Unit.INSTANCE;
                }
            }, 42), new AConsumerS121S0100000_34(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$loadLocalCancelRecord$ob$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    aLambdaS918S0100000_34.invoke(SetsKt__SetsKt.emptySet());
                    return Unit.INSTANCE;
                }
            }, 42));
        } else {
            aLambdaS918S0100000_34.invoke(SetsKt__SetsKt.emptySet());
        }
        Flow flowFlowCombine = FlowKt.flowCombine(FlowLiveDataConversions.asFlow(this.i), FlowLiveDataConversions.asFlow(this.f), new ChatStickTopBarServiceLogic$onCreate$combinedFlow$1(null));
        IMLog2.LJIIJ(IMModuleTag.NewFloatingBar, "template load start", null);
        final Function1<List<? extends GeneralFloatingBarConfig>, Unit> function1 = new Function1<List<? extends GeneralFloatingBarConfig>, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic.onCreate.2
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends GeneralFloatingBarConfig> list) {
                List<? extends GeneralFloatingBarConfig> template = list;
                Intrinsics.checkNotNullParameter(template, "template");
                ChatStickTopBarServiceLogic chatStickTopBarServiceLogic = ChatStickTopBarServiceLogic.this;
                chatStickTopBarServiceLogic.g = template;
                chatStickTopBarServiceLogic.i.setValue(Boolean.TRUE);
                IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("template loaded:");
                sb.append(template);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return Unit.INSTANCE;
            }
        };
        IMKevaConfig.Companion.getClass();
        final String floatingBarTemplate = C1750190vXK.LIZ().getFloatingBarTemplate();
        if (floatingBarTemplate.length() == 0) {
            CommonNetApiUtil.LIZ.queryFloatingBarConfigs(ImApiDyeHelper.LIZ(false)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(function1, (Function1<? super List<? extends Emoji>, Unit>) 491), 42), new AConsumerS121S0100000_34(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$loadTemplate$disposable$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadFloatingBarTemplate fail：");
                    sb.append(th);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    function1.invoke(CollectionsKt__CollectionsKt.emptyList());
                    return Unit.INSTANCE;
                }
            }, 42));
        } else {
            Observable.create(new ObservableOnSubscribe() { // from class: X.0247
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<List<GeneralFloatingBarConfig>> emitter) {
                    List<GeneralFloatingBarConfig> listEmptyList;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    try {
                        listEmptyList = (List) GsonUtil.LIZIZ(floatingBarTemplate, this.n);
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fou.chatsticktopbar.ChatStickTopBarServiceLogic$loadTemplate$ob$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog2.LIZJ(IMModuleTag.NewFloatingBar, "parse template error:" + e + ", templateJson:" + floatingBarTemplate);
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    emitter.onNext(listEmptyList);
                }
            }).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new Function1<List<? extends GeneralFloatingBarConfig>, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$loadTemplate$ob$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends GeneralFloatingBarConfig> list) {
                    List<? extends GeneralFloatingBarConfig> list2 = list;
                    Function1<List<GeneralFloatingBarConfig>, Unit> function12 = function1;
                    Intrinsics.checkNotNull(list2);
                    function12.invoke(list2);
                    return Unit.INSTANCE;
                }
            }, 42), new AConsumerS121S0100000_34(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$loadTemplate$ob$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    function1.invoke(CollectionsKt__CollectionsKt.emptyList());
                    return Unit.INSTANCE;
                }
            }, 42));
        }
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass3(flowFlowCombine, this, null), 3, null);
        ((ConversationInfoServiceLogic) this.e.getValue(this, q[0])).h.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C23604096p(new ALambdaS918S0100000_34(this, 493)));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceApi
    public final void deleteLocalCancelRecord(String barId) {
        Intrinsics.checkNotNullParameter(barId, "barId");
        this.h.remove(barId);
        Conversation conversationLJIJ = LJIJ();
        if (conversationLJIJ != null) {
            ConversationExtKt.LLLII(conversationLJIJ, "KEY_FLOATING_BAR_CANCEL_RECORD", GsonUtil.LJIIIZ(this.h), true);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$onCreate$3", f = "ChatStickTopBarServiceLogic.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$onCreate$3, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Flow<Pair<Boolean, Conversation>> $combinedFlow;
        public int label;
        public final /* synthetic */ ChatStickTopBarServiceLogic this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Flow<? extends Pair<Boolean, ? extends Conversation>> flow, ChatStickTopBarServiceLogic chatStickTopBarServiceLogic, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$combinedFlow = flow;
            this.this$0 = chatStickTopBarServiceLogic;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$combinedFlow, this.this$0, continuation);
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
                Flow<Pair<Boolean, Conversation>> flow = this.$combinedFlow;
                final ChatStickTopBarServiceLogic chatStickTopBarServiceLogic = this.this$0;
                FlowCollector<? super Pair<Boolean, Conversation>> flowCollector = new FlowCollector() { // from class: X.0vbq
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        String strLJJJIL;
                        Map<String, Integer> mapEmptyMap;
                        Pair pair = (Pair) obj2;
                        Boolean bool = (Boolean) pair.getFirst();
                        Conversation conversation = (Conversation) pair.getSecond();
                        boolean z = true;
                        String conversationId = null;
                        if (bool.booleanValue() && conversation != null) {
                            ChatStickTopBarServiceLogic chatStickTopBarServiceLogic2 = chatStickTopBarServiceLogic;
                            ChatStickTopBarPrioritySetting chatStickTopBarPrioritySetting = ChatStickTopBarPrioritySetting.LIZ;
                            String chatType = ((C1719260ujR) chatStickTopBarServiceLogic2.c).LIZ;
                            if (Intrinsics.areEqual(chatType, "2")) {
                                strLJJJIL = ConversationExtKt.LJJJIL(conversation);
                            } else {
                                strLJJJIL = "";
                            }
                            chatStickTopBarPrioritySetting.getClass();
                            Intrinsics.checkNotNullParameter(chatType, "chatType");
                            C777460UUz[] c777460UUzArr = (C777460UUz[]) ChatStickTopBarPrioritySetting.LIZJ.getValue();
                            int length = c777460UUzArr.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    break;
                                }
                                C777460UUz c777460UUz = c777460UUzArr[i2];
                                if (Intrinsics.areEqual(c777460UUz.LIZ(), chatType) && Intrinsics.areEqual(c777460UUz.LIZJ(), strLJJJIL)) {
                                    mapEmptyMap = c777460UUz.LIZIZ();
                                    if (mapEmptyMap == null) {
                                        break;
                                    }
                                } else {
                                    i2++;
                                }
                            }
                            C777460UUz[] c777460UUzArr2 = ChatStickTopBarPrioritySetting.LIZIZ;
                            int length2 = c777460UUzArr2.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length2) {
                                    break;
                                }
                                C777460UUz c777460UUz2 = c777460UUzArr2[i3];
                                if (Intrinsics.areEqual(c777460UUz2.LIZ(), chatType) && Intrinsics.areEqual(c777460UUz2.LIZJ(), strLJJJIL)) {
                                    mapEmptyMap = c777460UUz2.LIZIZ();
                                    if (mapEmptyMap == null) {
                                        break;
                                    }
                                } else {
                                    i3++;
                                }
                            }
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                            chatStickTopBarServiceLogic2.l = mapEmptyMap;
                            chatStickTopBarServiceLogic.LJIIZILJ("combinedFlow");
                        } else {
                            IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("combinedFlow is not ready:templateReady=");
                            sb.append(bool);
                            sb.append(",conversation=空？");
                            if (conversation != null) {
                                z = false;
                            }
                            sb.append(z);
                            sb.append(",cid=");
                            if (conversation != null) {
                                conversationId = conversation.getConversationId();
                            }
                            sb.append(conversationId);
                            IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb));
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceApi
    public final void doLocalCancel(String barId) {
        Intrinsics.checkNotNullParameter(barId, "barId");
        this.h.add(barId);
        Conversation conversationLJIJ = LJIJ();
        if (conversationLJIJ != null) {
            ConversationExtKt.LLLII(conversationLJIJ, "KEY_FLOATING_BAR_CANCEL_RECORD", GsonUtil.LJIIIZ(this.h), true);
        }
        LJIIZILJ("doLocalCancel");
    }

    public final void LJIIZILJ(String str) {
        boolean z;
        String conversationId;
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from:");
        sb.append(str);
        sb.append(", templateReady=");
        sb.append(this.i.getValue());
        sb.append(",conversation=空？");
        if (LJIJ() == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(",cid=");
        Conversation conversationLJIJ = LJIJ();
        if (conversationLJIJ != null) {
            conversationId = conversationLJIJ.getConversationId();
        } else {
            conversationId = null;
        }
        sb.append(conversationId);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (Intrinsics.areEqual(this.i.getValue(), Boolean.TRUE) && LJIJ() != null) {
            Conversation conversationLJIJ2 = LJIJ();
            if (conversationLJIJ2 != null) {
                ConversationExtKt.LJJIL(conversationLJIJ2, new ALambdaS918S0100000_34(this, 490));
                return;
            }
            return;
        }
        IMLog2.LJIIL(iMModuleTag, "templateReady is false, so abort generateNewestBarModelList");
    }

    public final void LJIL(int i, InterfaceC373650Ee8 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!Intrinsics.areEqual(this.f10477m.get(Integer.valueOf(i)), interceptor)) {
            if (this.f10477m.get(Integer.valueOf(i)) != null) {
                IMLog2.LJIIL(IMModuleTag.NewFloatingBar, "registerFeatureInterceptor redundant!!!");
            }
            this.f10477m.put(Integer.valueOf(i), interceptor);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatStickTopBarServiceLogic(InterfaceC1728110uxi ripsContext, C1719260ujR config) {
        super(ripsContext, config, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(config, "config");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = sessionInfo;
        this.e = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
        this.f = new MutableLiveData<>(C1723450uqC.LIZ().LJII(sessionInfo.getConversationId()));
        this.g = CollectionsKt__CollectionsKt.emptyList();
        this.h = new LinkedHashSet();
        this.i = new MutableLiveData<>(Boolean.FALSE);
        MutableLiveData<List<GeneralFloatingBar>> mutableLiveData = new MutableLiveData<>();
        this.j = mutableLiveData;
        this.k = mutableLiveData;
        this.f10477m = new ConcurrentHashMap<>();
        this.n = new TypeToken<List<? extends GeneralFloatingBarConfig>>() { // from class: X.024a
        }.getType();
        this.o = new TypeToken<Set<? extends String>>() { // from class: X.088Y
        }.getType();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJI(java.lang.Long r7, kotlin.coroutines.Continuation<? super java.lang.String> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$getNickName2Of$1
            if (r0 == 0) goto L6d
            r5 = r8
            com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$getNickName2Of$1 r5 = (com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$getNickName2Of$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6d
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L3b
            if (r0 != r3) goto L76
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic) r0
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            com.ss.android.ugc.aweme.im.service.model.IMUser r1 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r1
            if (r1 == 0) goto L73
            com.bytedance.im.core.model.Conversation r0 = r0.LJIJ()
            if (r0 == 0) goto L39
            java.lang.String r0 = r0.getConversationId()
        L34:
            java.lang.String r0 = X.C1729700v0H.LIZIZ(r1, r0)
            return r0
        L39:
            r0 = 0
            goto L34
        L3b:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0FF8 r2 = new X.0FF8
            r2.<init>()
            java.lang.String r1 = java.lang.String.valueOf(r7)
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZ = r1
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam$Scene r0 = com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam.Scene.CACHE_DB_NET
            r2.LIZIZ(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.setting.ImFetchUserCheckUidFixSettings.LIZ()
            r1 = r0 ^ 1
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LJII = r1
            java.lang.String r1 = "NewTopMsgServiceLogic-generateTopMsgContent-sender"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LJ = r1
            r5.L$0 = r6
            r5.label = r3
            java.lang.Object r1 = com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJIJJLI(r0, r5)
            if (r1 != r4) goto L6b
            return r4
        L6b:
            r0 = r6
            goto L26
        L6d:
            com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$getNickName2Of$1 r5 = new com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$getNickName2Of$1
            r5.<init>(r6, r8)
            goto L12
        L73:
            java.lang.String r0 = ""
            return r0
        L76:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic.LJIJI(java.lang.Long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceApi
    public final Object globalRemoveInterceptor(GeneralFloatingBar generalFloatingBar, Continuation<? super Boolean> continuation) {
        ConcurrentHashMap<Integer, InterfaceC373650Ee8> concurrentHashMap = this.f10477m;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, InterfaceC373650Ee8> entry : concurrentHashMap.entrySet()) {
            if (entry.getKey().intValue() == generalFloatingBar.getBarType()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        InterfaceC373650Ee8 interfaceC373650Ee8 = (InterfaceC373650Ee8) CollectionsKt___CollectionsKt.firstOrNull(linkedHashMap.values());
        String conversationId = null;
        if (interfaceC373650Ee8 == null) {
            return null;
        }
        Conversation conversationLJIJ = LJIJ();
        if (conversationLJIJ != null) {
            conversationId = conversationLJIJ.getConversationId();
        }
        return interfaceC373650Ee8.LJIILIIL(conversationId, generalFloatingBar, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJJ(com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel r8, com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarConfig r9, kotlin.coroutines.Continuation<? super java.lang.String> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$matchAndCombineBadgeText$1
            if (r0 == 0) goto Ld4
            r4 = r10
            com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$matchAndCombineBadgeText$1 r4 = (com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$matchAndCombineBadgeText$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Ld4
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 1
            if (r0 == 0) goto L66
            if (r0 != r5) goto Ldb
            java.lang.Object r2 = r4.L$0
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r3 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.NewFloatingBar
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "matchAndCombineBarText:"
            r1.append(r0)
            T r0 = r2.element
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIL(r3, r0)
            T r0 = r2.element
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L63
            T r0 = r2.element
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L63
            T r0 = r2.element
            java.lang.String r0 = (java.lang.String) r0
            int r1 = java.lang.Integer.parseInt(r0)
            r0 = 99
            if (r1 <= r0) goto L63
            java.lang.String r0 = "99"
            r2.element = r0
        L63:
            T r0 = r2.element
            return r0
        L66:
            kotlin.ResultKt.throwOnFailure(r1)
            r6 = 0
            if (r9 != 0) goto L82
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.NewFloatingBar
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "matchAndCombineBarText error, template is null,while ext is "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r0)
            return r6
        L82:
            java.util.List r0 = r8.LIZ()
            if (r0 == 0) goto L8e
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto La3
        L8e:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.NewFloatingBar
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "matchAndCombineBarText warning, ext.barData is null,while ext is "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIL(r2, r0)
        La3:
            java.util.List r1 = r8.LIZ()
            if (r1 != 0) goto Lad
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        Lad:
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            java.lang.String r0 = r9.getBadgePlace()
            if (r0 != 0) goto Lba
            java.lang.String r0 = ""
        Lba:
            r2.element = r0
            kotlinx.coroutines.flow.Flow r1 = kotlinx.coroutines.flow.FlowKt.asFlow(r1)
            com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$matchAndCombineBadgeText$2 r0 = new com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$matchAndCombineBadgeText$2
            r0.<init>(r7, r2, r6)
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.onEach(r1, r0)
            r4.L$0 = r2
            r4.label = r5
            java.lang.Object r0 = kotlinx.coroutines.flow.FlowKt.collect(r0, r4)
            if (r0 != r3) goto L26
            return r3
        Ld4:
            com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$matchAndCombineBadgeText$1 r4 = new com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$matchAndCombineBadgeText$1
            r4.<init>(r7, r10)
            goto L12
        Ldb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic.LJIJJ(com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel, com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0269  */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILLIIL(com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel r14, java.util.List<X.C373660Ee9> r15, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar> r16) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic.LJIILLIIL(com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Path cross not found for [B:58:0x017f, B:69:0x01ac], limit reached: 88 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01d6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00f7 -> B:12:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0101 -> B:12:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x012d -> B:11:0x0051). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0130 -> B:12:0x0056). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJJLI(com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel r18, com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarConfig r19, java.util.List<X.C373660Ee9> r20, kotlin.coroutines.Continuation<? super java.lang.CharSequence> r21) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic.LJIJJLI(com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel, com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarConfig, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
