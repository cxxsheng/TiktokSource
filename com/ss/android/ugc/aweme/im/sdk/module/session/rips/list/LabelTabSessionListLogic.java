package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import X.AbstractC1860600yPP;
import X.AbstractC1861480yQp;
import X.C0LKR;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1858880yMd;
import X.C1859830yOA;
import X.C1860220yOn;
import X.C1860970yQ0;
import X.C1861730yRE;
import X.C1861820yRN;
import X.C1861880yRT;
import X.C1863320yTn;
import X.C20433614qh;
import X.C504980JkT;
import X.C504990JkU;
import X.C505390Jl8;
import X.C568800MCl;
import X.InterfaceC1861790yRK;
import X.InterfaceC1861800yRL;
import X.InterfaceC1861840yRP;
import X.InterfaceC20412914nM;
import Y.AComparatorS815S0100000_36;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABDelayOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABDelayTimeExperiment;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.live.IMSongGroupLiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListState;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.GroupSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.service.EnterMessageListActivityParams;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.AFLambdaS449S0000000_36;
import kotlin.jvm.internal.ALambdaS101S1300000_36;
import kotlin.jvm.internal.ALambdaS132S0400000_12;
import kotlin.jvm.internal.ALambdaS141S1200000_12;
import kotlin.jvm.internal.ALambdaS155S0400000_36;
import kotlin.jvm.internal.ALambdaS286S0300000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS90S0400000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public abstract class LabelTabSessionListLogic extends BaseSessionListLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final int PAGE_SIZE;
    public boolean conversationHasMore;
    public final Lazy converters$delegate;
    public final Map<String, SessionInteract> deletedData;
    public final EnterMessageListActivityParams enterParams;
    public boolean firstResume;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public final InterfaceC1861800yRL interactContext;
    public boolean isFirstQuery;
    public final C1861820yRN labelObserver;
    public final C1860970yQ0 logHelper;
    public final long mUid;
    public final C1860220yOn mobContext;
    public final Map<String, SessionInteract> readSessionInteractMap;
    public final List<SessionInteract> readSortedSessionList;
    public final RipsSessionListMsgReadStateViewModel readStateViewModel;
    public final InterfaceC1861840yRP refreshRequester;
    public final ConcurrentHashMap<String, SessionInteract> sessionInteracts;
    public final IMSongGroupLiveViewModel songGroupLiveViewModel;
    public long sortOrder;
    public boolean stopped;
    public final SessionListUserActiveViewModel userActiveViewModel;

    public boolean acceptSessionData(AbstractC1860600yPP sessionData) {
        Intrinsics.checkNotNullParameter(sessionData, "sessionData");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public void expandAllInteract() {
    }

    public abstract Pair<List<Conversation>, Boolean> loadConversations(boolean z);

    public boolean needLabelObserver() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onDeleteExternalInteract(String id, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void onFirstFrameComplete() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onUpdateBusinessData(List<BaseCellModel> list, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onUpdateExternalInteract(AbstractC1861480yQp external, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(external, "external");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void refreshData() {
    }

    public final boolean getConversationHasMore() {
        return this.conversationHasMore;
    }

    public final InterfaceC1861800yRL getInteractContext() {
        return this.interactContext;
    }

    public final int getPAGE_SIZE() {
        return this.PAGE_SIZE;
    }

    public final Map<String, SessionInteract> getReadSessionInteractMap() {
        return this.readSessionInteractMap;
    }

    public final List<SessionInteract> getReadSortedSessionList() {
        return this.readSortedSessionList;
    }

    public final InterfaceC1861840yRP getRefreshRequester() {
        return this.refreshRequester;
    }

    public final ConcurrentHashMap<String, SessionInteract> getSessionInteracts() {
        return this.sessionInteracts;
    }

    public final long getSortOrder() {
        return this.sortOrder;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onPause() {
        super.onPause();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public int getListSize() {
        return this.sessionInteracts.size();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onStop() {
        super.onStop();
        this.stopped = true;
    }

    private final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final List<InterfaceC1861790yRK> getConverters() {
        return (List) this.converters$delegate.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LabelTabSessionListLogic.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        if (!this.firstResume) {
            NoticeSessionUtilsKt.LIZJ("LabelTabSessionListLogic_onResume", new ALambdaS843S0100000_12(this, 161), true);
        }
        this.firstResume = false;
        this.stopped = false;
    }

    private final void updateActiveStatus() {
        SessionListUserActiveViewModel sessionListUserActiveViewModel = this.userActiveViewModel;
        List<SessionInteract> list = this.readSortedSessionList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof IMSessionInteract) {
                arrayList.add(obj);
            }
        }
        sessionListUserActiveViewModel.gl1(arrayList);
    }

    public List<SessionInteract> assembleListData() {
        Collection<SessionInteract> collectionValues = this.sessionInteracts.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return new ArrayList(CollectionsKt___CollectionsKt.sortedWith(collectionValues, new AComparatorS815S0100000_36((Function2) AFLambdaS449S0000000_36.get$arr$(37), 2)));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        BaseSessionListLogic.Companion.LJIIJJI(this);
        C1861880yRT c1861880yRTLIZ = C1861730yRE.LIZ();
        C1861820yRN observer = this.labelObserver;
        c1861880yRTLIZ.getClass();
        Intrinsics.checkNotNullParameter(observer, "observer");
        C20433614qh.LJIILIIL().n2(observer);
    }

    private final void updateLiveSong() {
        IMSongGroupLiveViewModel iMSongGroupLiveViewModel = this.songGroupLiveViewModel;
        List<SessionInteract> list = this.readSortedSessionList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof GroupSessionInteract) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((IMSessionInteract) it.next()).LJIJI());
        }
        iMSongGroupLiveViewModel.al1(arrayList2);
    }

    private final void updateReadState() {
        RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModel = this.readStateViewModel;
        List<SessionInteract> list = this.readSortedSessionList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof IMSessionInteract) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((IMSessionInteract) it.next()).LJIJI());
        }
        ripsSessionListMsgReadStateViewModel.cl1(arrayList2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        loadConversationsAndRefreshUI(false, "onCreate");
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("LabelTabSessionListLogic_onCreate", true);
        onRefreshUI$default(this, assembleListData(), false, false, traceLog, 6, null);
        BaseSessionListLogic.Companion.LJIIL(this);
        EventBusWrapper.register(this);
        observeViewModel();
        if (needLabelObserver()) {
            C1861880yRT c1861880yRTLIZ = C1861730yRE.LIZ();
            C1861820yRN observer = this.labelObserver;
            c1861880yRTLIZ.getClass();
            Intrinsics.checkNotNullParameter(observer, "observer");
            C20433614qh.LJIILIIL().I(observer);
        }
    }

    private final void observeViewModel() {
        this.userActiveViewModel.Zk1().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C505390Jl8(new ALambdaS896S0100000_12(this, 442)));
        this.readStateViewModel.k.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C505390Jl8(new ALambdaS896S0100000_12(this, 443)));
        ((LiveData) this.songGroupLiveViewModel.c.getValue()).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C505390Jl8(new ALambdaS896S0100000_12(this, 444)));
        LiveData<Boolean> hiddenChangedLiveData = getFragmentCompactApi().getHiddenChangedLiveData();
        if (hiddenChangedLiveData != null) {
            hiddenChangedLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C505390Jl8(AFLambdaS394S0000000_36.get$arr$(105)));
        }
    }

    public final void setConversationHasMore(boolean z) {
        this.conversationHasMore = z;
    }

    public final void setSortOrder(long j) {
        this.sortOrder = j;
    }

    public boolean acceptConversation(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return conversation.isDisplayed();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public long loadMore(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        loadConversationsAndRefreshUI(true, "loadMore");
        return 0L;
    }

    public final List<SessionInteract> buildReadOnlyItems(List<? extends SessionInteract> inList) {
        Intrinsics.checkNotNullParameter(inList, "inList");
        this.readSortedSessionList.clear();
        this.readSortedSessionList.addAll(inList);
        this.readSessionInteractMap.clear();
        for (SessionInteract sessionInteract : inList) {
            this.readSessionInteractMap.put(sessionInteract.a, sessionInteract);
        }
        return this.readSortedSessionList;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void openConversation(String cid) {
        ChatRoomEnterType chatRoomEnterType;
        String strValueOf;
        Intrinsics.checkNotNullParameter(cid, "cid");
        SessionInteract sessionInteract = this.sessionInteracts.get(cid);
        if (sessionInteract == null) {
            return;
        }
        if (sessionInteract.b == 0) {
            chatRoomEnterType = ChatRoomEnterType.TypeFriend;
        } else {
            chatRoomEnterType = ChatRoomEnterType.TypeGroup;
        }
        long jLJ = C1754620veT.LJ(cid);
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        Context context = (Context) getInjectionAware().get(Context.class, null);
        C0LKR c0lkr = new C0LKR(chatRoomEnterType.getIntValue());
        if (jLJ == -1) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(jLJ);
        }
        c0lkr.LIZIZ = strValueOf;
        c0lkr.LIZLLL = cid;
        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.0yRN] */
    public LabelTabSessionListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.conversationHasMore = true;
        this.sortOrder = Long.MAX_VALUE;
        this.PAGE_SIZE = 50;
        RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModelYk1 = RipsSessionListMsgReadStateViewModel.Yk1((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null));
        Intrinsics.checkNotNullExpressionValue(ripsSessionListMsgReadStateViewModelYk1, "get(...)");
        this.readStateViewModel = ripsSessionListMsgReadStateViewModelYk1;
        this.userActiveViewModel = C504990JkU.LIZ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null));
        int i = IMSongGroupLiveViewModel.d;
        this.songGroupLiveViewModel = C504980JkT.LIZ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null));
        this.logHelper = new C1860970yQ0();
        this.isFirstQuery = true;
        this.converters$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS561S0200000_36(injectionAware, this, 109));
        this.sessionInteracts = new ConcurrentHashMap<>();
        this.deletedData = new LinkedHashMap();
        this.readSortedSessionList = new ArrayList();
        this.readSessionInteractMap = new LinkedHashMap();
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
        this.refreshRequester = new InterfaceC1861840yRP() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic$refreshRequester$1
            @Override // X.InterfaceC1861840yRP
            public final void LIZ(SessionInteract target) {
                Intrinsics.checkNotNullParameter(target, "target");
                NoticeSessionUtilsKt.LIZJ("LabelTabSessionListLogic_refresh", new ALambdaS286S0300000_12(target, this, this.LIZ, 15), true);
            }

            @Override // X.InterfaceC1861840yRP
            public final void LIZIZ(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                NoticeSessionUtilsKt.LIZJ("SessionListLogic_refresh_byInteractId", new ALambdaS141S1200000_12(this.LIZ, id, this, 7), true);
            }
        };
        this.interactContext = new InterfaceC1861800yRL() { // from class: X.0yQv
            @Override // X.InterfaceC1861800yRL
            public final InterfaceC1861840yRP LIZ() {
                return this.LIZ.getRefreshRequester();
            }

            @Override // X.InterfaceC1861800yRL
            public final Integer getTabName() {
                return Integer.valueOf(this.LIZ.getTag());
            }
        };
        EnterMessageListActivityParams enterMessageListActivityParams = (EnterMessageListActivityParams) getInjectionAware().LIZ(EnterMessageListActivityParams.class, "key_enter_param");
        this.enterParams = enterMessageListActivityParams;
        this.mobContext = new C1860220yOn("attachView", (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), getTag(), C1863320yTn.LIZJ(enterMessageListActivityParams != null ? enterMessageListActivityParams.getEnterFrom() : null));
        this.mUid = C568800MCl.LIZLLL();
        this.firstResume = true;
        this.labelObserver = new InterfaceC20412914nM() { // from class: X.0yRN
            @Override // X.InterfaceC20412914nM
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC20412914nM
            public final void LIZ() {
                this.LIZ.setConversationHasMore(true);
                this.LIZ.loadConversationsAndRefreshUI(false, "onLabelConvCanUse");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onQuerySessionData(Map<String, AbstractC1860600yPP> dataList, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        querySessionData(dataList, traceLog);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onDeleteSessionData(AbstractC1860600yPP data, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        SessionInteract sessionInteractRemove = this.sessionInteracts.remove(data.LIZ.getConversationId());
        if (sessionInteractRemove != null) {
            sessionInteractRemove.e = null;
            sessionInteractRemove.d = null;
            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS286S0300000_12(this, sessionInteractRemove, traceLog, 13));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public void onSessionShowMob(int i, C1858880yMd c1858880yMd) {
        String str;
        if (i >= 0 && i < this.readSortedSessionList.size()) {
            SessionInteract sessionInteract = this.readSortedSessionList.get(i);
            LifecycleOwner lifecycleOwner = null;
            if (c1858880yMd != null) {
                str = c1858880yMd.LIZ;
                lifecycleOwner = c1858880yMd.LIZIZ;
            } else {
                str = null;
            }
            sessionInteract.LJIILLIIL(new C1860220yOn(str, lifecycleOwner, getTag(), this.mobContext.LJ));
        }
    }

    public void refreshUIState(boolean z, TraceLog traceLog) {
        SessionListState.LoadMoreStatus loadMoreStatus;
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = z;
        if (this.conversationHasMore) {
            loadMoreStatus = SessionListState.LoadMoreStatus.Loading;
        } else {
            loadMoreStatus = SessionListState.LoadMoreStatus.Empty;
        }
        setState(new ALambdaS90S0400000_12(this, loadMoreStatus, booleanRef, traceLog, 5));
    }

    public final void loadConversationsAndRefreshUI(final boolean z, final String from) {
        boolean z2;
        Intrinsics.checkNotNullParameter(from, "from");
        if (!z && Intrinsics.areEqual(from, "onCreate")) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.conversationHasMore && !z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestLoadMore enableLoadMore=");
            sb.append(this.conversationHasMore);
            IMLog.LIZ(StringBuilderCache.release(sb));
            return;
        }
        final TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LabelTabSessionListLogic_loadConversationsAndRefreshUI#");
        sb2.append(getTag());
        traceLog.LIZIZ(StringBuilderCache.release(sb2), true);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("LabelTabSessionListLogic_loadConversationsAndRefreshUI_");
        sb3.append(getTag());
        NoticeSessionUtilsKt.LIZJ(StringBuilderCache.release(sb3), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic.loadConversationsAndRefreshUI.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                long sortOrder;
                Object next;
                IMSessionInteract iMSessionInteractLIZ;
                Pair<List<Conversation>, Boolean> pairLoadConversations = LabelTabSessionListLogic.this.loadConversations(z);
                List<Conversation> first = pairLoadConversations.getFirst();
                LabelTabSessionListLogic.this.setConversationHasMore(pairLoadConversations.getSecond().booleanValue());
                LabelTabSessionListLogic labelTabSessionListLogic = LabelTabSessionListLogic.this;
                Conversation conversation = (Conversation) CollectionsKt___CollectionsKt.lastOrNull((List) first);
                if (conversation != null) {
                    sortOrder = conversation.getSortOrder();
                } else {
                    sortOrder = LabelTabSessionListLogic.this.getSortOrder();
                }
                labelTabSessionListLogic.setSortOrder(sortOrder);
                LabelTabSessionListLogic labelTabSessionListLogic2 = LabelTabSessionListLogic.this;
                ArrayList arrayList = new ArrayList();
                for (Object obj : first) {
                    if (labelTabSessionListLogic2.acceptConversation((Conversation) obj)) {
                        arrayList.add(obj);
                    }
                }
                TraceLog traceLog2 = traceLog;
                LabelTabSessionListLogic labelTabSessionListLogic3 = LabelTabSessionListLogic.this;
                Iterator it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next2 = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    BaseSessionListLogic.Companion.getClass();
                    AbstractC1860600yPP abstractC1860600yPPLIZ = BaseSessionListLogic.Companion.LIZ((Conversation) next2, traceLog2);
                    if (abstractC1860600yPPLIZ != null && labelTabSessionListLogic3.acceptSessionData(abstractC1860600yPPLIZ)) {
                        Iterator<T> it2 = labelTabSessionListLogic3.getConverters().iterator();
                        do {
                            next = null;
                            if (!it2.hasNext()) {
                                break;
                            }
                            next = it2.next();
                        } while (!((InterfaceC1861790yRK) next).LIZIZ(abstractC1860600yPPLIZ.LIZ));
                        InterfaceC1861790yRK interfaceC1861790yRK = (InterfaceC1861790yRK) next;
                        if (interfaceC1861790yRK != null && (iMSessionInteractLIZ = interfaceC1861790yRK.LIZ(abstractC1860600yPPLIZ)) != null) {
                            iMSessionInteractLIZ.LJIIJJI(labelTabSessionListLogic3.getInteractContext());
                            labelTabSessionListLogic3.getSessionInteracts().put(iMSessionInteractLIZ.a, iMSessionInteractLIZ);
                        }
                    }
                    i = i2;
                }
                IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "LabelTabSessionListLogic_loadConversationsAndRefreshUI", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("from", from), TuplesKt.to("isLoadMore", Boolean.valueOf(z)), TuplesKt.to("conversationsSize", Integer.valueOf(first.size())), TuplesKt.to("conversationHasMore", Boolean.valueOf(LabelTabSessionListLogic.this.getConversationHasMore())), TuplesKt.to("sortOrder", Long.valueOf(LabelTabSessionListLogic.this.getSortOrder())), TuplesKt.to("sessionInteractsSize", Integer.valueOf(LabelTabSessionListLogic.this.getSessionInteracts().size()))));
                ALambdaS537S0200000_12 aLambdaS537S0200000_12 = new ALambdaS537S0200000_12(LabelTabSessionListLogic.this, traceLog, 40);
                long jLIZ = ABDelayTimeExperiment.LIZ();
                if (ABDelayOptExperiment.LIZ()) {
                    NoticeSessionUtilsKt.LIZ(LabelTabSessionListLogic.this, "LabelTabSessionListLogic_loadConversationsAndRefreshUI_debounceTime", jLIZ, aLambdaS537S0200000_12);
                } else {
                    NoticeSessionUtilsKt.LIZIZ(LabelTabSessionListLogic.this, "LabelTabSessionListLogic_loadConversationsAndRefreshUI", jLIZ, aLambdaS537S0200000_12);
                }
                return Unit.INSTANCE;
            }
        }, true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void onBind(String id, int i) {
        UnreadState.UnreadStyle unreadStyleLIZJ;
        UnreadState unreadStateLIZIZ;
        Intrinsics.checkNotNullParameter(id, "id");
        SessionInteract sessionInteract = this.readSessionInteractMap.get(id);
        if (sessionInteract != null) {
            sessionInteract.LJIILJJIL(i, this.mobContext);
            UnreadState unreadStateLIZIZ2 = sessionInteract.LJIIJ().LIZIZ();
            Integer numValueOf = null;
            if (unreadStateLIZIZ2 != null) {
                unreadStyleLIZJ = unreadStateLIZIZ2.LIZJ();
            } else {
                unreadStyleLIZJ = null;
            }
            int iLIZLLL = 0;
            if (unreadStyleLIZJ == UnreadState.UnreadStyle.Number && (unreadStateLIZIZ = sessionInteract.LJIIJ().LIZIZ()) != null) {
                iLIZLLL = unreadStateLIZIZ.LIZLLL();
            }
            RedPointReporter redPointReporter = RedPointReporter.a;
            String str = sessionInteract.a;
            int i2 = sessionInteract.b;
            UnreadState unreadStateLIZIZ3 = sessionInteract.LJIIJ().LIZIZ();
            if (unreadStateLIZIZ3 != null) {
                numValueOf = Integer.valueOf(unreadStateLIZIZ3.LIZIZ());
            }
            redPointReporter.LJIIIZ(str, iLIZLLL, true, i2, numValueOf);
        }
    }

    private final void querySessionData(Map<String, AbstractC1860600yPP> map, TraceLog traceLog) {
        Object next;
        IMSessionInteract iMSessionInteractLIZ;
        Collection<AbstractC1860600yPP> collectionValues = map.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            AbstractC1860600yPP abstractC1860600yPP = (AbstractC1860600yPP) obj;
            if (acceptConversation(abstractC1860600yPP.LIZ) && acceptSessionData(abstractC1860600yPP)) {
                arrayList.add(obj);
            } else {
                onDeleteSessionData(abstractC1860600yPP, traceLog);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC1860600yPP abstractC1860600yPP2 = (AbstractC1860600yPP) it.next();
            Iterator<T> it2 = getConverters().iterator();
            do {
                next = null;
                if (!it2.hasNext()) {
                    break;
                } else {
                    next = it2.next();
                }
            } while (!((InterfaceC1861790yRK) next).LIZIZ(abstractC1860600yPP2.LIZ));
            InterfaceC1861790yRK interfaceC1861790yRK = (InterfaceC1861790yRK) next;
            if (interfaceC1861790yRK != null && (iMSessionInteractLIZ = interfaceC1861790yRK.LIZ(abstractC1860600yPP2)) != null) {
                iMSessionInteractLIZ.LJIIJJI(this.interactContext);
                this.sessionInteracts.put(iMSessionInteractLIZ.a, iMSessionInteractLIZ);
            } else if (abstractC1860600yPP2.LIZ.getLastMessage() == null && !ConversationExtKt.LIZIZ(abstractC1860600yPP2.LIZ)) {
                this.sessionInteracts.remove(abstractC1860600yPP2.LIZ.getConversationId());
            }
        }
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS132S0400000_12(traceLog, (TraceLog) map, (Map<String, AbstractC1860600yPP>) this, (LabelTabSessionListLogic) assembleListData(), (List<? extends SessionInteract>) 7));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void insertOrUpdateSessionData(AbstractC1860600yPP data, UpdateConversationInfo updateConversationInfo, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        insertOrUpdate(data, updateConversationInfo, traceLog);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void onAttachToWindow(RecyclerView.ViewHolder vh, int i, String id) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(id, "id");
        SessionInteract sessionInteract = this.readSessionInteractMap.get(id);
        if (sessionInteract != null) {
            sessionInteract.LJIILIIL(vh, i, this.mobContext);
        }
    }

    public final void batchRefresh(List<? extends SessionInteract> list, String str, TraceLog traceLog) {
        if (list.isEmpty()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("batchRefresh#");
        sb.append(str);
        traceLog.LIZIZ(StringBuilderCache.release(sb), true);
        NoticeSessionUtilsKt.LIZJ("LabelTabSessionListLogic_batchRefresh", new ALambdaS101S1300000_36((List) list, (List<? extends SessionInteract>) this, (LabelTabSessionListLogic) traceLog, (TraceLog) str, (String) 2), true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void onDetachToWindow(RecyclerView.ViewHolder vh, int i, String id) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(id, "id");
        SessionInteract sessionInteract = this.sessionInteracts.get(id);
        if (sessionInteract != null || (sessionInteract = this.deletedData.get(id)) != null) {
            sessionInteract.LJIILL(vh, i, this.mobContext);
        }
    }

    private final void insertOrUpdate(AbstractC1860600yPP abstractC1860600yPP, UpdateConversationInfo updateConversationInfo, TraceLog traceLog) {
        Object next;
        IMSessionInteract iMSessionInteractLIZ;
        if (acceptConversation(abstractC1860600yPP.LIZ) && acceptSessionData(abstractC1860600yPP)) {
            Iterator<T> it = getConverters().iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            } while (!((InterfaceC1861790yRK) next).LIZIZ(abstractC1860600yPP.LIZ));
            InterfaceC1861790yRK interfaceC1861790yRK = (InterfaceC1861790yRK) next;
            if (interfaceC1861790yRK != null && (iMSessionInteractLIZ = interfaceC1861790yRK.LIZ(abstractC1860600yPP)) != null) {
                iMSessionInteractLIZ.LJIIJJI(this.interactContext);
                this.sessionInteracts.put(iMSessionInteractLIZ.a, iMSessionInteractLIZ);
                ALambdaS155S0400000_36 aLambdaS155S0400000_36 = new ALambdaS155S0400000_36(this, traceLog, iMSessionInteractLIZ, updateConversationInfo, 11);
                long jLIZ = ABDelayTimeExperiment.LIZ();
                if (ABDelayOptExperiment.LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LabelTabSessionListLogic_insertOrUpdate_debounceTime_");
                    sb.append(getTag());
                    NoticeSessionUtilsKt.LIZ(this, StringBuilderCache.release(sb), jLIZ, aLambdaS155S0400000_36);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("LabelTabSessionListLogic_insertOrUpdate_delay_");
                sb2.append(getTag());
                NoticeSessionUtilsKt.LIZIZ(this, StringBuilderCache.release(sb2), jLIZ, aLambdaS155S0400000_36);
                return;
            }
            return;
        }
        traceLog.LIZIZ("LabelTabSessionListLogic_insertOrUpdate", true);
        onDeleteSessionData(abstractC1860600yPP, traceLog);
    }

    public void onRefreshUI(List<? extends SessionInteract> list, boolean z, boolean z2, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        if (list != null) {
            if (!C1859830yOA.LJIIIIZZ().e) {
                C1859830yOA.LJIIIIZZ().getClass();
                if (C1859830yOA.LJ()) {
                    IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "LabelTabSessionListLogic_onRefreshUI ignore refresh", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("interactsSize", Integer.valueOf(list.size())), TuplesKt.to("hasSdkDataInMap", Boolean.valueOf(C1859830yOA.LJIIIIZZ().e))));
                    return;
                }
            }
            buildReadOnlyItems(list);
        }
        if (z2) {
            updateActiveStatus();
            updateReadState();
            updateLiveSong();
        }
        refreshUIState(z, traceLog);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onRefreshUI$default(LabelTabSessionListLogic labelTabSessionListLogic, List list, boolean z, boolean z2, TraceLog traceLog, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                list = null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = true;
            }
            labelTabSessionListLogic.onRefreshUI(list, z, z2, traceLog);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRefreshUI");
    }
}
