package com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday;

import X.C09DG;
import X.C09DI;
import X.C0K07;
import X.C1719020uj3;
import X.C1723450uqC;
import X.C1725660utl;
import X.C558860LpB;
import X.InterfaceC1725570utc;
import X.InterfaceC1725670utm;
import Y.AConsumerS121S0100000_34;
import android.content.Context;
import android.os.Handler;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.abtest.ImFixLeakSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.card.LocalMessageMangerInitHelperSingleChat;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.UserLabelInfoViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.AFLambdaS432S0000000_19;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public abstract class LocalMessageLogic extends NestedRipsLogic<C1719020uj3> implements LocalCardApi, C09DG, LocalMessageApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1725660utl Companion;
    public final BehaviorSubject<Boolean> childrenReady;
    public final Handler handler;
    public final BehaviorSubject<Boolean> helperReady;
    public List<Message> initMsg;
    public final TreeSet<InterfaceC1725570utc> insertCard2MsgListReqSet;
    public final Lazy insertNotice2MsgListReqSet$delegate;
    public final List<InterfaceC1725670utm> list;
    public final ReadOnlyProperty listLogicApi$delegate;
    public InfoOtherResponse response;
    public final SessionInfo sessionInfo;
    public Disposable subscribe;
    public final WeakHandler weakHandler;

    public abstract LocalMessageMangerInitHelperSingleChat getInitHelper();

    public abstract C09DI getLocalCardRequestParams(Context context, Conversation conversation, SessionInfo sessionInfo);

    public final BehaviorSubject<Boolean> getChildrenReady() {
        return this.childrenReady;
    }

    public final BehaviorSubject<Boolean> getHelperReady() {
        return this.helperReady;
    }

    public final List<Message> getInitMsg() {
        return this.initMsg;
    }

    public final InfoOtherResponse getResponse() {
        return this.response;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final Disposable getSubscribe() {
        return this.subscribe;
    }

    public final WeakHandler getWeakHandler() {
        return this.weakHandler;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageApi
    public void fetchUserLabelInfoDone() {
        getInitHelper().LIZLLL = true;
    }

    private final HashSet<InterfaceC1725570utc> getInsertNotice2MsgListReqSet() {
        return (HashSet) this.insertNotice2MsgListReqSet$delegate.getValue();
    }

    private final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsLogic
    public void onAllChildrenActive() {
        super.onAllChildrenActive();
        this.childrenReady.onNext(Boolean.TRUE);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0utl] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LocalMessageLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.0utl
        };
    }

    private final InterfaceC1725670utm findFirstShouldShowRequest() {
        Object next;
        Iterator<T> it = this.list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC1725670utm) next).shouldShow()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (InterfaceC1725670utm) next;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.subscribe;
        if (disposable != null) {
            disposable.dispose();
        }
        this.subscribe = null;
        if (ImFixLeakSetting.LIZ()) {
            LocalMessageMangerInitHelperSingleChat initHelper = getInitHelper();
            QmiHandler.removeCallbacks2(initHelper.LIZ, (Runnable) initHelper.LJII.getValue());
        }
    }

    public final void initAddLocalMessage() {
        InterfaceC1725670utm interfaceC1725670utmFindFirstShouldShowRequest = findFirstShouldShowRequest();
        if (interfaceC1725670utmFindFirstShouldShowRequest != null) {
            interfaceC1725670utmFindFirstShouldShowRequest.show();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doInit insertCard2MsgListReqSet size  ");
        sb.append(this.insertCard2MsgListReqSet.size());
        sb.append(" , bottom:");
        sb.append(interfaceC1725670utmFindFirstShouldShowRequest);
        IMLog.i("LocalMessageCardManager", StringBuilderCache.release(sb));
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII != null) {
            C09DI localCardRequestParams = getLocalCardRequestParams((Context) getInjectionAware().get(Context.class, null), conversationLJII, this.sessionInfo);
            findMsgListRequestAndDoAction(localCardRequestParams);
            findNoticeRequestAndDoAction(localCardRequestParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        LocalMessageMangerInitHelperSingleChat initHelper = getInitHelper();
        initHelper.LIZ.postDelayed((Runnable) initHelper.LJII.getValue(), 8000L);
        getListLogicApi().getListUpdateLiveEvent().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K07(new ALambdaS918S0100000_34(this, 238)));
        IMLog.LIZIZ("LocalMessageCardManager", "onCreate");
        BehaviorSubject<Boolean> behaviorSubject = this.helperReady;
        BehaviorSubject<Boolean> behaviorSubject2 = this.childrenReady;
        final AFLambdaS432S0000000_19 aFLambdaS432S0000000_19 = AFLambdaS432S0000000_19.get$arr$(12);
        Observable observableCombineLatest = Observable.combineLatest(behaviorSubject, behaviorSubject2, new BiFunction(aFLambdaS432S0000000_19) { // from class: X.0K48
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS432S0000000_19, "function");
                this.LIZ = aFLambdaS432S0000000_19;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        });
        final AFLambdaS392S0000000_34 aFLambdaS392S0000000_34 = AFLambdaS392S0000000_34.get$arr$(65);
        this.subscribe = observableCombineLatest.filter(new Predicate(aFLambdaS392S0000000_34) { // from class: X.0uti
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS392S0000000_34, "function");
                this.a = aFLambdaS392S0000000_34;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).take(1L).onErrorResumeNext(Observable.empty()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 239), 33));
    }

    public final void setInitMsg(List<Message> list) {
        this.initMsg = list;
    }

    public final void setResponse(InfoOtherResponse infoOtherResponse) {
        this.response = infoOtherResponse;
    }

    public final void setSubscribe(Disposable disposable) {
        this.subscribe = disposable;
    }

    @Override // X.C09DG
    public void onMessageCardCreatedFail(InterfaceC1725570utc request) {
        Intrinsics.checkNotNullParameter(request, "request");
        findNextInsertCardRequest(request);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageApi
    public void regInsertNotice2MsgListReq(InterfaceC1725570utc request) {
        Intrinsics.checkNotNullParameter(request, "request");
        getInsertNotice2MsgListReqSet().add(request);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalCardApi
    public void registerCardHandler(InterfaceC1725670utm handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.list.add(handler);
    }

    private final void findNoticeRequestAndDoAction(C09DI c09di) {
        Iterator<InterfaceC1725570utc> it = getInsertNotice2MsgListReqSet().iterator();
        while (it.hasNext()) {
            InterfaceC1725570utc next = it.next();
            if (next.yC(c09di)) {
                next.Jx0(c09di, this);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageApi
    public void regInsertCard2MsgListReq(InterfaceC1725570utc request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.insertCard2MsgListReqSet.add(request);
        LocalMessageMangerInitHelperSingleChat initHelper = getInitHelper();
        initHelper.getClass();
        if (request instanceof UserLabelInfoViewModel) {
            initHelper.LIZLLL = false;
        }
    }

    private final void findMsgListRequestAndDoAction(C09DI c09di) {
        if (!this.insertCard2MsgListReqSet.isEmpty()) {
            Iterator<InterfaceC1725570utc> it = this.insertCard2MsgListReqSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC1725570utc next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                InterfaceC1725570utc interfaceC1725570utc = next;
                if (interfaceC1725570utc.yC(c09di)) {
                    interfaceC1725570utc.Jx0(c09di, this);
                    return;
                }
            }
        }
    }

    private final void findNextInsertCardRequest(InterfaceC1725570utc interfaceC1725570utc) {
        this.insertCard2MsgListReqSet.remove(interfaceC1725570utc);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII != null) {
            findMsgListRequestAndDoAction(getLocalCardRequestParams((Context) getInjectionAware().get(Context.class, null), conversationLJII, this.sessionInfo));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalMessageLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.listLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "LocalMessageLogic_<init>_handler");
        this.handler = transmitHandler;
        Boolean bool = Boolean.FALSE;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(bool);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.helperReady = behaviorSubjectCreateDefault;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(bool);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.childrenReady = behaviorSubjectCreateDefault2;
        this.list = new ArrayList();
        WeakHandler weakHandler = new WeakHandler(new WeakHandler.IHandler() { // from class: X.0ute
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(android.os.Message message) {
                this.a.handler.sendMessage(message);
            }
        });
        QmiHandler.setName2(weakHandler, "LocalMessageLogic_<init>_weakHandler");
        this.weakHandler = weakHandler;
        this.insertNotice2MsgListReqSet$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(344));
        this.insertCard2MsgListReqSet = new TreeSet<>(new Comparator() { // from class: X.0utd
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                InterfaceC1725570utc interfaceC1725570utc = (InterfaceC1725570utc) obj;
                InterfaceC1725570utc interfaceC1725570utc2 = (InterfaceC1725570utc) obj2;
                if (interfaceC1725570utc != null && interfaceC1725570utc2 != null) {
                    return interfaceC1725570utc.getPriority() - interfaceC1725570utc2.getPriority();
                }
                return -1;
            }
        });
    }

    @Override // X.C09DG
    public void onMessageCardCreated(Message message, InterfaceC1725570utc request, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(request, "request");
        if (z) {
            findNextInsertCardRequest(request);
        }
    }
}
