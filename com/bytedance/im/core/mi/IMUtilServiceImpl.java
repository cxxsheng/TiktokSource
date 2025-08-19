package com.bytedance.im.core.mi;

import X.InterfaceC1715070ucg;
import X.InterfaceC20422914oy;
import X.InterfaceC20439214rb;
import X.InterfaceC20440414rn;
import X.InterfaceC20441214rv;
import X.InterfaceC375220Egf;
import com.bytedance.im.core.client.mi.IIMUtilService;
import com.bytedance.im.core.internal.db.base.IIMDbHelperMultiInstanceExt;
import com.bytedance.im.core.internal.db.base.IMDbHelperMultiInstanceExt;
import com.bytedance.im.core.internal.link.mi.WaitChecker;
import com.bytedance.im.core.internal.task.ExecutorFactory;
import com.bytedance.im.core.internal.task.ITaskManager;
import com.bytedance.im.core.internal.utils.CommonUtil;
import com.bytedance.im.core.internal.utils.IMessageUtils;
import com.bytedance.im.core.internal.utils.IObserverUtils;
import com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.internal.utils.RecentConMsgListCache;
import com.bytedance.im.core.internal.utils.TestUtils;
import com.bytedance.im.core.metric.MetricUtilImpl;
import com.bytedance.im.core.metric.TaskMetricCollect;
import com.bytedance.im.core.model.ConvReadInfoHelper;
import com.bytedance.im.core.model.IConvReadInfoHelper;
import com.bytedance.im.core.model.ILeakMsgRepairedRangeStore;
import com.bytedance.im.core.report.GetMsgThreadDispatchMonitor;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.utils.DelayTask;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMUtilServiceImpl implements IIMUtilService {
    public final IMSdkContext LIZ;

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final ExecutorFactory getExecutorFactory() {
        return this.LIZ.LJFF();
    }

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    public final ILeakMsgRepairedRangeStore getLeakMsgRepairedRangeStore() {
        return this.LIZ.getLeakMsgRepairedRangeStore();
    }

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    public final IObserverUtils getObserverUtils() {
        return this.LIZ.LJIJI();
    }

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    public final ISPUtilsExposeAbility getSPUtils() {
        return this.LIZ.LJIJJLI();
    }

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    public final ITaskManager getTaskManager() {
        return this.LIZ.LJIL();
    }

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final CommonUtil getCommonUtil() {
        return (CommonUtil) this.LIZ.LJIILJJIL(CommonUtil.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final IMPerfMonitor getIMPerfMonitor() {
        return (IMPerfMonitor) this.LIZ.LJIILJJIL(IMPerfMonitor.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    public final IConvReadInfoHelper getConvReadInfoHelper() {
        return (ConvReadInfoHelper) this.LIZ.LJIILJJIL(ConvReadInfoHelper.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    public final InterfaceC1715070ucg getGetMsgThreadDispatchMonitor() {
        IMSdkContext iMSdkContext = this.LIZ;
        iMSdkContext.getClass();
        return (GetMsgThreadDispatchMonitor) iMSdkContext.LJIILJJIL(GetMsgThreadDispatchMonitor.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    public final IIMDbHelperMultiInstanceExt getIMDbHelperMultiInstanceExt() {
        return (IMDbHelperMultiInstanceExt) this.LIZ.LJIILJJIL(IMDbHelperMultiInstanceExt.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    public final InterfaceC20441214rv getIMetricUtil() {
        return (InterfaceC20441214rv) this.LIZ.LJIILJJIL(MetricUtilImpl.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    public final IMessageUtils getMessageUtils() {
        return (MessageUtils) this.LIZ.LJIILJJIL(MessageUtils.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    public final InterfaceC20440414rn getRecentConMsgListCache() {
        return (RecentConMsgListCache) this.LIZ.LJIILJJIL(RecentConMsgListCache.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    public final InterfaceC20422914oy getTaskMetricCollect() {
        IMSdkContext iMSdkContext = this.LIZ;
        iMSdkContext.getClass();
        return (TaskMetricCollect) iMSdkContext.LJIILJJIL(TaskMetricCollect.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    public final InterfaceC375220Egf getTestUtils() {
        IMSdkContext iMSdkContext = this.LIZ;
        iMSdkContext.getClass();
        return (TestUtils) iMSdkContext.LJIILJJIL(TestUtils.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    public final InterfaceC20439214rb getWaitChecker() {
        IMSdkContext iMSdkContext = this.LIZ;
        iMSdkContext.getClass();
        return (WaitChecker) iMSdkContext.LJIILJJIL(WaitChecker.class);
    }

    public IMUtilServiceImpl(IMSdkContext mImContext) {
        Intrinsics.checkNotNullParameter(mImContext, "mImContext");
        this.LIZ = mImContext;
    }

    @Override // com.bytedance.im.core.client.mi.IIMUtilService
    public final Executor getExecutor(DelayTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Executor executor = task.LIZLLL.getExecutor(this.LIZ);
        Intrinsics.checkNotNullExpressionValue(executor, "getExecutor(...)");
        return executor;
    }
}
