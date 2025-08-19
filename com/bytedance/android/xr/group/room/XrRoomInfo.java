package com.bytedance.android.xr.group.room;

import X.AbstractC1814990xDq;
import X.C1723450uqC;
import X.C1814230xCc;
import X.C1814390xCs;
import X.C1814670xDK;
import X.C1814720xDP;
import X.C1814930xDk;
import X.C1816690xGa;
import X.C1816810xGm;
import X.C1816820xGn;
import X.C1816900xGv;
import X.C1816930xGy;
import X.C1816960xH1;
import X.C1817210xHQ;
import X.C1817220xHR;
import X.C1817340xHd;
import X.C1817500xHt;
import X.C1817870xIU;
import X.C1817880xIV;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1823820xS5;
import X.C1823920xSF;
import X.C20433414qf;
import X.InterfaceC1813980xCD;
import X.InterfaceC1814400xCt;
import X.InterfaceC1814580xDB;
import X.InterfaceC1815330xEO;
import X.InterfaceC1816770xGi;
import X.InterfaceC1816800xGl;
import X.InterfaceC1816840xGp;
import X.InterfaceC1817040xH9;
import X.InterfaceC1823580xRh;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.ab.XrAbnormalTerminalOptExp;
import com.bytedance.android.xr.business.ab.XrEnableToneRingExp;
import com.bytedance.android.xr.business.chat.controller.XrChatMsgController;
import com.bytedance.android.xr.business.chat.presenter.XrChatMsgPresenter;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.event.XrBizType;
import com.bytedance.android.xr.fusion.FusionFeatureManager;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.ringtone.XrRingToneInfo;
import com.bytedance.android.xr.ringtone.XrRingToneManager;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.EBizInfo;
import com.bytedance.android.xr.xrsdk_api.model.InitState;
import com.bytedance.android.xr.xrsdk_api.model.RingToneInfoData;
import com.bytedance.android.xr.xrsdk_api.model.RoomChatInfo;
import com.bytedance.android.xr.xrsdk_api.model.TraceInfo;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public abstract class XrRoomInfo implements InterfaceC1814400xCt {
    public static final /* synthetic */ int LJJJJL = 0;
    public RoomRole LIZ;
    public C1816930xGy LIZIZ;
    public ServerRoom LIZJ;
    public TraceInfo LIZLLL;
    public boolean LJ;
    public String LJFF;
    public final XrEvnModel LJI;
    public final XrRingToneInfo LJII;
    public final XrAbnormalTerminalOpt LJIIIIZZ;
    public XrBizType LJIIIZ;
    public C1817880xIV LJIIJ;
    public C1817210xHQ LJIIJJI;
    public Boolean LJIIL;
    public Boolean LJIILIIL;
    public Boolean LJIILJJIL;
    public Long LJIILL;
    public final String LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public final C1816690xGa LJIJI;
    public final C1817870xIU LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final RTCStreamOptOwner LJJI;
    public final XrNoFrameAutoTerminalOpt LJJIFFI;
    public final Lazy LJJII;
    public final Lazy LJJIII;
    public final Lazy LJJIIJ;
    public final C1816810xGm LJJIIJZLJL;
    public AbstractC1814990xDq LJJIIZ;
    public C1817220xHR LJJIIZI;
    public final C1823820xS5 LJJIJ;
    public final HashMap<String, VoipStatus> LJJIJIIJI;
    public final C1817340xHd LJJIJIIJIL;
    public int LJJIJIL;
    public volatile InterfaceC1815330xEO LJJIJL;
    public C1814670xDK LJJIJLIJ;
    public RoomState LJJIL;
    public RoomState LJJIZ;
    public final Lazy LJJJ;
    public final CopyOnWriteArrayList<InterfaceC1813980xCD> LJJJI;
    public final CopyOnWriteArrayList<InterfaceC1816770xGi> LJJJIL;
    public final CopyOnWriteArrayList<InterfaceC1816800xGl> LJJJJ;
    public List<Long> LJJJJI;
    public boolean LJJJJIZL;
    public boolean LJJJJJ;
    public final C1814230xCc LJJJJJL;

    public abstract void LIZIZ(RoomState roomState, Object obj);

    public abstract void LIZJ();

    public boolean LJ() {
        return false;
    }

    public void LJJJJL(boolean z) {
    }

    public abstract void LJJJJLI(ServerRoom serverRoom, RoomUpdateReason roomUpdateReason, C1816930xGy c1816930xGy);

    @Override // X.InterfaceC1814400xCt
    public final ServerRoom LIZ() {
        return this.LIZJ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0156, code lost:
    
        if (r3.a.LJIIIZ().LIZLLL() != false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0158, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02c3 A[LOOP:4: B:107:0x02bd->B:109:0x02c3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0315 A[LOOP:5: B:124:0x030f->B:126:0x0315, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0598 A[Catch: JSONException -> 0x05c2, TryCatch #0 {JSONException -> 0x05c2, blocks: (B:205:0x0586, B:207:0x0598, B:208:0x059f, B:210:0x05ad, B:212:0x05b5), top: B:422:0x0586 }] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x05ad A[Catch: JSONException -> 0x05c2, TryCatch #0 {JSONException -> 0x05c2, blocks: (B:205:0x0586, B:207:0x0598, B:208:0x059f, B:210:0x05ad, B:212:0x05b5), top: B:422:0x0586 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x05b5 A[Catch: JSONException -> 0x05c2, TryCatch #0 {JSONException -> 0x05c2, blocks: (B:205:0x0586, B:207:0x0598, B:208:0x059f, B:210:0x05ad, B:212:0x05b5), top: B:422:0x0586 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x07d8  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x08ae  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x08c1  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x09a7  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x09c2  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x09d4  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x09e9  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x09f2  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x09f5  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0a21 A[LOOP:11: B:382:0x0a1b->B:384:0x0a21, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0a38  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0a47  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0a53  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0a6c  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0a76  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0a8f  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0a99  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0ab3 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:490:0x05dd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x028d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.android.xr.chatroom.data.server.ServerRoom r29, com.bytedance.android.xr.chatroom.data.server.ServerRoom r30, com.bytedance.android.xr.group.room.RoomUpdateReason r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.group.room.XrRoomInfo.LIZLLL(com.bytedance.android.xr.chatroom.data.server.ServerRoom, com.bytedance.android.xr.chatroom.data.server.ServerRoom, com.bytedance.android.xr.group.room.RoomUpdateReason):void");
    }

    static {
        new Object() { // from class: X.0xGo
        };
    }

    public final String LJII() {
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        return XrRtcMonitorHelper.LIZIZ(this.LJJIZ);
    }

    public final XrCollectDeviceManager LJIIIZ() {
        return (XrCollectDeviceManager) this.LJJII.getValue();
    }

    public final ServerRoomParticipant LJIIJ() {
        return LJI(Long.valueOf(XrUserManager.LIZJ()));
    }

    public final FusionFeatureManager LJIIJJI() {
        return (FusionFeatureManager) this.LJIJJLI.getValue();
    }

    public final XrChatMsgPresenter LJIIL() {
        return (XrChatMsgPresenter) this.LJJ.getValue();
    }

    public final int LJIILJJIL() {
        List<ServerRoomParticipant> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            return listLJIILL.size();
        }
        return 0;
    }

    public final List<ServerRoomParticipant> LJIILL() {
        ServerRoom serverRoom = this.LIZJ;
        if (serverRoom != null) {
            return serverRoom.getParticipants();
        }
        return null;
    }

    public final String LJIIZILJ() {
        ServerRoom serverRoom = this.LIZJ;
        if (serverRoom != null) {
            return serverRoom.getRoomId();
        }
        return null;
    }

    public final C1816960xH1 LJIJ() {
        return (C1816960xH1) this.LJJJ.getValue();
    }

    public final XrMediaType LJIJJ() {
        XrMediaType startMediaType;
        ServerRoom serverRoom = this.LIZJ;
        if (serverRoom == null || (startMediaType = serverRoom.getStartMediaType()) == null) {
            return XrMediaType.INVALID;
        }
        return startMediaType;
    }

    public final XrGameSceneManager LJIJJLI() {
        return (XrGameSceneManager) this.LJIL.getValue();
    }

    public final boolean LJJ() {
        AbstractC1814990xDq abstractC1814990xDq = this.LJJIIZ;
        if (abstractC1814990xDq == null || !abstractC1814990xDq.LIZLLL()) {
            return false;
        }
        return true;
    }

    public final boolean LJJIFFI() {
        if (this.LIZ == RoomRole.CALLEE) {
            return true;
        }
        return false;
    }

    public final boolean LJJII() {
        AbstractC1814990xDq abstractC1814990xDq = this.LJJIIZ;
        if (abstractC1814990xDq == null || !abstractC1814990xDq.LJ()) {
            return false;
        }
        return true;
    }

    public final boolean LJJIII() {
        ServerRoom serverRoom = this.LIZJ;
        if (serverRoom != null) {
            return serverRoom.isCoPlayGame();
        }
        return false;
    }

    public final boolean LJJIIJ() {
        ServerRoom serverRoom = this.LIZJ;
        if (serverRoom != null) {
            return serverRoom.isCoPlayWatch();
        }
        return false;
    }

    public final boolean LJJIIJZLJL() {
        return this.LJI.getFlowerTaskModel().LIZJ();
    }

    public final boolean LJJIIZ() {
        if (this.LIZ == RoomRole.CALLER) {
            return true;
        }
        return false;
    }

    public final boolean LJJIIZI() {
        AbstractC1814990xDq abstractC1814990xDq = this.LJJIIZ;
        if (abstractC1814990xDq == null || !abstractC1814990xDq.LJFF()) {
            return false;
        }
        return true;
    }

    public final boolean LJJIJIIJI() {
        AbstractC1814990xDq abstractC1814990xDq = this.LJJIIZ;
        if (abstractC1814990xDq == null || !abstractC1814990xDq.LJI()) {
            return false;
        }
        return true;
    }

    public final boolean LJJIJIIJIL() {
        C1814930xDk c1814930xDk = RoomState.Companion;
        RoomState roomState = this.LJJIL;
        c1814930xDk.getClass();
        return !C1814930xDk.LIZ(roomState);
    }

    public final String LJJJIL() {
        C1816930xGy c1816930xGy = this.LIZIZ;
        if (c1816930xGy != null) {
            return c1816930xGy.LIZIZ();
        }
        return null;
    }

    @Deprecated(message = "不靠谱")
    public final String LJIILIIL() {
        if (this.LJI.isInitGameCall()) {
            return "co_play_game";
        }
        String str = C1817500xHt.LIZ;
        return C1817500xHt.LIZ(this);
    }

    public final boolean LJJIJIL() {
        ServerRoom serverRoom;
        InitState initState;
        List<ServerRoomParticipant> listLJIILL = LJIILL();
        if (listLJIILL != null && listLJIILL.size() == 2 && ((serverRoom = this.LIZJ) == null || (initState = serverRoom.getInitState()) == null || initState.getEntrance_type() != 2)) {
            return true;
        }
        return false;
    }

    public final boolean LJJIJL() throws NumberFormatException {
        VoipType voipType;
        ServerRoom serverRoom = this.LIZJ;
        if (serverRoom != null) {
            voipType = serverRoom.getVoipType();
        } else {
            voipType = null;
        }
        if (voipType == VoipType.VOIP_TYPE_VIDEO && !C1814390xCs.LJ(this)) {
            return true;
        }
        return false;
    }

    public final boolean LJJJJ() {
        Long conversationShortId;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        ServerRoom serverRoom = this.LIZJ;
        if (serverRoom != null) {
            conversationShortId = serverRoom.getConversationShortId();
        } else {
            conversationShortId = null;
        }
        Conversation conversationLJI = c20433414qfLIZ.LJI(conversationShortId);
        if (conversationLJI == null || !conversationLJI.isGroupChat()) {
            return true;
        }
        return false;
    }

    public final boolean LJJJJZ() {
        C1816900xGv roomMetaData;
        ServerRoom serverRoom = this.LIZJ;
        if (serverRoom == null || (roomMetaData = serverRoom.getRoomMetaData()) == null || !roomMetaData.LJJIIJ()) {
            return false;
        }
        return true;
    }

    public final ServerRoomParticipant LJFF() {
        List<ServerRoomParticipant> listLJIILL = LJIILL();
        Object obj = null;
        if (listLJIILL == null) {
            return null;
        }
        Iterator<T> it = listLJIILL.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((ServerRoomParticipant) next).getUserImUid() != XrUserManager.LIZJ()) {
                obj = next;
                break;
            }
        }
        return (ServerRoomParticipant) obj;
    }

    public final String LJIIIIZZ() {
        Integer callType;
        ServerRoom serverRoom = this.LIZJ;
        if (serverRoom != null) {
            callType = serverRoom.getCallType();
        } else {
            callType = null;
        }
        int value = CallType.Call_TYPE_1V1.getValue();
        if (callType != null && callType.intValue() == value) {
            return "personal";
        }
        int value2 = CallType.Call_TYPE_MULT.getValue();
        if (callType != null && callType.intValue() == value2) {
            return "group";
        }
        return "unknown";
    }

    public final boolean LJJI() {
        C1814930xDk c1814930xDk = RoomState.Companion;
        RoomState roomState = this.LJJIL;
        c1814930xDk.getClass();
        if (!C1814930xDk.LIZ(roomState)) {
            if (this.LJI.getUseStatus().get() || this.LJI.isNotificationShow().get()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final Uri LJIJI() {
        EBizInfo eBizInfoLJFF;
        C1816900xGv roomMetaData;
        EBizInfo eBizInfoLJFF2;
        String hangup_url;
        String hangup_url2;
        C1816900xGv roomMetaData2;
        EBizInfo eBizInfoLJFF3;
        C1816900xGv roomMetaData3;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSecurityScheme,serverRoom?.roomMetaData?.getEBizInfo()=");
        ServerRoom serverRoom = this.LIZJ;
        if (serverRoom != null && (roomMetaData3 = serverRoom.getRoomMetaData()) != null) {
            eBizInfoLJFF = roomMetaData3.LJFF();
        } else {
            eBizInfoLJFF = null;
        }
        sb.append(eBizInfoLJFF);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrRoomInfo", StringBuilderCache.release(sb), 1);
        ServerRoom serverRoom2 = this.LIZJ;
        if (serverRoom2 == null || (roomMetaData = serverRoom2.getRoomMetaData()) == null || (eBizInfoLJFF2 = roomMetaData.LJFF()) == null || (hangup_url = eBizInfoLJFF2.getHangup_url()) == null) {
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getSecurityScheme,");
        ServerRoom serverRoom3 = this.LIZJ;
        if (serverRoom3 != null && (roomMetaData2 = serverRoom3.getRoomMetaData()) != null && (eBizInfoLJFF3 = roomMetaData2.LJFF()) != null) {
            hangup_url2 = eBizInfoLJFF3.getHangup_url();
        } else {
            hangup_url2 = null;
        }
        sb2.append(hangup_url2);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrRoomInfo", StringBuilderCache.release(sb2), 1);
        return Uri.parse(hangup_url);
    }

    public void LJJJJJL(boolean z) {
        LJIJJLI().LJJI(z);
    }

    public final void LJJJJIZL(InterfaceC1816770xGi callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJJJIL.remove(callback);
    }

    public final void LJJJJJ(InterfaceC1813980xCD callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJJJI.remove(callback);
    }

    public final void LJJIZ(InterfaceC1816770xGi callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LJJJIL.contains(callback)) {
            this.LJJJIL.add(callback);
        }
    }

    public final void LJJJ(InterfaceC1816800xGl callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LJJJJ.contains(callback)) {
            this.LJJJJ.add(callback);
        }
    }

    public final void LJJJI(InterfaceC1813980xCD callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LJJJI.contains(callback)) {
            this.LJJJI.add(callback);
        }
    }

    public final ServerRoomParticipant LJI(Long l) {
        Object obj = null;
        if (l == null) {
            return null;
        }
        l.longValue();
        List<ServerRoomParticipant> listLJIILL = LJIILL();
        if (listLJIILL == null) {
            return null;
        }
        Iterator<T> it = listLJIILL.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((ServerRoomParticipant) next).getUserImUid() == l.longValue()) {
                obj = next;
                break;
            }
        }
        return (ServerRoomParticipant) obj;
    }

    public final List<ServerRoomParticipant> LJIILLIIL(Long l) {
        List<ServerRoomParticipant> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIILL) {
                long userImUid = ((ServerRoomParticipant) obj).getUserImUid();
                if (l == null || userImUid != l.longValue()) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIJ(java.lang.Boolean r13) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.group.room.XrRoomInfo.LJJIJ(java.lang.Boolean):boolean");
    }

    public final StateResult LJJIL(Action action) {
        int i;
        Intrinsics.checkNotNullParameter(action, "action");
        C1816810xGm c1816810xGm = this.LJJIIJZLJL;
        c1816810xGm.getClass();
        int i2 = c1816810xGm.LIZ;
        switch (C1823920xSF.LIZ[action.ordinal()]) {
            case 1:
                i = c1816810xGm.LIZ | 8;
                break;
            case 2:
                i = c1816810xGm.LIZ & (-9);
                break;
            case 3:
                i = c1816810xGm.LIZ | 4;
                break;
            case 4:
                i = c1816810xGm.LIZ & (-5);
                break;
            case 5:
                i = c1816810xGm.LIZ | 2;
                break;
            case 6:
                i = c1816810xGm.LIZ & (-3);
                break;
            case 7:
                i = c1816810xGm.LIZ | 1;
                break;
            case 8:
                i = c1816810xGm.LIZ & (-2);
                break;
            default:
                i = c1816810xGm.LIZ;
                break;
        }
        c1816810xGm.LIZ = i;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Action = ");
        sb.append(action.name());
        sb.append(" oldState = ");
        sb.append(i2);
        sb.append(" newState = ");
        sb.append(c1816810xGm.LIZ);
        sb.append(" : ");
        StringBuilder sb2 = new StringBuilder();
        if ((c1816810xGm.LIZ & 8) != 0) {
            sb2.append("-大屏");
        } else {
            sb2.append("-小屏");
        }
        if ((c1816810xGm.LIZ & 4) != 0) {
            sb2.append("-双人");
        } else {
            sb2.append("-多人");
        }
        if ((c1816810xGm.LIZ & 2) != 0) {
            sb2.append("-视频");
        } else {
            sb2.append("-一起看");
        }
        if ((c1816810xGm.LIZ & 1) != 0) {
            sb2.append("-大窗");
        } else {
            sb2.append("-小窗");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        xrRtcLogger.LJI("XrRoomState", StringBuilderCache.release(sb));
        if (i2 == 15) {
            if (c1816810xGm.LIZ != 15) {
                return StateResult.DOWNGRADE;
            }
        } else if (i2 != 15 && c1816810xGm.LIZ == 15) {
            return StateResult.REVERSE;
        }
        return StateResult.KEEP;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0xGh] */
    public final void LJJJJI(BizInfo bizInfo) {
        RoomChatInfo room_chat_info;
        Long l;
        String string;
        Long l2;
        String str;
        if (bizInfo != null && (room_chat_info = bizInfo.getRoom_chat_info()) != null) {
            C1816820xGn chatInfo = this.LJI.getChatInfo();
            if (chatInfo != null) {
                l = chatInfo.LIZ;
            } else {
                l = null;
            }
            if (Intrinsics.areEqual(l, room_chat_info.getConversationId())) {
                C1816820xGn chatInfo2 = this.LJI.getChatInfo();
                if (chatInfo2 != null) {
                    str = chatInfo2.LIZIZ;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, room_chat_info.getIMConversationId())) {
                    return;
                }
            }
            this.LJI.setChatInfo(new C1816820xGn(room_chat_info.getConversationId(), room_chat_info.getIMConversationId()));
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryFetchConversationId bizInfo = ");
            sb.append(bizInfo);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrRoomInfo", StringBuilderCache.release(sb), 1);
            final XrChatMsgController xrChatMsgController = (XrChatMsgController) this.LJJIIJ.getValue();
            C1816820xGn chatInfo3 = this.LJI.getChatInfo();
            if (chatInfo3 == null || (l2 = chatInfo3.LIZ) == null || (string = l2.toString()) == null) {
                string = "";
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            xrChatMsgController.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initSimpleMessageModel conversationId = ");
            sb2.append(string);
            sb2.append(", startTimeStamp = ");
            sb2.append(jCurrentTimeMillis);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrChatMsgController", StringBuilderCache.release(sb2), 1);
            String str2 = xrChatMsgController.LIZJ;
            if (str2 == null || !Intrinsics.areEqual(str2, string)) {
                xrChatMsgController.LIZJ = string;
                InterfaceC1817040xH9 interfaceC1817040xH9 = (InterfaceC1817040xH9) xrChatMsgController.LJ.getValue();
                if (interfaceC1817040xH9 != null) {
                    interfaceC1817040xH9.LJJIJL(jCurrentTimeMillis, string);
                }
                InterfaceC1817040xH9 interfaceC1817040xH92 = (InterfaceC1817040xH9) xrChatMsgController.LJ.getValue();
                if (interfaceC1817040xH92 != 0) {
                    interfaceC1817040xH92.LJIL(new InterfaceC1816840xGp() { // from class: X.0xGh
                        @Override // X.InterfaceC1816840xGp
                        public final void LIZ(List<C1821260xNx> list) {
                            XrChatMsgPresenter xrChatMsgPresenter;
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onGetMessage mHasRegister = ");
                            sb3.append(xrChatMsgController.LIZLLL);
                            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XrChatMsgController", StringBuilderCache.release(sb3), 1);
                            if (xrChatMsgController.LIZLLL && !XrConfigFetchImpl.LJJJJI().LJJJIL()) {
                                XrChatMsgController xrChatMsgController2 = xrChatMsgController;
                                for (C1821260xNx c1821260xNx : list) {
                                    Long l3 = c1821260xNx.LIZ;
                                    long jLIZJ = XrUserManager.LIZJ();
                                    if (l3 != null && l3.longValue() == jLIZJ) {
                                        return;
                                    }
                                    if (!xrChatMsgController2.LIZIZ.LJJJJZ() && (xrChatMsgPresenter = xrChatMsgController2.LIZ) != null) {
                                        xrChatMsgPresenter.LIZ(c1821260xNx);
                                    }
                                }
                            }
                        }
                    });
                }
            }
            XrChatMsgController xrChatMsgController2 = (XrChatMsgController) this.LJJIIJ.getValue();
            xrChatMsgController2.getClass();
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrChatMsgController", "register >>> start handle IM Message", 1);
            xrChatMsgController2.LIZLLL = true;
        }
    }

    public void LJIL(long j) {
        ArrayList arrayList;
        C1816900xGv roomMetaData;
        List<ServerRoomParticipant> participantList;
        ServerRoomParticipant serverRoomParticipantLJI;
        Music ringToneMusic;
        C1814720xDP.LIZ().LIZLLL();
        LJJJI(this.LJJIJ);
        LJJIZ(this.LJJIJ);
        InterfaceC1813980xCD interfaceC1813980xCD = this.LJIJI.LIZIZ;
        if (interfaceC1813980xCD != null) {
            LJJJI(interfaceC1813980xCD);
        }
        LJJJI(this.LJJI);
        LJJJI(this.LJJIFFI);
        XrRingToneInfo xrRingToneInfo = this.LJII;
        BizInfo bizInfoLIZJ = null;
        if (xrRingToneInfo != null) {
            if (XrEnableToneRingExp.LIZ() && (serverRoomParticipantLJI = xrRingToneInfo.a.LJI(Long.valueOf(XrUserManager.LIZJ()))) != null && (ringToneMusic = serverRoomParticipantLJI.getRingToneMusic()) != null) {
                if (ringToneMusic.getMusicStatus() <= 0) {
                    C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrRingToneManager", "updateSelfRingToneInfo failed ->music status invalid", 1);
                } else {
                    RingToneInfoData ringToneInfoData = new RingToneInfoData();
                    ringToneInfoData.setMy(true);
                    ringToneInfoData.setMusicBase(ringToneMusic);
                    xrRingToneInfo.c = ringToneInfoData;
                    XrRingToneManager.LIZ.getClass();
                    XrRingToneManager.LIZLLL(ringToneMusic);
                }
            }
            LJJJI(xrRingToneInfo);
        }
        InterfaceC1813980xCD interfaceC1813980xCD2 = this.LJIIIIZZ;
        if (interfaceC1813980xCD2 != null) {
            LJJJI(interfaceC1813980xCD2);
        }
        C1817870xIU c1817870xIU = this.LJIJJ;
        c1817870xIU.a.LJJJI(c1817870xIU);
        this.LJIILL = Long.valueOf(XrUserManager.LIZJ());
        ServerRoom serverRoom = this.LIZJ;
        if (serverRoom != null && (participantList = serverRoom.getParticipantList()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(participantList, 10));
            Iterator<T> it = participantList.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((ServerRoomParticipant) it.next()).getUserImUid()));
            }
        } else {
            arrayList = null;
        }
        this.LJJJJI = arrayList;
        FusionFeatureManager fusionFeatureManagerLJIIJJI = LJIIJJI();
        if (fusionFeatureManagerLJIIJJI.LIZIZ.isEmpty()) {
            fusionFeatureManagerLJIIJJI.LIZIZ.put(FusionFeatureManager.FusionFeature.CAMERA_OFF, new MutableLiveData<>());
            fusionFeatureManagerLJIIJJI.LIZIZ.put(FusionFeatureManager.FusionFeature.CAMERA_SWITCH, new MutableLiveData<>());
            fusionFeatureManagerLJIIJJI.LIZIZ.put(FusionFeatureManager.FusionFeature.STICKER_PANEL, new MutableLiveData<>());
            fusionFeatureManagerLJIIJJI.LIZIZ.put(FusionFeatureManager.FusionFeature.MAKE_UP, new MutableLiveData<>());
            fusionFeatureManagerLJIIJJI.LIZIZ.put(FusionFeatureManager.FusionFeature.EFFECT_PLAY, new MutableLiveData<>());
            fusionFeatureManagerLJIIJJI.LIZIZ.put(FusionFeatureManager.FusionFeature.PRE_JOIN_ROOM, new MutableLiveData<>());
            fusionFeatureManagerLJIIJJI.LIZIZ.put(FusionFeatureManager.FusionFeature.INVITE, new MutableLiveData<>());
            fusionFeatureManagerLJIIJJI.LIZIZ.put(FusionFeatureManager.FusionFeature.RTV_FEED, new MutableLiveData<>());
            fusionFeatureManagerLJIIJJI.LIZIZ.put(FusionFeatureManager.FusionFeature.RTV_GAME, new MutableLiveData<>());
            fusionFeatureManagerLJIIJJI.LIZIZ.put(FusionFeatureManager.FusionFeature.GROUP_CALLEE_PRE_JOIN, new MutableLiveData<>());
            fusionFeatureManagerLJIIJJI.LIZIZ.put(FusionFeatureManager.FusionFeature.SUPPORT_RTM, new MutableLiveData<>());
            fusionFeatureManagerLJIIJJI.LIZIZ.put(FusionFeatureManager.FusionFeature.SHOW_AVATAR, new MutableLiveData<>());
            fusionFeatureManagerLJIIJJI.LIZIZ.put(FusionFeatureManager.FusionFeature.FEED_SHARE_SUPPORT_LIVE, new MutableLiveData<>());
            fusionFeatureManagerLJIIJJI.LIZIZ.put(FusionFeatureManager.FusionFeature.FEED_SHARE_SUPPORT_APPLY, new MutableLiveData<>());
            fusionFeatureManagerLJIIJJI.LIZIZ.put(FusionFeatureManager.FusionFeature.FEED_SHARE_SUPPORT_SPEED, new MutableLiveData<>());
            fusionFeatureManagerLJIIJJI.LIZIZ.put(FusionFeatureManager.FusionFeature.MODIFY_MIC_STATUS, new MutableLiveData<>());
        }
        Set<FusionFeatureManager.FusionFeature> setKeySet = fusionFeatureManagerLJIIJJI.LIZIZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (FusionFeatureManager.FusionFeature fusionFeature : setKeySet) {
            MutableLiveData<Long> mutableLiveData = fusionFeatureManagerLJIIJJI.LIZIZ.get(fusionFeature);
            if (mutableLiveData != null) {
                List<InterfaceC1814580xDB> listLIZLLL = fusionFeatureManagerLJIIJJI.LIZLLL(false);
                Intrinsics.checkNotNull(fusionFeature);
                C1822360xPj.LJ(mutableLiveData, Long.valueOf(FusionFeatureManager.LIZJ(listLIZLLL, fusionFeature)));
            }
        }
        ServerRoom serverRoom2 = this.LIZJ;
        if (serverRoom2 != null && (roomMetaData = serverRoom2.getRoomMetaData()) != null) {
            bizInfoLIZJ = roomMetaData.LIZJ();
        }
        LJJJJI(bizInfoLIZJ);
        LJIIIZ().LIZ(this.LJJIJ, false);
        LJIIIZ().LIZ(new InterfaceC1823580xRh() { // from class: X.0x9N
            @Override // X.InterfaceC1823580xRh
            @Deprecated(message = "这一套还不成熟，不保证业务逻辑的正确性，慎用！")
            public final void LJIIIIZZ(String source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.InterfaceC1823580xRh
            public final void LJIL(int i, Boolean bool, String source, boolean z) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.InterfaceC1823580xRh
            public final void LJIIZILJ(int i, Boolean bool, String source, boolean z) throws JSONException {
                String str;
                Intrinsics.checkNotNullParameter(source, "source");
                if (i != 0 && i != 3) {
                    XrRoomInfo xrRoomInfo = this.a;
                    xrRoomInfo.LJIILJJIL = Boolean.FALSE;
                    if (z) {
                        xrRoomInfo.LJIJ++;
                        String str2 = C1817500xHt.LIZ;
                        if (Intrinsics.areEqual(source, "effect_btn_guide")) {
                            str = "effect_page_camera";
                        } else {
                            str = "right_side";
                        }
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (xrRoomInfo.LJIIZILJ() != null) {
                                jSONObject.put("room_id", xrRoomInfo.LJIIZILJ());
                            }
                            jSONObject.put("enter_method", str);
                            jSONObject.put("chat_type", C1816950xH0.LIZ(xrRoomInfo));
                            if (xrRoomInfo.LJIIZILJ() != null) {
                                jSONObject.put("room_id", xrRoomInfo.LJIIZILJ());
                            }
                            C1817500xHt.LJJIIZI("audio_call_open_camera", jSONObject);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lauopcamsu", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
        }, false);
    }

    public final void LJJIJLIJ(String uid, VoipStatus status) {
        String callId;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(status, "status");
        ServerRoomParticipant serverRoomParticipantLJI = LJI(IMExtKt.safeToLong(uid));
        if (serverRoomParticipantLJI != null && serverRoomParticipantLJI.getStatus() < status.getValue()) {
            serverRoomParticipantLJI.setStatus(status.getValue());
            this.LJJIJIIJI.put(uid, status);
            Iterator<InterfaceC1816770xGi> it = this.LJJJIL.iterator();
            while (it.hasNext()) {
                InterfaceC1816770xGi next = it.next();
                ServerRoom serverRoom = this.LIZJ;
                if (serverRoom != null) {
                    callId = serverRoom.getCallId();
                } else {
                    callId = null;
                }
                next.LJIILJJIL(callId, UpdateAction.UPDATE, serverRoomParticipantLJI.getUserImUid(), serverRoomParticipantLJI.getStatus(), null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v37, types: [X.0xCc] */
    public XrRoomInfo(RoomRole role, C1816930xGy c1816930xGy, ServerRoom serverRoom, TraceInfo traceInfo) {
        XrRingToneInfo xrRingToneInfo;
        Intrinsics.checkNotNullParameter(role, "role");
        this.LIZ = role;
        this.LIZIZ = c1816930xGy;
        this.LIZJ = serverRoom;
        this.LIZLLL = traceInfo;
        this.LJFF = "";
        this.LJI = new XrEvnModel();
        if (XrEnableToneRingExp.LIZ()) {
            xrRingToneInfo = new XrRingToneInfo(this);
        } else {
            xrRingToneInfo = null;
        }
        this.LJII = xrRingToneInfo;
        this.LJIIIIZZ = XrAbnormalTerminalOptExp.LIZ() ? new XrAbnormalTerminalOpt(this) : null;
        this.LJIIIZ = XrBizType.NORMAL;
        Boolean bool = Boolean.FALSE;
        this.LJIIL = bool;
        this.LJIILIIL = bool;
        this.LJIILJJIL = bool;
        this.LJIILLIIL = "";
        this.LJIJI = new C1816690xGa(this);
        this.LJIJJ = new C1817870xIU(this);
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new Function0<FusionFeatureManager>() { // from class: com.bytedance.android.xr.group.room.XrRoomInfo$fusionFeatureManager$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FusionFeatureManager invoke() {
                return new FusionFeatureManager(new ALambdaS867S0100000_36(this.this$0, 188));
            }
        });
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 191));
        this.LJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(155));
        this.LJJI = new RTCStreamOptOwner(this);
        this.LJJIFFI = new XrNoFrameAutoTerminalOpt(this);
        this.LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 187));
        this.LJJIII = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, BuildConfig.VERSION_CODE));
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 189));
        this.LJJIIJZLJL = new C1816810xGm();
        this.LJJIJ = new C1823820xS5(this);
        this.LJJIJIIJI = new HashMap<>();
        this.LJJIJIIJIL = new C1817340xHd(this);
        RoomState roomState = RoomState.START;
        this.LJJIL = roomState;
        this.LJJIZ = roomState;
        this.LJJJ = LazyKt__LazyJVMKt.lazy(new Function0<C1816960xH1>() { // from class: com.bytedance.android.xr.group.room.XrRoomInfo$roomInfoSyncManager$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C1816960xH1 invoke() {
                return new C1816960xH1(this.this$0);
            }
        });
        this.LJJJI = new CopyOnWriteArrayList<>();
        this.LJJJIL = new CopyOnWriteArrayList<>();
        this.LJJJJ = new CopyOnWriteArrayList<>();
        this.LJJJJIZL = true;
        this.LJJJJJL = new InterfaceC1813980xCD() { // from class: X.0xCc
            @Override // X.InterfaceC1813980xCD
            public final void LJ(RoomState fromState, RoomState toState, Object obj) {
                String roomId;
                Intrinsics.checkNotNullParameter(fromState, "fromState");
                Intrinsics.checkNotNullParameter(toState, "toState");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStateChanged, roomId = ");
                ServerRoom serverRoom2 = this.a.LIZJ;
                if (serverRoom2 != null) {
                    roomId = serverRoom2.getRoomId();
                } else {
                    roomId = null;
                }
                sb.append(roomId);
                sb.append(", fromState = ");
                sb.append(fromState);
                sb.append(", toState=");
                sb.append(toState);
                sb.append(", curState?.value = ");
                sb.append(this.a.LJJIL.getValue());
                sb.append(", extra=");
                sb.append(obj);
                sb.append(" stateCallbacks.size = ");
                sb.append(this.a.LJJJI.size());
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrRoomInfo", StringBuilderCache.release(sb), 1);
                XrRoomInfo xrRoomInfo = this.a;
                RoomState roomState2 = xrRoomInfo.LJJIL;
                if (roomState2 == toState) {
                    return;
                }
                Intrinsics.checkNotNullParameter(roomState2, "<set-?>");
                xrRoomInfo.LJJIZ = roomState2;
                XrRoomInfo xrRoomInfo2 = this.a;
                xrRoomInfo2.getClass();
                xrRoomInfo2.LJJIL = toState;
                this.a.LIZJ();
                Iterator<InterfaceC1813980xCD> it = this.a.LJJJI.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().LJ(fromState, toState, obj);
                }
                Iterator<InterfaceC1813980xCD> it2 = this.a.LJJJI.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    it2.next().LJFF(this.a, fromState, toState, obj);
                }
                this.a.LIZIZ(toState, obj);
                if (toState != RoomState.CALLING && toState != RoomState.RINGING && toState != RoomState.ACCEPTED && toState != RoomState.ONTHECALL) {
                    RoomState.Companion.getClass();
                    if (C1814930xDk.LIZIZ(toState)) {
                        C20152713mU.LJI().LJIIJJI(false);
                        return;
                    }
                    return;
                }
                C20152713mU.LJI().LJIIJJI(true);
            }

            @Override // X.InterfaceC1813980xCD
            public final void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState2, RoomState roomState3, Object obj) {
                C1442905e4.LIZ(xrRoomInfo, roomState2, roomState3);
            }
        };
    }
}
