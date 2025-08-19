package com.bytedance.im.core.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkDeleteConversationOptAB;
import com.bytedance.im.core.exp.ImSupportThreadSettings;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS217S1100000_41;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes37.dex */
public final class DeleteConversationUtil extends MultiInstanceBaseObject {
    public final Lazy a;
    public final Lazy b;
    public final Runnable c;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    public static abstract class PendingDeleteManager extends MultiInstanceBaseObject {
        public final CopyOnWriteArraySet<String> a;

        public abstract String i3();

        public abstract List<String> j3();

        public abstract void l3(List<String> list);

        public final void k3() {
            l3(CollectionsKt___CollectionsKt.toList(this.a));
        }

        public final void clear() {
            this.a.clear();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i3());
            sb.append(" clear");
            logi(StringBuilderCache.release(sb));
        }

        public final void init() {
            this.a.addAll(j3());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i3());
            sb.append(" init ");
            sb.append(this.a);
            logi(StringBuilderCache.release(sb));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PendingDeleteManager(IMSdkContext imSdkContext) {
            super(imSdkContext);
            Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
            this.a = new CopyOnWriteArraySet<>();
        }

        public final void g3(String str) {
            if (str != null && str.length() != 0) {
                this.a.add(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i3());
                sb.append(" add pendingDelete=");
                sb.append(str);
                logi(StringBuilderCache.release(sb));
            }
        }

