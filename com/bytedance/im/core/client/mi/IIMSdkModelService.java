package com.bytedance.im.core.client.mi;

import X.InterfaceC1731890v3o;
import X.InterfaceC1837680xoR;
import X.InterfaceC20451214tX;
import X.InterfaceC559720LqZ;
import X.InterfaceC561960LuB;
import X.InterfaceC580710MjK;
import X.InterfaceC580720MjL;
import com.bytedance.im.core.model.IConversationListModel;
import com.bytedance.im.core.model.IConversationModel;
import com.bytedance.im.core.model.IConversationModelMultiInstanceExt;
import com.bytedance.im.core.model.IExtendMessageModel;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.IStrangerListModel;
import com.bytedance.im.core.model.Message;
import java.util.List;

/* loaded from: classes37.dex */
public interface IIMSdkModelService {
    IConversationModel createConversationModel(String str);

    IExtendMessageModel createExtendMessageModel(String str, boolean z, boolean z2);

    IExtendMessageModel createExtendMessageModel(String str, boolean z, boolean z2, boolean z3);

    InterfaceC1731890v3o createSDKMessageBrowserModel(String str, int[] iArr, int i);

    InterfaceC1837680xoR createSimpleMessageModel(String str, Long l);

    IStrangerListModel createStrangerListModel(int i, StrangerQueryType strangerQueryType);

    InterfaceC561960LuB getConversationAuditModel();

    IConversationListModel getConversationListModel();

    IConversationModelMultiInstanceExt getConversationModelMultiInstanceExt();

    InterfaceC580710MjK getCopyShareMergeOperatorModel();

    InterfaceC20451214tX getDBRepairModelDelegate();

    InterfaceC559720LqZ getFTSSearchModel();

    InterfaceC580720MjL getShareMergeOperatorModel();

    List<Message> queryNewerMessageList(String str, long j, long j2, int i, int[] iArr, boolean z);

    List<Message> queryOlderMessageList(String str, long j, long j2, int i, int[] iArr);

    List<Message> queryOlderMessageListForClean(String str, long j, long j2, int i, int[] iArr);

    void registerMessageObserver(String str, IMessageObserver iMessageObserver);

    void unregisterMessageObserver(String str, IMessageObserver iMessageObserver);
}
