package com.bytedance.im.core.live;

import X.InterfaceC1858170yLU;
import android.text.TextUtils;
import com.bytedance.im.core.client.UnreadCountCalculator;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS217S1100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BoxManager extends MultiInstanceBaseObject implements InterfaceC1858170yLU {
    public volatile UnreadCountCalculator a;

    public final boolean h3() {
        return getIMClient().getOptions().enableLiveConsult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public static long j3(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        long jLongValue = 0;
        for (Map.Entry entry : map.entrySet()) {
            if (((Number) entry.getValue()).longValue() > 0) {
                jLongValue += ((Number) entry.getValue()).longValue();
            }
        }
        return jLongValue;
    }

    @Override // X.InterfaceC1858170yLU
    public final long LL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (h3() && !TextUtils.isEmpty(uid)) {
            Object objExecuteReadBlock = executeReadBlock("getConsultUnreadFromDBSync", DbType.CONV, DbExePriority.NORMAL, 0L, new BoxManager$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new ALambdaS217S1100000_41(this, uid, 6)));
            Intrinsics.checkNotNullExpressionValue(objExecuteReadBlock, "executeReadBlock(...)");
            return ((Number) objExecuteReadBlock).longValue();
        }
        loge("getConversationFromDB, disable exp or uid is empty");
        return 0L;
    }

    @Override // X.InterfaceC1858170yLU
    public final Conversation LLII(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (h3() && !TextUtils.isEmpty(uid)) {
            return (Conversation) executeReadBlock("getConsultConversationFromDBSync", DbType.CONV, DbExePriority.NORMAL, null, new BoxManager$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new ALambdaS217S1100000_41(this, uid, 5)));
        }
        loge("getConversationFromDB, disable exp or uid is empty");
        return null;
    }

    public Conversation i3(Map<String, ? extends Conversation> map) {
        boolean z;
        logi("getLatestConversation");
        if (map != null && !map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        Conversation conversation = null;
        if (!z) {
            Iterator it = new ArrayList(map.values()).iterator();
            long createdAt = 0;
            while (it.hasNext()) {
                Conversation conversation2 = (Conversation) it.next();
                if (conversation2.getLastMessage() != null && createdAt < conversation2.getLastMessage().getCreatedAt()) {
                    createdAt = conversation2.getLastMessage().getCreatedAt();
                    conversation = conversation2;
                }
            }
        }
        return conversation;
    }

    public final void g3(Conversation conversation, ConcurrentHashMap<String, Long> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (conversation == null) {
            return;
        }
        startTrace(ImsdkModuleTag.UNREAD, "BoxManager_calculateConsultUnreadCount");
        if (this.a == null) {
            this.a = getUnReadCountHelper().d;
        }
        long jH3 = getUnReadCountHelper().h3(conversation, this.a, false, "calculateUnreadCount");
        if (jH3 > 0) {
            map.put(conversation.getConversationId(), Long.valueOf(jH3));
        } else {
            map.remove(conversation.getConversationId());
        }
    }
}