        public final void h3(List<String> pendingDeleteList) {
            Intrinsics.checkNotNullParameter(pendingDeleteList, "pendingDeleteList");
            if (pendingDeleteList.isEmpty()) {
                return;
            }
            this.a.addAll(pendingDeleteList);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i3());
            sb.append(" addAll pendingDeleteList=");
            sb.append(pendingDeleteList);
            logi(StringBuilderCache.release(sb));
        }

        public final void remove(String str) {
            if (str == null) {
                return;
            }
            this.a.remove(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i3());
            sb.append(" remove pendingDelete=");
            sb.append(str);
            logi(StringBuilderCache.release(sb));
        }
    }

    public final PendingDeleteConvMsgManager l3() {
        return (PendingDeleteConvMsgManager) this.a.getValue();
    }

    public final PendingDeleteThreadManager m3() {
        return (PendingDeleteThreadManager) this.b.getValue();
    }

    public static final class PendingDeleteConvMsgManager extends PendingDeleteManager {
        @Override // com.bytedance.im.core.utils.DeleteConversationUtil.PendingDeleteManager
        public final String i3() {
            return "PendingDeleteConvMsgManager";
        }

        @Override // com.bytedance.im.core.utils.DeleteConversationUtil.PendingDeleteManager
        public final List<String> j3() {
            String str = (String) getSPUtils().P3(getSPUtils().g4(1, "pending_delete_conv_msg_list"), "");
            if (str != null && str.length() != 0) {
                return StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PendingDeleteConvMsgManager(IMSdkContext imSdkContext) {
            super(imSdkContext);
            Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        }

        @Override // com.bytedance.im.core.utils.DeleteConversationUtil.PendingDeleteManager
        public final void l3(List<String> pendingDeleteList) {
            Intrinsics.checkNotNullParameter(pendingDeleteList, "pendingDeleteList");
            getSPUtils().W4(CollectionsKt___CollectionsKt.joinToString$default(pendingDeleteList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), getSPUtils().g4(1, "pending_delete_conv_msg_list"));
        }
    }

    public static final class PendingDeleteThreadManager extends PendingDeleteManager {
        @Override // com.bytedance.im.core.utils.DeleteConversationUtil.PendingDeleteManager
        public final String i3() {
            return "PendingDeleteThreadManager";
        }

        @Override // com.bytedance.im.core.utils.DeleteConversationUtil.PendingDeleteManager
        public final List<String> j3() {
            String str = (String) getSPUtils().P3(getSPUtils().g4(1, "pending_delete_thread_list"), "");
            if (str != null && str.length() != 0) {
                return StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PendingDeleteThreadManager(IMSdkContext imSdkContext) {
            super(imSdkContext);
            Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        }

        @Override // com.bytedance.im.core.utils.DeleteConversationUtil.PendingDeleteManager
        public final void l3(List<String> pendingDeleteList) {
            Intrinsics.checkNotNullParameter(pendingDeleteList, "pendingDeleteList");
            getSPUtils().W4(CollectionsKt___CollectionsKt.joinToString$default(pendingDeleteList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), getSPUtils().g4(1, "pending_delete_thread_list"));
        }
    }

    public final void n3() {
        if (!(!l3().a.isEmpty()) && !(!m3().a.isEmpty())) {
            return;
        }
        executeDB(new DbTaskParams("handleRollback", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, new DeleteConversationUtil$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new ALambdaS872S0100000_41(this, 98))));
    }

    public final void q3() {
        if (!ImSdkDeleteConversationOptAB.LIZIZ(this.imSdkContext)) {
            return;
        }
        if (!(!l3().a.isEmpty()) && !(!m3().a.isEmpty())) {
            return;
        }
        r3();
    }

    public final void r3() {
        QmiHandler.removeCallbacks2(getExecutorFactory().a, this.c);
        TransmitHandler transmitHandler = getExecutorFactory().a;
        Runnable runnable = this.c;
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        transmitHandler.postDelayed(runnable, ImSdkDeleteConversationOptAB.LIZ(context).LIZ());
    }

    public final void o3() {
        for (String str : CollectionsKt___CollectionsKt.toList(l3().a)) {
            getIMMsgDaoDelegate().LJJJI(UserPublishActiveness.INVALID_VALUE, getSPUtils().B3(str), str);
        }
        PendingDeleteConvMsgManager pendingDeleteConvMsgManagerL3 = l3();
        pendingDeleteConvMsgManagerL3.clear();
        pendingDeleteConvMsgManagerL3.k3();
        i3(CollectionsKt___CollectionsKt.toList(m3().a));
        PendingDeleteThreadManager pendingDeleteThreadManagerM3 = m3();
        pendingDeleteThreadManagerM3.clear();
        pendingDeleteThreadManagerM3.k3();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteConversationUtil(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(imSdkContext, 99));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(imSdkContext, 100));
        this.c = new Runnable() { // from class: com.bytedance.im.core.utils.DeleteConversationUtil$handlePendingDeleteRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                String str = (String) CollectionsKt___CollectionsKt.firstOrNull(this.a.l3().a);
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    DeleteConversationUtil deleteConversationUtil = this.a;
                    deleteConversationUtil.getClass();
                    ALambdaS217S1100000_41 aLambdaS217S1100000_41 = new ALambdaS217S1100000_41(deleteConversationUtil, str, 8);
                    final DeleteConversationUtil$handlePendingDeleteConvMsg$taskCallback$1 deleteConversationUtil$handlePendingDeleteConvMsg$taskCallback$1 = new DeleteConversationUtil$handlePendingDeleteConvMsg$taskCallback$1(deleteConversationUtil);
                    Executor executorLLIIIZ = deleteConversationUtil.getExecutorFactory().LLIIIZ();
                    DbTaskParams dbTaskParams = new DbTaskParams("handlePendingDeleteConvMsg", DbType.MSG, DbAction.WRITE, DbExePriority.LOW, new DeleteConversationUtil$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(aLambdaS217S1100000_41));
                    dbTaskParams.LJFF = new ITaskCallback(deleteConversationUtil$handlePendingDeleteConvMsg$taskCallback$1) { // from class: com.bytedance.im.core.utils.DeleteConversationUtil$sam$com_bytedance_im_core_internal_task_ITaskCallback$0
                        public final /* synthetic */ Function1 a;

                        {
                            Intrinsics.checkNotNullParameter(deleteConversationUtil$handlePendingDeleteConvMsg$taskCallback$1, "function");
                            this.a = deleteConversationUtil$handlePendingDeleteConvMsg$taskCallback$1;
                        }

                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final /* synthetic */ void LLIIJI(Object obj) {
                            this.a.invoke(obj);
                        }
                    };
                    dbTaskParams.LJI = executorLLIIIZ;
                    deleteConversationUtil.executeDB(dbTaskParams);
                    return;
                }
                String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(this.a.m3().a);
                if (str2 != null && str2.length() != 0) {
                    DeleteConversationUtil deleteConversationUtil2 = this.a;
                    deleteConversationUtil2.getClass();
                    ALambdaS217S1100000_41 aLambdaS217S1100000_412 = new ALambdaS217S1100000_41(deleteConversationUtil2, str2, 9);
                    final DeleteConversationUtil$handlePendingDeleteThread$taskCallback$1 deleteConversationUtil$handlePendingDeleteThread$taskCallback$1 = new DeleteConversationUtil$handlePendingDeleteThread$taskCallback$1(deleteConversationUtil2);
                    Executor executorLLIIIZ2 = deleteConversationUtil2.getExecutorFactory().LLIIIZ();
                    DbTaskParams dbTaskParams2 = new DbTaskParams("handlePendingDeleteThread", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, new DeleteConversationUtil$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(aLambdaS217S1100000_412));
                    dbTaskParams2.LJFF = new ITaskCallback(deleteConversationUtil$handlePendingDeleteThread$taskCallback$1) { // from class: com.bytedance.im.core.utils.DeleteConversationUtil$sam$com_bytedance_im_core_internal_task_ITaskCallback$0
                        public final /* synthetic */ Function1 a;

                        {
                            Intrinsics.checkNotNullParameter(deleteConversationUtil$handlePendingDeleteThread$taskCallback$1, "function");
                            this.a = deleteConversationUtil$handlePendingDeleteThread$taskCallback$1;
                        }

                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final /* synthetic */ void LLIIJI(Object obj) {
                            this.a.invoke(obj);
                        }
                    };
                    dbTaskParams2.LJI = executorLLIIIZ2;
                    deleteConversationUtil2.executeDB(dbTaskParams2);
                }
            }
        };
    }

    public final boolean j3(List<String> list) {
        while (true) {
            boolean z = true;
            for (String str : list) {
                if (getIMConversationDaoDelegate().deleteConversation(str) || !getIMConversationDaoDelegate().hasLocalConversation(str)) {
                    if (z) {
                        break;
                    }
                    z = false;
                } else {
                    z = false;
                }
            }
            return z;
        }
    }

    public final boolean i3(List<String> list) {
        boolean zJ3;
        boolean zO3 = getIMDBManager().o3();
        try {
            ISQLiteDatabase iSQLiteDatabaseG3 = getTransactionDelegate().g3("DeleteConversationUtil.deleteThread");
            if (zO3) {
                zJ3 = ((Boolean) getSplitConvDBProxy().u3("DeleteConversationUtil.deleteThread", new ALambdaS566S0200000_41(this, (DeleteConversationUtil) list, (List<String>) 53))).booleanValue();
            } else {
                zJ3 = j3(list);
            }
            getTransactionDelegate().h3(iSQLiteDatabaseG3, "DeleteConversationUtil.deleteThread", zJ3);
            return zJ3;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.ut.DeleteConversationUtil", "deleteThreadInner", "java/lang/Throwable", ProfileManager.VERSION);
                loge("deleteThread", th);
                getTransactionDelegate().h3(null, "DeleteConversationUtil.deleteThread", false);
                return false;
            } catch (Throwable th2) {
                getTransactionDelegate().h3(null, "DeleteConversationUtil.deleteThread", false);
                throw th2;
            }
        }
    }

    public final void h3(Conversation conversation, final boolean z) {
        if (conversation != null && ImSupportThreadSettings.LIZ(this.imSdkContext) && conversation.isGroupChat()) {
            final List<String> listLJIIJ = getIMConversationDaoDelegate().LJIIJ(conversation.getConversationShortId());
            if (i3(listLJIIJ)) {
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.utils.DeleteConversationUtil$afterDeleteThread$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        List<String> list = listLJIIJ;
                        DeleteConversationUtil deleteConversationUtil = this;
                        boolean z2 = z;
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            Conversation conversation2 = deleteConversationUtil.getConversationListModel().getConversation((String) it.next());
                            if (conversation2 != null) {
                                deleteConversationUtil.getConversationListModel().r3(conversation2, z2);
                            }
                        }
                    }
                });
            }
        }
    }

    public final boolean k3(Conversation conversation, long j) {
        String conversationId = conversation.getConversationId();
        if (conversationId != null) {
            long lastMessageOrderIndex = conversation.getLastMessageOrderIndex();
            if (ImSdkDeleteConversationOptAB.LIZIZ(this.imSdkContext) && !conversation.isStranger()) {
                int iLJIL = getIMMsgDaoDelegate().LJIL(lastMessageOrderIndex, conversationId);
                IMSdkContext context = this.imSdkContext;
                Intrinsics.checkNotNullParameter(context, "context");
                if (iLJIL > ImSdkDeleteConversationOptAB.LIZ(context).LIZIZ()) {
                    String conversationId2 = conversation.getConversationId();
                    if (conversationId2 != null) {
                        long maxOrderIndex = getIMMsgDaoDelegate().getMaxOrderIndex(conversationId2, j);
                        getSPUtils().G4(maxOrderIndex, conversationId2);
                        Map<String, String> localExt = conversation.getLocalExt();
                        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                        localExt.put("a:local_visible_min_order_index", String.valueOf(maxOrderIndex));
                        conversation.setLocalExt(localExt);
                        if (conversation.isGroupChat()) {
                            List<String> listLJIIJ = getIMConversationDaoDelegate().LJIIJ(conversation.getConversationShortId());
                            PendingDeleteThreadManager pendingDeleteThreadManagerM3 = m3();
                            pendingDeleteThreadManagerM3.h3(listLJIIJ);
                            pendingDeleteThreadManagerM3.k3();
                        }
                        PendingDeleteConvMsgManager pendingDeleteConvMsgManagerL3 = l3();
                        pendingDeleteConvMsgManagerL3.g3(conversationId2);
                        pendingDeleteConvMsgManagerL3.k3();
                        return true;
                    }
                    return false;
                }
            }
            String conversationId3 = conversation.getConversationId();
            h3(conversation, true);
            return getIMMsgDaoDelegate().forceDeleteMsgByMinIndex(conversationId3, j);
        }
        return false;
    }

    public final boolean g3(Conversation conversation, long j, boolean z) {
        String conversationId;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            long lastMessageOrderIndex = conversation.getLastMessageOrderIndex();
            if (ImSdkDeleteConversationOptAB.LIZIZ(this.imSdkContext) && !conversation.isStranger()) {
                int iLJIL = getIMMsgDaoDelegate().LJIL(lastMessageOrderIndex, conversationId);
                IMSdkContext context = this.imSdkContext;
                Intrinsics.checkNotNullParameter(context, "context");
                if (iLJIL > ImSdkDeleteConversationOptAB.LIZ(context).LIZIZ()) {
                    String conversationId2 = conversation.getConversationId();
                    if (conversationId2 != null) {
                        getSPUtils().G4(getIMMsgDaoDelegate().getMaxOrderIndex(conversationId2, j), conversationId2);
                        if (conversation.isGroupChat()) {
                            List<String> listLJIIJ = getIMConversationDaoDelegate().LJIIJ(conversation.getConversationShortId());
                            PendingDeleteThreadManager pendingDeleteThreadManagerM3 = m3();
                            pendingDeleteThreadManagerM3.h3(listLJIIJ);
                            pendingDeleteThreadManagerM3.k3();
                        }
                        PendingDeleteConvMsgManager pendingDeleteConvMsgManagerL3 = l3();
                        pendingDeleteConvMsgManagerL3.g3(conversationId2);
                        pendingDeleteConvMsgManagerL3.k3();
                        return getIMConversationDaoDelegate().softDeleteConversation(conversationId2);
                    }
                    return false;
                }
            }
            String conversationId3 = conversation.getConversationId();
            h3(conversation, z);
            if (getIMConversationDaoDelegate().deleteConversation(conversationId3) || !getIMConversationDaoDelegate().hasLocalConversation(conversationId3)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p3(Conversation conversation, long j, boolean z) {
        String conversationId;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            long lastMessageOrderIndex = conversation.getLastMessageOrderIndex();
            if (ImSdkDeleteConversationOptAB.LIZIZ(this.imSdkContext) && !conversation.isStranger()) {
                int iLJIL = getIMMsgDaoDelegate().LJIL(lastMessageOrderIndex, conversationId);
                IMSdkContext context = this.imSdkContext;
                Intrinsics.checkNotNullParameter(context, "context");
                if (iLJIL > ImSdkDeleteConversationOptAB.LIZ(context).LIZIZ()) {
                    String conversationId2 = conversation.getConversationId();
                    long maxOrderIndex = getIMMsgDaoDelegate().getMaxOrderIndex(conversationId2, j);
                    getSPUtils().G4(maxOrderIndex, conversationId2);
                    Map<String, String> localExt = conversation.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                    localExt.put("a:local_visible_min_order_index", String.valueOf(maxOrderIndex));
                    conversation.setLocalExt(localExt);
                    if (conversation.isGroupChat()) {
                        List<String> listLJIIJ = getIMConversationDaoDelegate().LJIIJ(conversation.getConversationShortId());
                        PendingDeleteThreadManager pendingDeleteThreadManagerM3 = m3();
                        pendingDeleteThreadManagerM3.h3(listLJIIJ);
                        pendingDeleteThreadManagerM3.k3();
                    }
                    PendingDeleteConvMsgManager pendingDeleteConvMsgManagerL3 = l3();
                    pendingDeleteConvMsgManagerL3.g3(conversationId2);
                    pendingDeleteConvMsgManagerL3.k3();
                    return getIMConversationDaoDelegate().markSoftDeleteConversation(conversation);
                }
            }
            String conversationId3 = conversation.getConversationId();
            h3(conversation, z);
            return getIMConversationDaoDelegate().markDeleteConversation(conversationId3);
        }
        return false;
    }
}
