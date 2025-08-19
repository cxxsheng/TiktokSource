package com.bytedance.live.livelink.kmp.impl.base.rtc;

import X.C0P20;
import X.C0P2G;
import X.C0P2L;
import X.C0P3F;
import X.C0P5G;
import X.C0P9S;
import X.C642390P1m;
import X.InterfaceC642410P1o;
import X.InterfaceC642470P1u;
import X.InterfaceC642540P2b;
import X.InterfaceC642710P2s;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS191S1100000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class CommonRTCRoomManager implements InterfaceC642710P2s {
    public final InterfaceC642470P1u LIZ;
    public final ConcurrentHashMap<String, C0P20> LIZIZ;

    @Override // X.InterfaceC642710P2s
    public final Map<String, C0P20> LIZ() {
        return MapsKt__MapsKt.toMap(this.LIZIZ);
    }

    public final void LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" release");
        C0P9S.LIZJ("CommonRTCRoomManager", StringBuilderCache.release(sb));
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonRTCRoomManager- destroyAll", new ALambdaS846S0100000_15(this, 517));
        }
    }

    @Override // X.InterfaceC642710P2s
    public final C0P20 LIZJ(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return this.LIZIZ.get(roomId);
    }

    public CommonRTCRoomManager(LiveLinkService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = service;
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    @Override // X.InterfaceC642710P2s
    public final void destroy(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            ALambdaS191S1100000_15 aLambdaS191S1100000_15 = new ALambdaS191S1100000_15(this, roomId, 10);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommonRTCRoomManager- destroy room ");
            sb.append(roomId);
            c0p3fLJIJI.LIZIZ(0L, StringBuilderCache.release(sb), aLambdaS191S1100000_15);
        }
    }

    @Override // X.InterfaceC642710P2s
    public final C0P20 LIZIZ(InterfaceC642410P1o rtcEngine, String roomId) {
        Intrinsics.checkNotNullParameter(rtcEngine, "rtcEngine");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        synchronized (this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create room ");
            sb.append(roomId);
            C0P9S.LIZJ("CommonRTCRoomManager", StringBuilderCache.release(sb));
            if (this.LIZIZ.containsKey(roomId) && this.LIZIZ.get(roomId) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("room ");
                sb2.append(roomId);
                sb2.append(" existed");
                C0P9S.LIZLLL("CommonRTCRoomManager", StringBuilderCache.release(sb2));
                C0P20 c0p20 = this.LIZIZ.get(roomId);
                Intrinsics.checkNotNull(c0p20, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.base.rtc.IRTCRoom");
                return c0p20;
            }
            C642390P1m c642390P1mLIZ = C0P2G.LIZ(this.LIZ, rtcEngine, roomId);
            this.LIZIZ.put(roomId, c642390P1mLIZ);
            InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
            if (interfaceC642540P2bLJIILL != null) {
                interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.RTC_ROOM_MANAGER, C0P5G.LIZIZ, MapsKt__MapsKt.hashMapOf(TuplesKt.to("rtcRoom", c642390P1mLIZ), TuplesKt.to("roomId", roomId))));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("create room ");
            sb3.append(roomId);
            sb3.append(" success");
            C0P9S.LIZJ("CommonRTCRoomManager", StringBuilderCache.release(sb3));
            return c642390P1mLIZ;
        }
    }
}
