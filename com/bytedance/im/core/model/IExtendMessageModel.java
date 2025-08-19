package com.bytedance.im.core.model;

import X.C1715260ucz;
import X.InterfaceC20422814ox;
import android.util.Pair;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.read.ReadStatusModel;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public interface IExtendMessageModel {
    void A0(IRequestListener<Pair<String, Pair<List<Long>, List<Long>>>> iRequestListener);

    void B0(String str, boolean z, IRequestListener iRequestListener, int i);

    void C0(Message message);

    boolean D2();

    void L1(List<Message> list, JSONObject jSONObject);

    List<Message> LJII();

    List<Message> LJIJJ();

    void LJJLIIIJLJLI(String str, String str2, Map map, C1715260ucz c1715260ucz);

    void LLLFFI(InterfaceC20422814ox interfaceC20422814ox);

    void LLLLLJLJLL(IRequestListener<List<Message>> iRequestListener);

    void LLZLLIL(List<Message> list, JSONObject jSONObject);

    void T0(long j, IRequestListener iRequestListener, String str);

    ReadStatusModel U0();

    int c3();

    Conversation getConversation();

    void initMessageList();

    boolean isInit();

    void loadNewerMessageList();

    void loadOlderMessageList();

    void register(IMessageObserver iMessageObserver, boolean z);

    void registerP2PMessageObserver(IP2PMessageObserver iP2PMessageObserver);

    void resume();

    void setPageLimit(int i);

    void setupMsgReadStatus(boolean z);

    void stop();

    void unregister();

    void w0(String str, String str2, C1715260ucz c1715260ucz);

    void x();

    void z2();
}
