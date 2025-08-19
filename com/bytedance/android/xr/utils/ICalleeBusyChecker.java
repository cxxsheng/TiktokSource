package com.bytedance.android.xr.utils;

import X.C1817110xHG;
import X.C1817510xHu;
import X.C1824500xTB;
import X.C1824640xTP;
import X.C1824650xTQ;
import X.C1827570xY8;
import android.app.Activity;
import com.bytedance.android.xr.business.ab.SettingsCallBusyDialogConfig;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.im.platform.PlatformAbility;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS163S1200000_36;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public interface ICalleeBusyChecker {
    public static final C1824640xTP LIZ = C1824640xTP.LIZ;

    boolean LIZ(Activity activity, String str, Function0<Unit> function0, Function0<Unit> function02);

    public static final class InFormatLiveRoom implements ICalleeBusyChecker {
        public final void LIZIZ(String str, XrRoomInfo xrRoomInfo, XrRoomInfo xrRoomInfo2, Pair<String, String>... pairArr) {
            C1824500xTB.LIZ(str, xrRoomInfo, xrRoomInfo2, pairArr);
        }

        @Override // com.bytedance.android.xr.utils.ICalleeBusyChecker
        public final boolean LIZ(Activity context, String callId, Function0<Unit> onContinue, Function0<Unit> onCancel) {
            C1827570xY8 c1827570xY8LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callId, "callId");
            Intrinsics.checkNotNullParameter(onContinue, "onContinue");
            Intrinsics.checkNotNullParameter(onCancel, "onCancel");
            boolean zInFormatLiveRoom = PlatformAbility.LIZIZ.getFormat().inFormatLiveRoom();
            if (zInFormatLiveRoom) {
                C1824650xTQ c1824650xTQLIZ = SettingsCallBusyDialogConfig.LIZ().LIZ();
                if (c1824650xTQLIZ != null) {
                    c1827570xY8LIZ = c1824650xTQLIZ.LIZ();
                } else {
                    c1827570xY8LIZ = null;
                }
                ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
                XrtcBusyCheckerKt.LIZ(context, c1827570xY8LIZ, C1817110xHG.LIZJ(callId), new ALambdaS163S1200000_36(this, (InFormatLiveRoom) callId, (String) onContinue, (Function0<Unit>) 3), new ALambdaS163S1200000_36(this, (InFormatLiveRoom) callId, (String) onCancel, (Function0<Unit>) 4), new ALambdaS212S1100000_36(this, callId, 17));
            }
            return zInFormatLiveRoom;
        }
    }

    public static final class InFormatVoiceChatRoom implements ICalleeBusyChecker {
        public final void LIZIZ(String str, XrRoomInfo xrRoomInfo, XrRoomInfo xrRoomInfo2, Pair<String, String>... pairArr) {
            C1824500xTB.LIZ(str, xrRoomInfo, xrRoomInfo2, pairArr);
        }

        @Override // com.bytedance.android.xr.utils.ICalleeBusyChecker
        public final boolean LIZ(Activity context, String callId, Function0<Unit> onContinue, Function0<Unit> onCancel) {
            C1827570xY8 c1827570xY8LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callId, "callId");
            Intrinsics.checkNotNullParameter(onContinue, "onContinue");
            Intrinsics.checkNotNullParameter(onCancel, "onCancel");
            boolean zLIZJ = PlatformAbility.LIZIZ.getFormat().LIZJ();
            if (zLIZJ) {
                C1824650xTQ c1824650xTQLIZIZ = SettingsCallBusyDialogConfig.LIZ().LIZIZ();
                if (c1824650xTQLIZIZ != null) {
                    c1827570xY8LIZ = c1824650xTQLIZIZ.LIZ();
                } else {
                    c1827570xY8LIZ = null;
                }
                ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
                XrtcBusyCheckerKt.LIZ(context, c1827570xY8LIZ, C1817110xHG.LIZJ(callId), new ALambdaS163S1200000_36(this, (InFormatVoiceChatRoom) callId, (String) onContinue, (Function0<Unit>) 5), new ALambdaS163S1200000_36(this, (InFormatVoiceChatRoom) callId, (String) onCancel, (Function0<Unit>) 6), new ALambdaS212S1100000_36(this, callId, 18));
            }
            return zLIZJ;
        }
    }

    public static final class InLivingRoom implements ICalleeBusyChecker {
        public final void LIZIZ(String str, XrRoomInfo xrRoomInfo, XrRoomInfo xrRoomInfo2, Pair<String, String>... pairArr) {
            C1824500xTB.LIZ(str, xrRoomInfo, xrRoomInfo2, pairArr);
        }

        @Override // com.bytedance.android.xr.utils.ICalleeBusyChecker
        public final boolean LIZ(Activity context, String callId, Function0<Unit> onContinue, Function0<Unit> onCancel) {
            C1827570xY8 c1827570xY8LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callId, "callId");
            Intrinsics.checkNotNullParameter(onContinue, "onContinue");
            Intrinsics.checkNotNullParameter(onCancel, "onCancel");
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getLive().inLivingRoom() && !platformAbility.getLive().floatWindowIsShowing()) {
                return false;
            }
            C1824650xTQ c1824650xTQLIZJ = SettingsCallBusyDialogConfig.LIZ().LIZJ();
            if (c1824650xTQLIZJ != null) {
                c1827570xY8LIZ = c1824650xTQLIZJ.LIZ();
            } else {
                c1827570xY8LIZ = null;
            }
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            XrtcBusyCheckerKt.LIZ(context, c1827570xY8LIZ, C1817110xHG.LIZJ(callId), new ALambdaS163S1200000_36(this, (InLivingRoom) callId, (String) onContinue, (Function0<Unit>) 7), new ALambdaS163S1200000_36(this, (InLivingRoom) callId, (String) onCancel, (Function0<Unit>) 8), new ALambdaS212S1100000_36(this, callId, 19));
            return true;
        }
    }

    public static final class OnVoipCall implements ICalleeBusyChecker {
        @Override // com.bytedance.android.xr.utils.ICalleeBusyChecker
        public final boolean LIZ(Activity context, String callId, Function0<Unit> onContinue, Function0<Unit> onCancel) {
            C1827570xY8 c1827570xY8LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callId, "callId");
            Intrinsics.checkNotNullParameter(onContinue, "onContinue");
            Intrinsics.checkNotNullParameter(onCancel, "onCancel");
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJJIIZI()) {
                C1824650xTQ c1824650xTQLIZLLL = SettingsCallBusyDialogConfig.LIZ().LIZLLL();
                if (c1824650xTQLIZLLL != null) {
                    c1827570xY8LIZ = c1824650xTQLIZLLL.LIZ();
                } else {
                    c1827570xY8LIZ = null;
                }
                ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
                XrtcBusyCheckerKt.LIZ(context, c1827570xY8LIZ, C1817110xHG.LIZJ(callId), new ALambdaS163S1200000_36(this, (OnVoipCall) callId, (String) onContinue, (Function0<Unit>) 9), new ALambdaS163S1200000_36(this, (OnVoipCall) callId, (String) onCancel, (Function0<Unit>) 10), new ALambdaS212S1100000_36(this, callId, 20));
                return true;
            }
            return false;
        }
    }
}
