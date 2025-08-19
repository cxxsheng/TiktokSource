package com.bytedance.im.core.client.mi;

import X.InterfaceC1715070ucg;
import X.InterfaceC20422914oy;
import X.InterfaceC20439214rb;
import X.InterfaceC20440414rn;
import X.InterfaceC20441214rv;
import X.InterfaceC20452414tj;
import X.InterfaceC375220Egf;
import com.bytedance.im.core.internal.db.base.IIMDbHelperMultiInstanceExt;
import com.bytedance.im.core.internal.task.ITaskManager;
import com.bytedance.im.core.internal.utils.ICommonUtil;
import com.bytedance.im.core.internal.utils.IMessageUtils;
import com.bytedance.im.core.internal.utils.IObserverUtils;
import com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility;
import com.bytedance.im.core.model.IConvReadInfoHelper;
import com.bytedance.im.core.model.ILeakMsgRepairedRangeStore;
import com.bytedance.im.core.report.IIMPerfMonitor;
import com.bytedance.im.core.utils.DelayTask;
import java.util.concurrent.Executor;

/* loaded from: classes37.dex */
public interface IIMUtilService {
    ICommonUtil getCommonUtil();

    IConvReadInfoHelper getConvReadInfoHelper();

    Executor getExecutor(DelayTask delayTask);

    InterfaceC20452414tj getExecutorFactory();

    InterfaceC1715070ucg getGetMsgThreadDispatchMonitor();

    IIMDbHelperMultiInstanceExt getIMDbHelperMultiInstanceExt();

    IIMPerfMonitor getIMPerfMonitor();

    InterfaceC20441214rv getIMetricUtil();

    ILeakMsgRepairedRangeStore getLeakMsgRepairedRangeStore();

    IMessageUtils getMessageUtils();

    IObserverUtils getObserverUtils();

    InterfaceC20440414rn getRecentConMsgListCache();

    ISPUtilsExposeAbility getSPUtils();

    ITaskManager getTaskManager();

    InterfaceC20422914oy getTaskMetricCollect();

    InterfaceC375220Egf getTestUtils();

    InterfaceC20439214rb getWaitChecker();
}
