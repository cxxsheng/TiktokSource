package com.bytedance.im.core.mi;

import X.InterfaceC20369714gO;
import X.InterfaceC20373914h4;
import X.InterfaceC20374414h9;
import X.InterfaceC20381214iF;
import X.InterfaceC20383114iY;
import X.InterfaceC20383414ib;
import X.InterfaceC20384814ip;
import X.InterfaceC20389114jW;
import X.InterfaceC20391414jt;
import X.InterfaceC20393114kA;
import X.InterfaceC20399814lF;
import X.InterfaceC20408614mf;
import X.InterfaceC20410714n0;
import X.InterfaceC20411514n8;
import X.InterfaceC20412514nI;
import X.InterfaceC20415414nl;
import X.InterfaceC20428814pv;
import X.InterfaceC580950Mji;
import X.InterfaceC582150Mle;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.db.kv.KVDBTaskRunner;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchGroupDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchMsgBizDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMAttachmentDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMAttachmentDaoSplitDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationCoreDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationCoreDaoSplitDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationDaoSplitDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationKvDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationMemberDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationMemberDaoSplitDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationMemberReadDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationMemberReadDaoSplitDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationSettingDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationSettingDaoSplitDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationSubInfoDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationUnreadCountDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMCopyShareMergeListDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMCopyShareMergeListDaoSplitDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMMentionDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMMentionDaoSplitDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMMsgDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMMsgDaoSplitDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMMsgKvDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMMsgPropertyDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMMsgPropertyDaoSplitDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMShareMergeListDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMShareMergeListDaoSplitDelegate;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMSdkDaoService implements InterfaceC20399814lF {
    public final IMSdkContext LIZ;

    @Override // X.InterfaceC20399814lF
    public final InterfaceC20412514nI LJ() {
        return (InterfaceC20412514nI) this.LIZ.LJIILJJIL(IMConversationUnreadCountDaoDelegate.class);
    }

    @Override // X.InterfaceC20399814lF
    public final InterfaceC20410714n0 LJFF() {
        return (InterfaceC20410714n0) this.LIZ.LJIILJJIL(FTSSearchGroupDaoDelegate.class);
    }

    @Override // X.InterfaceC20399814lF
    public final InterfaceC20411514n8 LJI() {
        return (InterfaceC20411514n8) this.LIZ.LJIILJJIL(FTSSearchMsgBizDaoDelegate.class);
    }

    @Override // X.InterfaceC20399814lF
    public final InterfaceC20381214iF LJIIL() {
        return (InterfaceC20381214iF) this.LIZ.LJIILJJIL(IMMsgKvDaoDelegate.class);
    }

    @Override // X.InterfaceC20399814lF
    public final InterfaceC20374414h9 LJIILJJIL() {
        return (InterfaceC20374414h9) this.LIZ.LJIILJJIL(IMConversationSubInfoDaoDelegate.class);
    }

    @Override // X.InterfaceC20399814lF
    public final IMConversationDaoReadDelegate LJIILL() {
        return (IMConversationDaoReadDelegate) this.LIZ.LJIILJJIL(IMConversationDaoReadDelegate.class);
    }

    @Override // X.InterfaceC20399814lF
    public final InterfaceC20369714gO LJIILLIIL() {
        return (InterfaceC20369714gO) this.LIZ.LJIILJJIL(IMConversationKvDaoDelegate.class);
    }

    public final boolean LJIJJ() {
        return this.LIZ.getIIMManagerService().getIMDBManager().o3();
    }

    @Override // X.InterfaceC20399814lF
    public final InterfaceC580950Mji LIZ() {
        if (LJIJJ()) {
            return (InterfaceC580950Mji) this.LIZ.LJIILJJIL(IMCopyShareMergeListDaoSplitDelegate.class);
        }
        return (InterfaceC580950Mji) this.LIZ.LJIILJJIL(IMCopyShareMergeListDaoDelegate.class);
    }

    @Override // X.InterfaceC20399814lF
    public final InterfaceC20389114jW LIZJ() {
        if (LJIJJ()) {
            return (InterfaceC20389114jW) this.LIZ.LJIILJJIL(IMConversationMemberReadDaoSplitDelegate.class);
        }
        return (InterfaceC20389114jW) this.LIZ.LJIILJJIL(IMConversationMemberReadDaoDelegate.class);
    }

    @Override // X.InterfaceC20399814lF
    public final InterfaceC20383114iY LIZLLL() {
        if (LJIJJ()) {
            return (InterfaceC20383114iY) this.LIZ.LJIILJJIL(IMMsgDaoSplitDelegate.class);
        }
        return (InterfaceC20383114iY) this.LIZ.LJIILJJIL(IMMsgDaoDelegate.class);
    }

    @Override // X.InterfaceC20399814lF
    public final InterfaceC20383414ib LJII() {
        if (LJIJJ()) {
            return (InterfaceC20383414ib) this.LIZ.LJIILJJIL(IMConversationMemberDaoSplitDelegate.class);
        }
        return (InterfaceC20383414ib) this.LIZ.LJIILJJIL(IMConversationMemberDaoDelegate.class);
    }

    @Override // X.InterfaceC20399814lF
    public final InterfaceC20393114kA LJIIIIZZ() {
        if (LJIJJ()) {
            return (InterfaceC20393114kA) this.LIZ.LJIILJJIL(IMConversationCoreDaoSplitDelegate.class);
        }
        return (InterfaceC20393114kA) this.LIZ.LJIILJJIL(IMConversationCoreDaoDelegate.class);
    }

    @Override // X.InterfaceC20399814lF
    public final InterfaceC20384814ip LJIIIZ() {
        if (LJIJJ()) {
            return (InterfaceC20384814ip) this.LIZ.LJIILJJIL(IMMentionDaoSplitDelegate.class);
        }
        return (InterfaceC20384814ip) this.LIZ.LJIILJJIL(IMMentionDaoDelegate.class);
    }

    @Override // X.InterfaceC20399814lF
    public final InterfaceC20373914h4 LJIIJ() {
        if (LJIJJ()) {
            return (InterfaceC20373914h4) this.LIZ.LJIILJJIL(IMConversationSettingDaoSplitDelegate.class);
        }
        return (InterfaceC20373914h4) this.LIZ.LJIILJJIL(IMConversationSettingDaoDelegate.class);
    }

    @Override // X.InterfaceC20399814lF
    public final InterfaceC582150Mle LJIILIIL() {
        if (LJIJJ()) {
            return (InterfaceC582150Mle) this.LIZ.LJIILJJIL(IMShareMergeListDaoSplitDelegate.class);
        }
        return (InterfaceC582150Mle) this.LIZ.LJIILJJIL(IMShareMergeListDaoDelegate.class);
    }

    @Override // X.InterfaceC20399814lF
    public final InterfaceC20428814pv LJIIZILJ() {
        if (LJIJJ()) {
            return (InterfaceC20428814pv) this.LIZ.LJIILJJIL(IMMsgPropertyDaoSplitDelegate.class);
        }
        return (InterfaceC20428814pv) this.LIZ.LJIILJJIL(IMMsgPropertyDaoDelegate.class);
    }

    @Override // X.InterfaceC20399814lF
    public final InterfaceC20391414jt LJIJ() {
        if (LJIJJ()) {
            return (InterfaceC20391414jt) this.LIZ.LJIILJJIL(IMConversationDaoSplitDelegate.class);
        }
        return (InterfaceC20391414jt) this.LIZ.LJIILJJIL(IMConversationDaoDelegate.class);
    }

    @Override // X.InterfaceC20399814lF
    public final InterfaceC20408614mf LJIJI() {
        if (LJIJJ()) {
            return (InterfaceC20408614mf) this.LIZ.LJIILJJIL(IMAttachmentDaoSplitDelegate.class);
        }
        return (InterfaceC20408614mf) this.LIZ.LJIILJJIL(IMAttachmentDaoDelegate.class);
    }

    public IMSdkDaoService(IMSdkContext imSdkContext) {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.LIZ = imSdkContext;
    }

    @Override // X.InterfaceC20399814lF
    public final Object LJIIJJI(String name, DbExePriority priority, ITaskRunnable task) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(task, "task");
        KVDBTaskRunner kVDBTaskRunner = KVDBTaskRunner.LIZ;
        IMSdkContext context = this.LIZ;
        kVDBTaskRunner.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("kv_query_");
        sb.append(name);
        DbTaskParams dbTaskParams = new DbTaskParams(StringBuilderCache.release(sb), DbType.SPLIT_KV, DbAction.READ, priority, task);
        dbTaskParams.LJII = true;
        InterfaceC20415414nl interfaceC20415414nlLJ = context.LJ();
        Intrinsics.checkNotNull(dbTaskParams);
        return interfaceC20415414nlLJ.LJFF(dbTaskParams).LJLJLLL();
    }

    @Override // X.InterfaceC20399814lF
    public final <T> void LIZIZ(String name, DbExePriority priority, ITaskRunnable<T> task, ITaskCallback<T> iTaskCallback) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(task, "task");
        KVDBTaskRunner kVDBTaskRunner = KVDBTaskRunner.LIZ;
        IMSdkContext context = this.LIZ;
        kVDBTaskRunner.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("kv_write_");
        sb.append(name);
        DbTaskParams dbTaskParams = new DbTaskParams(StringBuilderCache.release(sb), DbType.SPLIT_KV, DbAction.WRITE, priority, task);
        dbTaskParams.LJFF = iTaskCallback;
        if (context.LIZJ()) {
            InterfaceC20415414nl interfaceC20415414nlLJ = context.LJ();
            Intrinsics.checkNotNull(dbTaskParams);
            interfaceC20415414nlLJ.LIZLLL(dbTaskParams);
        } else {
            InterfaceC20415414nl interfaceC20415414nlLJ2 = context.LJ();
            Intrinsics.checkNotNull(dbTaskParams);
            interfaceC20415414nlLJ2.LJFF(dbTaskParams).LJLJLLL();
        }
    }
}
