package com.ss.android.ugc.aweme.feed.model.live;

import X.C09E0;
import X.C268990AZi;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.Challenge;

/* loaded from: classes51.dex */
public final class LiveModelUtil {
    public static final LiveModelUtil INSTANCE = new LiveModelUtil();

    public static LiveRoomStruct LIZIZ(IRoom iRoom) {
        LiveRoomStruct liveRoomStructRoomStructConstructor = null;
        if (iRoom == null) {
            return null;
        }
        try {
            NewLiveRoomStruct newLiveRoomStructLJII = C268990AZi.LJII(iRoom);
            if (newLiveRoomStructLJII == null) {
                return null;
            }
            newLiveRoomStructLJII.init();
            liveRoomStructRoomStructConstructor = newLiveRoomStructLJII.roomStructConstructor();
            return liveRoomStructRoomStructConstructor;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.l.liv86", "tra2rotlivrostr5", "java/lang/Exception", ProfileManager.VERSION);
            return liveRoomStructRoomStructConstructor;
        }
    }

    public static NewLiveRoomStruct LIZJ(IRoom iRoom) {
        if (iRoom == null) {
            return null;
        }
        try {
            NewLiveRoomStruct newLiveRoomStructLJII = C268990AZi.LJII(iRoom);
            if (newLiveRoomStructLJII != null) {
                newLiveRoomStructLJII.init();
            }
            return newLiveRoomStructLJII;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.l.liv86", "tra2rotnelivrostr5", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static Challenge LIZ(String str) {
        Challenge challengeLIZ = null;
        if (str == null) {
            return null;
        }
        try {
            LiveChallenge liveChallenge = (LiveChallenge) C09E0.LIZ().fromJson(str, LiveChallenge.class);
            if (liveChallenge == null) {
                return null;
            }
            challengeLIZ = liveChallenge.LIZ();
            return challengeLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.l.liv86", "tra2cha4itcha4", "java/lang/Exception", ProfileManager.VERSION);
            return challengeLIZ;
        }
    }
}
