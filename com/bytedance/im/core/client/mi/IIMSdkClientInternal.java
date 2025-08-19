package com.bytedance.im.core.client.mi;

import X.InterfaceC20412614nJ;
import X.InterfaceC20435314qy;
import android.content.Context;
import com.bytedance.im.core.ab_settings.ABSettingsValueMemoryCache;
import com.bytedance.im.core.client.IUnReadGroupOwnerMsgConFilter;
import com.bytedance.im.core.dependency.IClientBridge;
import com.bytedance.im.core.dependency.IImMonitor;
import com.bytedance.im.core.internal.db.base.IIMDBProxy;
import com.bytedance.im.core.internal.db.conversation.IIMConversationDaoUtil;
import com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper;
import com.bytedance.im.core.internal.link.handler.notify.INewMsgNotifyHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.manager.IMsgMultiTableOptManager;
import com.bytedance.im.core.label.ConversationLabelCalculator2;
import com.bytedance.im.core.metric.IIMMonitor;
import com.bytedance.im.core.mi.IIMSdkHandlerService;
import com.bytedance.im.core.model.IAspectWrapper;
import com.bytedance.im.core.model.ICheckRangeListStore;
import com.bytedance.im.core.model.ILeakMsgRepairedRangeStore;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.module.IModuleDepend;
import com.bytedance.im.core.report.IReportManager;
import com.bytedance.im.core.search.ISearchUtils;
import com.bytedance.im.core.stranger.IStrangerUtil;
import com.bytedance.im.core.utils.ISendMsgCache;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IIMSdkClientInternal extends IIMSdkClient {
    String convertMap2(Map<String, String> map);

    IOpenHelper createLocalWcdbOpenHelper(Context context, String str, int i);

    IOpenHelper createLocalWcdbOpenHelper(Context context, String str, byte[] bArr, int i);

    ABSettingsValueMemoryCache getABSettingsCache();

    InterfaceC20412614nJ getABSettingsDepend();

    IAspectWrapper getAspectWrapper();

    IClientBridge getBridge();

    ICheckRangeListStore getCheckRangeListStore();

    Context getContext();

    ConversationLabelCalculator2 getConversationLabelCalculator2();

    IUnReadGroupOwnerMsgConFilter getGroupOwnerUnReadMsgFilter();

    IMessageFilter getHintMessageFilter();

    IImMonitor getIImMonitor();

    IIMConversationDaoUtil getIMConversationDaoUtil();

    IIMDBProxy getIMDBProxy();

    InterfaceC20435314qy getIMLogInternal();

    IIMMonitor getIMMonitor();

    IIMSdkHandlerService getIMSdkHandlerService();

    ILeakMsgRepairedRangeStore getLeakMsgRepairedRangeStore();

    IModuleDepend getModuleDepend();

    IMsgMultiTableOptManager getMsgMultiTableOptManager();

    INewMsgNotifyHandlerMultiInstanceExt getNewMsgNotifyHandlerMultiInstanceExt();

    IReportManager getReportManager();

    ISearchUtils getSearchUtils();

    ISendMsgCache getSendMsgCache();

    IStrangerUtil getStrangerUtil();

    boolean isDebug();

    boolean isPagination();

    boolean isPigeon();

    void mobSdkDbUpdateErr(int i, int i2, Exception exc);

    boolean needCalculate(Message message);

    void recover(boolean z, String str);
}
