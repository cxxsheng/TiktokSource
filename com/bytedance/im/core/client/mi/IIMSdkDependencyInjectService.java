package com.bytedance.im.core.client.mi;

import X.InterfaceC20399514lC;
import X.InterfaceC20412414nH;
import X.InterfaceC20413014nN;
import X.InterfaceC20422614ov;
import com.bytedance.im.core.client.IRequestTimestampListener;
import com.bytedance.im.core.client.IUnReadGroupOwnerMsgConFilter;
import com.bytedance.im.core.client.LogEliminator;
import com.bytedance.im.core.client.SortOrderCalculator;
import com.bytedance.im.core.client.callback.IInitListener;
import com.bytedance.im.core.dependency.IImMonitor;
import com.bytedance.im.core.label.ConversationLabelCalculator2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.IP2PMessageObserver;
import java.util.Comparator;

/* loaded from: classes37.dex */
public interface IIMSdkDependencyInjectService {
    void addInitListener(IInitListener iInitListener);

    void injectBusinessDepend(InterfaceC20399514lC interfaceC20399514lC);

    void registerGlobal(IMessageObserver iMessageObserver);

    void registerGlobalCommandMessageObserver(InterfaceC20412414nH interfaceC20412414nH);

    void registerGlobalHandlerErrorCallback(InterfaceC20413014nN interfaceC20413014nN);

    void registerGlobalP2PMessageObserver(IP2PMessageObserver iP2PMessageObserver);

    void removeInitListener(IInitListener iInitListener);

    void setClientConversationComparator(Comparator<Conversation> comparator);

    void setConversationLabelCalculator2(ConversationLabelCalculator2 conversationLabelCalculator2);

    void setHintMessageFilter(IMessageFilter iMessageFilter);

    void setHttpHost(String str);

    void setIUnReadGroupOwnerMsgConFilter(IUnReadGroupOwnerMsgConFilter iUnReadGroupOwnerMsgConFilter);

    void setImMonitor(IImMonitor iImMonitor);

    void setLabelHistoryConv();

    void setLogEliminator(LogEliminator logEliminator);

    void setLogReporter(InterfaceC20422614ov interfaceC20422614ov);

    void setNetType(int i);

    void setRequestTimestampListener(IRequestTimestampListener iRequestTimestampListener);

    void setSortOrderCalculator(SortOrderCalculator sortOrderCalculator);

    void unregisterGlobalCommandMessageObserver(InterfaceC20412414nH interfaceC20412414nH);

    void unregisterGlobalP2PMessageObserver(IP2PMessageObserver iP2PMessageObserver);
}
