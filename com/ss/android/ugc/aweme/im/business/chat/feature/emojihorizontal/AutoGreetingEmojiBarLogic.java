package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal;

import X.AbstractC1714740uc9;
import X.C03WC;
import X.C0MQ2;
import X.C1712920uZD;
import X.C1716190ueU;
import X.C1716210ueW;
import X.C1729570v04;
import X.C1729580v05;
import Y.AConsumerS121S0100000_34;
import Y.AOSubscribeS777S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.abtest.ImActionBarErrorFix;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.AutoGreetingEmojiBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.im.sdk.model.GreetEmojiList;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS115S1200000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class AutoGreetingEmojiBarLogic extends GreetingEmojiBarLogic {
    public static final C1716210ueW Companion = new Object() { // from class: X.0ueW
    };
    public static final MutableLiveData<String> curLoadSecUid = new MutableLiveData<>("AutoGreetingEmojiBarLogic_init");
    public static volatile Disposable disposed;
    public static volatile C1716190ueU loadData;
    public boolean isShowed;
    public final Lazy messageModel$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarLogic
    public boolean tryShowOnBootFinished() {
        return false;
    }

    public final boolean isShowed() {
        return this.isShowed;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final AbstractC1714740uc9 getMessageModel() {
        return (AbstractC1714740uc9) this.messageModel$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarLogic
    public void tryShowOnCreate() {
        fetchData(new ALambdaS918S0100000_34(this, 201));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarLogic
    public void closeEmoji() {
        setState(AFLambdaS392S0000000_34.get$arr$(50));
        setHasClosed(true);
        requestToHide();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarLogic, com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        if (ImActionBarErrorFix.LIZ()) {
            setState(AFLambdaS392S0000000_34.get$arr$(51));
        } else {
            super.performShow();
        }
        this.isShowed = true;
    }

    public final GreetEmojiList fetchFromMessage() {
        Object next;
        List<Emoji> jokerEmojiList;
        try {
            AbstractC1714740uc9 messageModel = getMessageModel();
            if (messageModel != null) {
                Iterator<T> it = messageModel.LIZLLL().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((Message) next).getMsgType() == 15) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Message message = (Message) next;
                if (message != null) {
                    IMLog.i("AutoGreetingEmojiBarLogic", "loadData cache from msg 1");
                    C1729580v05 c1729580v05 = C1729570v04.LIZ;
                    SayHelloContent sayHelloContent = (SayHelloContent) CommonExtKt.LJJJZ(message, SayHelloContent.class, true);
                    if (sayHelloContent != null) {
                        jokerEmojiList = sayHelloContent.getJokerEmojiList(message);
                    } else {
                        jokerEmojiList = null;
                    }
                    List<? extends Emoji> listLIZ = C1729570v04.LIZ(jokerEmojiList);
                    if (listLIZ != null && (!listLIZ.isEmpty())) {
                        IMLog.i("AutoGreetingEmojiBarLogic", "loadData cache from msg 2");
                        GreetEmojiList greetEmojiList = new GreetEmojiList();
                        greetEmojiList.setEmojiList(listLIZ);
                        return greetEmojiList;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.aut43", "fetfme", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryShowOnCreate error ");
            sb.append(e);
            IMLog.e("AutoGreetingEmojiBarLogic", StringBuilderCache.release(sb));
        }
        return null;
    }

    public final void setShowed(boolean z) {
        this.isShowed = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoGreetingEmojiBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.messageModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 236));
    }

    @Subscribe
    public final void onDeleteMessage(C0MQ2 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SessionInfo sessionInfo = getSessionInfo();
        if (sessionInfo != null && sessionInfo.isSameConversation(event.LIZ)) {
            closeEmoji();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarLogic, com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarLogicApi
    public void showGreetingMessageBar(C1712920uZD data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<Emoji> listLIZ = data.LIZ();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            setState(new ALambdaS918S0100000_34(data, CameraPositionSearchWaitTime.DEFAULT));
            observePanelChange();
            if (getCurPanelType() == -1 && !getHasClosed()) {
                requestToShow();
                return;
            }
            return;
        }
        IMLog.i("AutoGreetingEmojiBarLogic", "loadData failed because empty ");
    }

    private final void fetchData(final Function1<? super GreetEmojiList, Unit> function1) {
        final String secUid;
        String str;
        GreetEmojiList greetEmojiList;
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        SessionInfo sessionInfo = getSessionInfo();
        if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
            secUid = fromUser.getSecUid();
        } else {
            secUid = null;
        }
        C1716190ueU c1716190ueU = loadData;
        if (c1716190ueU != null) {
            str = c1716190ueU.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, secUid)) {
            IMLog.i("AutoGreetingEmojiBarLogic", "loadData cache 1");
            C1716190ueU c1716190ueU2 = loadData;
            if (c1716190ueU2 != null && (greetEmojiList = c1716190ueU2.LIZIZ) != null) {
                function1.invoke(greetEmojiList);
                return;
            }
        }
        curLoadSecUid.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new Observer<String>() { // from class: X.0ueT
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                String str2;
                C1716190ueU c1716190ueU3 = AutoGreetingEmojiBarLogic.loadData;
                GreetEmojiList greetEmojiList2 = null;
                if (c1716190ueU3 != null) {
                    str2 = c1716190ueU3.LIZ;
                } else {
                    str2 = null;
                }
                C1716190ueU c1716190ueU4 = AutoGreetingEmojiBarLogic.loadData;
                if (c1716190ueU4 != null) {
                    greetEmojiList2 = c1716190ueU4.LIZIZ;
                }
                if (!Intrinsics.areEqual(obj, "AutoGreetingEmojiBarLogic_loading")) {
                    if (Intrinsics.areEqual(str2, secUid) && greetEmojiList2 != null) {
                        IMLog.i("AutoGreetingEmojiBarLogic", "loadData cache 2");
                        function1.invoke(greetEmojiList2);
                    } else {
                        AutoGreetingEmojiBarLogic autoGreetingEmojiBarLogic = this;
                        autoGreetingEmojiBarLogic.fechFromMessage(new ALambdaS115S1200000_34((Function1) function1, (Function1<? super GreetEmojiList, Unit>) autoGreetingEmojiBarLogic, (AutoGreetingEmojiBarLogic) secUid, (String) 1));
                    }
                    AutoGreetingEmojiBarLogic.curLoadSecUid.removeObserver(this);
                }
            }
        });
    }

    public final void fechFromMessage(Function1<? super GreetEmojiList, Unit> function1) {
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS777S0100000_34(this, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(function1, (Function1<? super List<? extends Emoji>, Unit>) 197), 30), new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(function1, (Function1<? super List<? extends Emoji>, Unit>) 198), 30));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C03WC.LIZIZ(disposableSubscribe, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null));
    }

    public final void fetchFromNet(String str, Function1<? super GreetEmojiList, Unit> function1) {
        Disposable disposableSubscribe = ChatRoomApiUtil.LIZ.fetchMileStoneEmojiForSingle(str, "8").timeout(10L, TimeUnit.SECONDS).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(function1, (Function1<? super List<? extends Emoji>, Unit>) 199), 30), new AConsumerS121S0100000_34(new ALambdaS507S0200000_34(this, (AutoGreetingEmojiBarLogic) function1, (Function1<? super GreetEmojiList, Unit>) 29), 30));
        if (disposableSubscribe != null) {
            C03WC.LIZIZ(disposableSubscribe, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null));
        }
    }
}
