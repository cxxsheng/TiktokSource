package com.ss.android.ugc.aweme.im.business.chat.root.preload;

import X.AbstractC1712730uYu;
import X.C1714820ucH;
import X.C1715050uce;
import X.C1715240ucx;
import X.C1715400udD;
import X.C1723450uqC;
import X.C196700iY;
import X.C532290KnQ;
import X.C560060Lr7;
import X.InterfaceC534120KqN;
import com.bytedance.ies.im.core.client.MessageModelImpl;
import com.bytedance.ies.im.core.opt.SDKMessagePuller;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.NitaPreloader;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMEnterChatRecordThreadPoolSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatThreadPriorityOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMPreloadWithRedDot;
import com.ss.android.ugc.aweme.im.service.model.ChatEarlyPreloadParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes29.dex */
public final class ImPreloadHelper {
    public static volatile String LJFF;
    public static final boolean LJII;
    public static final Lazy LJIIIIZZ;
    public static final IMModuleTag LIZ = IMModuleTag.PRELOAD;
    public static volatile int LIZIZ = 1;
    public static final ConcurrentHashMap<Integer, C1715050uce> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C1715050uce> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, PreloadScene> LJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Long> LJI = new ConcurrentHashMap<>();

    public static List LIZLLL() {
        return (List) LJIIIIZZ.getValue();
    }

