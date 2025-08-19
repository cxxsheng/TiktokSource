package com.bytedance.live.livelink.kmp.impl.extend;

import X.C0P1E;
import X.C0P1P;
import X.C0P25;
import X.C0P3D;
import X.C642550P2c;
import X.C642580P2f;
import X.InterfaceC642730P2u;
import com.bytedance.live.livelink.kmp.impl.base.rtc.AndroidStreamMixerManager;
import com.bytedance.live.livelink.kmp.impl.base.rtc.CommonRTCEngineManager;
import com.bytedance.live.livelink.kmp.impl.base.rtc.CommonRTCRoomManager;
import com.bytedance.live.livelink.kmp.impl.base.thread.ThreadManager;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.live.livelink.kmp.impl.core.link.LinkManager;
import com.bytedance.live.livelink.kmp.impl.core.sei.AndroidSeiManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ExtendManager {
    public static final /* synthetic */ int LJI = 0;
    public final ExtendContext LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 541));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 544));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 545));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 542));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 543));

    public static final class Companion {
        public static ExtendManager LIZ(Function1 scope) {
            ThreadManager threadManager;
            C0P25 c0p25;
            LinkManager linkManager;
            CommonRTCRoomManager commonRTCRoomManager;
            CommonRTCEngineManager commonRTCEngineManager;
            AndroidStreamMixerManager androidStreamMixerManager;
            C642580P2f c642580P2f;
            C642550P2c c642550P2c;
            AndroidSeiManager androidSeiManager;
            C0P1P c0p1p;
            Intrinsics.checkNotNullParameter(scope, "scope");
            C0P3D c0p3d = new C0P3D();
            scope.invoke(c0p3d);
            InterfaceC642730P2u interfaceC642730P2u = c0p3d.LIZIZ;
            LiveLinkService liveLinkService = c0p3d.LIZ;
            C0P1E c0p1e = null;
            if (liveLinkService != null) {
                threadManager = liveLinkService.LIZJ;
                c0p25 = liveLinkService.LIZIZ;
                linkManager = liveLinkService.LIZLLL;
                commonRTCRoomManager = liveLinkService.LJI;
                commonRTCEngineManager = liveLinkService.LJFF;
                androidStreamMixerManager = liveLinkService.LJIILIIL;
                c642580P2f = liveLinkService.LJIIJ;
                c642550P2c = liveLinkService.LIZ;
                androidSeiManager = liveLinkService.LJIIIZ;
                c0p1p = liveLinkService.LJII;
            } else {
                threadManager = null;
                c0p25 = null;
                linkManager = null;
                commonRTCRoomManager = null;
                commonRTCEngineManager = null;
                androidStreamMixerManager = null;
                c642580P2f = null;
                c642550P2c = null;
                androidSeiManager = null;
                c0p1p = null;
            }
            ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(c0p3d, 540);
            LiveLinkService liveLinkService2 = c0p3d.LIZ;
            if (liveLinkService2 != null) {
                c0p1e = liveLinkService2.LJIJ;
            }
            return new ExtendManager(new ExtendContext(interfaceC642730P2u, threadManager, c0p25, linkManager, commonRTCRoomManager, commonRTCEngineManager, androidStreamMixerManager, c642580P2f, c642550P2c, androidSeiManager, c0p1p, aLambdaS846S0100000_15, c0p1e));
        }
    }

    public ExtendManager(ExtendContext extendContext) {
        this.LIZ = extendContext;
    }
}
