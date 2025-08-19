package com.bytedance.android.livesdk.unify.business;

import X.C1408130mdc;
import X.C1408140mdd;
import X.C1611380rvR;
import X.C1611550rvi;
import X.C1620750sAY;
import X.C1621530sBo;
import X.C1DGN;
import X.C1DGV;
import X.C1DH8;
import X.C1DHK;
import X.C1DHV;
import X.C1DJ0;
import X.C1DJ2;
import X.C2257211DGi;
import X.C2257231DGk;
import X.C2257331DGu;
import X.C937390aOM;
import X.InterfaceC2257321DGt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.config.LIVE_UNIFY_HOST_WS_MESSAGE_PUSH_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_UNIFY_MESSAGE_WITH_PLATFORM;
import com.bytedance.android.livesdk.config.LIVE_WRDS_CONFIG;
import com.bytedance.android.livesdk.config.setting.LiveWRDSConfig;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.test.ILiveTestService;
import com.bytedance.android.livesdkapi.ws.host.LiveHostWsMessageBridge;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate;
import com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.interfaces.OnWSPayloadListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSConfig;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSMessagePlugin;
import com.ss.ugc.live.sdk.msg.unify.business.UnifyLiveMessageDispatcher;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes25.dex */
public final class UnifyLiveMessageManagerProvider {

