package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips;

import X.AbstractC1714740uc9;
import X.C1715350ud8;
import X.C1716060ueH;
import X.C20967083e;
import X.C580770MjQ;
import X.InterfaceC1702120uHn;
import X.InterfaceC1709060uSz;
import X.InterfaceC1714660uc1;
import X.InterfaceC1715160ucp;
import X.InterfaceC1718330uhw;
import X.InterfaceC581000Mjn;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateUIService;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes29.dex */
public interface ListLogicApi extends ExposeApi, InterfaceC581000Mjn {
    void addMemoryMsgInterceptor(InterfaceC1709060uSz interfaceC1709060uSz);

    LiveData<Message> awemeStatusPreloadLiveData();

    int findLastUnreadMessageItemPosition(long j);

    int findMessagePositionByOrderIndex(long j, AdapterController.TypeEnum typeEnum);

    List<Message> getAdapterList();

    Message getDataPositioned(int i, AdapterController.TypeEnum typeEnum);

    boolean getInBottom();

    long getLastInBottomOrderIndex();

    LiveData<Message> getLastMessageLiveData();

    InterfaceC1718330uhw getLightMessageDelegate();

    LiveData<C1716060ueH> getListUpdateLiveEvent();

    String getLoadMoreMsgFrom();

    List<Message> getMemoryMsgList();

    Message getMessageByItemPositionInAdapter(int i);

    LiveData<C1715350ud8> getMessageChanged();

    List<Message> getMessageList();

    AbstractC1714740uc9 getMessageModel();

    LiveData<C20967083e> getMessageOperation();

    int getMessagePosition(Message message);

    int getMessagePositionInAdapter(Message message);

    /* synthetic */ Map<String, C580770MjQ> getMultiMsgConfig();

    LiveData<List<Message>> getQueryMessageLiveData();

    InterfaceC1702120uHn getReadSendStatusService();

    ReadStateUIService getReadStateUIService();

    LiveData<Object> getRefreshLiveData();

    /* synthetic */ LiveData<Set<Message>> getSelectedData();

    int getSize();

    int getSizeInAdapter();

    /* synthetic */ void handleMsgSelected(boolean z, Message message);

    boolean hasMoreMessage();

    void hideLoadingMsgUI();

    void hideLoadingMsgUIFromOnQuery();

    int indexOf(Message message, AdapterController.TypeEnum typeEnum);

    boolean isEmpty();

    void jumpToSpecifiedMsg(long j, int i, boolean z, Function2<? super Boolean, ? super IMError, Unit> function2);

    void loadOld(int i, String str);

    boolean longClickWindowsIsShowing();

    void notifyDataSetChanged(String str, boolean z);

    void notifyItemRangeChanged(int i, int i2, String str);

    /* synthetic */ void observeSelectedData(Observer<Set<Message>> observer);

    long realGetLastInBottomOrderIndex();

    void refresh();

    void refresh(List<Message> list, int i, String str);

    void refreshIfStranger();

    void registerMessageListener(InterfaceC1714660uc1 interfaceC1714660uc1, boolean z);

    void registerScrollToBottomListener(InterfaceC1715160ucp interfaceC1715160ucp);

    boolean scrollToBottom(String str, boolean z, IRequestListener<List<Message>> iRequestListener, int i);

    void scrollToBottomWhenInserted(boolean z);

    void setFirstHookMessage(Message message);

    void setInBottom(boolean z);

    void setLastInBottomOrderIndex(long j);

    void setScrollingToUnReadMsg(boolean z);

    void setStackFromEnd(boolean z);

    boolean showBulletCardForMedical();

    void startSmoothScrollToBottom(String str);

    boolean supportThread();

    int switchPositionInAdapter(int i);

    void unregisterMessageListener(InterfaceC1714660uc1 interfaceC1714660uc1);

    void updateDataByInsert(int i, boolean z);

    void updateLastInBottomOrderIndex(String str);

    void updateLongClickWindowState(boolean z);
}
