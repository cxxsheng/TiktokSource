package com.bytedance.im.core.ext;

import X.InterfaceC1837680xoR;
import X.InterfaceC20412814nL;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.MessageSortedList;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.ISimpleMessageObserver;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SimpleMessageModel extends MultiInstanceBaseObject implements IMessageObserver, InterfaceC20412814nL, InterfaceC1837680xoR {
    public static final Companion d = new Companion();
    public static final Map<String, Conversation> e = new ConcurrentHashMap();
    public final String a;
    public ISimpleMessageObserver b;
    public final MessageSortedList c;

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onClearMessage(String str, boolean z) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onDelMessage(Message message) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onGetModifyPropertyMsg(Message message, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadFrom(String str) {
        IMessageObserver.CC.$default$onLoadFrom(this, str);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
        IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadNewer(List<Message> list, boolean z) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadOlder(List<Message> list, boolean z) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onMinIndexUpdated() {
        IMessageObserver.CC.$default$onMinIndexUpdated(this);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onQueryMessage(List<Message> list, int i, String str) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onRecallMessage(Message message) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onRegisterStickObserver(List<Message> list) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onUpdateMessage(List<Message> list, int i) {
    }

    @Override // X.InterfaceC20412814nL
    public final boolean LLILZLL(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String uuid = msg.getUuid();
        Iterator<Message> it = this.c.iterator();
        while (it.hasNext()) {
            Message next = it.next();
            if (Intrinsics.areEqual(next.getUuid(), uuid)) {
                if (next != null) {
                    return false;
                }
                return true;
            }
        }
        return true;
    }

    @Override // X.InterfaceC1837680xoR
    public final void i2(ISimpleMessageObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        logi("register enter");
        this.b = observer;
        final NewMsgNotifyHandlerExtend newMsgNotifyHandlerExtend = getNewMsgNotifyHandlerExtend();
        final String conversationId = this.a;
        newMsgNotifyHandlerExtend.getClass();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        newMsgNotifyHandlerExtend.isDouyin();
        final Runnable runnable = new Runnable() { // from class: com.bytedance.im.core.ext.NewMsgNotifyHandlerExtend$registerByInboxType$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List arrayList = (List) ((ConcurrentHashMap) newMsgNotifyHandlerExtend.a).get(conversationId);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                if (!arrayList.contains(this)) {
                    arrayList.add(this);
                }
                ((ConcurrentHashMap) newMsgNotifyHandlerExtend.a).put(conversationId, arrayList);
            }
        };
        if (ThreadUtils.LIZIZ()) {
            runnable.run();
        } else {
            final Function0<Boolean> function0 = newMsgNotifyHandlerExtend.c;
            newMsgNotifyHandlerExtend.execute("NewMsgNotifyHandlerExtend_ensureInMainThread", new ITaskRunnable(function0) { // from class: com.bytedance.im.core.ext.NewMsgNotifyHandlerExtend$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(function0, "function");
                    this.a = function0;
                }

                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final /* synthetic */ Object LJLJLLL() {
                    return this.a.invoke();
                }
            }, new ITaskCallback() { // from class: com.bytedance.im.core.ext.NewMsgNotifyHandlerExtend$ensureInMainThread$1
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    runnable.run();
                }
            });
        }
        NewMsgNotifyHandlerExtend newMsgNotifyHandlerExtend2 = getNewMsgNotifyHandlerExtend();
        newMsgNotifyHandlerExtend2.getClass();
        ((CopyOnWriteArraySet) newMsgNotifyHandlerExtend2.b).add(this);
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onAddMessage(int i, Message message) {
        ISimpleMessageObserver iSimpleMessageObserver = this.b;
        if (iSimpleMessageObserver != null) {
            iSimpleMessageObserver.onAddMessage(i, message);
        }
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessageAsyncResp(Message message, boolean z) {
        ISimpleMessageObserver iSimpleMessageObserver = this.b;
        if (iSimpleMessageObserver != null) {
            iSimpleMessageObserver.onSendMessageAsyncResp(message, z);
        }
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
        ISimpleMessageObserver iSimpleMessageObserver = this.b;
        if (iSimpleMessageObserver != null) {
            iSimpleMessageObserver.onSendMessage(i, message, sendMsgMetrics);
        }
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onGetMessage(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra) {
        if (list != null) {
            this.c.addList(list);
        }
        ISimpleMessageObserver iSimpleMessageObserver = this.b;
        if (iSimpleMessageObserver != null) {
            iSimpleMessageObserver.onGetMessage(list, i, receiveMsgExtra);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleMessageModel(String conversationId, long j, IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = conversationId;
        new LinkedHashSet();
        this.c = new MessageSortedList();
    }
}
