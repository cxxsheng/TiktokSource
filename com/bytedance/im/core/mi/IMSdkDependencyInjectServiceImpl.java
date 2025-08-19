package com.bytedance.im.core.mi;

import X.InterfaceC20399514lC;
import X.InterfaceC20412414nH;
import X.InterfaceC20413014nN;
import X.InterfaceC20422614ov;
import com.bytedance.im.core.client.IRequestTimestampListener;
import com.bytedance.im.core.client.IUnReadGroupOwnerMsgConFilter;
import com.bytedance.im.core.client.LogEliminator;
import com.bytedance.im.core.client.SortOrderCalculator;
import com.bytedance.im.core.client.callback.IInitListener;
import com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService;
import com.bytedance.im.core.dependency.IImMonitor;
import com.bytedance.im.core.label.ConversationLabelCalculator2;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.IP2PMessageObserver;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMSdkDependencyInjectServiceImpl implements IIMSdkDependencyInjectService {
    public final IMSdkContext LIZ;

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void setLabelHistoryConv() {
        this.LIZ.LJIIIZ.setLabelHistoryConv();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void injectBusinessDepend(InterfaceC20399514lC interfaceC20399514lC) {
        this.LIZ.LJIIIZ.injectBusinessDepend(interfaceC20399514lC);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void registerGlobal(IMessageObserver iMessageObserver) {
        this.LIZ.LJIIIZ.registerGlobal(iMessageObserver);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void registerGlobalCommandMessageObserver(InterfaceC20412414nH interfaceC20412414nH) {
        this.LIZ.LJIIIZ.registerGlobalCommandMessageObserver(interfaceC20412414nH);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void registerGlobalHandlerErrorCallback(InterfaceC20413014nN interfaceC20413014nN) {
        this.LIZ.LJIIIZ.registerGlobalHandlerErrorCallback(interfaceC20413014nN);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void registerGlobalP2PMessageObserver(IP2PMessageObserver iP2PMessageObserver) {
        this.LIZ.LJIIIZ.registerGlobalP2PMessageObserver(iP2PMessageObserver);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void setLogEliminator(LogEliminator logEliminator) {
        this.LIZ.LJIIIZ.setLogEliminator(logEliminator);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void setLogReporter(InterfaceC20422614ov interfaceC20422614ov) {
        this.LIZ.LJIIIZ.setLogReporter(interfaceC20422614ov);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void setRequestTimestampListener(IRequestTimestampListener iRequestTimestampListener) {
        this.LIZ.LJIIIZ.setRequestTimestampListener(iRequestTimestampListener);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void setSortOrderCalculator(SortOrderCalculator sortOrderCalculator) {
        this.LIZ.LJIIIZ.setSortOrderCalculator(sortOrderCalculator);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void unregisterGlobalCommandMessageObserver(InterfaceC20412414nH interfaceC20412414nH) {
        this.LIZ.LJIIIZ.unregisterGlobalCommandMessageObserver(interfaceC20412414nH);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void unregisterGlobalP2PMessageObserver(IP2PMessageObserver iP2PMessageObserver) {
        this.LIZ.LJIIIZ.unregisterGlobalP2PMessageObserver(iP2PMessageObserver);
    }

    public IMSdkDependencyInjectServiceImpl(IMSdkContext imSdkContext) {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.LIZ = imSdkContext;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void addInitListener(IInitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJIIIZ.addInitListener(listener);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void removeInitListener(IInitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJIIIZ.removeInitListener(listener);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void setClientConversationComparator(Comparator<Conversation> conversationComparator) {
        Intrinsics.checkNotNullParameter(conversationComparator, "conversationComparator");
        this.LIZ.LJIIIZ.setConversationComparator(conversationComparator);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void setConversationLabelCalculator2(ConversationLabelCalculator2 calculator) {
        Intrinsics.checkNotNullParameter(calculator, "calculator");
        this.LIZ.LJIIIZ.setConversationLabelCalculator2(calculator);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void setHintMessageFilter(IMessageFilter hintMessageFilter) {
        Intrinsics.checkNotNullParameter(hintMessageFilter, "hintMessageFilter");
        this.LIZ.LJIIIZ.setHintMessageFilter(hintMessageFilter);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void setHttpHost(String newHost) {
        Intrinsics.checkNotNullParameter(newHost, "newHost");
        this.LIZ.LJIIIZ.getOptions().httpHost = newHost;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void setIUnReadGroupOwnerMsgConFilter(IUnReadGroupOwnerMsgConFilter filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.LIZ.LJIIIZ.setGroupOwnerUnReadMsgFilter(filter);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void setImMonitor(IImMonitor monitor) {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        IMMonitor.LIZ.getClass();
        IMMonitor.LIZIZ = monitor;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService
    public final void setNetType(int i) {
        this.LIZ.LJIIIZ.getOptions().netType = i;
    }
}
