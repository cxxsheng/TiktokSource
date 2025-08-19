package com.bytedance.im.core.model;

import X.C1753880vdH;
import X.C1838790xqE;
import X.C1855570yHI;
import X.C1855580yHJ;
import X.C1858190yLW;
import X.C20434214qn;
import X.C20583315Zk;
import X.C530180Kk1;
import X.InterfaceC1481305kG;
import X.InterfaceC1753900vdJ;
import X.InterfaceC20413214nP;
import X.InterfaceC20414914ng;
import com.bytedance.im.core.client.UnreadCountCalculator;
import com.bytedance.im.core.client.callback.IPageRequestListener;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.label.UnReadCountInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.proto.ConversationMessageListType;
import com.bytedance.im.core.proto.MessageDirection;
import com.bytedance.im.core.proto.SortType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public interface IConversationListModel {
    Boolean B1(String str, String str2);

    void B2(String str, long j, MessageDirection messageDirection, int i, C20434214qn c20434214qn, Function1 function1);

    void C2(AsyncRangeInfo asyncRangeInfo);

    void D(String str);

    void E2(List<IMessageFilter> list);

    long G0(String str);

    void G2(C1753880vdH c1753880vdH);

    Conversation LJIILJJIL(long j, long j2, String str);

    void LJIILL();

    void LJJLIIJ(Message message);

    List LJLIL(int i, String str);

    Conversation LJLILLLLZI(String str, boolean z);

    boolean LJLL();

    void LJLLLLLL(List list, List list2, C20583315Zk c20583315Zk);

    void LLFII(InterfaceC20413214nP interfaceC20413214nP, boolean z);

    List<Member> LLILLIZIL(List<String> list);

    void LLILZIL(List list, C1858190yLW c1858190yLW);

    Member LLJILJILJ(String str, String str2);

    Conversation LLJJIJIIJIL(String str, String str2);

    Map<String, UnReadCountInfo> LLJJJJ();

    void LLJJJJJIL(List list);

    void LLJJL(String str, boolean z, IRequestListener<Conversation> iRequestListener);

    void LLJL(int i, long j, C1855580yHJ c1855580yHJ);

    void LLJLLIL(int[] iArr, long j, int i, boolean z, InterfaceC20414914ng interfaceC20414914ng);

    void LLLIZZ(List<String> list, IRequestListener<Boolean> iRequestListener);

    void LLLJIL(String str);

    void LLLLLL(List list, IRequestListener iRequestListener);

    Set<String> LLLLLLLZIL();

    long LLLZL(String str);

    void LLLZZIL(long j, IRequestListener<Conversation> iRequestListener);

    com.bytedance.im.core.model.cache.ConversationMemoryCache LLZLI();

    void LLZZZZ(InterfaceC20413214nP interfaceC20413214nP);

    void M0();

    void M2(List<Conversation> list, String str, TraceLog traceLog);

    boolean N(String str, boolean z, boolean z2, List list);

    void P2(PreAsyncInfo preAsyncInfo);

    Conversation Q0(long j);

    List<Conversation> S2();

    InterfaceC1481305kG T();

    void U1(String str);

    void Z0(String str, List list, IRequestListener iRequestListener);

    void addObserver(IConversationListObserver iConversationListObserver);

    List<Conversation> batchGetUnreadConversationListSync(List<String> list, int[] iArr, int i, int i2);

    boolean c0();

    void clearUnreadCountInfoData(IRequestListener<Boolean> iRequestListener);

    void createConversation(CreateConversationBean createConversationBean, IRequestListener<Conversation> iRequestListener);

    void createGroupConversation(int i, List<Long> list, String str, Map<String, String> map, IRequestListener<Conversation> iRequestListener);

    void d0(List<String> list);

    void deleteConversation(String str, IRequestListener<String> iRequestListener);

    boolean e0();

    void e1(Conversation conversation, int i);

    void e2(String str);

    void fetchAllOpenConversation(int i);

    void getAllConversation();

    void getAllConversationByInboxType(int i);

    List<Conversation> getAllConversationSync();

    List<Conversation> getAllConversationSyncNoSort();

    Conversation getConversation(long j);

    Conversation getConversation(String str);

    void getConversation(String str, IRequestListener<Conversation> iRequestListener);

    List<Conversation> getGroupConversationList(long j, long j2, long j3, int i, int i2);

    List<Conversation> getGroupListByCoreExt(String str, String str2, int i, int i2);

    List<IMessageFilter> getGroupOwnerMsgFilters();

    void getJoinedGroupList(int i, long j, long j2, SortType sortType, IPageRequestListener<List<Conversation>> iPageRequestListener);

    Conversation getLastUnreadConversationByTargetLabel(List<String> list);

    void getOwnedGroupList(int i, long j, long j2, SortType sortType, IPageRequestListener<List<Conversation>> iPageRequestListener);

    void getSpecifiedMessageList(String str, ConversationMessageListType conversationMessageListType, long j, long j2, IPageRequestListener<List<Message>> iPageRequestListener);

    int getTotalUnreadCount(Conversation conversation);

    UnreadCountCalculator getUnreadCountCalculator();

    void h(List list, C530180Kk1 c530180Kk1);

    boolean i0();

    List<Message> initMessageList(String str, int i);

    void injectUnreadCountCalculator(UnreadCountCalculator unreadCountCalculator);

    boolean isConversationForeground(String str);

    void j(String str, ArrayList<Conversation> arrayList);

    void j1(List<InterfaceC1753900vdJ> list);

    void k1(UpdateConversationInfo updateConversationInfo);

    void loadRemainConversations();

    void markAllConversationRead();

    void markConversationRead(String str);

    void markConversationRead(String str, long j);

    void printAllUnreadInfo();

    void queryMemberList(String str, IRequestListener<List<Member>> iRequestListener);

    long r(List<String> list);

    void refreshLoadedConversations();

    void removeObserver(IConversationListObserver iConversationListObserver);

    void t0(int i, long j, C1855570yHI c1855570yHI, List list);

    void u1(int i, long j, long j2, C1838790xqE c1838790xqE);

    void y0(List<InterfaceC1753900vdJ> list);
}
