package com.bytedance.live.livelink.kmp.impl.extend.spatialaudio;

import X.C0P24;
import X.C0P2U;
import X.C0P47;
import X.C0P49;
import X.C0P4A;
import X.C0P4B;
import X.C0P4R;
import X.C642490P1w;
import com.bytedance.live.livelink.kmp.api.base.interceptor.InterceptModule;
import com.bytedance.live.livelink.kmp.impl.extend.ExtendContext;
import com.bytedance.live.livelink.kmp.impl.extend.InterceptorCallExtendKt;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS144S1200000_15;
import kotlin.jvm.internal.ALambdaS191S1100000_15;
import kotlin.jvm.internal.ALambdaS28S1110000_15;
import kotlin.jvm.internal.ALambdaS39S2200000_15;
import kotlin.jvm.internal.ALambdaS67S2100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SpatialAudioManager implements C0P4R {
    public final ExtendContext LIZ;
    public final CompositeDisposable LIZIZ;
    public final Map<String, C0P24> LIZJ;

    @Override // X.C0P4R
    public final ExtendContext LIZJ() {
        return this.LIZ;
    }

    public final void LIZLLL() {
        InterceptModule interceptModule = InterceptModule.STREAM_MIX;
        DisposableKt.bind(InterceptorCallExtendKt.LIZ(this, interceptModule, C0P49.LIZIZ, new ALambdaS899S0100000_15(this, 778)), this.LIZIZ);
        DisposableKt.bind(InterceptorCallExtendKt.LIZ(this, interceptModule, C0P4A.LIZIZ, new ALambdaS899S0100000_15(this, 779)), this.LIZIZ);
        DisposableKt.bind(InterceptorCallExtendKt.LIZ(this, interceptModule, C0P47.LIZIZ, new ALambdaS899S0100000_15(this, 780)), this.LIZIZ);
        DisposableKt.bind(InterceptorCallExtendKt.LIZ(this, interceptModule, C0P4B.LIZIZ, new ALambdaS899S0100000_15(this, 781)), this.LIZIZ);
    }

    public SpatialAudioManager(ExtendContext extendContext) {
        Intrinsics.checkNotNullParameter(extendContext, "extendContext");
        this.LIZ = extendContext;
        this.LIZIZ = new CompositeDisposable();
        this.LIZJ = new LinkedHashMap();
    }

    public final void LIZ(String roomID) {
        Intrinsics.checkNotNullParameter(roomID, "roomID");
        C642490P1w.LJIILIIL(this, "SpatialAudioManager disableRemoteOrientation", new ALambdaS191S1100000_15(this, roomID, 20));
    }

    public final void LIZIZ(String roomID, boolean z) {
        Intrinsics.checkNotNullParameter(roomID, "roomID");
        C642490P1w.LJIILIIL(this, "SpatialAudioManager enableSpatialAudioRender", new ALambdaS28S1110000_15(this, roomID, z, 7));
    }

    public final void LJ(String roomID, String uid) {
        Intrinsics.checkNotNullParameter(roomID, "roomID");
        Intrinsics.checkNotNullParameter(uid, "uid");
        C642490P1w.LJIILIIL(this, "SpatialAudioManager removeRemotePosition", new ALambdaS67S2100000_15(this, roomID, uid, 4));
    }

    public final void LJI(String roomID, C0P2U rtcPositionInfo) {
        Intrinsics.checkNotNullParameter(roomID, "roomID");
        Intrinsics.checkNotNullParameter(rtcPositionInfo, "rtcPositionInfo");
        C642490P1w.LJIILIIL(this, "SpatialAudioManager updateSelfPosition", new ALambdaS144S1200000_15(this, roomID, rtcPositionInfo, 9));
    }

    public final void LJFF(String roomID, String uid, C0P2U rtcPositionInfo) {
        Intrinsics.checkNotNullParameter(roomID, "roomID");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(rtcPositionInfo, "rtcPositionInfo");
        C642490P1w.LJIILIIL(this, "SpatialAudioManager updateRemotePosition", new ALambdaS39S2200000_15(this, roomID, uid, rtcPositionInfo, 2));
    }
}
