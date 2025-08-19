package com.bytedance.im.core.client.mi;

import X.InterfaceC1858240yLb;
import X.InterfaceC1858440yLv;
import X.InterfaceC1859910yOI;
import X.InterfaceC1861510yQs;
import X.InterfaceC1861690yRA;
import X.InterfaceC1865540yXN;
import X.InterfaceC20405414m9;
import X.InterfaceC20415414nl;
import X.InterfaceC20415714no;
import X.InterfaceC20415814np;
import X.InterfaceC20431914qQ;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.model.IConversionListModelHelper;
import com.bytedance.im.core.model.ILeakMsgRepairManager;
import com.bytedance.im.core.model.IRepairManager;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;

/* loaded from: classes37.dex */
public interface IIMManagerService {
    InterfaceC1859910yOI getCSBBoxManager(BusinessBoxType businessBoxType);

    IConversionListModelHelper getConversionListModelHelper();

    ISQLiteDatabase getDatabaseByDbType(DbType dbType);

    InterfaceC20415414nl getDbTaskManager();

    InterfaceC1861510yQs getFoldGroupBoxManager();

    InterfaceC20415714no getIMDBManager();

    InterfaceC1861690yRA getLabelManager();

    ILeakMsgRepairManager getLeakMsgRepairManager();

    InterfaceC1858440yLv getLiveConsultBoxManager();

    InterfaceC1858240yLb getLiveUserBoxManager();

    InterfaceC20431914qQ getRecentLinkRangeManager();

    IRepairManager getRepairManager();

    InterfaceC20415814np getSplitDBMigrateManager();

    InterfaceC1865540yXN getStrangerManager();

    InterfaceC20405414m9 getThreadConversationManager();
}
