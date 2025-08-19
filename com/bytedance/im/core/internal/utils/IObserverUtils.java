package com.bytedance.im.core.internal.utils;

import X.C20432514qW;
import X.InterfaceC20383014iX;
import X.InterfaceC20387714jI;
import X.InterfaceC20413114nO;
import X.InterfaceC20414714ne;
import X.InterfaceC561010Lse;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.IP2PMessageObserver;
import com.bytedance.im.core.model.IReadInfoUpdateListener;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeViewModel;
import java.util.List;

/* loaded from: classes37.dex */
public interface IObserverUtils {
    void E0(String str, IMessageObserver iMessageObserver);

    void H0();

    void LJJLIIIIJ(String str, ShareMergeViewModel shareMergeViewModel);

    void LJZI(InterfaceC20387714jI interfaceC20387714jI);

    void LLIZLLLIL(InterfaceC20387714jI interfaceC20387714jI);

    void LLJZIJLIL(C20432514qW c20432514qW);

    void LLLLLJIL(InterfaceC20413114nO interfaceC20413114nO);

    void LLZZJLIL(InterfaceC561010Lse interfaceC561010Lse);

    void R1(InterfaceC20414714ne interfaceC20414714ne);

    void T1(String str, IMessageObserver iMessageObserver);

    void W2(InterfaceC20414714ne interfaceC20414714ne);

    void a3(String str, InterfaceC20383014iX interfaceC20383014iX);

    void c2(IP2PMessageObserver iP2PMessageObserver);

    void k2(IMessageObserver iMessageObserver);

    void onInsertOrUpdate(List<Member> list, int i);

    void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics);

    void onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo);

    void registerGlobal(IMessageObserver iMessageObserver);

    void registerP2PMessageObserver(IP2PMessageObserver iP2PMessageObserver);

    void registerReadInfoUpdateListeners(IReadInfoUpdateListener iReadInfoUpdateListener);

    void unregisterReadInfoUpdateListeners(IReadInfoUpdateListener iReadInfoUpdateListener);
}
