package com.bytedance.im.core.internal.utils;

import X.C20442514s8;
import X.InterfaceC20413314nQ;
import com.bytedance.im.core.customer_box.manager.BoxManagerFactory;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.stranger.StrangerManager;
import com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BoxPreloadHelper extends MultiInstanceBaseObject {
    public final AtomicBoolean a;

    public final void g3() {
        InterfaceC20413314nQ cSBBoxBridge;
        if (this.a.getAndSet(true)) {
            return;
        }
        getFoldGroupBoxManager().h3();
        final StrangerManager strangerManager = getStrangerManager();
        strangerManager.logi("getAllNormalConversationFromDB");
        if (!strangerManager.getIMClient().getOptions().enableStranger) {
            strangerManager.logi("getAllNormalConversationFromDB_ignore full db scan, is it PIGEON");
        } else {
            List<Conversation> list = (List) strangerManager.executeReadBlock("getStrangerBoxNormalConversations", DbType.CONV, DbExePriority.NORMAL, new ArrayList(0), new ITaskRunnable() { // from class: X.14k4
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return strangerManager.getIMConversationDaoDelegate().getStrangerBoxNormalConversations(0, 0L);
                }
            });
            if (!list.isEmpty()) {
                for (Conversation conversation : list) {
                    if ("0".equals(conversation.getConversationId())) {
                        strangerManager.logw("updateLoadedListToConversationBoxMemory dirty conversation");
                        IMMonitor.LJ(strangerManager.imSdkContext, "im_dirty_sync", conversation.getConversationId());
                    } else {
                        conversation.setInStrangerBox(true);
                        strangerManager.Jh(conversation);
                    }
                }
            }
        }
        logi("preload ConversationBox FoldGroupBox StrangerBox finish");
        BoxManagerFactory boxManagerFactory = getBoxManagerFactory();
        if (boxManagerFactory.getBridge().getCSBBoxBridge() != null && IMCSBBoxExp.isEnable() && (cSBBoxBridge = boxManagerFactory.getBridge().getCSBBoxBridge()) != null) {
            boxManagerFactory.g3(((C20442514s8) cSBBoxBridge).LIZJ()[0]).u2();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxPreloadHelper(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new AtomicBoolean(false);
    }
}
