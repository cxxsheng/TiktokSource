package com.ss.android.ugc.aweme.im.sdk.module.session.fold;

import X.AbstractC1860600yPP;
import X.AbstractC1861480yQp;
import X.C0LKR;
import X.C0MPA;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1837890xom;
import X.C1858880yMd;
import X.C1860220yOn;
import X.C1861450yQm;
import X.C1861660yR7;
import X.C1863320yTn;
import X.C20433614qh;
import X.C20437114rG;
import X.InterfaceC1861790yRK;
import X.InterfaceC1861800yRL;
import X.InterfaceC1861840yRP;
import X.InterfaceC20407614mV;
import X.InterfaceC515840K4t;
import X.InterfaceC557060LmH;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImFoldSessionRefreshUiSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.data.GroupSessionData;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.hint.HintGeneratorChain;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.service.EnterMessageListActivityParams;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS286S0300000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FoldSessionListLogic extends BaseSessionListLogic implements InterfaceC20407614mV {
    public static final C1861450yQm Companion = new C1861450yQm();
    public static final List<InterfaceC515840K4t> mCallbacks = new ArrayList();
    public final Lazy converters$delegate;
    public final EnterMessageListActivityParams enterParams;
    public final InterfaceC1861800yRL interactContext;
    public final C1860220yOn mobContext;
    public final InterfaceC1861840yRP refreshRequester;
    public final ConcurrentHashMap<String, SessionInteract> sessionInteracts;
    public final Map<String, Boolean> visitMap;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public void expandAllInteract() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public int getTag() {
        return 14;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void insertOrUpdateSessionData(AbstractC1860600yPP data, UpdateConversationInfo updateConversationInfo, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public long loadMore(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void onBind(String id, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onDeleteExternalInteract(String id, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void onDetachToWindow(RecyclerView.ViewHolder vh, int i, String id) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(id, "id");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void onFirstFrameComplete() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public void onSessionShowMob(int i, C1858880yMd c1858880yMd) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onUpdateBusinessData(List<BaseCellModel> list, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onUpdateExternalInteract(AbstractC1861480yQp interact, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(interact, "interact");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void refreshData() {
    }

    public final InterfaceC1861800yRL getInteractContext() {
        return this.interactContext;
    }

    public final InterfaceC1861840yRP getRefreshRequester() {
        return this.refreshRequester;
    }

    public final ConcurrentHashMap<String, SessionInteract> getSessionInteracts() {
        return this.sessionInteracts;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public int getListSize() {
        return this.sessionInteracts.size();
    }

    private final List<InterfaceC1861790yRK> getConverters() {
        return (List) this.converters$delegate.getValue();
    }

    public final void refreshUi() {
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS843S0100000_12(this, 157));
    }

    private final void initData() {
        C1861450yQm c1861450yQm = Companion;
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        TraceLog traceLogLIZIZ = C20437114rG.LIZIZ.LIZIZ();
        c1861450yQm.getClass();
        C1861450yQm.LIZ(traceLogLIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        C1837890xom.LIZ().getClass();
        C20433614qh.LJIIIZ().d3(this);
        mCallbacks.add(this);
        initData();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        mCallbacks.remove(this);
        C1837890xom.LIZ().getClass();
        C20433614qh.LJIIIZ().LLLZZ(this);
    }

    @Override // X.InterfaceC20407614mV
    public void onAddConversationToBox(Conversation conversation) {
        C1861450yQm c1861450yQm = Companion;
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        TraceLog traceLogLIZIZ = C20437114rG.LIZIZ.LIZIZ();
        c1861450yQm.getClass();
        C1861450yQm.LIZ(traceLogLIZIZ);
    }

    @Override // X.InterfaceC20407614mV
    public void onBatchAddConversationToBox(ArrayList<Conversation> conversations) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        C1861450yQm c1861450yQm = Companion;
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        TraceLog traceLogLIZIZ = C20437114rG.LIZIZ.LIZIZ();
        c1861450yQm.getClass();
        C1861450yQm.LIZ(traceLogLIZIZ);
    }

    @Override // X.InterfaceC20407614mV
    public void onRemoveConversationFromBox(Conversation conversation) {
        Companion.getClass();
        if (conversation != null) {
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("FoldSessionListLogic_deleteConversation", true);
            Iterator<T> it = mCallbacks.iterator();
            while (it.hasNext()) {
                ((InterfaceC515840K4t) it.next()).onDeleteSessionData(new GroupSessionData(conversation, new HintGeneratorChain(0), -1), traceLog);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldSessionListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.sessionInteracts = new ConcurrentHashMap<>();
        this.visitMap = new LinkedHashMap();
        EnterMessageListActivityParams enterMessageListActivityParams = (EnterMessageListActivityParams) getInjectionAware().LIZ(EnterMessageListActivityParams.class, "key_enter_param");
        this.enterParams = enterMessageListActivityParams;
        this.mobContext = new C1860220yOn("attachView", (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), getTag(), C1863320yTn.LIZJ(enterMessageListActivityParams != null ? enterMessageListActivityParams.getEnterFrom() : null));
        this.refreshRequester = new InterfaceC1861840yRP() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.fold.FoldSessionListLogic$refreshRequester$1
            @Override // X.InterfaceC1861840yRP
            public final void LIZIZ(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
            }

            @Override // X.InterfaceC1861840yRP
            public final void LIZ(SessionInteract target) {
                Intrinsics.checkNotNullParameter(target, "target");
                if (((Boolean) ImFoldSessionRefreshUiSetting.LIZ.getValue()).booleanValue()) {
                    NoticeSessionUtilsKt.LIZJ("FoldSessionListLogic_refresh", new ALambdaS286S0300000_12(target, this, this.LIZ, 11), true);
                }
            }
        };
        this.interactContext = new InterfaceC1861800yRL() { // from class: X.0yR8
            @Override // X.InterfaceC1861800yRL
            public final InterfaceC1861840yRP LIZ() {
                return this.LIZ.getRefreshRequester();
            }

            @Override // X.InterfaceC1861800yRL
            public final Integer getTabName() {
                return Integer.valueOf(this.LIZ.getTag());
            }
        };
        this.converters$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS561S0200000_36(injectionAware, this, 103));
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
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (getTag() == 12) {
            linkedHashMap.put("from_homepage_familiar", ProfileManager.VERSION);
        }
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
        c0lkr.LIZIZ(linkedHashMap);
        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
    }

    @Override // X.InterfaceC20407614mV
    public void onUpdateConversationInBox(Conversation conversation, int i) {
        C1861450yQm c1861450yQm = Companion;
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        TraceLog traceLogLIZIZ = C20437114rG.LIZIZ.LIZIZ();
        c1861450yQm.getClass();
        C1861450yQm.LIZ(traceLogLIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onDeleteSessionData(AbstractC1860600yPP data, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        SessionInteract sessionInteractRemove = this.sessionInteracts.remove(data.LIZ.getConversationId());
        if (sessionInteractRemove != null) {
            sessionInteractRemove.e = null;
            sessionInteractRemove.d = null;
            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS843S0100000_12(this, 155));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onQuerySessionData(Map<String, AbstractC1860600yPP> dataList, TraceLog traceLog) {
        Object next;
        IMSessionInteract iMSessionInteractLIZ;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        TraceLog.Companion companion = TraceLog.LJI;
        traceLog.LIZIZ("oqsd1", false);
        traceLog.LIZIZ("oqsd2", false);
        for (AbstractC1860600yPP abstractC1860600yPP : dataList.values()) {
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
                SessionInteract sessionInteract = this.sessionInteracts.get(iMSessionInteractLIZ.a);
                if (sessionInteract != null) {
                    iMSessionInteractLIZ.LJIIIIZZ(sessionInteract);
                }
                this.sessionInteracts.put(iMSessionInteractLIZ.a, iMSessionInteractLIZ);
                iMSessionInteractLIZ.LJIIJJI(this.interactContext);
            } else if (abstractC1860600yPP.LIZ.getLastMessage() == null && !ConversationExtKt.LIZIZ(abstractC1860600yPP.LIZ)) {
                this.sessionInteracts.remove(abstractC1860600yPP.LIZ.getConversationId());
            }
        }
        traceLog.LIZIZ("oqsd3", false);
        Collection<SessionInteract> collectionValues = this.sessionInteracts.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(collectionValues, C1861660yR7.a);
        traceLog.LIZIZ("oqsd4", false);
        traceLog.LIZIZ("oqsd5", false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update size ");
        sb.append(dataList.size());
        sb.append(", all size ");
        sb.append(this.sessionInteracts.size());
        sb.append(", refresh size ");
        sb.append(listSortedWith.size());
        NoticeSessionUtilsKt.LIZLLL("ripsSession/query", StringBuilderCache.release(sb));
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS537S0200000_12(this, (FoldSessionListLogic) listSortedWith, (List<? extends SessionInteract>) 39));
        traceLog.LIZIZ("oqsd6", false);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void onAttachToWindow(RecyclerView.ViewHolder vh, int i, String id) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(id, "id");
        SessionInteract sessionInteract = this.sessionInteracts.get(id);
        if (sessionInteract != null) {
            sessionInteract.LJIILIIL(vh, i, this.mobContext);
        }
        this.visitMap.put(id, Boolean.TRUE);
    }
}
