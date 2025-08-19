package com.bytedance.android.xr.fusion.feedshare.clock;

import X.C1815320xEN;
import X.C1815480xEd;
import X.C1822560xQ3;
import X.InterfaceC1815310xEM;
import android.os.SystemClock;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.RTMClockMsg;
import com.bytedance.android.xr.xrsdk_api.model.RTMClockMsgType;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgChannel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgModel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgMonitorInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrRoomClockController {
    public final C1815480xEd LIZ;
    public final XrGuestRoomClock LIZIZ;
    public XrClockRole LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class XrClockRole {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ XrClockRole[] $VALUES;
        public static final XrClockRole GUEST;
        public static final XrClockRole HOST;
        public final int value;

        public static EnumEntries<XrClockRole> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static XrClockRole[] values() {
            return (XrClockRole[]) $VALUES.clone();
        }

        static {
            XrClockRole xrClockRole = new XrClockRole("HOST", 0, 1);
            HOST = xrClockRole;
            XrClockRole xrClockRole2 = new XrClockRole("GUEST", 1, 2);
            GUEST = xrClockRole2;
            XrClockRole[] xrClockRoleArr = {xrClockRole, xrClockRole2};
            $VALUES = xrClockRoleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(xrClockRoleArr);
        }

        public static XrClockRole valueOf(String str) {
            return (XrClockRole) Enum.valueOf(XrClockRole.class, str);
        }

        public XrClockRole(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final InterfaceC1815310xEM LIZIZ() {
        XrClockRole xrClockRole = this.LIZJ;
        if (xrClockRole != null) {
            int i = C1815320xEN.LIZ[xrClockRole.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return this.LIZIZ;
                }
                return null;
            }
            return this.LIZ;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0xEd] */
    public XrRoomClockController(final ServerRoom serverRoom, final Function1 onClockCorrectStateChange) {
        Intrinsics.checkNotNullParameter(onClockCorrectStateChange, "onClockCorrectStateChange");
        this.LIZ = new InterfaceC1815310xEM(serverRoom, onClockCorrectStateChange) { // from class: X.0xEd
            public final ServerRoom LIZ;
            public final C1815600xEp LIZIZ;
            public final Function1<C1758570vkq, Unit> LIZJ;
            public boolean LIZLLL;
            public String LJ;

            @Override // X.InterfaceC1815310xEM
            public final long LIZIZ() {
                return 0L;
            }

            @Override // X.InterfaceC1815310xEM
            public final boolean LIZLLL() {
                return true;
            }

            public final boolean LJ() {
                if (C1815490xEe.LIZ.getSupportClockCorrect() == 1) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1815310xEM
            public final void release() {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "xr_clock_host", "host stopClock >>>>>", 1);
                if (!LJ()) {
                    return;
                }
                this.LJ = null;
                this.LIZLLL = false;
            }

            @Override // X.InterfaceC1815310xEM
            public final void LIZ(String correctUser) {
                Intrinsics.checkNotNullParameter(correctUser, "correctUser");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("host startClock correctUser = ");
                sb.append(correctUser);
                sb.append(" >>>>>");
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "xr_clock_host", StringBuilderCache.release(sb), 1);
                if (!LJ()) {
                    return;
                }
                this.LJ = correctUser;
                this.LIZLLL = true;
                this.LIZJ.invoke(new C1758570vkq(null, true, 1));
            }

            {
                C1815600xEp c1815600xEp = C1815600xEp.a;
                Intrinsics.checkNotNullParameter(onClockCorrectStateChange, "onClockCorrectStateChange");
                this.LIZ = serverRoom;
                this.LIZIZ = c1815600xEp;
                this.LIZJ = onClockCorrectStateChange;
            }

            @Override // X.InterfaceC1815310xEM
            public final void LIZJ(String identifier, String uid, RTMClockMsg clockMsg) {
                String roomId;
                Intrinsics.checkNotNullParameter(identifier, "identifier");
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(clockMsg, "clockMsg");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveClockMsg identifier = ");
                sb.append(identifier);
                sb.append(", clockMsg = ");
                sb.append(clockMsg);
                String roomId2 = null;
                int i = 1;
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "xr_clock_host", StringBuilderCache.release(sb), 1);
                if (LJ() && this.LIZLLL && clockMsg.getRequesterLocalTime() != null) {
                    Integer messageType = clockMsg.getMessageType();
                    int value = RTMClockMsgType.REQUEST.getValue();
                    if (messageType != null && messageType.intValue() == value) {
                        String strLIZ = C500380Jd3.LIZ();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        RTMClockMsg rTMClockMsg = new RTMClockMsg(Integer.valueOf(RTMClockMsgType.RESPONSE.getValue()), clockMsg.getRequesterLocalTime(), Double.valueOf(jElapsedRealtime));
                        if (Math.random() >= C776370UQu.LIZ.getMsgReportSample()) {
                            i = 0;
                        }
                        ServerRoom serverRoom2 = this.LIZ;
                        if (serverRoom2 != null) {
                            roomId = serverRoom2.getRoomId();
                        } else {
                            roomId = null;
                        }
                        String strValueOf = String.valueOf(XrUserManager.LIZJ());
                        XrFeedShareSceneManager.a.getClass();
                        XrMsgModel xrMsgModel = new XrMsgModel(strLIZ, Integer.valueOf(XrMsgType.CLOCK.getValue()), GsonUtil.toJson(rTMClockMsg), GsonUtil.toJson(new XrMsgMonitorInfo(strValueOf, Long.valueOf(XrFeedShareSceneManager.LJIIL()), Integer.valueOf(i), roomId)));
                        if (this.LIZIZ != null) {
                            XrMsgChannel xrMsgChannel = XrMsgChannel.RTM;
                            ServerRoom serverRoom3 = this.LIZ;
                            if (serverRoom3 != null) {
                                roomId2 = serverRoom3.getRoomId();
                            }
                            C1815600xEp.LIZLLL(xrMsgChannel, roomId2, uid, xrMsgModel);
                        }
                        this.LIZJ.invoke(new C1758570vkq("role = host \ncorrectUser = " + this.LJ + " \n latestMsg " + identifier + " \nrequesterLocalTime = " + clockMsg.getRequesterLocalTime() + " \nreplierLocalTime = " + jElapsedRealtime, false, 2));
                    }
                }
            }
        };
        this.LIZIZ = new XrGuestRoomClock(serverRoom, onClockCorrectStateChange);
    }

    public static void LIZ(XrRoomClockController xrRoomClockController, String newUid) {
        XrClockRole xrClockRole;
        Intrinsics.checkNotNullParameter(newUid, "newUid");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("correctClock oldUid = ");
        sb.append((String) null);
        sb.append(", newUid = ");
        sb.append(newUid);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "xr_clock_controller", StringBuilderCache.release(sb), 1);
        InterfaceC1815310xEM interfaceC1815310xEMLIZIZ = xrRoomClockController.LIZIZ();
        if (interfaceC1815310xEMLIZIZ != null) {
            interfaceC1815310xEMLIZIZ.release();
        }
        if (Intrinsics.areEqual(newUid, String.valueOf(XrUserManager.LIZJ()))) {
            xrClockRole = XrClockRole.HOST;
        } else {
            xrClockRole = XrClockRole.GUEST;
        }
        xrRoomClockController.LIZJ = xrClockRole;
        InterfaceC1815310xEM interfaceC1815310xEMLIZIZ2 = xrRoomClockController.LIZIZ();
        if (interfaceC1815310xEMLIZIZ2 != null) {
            interfaceC1815310xEMLIZIZ2.LIZ(newUid);
        }
    }
}
