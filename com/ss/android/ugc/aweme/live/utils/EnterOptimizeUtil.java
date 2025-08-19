package com.ss.android.ugc.aweme.live.utils;

import X.C0ZUV;
import X.InterfaceC904500ZTp;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;

/* loaded from: classes16.dex */
public final class EnterOptimizeUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(343));
    public static Pair<? extends Room, C0ZUV> LIZIZ;

    public static boolean LIZIZ(Room room) {
        if (((Boolean) LIZ.getValue()).booleanValue() && room != null && room.isGameRoom() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZ(Room room) {
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        ILiveService liveService;
        ILivePlayerService iLivePlayerServiceLivePlayerService;
        InterfaceC904500ZTp interfaceC904500ZTpFeatureManager;
        if (LIZIZ(room) && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && iLiveOuterServiceLLLLLLIL.LIZIZ() && (liveService = TTLiveService.getLiveService()) != null && (iLivePlayerServiceLivePlayerService = liveService.livePlayerService()) != null && (interfaceC904500ZTpFeatureManager = iLivePlayerServiceLivePlayerService.featureManager()) != null) {
            interfaceC904500ZTpFeatureManager.LIZ(false);
        }
    }

    @JvmStatic
    public static final void LIZJ(Room room) {
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        ILiveService liveService;
        ILivePlayerService iLivePlayerServiceLivePlayerService;
        InterfaceC904500ZTp interfaceC904500ZTpFeatureManager;
        if (LIZIZ(room) && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && iLiveOuterServiceLLLLLLIL.LIZIZ() && (liveService = TTLiveService.getLiveService()) != null && (iLivePlayerServiceLivePlayerService = liveService.livePlayerService()) != null && (interfaceC904500ZTpFeatureManager = iLivePlayerServiceLivePlayerService.featureManager()) != null) {
            interfaceC904500ZTpFeatureManager.LIZ(true);
        }
    }
}
