package kotlin.jvm.internal;

import X.C1576540r1F;
import X.C1576860r1l;
import X.C1578830r4w;
import X.C1578840r4x;
import X.C1578850r4y;
import X.C1578880r51;
import X.C1578890r52;
import X.C1579700r6L;
import X.C1627510sLS;
import X.C1689206ch;
import X.C2577709wi;
import X.C274780Aj3;
import X.C941030aUE;
import X.C944890aaS;
import X.InterfaceC1579180r5V;
import X.InterfaceC1591810rPs;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.ChannelInfo;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.SecretChannelChatResponse;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.SecretChatInfo;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityTraceMonitor;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelManager;
import com.bytedance.android.livesdk.interactivity.model.INPUT_PARAM_KEY;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS9S0200200_32 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public long j3;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S0200200_32 aLambdaS9S0200200_32, Object obj) {
        String str;
        C941030aUE c941030aUE = (C941030aUE) obj;
        InterfaceC1579180r5V interfaceC1579180r5VHl1 = ((ChatChannelManager) aLambdaS9S0200200_32.l1).hl1(aLambdaS9S0200200_32.j2, true);
        if (interfaceC1579180r5VHl1 != null) {
            ChatChannelManager chatChannelManager = (ChatChannelManager) aLambdaS9S0200200_32.l1;
            long j = aLambdaS9S0200200_32.j3;
            long j2 = aLambdaS9S0200200_32.j2;
            if (interfaceC1579180r5VHl1.LJIIL() == 2) {
                chatChannelManager.x.add(Long.valueOf(interfaceC1579180r5VHl1.getChannelId()));
            }
            C1578850r4y.LJIIJJI(interfaceC1579180r5VHl1, "user action");
            Boolean bool = C1578830r4w.LIZ;
            C1578830r4w.LJIIJJI(interfaceC1579180r5VHl1, c941030aUE.logId, j);
            C1578890r52 c1578890r52 = (C1578890r52) c941030aUE.data;
            if (c1578890r52 != null) {
                str = c1578890r52.LIZ;
            } else {
                str = null;
            }
            ToastUtil.centerToast(str);
            chatChannelManager.ll1();
            chatChannelManager.cl1(new ALambdaS58S0100100_32(j2, (long) c941030aUE, (C941030aUE<C1578880r51>) 20));
        } else {
            ChatChannelManager chatChannelManager2 = (ChatChannelManager) aLambdaS9S0200200_32.l1;
            InterfaceC1579180r5V interfaceC1579180r5V = (InterfaceC1579180r5V) aLambdaS9S0200200_32.l0;
            long j3 = aLambdaS9S0200200_32.j3;
            long j4 = aLambdaS9S0200200_32.j2;
            C1578850r4y.LJIIJJI(interfaceC1579180r5V, "user action");
            Boolean bool2 = C1578830r4w.LIZ;
            C1578830r4w.LJIIJJI(interfaceC1579180r5V, c941030aUE.logId, j3);
            chatChannelManager2.cl1(new ALambdaS58S0100100_32(j4, (long) c941030aUE, (C941030aUE<C1578880r51>) 21));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0200200_32 aLambdaS9S0200200_32, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        C1578850r4y.LJFF((InterfaceC1579180r5V) aLambdaS9S0200200_32.l0, "user action");
        Boolean bool = C1578830r4w.LIZ;
        InterfaceC1579180r5V channel = (InterfaceC1579180r5V) aLambdaS9S0200200_32.l0;
        String str = c941030aUE.logId;
        long j = aLambdaS9S0200200_32.j3;
        Intrinsics.checkNotNullParameter(channel, "channel");
        long jLIZLLL = C1578830r4w.LIZLLL(Long.valueOf(j));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1578830r4w.LJIIJ(linkedHashMap, channel);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("log_id", str);
        C944890aaS c944890aaS = new C944890aaS(jLIZLLL, null, 0, linkedHashMap, 3);
        c944890aaS.LIZ(InteractivityMonitor.Event.ChatChannelDissolve);
        Boolean reportTraceEnable = C1578830r4w.LIZ;
        Intrinsics.checkNotNullExpressionValue(reportTraceEnable, "reportTraceEnable");
        String str2 = null;
        if (reportTraceEnable.booleanValue()) {
            c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.ChatChannelDissolve);
        }
        if (((ChatChannelManager) aLambdaS9S0200200_32.l1).hl1(aLambdaS9S0200200_32.j2, true) != null) {
            ChatChannelManager chatChannelManager = (ChatChannelManager) aLambdaS9S0200200_32.l1;
            long j2 = aLambdaS9S0200200_32.j2;
            C1578880r51 c1578880r51 = (C1578880r51) c941030aUE.data;
            if (c1578880r51 != null) {
                str2 = c1578880r51.LIZ;
            }
            ToastUtil.centerToast(str2);
            chatChannelManager.ll1();
            chatChannelManager.cl1(new ALambdaS58S0100100_32(j2, (long) c941030aUE, (C941030aUE<C1578880r51>) 17));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0200200_32 aLambdaS9S0200200_32, Object obj) {
        Throwable th = (Throwable) obj;
        long j = aLambdaS9S0200200_32.j2;
        String reason = C1578840r4x.LIZ(th);
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dissolve failed, channelId is ");
        sb.append(j);
        sb.append(", source is ");
        sb.append("user action");
        sb.append(", reason is ");
        sb.append(reason);
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        Boolean bool = C1578830r4w.LIZ;
        InterfaceC1579180r5V channel = (InterfaceC1579180r5V) aLambdaS9S0200200_32.l0;
        long j2 = aLambdaS9S0200200_32.j3;
        Intrinsics.checkNotNullParameter(channel, "channel");
        int iLJFF = C1578830r4w.LJFF(th);
        String strLJI = C1578830r4w.LJI(th);
        long jLIZLLL = C1578830r4w.LIZLLL(Long.valueOf(j2));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1578830r4w.LJIIJ(linkedHashMap, channel);
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, C1578830r4w.LJ(th));
        C944890aaS c944890aaS = new C944890aaS(iLJFF, strLJI, jLIZLLL, linkedHashMap);
        c944890aaS.LIZ(InteractivityMonitor.Event.ChatChannelDissolve);
        Boolean reportTraceEnable = C1578830r4w.LIZ;
        Intrinsics.checkNotNullExpressionValue(reportTraceEnable, "reportTraceEnable");
        if (reportTraceEnable.booleanValue()) {
            c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.ChatChannelDissolve);
        }
        ((ChatChannelManager) aLambdaS9S0200200_32.l1).getClass();
        ChatChannelManager.jl1(th);
        ((ChatChannelManager) aLambdaS9S0200200_32.l1).cl1(new ALambdaS916S0100000_32(th, 570));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS9S0200200_32 aLambdaS9S0200200_32, Object obj) {
        Throwable th = (Throwable) obj;
        long j = aLambdaS9S0200200_32.j2;
        String reason = C1578840r4x.LIZ(th);
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("quit failed, channelId is ");
        sb.append(j);
        sb.append(", source is ");
        sb.append("user action");
        sb.append(", reason is ");
        sb.append(reason);
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        Boolean bool = C1578830r4w.LIZ;
        InterfaceC1579180r5V channel = (InterfaceC1579180r5V) aLambdaS9S0200200_32.l0;
        long j2 = aLambdaS9S0200200_32.j3;
        Intrinsics.checkNotNullParameter(channel, "channel");
        int iLJFF = C1578830r4w.LJFF(th);
        String strLJI = C1578830r4w.LJI(th);
        long jLIZLLL = C1578830r4w.LIZLLL(Long.valueOf(j2));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1578830r4w.LJIIJ(linkedHashMap, channel);
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, C1578830r4w.LJ(th));
        C944890aaS c944890aaS = new C944890aaS(iLJFF, strLJI, jLIZLLL, linkedHashMap);
        c944890aaS.LIZ(InteractivityMonitor.Event.ChatChannelQuit);
        Boolean reportTraceEnable = C1578830r4w.LIZ;
        Intrinsics.checkNotNullExpressionValue(reportTraceEnable, "reportTraceEnable");
        if (reportTraceEnable.booleanValue()) {
            c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.ChatChannelQuit);
        }
        ((ChatChannelManager) aLambdaS9S0200200_32.l1).getClass();
        ChatChannelManager.jl1(th);
        ((ChatChannelManager) aLambdaS9S0200200_32.l1).cl1(new ALambdaS58S0100100_32(aLambdaS9S0200200_32.j2, th, 22));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS9S0200200_32 aLambdaS9S0200200_32, Object obj) {
        C1579700r6L c1579700r6L;
        IInteractivityInjectService iInteractivityInjectService;
        IBaseUser currentUser;
        String currentUserIdStr;
        String str;
        boolean zAreEqual;
        String str2;
        String str3;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        SecretChannelChatResponse secretChannelChatResponse = (SecretChannelChatResponse) ((C941030aUE) obj).data;
        SecretChatInfo secretChatInfo = secretChannelChatResponse.b;
        if (secretChatInfo != null) {
            final C1576540r1F c1576540r1F = (C1576540r1F) aLambdaS9S0200200_32.l1;
            CommentFlowContext commentFlowContext = (CommentFlowContext) aLambdaS9S0200200_32.l0;
            long j = aLambdaS9S0200200_32.j3;
            long j2 = aLambdaS9S0200200_32.j2;
            final C2577709wi c2577709wi = new C2577709wi();
            c2577709wi.d = j;
            c2577709wi.b = secretChatInfo.c;
            c2577709wi.c = secretChatInfo.d;
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            User user = null;
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService.user()) != null) {
                currentUser = iMiddlewareUserCenterUser2.getCurrentUser();
            } else {
                currentUser = null;
            }
            if (currentUser instanceof User) {
                user = (User) currentUser;
            }
            c2577709wi.a = user;
            CommonMessageData commonMessageData = new CommonMessageData();
            commonMessageData.setRoomId(j2);
            commonMessageData.setShowMsg(true);
            commonMessageData.messageId = secretChatInfo.b;
            commonMessageData.method = "WebcastSecretChatMessage";
            c2577709wi.baseMessage = commonMessageData;
            RxBus.LIZJ().LIZ(new C1576860r1l());
            MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0r0d
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IMessageManager iMessageManagerLIZIZ = C1576400r11.LIZIZ(c1576540r1F.LIZIZ);
                    if (iMessageManagerLIZIZ != null) {
                        iMessageManagerLIZIZ.insertMessage(c2577709wi);
                    }
                }
            });
            IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService2 == null || (iMiddlewareUserCenterUser = iMiddlewareUserService2.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                currentUserIdStr = "";
            }
            C1627510sLS c1627510sLS = c1576540r1F.LIZ;
            Intrinsics.checkNotNullParameter(c1627510sLS, "<this>");
            InterfaceC1591810rPs interfaceC1591810rPsLJI = C1689206ch.LJI(c1627510sLS);
            if (interfaceC1591810rPsLJI != null && Intrinsics.areEqual(interfaceC1591810rPsLJI.isAnchor(), Boolean.TRUE)) {
                str = "anchor";
            } else {
                str = "user";
            }
            Map<Object, Object> map = commentFlowContext.LIZIZ;
            if (map != null) {
                zAreEqual = Intrinsics.areEqual(map.get(INPUT_PARAM_KEY.SecretClickFrom), (Object) 1);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                str2 = "profile_card";
            } else {
                Map<Object, Object> map2 = commentFlowContext.LIZIZ;
                if (map2 != null && Intrinsics.areEqual(map2.get(INPUT_PARAM_KEY.SecretClickFrom), (Object) 3)) {
                    str2 = "message_anchor";
                } else {
                    str2 = "msg_card";
                }
            }
            if (j == 1) {
                str3 = "create";
            } else {
                str3 = "reply";
            }
            MiddlewareLiveLogger.inst().sendLog("livesdk_msg_private_send", MapsKt__MapsKt.mapOf(TuplesKt.to("user_id", currentUserIdStr), TuplesKt.to("user_type", str), TuplesKt.to("event_page", str2), TuplesKt.to("event_user_type", str3)), C274780Aj3.class, IRoom.class);
        }
        ChannelInfo channelInfo = secretChannelChatResponse.c;
        if (channelInfo != null && (c1579700r6L = channelInfo.b) != null && (iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)) != null) {
            iInteractivityInjectService.createChatChannel(c1579700r6L, true);
        }
        ((C1576540r1F) aLambdaS9S0200200_32.l1).LIZJ.LIZ(((CommentFlowContext) aLambdaS9S0200200_32.l0).LIZ).LIZ = "";
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0200200_32(ChatChannelManager chatChannelManager, long j, long j2, InterfaceC1579180r5V interfaceC1579180r5V, int i) {
        super(1);
        this.$t = i;
        this.l1 = chatChannelManager;
        this.j2 = j;
        this.j3 = j2;
        this.l0 = interfaceC1579180r5V;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0200200_32(InterfaceC1579180r5V interfaceC1579180r5V, long j, ChatChannelManager chatChannelManager, long j2, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1579180r5V;
        this.j3 = j;
        this.l1 = chatChannelManager;
        this.j2 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0200200_32(C1576540r1F c1576540r1F, CommentFlowContext commentFlowContext, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1576540r1F;
        this.l0 = commentFlowContext;
        this.j3 = j;
        this.j2 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0200200_32(long j, InterfaceC1579180r5V interfaceC1579180r5V, long j2, ChatChannelManager chatChannelManager, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = interfaceC1579180r5V;
        this.j3 = j2;
        this.l1 = chatChannelManager;
    }
}
