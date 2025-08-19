package com.bytedance.im.core.mi;

import X.InterfaceC1731890v3o;
import X.InterfaceC1837680xoR;
import X.InterfaceC20451214tX;
import X.InterfaceC559720LqZ;
import X.InterfaceC561960LuB;
import X.InterfaceC580710MjK;
import X.InterfaceC580720MjL;
import com.bytedance.im.core.client.mi.IIMSdkModelService;
import com.bytedance.im.core.client.mi.StrangerQueryType;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.ext.SimpleMessageModel;
import com.bytedance.im.core.internal.db.splitdb.repair.DBRepairModelDelegate;
import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.model.ConversationAuditModel;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.ConversationModel;
import com.bytedance.im.core.model.ConversationModelMultiInstanceExt;
import com.bytedance.im.core.model.CopyShareMergeOperatorModel;
import com.bytedance.im.core.model.FTSSearchModel;
import com.bytedance.im.core.model.IConversationListModel;
import com.bytedance.im.core.model.IConversationModel;
import com.bytedance.im.core.model.IConversationModelMultiInstanceExt;
import com.bytedance.im.core.model.IExtendMessageModel;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.IStrangerListModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageBrowserModel;
import com.bytedance.im.core.model.ShareMergeOperatorModel;
import com.bytedance.im.core.stranger.ExtendMessageModel;
import com.bytedance.im.core.stranger.StrangerListModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS1S1201200_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMSdkModelServiceImpl implements IIMSdkModelService {
    public final IMSdkContext LIZ;

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final InterfaceC561960LuB getConversationAuditModel() {
        return new ConversationAuditModel(this.LIZ);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final InterfaceC580710MjK getCopyShareMergeOperatorModel() {
        return new CopyShareMergeOperatorModel(this.LIZ);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final InterfaceC559720LqZ getFTSSearchModel() {
        return new FTSSearchModel(this.LIZ);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final InterfaceC580720MjL getShareMergeOperatorModel() {
        return new ShareMergeOperatorModel(this.LIZ);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final IConversationListModel getConversationListModel() {
        return (ConversationListModel) this.LIZ.LJIILJJIL(ConversationListModel.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final IConversationModelMultiInstanceExt getConversationModelMultiInstanceExt() {
        return (ConversationModelMultiInstanceExt) this.LIZ.LJIILJJIL(ConversationModelMultiInstanceExt.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final InterfaceC20451214tX getDBRepairModelDelegate() {
        return (DBRepairModelDelegate) this.LIZ.LJIILJJIL(DBRepairModelDelegate.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final IConversationModel createConversationModel(String str) {
        return new ConversationModel(str, this.LIZ);
    }

    public IMSdkModelServiceImpl(IMSdkContext mImContext) {
        Intrinsics.checkNotNullParameter(mImContext, "mImContext");
        this.LIZ = mImContext;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final IStrangerListModel createStrangerListModel(int i, StrangerQueryType strangerQueryType) {
        Intrinsics.checkNotNullParameter(strangerQueryType, "strangerQueryType");
        return new StrangerListModel(i, this.LIZ, strangerQueryType);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final void registerMessageObserver(String str, IMessageObserver iMessageObserver) {
        this.LIZ.LJIJI().T1(str, iMessageObserver);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final void unregisterMessageObserver(String str, IMessageObserver iMessageObserver) {
        this.LIZ.LJIJI().E0(str, iMessageObserver);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final InterfaceC1837680xoR createSimpleMessageModel(String conversationId, Long l) {
        long jLongValue = l.longValue();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return new SimpleMessageModel(conversationId, jLongValue, this.LIZ);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final IExtendMessageModel createExtendMessageModel(String str, boolean z, boolean z2) {
        return new ExtendMessageModel(str, z, z2, this.LIZ);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final InterfaceC1731890v3o createSDKMessageBrowserModel(String conversationId, int[] iArr, int i) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return new MessageBrowserModel(this.LIZ, conversationId, iArr, i);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final IExtendMessageModel createExtendMessageModel(String str, boolean z, boolean z2, boolean z3) {
        return new ExtendMessageModel(str, z, z2, this.LIZ, z3);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final List<Message> queryOlderMessageList(String str, long j, long j2, int i, int[] iArr) {
        return (List) this.LIZ.LJ().LJ("queryOlderMessageList", DbType.MSG, DbExePriority.NORMAL, CollectionsKt__CollectionsKt.emptyList(), new IMSdkModelServiceImpl$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new ALambdaS1S1201200_41(this, str, j, j2, i, iArr, 0)));
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final List<Message> queryOlderMessageListForClean(String str, long j, long j2, int i, int[] iArr) {
        return (List) this.LIZ.LJ().LJ("queryOlderMessageListForClean", DbType.MSG, DbExePriority.NORMAL, CollectionsKt__CollectionsKt.emptyList(), new IMSdkModelServiceImpl$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new ALambdaS1S1201200_41(this, str, j, j2, i, iArr, 1)));
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkModelService
    public final List<Message> queryNewerMessageList(final String str, final long j, final long j2, final int i, final int[] iArr, final boolean z) {
        return (List) this.LIZ.LJ().LJ("queryNewerMessageList", DbType.MSG, DbExePriority.NORMAL, CollectionsKt__CollectionsKt.emptyList(), new IMSdkModelServiceImpl$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new Function0<List<? extends Message>>() { // from class: com.bytedance.im.core.mi.IMSdkModelServiceImpl$queryNewerMessageList$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends Message> invoke() {
                IMLogInternal iMLogInternal = this.this$0.LIZ.getIMLogInternal();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("queryNewerMessageList ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                iMLogInternal.i(StringBuilderCache.release(sb));
                return this.this$0.LIZ.LJIIIZ().LIZLLL().queryNewerMessageList(str, j, j2, i, iArr, z);
            }
        }));
    }
}
