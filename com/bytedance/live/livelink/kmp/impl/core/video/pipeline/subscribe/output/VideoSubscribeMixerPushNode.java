package com.bytedance.live.livelink.kmp.impl.core.video.pipeline.subscribe.output;

import X.C0P0K;
import X.C0P1M;
import X.C0P1O;
import X.C0P1T;
import X.C0P1U;
import X.C0P1Y;
import X.C0P2L;
import X.C0P3F;
import X.C0P4O;
import X.C0P5A;
import X.C0P9S;
import X.C643000P3v;
import X.InterfaceC642470P1u;
import X.InterfaceC642540P2b;
import com.bytedance.live.livelink.kmp.api.base.config.Character;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.mixer.VideoMixer;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS134S0400000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class VideoSubscribeMixerPushNode extends C0P1T {
    public final String f;
    public IInputVideoStream g;
    public IInputVideoStream h;
    public String i;
    public VideoMixer.VideoMixerDescription j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Set<String> f7892m;

    @Override // X.C0P1W
    public final String getName() {
        return this.f;
    }

    @Override // X.C0P1T, X.C0P1W
    public final void pause() {
        C0P1U.LIZIZ(this);
    }

    @Override // X.C0P1T, X.C0P1W
    public final void resume() {
        C0P1U.LJ(this);
    }

    @Override // X.C0P1T, X.C0P1W
    public final void start() {
        C0P1U.LJFF(this);
    }

    @Override // X.C0P1T, X.C0P1W
    public final void stop() {
        C0P1U.LJI(this);
    }

    @Override // X.C0P1T, X.C0P1W
    public final void init() {
        C0P1U.LIZ(this);
        Set<String> set = this.f7892m;
        InterfaceC642540P2b interfaceC642540P2bLJIILL = this.a.LJIILL();
        String strLIZ = null;
        if (interfaceC642540P2bLJIILL != null) {
            strLIZ = interfaceC642540P2bLJIILL.LIZ(EventCategory.RTC_MIXER_EVENT, null, new AnonymousClass1(this));
        }
        set.add(strLIZ);
    }

    @Override // X.C0P1T, X.C0P1W
    public final void release() {
        InterfaceC642540P2b interfaceC642540P2bLJIILL;
        for (String str : this.f7892m) {
            if (str != null && (interfaceC642540P2bLJIILL = this.a.LJIILL()) != null) {
                interfaceC642540P2bLJIILL.LIZIZ(str);
            }
        }
        this.f7892m.clear();
        C0P1U.LIZLLL(this);
    }

    /* renamed from: com.bytedance.live.livelink.kmp.impl.core.video.pipeline.subscribe.output.VideoSubscribeMixerPushNode$init$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C0P2L, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, VideoSubscribeMixerPushNode.class, "rtcMixerEventCallback", "rtcMixerEventCallback(Lcom/bytedance/live/livelink/kmp/api/base/event/Event;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0P2L c0p2l) {
            invoke2(c0p2l);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0P2L p0) {
            Character characterLIZIZ;
            C0P3F c0p3fLJIJI;
            Character characterLIZIZ2;
            Intrinsics.checkNotNullParameter(p0, "p0");
            VideoSubscribeMixerPushNode videoSubscribeMixerPushNode = (VideoSubscribeMixerPushNode) this.receiver;
            videoSubscribeMixerPushNode.getClass();
            if (p0.LIZ == EventCategory.RTC_MIXER_EVENT) {
                C0P5A c0p5a = p0.LIZIZ;
                MixStreamType mixStreamTypeLJI = null;
                if (Intrinsics.areEqual(c0p5a, C0P4O.LIZIZ)) {
                    C0P1M c0p1mLIZ = videoSubscribeMixerPushNode.a.LIZ();
                    if (c0p1mLIZ != null) {
                        characterLIZIZ2 = c0p1mLIZ.LIZIZ();
                    } else {
                        characterLIZIZ2 = null;
                    }
                    if (characterLIZIZ2 == Character.ANCHOR) {
                        C0P1M c0p1mLIZ2 = videoSubscribeMixerPushNode.a.LIZ();
                        if (c0p1mLIZ2 != null) {
                            mixStreamTypeLJI = c0p1mLIZ2.LJI();
                        }
                        if (mixStreamTypeLJI == MixStreamType.RTC_CLIENT_MIX) {
                            C0P9S.LIZJ("Video_VideoSubscribeMixerPushNode", "stopStreamMixer call");
                            videoSubscribeMixerPushNode.k = true;
                            C0P3F c0p3fLJIJI2 = videoSubscribeMixerPushNode.a.LJIJI();
                            if (c0p3fLJIJI2 != null) {
                                c0p3fLJIJI2.LIZJ(0L, "Video_VideoSubscribeMixerPushNode stopStreamMixer", new ALambdaS846S0100000_15(videoSubscribeMixerPushNode, 538));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual(c0p5a, C643000P3v.LIZIZ)) {
                    return;
                }
                C0P1M c0p1mLIZ3 = videoSubscribeMixerPushNode.a.LIZ();
                if (c0p1mLIZ3 != null) {
                    characterLIZIZ = c0p1mLIZ3.LIZIZ();
                } else {
                    characterLIZIZ = null;
                }
                if (characterLIZIZ != Character.ANCHOR) {
                    return;
                }
                C0P1M c0p1mLIZ4 = videoSubscribeMixerPushNode.a.LIZ();
                if (c0p1mLIZ4 != null) {
                    mixStreamTypeLJI = c0p1mLIZ4.LJI();
                }
                if (mixStreamTypeLJI != MixStreamType.RTC_CLIENT_MIX || (c0p3fLJIJI = videoSubscribeMixerPushNode.a.LJIJI()) == null) {
                    return;
                }
                c0p3fLJIJI.LIZJ(0L, "Video_VideoSubscribeMixerPushNode RESET_RTC_CLIENT_MIX_VIDEO_TRACK", new ALambdaS846S0100000_15(videoSubscribeMixerPushNode, 537));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoSubscribeMixerPushNode(InterfaceC642470P1u linkService) {
        super(linkService);
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        this.f = "VideoSubscribeMixerPushNode";
        this.i = "";
        this.k = true;
        this.l = true;
        this.f7892m = new LinkedHashSet();
    }

    @Override // X.C0P1T, X.C0P1W
    public final void LIZJ(C0P0K frame) {
        Runnable runnable;
        Intrinsics.checkNotNullParameter(frame, "frame");
        Object obj = frame.LJI.get("release_task");
        C0P1O c0p1oLJFF = null;
        if (obj instanceof Runnable) {
            runnable = (Runnable) obj;
        } else {
            runnable = null;
        }
        C0P1Y c0p1yLJIJJ = this.a.LJIJJ();
        if (c0p1yLJIJJ != null) {
            c0p1oLJFF = c0p1yLJIJJ.LJFF();
        }
        if (this.a.LJIJI() != null) {
            C0P3F c0p3fLJIJI = this.a.LJIJI();
            if (c0p3fLJIJI != null) {
                c0p3fLJIJI.LIZJ(0L, "Video_VideoSubscribeMixerPushNode pushMixedFrame", new ALambdaS134S0400000_15(this, c0p1oLJFF, runnable, frame, 2));
                return;
            }
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        if (c0p1oLJFF == null) {
            return;
        }
        c0p1oLJFF.LJIIL = c0p1oLJFF.LJIIJJI;
    }
}