    static {
        boolean z = true;
        if (C196700iY.LIZ != 1) {
            z = false;
        }
        LJII = z;
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(405));
    }

    public static PreloadScene LJII(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return LJ.get(conversationId);
    }

    public static long LJI(String str) {
        Long l = LJI.get(str);
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    public static void LIZ(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        IMModuleTag iMModuleTag = IMModuleTag.PRELOAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearExpirePreloadData cid=");
        sb.append(cid);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        LIZLLL.remove(cid);
        LJI.remove(cid);
        LJ.remove(cid);
        Iterator it = LIZLLL().iterator();
        while (it.hasNext()) {
            ((AbstractC1712730uYu) it.next()).LJI(0, cid);
        }
        C1715240ucx.LIZIZ.remove(cid);
        Map<String, ConcurrentHashSet<Integer>> map = C1715240ucx.LIZJ;
        if (map != null) {
            map.remove(cid);
        }
    }

    public static SplitDataEx LIZJ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Map<String, ConcurrentHashSet<Integer>> map = C1715240ucx.LIZJ;
        if (map == null) {
            ConcurrentMap concurrentMap = (ConcurrentMap) ((LinkedHashMap) C1715240ucx.LIZIZ).get(msg.getConversationId());
            if (concurrentMap != null) {
                return (SplitDataEx) concurrentMap.remove(Integer.valueOf(msg.memoryHashCode));
            }
            return null;
        }
        ConcurrentHashSet concurrentHashSet = (ConcurrentHashSet) ((LinkedHashMap) map).get(msg.getConversationId());
        if (concurrentHashSet != null && concurrentHashSet.remove(Integer.valueOf(msg.memoryHashCode))) {
            ConcurrentMap concurrentMap2 = (ConcurrentMap) ((LinkedHashMap) C1715240ucx.LIZIZ).get(msg.getConversationId());
            if (concurrentMap2 != null) {
                return (SplitDataEx) concurrentMap2.get(Integer.valueOf(msg.memoryHashCode));
            }
            return null;
        }
        return null;
    }

    public static String LJIIIIZZ(String conversationId) {
        String string;
        PreloadScene preloadScene;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AbstractC1712730uYu abstractC1712730uYu : LIZLLL()) {
            String simpleName = abstractC1712730uYu.getClass().getSimpleName();
            if (conversationId.length() == 0 || (preloadScene = abstractC1712730uYu.LIZ.get(conversationId)) == null || (string = preloadScene.toString()) == null) {
                string = "";
            }
            linkedHashMap.put(simpleName, string);
        }
        return FormatExtensionKtKt.toJSONString(linkedHashMap);
    }

    @JvmStatic
    public static final void LJIIIZ(final SessionInfo sessionInfo) {
        ImThreadPoolExecutor imThreadPoolExecutorLJFF;
        IMLog2.LIZ(LIZ, "call preload", null);
        if (AbIMPreloadWithRedDot.LIZ()) {
            int i = LIZIZ;
            LIZIZ = i + 1;
            sessionInfo.setChatRoomId(i);
            return;
        }
        NitaPreloader.LJIIL();
        LJFF = sessionInfo.getConversationId();
        String conversationId = sessionInfo.getConversationId();
        if (conversationId != null) {
            ImPerfMonitor.ImPerfData imPerfDataLJIJ = ImPerfMonitor.LJIJ(conversationId);
            if (((Boolean) IMEnterChatRecordThreadPoolSetting.LIZIZ.getValue()).booleanValue()) {
                ImPerfMonitor.LJIL(imPerfDataLJIJ.LIZIZ, 0);
            }
        }
        if (ImEnterChatThreadPriorityOptExp.getIS_OPEN()) {
            ImThreadManager imThreadManager = ImThreadManager.LIZ;
            imThreadPoolExecutorLJFF = ImThreadManager.LIZJ();
        } else {
            imThreadPoolExecutorLJFF = ImThreadManager.LJFF();
        }
        imThreadPoolExecutorLJFF.submit(new Runnable() { // from class: X.0uYv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String conversationId2;
                String conversationId3;
                IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
                SessionInfo sessionInfo2 = sessionInfo;
                C20437814rN.LJII();
                if (!WsDependImpl.a.LIZLLL()) {
                    C1730050v0q.LIZ().getClass();
                    SDKMessagePuller.LIZ.LIZLLL(10, "enter_chat");
                }
                if (sessionInfo2 != null && (conversationId3 = sessionInfo2.getConversationId()) != null && conversationId3.length() != 0) {
                    if (sessionInfo2 != null) {
                        int i2 = ImPreloadHelper.LIZIZ;
                        ImPreloadHelper.LIZIZ = i2 + 1;
                        sessionInfo2.setChatRoomId(i2);
                    }
                    if (ImPreloadHelper.LJII) {
                        ImPreloadHelper.LJIIJ(sessionInfo2, PreloadScene.START_ACTIVITY);
                    }
                    for (AbstractC1712730uYu abstractC1712730uYu : ImPreloadHelper.LIZLLL()) {
                        if (sessionInfo2 != null) {
                            PreloadScene preloadScene = PreloadScene.START_ACTIVITY;
                            abstractC1712730uYu.getClass();
                            Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
                            if (abstractC1712730uYu.LIZIZ(sessionInfo2.getConversationId()) && !abstractC1712730uYu.LIZ(sessionInfo2.getConversationId(), preloadScene)) {
                                IMLog2.LIZ(ImPreloadHelper.LIZ, "preload skipped", null);
                            } else {
                                IMModuleTag iMModuleTag2 = ImPreloadHelper.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("preload start hasPreload: ");
                                sb.append(abstractC1712730uYu.LIZIZ(sessionInfo2.getConversationId()));
                                IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb), null);
                                String conversationId4 = sessionInfo2.getConversationId();
                                if (conversationId4 != null) {
                                    abstractC1712730uYu.LIZ.put(conversationId4, preloadScene);
                                }
                                abstractC1712730uYu.LJFF(sessionInfo2, preloadScene);
                            }
                        }
                    }
                    if (!ImPreloadHelper.LJII) {
                        ImPreloadHelper.LJIIJ(sessionInfo2, PreloadScene.START_ACTIVITY);
                        return;
                    }
                    return;
                }
                IMModuleTag iMModuleTag3 = ImPreloadHelper.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onCreateActivity invalid input, p.sessionId: ");
                if (sessionInfo2 != null) {
                    conversationId2 = sessionInfo2.getConversationId();
                } else {
                    conversationId2 = null;
                }
                sb2.append(conversationId2);
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb2), null);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIJ(final SessionInfo sessionInfo, PreloadScene preloadScene) {
        Long lValueOf;
        IMModuleTag iMModuleTag = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("targetMsgOrderIndex=");
        if (sessionInfo != null) {
            lValueOf = Long.valueOf(sessionInfo.getTargetMsgOrderIndex());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (sessionInfo != null && sessionInfo.getTargetMsgOrderIndex() == 0) {
            if (LIZLLL.containsKey(sessionInfo.getConversationId())) {
                IMLog2.LJIIJ(IMModuleTag.PRELOAD, "on start activity model has preload by earlier", null);
                return;
            }
            IMLog2.LJIIJ(iMModuleTag, "create messageModel start", null);
            ImPerfMonitor.LJIJJ(sessionInfo.getConversationId(), preloadScene);
            MessageModelImpl messageModelImplLIZ = C532290KnQ.LIZ(sessionInfo.getConversationId(), true, true);
            if (sessionInfo.getPreloadMsgSerialId() > 0) {
                messageModelImplLIZ.LJJIII(sessionInfo.getPreloadMsgSerialId(), PlatformAbility.LIZIZ.getPerfOpt().LJJJJZI());
            }
            IRequestListener<List<? extends Message>> iRequestListener = new IRequestListener<List<? extends Message>>() { // from class: X.0LpA
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(List<? extends Message> list) {
                    List<? extends Message> list2 = list;
                    IMModuleTag iMModuleTag2 = ImPreloadHelper.LIZ;
                    SessionInfo sessionInfo2 = sessionInfo;
                    ImPreloadHelper.LJI.put(sessionInfo2.getConversationId(), Long.valueOf(System.currentTimeMillis()));
                    if (TypeIntrinsics.isMutableList(list2)) {
                        Iterator it = ImPreloadHelper.LIZLLL().iterator();
                        while (it.hasNext()) {
                            ((AbstractC1712730uYu) it.next()).LJ(sessionInfo2, list2);
                        }
                    }
                }
            };
            IRequestListener<List<? extends Message>> iRequestListener2 = new IRequestListener<List<? extends Message>>() { // from class: X.0Jhr
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final /* bridge */ /* synthetic */ void onSuccess(List<? extends Message> list) {
                }
            };
            messageModelImplLIZ.LIZJ.LLLLLJLJLL(iRequestListener);
            messageModelImplLIZ.LJIIIIZZ("ImPreloadHelper onCreateActivity", LJII, iRequestListener2, 20);
            C1715050uce c1715050uce = new C1715050uce();
            c1715050uce.LIZ = messageModelImplLIZ;
            c1715050uce.LIZIZ = preloadScene;
            sessionInfo.getChatRoomId();
            sessionInfo.getConversationId();
            LIZJ.put(Integer.valueOf(sessionInfo.getChatRoomId()), c1715050uce);
            IMLog2.LJIIJ(iMModuleTag, "create messageModel end", null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LIZIZ(final ChatEarlyPreloadParam p, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        if (p.getSessionId() == null) {
            return;
        }
        LJFF = p.getSessionId();
        for (AbstractC1712730uYu abstractC1712730uYu : LIZLLL()) {
            abstractC1712730uYu.getClass();
            if (abstractC1712730uYu.LIZIZ(p.getSessionId())) {
                String sessionId = p.getSessionId();
                if (sessionId == null) {
                    sessionId = "";
                }
                if (!abstractC1712730uYu.LIZ(sessionId, preloadScene)) {
                    IMLog2.LIZ(LIZ, "early preload skipped", null);
                }
            }
            if (abstractC1712730uYu.LJIIIIZZ()) {
                IMLog2.LIZ(LIZ, "early preload start", null);
                String sessionId2 = p.getSessionId();
                if (sessionId2 != null) {
                    abstractC1712730uYu.LIZ.put(sessionId2, preloadScene);
                }
                abstractC1712730uYu.LIZLLL(p, preloadScene);
            }
        }
        if (((C1715400udD) ConvCellSmartPredictConfig.LIZIZ.getValue()).LIZLLL()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(p.getSessionId());
            String sessionId3 = p.getSessionId();
            Intrinsics.checkNotNull(sessionId3);
            MessageModelImpl messageModelImplLIZ = C532290KnQ.LIZ(sessionId3, true, true);
            messageModelImplLIZ.LIZJ.LLLLLJLJLL(new IRequestListener<List<? extends Message>>() { // from class: X.0uYt
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(List<? extends Message> list) {
                    SessionInfo groupSessionInfo;
                    List<? extends Message> list2 = list;
                    IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
                    ImPreloadHelper.LJI.put(p.getSessionId(), Long.valueOf(System.currentTimeMillis()));
                    int chatType = p.getChatType();
                    if (chatType != 0 && chatType != 1 && chatType != 2) {
                        if (chatType == 3) {
                            groupSessionInfo = new GroupSessionInfo();
                        } else {
                            return;
                        }
                    } else {
                        SingleSessionInfo singleSessionInfo = new SingleSessionInfo();
                        singleSessionInfo.setFromUser(p.getImUser());
                        groupSessionInfo = singleSessionInfo;
                    }
                    ChatEarlyPreloadParam chatEarlyPreloadParam = p;
                    groupSessionInfo.setChatType(chatEarlyPreloadParam.getChatType());
                    String sessionId4 = chatEarlyPreloadParam.getSessionId();
                    if (sessionId4 == null) {
                        sessionId4 = "";
                    }
                    groupSessionInfo.setConversationId(sessionId4);
                    groupSessionInfo.setEnterFrom(3);
                    groupSessionInfo.setEnterFromForMob("message");
                    groupSessionInfo.setEnterMethodForMob("click_message");
                    if (TypeIntrinsics.isMutableList(list2)) {
                        Iterator it = ImPreloadHelper.LIZLLL().iterator();
                        while (it.hasNext()) {
                            ((AbstractC1712730uYu) it.next()).LJ(groupSessionInfo, list2);
                        }
                    }
                }
            });
            messageModelImplLIZ.LJJI(ConversationExtKt.LLJZ(conversationLJII, Integer.valueOf(p.getChatType())));
            C560060Lr7 c560060Lr7 = new C560060Lr7();
            C1714820ucH c1714820ucH = messageModelImplLIZ.LJIIIIZZ;
            if (c1714820ucH != null) {
                c1714820ucH.LIZIZ = c560060Lr7;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImPreloadHelper preload: ");
            sb.append(preloadScene);
            messageModelImplLIZ.LJII(20, StringBuilderCache.release(sb), LJII);
            messageModelImplLIZ.LJIJI(new InterfaceC534120KqN() { // from class: X.0uaK
                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
                    C529980Kjh.LIZ(this, interfaceC534120KqN);
                }

                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
                    C529980Kjh.LIZIZ(this, str, str2, z);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
                public final /* synthetic */ void onAddMessage(int i, Message message) {
                    C529980Kjh.LIZJ(this, i, message);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onClearMessage(String str, boolean z) {
                    C529980Kjh.LIZLLL(this, str, z);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onDelMessage(Message message) {
                    C529980Kjh.LJ(this, message);
                }

                @Override // com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                    IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
                public final /* synthetic */ void onGetMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                    C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
                    C529980Kjh.LJI(this, message, map, map2);
                }

                @Override // com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onLoadFrom(String str) {
                    IMessageObserver.CC.$default$onLoadFrom(this, str);
                }

                @Override // com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
                    IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onLoadNewer(List list, boolean z) {
                    C529980Kjh.LJII(this, list, z);
                }

                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void onLoadOlder(List list) {
                    C529980Kjh.LJIIIIZZ(this, list);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onLoadOlder(List list, boolean z) {
                    C529980Kjh.LJIIIZ(this, list, z);
                }

                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void onLoading() {
                    C529980Kjh.LJIIJ(this);
                }

                @Override // com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onMinIndexUpdated() {
                    IMessageObserver.CC.$default$onMinIndexUpdated(this);
                }

                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
                    C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onQueryMessage(List list, int i, String str) {
                    C529980Kjh.LJIIL(this, list, i, str);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onRecallMessage(Message message) {
                    C529980Kjh.LJIILIIL(this, message);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onRegisterStickObserver(List list) {
                    C529980Kjh.LJIILJJIL(this, list);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
                public final /* synthetic */ void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
                    C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
                public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                    C529980Kjh.LJIILLIIL(this, message, z);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
                    C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
                }

                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
                    C529980Kjh.LJIJI(this, str, z);
                }

                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
                    C529980Kjh.LJIJJ(this, interfaceC534120KqN);
                }

                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
                    C529980Kjh.LJIJJLI(this, str, z);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final void onUpdateMessage(List<Message> list, int i) {
                    Integer numValueOf;
                    C529980Kjh.LJIJ(this, list, i);
                    IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onUpdateMessage size = ");
                    if (list != null) {
                        numValueOf = Integer.valueOf(list.size());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    if (list != null) {
                        for (Message message : list) {
                            C1715240ucx c1715240ucx = C1715240ucx.LIZ;
                            Intrinsics.checkNotNullParameter(message, "message");
                            SplitDataEx<?> splitDataExLIZJ = C574440MYd.LIZJ(message);
                            if (splitDataExLIZJ == null) {
                                splitDataExLIZJ = new C574430MYc(message);
                            }
                            String conversationId = message.getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                            c1715240ucx.LIZJ(conversationId).put(Integer.valueOf(message.memoryHashCode), splitDataExLIZJ);
                        }
                    }
                }
            });
            IMModuleTag iMModuleTag = LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("create msg model cid: ");
            sb2.append(p.getSessionId());
            sb2.append(" scene: ");
            sb2.append(preloadScene);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            C1715050uce c1715050uce = new C1715050uce();
            c1715050uce.LIZ = messageModelImplLIZ;
            c1715050uce.LIZIZ = preloadScene;
            p.getSessionId();
            ImPerfMonitor.LJIJJ(p.getSessionId(), preloadScene);
            ConcurrentHashMap<String, C1715050uce> concurrentHashMap = LIZLLL;
            String sessionId4 = p.getSessionId();
            Intrinsics.checkNotNull(sessionId4);
            concurrentHashMap.put(sessionId4, c1715050uce);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.AbstractC1714740uc9 LJ(int r7, long r8, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper.LJ(int, long, java.lang.String):X.0uc9");
    }
}
