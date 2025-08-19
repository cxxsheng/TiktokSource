package com.bytedance.im.core.model;

import X.InterfaceC1731890v3o;
import X.InterfaceC20422314os;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkLoadOlderMsgWithLeakAB;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.MessageSortedList;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageBrowserModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public final class MessageBrowserModel extends MultiInstanceBaseObject implements IMessageObserver, InterfaceC20422314os, InterfaceC1731890v3o {
    public final String a;
    public final int[] b;
    public final int c;
    public final MessageSortedList d;
    public IMessageObserver e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final boolean j;

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onAddMessage(int i, Message message) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onGetMessage(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onGetModifyPropertyMsg(Message message, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadFrom(String str) {
        IMessageObserver.CC.$default$onLoadFrom(this, str);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onMinIndexUpdated() {
        IMessageObserver.CC.$default$onMinIndexUpdated(this);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onRegisterStickObserver(List<Message> list) {
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessageAsyncResp(Message message, boolean z) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
    }

    @Override // X.InterfaceC1731890v3o
    public final List<Message> LJII() {
        return this.d;
    }

    @Override // X.InterfaceC1731890v3o
    public final List<Message> LJIJJ() {
        return new ArrayList(this.d);
    }

    @Override // X.InterfaceC1731890v3o
    public final void loadNewerMessageList() {
        LLLLZIL(this.c);
    }

    @Override // X.InterfaceC1731890v3o
    public final void loadOlderMessageList() {
        LLJJ(this.c);
    }

    @Override // X.InterfaceC1731890v3o
    public final void unregister() {
        this.e = null;
        this.d.clear();
        getObserverUtils().E0(this.a, this);
    }

    @Override // X.InterfaceC1731890v3o
    public final void LLF(IMessageObserver iMessageObserver) {
        this.e = iMessageObserver;
        getObserverUtils().T1(this.a, this);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onDelMessage(Message message) {
        IMessageObserver iMessageObserver;
        if (this.d.remove(message) && (iMessageObserver = this.e) != null) {
            iMessageObserver.onDelMessage(message);
        }
    }

    @Override // X.InterfaceC1731890v3o
    public final List<String> h2(final long j) {
        return (List) executeReadBlock("loadMsgUuidListOlderSync", DbType.MSG, DbExePriority.HIGH, Collections.emptyList(), new ITaskRunnable() { // from class: X.14oV
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                MessageBrowserModel messageBrowserModel = this.a;
                long j2 = j;
                messageBrowserModel.getClass();
                ArrayList arrayList = new ArrayList(messageBrowserModel.d);
                return messageBrowserModel.getIMMsgDaoDelegate().LJI(messageBrowserModel.a, j2, messageBrowserModel.getLeakMsgRepairManager().LJIIIZ(messageBrowserModel.g3(arrayList), messageBrowserModel.a), messageBrowserModel.b);
            }
        });
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onRecallMessage(Message message) {
        if (message != null && this.e != null) {
            this.d.update(message);
            this.e.onRecallMessage(message);
        }
    }

    @Override // X.InterfaceC1731890v3o
    public final List<Message> LLJILLL(final long j) {
        List<Message> list = (List) executeReadBlock("loadOlderMessageListSync2", DbType.MSG, DbExePriority.NORMAL, new ArrayList(0), new ITaskRunnable() { // from class: X.14ob
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                MessageBrowserModel messageBrowserModel = this.a;
                long j2 = j;
                return messageBrowserModel.getIMMsgDaoDelegate().LJJIIZI(j2, messageBrowserModel.c, messageBrowserModel.a, messageBrowserModel.b);
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("result:");
        sb.append(list.size());
        logi(StringBuilderCache.release(sb));
        return list;
    }

    public final long g3(List<Message> list) {
        if (list.isEmpty()) {
            return 0L;
        }
        long baseMsgIndexV2 = getSPUtils().getBaseMsgIndexV2();
        Iterator<Message> it = list.iterator();
        long jMin = Long.MAX_VALUE;
        while (it.hasNext()) {
            long indexInConversationV2 = it.next().getIndexInConversationV2();
            if (indexInConversationV2 >= baseMsgIndexV2) {
                jMin = Math.min(indexInConversationV2, jMin);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return 0L;
        }
        return jMin;
    }

    /* renamed from: com.bytedance.im.core.model.MessageBrowserModel$1, reason: invalid class name */
    public class AnonymousClass1 implements ITaskCallback<Pair<List<Message>, LeakMsgPreContinueInfo>> {
        public final /* synthetic */ String a;

        @Override // com.bytedance.im.core.internal.task.ITaskCallback
        public final void LLIIJI(Pair<List<Message>, LeakMsgPreContinueInfo> pair) {
            Pair<List<Message>, LeakMsgPreContinueInfo> pair2 = pair;
            MessageBrowserModel.this.logi("onCallback");
            MessageBrowserModel messageBrowserModel = MessageBrowserModel.this;
            List<Message> list = (List) pair2.first;
            Object obj = pair2.second;
            String str = this.a;
            messageBrowserModel.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPerformInitInMessageBrowserModel_size=");
            sb.append(list.size());
            sb.append("_info=");
            sb.append(obj);
            messageBrowserModel.logi(StringBuilderCache.release(sb));
            messageBrowserModel.g = false;
            messageBrowserModel.d.addAll(list);
            messageBrowserModel.onQueryMessage(list, 1, str);
        }

        public AnonymousClass1(String str) {
            this.a = str;
        }
    }

    @Override // X.InterfaceC1731890v3o
    public final void LLJJ(final int i) {
        if (!this.j && getLeakMsgRepairManager().LIZIZ(this.a)) {
            logi("checking now");
            this.h = true;
        } else {
            if (this.g) {
                logi("querying now");
                return;
            }
            this.g = true;
            final ArrayList arrayList = new ArrayList(this.d);
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14oR
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    MessageBrowserModel messageBrowserModel = this.a;
                    List<Message> list = arrayList;
                    int i2 = i;
                    messageBrowserModel.logi("onRun");
                    if (!messageBrowserModel.d.isEmpty()) {
                        Message message = messageBrowserModel.d.get(r1.size() - 1);
                        if (message != null) {
                            return messageBrowserModel.getIMMsgDaoDelegate().queryOlderMessageList(messageBrowserModel.a, message.getOrderIndex(), messageBrowserModel.getLeakMsgRepairManager().LJIIIZ(messageBrowserModel.g3(list), messageBrowserModel.a), i2, messageBrowserModel.b);
                        }
                    }
                    return Collections.emptyList();
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14oY
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    MessageBrowserModel messageBrowserModel = this.a;
                    List<Message> list = (List) obj;
                    messageBrowserModel.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("result:");
                    sb.append(list.size());
                    messageBrowserModel.logi(StringBuilderCache.release(sb));
                    messageBrowserModel.g = false;
                    messageBrowserModel.onLoadOlder(list, true);
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("MessageBrowserModel_loadOlderMessageList", DbType.MSG, DbAction.READ, DbExePriority.HIGH, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
        }
    }

    @Override // X.InterfaceC1731890v3o
    public final void LLLLZIL(final int i) {
        if (!this.j && getLeakMsgRepairManager().LIZIZ(this.a)) {
            logi("checking now");
            this.i = true;
            return;
        }
        if (!this.f && !this.g) {
            this.g = true;
            final ArrayList arrayList = new ArrayList(this.d);
            ITaskRunnable<List<Message>> iTaskRunnable = new ITaskRunnable<List<Message>>() { // from class: com.bytedance.im.core.model.MessageBrowserModel.2
                /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.util.List<com.bytedance.im.core.model.Message> LJLJLLL() {
                    /*
                        r14 = this;
                        com.bytedance.im.core.model.MessageBrowserModel r1 = com.bytedance.im.core.model.MessageBrowserModel.this
                        java.lang.String r0 = "onRun"
                        r1.logi(r0)
                        com.bytedance.im.core.model.MessageBrowserModel r1 = com.bytedance.im.core.model.MessageBrowserModel.this
                        com.bytedance.im.core.internal.utils.MessageSortedList r0 = r1.d
                        boolean r0 = r0.isEmpty()
                        r4 = 0
                        if (r0 == 0) goto L72
                        r0 = 0
                    L13:
                        com.bytedance.im.core.model.MessageBrowserModel r1 = com.bytedance.im.core.model.MessageBrowserModel.this
                        com.bytedance.im.core.model.ConversationListModel r2 = r1.getConversationListModel()
                        java.lang.String r1 = r1.a
                        com.bytedance.im.core.model.Conversation r2 = r2.getConversation(r1)
                        if (r0 == 0) goto Lda
                        if (r2 == 0) goto Lda
                        com.bytedance.im.core.model.Message r1 = r2.getLastMessage()
                        if (r1 == 0) goto Lda
                        long r5 = r0.getOrderIndex()
                        com.bytedance.im.core.model.Message r1 = r2.getLastMessage()
                        long r2 = r1.getOrderIndex()
                        int r1 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
                        if (r1 >= 0) goto Lda
                        com.bytedance.im.core.model.MessageBrowserModel r1 = com.bytedance.im.core.model.MessageBrowserModel.this
                        com.bytedance.im.core.model.LeakMsgRepairManager r9 = r1.getLeakMsgRepairManager()
                        com.bytedance.im.core.model.MessageBrowserModel r3 = com.bytedance.im.core.model.MessageBrowserModel.this
                        java.lang.String r8 = r3.a
                        java.util.List r2 = r2
                        boolean r1 = r2.isEmpty()
                        if (r1 != 0) goto L7b
                        com.bytedance.im.core.internal.utils.SPUtils r1 = r3.getSPUtils()
                        long r10 = r1.getBaseMsgIndexV2()
                        java.util.Iterator r7 = r2.iterator()
                        r2 = -9223372036854775808
                    L59:
                        boolean r1 = r7.hasNext()
                        if (r1 == 0) goto L7e
                        java.lang.Object r1 = r7.next()
                        com.bytedance.im.core.model.Message r1 = (com.bytedance.im.core.model.Message) r1
                        long r5 = r1.getIndexInConversationV2()
                        int r1 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
                        if (r1 < 0) goto L59
                        long r2 = java.lang.Math.max(r5, r2)
                        goto L59
                    L72:
                        com.bytedance.im.core.internal.utils.MessageSortedList r0 = r1.d
                        java.lang.Object r0 = r0.get(r4)
                        com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
                        goto L13
                    L7b:
                        r2 = 0
                        goto L87
                    L7e:
                        r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                        int r1 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                        if (r1 == 0) goto L7b
                    L87:
                        long r9 = r9.LJIIIIZZ(r2, r8)
                        com.bytedance.im.core.model.MessageBrowserModel r1 = com.bytedance.im.core.model.MessageBrowserModel.this
                        X.14iY r5 = r1.getIMMsgDaoDelegate()
                        com.bytedance.im.core.model.MessageBrowserModel r1 = com.bytedance.im.core.model.MessageBrowserModel.this
                        java.lang.String r6 = r1.a
                        long r7 = r0.getOrderIndex()
                        int r0 = r3
                        int r11 = r0 + 5
                        com.bytedance.im.core.model.MessageBrowserModel r0 = com.bytedance.im.core.model.MessageBrowserModel.this
                        int[] r12 = r0.b
                        r13 = 1
                        java.util.List r3 = r5.queryNewerMessageList(r6, r7, r9, r11, r12, r13)
                        int r1 = r3.size()
                        int r0 = r3
                        if (r1 <= r0) goto Ld5
                        int r1 = r3.size()
                        int r0 = r3
                        int r1 = r1 - r0
                        int r0 = r3.size()
                        java.util.List r3 = r3.subList(r1, r0)
                        com.bytedance.im.core.model.MessageBrowserModel r0 = com.bytedance.im.core.model.MessageBrowserModel.this
                        r0.f = r4
                    Lc1:
                        com.bytedance.im.core.model.MessageBrowserModel r1 = com.bytedance.im.core.model.MessageBrowserModel.this
                        boolean r0 = r1.f
                        if (r0 == 0) goto Lde
                        com.bytedance.im.core.internal.utils.WriteMsgCacheManager r2 = r1.getWriteMsgCacheManager()
                        com.bytedance.im.core.model.MessageBrowserModel r0 = com.bytedance.im.core.model.MessageBrowserModel.this
                        java.lang.String r1 = r0.a
                        int[] r0 = r0.b
                        r2.h3(r1, r3, r0, r13)
                        return r3
                    Ld5:
                        com.bytedance.im.core.model.MessageBrowserModel r0 = com.bytedance.im.core.model.MessageBrowserModel.this
                        r0.f = r13
                        goto Lc1
                    Lda:
                        java.util.List r3 = java.util.Collections.emptyList()
                    Lde:
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.model.MessageBrowserModel.AnonymousClass2.LJLJLLL():java.lang.Object");
                }
            };
            ITaskCallback iTaskCallback = new ITaskCallback<List<Message>>() { // from class: com.bytedance.im.core.model.MessageBrowserModel.3
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(List<Message> list) {
                    List<Message> list2 = list;
                    MessageBrowserModel messageBrowserModel = MessageBrowserModel.this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("result:");
                    sb.append(list2.size());
                    messageBrowserModel.logi(StringBuilderCache.release(sb));
                    MessageBrowserModel.this.g = false;
                    if (!list2.isEmpty()) {
                        Collections.reverse(list2);
                        MessageBrowserModel.this.d.addList(list2);
                    }
                    MessageBrowserModel.this.onLoadNewer(list2, true);
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("MessageBrowserModel_loadNewerMessageList", DbType.MSG, DbAction.READ, DbExePriority.HIGH, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uptonew or querying:");
        sb.append(this.g);
        logi(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadMsgByIndexV2(List<Message> list) {
        if (this.d.isEmpty() || !this.j) {
            return;
        }
        Iterator<Message> it = this.d.iterator();
        long j = Long.MAX_VALUE;
        long j2 = Long.MIN_VALUE;
        while (it.hasNext()) {
            long orderIndex = it.next().getOrderIndex();
            if (orderIndex < j) {
                j = orderIndex;
            }
            if (orderIndex > j2) {
                j2 = orderIndex;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Message message : list) {
            long orderIndex2 = message.getOrderIndex();
            if (orderIndex2 > j && orderIndex2 < j2) {
                this.d.insertOrUpdate(message);
                arrayList.add(message);
            }
        }
        if (!arrayList.isEmpty() && this.e != null) {
            onQueryMessage(arrayList, 1, "onLoadMsgByIndexV2");
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadNewer(List<Message> list, boolean z) {
        IMessageObserver iMessageObserver = this.e;
        if (iMessageObserver != null) {
            iMessageObserver.onLoadNewer(list, z);
        }
    }

    public MessageBrowserModel(IMSdkContext iMSdkContext, String str) {
        this(iMSdkContext, str, null);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onClearMessage(String str, boolean z) {
        this.d.clear();
        this.e.onClearMessage(str, z);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadOlder(List<Message> list, boolean z) {
        if (list != null && !list.isEmpty()) {
            this.d.appendList(list);
        }
        IMessageObserver iMessageObserver = this.e;
        if (iMessageObserver != null) {
            iMessageObserver.onLoadOlder(list, z);
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onUpdateMessage(List<Message> list, int i) {
        if (list != null && !list.isEmpty()) {
            this.d.updateList(list);
            IMessageObserver iMessageObserver = this.e;
            if (iMessageObserver != null) {
                iMessageObserver.onUpdateMessage(list, i);
            }
        }
    }

    @Override // X.InterfaceC20422314os
    public final void LLLZLZ(String str, List<Message> list) {
        if (TextUtils.equals(this.a, str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mRequestLoadOlder:");
            sb.append(this.h);
            sb.append(", mRequestLoadNewer");
            sb.append(this.i);
            logi(StringBuilderCache.release(sb));
            if (this.h) {
                loadOlderMessageList();
            } else {
                if (!this.i) {
                    return;
                }
                loadNewerMessageList();
            }
        }
    }

    public MessageBrowserModel(IMSdkContext iMSdkContext, String str, int[] iArr) {
        this(iMSdkContext, str, iArr, 50);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onQueryMessage(List<Message> list, int i, String str) {
        IMessageObserver iMessageObserver = this.e;
        if (iMessageObserver != null) {
            iMessageObserver.onQueryMessage(list, i, str);
        }
    }

    public MessageBrowserModel(IMSdkContext iMSdkContext, String str, int[] iArr, int i) {
        super(iMSdkContext);
        this.a = str;
        this.b = iArr;
        this.c = i;
        this.d = new MessageSortedList();
        this.j = ImSdkLoadOlderMsgWithLeakAB.LIZ(iMSdkContext);
    }
}