    /* loaded from: classes44.dex */
    public static class UnifyMessageManager implements IMessageManager, IWRDSMessageManager, IMessageWSDelegate {
        public final C2257331DGu a;
        public final UnifyLiveMessageDispatcher b;
        public InterfaceC2257321DGt c;
        public final UnifyLiveMessageManagerProvider$UnifyMessageManager$onHostWsMessageReceiveListener$1 d;

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
        public final void addFirstRequestMessageListener(OnFirstRequestMessageListener onFirstRequestMessageListener) {
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
        public final void removeFirstRequestMessageListener(OnFirstRequestMessageListener onFirstRequestMessageListener) {
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
        public final boolean isWSConnected() {
            InterfaceC2257321DGt interfaceC2257321DGt = this.c;
            if (interfaceC2257321DGt != null) {
                return interfaceC2257321DGt.isWSConnected();
            }
            return false;
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
        public final void release() {
            InterfaceC2257321DGt interfaceC2257321DGt = this.c;
            if (interfaceC2257321DGt != null) {
                interfaceC2257321DGt.unregister();
            }
            this.c = null;
            this.b.LJII();
            C2257331DGu c2257331DGu = this.a;
            c2257331DGu.LIZ = null;
            c2257331DGu.LIZIZ = null;
            c2257331DGu.LIZJ = "0";
            Integer value = LIVE_UNIFY_HOST_WS_MESSAGE_PUSH_ENABLE.INSTANCE.getValue();
            if (value != null && value.intValue() == 1) {
                LiveHostWsMessageBridge liveHostWsMessageBridgeLIZ = LiveHostWsMessageBridge.LIZ();
                UnifyLiveMessageManagerProvider$UnifyMessageManager$onHostWsMessageReceiveListener$1 unifyLiveMessageManagerProvider$UnifyMessageManager$onHostWsMessageReceiveListener$1 = this.d;
                if (unifyLiveMessageManagerProvider$UnifyMessageManager$onHostWsMessageReceiveListener$1 == null) {
                    liveHostWsMessageBridgeLIZ.getClass();
                } else {
                    liveHostWsMessageBridgeLIZ.LIZIZ.remove(unifyLiveMessageManagerProvider$UnifyMessageManager$onHostWsMessageReceiveListener$1);
                }
                C1DGN.LIZ("unregister host ws listener");
            }
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
        public final void startMessage() {
            if (this.c == null) {
                if (!C2257231DGk.LIZLLL) {
                    C2257231DGk c2257231DGkLIZ = C2257231DGk.LIZ();
                    C1DGV c1dgv = new C1DGV();
                    c2257231DGkLIZ.getClass();
                    synchronized (C2257231DGk.class) {
                        if (!C2257231DGk.LIZLLL) {
                            c2257231DGkLIZ.LIZIZ = c1dgv;
                            c2257231DGkLIZ.LIZ = new C1DJ2(c1dgv);
                            C2257231DGk.LIZLLL = true;
                        }
                    }
                }
                C2257231DGk c2257231DGkLIZ2 = C2257231DGk.LIZ();
                C2257331DGu c2257331DGu = this.a;
                if (C2257231DGk.LIZLLL) {
                    InterfaceC2257321DGt interfaceC2257321DGtLIZ = c2257231DGkLIZ2.LIZ.LIZ(c2257331DGu);
                    this.c = interfaceC2257321DGtLIZ;
                    ((C1DJ0) interfaceC2257321DGtLIZ).LIZ(this.b);
                    Integer value = LIVE_UNIFY_HOST_WS_MESSAGE_PUSH_ENABLE.INSTANCE.getValue();
                    if (value != null && value.intValue() == 1) {
                        LiveHostWsMessageBridge liveHostWsMessageBridgeLIZ = LiveHostWsMessageBridge.LIZ();
                        UnifyLiveMessageManagerProvider$UnifyMessageManager$onHostWsMessageReceiveListener$1 unifyLiveMessageManagerProvider$UnifyMessageManager$onHostWsMessageReceiveListener$1 = this.d;
                        if (unifyLiveMessageManagerProvider$UnifyMessageManager$onHostWsMessageReceiveListener$1 == null) {
                            liveHostWsMessageBridgeLIZ.getClass();
                        } else {
                            liveHostWsMessageBridgeLIZ.LIZIZ.add(unifyLiveMessageManagerProvider$UnifyMessageManager$onHostWsMessageReceiveListener$1);
                        }
                        C1DGN.LIZ("register host ws listener");
                        return;
                    }
                    return;
                }
                c2257231DGkLIZ2.getClass();
                throw new RuntimeException("unify message manager has not init");
            }
        }

        @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
        public final IMessage getNewestWRDSMessage(String str) {
            return this.b.getNewestWRDSMessage(str, (String) null);
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
        public final void insertMessage(IMessage iMessage) {
            this.b.LJI(iMessage, false);
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
        public final void setOnWSPayloadListener(OnWSPayloadListener onWSPayloadListener) {
            InterfaceC2257321DGt interfaceC2257321DGt = this.c;
            if (interfaceC2257321DGt != null) {
                interfaceC2257321DGt.setOnWSPayloadListener(onWSPayloadListener);
            }
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
        public final void addInterceptor(IInterceptor iInterceptor) {
            if (iInterceptor == null) {
                return;
            }
            this.b.LIZJ(iInterceptor);
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
        public final void addOnInterceptListener(OnInterceptListener onInterceptListener) {
            if (onInterceptListener == null) {
                return;
            }
            UnifyLiveMessageDispatcher unifyLiveMessageDispatcher = this.b;
            unifyLiveMessageDispatcher.getClass();
            ((CopyOnWriteArrayList) unifyLiveMessageDispatcher.c).add(onInterceptListener);
        }

        @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
        public final IMessage getNewestWRDSMessage(int i) {
            return this.b.getNewestWRDSMessage(i, (String) null);
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
        public final void removeInterceptor(IInterceptor iInterceptor) {
            if (iInterceptor == null) {
                return;
            }
            this.b.LIZJ(iInterceptor);
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
        public final void removeOnInterceptListener(OnInterceptListener onInterceptListener) {
            if (onInterceptListener == null) {
                return;
            }
            UnifyLiveMessageDispatcher unifyLiveMessageDispatcher = this.b;
            unifyLiveMessageDispatcher.getClass();
            ((CopyOnWriteArrayList) unifyLiveMessageDispatcher.c).remove(onInterceptListener);
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
        public final boolean sendWSPayload(PayloadItem payloadItem) {
            Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
            InterfaceC2257321DGt interfaceC2257321DGt = this.c;
            if (interfaceC2257321DGt != null) {
                return interfaceC2257321DGt.sendWSPayload(payloadItem);
            }
            return false;
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
        public final void removeMessageListener(OnMessageListener onMessageListener) {
            if (onMessageListener == null) {
                return;
            }
            this.b.LJIIIZ(onMessageListener);
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
        public final void stopMessage(boolean z) {
            InterfaceC2257321DGt interfaceC2257321DGt = this.c;
            if (interfaceC2257321DGt != null) {
                interfaceC2257321DGt.unregister();
            }
            this.c = null;
            UnifyLiveMessageDispatcher unifyLiveMessageDispatcher = this.b;
            QmiHandler.removeCallbacksAndMessages2(unifyLiveMessageDispatcher.p, null);
            if (z) {
                unifyLiveMessageDispatcher.f.clear();
                ((HashMap) unifyLiveMessageDispatcher.o.b).clear();
            }
            C2257331DGu c2257331DGu = this.a;
            c2257331DGu.LIZ = null;
            c2257331DGu.LIZIZ = null;
            c2257331DGu.LIZJ = "0";
            Integer value = LIVE_UNIFY_HOST_WS_MESSAGE_PUSH_ENABLE.INSTANCE.getValue();
            if (value != null && value.intValue() == 1) {
                LiveHostWsMessageBridge liveHostWsMessageBridgeLIZ = LiveHostWsMessageBridge.LIZ();
                UnifyLiveMessageManagerProvider$UnifyMessageManager$onHostWsMessageReceiveListener$1 unifyLiveMessageManagerProvider$UnifyMessageManager$onHostWsMessageReceiveListener$1 = this.d;
                if (unifyLiveMessageManagerProvider$UnifyMessageManager$onHostWsMessageReceiveListener$1 == null) {
                    liveHostWsMessageBridgeLIZ.getClass();
                } else {
                    liveHostWsMessageBridgeLIZ.LIZIZ.remove(unifyLiveMessageManagerProvider$UnifyMessageManager$onHostWsMessageReceiveListener$1);
                }
                C1DGN.LIZ("unregister host ws listener");
            }
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
        public final void addMessageListener(String str, OnMessageListener onMessageListener) {
            if (str != null && str.length() > 0 && onMessageListener != null) {
                this.b.LIZLLL(str, onMessageListener);
            }
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
        public final void insertMessage(IMessage iMessage, boolean z) {
            this.b.LJI(iMessage, z);
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
        public final void removeMessageListener(String str, OnMessageListener onMessageListener) {
            if (str != null && str.length() > 0 && onMessageListener != null) {
                this.b.LJIIJ(str, onMessageListener);
            }
        }

        public UnifyMessageManager(C2257331DGu unifyBusinessConfig, UnifyLiveMessageDispatcher dispatcher) {
            Intrinsics.checkNotNullParameter(unifyBusinessConfig, "unifyBusinessConfig");
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            this.a = unifyBusinessConfig;
            this.b = dispatcher;
            this.d = new UnifyLiveMessageManagerProvider$UnifyMessageManager$onHostWsMessageReceiveListener$1(this);
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
        public final void addMessageListener(int i, OnMessageListener onMessageListener) {
            if (onMessageListener == null) {
                return;
            }
            this.b.addMessageListener(i, onMessageListener, false, (String) null);
        }

        @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
        public final IMessage getNewestWRDSMessage(String str, String str2) {
            return this.b.getNewestWRDSMessage(str, str2);
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
        public final void removeMessageListener(int i, OnMessageListener onMessageListener) {
            if (onMessageListener == null) {
                return;
            }
            this.b.LJIIIIZZ(i, onMessageListener);
        }

        @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
        public final void addWRDSMessageListener(int i, OnMessageListener onMessageListener) {
            if (onMessageListener == null) {
                return;
            }
            this.b.addMessageListener(i, onMessageListener, true, (String) null);
        }

        @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
        public final IMessage getNewestWRDSMessage(int i, String str) {
            return this.b.getNewestWRDSMessage(i, str);
        }

        @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
        public final void addWRDSMessageListener(String str, OnMessageListener onMessageListener) {
            if (onMessageListener == null) {
                return;
            }
            this.b.addMessageListener(str, onMessageListener, true, (String) null);
        }

        @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
        public final void addWRDSMessageListener(int i, OnMessageListener onMessageListener, String str) {
            if (onMessageListener == null) {
                return;
            }
            this.b.addMessageListener(i, onMessageListener, true, str);
        }

        @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
        public final void addWRDSMessageListener(String str, OnMessageListener onMessageListener, String str2) {
            if (onMessageListener == null) {
                return;
            }
            this.b.addMessageListener(str, onMessageListener, true, str2);
        }
    }

    @JvmStatic
    public static final IMessageManager LIZ(int i, int i2, Map<String, String> customParams, List<? extends IInterceptor> list, List<? extends OnInterceptListener> list2, List<? extends C1DHV> list3) {
        long jLongValue;
        IInterceptor msgInterceptor;
        Object next;
        WRDSManager wRDSManager;
        WRDSMessagePlugin wRDSMessagePlugin;
        Long longOrNull;
        List<? extends C1DHV> listEmptyList = list3;
        Intrinsics.checkNotNullParameter(customParams, "customParams");
        String str = customParams.get("room_id");
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        Boolean value = LIVE_UNIFY_MESSAGE_WITH_PLATFORM.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue()) {
            C1DGN.LIZ("create platform unify message manager");
            return MessagePlatform.LIZJ(i, i2, jLongValue, customParams, list, list2, listEmptyList, null, 384);
        }
        HashMap map = new HashMap(customParams);
        map.put("live_id", String.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).liveId()));
        C1DH8 c1dh8 = new C1DH8(null);
        map.putAll(c1dh8.LIZIZ());
        map.put("support_wrds", ProfileManager.VERSION);
        map.put("support_cache", ProfileManager.VERSION);
        C1620750sAY c1620750sAY = new C1620750sAY(false);
        LiveWRDSConfig value2 = LIVE_WRDS_CONFIG.INSTANCE.getValue();
        WRDSConfig wRDSConfig = new WRDSConfig(value2.getHeartbeatKeyCountLimit(), CollectionsKt___CollectionsKt.toSet(value2.getHeartbeatKeyWhiteList()));
        ILiveTestService iLiveTestService = (ILiveTestService) ServiceManager.getService(ILiveTestService.class);
        if (iLiveTestService != null) {
            msgInterceptor = iLiveTestService.getMsgInterceptor();
        } else {
            msgInterceptor = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(listEmptyList);
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof WRDSMessagePlugin) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if ((next instanceof WRDSMessagePlugin) && (wRDSMessagePlugin = (WRDSMessagePlugin) next) != null) {
            wRDSManager = wRDSMessagePlugin.getWRDSManager();
        } else {
            wRDSManager = new WRDSManager(jLongValue, wRDSConfig, new C937390aOM());
            MessageType messageType = MessageType.ROOM_DATA_SYNC_MESSAGE;
            int intType = messageType.getIntType();
            C1621530sBo c1621530sBo = new C1621530sBo();
            C1408130mdc c1408130mdc = new C1408130mdc("Unify");
            String wsMethod = messageType.getWsMethod();
            Intrinsics.checkNotNullExpressionValue(wsMethod, "<get-wsMethod>(...)");
            arrayList.add(new WRDSMessagePlugin(intType, c1621530sBo, wRDSManager, c1408130mdc, wsMethod));
            if (msgInterceptor instanceof OnRoomDataSyncListener) {
                wRDSManager.addAllRoomDataSyncListener((OnRoomDataSyncListener) msgInterceptor);
            }
        }
        C2257331DGu c2257331DGu = new C2257331DGu(i, i2, map, new C2257211DGi(c1620750sAY, arrayList), c1dh8);
        final ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(list);
        if (msgInterceptor != null) {
            if (!arrayList2.isEmpty()) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(it2.next().getClass(), msgInterceptor.getClass())) {
                        break;
                    }
                }
                arrayList2.add(msgInterceptor);
            } else {
                arrayList2.add(msgInterceptor);
            }
        }
        final ArrayList arrayList3 = new ArrayList();
        if (list2 != null) {
            arrayList3.addAll(list2);
        }
        if (msgInterceptor instanceof OnInterceptListener) {
            if (!arrayList3.isEmpty()) {
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    if (Intrinsics.areEqual(it3.next().getClass(), msgInterceptor.getClass())) {
                        break;
                    }
                }
                arrayList3.add(msgInterceptor);
            } else {
                arrayList3.add(msgInterceptor);
            }
        }
        final Set set = CollectionsKt___CollectionsKt.toSet(C1611380rvR.LJIIJ());
        return new C1611550rvi(c2257331DGu, new UnifyLiveMessageDispatcher(jLongValue, c2257331DGu, new C1DHK() { // from class: X.0mmH
            @Override // X.C1DHK
            public final void LIZIZ() {
            }

            @Override // X.C1DHK
            public final long LIZJ() {
                return 1200L;
            }

            @Override // X.C1DHK
            public final boolean LIZLLL() {
                return true;
            }

            @Override // X.C1DHK
            public final OnMessageDuplicateListener LJ() {
                return null;
            }

            @Override // X.C1DHK
            public final int LJI() {
                return 512;
            }

            @Override // X.C1DHK
            public final long LJII() {
                return 200L;
            }

            @Override // X.C1DHK
            public final C1DHO LJIIIIZZ() {
                return null;
            }

            @Override // X.C1DHK
            public final Set<String> LJFF() {
                return set;
            }

            @Override // X.C1DHK
            public final List<OnInterceptListener> LJIIIZ() {
                return arrayList3;
            }

            @Override // X.C1DHK
            public final List<IInterceptor> getInterceptors() {
                return arrayList2;
            }

            @Override // X.C1DHK
            public final List<C18C7> LIZ() {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }, new C1408140mdd(), arrayList), wRDSManager);
    }
}
