package com.bytedance.android.xr.group.room;

import X.AbstractC1814990xDq;
import X.C1814360xCp;
import X.C1814420xCv;
import X.C1814710xDO;
import X.C1816600xGR;
import X.C1817110xHG;
import X.C1817510xHu;
import X.C1817750xII;
import X.C1817820xIP;
import X.C1819650xLM;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1824690xTU;
import X.C1824720xTX;
import X.C419701dQ;
import X.InterfaceC1811220x7l;
import X.InterfaceC1814370xCq;
import X.InterfaceC1817170xHM;
import X.InterfaceC1818500xJV;
import X.InterfaceC1819490xL6;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.SystemClock;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.StartCallPointer;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.entrance.XrtcLaunchHelper;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.event.XrBizType;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.VoipStartFailedReason;
import com.bytedance.android.xr.impl.preload.XrtcPreloadHelper;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi;
import com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.android.xr.xrsdk_api.model.BizType;
import com.bytedance.android.xr.xrsdk_api.model.Call;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.ExternalInitInfo;
import com.bytedance.android.xr.xrsdk_api.model.InitState;
import com.bytedance.android.xr.xrsdk_api.model.Participant;
import com.bytedance.android.xr.xrsdk_api.model.PutVoipRequest;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrsdk.api.model.XrFromPage;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.android.xrtc.host.XrtcHostServiceImpl;
import com.bytedance.android.xrtc.host.XrtcImProxyImpl;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS155S0400000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class VoipRoomCore {
    public static final /* synthetic */ int LJII = 0;
    public final InterfaceC1818500xJV LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;
    public volatile boolean LJFF;
    public final C1814710xDO LJI;

    public final XrRoomInfo LJI() {
        return this.LIZ.getRoomInfo();
    }

    public final IXrAppEnvApi LIZLLL() {
        return (IXrAppEnvApi) this.LIZIZ.getValue();
    }

    public final void LJIILLIIL() {
        if (this.LJ) {
            return;
        }
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        C1814710xDO callback = this.LJI;
        Intrinsics.checkNotNullParameter(callback, "callback");
        VoipRoomInfoManager voipRoomInfoManager = C1817110xHG.LIZIZ;
        voipRoomInfoManager.getClass();
        voipRoomInfoManager.LIZLLL.add(callback);
        this.LJ = true;
    }

    public static JsonObject LJFF() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("rtc_room_ab", null);
        jsonObject.add("voip_room_ab", XrtcHostServiceImpl.LJIJJLI().LJIIL());
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRoomAB ");
        sb.append(jsonObject);
        C1822560xQ3.LIZLLL(xrRtcLogger, "VoipRoomCore", StringBuilderCache.release(sb), null, 4);
        return jsonObject;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0xDO] */
    public VoipRoomCore(C1817820xIP roomCallback) {
        Intrinsics.checkNotNullParameter(roomCallback, "roomCallback");
        this.LIZ = roomCallback;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(151));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(152));
        this.LJI = new InterfaceC1817170xHM() { // from class: X.0xDO
            /* JADX WARN: Removed duplicated region for block: B:67:0x0151  */
            @Override // X.InterfaceC1817170xHM
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final synchronized void LIZ(com.bytedance.android.xr.group.room.XrRoomInfo r15, com.bytedance.android.xr.group.room.RoomUpdateReason r16) {
                /*
                    Method dump skipped, instructions count: 352
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1814710xDO.LIZ(com.bytedance.android.xr.group.room.XrRoomInfo, com.bytedance.android.xr.group.room.RoomUpdateReason):void");
            }

            /* JADX WARN: Code restructure failed: missing block: B:62:0x018a, code lost:
            
                if (r2.intValue() == r1) goto L55;
             */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0172  */
            @Override // X.InterfaceC1817170xHM
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(com.bytedance.android.xr.group.room.XrRoomInfo r12, com.bytedance.android.xr.group.room.RoomUpdateReason r13) {
                /*
                    Method dump skipped, instructions count: 419
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1814710xDO.LIZIZ(com.bytedance.android.xr.group.room.XrRoomInfo, com.bytedance.android.xr.group.room.RoomUpdateReason):void");
            }
        };
    }

    public static boolean LJIIL(Object obj) {
        if (obj instanceof AwemeCallExtraParam) {
            AwemeCallExtraParam awemeCallExtraParam = (AwemeCallExtraParam) obj;
            if (Intrinsics.areEqual(awemeCallExtraParam.getEnterFrom(), "flower") || Intrinsics.areEqual(awemeCallExtraParam.getEnterFrom(), "flower_fire")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJIILL(VoipRoomCore voipRoomCore) {
        voipRoomCore.getClass();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preInitLiveCoreAndInitRtcEngine, enablePreInitRtcEngine = ");
        sb.append(C419701dQ.LIZ());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XRtcLiveCore", StringBuilderCache.release(sb), 1);
        if (C419701dQ.LIZ()) {
            C1822620xQ9.LIZJ(new ALambdaS867S0100000_36(voipRoomCore, 182));
            voipRoomCore.LIZJ(false);
        }
    }

    public final boolean LIZ(XrRoomInfo xrRoomInfo) {
        String roomId;
        ServerRoom serverRoom;
        if (xrRoomInfo != null && LJI() != null) {
            ServerRoom serverRoom2 = xrRoomInfo.LIZJ;
            String roomId2 = null;
            if (serverRoom2 != null) {
                roomId = serverRoom2.getRoomId();
            } else {
                roomId = null;
            }
            XrRoomInfo xrRoomInfoLJI = LJI();
            if (xrRoomInfoLJI != null && (serverRoom = xrRoomInfoLJI.LIZJ) != null) {
                roomId2 = serverRoom.getRoomId();
            }
            if (Intrinsics.areEqual(roomId, roomId2)) {
                return false;
            }
        }
        C1824720xTX<InterfaceC1814370xCq> c1824720xTX = C1814360xCp.LIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        C1814360xCp.LJ(C1817510xHu.LIZIZ());
        return true;
    }

    public final void LIZJ(boolean z) {
        if (!C419701dQ.LIZ()) {
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XRtcLiveCore", "checkReleaseLiveCore, enablePreInitRtcEngine = false", 1);
        } else if (z) {
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XRtcLiveCore", "checkReleaseLiveCore, release now", 1);
            XRLiveCoreController.a.LJIIJ();
        } else {
            C1822620xQ9.LJFF(2000L, new ALambdaS867S0100000_36(this, 181));
        }
    }

    public final void LJIIZILJ(XrRoomInfo xrRoomInfo) {
        XrRoomInfo xrRoomInfoLJI = LJI();
        this.LIZ.LIZ(xrRoomInfo);
        if (xrRoomInfo != null && !Intrinsics.areEqual(xrRoomInfo, xrRoomInfoLJI)) {
            InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
            InterfaceC1811220x7l interfaceC1811220x7l = (InterfaceC1811220x7l) XrHostUtils.LIZLLL.getValue();
            if (interfaceC1811220x7l != null) {
                interfaceC1811220x7l.LIZ();
            }
        }
    }

    public static String LJII(List list) {
        String strValueOf;
        int size = list.size();
        String strRelease = "";
        for (int i = 0; i < size; i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            if (i < list.size() - 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(((Number) list.get(i)).longValue());
                sb2.append(", ");
                strValueOf = StringBuilderCache.release(sb2);
            } else {
                strValueOf = String.valueOf(((Number) list.get(i)).longValue());
            }
            sb.append(strValueOf);
            strRelease = StringBuilderCache.release(sb);
        }
        return strRelease;
    }

    public static void LJIILIIL(StartCallPointer startCallPointer) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("call_type", startCallPointer.getCallType());
        if (startCallPointer.getDurationPluginCheck() > 0) {
            eventMapBuilderNewBuilder.appendParam("duration_plugin", startCallPointer.getDurationPluginCheck());
        }
        if (startCallPointer.getDurationPreCheck() > 0) {
            eventMapBuilderNewBuilder.appendParam("duration_pre_check", startCallPointer.getDurationPreCheck());
        }
        if (startCallPointer.getDurationQuestParamsParse() > 0) {
            eventMapBuilderNewBuilder.appendParam("duration_quest_params_parse", startCallPointer.getDurationQuestParamsParse());
        }
        if (startCallPointer.getDurationUserQuery() > 0) {
            eventMapBuilderNewBuilder.appendParam("duration_user_query", startCallPointer.getDurationUserQuery());
        }
        if (startCallPointer.getDurationNetwork() > 0) {
            eventMapBuilderNewBuilder.appendParam("duration_network", startCallPointer.getDurationNetwork());
        }
        if (startCallPointer.getDurationResponseParamsPars() > 0) {
            eventMapBuilderNewBuilder.appendParam("duration_response_params_parse", startCallPointer.getDurationResponseParamsPars());
        }
        if (startCallPointer.getDurationTotal() > 0) {
            eventMapBuilderNewBuilder.appendParam("duration_total", startCallPointer.getDurationTotal());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_xr_start_call_cast_time", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.group.room.VoipRoomCore", "com.bytedance.android.xr.group.room.VoipRoomCore", "mobStartAvCall", "(Lcom/bd/im/model/xr/StartCallPointer;)V", "0");
    }

    public static void LJIIJ(C1824690xTU c1824690xTU, Function1 function1) {
        try {
            String asString = ((JsonObject) GsonUtil.fromJson(c1824690xTU.LJFF, JsonObject.class)).get("decision_conf").getAsString();
            XrtcImProxyImpl xrtcImProxyImplLJIIIZ = XrtcHostServiceImpl.LJIJJLI().LJIIIZ();
            if (xrtcImProxyImplLJIIIZ != null) {
                Intrinsics.checkNotNull(asString);
                xrtcImProxyImplLJIIIZ.LJJJIL(asString, function1);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.gr.r.voi12", "htwi1ver", "java/lang/Exception", ProfileManager.VERSION);
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            XrRtcLogger.LIZ.LJFF("VoipRoomCore", null, e);
        }
    }

    public static boolean LJIIJJI(XrRoomInfo xrRoomInfo, XrRoomInfo xrRoomInfo2) {
        ServerRoom serverRoom = xrRoomInfo.LIZJ;
        ServerRoom serverRoom2 = xrRoomInfo2.LIZJ;
        if (serverRoom != null && serverRoom2 != null) {
            if (Intrinsics.areEqual(serverRoom.getRoomId(), serverRoom2.getRoomId())) {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "VoipRoomCore", "isCallEachOther false roomId equal", 1);
                return false;
            }
            Integer callType = serverRoom.getCallType();
            CallType callType2 = CallType.Call_TYPE_1V1;
            int value = callType2.getValue();
            if (callType != null && callType.intValue() == value) {
                Integer callType3 = serverRoom2.getCallType();
                int value2 = callType2.getValue();
                if (callType3 != null && callType3.intValue() == value2) {
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isCallEachOther uid1=");
                    sb.append(serverRoom.getToImUid());
                    sb.append(", uid2=");
                    sb.append(serverRoom2.getFromImUid());
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomCore", StringBuilderCache.release(sb), 1);
                    return Intrinsics.areEqual(serverRoom.getToImUid(), serverRoom2.getFromImUid());
                }
            }
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isCallEachOther false CallType， oldRoom=");
            sb2.append(serverRoom.getCallType());
            sb2.append(", newRoom=");
            sb2.append(serverRoom2.getCallType());
            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "VoipRoomCore", StringBuilderCache.release(sb2), 1);
            return false;
        }
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "VoipRoomCore", "isCallEachOther false room = null", 1);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.bytedance.android.xr.group.room.XrRoomInfo r19, com.bytedance.android.xr.group.room.XrRoomInfo r20) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.group.room.VoipRoomCore.LJIIIIZZ(com.bytedance.android.xr.group.room.XrRoomInfo, com.bytedance.android.xr.group.room.XrRoomInfo):void");
    }

    public static XrMediaType LJ(Object obj, boolean z, Integer num) {
        if (num == null) {
            if (obj instanceof AwemeCallExtraParam) {
                num = ((AwemeCallExtraParam) obj).getCameraOffStatus();
            } else {
                num = null;
            }
        }
        if (z) {
            return XrMediaType.CO_PLAY_GAME;
        }
        if (num != null && num.intValue() == 1) {
            return XrMediaType.AUDIO;
        }
        return XrMediaType.VIDEO;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(com.bytedance.android.xr.group.room.XrRoomInfo r18, com.bytedance.android.xr.group.room.RoomUpdateReason r19, java.lang.Boolean r20) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.group.room.VoipRoomCore.LJIILJJIL(com.bytedance.android.xr.group.room.XrRoomInfo, com.bytedance.android.xr.group.room.RoomUpdateReason, java.lang.Boolean):void");
    }

    public final void LJIIIZ(XrRoomInfo xrRoomInfo, XrRoomInfo xrRoomInfo2, RoomUpdateReason roomUpdateReason, Boolean bool) {
        AbstractC1814990xDq abstractC1814990xDq;
        if (xrRoomInfo != null && (abstractC1814990xDq = xrRoomInfo.LJJIIZ) != null && abstractC1814990xDq.LJIIIZ()) {
            C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.CANCELLED.getValue()), "211", "wait_to_close_when_handle", 3);
            AbstractC1814990xDq abstractC1814990xDq2 = xrRoomInfo.LJJIIZ;
            if (abstractC1814990xDq2 != null) {
                abstractC1814990xDq2.LIZIZ(c1814420xCv);
            }
            C1822620xQ9.LJFF(2000L, new ALambdaS155S0400000_36(this, xrRoomInfo2, roomUpdateReason, bool, 7));
            return;
        }
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            LJIIZILJ(xrRoomInfo2);
            XrFeedShareSceneManager.LJJIL(XrFeedShareSceneManager.a, xrRoomInfo2);
        }
        if (roomUpdateReason != RoomUpdateReason.PUSH && roomUpdateReason != RoomUpdateReason.HTTP) {
            LJIILJJIL(xrRoomInfo2, roomUpdateReason, bool);
        }
        boolean z = !xrRoomInfo2.LJ();
        xrRoomInfo2.LJJJJL(z);
        xrRoomInfo2.LJIIIZ().LJIIJ(0, "VoipRoomCore handleNewRoomCreate", z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.lang.String] */
    public static void LIZIZ(final Long l, List list, Call call, Long l2) {
        String string;
        String strRelease;
        List<Participant> participants;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                string = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                long jLongValue = ((Number) ((Pair) next).getFirst()).longValue();
                if (call != null && (participants = call.getParticipants()) != null) {
                    Iterator<T> it2 = participants.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (((Participant) next2).getIm_user_id() == jLongValue) {
                            if (next2 == null) {
                            }
                        }
                    }
                }
                arrayList.add(next);
            }
            if (!arrayList.isEmpty()) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    String str = (String) ((Pair) it3.next()).getSecond();
                    if (str != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((String) objectRef.element);
                        if (((CharSequence) objectRef.element).length() == 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("邀请");
                            sb2.append(str);
                            strRelease = StringBuilderCache.release(sb2);
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append((char) 65292);
                            sb3.append(str);
                            strRelease = StringBuilderCache.release(sb3);
                        }
                        sb.append(strRelease);
                        objectRef.element = StringBuilderCache.release(sb);
                    }
                }
                if (((CharSequence) objectRef.element).length() > 0) {
                    objectRef.element = ((String) objectRef.element) + "失败";
                    if (l2 == null) {
                        XrToast xrToast = XrToast.a;
                        if (l != null) {
                            string = l.toString();
                        }
                        String str2 = (String) objectRef.element;
                        ToastType toastType = ToastType.TYPE_SHOW_GLOBAL;
                        xrToast.getClass();
                        XrToast.LIZJ(string, str2, toastType, null);
                        return;
                    }
                    XQContext.INSTANCE.getMainHandler().postDelayed(new Runnable() { // from class: X.0xIK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String string2;
                            XrToast xrToast2 = XrToast.a;
                            Long l3 = l;
                            if (l3 != null) {
                                string2 = l3.toString();
                            } else {
                                string2 = null;
                            }
                            String str3 = objectRef.element;
                            ToastType toastType2 = ToastType.TYPE_SHOW_GLOBAL;
                            xrToast2.getClass();
                            XrToast.LIZJ(string2, str3, toastType2, null);
                        }
                    }, l2.longValue());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(final java.lang.Long r21, final java.util.List<kotlin.Pair<java.lang.Long, java.lang.String>> r22, final java.lang.Object r23, final kotlin.jvm.functions.Function0<kotlin.Unit> r24, final java.lang.Integer[] r25) {
        /*
            r20 = this;
            r9 = r23
            java.lang.String r0 = "uidList"
            r14 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "immunityErrorCode"
            r3 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.xr.log.XrRtcLogger r4 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startAvCall, has activity = "
            r1.append(r0)
            com.bytedance.android.xrsdk.api.host.context.IXQContextApi r0 = com.bytedance.android.xrtc.host.context.XQContextImpl.LJIIIIZZ()
            android.app.Activity r0 = r0.getCurrentActivity()
            r5 = 1
            if (r0 == 0) goto Lb9
            r0 = 1
        L27:
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 0
            java.lang.String r0 = "VoipRoomCore"
            X.C1822560xQ3.LIZLLL(r4, r1, r0, r2, r5)
            boolean r2 = r9 instanceof com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam
            if (r2 == 0) goto Lb6
            r0 = r9
            com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam r0 = (com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam) r0
            java.lang.Integer r15 = r0.getCameraOffStatus()
            r0 = r9
            com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam r0 = (com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam) r0
            com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam$GameCallParams r0 = r0.getGameCallParams()
            if (r0 == 0) goto Lb7
            boolean r0 = r0.isGameCall()
            if (r0 != r5) goto Lb7
            r10 = 1
        L4f:
            com.bytedance.android.xr.event.XrBizType r16 = com.bytedance.android.xr.event.XrBizType.NORMAL
            com.bytedance.android.xrsdk.api.model.XrMediaType r1 = LJ(r9, r10, r1)
            com.bytedance.android.xrsdk.api.model.XrFromPage r12 = com.bytedance.android.xrsdk.api.model.XrFromPage.GROUP
            com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall$permissionCallback$1 r8 = new com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall$permissionCallback$1
            r8 = r8
            r19 = r24
            r13 = r21
            r11 = r20
            r18 = r1
            r17 = r3
            r8.<init>()
            com.bytedance.android.xrsdk.api.host.context.IXQContextApi r0 = com.bytedance.android.xrtc.host.context.XQContextImpl.LJIIIIZZ()
            android.app.Activity r7 = r0.getCurrentActivity()
            if (r7 == 0) goto Lad
            if (r2 == 0) goto Lb2
            com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam r9 = (com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam) r9
            java.lang.Integer r6 = r9.getCameraOffStatus()
            if (r6 == 0) goto Lb3
            int r0 = r6.intValue()
            if (r0 != r5) goto Lb3
            java.lang.String[] r4 = com.bytedance.android.xr.business.config.RtcConfig.LJI
        L83:
            com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi r3 = r11.LIZLLL()
            com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall$1$1 r2 = new com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall$1$1
            r2.<init>()
            com.bytedance.android.xferrari.context.XQContext r0 = com.bytedance.android.xferrari.context.XQContext.INSTANCE
            android.content.Context r0 = r0.getContextSecurity()
            android.content.res.Resources r1 = r0.getResources()
            if (r6 == 0) goto Lae
            int r0 = r6.intValue()
            if (r0 != r5) goto Lae
            r0 = 2131868482(0x7f11bb42, float:1.9371036E38)
        La1:
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r3.LJIIJJI(r7, r4, r2, r1)
        Lad:
            return
        Lae:
            r0 = 2131868497(0x7f11bb51, float:1.9371066E38)
            goto La1
        Lb2:
            r6 = 0
        Lb3:
            java.lang.String[] r4 = com.bytedance.android.xr.business.config.RtcConfig.LJFF
            goto L83
        Lb6:
            r15 = r1
        Lb7:
            r10 = 0
            goto L4f
        Lb9:
            r0 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.group.room.VoipRoomCore.LJIJ(java.lang.Long, java.util.List, java.lang.Object, kotlin.jvm.functions.Function0, java.lang.Integer[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(java.lang.Long r31, java.util.List<kotlin.Pair<java.lang.Long, java.lang.String>> r32, java.lang.Object r33, java.lang.String r34, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r35, java.lang.Integer[] r36) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.group.room.VoipRoomCore.LJIL(java.lang.Long, java.util.List, java.lang.Object, java.lang.String, kotlin.jvm.functions.Function1, java.lang.Integer[]):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, com.bytedance.android.xr.event.XrBizType] */
    public final void LJIJI(final String str, final Long l, final int i, final VoipType type, final Object obj, final Function0<Unit> function0, final Integer[] immunityErrorCode) {
        Object obj2;
        final boolean z;
        String[] strArr;
        int i2;
        AwemeCallExtraParam awemeCallExtraParam;
        AwemeCallExtraParam.CustomerCallParams customerCallParams;
        T t2;
        AwemeCallExtraParam.GameCallParams gameCallParams;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(immunityErrorCode, "immunityErrorCode");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoipRoomCore startAvCall1v1, currentValidActivity=");
        sb.append(XQContextImpl.LJIIIIZZ().LJ());
        sb.append(",extraParam=");
        boolean z2 = obj instanceof AwemeCallExtraParam;
        if (z2) {
            obj2 = obj;
        } else {
            obj2 = null;
        }
        sb.append(obj2);
        sb.append(",trace=");
        sb.append(Log.getStackTraceString(new Throwable()));
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomCore", StringBuilderCache.release(sb), 1);
        if (z2 && (gameCallParams = ((AwemeCallExtraParam) obj).getGameCallParams()) != null && gameCallParams.isGameCall()) {
            z = true;
        } else {
            z = false;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = XrBizType.NORMAL;
        if (z2 && (awemeCallExtraParam = (AwemeCallExtraParam) obj) != null && (customerCallParams = awemeCallExtraParam.getCustomerCallParams()) != null) {
            if (customerCallParams.isKefuCallV2Entrance()) {
                t2 = XrBizType.KEFU_2;
            } else {
                t2 = XrBizType.KEFU;
            }
            objectRef.element = t2;
        }
        final XrMediaType xrMediaTypeLJ = LJ(obj, z, Integer.valueOf(i));
        final XrFromPage xrFromPage = XrFromPage.PERSONAL;
        final Function0<Unit> function02 = new Function0<Unit>() { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall1v1$permissionCallback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                StartCallPointer startCallPointer;
                int autoStickerPanel;
                String str2;
                Long lValueOf;
                ExternalInitInfo externalInitInfo;
                String strLJII;
                String str3;
                String str4;
                AwemeCallExtraParam.ApplyEffectParams effectParams;
                AwemeCallExtraParam awemeCallExtraParam2;
                Object obj3 = obj;
                String extra = null;
                if (!(obj3 instanceof AwemeCallExtraParam) || (awemeCallExtraParam2 = (AwemeCallExtraParam) obj3) == null || (startCallPointer = awemeCallExtraParam2.getCallPointer()) == null) {
                    startCallPointer = new StartCallPointer();
                }
                long jCalCulateRecordTime = startCallPointer.calCulateRecordTime();
                Object obj4 = obj;
                if ((obj4 instanceof AwemeCallExtraParam) && (effectParams = ((AwemeCallExtraParam) obj4).getEffectParams()) != null) {
                    autoStickerPanel = effectParams.getAutoStickerPanel();
                } else {
                    autoStickerPanel = 0;
                }
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (AvCallFrequencyChecker.LIZ(string, true)) {
                    JSONObject jSONObject = new JSONObject();
                    if (z) {
                        str2 = "2";
                    } else {
                        str2 = "0";
                    }
                    jSONObject.put("r:voip_entrance", str2);
                    this.getClass();
                    jSONObject.put("r:ab_param", VoipRoomCore.LJFF());
                    jSONObject.put("r:from_page", xrFromPage.getValue());
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    String string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    int value = type.getValue();
                    long jLIZJ = XrUserManager.LIZJ();
                    if (z) {
                        lValueOf = Long.valueOf(BizType.EFFECT_GAME.getType());
                    } else {
                        lValueOf = null;
                    }
                    InitState initState = new InitState(autoStickerPanel, 0);
                    Object obj5 = obj;
                    if ((obj5 instanceof AwemeCallExtraParam) && ((AwemeCallExtraParam) obj5).getBizId() != null && ((AwemeCallExtraParam) obj).getCustomerCallParams() != null) {
                        Integer bizId = ((AwemeCallExtraParam) obj).getBizId();
                        Intrinsics.checkNotNull(bizId);
                        int iIntValue = bizId.intValue();
                        AwemeCallExtraParam.CustomerCallParams customerCallParams2 = ((AwemeCallExtraParam) obj).getCustomerCallParams();
                        if (customerCallParams2 != null) {
                            extra = customerCallParams2.getExtra();
                        }
                        externalInitInfo = new ExternalInitInfo(iIntValue, extra);
                    } else {
                        externalInitInfo = null;
                    }
                    Long lValueOf2 = Long.valueOf(jLIZJ);
                    Long l2 = l;
                    PutVoipRequest putVoipRequest = new PutVoipRequest(string2, value, lValueOf2, l2, l2, i, initState, lValueOf, externalInitInfo, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, false, null, null);
                    putVoipRequest.setConfirmed_code(immunityErrorCode);
                    XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                    XrBizType xrBizType = objectRef.element;
                    Long l3 = l;
                    if (l3 == null) {
                        strLJII = "";
                    } else {
                        VoipRoomCore voipRoomCore = this;
                        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(l3);
                        voipRoomCore.getClass();
                        strLJII = VoipRoomCore.LJII(arrayListArrayListOf);
                    }
                    String str5 = str;
                    String strLJI = XrRtcMonitorHelper.LJI(Integer.valueOf(CallType.Call_TYPE_1V1.getValue()));
                    if (type == VoipType.VOIP_TYPE_AUDIO) {
                        str3 = "audio";
                    } else if (i == 1) {
                        str3 = "new_audio";
                    } else {
                        str3 = UGCMonitor.TYPE_VIDEO;
                    }
                    VoipRoomCore voipRoomCore2 = this;
                    Object obj6 = obj;
                    voipRoomCore2.getClass();
                    if (VoipRoomCore.LJIIL(obj6)) {
                        str4 = "caller_flower";
                    } else {
                        str4 = "caller";
                    }
                    XrRtcMonitorHelper.LJJIJIIJI(xrBizType, strLJII, str5, strLJI, str3, str4);
                    this.LJIILLIIL();
                    VoipRoomCore$startAvCall1v1$permissionCallback$1$callback$1 voipRoomCore$startAvCall1v1$permissionCallback$1$callback$1 = new VoipRoomCore$startAvCall1v1$permissionCallback$1$callback$1(startCallPointer, System.currentTimeMillis(), xrMediaTypeLJ, xrFromPage, string, objectRef, this, obj, z, l, str, type, i, function0, immunityErrorCode);
                    startCallPointer.setDurationQuestParamsParse(startCallPointer.calCulateRecordTime() - jCalCulateRecordTime);
                    C1816600xGR.LIZJ(putVoipRequest, voipRoomCore$startAvCall1v1$permissionCallback$1$callback$1);
                    Object obj7 = obj;
                    if (!(obj7 instanceof AwemeCallExtraParam) || ((AwemeCallExtraParam) obj7).getBizId() == null || ((AwemeCallExtraParam) obj).getCustomerCallParams() == null) {
                        VoipRoomCore.LJIILL(this);
                    }
                    XrtcPreloadHelper.LIZIZ();
                } else {
                    C1817750xII.LIZIZ("/im/voip/put/v2/", xrMediaTypeLJ, xrFromPage.getValue(), VoipStartFailedReason.BLOCK_BY_CHECK_FREQUENCY);
                }
                return Unit.INSTANCE;
            }
        };
        Activity activityLJ = XQContextImpl.LJIIIIZZ().LJ();
        if (activityLJ != null) {
            VoipType voipType = VoipType.VOIP_TYPE_VIDEO;
            if (type == voipType && i != 1) {
                strArr = RtcConfig.LJFF;
            } else {
                strArr = RtcConfig.LJI;
            }
            IXrAppEnvApi iXrAppEnvApiLIZLLL = LIZLLL();
            PermissionRequestCallback permissionRequestCallback = new PermissionRequestCallback() { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall1v1$2$1
                @Override // com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback
                public void onGranted() {
                    super.onGranted();
                    function02.invoke();
                }

                @Override // com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback
                public void onDenied() {
                    super.onDenied();
                    C1817750xII.LIZIZ("/im/voip/put/v2/", xrMediaTypeLJ, xrFromPage.getValue(), VoipStartFailedReason.NO_PERMISSION);
                }
            };
            Resources resources = XQContext.INSTANCE.getContextSecurity().getResources();
            if (type == voipType && i != 1) {
                i2 = R.string.__res_0x7f11bb51;
            } else {
                i2 = R.string.__res_0x7f11bb42;
            }
            String string = resources.getString(i2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iXrAppEnvApiLIZLLL.LJIIJJI(activityLJ, strArr, permissionRequestCallback, string);
        }
    }

    public static void LJIJJLI(VoipRoomCore voipRoomCore, String enterFrom, boolean z, boolean z2, boolean z3, Integer num, boolean z4, boolean z5, String str, int i, int i2) {
        Integer callType;
        Long lValueOf;
        String onlineStatus;
        Integer onlineDot;
        Long lValueOf2;
        XrEvnModel xrEvnModel;
        ServerRoom serverRoom;
        String callId;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        ServerRoom serverRoom2;
        String callId2;
        ServerRoom serverRoom3;
        Integer callType2;
        ServerRoom serverRoom4;
        boolean z6 = z;
        boolean z7 = z3;
        boolean z8 = z5;
        boolean z9 = z4;
        int i3 = i;
        String str2 = str;
        if ((i2 & 4) != 0) {
            z6 = false;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        if ((i2 & 16) != 0) {
            z7 = false;
        }
        if ((i2 & 32) != 0) {
            num = 1;
        }
        if ((i2 & 64) != 0) {
            z9 = false;
        }
        if ((i2 & 512) != 0) {
            z8 = false;
        }
        if ((i2 & 2048) != 0) {
            str2 = null;
        }
        if ((i2 & 4096) != 0) {
            i3 = 0;
        }
        voipRoomCore.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        XrRoomInfo xrRoomInfoLJI = voipRoomCore.LJI();
        if (xrRoomInfoLJI == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(enterFrom);
            sb.append('-');
            sb.append("isFix");
            C1819650xLM.LIZ("info_null_when_start", StringBuilderCache.release(sb), true);
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startAvCallActivity. ");
        if (xrRoomInfoLJI != null && (serverRoom4 = xrRoomInfoLJI.LIZJ) != null) {
            callType = serverRoom4.getCallType();
        } else {
            callType = null;
        }
        sb2.append(callType);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomCore", StringBuilderCache.release(sb2), 1);
        IXrAppEnvApi iXrAppEnvApiLIZLLL = voipRoomCore.LIZLLL();
        if (xrRoomInfoLJI != null && (serverRoom3 = xrRoomInfoLJI.LIZJ) != null && (callType2 = serverRoom3.getCallType()) != null) {
            callType2.intValue();
        } else {
            CallType.Call_TYPE_NOT_USED.getValue();
        }
        Class clsLJIIL = iXrAppEnvApiLIZLLL.LJIIL();
        if (clsLJIIL != null) {
            XQContext xQContext = XQContext.INSTANCE;
            Intent intent = new Intent(xQContext.getContextSecurity(), (Class<?>) clsLJIIL);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (xrRoomInfoLJI != null && (serverRoom2 = xrRoomInfoLJI.LIZJ) != null && (callId2 = serverRoom2.getCallId()) != null) {
                lValueOf = Long.valueOf(Long.parseLong(callId2));
            } else {
                lValueOf = null;
            }
            intent.putExtra("call_id", lValueOf);
            if (xrRoomInfoLJI != null && (xrEvnModel3 = xrRoomInfoLJI.LJI) != null) {
                onlineStatus = xrEvnModel3.getOnlineStatus();
            } else {
                onlineStatus = null;
            }
            intent.putExtra("online_status", onlineStatus);
            if (xrRoomInfoLJI != null && (xrEvnModel2 = xrRoomInfoLJI.LJI) != null) {
                onlineDot = xrEvnModel2.getOnlineDot();
            } else {
                onlineDot = null;
            }
            intent.putExtra("online_dot", onlineDot);
            intent.putExtra("av_enter_from", "chat");
            intent.putExtra("av_call_from_window", false);
            intent.putExtra("push", false);
            intent.putExtra("kefu_call_uuid_v2", str2);
            intent.putExtra("start_call_millis", jElapsedRealtime);
            XrFeedShareSceneManager.a.getClass();
            intent.putExtra("feed_share_room", XrFeedShareSceneManager.LJJI());
            intent.putExtra("av_call_from_feed_share", z6);
            intent.putExtra("is_switch_to_av_call", z7);
            intent.putExtra("screen_orientation", i3);
            intent.putExtra("can_anim", z8);
            intent.putExtra("enable_calling_preview", false);
            if (!(xQContext.getContextSecurity() instanceof Activity)) {
                intent.addFlags(268435456);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("startAvCallActivity. callId = ");
            if (xrRoomInfoLJI != null && (serverRoom = xrRoomInfoLJI.LIZJ) != null && (callId = serverRoom.getCallId()) != null) {
                lValueOf2 = Long.valueOf(Long.parseLong(callId));
            } else {
                lValueOf2 = null;
            }
            sb3.append(lValueOf2);
            sb3.append(" tokenID = ");
            sb3.append((String) null);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomCore", StringBuilderCache.release(sb3), 1);
            if (str2 == null && !z6 && !z2 && ((xrRoomInfoLJI == null || (xrEvnModel = xrRoomInfoLJI.LJI) == null || !xrEvnModel.isInitGameCall()) && num != null)) {
                num.intValue();
            }
            XrtcLaunchHelper.LIZIZ(intent, xrRoomInfoLJI, z9);
        }
    }
}
