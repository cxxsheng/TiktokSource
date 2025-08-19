package com.bytedance.im.core.mi;

import X.C20406014mF;
import X.InterfaceC1858240yLb;
import X.InterfaceC1858440yLv;
import X.InterfaceC1859910yOI;
import X.InterfaceC1861510yQs;
import X.InterfaceC1861690yRA;
import X.InterfaceC1865540yXN;
import X.InterfaceC20405414m9;
import X.InterfaceC20415414nl;
import X.InterfaceC20415814np;
import X.InterfaceC20431914qQ;
import com.bytedance.im.core.client.mi.IIMManagerService;
import com.bytedance.im.core.customer_box.manager.BoxManagerFactory;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.fold.FoldGroupBoxManager;
import com.bytedance.im.core.internal.db.kv.KVDBProxy;
import com.bytedance.im.core.internal.db.splitdb.IMDBManager;
import com.bytedance.im.core.internal.db.splitdb.migrate.SplitDBMigrateManager;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.task.db.DbTaskManager;
import com.bytedance.im.core.label.LabelManager;
import com.bytedance.im.core.live.LiveConsultBoxManager;
import com.bytedance.im.core.live.LiveUserBoxManager;
import com.bytedance.im.core.model.ConversionListModelHelper;
import com.bytedance.im.core.model.IConversionListModelHelper;
import com.bytedance.im.core.model.ILeakMsgRepairManager;
import com.bytedance.im.core.model.IRepairManager;
import com.bytedance.im.core.model.LeakMsgRepairManager;
import com.bytedance.im.core.model.RecentLinkRangeManager;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.repair.RepairManager;
import com.bytedance.im.core.stranger.StrangerManager;
import com.bytedance.im.core.thread.ThreadConversationManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMManagerServiceImpl implements IIMManagerService {
    public final IMSdkContext LIZ;

    @Override // com.bytedance.im.core.client.mi.IIMManagerService
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final IMDBManager getIMDBManager() {
        return (IMDBManager) this.LIZ.LJIILJJIL(IMDBManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMManagerService
    public final IConversionListModelHelper getConversionListModelHelper() {
        return (ConversionListModelHelper) this.LIZ.LJIILJJIL(ConversionListModelHelper.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMManagerService
    public final InterfaceC20415414nl getDbTaskManager() {
        return (InterfaceC20415414nl) this.LIZ.LJIILJJIL(DbTaskManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMManagerService
    public final InterfaceC1861510yQs getFoldGroupBoxManager() {
        return (FoldGroupBoxManager) this.LIZ.LJIILJJIL(FoldGroupBoxManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMManagerService
    public final InterfaceC1861690yRA getLabelManager() {
        return (LabelManager) this.LIZ.LJIILJJIL(LabelManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMManagerService
    public final ILeakMsgRepairManager getLeakMsgRepairManager() {
        return (LeakMsgRepairManager) this.LIZ.LJIILJJIL(LeakMsgRepairManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMManagerService
    public final InterfaceC1858440yLv getLiveConsultBoxManager() {
        return (LiveConsultBoxManager) this.LIZ.LJIILJJIL(LiveConsultBoxManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMManagerService
    public final InterfaceC1858240yLb getLiveUserBoxManager() {
        return (LiveUserBoxManager) this.LIZ.LJIILJJIL(LiveUserBoxManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMManagerService
    public final InterfaceC20431914qQ getRecentLinkRangeManager() {
        return (RecentLinkRangeManager) this.LIZ.LJIILJJIL(RecentLinkRangeManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMManagerService
    public final IRepairManager getRepairManager() {
        IMSdkContext iMSdkContext = this.LIZ;
        iMSdkContext.getClass();
        return (RepairManager) iMSdkContext.LJIILJJIL(RepairManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMManagerService
    public final InterfaceC20415814np getSplitDBMigrateManager() {
        return (SplitDBMigrateManager) this.LIZ.LJIILJJIL(SplitDBMigrateManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMManagerService
    public final InterfaceC1865540yXN getStrangerManager() {
        return (StrangerManager) this.LIZ.LJIILJJIL(StrangerManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMManagerService
    public final InterfaceC20405414m9 getThreadConversationManager() {
        return (InterfaceC20405414m9) this.LIZ.LJIILJJIL(ThreadConversationManager.class);
    }

    public IMManagerServiceImpl(IMSdkContext mImContext) {
        Intrinsics.checkNotNullParameter(mImContext, "mImContext");
        this.LIZ = mImContext;
    }

    @Override // com.bytedance.im.core.client.mi.IIMManagerService
    public final InterfaceC1859910yOI getCSBBoxManager(BusinessBoxType boxType) {
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        return ((BoxManagerFactory) this.LIZ.LJIILJJIL(BoxManagerFactory.class)).g3(boxType);
    }

    @Override // com.bytedance.im.core.client.mi.IIMManagerService
    public final ISQLiteDatabase getDatabaseByDbType(DbType dbType) {
        Intrinsics.checkNotNullParameter(dbType, "dbType");
        int i = C20406014mF.LIZ[dbType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return this.LIZ.getIMDBHelper().getDatabase();
        }
        return ((KVDBProxy) this.LIZ.LJIILJJIL(KVDBProxy.class)).getDatabase();
    }
}
