package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C01G3;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1705470uNC;
import X.C1706850uPQ;
import X.C1706920uPX;
import X.C1723450uqC;
import X.C20433414qf;
import X.C539450Kyy;
import X.C967110bAI;
import X.InterfaceC1706870uPS;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMReadStateDisplayPvExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateViewModelV2;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS85S1000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ReadStateCellV2Logic extends AbsCellLogic<ReadStateV2, ReadCellUIV2> implements InterfaceC1706870uPS {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public String hintName;
    public final Lazy isStranger$delegate;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final Function1<View, Unit> listener;
    public int mDataPosition;
    public boolean mLastShow;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final Lazy readStateViewModelV2$delegate;
    public CopyOnWriteArrayList<Long> usersNotNull;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellV2Logic", f = "ReadStateCellV2Logic.kt", i = {0, 0}, l = {531}, m = "getUsers", n = {"destination$iv$iv", "uid"}, s = {"L$0", "J$0"})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellV2Logic$getUsers$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public long J$0;
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadStateCellV2Logic.this.getUsers(null, this);
        }
    }

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final ReadStateViewModelV2 getReadStateViewModelV2() {
        return (ReadStateViewModelV2) this.readStateViewModelV2$delegate.getValue();
    }

    private final boolean isStranger() {
        return ((Boolean) this.isStranger$delegate.getValue()).booleanValue();
    }

    public final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ReadStateCellV2Logic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final C1706920uPX getReadStateDs() {
        String uuid;
        Message message = getReadStateViewModelV2().Yk1().LIZ;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        if (!Intrinsics.areEqual(uuid, getCurrentMessage().getUuid())) {
            return null;
        }
        return getReadStateViewModelV2().Yk1();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onCreate() {
        super.onCreate();
        Message currentMessage = getCurrentMessage();
        if (currentMessage != null) {
            if (C01G3.LIZ(3)) {
                getReadStateViewModelV2().a.LIZ(getLifecycleOwner(), currentMessage, this);
            } else {
                C1705470uNC.LIZ(getActivity()).a.LIZ(getLifecycleOwner(), currentMessage, this);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        Message currentMessage = getCurrentMessage();
        if (currentMessage != null) {
            if (C01G3.LIZ(3)) {
                getReadStateViewModelV2().a.LIZJ(currentMessage, this);
            } else {
                C1705470uNC.LIZ(getActivity()).a.LIZJ(currentMessage, this);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("async update state ");
        sb.append(getCurrentMessage().getMsgId());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        setState(new ALambdaS918S0100000_34(this, 553));
        C1706920uPX readStateDs = getReadStateDs();
        if (readStateDs == null) {
            IMLog2.LJIIJ(iMModuleTag, "gone due to selfmsg state is null", null);
            setState(new ALambdaS918S0100000_34(this, 554));
        } else if (!readStateDs.LIZLLL.isEmpty()) {
            setState(new ALambdaS918S0100000_34(readStateDs, 555));
        }
    }

    public final void updateReadStateV2(C1706920uPX selfMsgState) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(selfMsgState, "selfMsgState");
        changeReadStateText(selfMsgState);
        changeReadStateAvatar(selfMsgState);
    }

    private final boolean isReadStatusForSingle(C1706920uPX c1706920uPX) {
        if (c1706920uPX.LIZIZ() != 12 && c1706920uPX.LIZIZ() != 11) {
            return false;
        }
        return true;
    }

    private final void tryShowGroupMemberAvatar(C1706920uPX c1706920uPX) {
        if (!needRefresh(c1706920uPX)) {
            setState(new ALambdaS918S0100000_34(this, 562));
        } else {
            loadReadStateAvatar(c1706920uPX.LIZIZ);
        }
    }

    private final boolean notShowReadStatusInSingle(C1706920uPX c1706920uPX) {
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
        if (C1706850uPQ.LJFF(boolValueOf, singleChatFromUser) && isReadStatusForSingle(c1706920uPX)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1706870uPS
    public void onReadStateGone(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" gone due to ");
        sb.append(from);
        sb.append(' ');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        setState(AFLambdaS392S0000000_34.get$arr$(159));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ReadStateCellV2Logic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.mDataPosition = -1;
        this.readStateViewModelV2$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 434));
        this.usersNotNull = new CopyOnWriteArrayList<>();
        this.listLogicApi$delegate = getInjectionAware().LJI(this, ListLogicApi.class, null);
        this.hintName = "";
        this.listener = new ALambdaS918S0100000_34(this, 556);
        this.isStranger$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 433));
    }

    private final void loadReadStateAvatar(List<Long> list) {
        boolean z = false;
        if (list != null && !list.isEmpty()) {
            if (list.size() < this.usersNotNull.size()) {
                this.usersNotNull.clear();
            }
            if (this.usersNotNull.size() == 0) {
                setState(AFLambdaS392S0000000_34.get$arr$(158));
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                if (this.usersNotNull.size() < 3 && !this.usersNotNull.contains(Long.valueOf(jLongValue))) {
                    this.usersNotNull.add(Long.valueOf(jLongValue));
                    z = true;
                }
            }
            if (!z) {
                IMLog.i("loadReadStateAvatar 用户数据未发生变化");
                return;
            } else {
                setState(new ALambdaS918S0100000_34(this, 557));
                return;
            }
        }
        setState(AFLambdaS392S0000000_34.get$arr$(157));
    }

    private final boolean needRefresh(C1706920uPX c1706920uPX) {
        if (this.usersNotNull.size() > 3) {
            return false;
        }
        if (c1706920uPX.LIZIZ.size() > 0 && c1706920uPX.LIZIZ.size() >= this.usersNotNull.size() && c1706920uPX.LIZIZ.size() <= this.usersNotNull.size() && (c1706920uPX.LIZIZ.size() == 0 || c1706920uPX.LIZIZ.size() <= this.usersNotNull.size())) {
            return false;
        }
        return true;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(C1706920uPX t2) throws Resources.NotFoundException {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(t2, "t");
        if ((!getSessionInfo().isSingleChat() || messageIsLastInMsgList(t2.LIZ)) && !isStranger()) {
            IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ui receieve visiable change ");
            Message message = t2.LIZ;
            if (message != null) {
                lValueOf = Long.valueOf(message.getMsgId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append(' ');
            sb.append(t2.LIZIZ());
            sb.append(' ');
            sb.append(t2.LIZJ());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            changeReadStateText(t2);
            changeReadStateAvatar(t2);
            return;
        }
        onReadStateGone("on change");
    }

    private final void changeReadStateAvatar(C1706920uPX c1706920uPX) {
        Message currentMessage;
        Message currentMessage2;
        Message currentMessage3;
        if (notShowReadStatusInSingle(c1706920uPX)) {
            setState(AFLambdaS392S0000000_34.get$arr$(153));
            return;
        }
        int iLIZIZ = c1706920uPX.LIZIZ();
        if (iLIZIZ != -1) {
            switch (iLIZIZ) {
                case 11:
                    SessionInfo sessionInfo = getSessionInfo();
                    if (sessionInfo != null && sessionInfo.isGroupChat() && (currentMessage3 = getCurrentMessage()) != null && !C539450Kyy.LIZLLL(currentMessage3)) {
                        tryShowGroupMemberAvatar(c1706920uPX);
                        break;
                    }
                    break;
                case 12:
                    if (getSessionInfo().isSingleChat() && (currentMessage2 = getCurrentMessage()) != null && !C539450Kyy.LIZLLL(currentMessage2)) {
                        loadReadStateAvatar(c1706920uPX.LIZIZ);
                        break;
                    } else {
                        SessionInfo sessionInfo2 = getSessionInfo();
                        if (sessionInfo2 != null && sessionInfo2.isGroupChat() && (currentMessage = getCurrentMessage()) != null && !C539450Kyy.LIZLLL(currentMessage)) {
                            tryShowGroupMemberAvatar(c1706920uPX);
                            break;
                        }
                    }
                    break;
            }
            return;
        }
        this.usersNotNull.clear();
        setState(AFLambdaS392S0000000_34.get$arr$(154));
    }

    private final void changeReadStateText(C1706920uPX c1706920uPX) throws Resources.NotFoundException {
        String string;
        if (notShowReadStatusInSingle(c1706920uPX)) {
            setState(AFLambdaS392S0000000_34.get$arr$(155));
            return;
        }
        int iLIZIZ = c1706920uPX.LIZIZ();
        if (iLIZIZ != -1) {
            int i = R.string.__res_0x7f11471a;
            switch (iLIZIZ) {
                case 11:
                    if (c1706920uPX.LIZIZ.size() <= 3) {
                        string = getContext().getResources().getString(R.string.__res_0x7f11471a);
                    } else {
                        string = getContext().getResources().getString(R.string.__res_0x7f11471b, Integer.valueOf(c1706920uPX.LIZJ()));
                    }
                    Intrinsics.checkNotNull(string);
                    if (!((ReadStateV2) getStateReference().LIZ).getShow() || !Intrinsics.areEqual(((ReadStateV2) getStateReference().LIZ).getEndText(), string)) {
                        C1706850uPQ.LIZJ("chat", ProfileManager.VERSION);
                    }
                    setState(new ALambdaS85S1000000_34(string, 9));
                    break;
                case 12:
                    Context context = getContext();
                    if (getSessionInfo().isGroupChat()) {
                        C1706850uPQ.LIZJ("chat", ProfileManager.VERSION);
                        i = R.string.__res_0x7f114718;
                    } else if (ConversationExtKt.LLJJJ(getSessionInfo())) {
                        i = R.string.__res_0x7f11471d;
                    } else if (((C967110bAI) IMReadStateDisplayPvExp.LIZIZ.getValue()).LIZIZ() && C1706850uPQ.LJII(getSessionInfo(), null, "chat", c1706920uPX.LIZ)) {
                        C1706850uPQ.LIZJ("chat", "0");
                    }
                    String string2 = context.getString(i);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    setState(new ALambdaS85S1000000_34(string2, 8));
                    break;
            }
            return;
        }
        Message message = c1706920uPX.LIZ;
        if (message == null || !message.isSuccessOrNormal()) {
            return;
        }
        setState(AFLambdaS392S0000000_34.get$arr$(156));
    }

    public final boolean messageIsLastInMsgList(Message message) {
        String conversationId;
        ListLogicApi listLogicApi;
        Long lValueOf;
        ListLogicApi listLogicApi2;
        List<Message> listEmptyList;
        List<Message> adapterList;
        if (message == null) {
            return true;
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = getSessionInfo();
        String uuid = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if ((conversationLJII != null && (lValueOf = Long.valueOf(conversationLJII.getLastMessageOrderIndex())) != null) || ((listLogicApi = getListLogicApi()) != null && (lValueOf = Long.valueOf(listLogicApi.realGetLastInBottomOrderIndex())) != null)) {
            long jLongValue = lValueOf.longValue();
            IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("messageInLast cell ");
            sb.append(jLongValue);
            sb.append(' ');
            sb.append(message.getOrderIndex());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (message.getOrderIndex() < jLongValue && ((listLogicApi2 = getListLogicApi()) == null || (adapterList = listLogicApi2.getAdapterList()) == null || adapterList.indexOf(message) != 0)) {
                ListLogicApi listLogicApi3 = getListLogicApi();
                if (listLogicApi3 == null || (listEmptyList = listLogicApi3.getAdapterList()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Message messageLIZ = C1706850uPQ.LIZ(listEmptyList);
                if (messageLIZ != null) {
                    uuid = messageLIZ.getUuid();
                }
                if (!Intrinsics.areEqual(uuid, message.getUuid())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0091 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0070 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getUsers(X.C1706920uPX r11, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMUser>> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellV2Logic.AnonymousClass1
            if (r0 == 0) goto L8b
            r6 = r12
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellV2Logic$getUsers$1 r6 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellV2Logic.AnonymousClass1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L8b
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 1
            if (r0 == 0) goto L77
            if (r0 != r5) goto L92
            long r2 = r6.J$0
            java.lang.Object r9 = r6.L$1
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r8 = r6.L$0
            java.util.Collection r8 = (java.util.Collection) r8
            kotlin.ResultKt.throwOnFailure(r1)
        L2c:
            if (r1 != 0) goto L73
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "form readerIds error uid = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
        L41:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L91
            java.lang.Object r0 = r9.next()
            java.lang.Number r0 = (java.lang.Number) r0
            long r2 = r0.longValue()
            X.0FF8 r4 = new X.0FF8
            r4.<init>()
            java.lang.String r1 = java.lang.String.valueOf(r2)
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r4.LIZ
            r0.LIZ = r1
            java.lang.String r1 = "ReadStateController-getIMUserFromReadState"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r4.LIZ
            r0.LJ = r1
            r6.L$0 = r8
            r6.L$1 = r9
            r6.J$0 = r2
            r6.label = r5
            java.lang.Object r1 = com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJIJJLI(r0, r6)
            if (r1 != r7) goto L2c
            return r7
        L73:
            r8.add(r1)
            goto L41
        L77:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.List<java.lang.Long> r1 = r11.LIZIZ
            r0 = 5
            java.util.List r0 = kotlin.collections.CollectionsKt.take(r1, r0)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r9 = r0.iterator()
            goto L41
        L8b:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellV2Logic$getUsers$1 r6 = new com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellV2Logic$getUsers$1
            r6.<init>(r12)
            goto L12
        L91:
            return r8
        L92:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateCellV2Logic.getUsers(X.0uPX, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) throws Resources.NotFoundException {
        boolean z;
        Long lValueOf;
        ListLogicApi listLogicApi;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncUpdateEnqueued ");
        sb.append(getCurrentMessage().getMsgId());
        sb.append(' ');
        sb.append(isStranger());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        super.syncUpdateEnqueued(i, visitor, payload);
        if (!this.mLastShow && ((ReadStateV2) getStateReference().LIZ).getShow() && !Intrinsics.areEqual(((ReadStateV2) getStateReference().LIZ).getEndText(), "") && i == visitor.getCount() - 1 && (listLogicApi = getListLogicApi()) != null && listLogicApi.getInBottom()) {
            getMainHandler().post(new Runnable() { // from class: X.0uPR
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
        if (((ReadStateV2) getStateReference().LIZ).getShow() && !Intrinsics.areEqual(((ReadStateV2) getStateReference().LIZ).getEndText(), "")) {
            z = true;
        } else {
            z = false;
        }
        this.mLastShow = z;
        C1706920uPX readStateDs = getReadStateDs();
        if (readStateDs == null) {
            IMLog2.LJIIJ(iMModuleTag, "on bind gone due to selfmsg state is null", null);
            setState(new ALambdaS918S0100000_34(this, 558));
            return;
        }
        SessionInfo sessionInfo = getSessionInfo();
        if ((sessionInfo == null || !sessionInfo.isSingleChat() || messageIsLastInMsgList(getCurrentMessage())) && !isStranger()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" self msg state = ");
            Message message = readStateDs.LIZ;
            if (message != null) {
                lValueOf = Long.valueOf(message.getMsgId());
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            sb2.append(" & param msgid = ");
            sb2.append(this.param.LIZIZ.LIZ.getMsgId());
            sb2.append(" state = ");
            sb2.append(readStateDs.LIZIZ());
            sb2.append('}');
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
            Message message2 = readStateDs.LIZ;
            if (message2 != null && message2.getMsgId() == this.param.LIZIZ.LIZ.getMsgId()) {
                updateReadStateV2(readStateDs);
                setState(new ALambdaS918S0100000_34(this, 560));
                return;
            } else {
                IMLog2.LJIIJ(iMModuleTag, " gone due to msg != ", null);
                setState(new ALambdaS918S0100000_34(this, 561));
                return;
            }
        }
        IMLog2.LJIIJ(iMModuleTag, " gone due to msg is last msg in single", null);
        setState(new ALambdaS918S0100000_34(this, 559));
    }
}
