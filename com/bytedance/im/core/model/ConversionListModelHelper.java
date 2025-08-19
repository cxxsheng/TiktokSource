package com.bytedance.im.core.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes37.dex */
public final class ConversionListModelHelper extends MultiInstanceBaseObject implements IConversionListModelHelper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversionListModelHelper(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.util.ArrayList] */
    @Override // com.bytedance.im.core.model.IConversionListModelHelper
    public final void deleteOldConversions(final long j, final int i) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new ArrayList();
        execute("ConversionListModelHelper_deleteOldConversions", new ITaskRunnable() { // from class: com.bytedance.im.core.model.ConversionListModelHelper.deleteOldConversions.1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                List<Conversation> allConversationSync = ((ConversationListModel) ConversionListModelHelper.this.imSdkContext.getIIMSdkModelService().LIZ.LJIILJJIL(ConversationListModel.class)).getAllConversationSync();
                Intrinsics.checkNotNullExpressionValue(allConversationSync, "getAllConversationSync(...)");
                int size = ((ArrayList) allConversationSync).size() - i;
                for (Conversation conversation : CollectionsKt___CollectionsKt.reversed(allConversationSync)) {
                    if (objectRef.element.size() >= size) {
                        break;
                    }
                    if (conversation.getUpdatedTime() <= j) {
                        objectRef.element.add(conversation);
                        objectRef2.element.add(conversation.getConversationId());
                    }
                }
                ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
                try {
                    try {
                        iSQLiteDatabaseStartTransaction = ConversionListModelHelper.this.getIMDBProxy().startTransaction("deleteOldConversations");
                        ConversionListModelHelper.this.getIMConversationDaoDelegate().delete(objectRef2.element);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.mo.ConversionListModelHelper$deleteOldConversions$1", "oru", "java/lang/Exception", ProfileManager.VERSION);
                        ConversionListModelHelper.this.logi("Exception when delete old conversation ");
                    }
                    ConversionListModelHelper.this.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "deleteOldConversations", true);
                    return objectRef.element;
                } catch (Throwable th) {
                    ConversionListModelHelper.this.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "deleteOldConversations", true);
                    throw th;
                }
            }
        }, new ITaskCallback() { // from class: com.bytedance.im.core.model.ConversionListModelHelper.deleteOldConversions.2
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                Iterator<Conversation> it = objectRef.element.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Conversation next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    this.getConversationListModel().r3(next, false);
                }
            }
        });
    }
}
