package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1706820uPN;
import X.C1706850uPQ;
import X.C1711120uWJ;
import X.C539450Kyy;
import X.InterfaceC1703340uJl;
import android.content.res.Resources;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMReadStateShowAvatarExp;
import com.ss.android.ugc.aweme.im.abtest.ImThreadSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomCellInitInThreadFix;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.im.service.experiment.ImConvPagePerfOpt1Exp;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS85S1000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes29.dex */
public final class ReadStateCellLogic extends AbsCellLogic<ReadState, ReadCellUI> implements InterfaceC1703340uJl {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public String hintName;
    public final Lazy isStranger$delegate;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final Function1<View, Unit> listener;
    public int mDataPosition;
    public boolean mLastShow;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public C1706820uPN readState;
    public final Lazy readStateViewModel$delegate;
    public CopyOnWriteArrayList<IMUser> usersNotNull;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellLogic", f = "ReadStateCellLogic.kt", i = {0, 0}, l = {489}, m = "getUsers", n = {"destination$iv$iv", "uid"}, s = {"L$0", "L$2"})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellLogic$getUsers$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadStateCellLogic.this.getUsers(null, this);
        }
    }

    private final GlobalScope getCoroutineScope() {
        return GlobalScope.INSTANCE;
    }

    public final C1706820uPN getCurrentReadState() {
        return this.readState;
    }

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final C1711120uWJ getReadStateViewModel() {
        return (C1711120uWJ) this.readStateViewModel$delegate.getValue();
    }

    private final boolean isStranger() {
        return ((Boolean) this.isStranger$delegate.getValue()).booleanValue();
    }

    public final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onCreate() {
        super.onCreate();
        getReadStateViewModel().Yk1(getActivity(), this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        getReadStateViewModel().Zk1(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ReadStateCellLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() throws Resources.NotFoundException {
        if (getSessionInfo().isFormatChat()) {
            setState(AFLambdaS392S0000000_34.get$arr$(143));
            return;
        }
        if (ImAbChatRoomCellInitInThreadFix.LIZ() && (getActivity().isFinishing() || getActivity().isDestroyed())) {
            return;
        }
        setState(new ALambdaS918S0100000_34(this, 547));
        C1711120uWJ readStateViewModel = getReadStateViewModel();
        Message message = getCurrentMessage();
        readStateViewModel.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        this.mDataPosition = ((List) readStateViewModel.a.LIZIZ.getValue()).indexOf(message);
        C1706820uPN value = getReadStateViewModel().a.LIZ().getValue();
        this.readState = value;
        if (value != null) {
            Message currentMessage = getCurrentMessage();
            C1706820uPN c1706820uPN = this.readState;
            Intrinsics.checkNotNull(c1706820uPN);
            if (Intrinsics.areEqual(currentMessage, c1706820uPN.LIZ) && (!MessageExtKt.LJIIIIZZ(this.param.LIZIZ.LIZ) || !ImThreadSetting.LIZ())) {
                C1706820uPN c1706820uPN2 = this.readState;
                Intrinsics.checkNotNull(c1706820uPN2);
                changeReadStateText(c1706820uPN2);
                C1706820uPN c1706820uPN3 = this.readState;
                Intrinsics.checkNotNull(c1706820uPN3);
                changeReadStateAvatar(c1706820uPN3);
                setState(new ALambdaS918S0100000_34(this, 549));
                return;
            }
        }
        setState(new ALambdaS918S0100000_34(this, 548));
    }

    private final int getReadState(C1706820uPN c1706820uPN) {
        return c1706820uPN.LIZIZ;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(C1706820uPN c1706820uPN) throws Resources.NotFoundException {
        onSpotReadStateChanged(c1706820uPN);
    }

    private final boolean isReadStatusForSingle(C1706820uPN c1706820uPN) {
        if (getReadState(c1706820uPN) == 2 || getReadState(c1706820uPN) == 1) {
            return true;
        }
        return false;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellLogic$tryShowGroupMemberAvatar$3", f = "ReadStateCellLogic.kt", i = {}, l = {441, 442}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellLogic$tryShowGroupMemberAvatar$3, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C1706820uPN $readState;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(C1706820uPN c1706820uPN, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$readState = c1706820uPN;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReadStateCellLogic.this.new AnonymousClass3(this.$readState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellLogic$tryShowGroupMemberAvatar$3$1", f = "ReadStateCellLogic.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellLogic$tryShowGroupMemberAvatar$3$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ List<IMUser> $users;
            public int label;
            public final /* synthetic */ ReadStateCellLogic this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(ReadStateCellLogic readStateCellLogic, List<? extends IMUser> list, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = readStateCellLogic;
                this.$users = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$users, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.loadReadStateAvatar(this.$users);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                ReadStateCellLogic readStateCellLogic = ReadStateCellLogic.this;
                C1706820uPN c1706820uPN = this.$readState;
                this.label = 1;
                obj = readStateCellLogic.getUsers(c1706820uPN, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(ReadStateCellLogic.this, (List) obj, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellLogic$tryShowGroupMemberAvatar$2", f = "ReadStateCellLogic.kt", i = {}, l = {433}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellLogic$tryShowGroupMemberAvatar$2, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C1706820uPN $readState;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C1706820uPN c1706820uPN, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$readState = c1706820uPN;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReadStateCellLogic.this.new AnonymousClass2(this.$readState, continuation);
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
                ImThreadManager imThreadManager = ImThreadManager.LIZ;
                ExecutorCoroutineDispatcher executorCoroutineDispatcherLIZIZ = ImThreadManager.LIZIZ();
                ReadStateCellLogic$tryShowGroupMemberAvatar$2$users$1 readStateCellLogic$tryShowGroupMemberAvatar$2$users$1 = new ReadStateCellLogic$tryShowGroupMemberAvatar$2$users$1(ReadStateCellLogic.this, this.$readState, null);
                this.label = 1;
                obj = BuildersKt.withContext(executorCoroutineDispatcherLIZIZ, readStateCellLogic$tryShowGroupMemberAvatar$2$users$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ReadStateCellLogic.this.loadReadStateAvatar((List) obj);
            return Unit.INSTANCE;
        }
    }

    private final void changeReadStateAvatar(C1706820uPN c1706820uPN) {
        if (notShowReadStatusInSingle(c1706820uPN)) {
            setState(AFLambdaS392S0000000_34.get$arr$(144));
            return;
        }
        int readState = getReadState(c1706820uPN);
        if (readState != -1 && readState != 0) {
            if (readState != 1) {
                if (readState != 2) {
                    if (readState != 3) {
                        return;
                    }
                } else {
                    c1706820uPN.getClass();
                    return;
                }
            } else {
                c1706820uPN.getClass();
                return;
            }
        }
        setState(AFLambdaS392S0000000_34.get$arr$(145));
    }

    private final boolean notShowReadStatusInSingle(C1706820uPN c1706820uPN) {
        Boolean boolValueOf;
        SessionInfo sessionInfo = getSessionInfo();
        IMUser singleChatFromUser = null;
        if (sessionInfo != null) {
            boolValueOf = Boolean.valueOf(sessionInfo.isSingleChat());
        } else {
            boolValueOf = null;
        }
        SessionInfo sessionInfo2 = getSessionInfo();
        if (sessionInfo2 != null) {
            singleChatFromUser = sessionInfo2.getSingleChatFromUser();
        }
        if (C1706850uPQ.LJFF(boolValueOf, singleChatFromUser) && isReadStatusForSingle(c1706820uPN)) {
            return true;
        }
        return false;
    }

    private final void tryShowGroupMemberAvatar(C1706820uPN c1706820uPN) {
        if (!needRefresh(c1706820uPN)) {
            setState(new ALambdaS918S0100000_34(this, 552));
            return;
        }
        if (!ImConvPagePerfOpt1Exp.LIZIZ()) {
            GlobalScope coroutineScope = getCoroutineScope();
            if (coroutineScope == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass3(c1706820uPN, null), 2, null);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new AnonymousClass2(c1706820uPN, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ReadStateCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.mDataPosition = -1;
        this.usersNotNull = new CopyOnWriteArrayList<>();
        this.listLogicApi$delegate = getInjectionAware().LJI(this, ListLogicApi.class, null);
        this.readStateViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 432));
        this.hintName = "";
        this.listener = new ALambdaS918S0100000_34(this, 550);
        this.isStranger$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 431));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void loadReadStateAvatar(List<? extends IMUser> list) {
        boolean z = false;
        if (list != null && !list.isEmpty()) {
            if (list.size() < this.usersNotNull.size()) {
                this.usersNotNull.clear();
            }
            if (this.usersNotNull.size() == 0) {
                setState(AFLambdaS392S0000000_34.get$arr$(149));
            }
            for (Object obj : list) {
                if (obj != null && this.usersNotNull.size() < 3 && !this.usersNotNull.contains(obj)) {
                    this.usersNotNull.add(obj);
                    z = true;
                }
            }
            if (!z) {
                IMLog.i("loadReadStateAvatar 用户数据未发生变化");
                return;
            } else {
                setState(new ALambdaS918S0100000_34(this, 551));
                return;
            }
        }
        setState(AFLambdaS392S0000000_34.get$arr$(148));
    }

    @Override // X.InterfaceC1703340uJl
    public void onSpotReadStateChanged(C1706820uPN c1706820uPN) throws Resources.NotFoundException {
        Message message = null;
        IMLog2.LIZ(IMModuleTag.READ_STATE, "onSpotReadStateChanged", null);
        this.readState = c1706820uPN;
        ReadState readState = (ReadState) getStateReference().LIZ;
        if (this.readState != null) {
            Message currentMessage = getCurrentMessage();
            C1706820uPN c1706820uPN2 = this.readState;
            if (c1706820uPN2 != null) {
                message = c1706820uPN2.LIZ;
            }
            if (Intrinsics.areEqual(currentMessage, message) && getCurrentMessage().getMsgStatus() != 3 && (!MessageExtKt.LJIIIIZZ(this.param.LIZIZ.LIZ) || !ImThreadSetting.LIZ())) {
                C1706820uPN c1706820uPN3 = this.readState;
                Intrinsics.checkNotNull(c1706820uPN3);
                changeReadStateText(c1706820uPN3);
                C1706820uPN c1706820uPN4 = this.readState;
                Intrinsics.checkNotNull(c1706820uPN4);
                changeReadStateAvatar(c1706820uPN4);
                return;
            }
        }
        if (!Intrinsics.areEqual(readState.getEndText(), "")) {
            setState(AFLambdaS392S0000000_34.get$arr$(150));
        }
    }

    private final void changeReadStateText(C1706820uPN c1706820uPN) throws Resources.NotFoundException {
        boolean z;
        String string;
        if (notShowReadStatusInSingle(c1706820uPN)) {
            setState(AFLambdaS392S0000000_34.get$arr$(146));
            return;
        }
        int readState = getReadState(c1706820uPN);
        if (readState != 0) {
            if (readState != 1) {
                if (readState != 2) {
                    if (readState != 3) {
                        return;
                    }
                } else {
                    getContext();
                    c1706820uPN.getClass();
                    throw null;
                }
            } else {
                Lazy lazy = IMReadStateShowAvatarExp.LIZ;
                if ((((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() == 2) && !C539450Kyy.LIZLLL(getCurrentMessage())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (c1706820uPN.LIZ() <= 3) {
                        string = getContext().getResources().getString(R.string.__res_0x7f11471a);
                    } else {
                        string = getContext().getResources().getString(R.string.__res_0x7f11471b, Integer.valueOf(c1706820uPN.LIZ()));
                    }
                } else if (c1706820uPN.LIZ() == 1) {
                    string = getContext().getResources().getString(R.string.__res_0x7f11471a);
                } else {
                    string = getContext().getResources().getString(R.string.__res_0x7f11471c, Integer.valueOf(c1706820uPN.LIZ()));
                }
                Intrinsics.checkNotNull(string);
                setState(new ALambdaS85S1000000_34(string, 7));
                return;
            }
        }
        setState(AFLambdaS392S0000000_34.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }

    private final boolean needRefresh(C1706820uPN c1706820uPN) {
        if (this.usersNotNull.size() > 3) {
            return false;
        }
        if (c1706820uPN.LIZIZ().size() <= 0 && c1706820uPN.LIZJ().size() <= 0) {
            return true;
        }
        if (c1706820uPN.LIZIZ().size() > 0 && c1706820uPN.LIZIZ().size() < this.usersNotNull.size()) {
            return true;
        }
        if (c1706820uPN.LIZJ().size() > 0 && c1706820uPN.LIZJ().size() < this.usersNotNull.size()) {
            return true;
        }
        if ((c1706820uPN.LIZIZ().size() == 0 || c1706820uPN.LIZIZ().size() <= this.usersNotNull.size()) && (c1706820uPN.LIZJ().size() == 0 || c1706820uPN.LIZJ().size() <= this.usersNotNull.size())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Long, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getUsers(X.C1706820uPN r10, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMUser>> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellLogic.AnonymousClass1
            if (r0 == 0) goto L73
            r7 = r11
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellLogic$getUsers$1 r7 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellLogic.AnonymousClass1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L73
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            if (r0 == 0) goto L82
            r6 = 1
            if (r0 != r6) goto L7a
            java.lang.Object r3 = r7.L$2
            java.lang.Object r5 = r7.L$1
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r4 = r7.L$0
            java.util.Collection r4 = (java.util.Collection) r4
            kotlin.ResultKt.throwOnFailure(r1)
        L2c:
            if (r1 != 0) goto L6f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "form readerIds error uid = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
        L41:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r3 = r5.next()
            java.lang.Long r3 = (java.lang.Long) r3
            X.0FF8 r2 = new X.0FF8
            r2.<init>()
            java.lang.String r1 = r3.toString()
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZ = r1
            java.lang.String r1 = "ReadStateController-getIMUserFromReadState"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LJ = r1
            r7.L$0 = r4
            r7.L$1 = r5
            r7.L$2 = r3
            r7.label = r6
            java.lang.Object r1 = com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJIJJLI(r0, r7)
            if (r1 != r8) goto L2c
            return r8
        L6f:
            r4.add(r1)
            goto L41
        L73:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellLogic$getUsers$1 r7 = new com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellLogic$getUsers$1
            r7.<init>(r11)
            goto L12
        L79:
            return r4
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L82:
            kotlin.ResultKt.throwOnFailure(r1)
            r10.getClass()
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellLogic.getUsers(X.0uPN, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        ListLogicApi listLogicApi;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncUpdateEnqueued v1 ");
        sb.append(getCurrentMessage().getMsgId());
        sb.append(' ');
        sb.append(isStranger());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        super.syncUpdateEnqueued(i, visitor, payload);
        if (getSessionInfo().isFormatChat()) {
            setState(AFLambdaS392S0000000_34.get$arr$(151));
            return;
        }
        if (isStranger() || (MessageExtKt.LJIIIIZZ(this.param.LIZIZ.LIZ) && ImThreadSetting.LIZ())) {
            setState(AFLambdaS392S0000000_34.get$arr$(152));
        }
        boolean z = false;
        if (!this.mLastShow && ((ReadState) getStateReference().LIZ).getShow() && !Intrinsics.areEqual(((ReadState) getStateReference().LIZ).getEndText(), "") && i == visitor.getCount() - 1 && (listLogicApi = getListLogicApi()) != null && listLogicApi.getInBottom()) {
            getMainHandler().post(new Runnable() { // from class: X.0uPZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ListLogicApi listLogicApi2 = this.a.getListLogicApi();
                    if (listLogicApi2 != null) {
                        listLogicApi2.scrollToBottom("read_state", true, null, -1);
                    }
                }
            });
        }
        if (((ReadState) getStateReference().LIZ).getShow() && !Intrinsics.areEqual(((ReadState) getStateReference().LIZ).getEndText(), "")) {
            z = true;
        }
        this.mLastShow = z;
    }
}
