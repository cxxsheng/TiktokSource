package com.bytedance.im.core.ext;

import X.InterfaceC20412814nL;
import android.text.TextUtils;
import com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.ISimpleMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.ResponseBody;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NewMsgNotifyHandlerExtend extends MultiInstanceBaseObject {
    public final Map<String, List<IMessageObserver>> a;
    public final Set<InterfaceC20412814nL> b;
    public final Function0<Boolean> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMsgNotifyHandlerExtend(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = new ConcurrentHashMap();
        this.b = new CopyOnWriteArraySet();
        this.c = AFLambdaS339S0000000_41.get$arr$(64);
    }

    public final void g3(ResponseBody responseBody) {
        if (responseBody == null) {
            return;
        }
        final MessageBody messageBody = responseBody.has_new_message_notify.message;
        if (messageBody == null) {
            loge("realHandleNewMsg message null");
            return;
        }
        if (!getNewMsgNotifyHandlerMultiInstanceExt().getCommandMessageHandler().z3(messageBody)) {
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.ext.NewMsgNotifyHandlerExtend$realHandleNewMsg$task$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    String str;
                    ProcessNotifyResult processNotifyResult = new ProcessNotifyResult();
                    if (this.a.getMessageUtils().t3(messageBody)) {
                        Map<String, String> map = messageBody.ext;
                        if (map != null && map.containsKey("s:client_message_id") && !TextUtils.isEmpty(map.get("s:client_message_id"))) {
                            str = map.get("s:client_message_id");
                        } else {
                            str = "";
                        }
                        processNotifyResult.LJII = this.a.getConvertUtils().m3(null, messageBody, str);
                    }
                    return processNotifyResult;
                }
            };
            final ITaskCallback iTaskCallback = new ITaskCallback() { // from class: com.bytedance.im.core.ext.NewMsgNotifyHandlerExtend$realHandleNewMsg$callback$1
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    Message message = ((ProcessNotifyResult) obj).LJII;
                    if (message != null) {
                        Iterator it = ((CopyOnWriteArraySet) this.a.b).iterator();
                        while (it.hasNext()) {
                            if (!((InterfaceC20412814nL) it.next()).LLILZLL(message)) {
                                return;
                            }
                        }
                        NewMsgNotifyHandlerExtend newMsgNotifyHandlerExtend = this.a;
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(message);
                        newMsgNotifyHandlerExtend.isDouyin();
                        if (listListOf == null || listListOf.isEmpty()) {
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (T t2 : listListOf) {
                            if (((Message) t2).getSvrStatus() == 0) {
                                arrayList.add(t2);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        List list = (List) ((ConcurrentHashMap) newMsgNotifyHandlerExtend.a).get(((Message) listListOf.get(0)).getConversationId());
                        if (list == null) {
                            return;
                        }
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((ISimpleMessageObserver) it2.next()).onGetMessage(arrayList, 0, null);
                        }
                    }
                }
            };
            if (ThreadUtils.LIZIZ()) {
                execute("NewMsgNotifyHandlerExtend_realHandleNewMsg", iTaskRunnable, iTaskCallback, getExecutorFactory().LLLLLLLLL());
                return;
            }
            Object objLJLJLLL = iTaskRunnable.LJLJLLL();
            Intrinsics.checkNotNullExpressionValue(objLJLJLLL, "onRun(...)");
            final ProcessNotifyResult processNotifyResult = (ProcessNotifyResult) objLJLJLLL;
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.ext.NewMsgNotifyHandlerExtend$realHandleNewMsg$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    iTaskCallback.LLIIJI(processNotifyResult);
                }
            });
        }
    }
}
