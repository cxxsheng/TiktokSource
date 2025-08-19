package com.bytedance.im.core.utils.recycle;

import X.C1481705kK;
import X.InterfaceC1481305kG;
import X.InterfaceC20414814nf;
import android.util.Pair;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkEnableAutoVacuumExp;
import com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper;
import com.bytedance.im.core.internal.db.splitdb.IMDBManager;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.VacuumUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMDiskCleanOrRestore extends MultiInstanceBaseObject implements InterfaceC1481305kG {
    public final void i3() {
        final String str = "chat_clean";
        executeDB(new DbTaskParams("tryVacuumIfNeeded", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, new ITaskRunnable() { // from class: com.bytedance.im.core.utils.recycle.IMDiskCleanOrRestore$tryVacuumIfNeeded$taskRunnable$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                boolean zF0;
                boolean z;
                if (this.a.getIMDBManager().o3()) {
                    IMDBManager iMDBManager = this.a.getIMDBManager();
                    String from = str;
                    iMDBManager.getClass();
                    Intrinsics.checkNotNullParameter(from, "from");
                    ImSdkEnableAutoVacuumExp imSdkEnableAutoVacuumExp = ImSdkEnableAutoVacuumExp.LIZ;
                    IMSdkContext iMSdkContext = iMDBManager.imSdkContext;
                    imSdkEnableAutoVacuumExp.getClass();
                    zF0 = true;
                    if (!ImSdkEnableAutoVacuumExp.LIZ(iMSdkContext)) {
                        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(iMDBManager.c, iMDBManager.d);
                        listMutableListOf.addAll(iMDBManager.k3());
                        Iterator<T> it = listMutableListOf.iterator();
                        loop0: while (true) {
                            z = true;
                            while (it.hasNext()) {
                                ISQLiteDatabase iSQLiteDatabaseLLJLLL = ((BaseIMDBHelper) it.next()).LLJLLL(true);
                                VacuumUtils vacuumUtils = VacuumUtils.LIZ;
                                IMSdkContext iMSdkContext2 = iMDBManager.imSdkContext;
                                vacuumUtils.getClass();
                                if (!VacuumUtils.LIZ(iMSdkContext2, iSQLiteDatabaseLLJLLL, from) || !z) {
                                    z = false;
                                }
                            }
                        }
                        zF0 = z;
                    }
                } else {
                    zF0 = this.a.getIMDBHelper().F0(str);
                }
                return Boolean.valueOf(zF0);
            }
        }));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMDiskCleanOrRestore(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void g3(final IRequestListener iRequestListener, final List convIdList, boolean z) {
        Intrinsics.checkNotNullParameter(convIdList, "convIdList");
        if (z) {
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.utils.recycle.IMDiskCleanOrRestore$deleteConversationForCleanPage$taskRunnable$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return this.a.getIMAttachmentDaoDelegate().LJJIL(convIdList);
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: com.bytedance.im.core.utils.recycle.IMDiskCleanOrRestore$deleteConversationForCleanPage$taskCallback$1
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    iRequestListener.onSuccess(obj);
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("deleteConversationAttachments", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
            return;
        }
        getIMHandlerCenter().batchDeleteConversation(convIdList, iRequestListener);
    }

    public final void h3(final int[] types, final long j, final C1481705kK observer) {
        final int i = 30;
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(observer, "observer");
        executeDB(new DbTaskParams("getConversationListForCleanPage", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.utils.recycle.IMDiskCleanOrRestore$getConversationListForCleanPage$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                boolean z;
                long sortOrder;
                Pair<List<Conversation>, Boolean> pairLJIJ = this.a.getIMConversationDaoDelegate().LJIJ(types, j, i);
                List list = (List) pairLJIJ.first;
                if (list != null && list.size() >= i) {
                    z = true;
                    Intrinsics.checkNotNull(list);
                    sortOrder = ((Conversation) list.get(list.size() - 1)).getSortOrder();
                } else {
                    z = false;
                    sortOrder = 0;
                }
                InterfaceC20414814nf interfaceC20414814nf = observer;
                Object second = pairLJIJ.second;
                Intrinsics.checkNotNullExpressionValue(second, "second");
                ((Boolean) second).booleanValue();
                interfaceC20414814nf.LIZ(list, z, sortOrder);
                return Unit.INSTANCE;
            }
        }));
    }
}
