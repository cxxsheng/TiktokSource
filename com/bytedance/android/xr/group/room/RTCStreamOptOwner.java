package com.bytedance.android.xr.group.room;

import X.C1442905e4;
import X.C1814040xCJ;
import X.C1822560xQ3;
import X.InterfaceC1813980xCD;
import com.bytedance.android.xferrari.livecore.api.v2.StreamOptType;
import com.bytedance.android.xr.ab.XrRetryOptExp;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RTCStreamOptOwner implements InterfaceC1813980xCD {
    public final XrRoomInfo a;
    public int b;
    public final int c;
    public int d;

    public RTCStreamOptOwner(XrRoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.a = roomInfo;
        this.c = ((Number) XrRetryOptExp.LIZ.getValue()).intValue();
    }

    public final void LIZ(IXRLiveCore iXRLiveCore, String str) {
        if (iXRLiveCore == null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryActiveRtc failed,cause->liveCore is null,from->");
            sb.append(str);
            C1822560xQ3.LIZLLL(xrRtcLogger, "RTCStreamOptOwner", StringBuilderCache.release(sb), null, 4);
            return;
        }
        this.d++;
        iXRLiveCore.muteAllRemoteStreamOpt(false, StreamOptType.AUDIO_AND_VIDEO, new ALambdaS920S0100000_36(this, 40));
    }

    public final void LIZIZ(IXRLiveCore iXRLiveCore, String str) {
        StreamOptType streamOptType;
        if (iXRLiveCore == null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryActiveRtc failed,cause->liveCore is null,from->");
            sb.append(str);
            C1822560xQ3.LIZLLL(xrRtcLogger, "RTCStreamOptOwner", StringBuilderCache.release(sb), null, 4);
            return;
        }
        this.b++;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ = this.a.LJIIIZ();
        boolean zLIZLLL = xrCollectDeviceManagerLJIIIZ.LIZLLL();
        boolean zLJ = xrCollectDeviceManagerLJIIIZ.LJ();
        if (zLIZLLL) {
            if (zLJ) {
                streamOptType = StreamOptType.AUDIO_AND_VIDEO;
            } else {
                streamOptType = StreamOptType.VIDEO;
            }
        } else if (zLJ) {
            streamOptType = StreamOptType.AUDIO;
        } else {
            streamOptType = null;
        }
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryActiveRtc success, localStreamType->");
        sb2.append(streamOptType);
        sb2.append(",from = ");
        sb2.append(str);
        C1822560xQ3.LIZLLL(xrRtcLogger2, "RTCStreamOptOwner", StringBuilderCache.release(sb2), null, 4);
        if (streamOptType != null) {
            iXRLiveCore.muteLocalStreamOpt(false, streamOptType, new ALambdaS920S0100000_36(this, 41));
        }
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJ(RoomState fromState, RoomState toState, Object obj) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        int i = C1814040xCJ.LIZ[toState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                XRLiveCoreController.a.getClass();
                IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
                if (iXRLiveCore != null) {
                    iXRLiveCore.enableAudioRender(false);
                    return;
                }
                return;
            }
            XRLiveCoreController.a.getClass();
            IXRLiveCore iXRLiveCore2 = XRLiveCoreController.d;
            if (iXRLiveCore2 == null) {
                return;
            }
            iXRLiveCore2.enableAudioRender(true);
            return;
        }
        XRLiveCoreController.a.getClass();
        IXRLiveCore iXRLiveCore3 = XRLiveCoreController.d;
        if (iXRLiveCore3 != null) {
            iXRLiveCore3.enableAudioRender(true);
        }
        LIZ(iXRLiveCore3, "stateChanged");
        LIZIZ(iXRLiveCore3, "stateChanged");
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState, RoomState roomState2, Object obj) {
        C1442905e4.LIZ(xrRoomInfo, roomState, roomState2);
    }
}
