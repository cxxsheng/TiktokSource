package com.bytedance.im.core.repair.handler;

import android.text.TextUtils;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.ConversationCheckInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.huawei.updatesdk.service.appmgr.bean.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public class CheckConversationHandler extends IMBaseHandler {
    public static int e;
    public long d;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.READ, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (useHandlerExecutor(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    public CheckConversationHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.GET_CONVERSATIONS_CHECKINFO.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.get_conversations_checkinfo_body != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        this.d = System.currentTimeMillis() - this.d;
        if (z3(requestItem) && requestItem.p3()) {
            List list = requestItem.e.body.get_conversations_checkinfo_body.conversation_checkinfo_list;
            if (list == null || list.isEmpty()) {
                e = 3;
            }
            int iIntValue = requestItem.d.inbox_type.intValue();
            if (getCommonUtil().l3()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Map<String, Integer> allConversationIdMap = getIMConversationDaoDelegate().getAllConversationIdMap();
                if (allConversationIdMap.isEmpty()) {
                    F3(iIntValue, 0, jCurrentTimeMillis, list);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                StringBuffer stringBuffer = new StringBuffer();
                int i = 0;
                for (ConversationCheckInfo conversationCheckInfo : list) {
                    if (conversationCheckInfo != null && !TextUtils.isEmpty(conversationCheckInfo.conversation_id)) {
                        Iterator<Map.Entry<String, Integer>> it = allConversationIdMap.entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Map.Entry<String, Integer> next = it.next();
                                if (conversationCheckInfo.conversation_id.equals(next.getKey())) {
                                    if (next.getValue().intValue() == 1) {
                                        stringBuffer.append(next.getKey());
                                        i++;
                                    }
                                }
                            } else {
                                arrayList.add(conversationCheckInfo);
                                break;
                            }
                        }
                    }
                }
                getIMPerfMonitor().n3(i, stringBuffer.toString());
                F3(iIntValue, allConversationIdMap.size(), jCurrentTimeMillis, arrayList);
                return;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            List<String> allConversationId = getIMConversationDaoDelegate().getAllConversationId();
            if (allConversationId.isEmpty()) {
                F3(iIntValue, 0, jCurrentTimeMillis2, list);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (ConversationCheckInfo conversationCheckInfo2 : list) {
                if (conversationCheckInfo2 != null && !TextUtils.isEmpty(conversationCheckInfo2.conversation_id)) {
                    Iterator<String> it2 = allConversationId.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (conversationCheckInfo2.conversation_id.equals(it2.next())) {
                                break;
                            }
                        } else {
                            arrayList2.add(conversationCheckInfo2);
                            break;
                        }
                    }
                }
            }
            F3(iIntValue, allConversationId.size(), jCurrentTimeMillis2, arrayList2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.bytedance.im.core.repair.handler.PullConversationInfoHandler] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F3(int r24, int r25, long r26, java.util.List r28) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.repair.handler.CheckConversationHandler.F3(int, int, long, java.util.List):void");
    }
}
