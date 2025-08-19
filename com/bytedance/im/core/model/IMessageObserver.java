package com.bytedance.im.core.model;

import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IMessageObserver extends ISimpleMessageObserver {

    /* renamed from: com.bytedance.im.core.model.IMessageObserver$-CC, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final /* synthetic */ class CC {
        public static void $default$onGetFirstStrangerMessage(IMessageObserver iMessageObserver, List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        }

        public static void $default$onLoadFrom(IMessageObserver iMessageObserver, String str) {
        }

        public static void $default$onLoadMsgByIndexV2(IMessageObserver iMessageObserver, List list) {
        }

        public static void $default$onMinIndexUpdated(IMessageObserver iMessageObserver) {
        }
    }

    void onClearMessage(String str, boolean z);

    void onDelMessage(Message message);

    void onGetFirstStrangerMessage(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra);

    void onGetModifyPropertyMsg(Message message, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2);

    void onLoadFrom(String str);

    void onLoadMsgByIndexV2(List<Message> list);

    void onLoadNewer(List<Message> list, boolean z);

    void onLoadOlder(List<Message> list, boolean z);

    void onMinIndexUpdated();

    void onQueryMessage(List<Message> list, int i, String str);

    void onRecallMessage(Message message);

    void onRegisterStickObserver(List<Message> list);

    void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg);

    void onUpdateMessage(List<Message> list, int i);
}
