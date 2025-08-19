package com.bytedance.android.xr.utils;

import X.C02RQ;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1754620veT;
import X.C2387131IQa;
import com.aweme.im.platform.host.business.account.wrapper.AwemeCertResultStub;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class SafeNotifyContext {
    public static final Map<String, AwemeCertResultStub> LJIILIIL = new ConcurrentHashMap();
    public final List<Long> LIZ;
    public final RoomRole LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final C2387131IQa LJFF;
    public final String LJI;
    public final Integer LJII;
    public final XrRoomInfo LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;
    public final Function0<Unit> LJIIJ;
    public final Function0<Unit> LJIIJJI;
    public String LJIIL;

    public final void LIZLLL() {
        IIMXRtcProxy iIMXRtcProxyLJJJLZIJ;
        Conversation conversationLIZIZ = LIZIZ();
        if (conversationLIZIZ != null && (iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ()) != null) {
            String conversationId = conversationLIZIZ.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            iIMXRtcProxyLJJJLZIJ.LJJJ(conversationId);
        }
    }

    public final EventMapBuilder LIZ() {
        String conversationId;
        Conversation conversationLIZIZ = LIZIZ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("chat_type", this.LIZJ);
        String conversationId2 = null;
        if (conversationLIZIZ != null) {
            conversationId = conversationLIZIZ.getConversationId();
        } else {
            conversationId = null;
        }
        eventMapBuilderNewBuilder.appendParam("conversation_id", conversationId);
        if (conversationLIZIZ != null) {
            conversationId2 = conversationLIZIZ.getConversationId();
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", C02RQ.LIZIZ(conversationId2));
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LJIIL);
        eventMapBuilderNewBuilder.appendParam("media_type", this.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("strategy", this.LJI);
        String lowerCase = this.LIZIZ.name().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        eventMapBuilderNewBuilder.appendParam("role", lowerCase);
        return eventMapBuilderNewBuilder;
    }

    public final Conversation LIZIZ() {
        ServerRoom serverRoom;
        Long otherImUid;
        ServerRoom serverRoom2;
        Long conversationShortId;
        XrRoomInfo xrRoomInfo = this.LJIIIIZZ;
        if (xrRoomInfo != null && (serverRoom2 = xrRoomInfo.LIZJ) != null && (conversationShortId = serverRoom2.getConversationShortId()) != null) {
            Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(conversationShortId.longValue()));
            if (conversationLJI != null) {
                return conversationLJI;
            }
        }
        long jLIZJ = XrUserManager.LIZJ();
        List<Long> list = this.LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Number) obj).longValue() != jLIZJ) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() == 1) {
            otherImUid = (Long) CollectionsKt___CollectionsKt.first((List) arrayList);
        } else {
            XrRoomInfo xrRoomInfo2 = this.LJIIIIZZ;
            if (xrRoomInfo2 == null || (serverRoom = xrRoomInfo2.LIZJ) == null) {
                return null;
            }
            otherImUid = serverRoom.getOtherImUid(jLIZJ);
        }
        if (otherImUid == null) {
            return null;
        }
        return C1723450uqC.LIZ().LJII(C1754620veT.LIZIZ(otherImUid.longValue()));
    }

    public final void LJI() {
        if (XQContextImpl.LJIIIIZZ().getCurrentActivity() != null) {
            PlatformAbility.LIZIZ.getXrtcAwemeService().LJIIJ(MapsKt__MapsKt.hashMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "im_chat"), TuplesKt.to("cert_app_id", String.valueOf(C1740710vI2.LIZ())), TuplesKt.to("flow", "webcast_common")), new ALambdaS914S0100000_30(this, 1178));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1442705e2 LIZJ() {
        /*
            Method dump skipped, instructions count: 713
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.utils.SafeNotifyContext.LIZJ():X.05e2");
    }

    public final void LJFF(String str, Pair<String, String>... pairArr) {
        EventMapBuilder eventMapBuilderLIZ = LIZ();
        for (Pair<String, String> pair : pairArr) {
            eventMapBuilderLIZ.appendParam(pair.getFirst(), pair.getSecond());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderLIZ.builder(), "com.bytedance.android.xr.utils.SafeNotifyContext", "com.bytedance.android.xr.utils.SafeNotifyContext", "logDialogAction", "(Ljava/lang/String;[Lkotlin/Pair;)V", "0");
    }

    public final void LJ(String str, Pair<String, String>... pairArr) {
        EventMapBuilder eventMapBuilderLIZ = LIZ();
        Integer num = this.LJII;
        if (num != null) {
            if (num.intValue() == 10008) {
                eventMapBuilderLIZ.appendParam("from_user_type", "verified_18-");
                eventMapBuilderLIZ.appendParam("to_user_type", "high_risk");
            } else if (num.intValue() == 10011) {
                eventMapBuilderLIZ.appendParam("from_user_type", "high_risk");
                eventMapBuilderLIZ.appendParam("to_user_type", "verified_18-");
            }
        }
        for (Pair<String, String> pair : pairArr) {
            eventMapBuilderLIZ.appendParam(pair.getFirst(), pair.getSecond());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderLIZ.builder(), "com.bytedance.android.xr.utils.SafeNotifyContext", "com.bytedance.android.xr.utils.SafeNotifyContext", "logBlockDialogAction", "(Ljava/lang/String;[Lkotlin/Pair;)V", "0");
    }

    public SafeNotifyContext(List uids, RoomRole role, String chatType, String mediaType, String hostStatus, C2387131IQa dialogInfo, String strategyName, Integer num, XrRoomInfo xrRoomInfo, Function0 function0, Function0 function02, Function0 function03, int i) {
        num = (i & 128) != 0 ? null : num;
        xrRoomInfo = (i & 256) != 0 ? null : xrRoomInfo;
        function0 = (i & 512) != 0 ? null : function0;
        function02 = (i & 1024) != 0 ? null : function02;
        function03 = (i & 2048) != 0 ? null : function03;
        Intrinsics.checkNotNullParameter(uids, "uids");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(hostStatus, "hostStatus");
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        this.LIZ = uids;
        this.LIZIZ = role;
        this.LIZJ = chatType;
        this.LIZLLL = mediaType;
        this.LJ = hostStatus;
        this.LJFF = dialogInfo;
        this.LJI = strategyName;
        this.LJII = num;
        this.LJIIIIZZ = xrRoomInfo;
        this.LJIIIZ = function0;
        this.LJIIJ = function02;
        this.LJIIJJI = function03;
        this.LJIIL = "";
    }
}
