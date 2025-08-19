package com.bytedance.live.livelink.kmp.impl.core.video;

import X.C0P1L;
import X.C0P1M;
import X.C0P1Y;
import X.C0P2L;
import X.C0P4O;
import X.C0P5A;
import X.C0P9S;
import X.C643010P3w;
import com.bytedance.live.livelink.kmp.api.base.config.Character;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.live.livelink.kmp.api.core.video.VideoPipelineType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class CommonVideoSubscribeManager$init$3 extends FunctionReferenceImpl implements Function1<C0P2L, Unit> {
    public CommonVideoSubscribeManager$init$3(Object obj) {
        super(1, obj, C0P1L.class, "rtcMixerEventCallback", "rtcMixerEventCallback(Lcom/bytedance/live/livelink/kmp/api/base/event/Event;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0P2L c0p2l) {
        invoke2(c0p2l);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0P2L p0) {
        Character characterLIZIZ;
        Character characterLIZIZ2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0P1L c0p1l = (C0P1L) this.receiver;
        c0p1l.getClass();
        if (p0.LIZ == EventCategory.RTC_MIXER_EVENT) {
            C0P5A c0p5a = p0.LIZIZ;
            MixStreamType mixStreamTypeLJI = null;
            if (Intrinsics.areEqual(c0p5a, C643010P3w.LIZIZ)) {
                C0P1M c0p1mLIZ = c0p1l.LIZ.LIZ();
                if (c0p1mLIZ != null) {
                    characterLIZIZ2 = c0p1mLIZ.LIZIZ();
                } else {
                    characterLIZIZ2 = null;
                }
                if (characterLIZIZ2 == Character.ANCHOR) {
                    C0P1M c0p1mLIZ2 = c0p1l.LIZ.LIZ();
                    if (c0p1mLIZ2 != null) {
                        mixStreamTypeLJI = c0p1mLIZ2.LJI();
                    }
                    if (mixStreamTypeLJI == MixStreamType.RTC_CLIENT_MIX) {
                        C0P9S.LIZJ("Video_VideoSubscribeManager", "startRtcClientStreamMixer call");
                        c0p1l.LJIIIZ = true;
                        c0p1l.LJIIJJI = 0L;
                        c0p1l.LJIIL = 0L;
                        c0p1l.LIZJ();
                        return;
                    }
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(c0p5a, C0P4O.LIZIZ)) {
                return;
            }
            C0P1M c0p1mLIZ3 = c0p1l.LIZ.LIZ();
            if (c0p1mLIZ3 != null) {
                characterLIZIZ = c0p1mLIZ3.LIZIZ();
            } else {
                characterLIZIZ = null;
            }
            if (characterLIZIZ != Character.ANCHOR) {
                return;
            }
            C0P1M c0p1mLIZ4 = c0p1l.LIZ.LIZ();
            if (c0p1mLIZ4 != null) {
                mixStreamTypeLJI = c0p1mLIZ4.LJI();
            }
            if (mixStreamTypeLJI != MixStreamType.RTC_CLIENT_MIX) {
                return;
            }
            C0P9S.LIZJ("Video_VideoSubscribeManager", "stopRtcClientStreamMixer call");
            c0p1l.LJIIIZ = false;
            c0p1l.LJIIJ = false;
            c0p1l.LJIIJJI = 0L;
            c0p1l.LJIIL = 0L;
            C0P9S.LIZJ("Video_VideoSubscribeManager", "destroyRtcMixPushNodes call");
            C0P1Y c0p1yLJIJJ = c0p1l.LIZ.LJIJJ();
            if (c0p1yLJIJJ != null) {
                c0p1yLJIJJ.LIZ(VideoPipelineType.VIDEO_RTC_SUBSCRIBE_PIPELINE, "VideoSubscribeMixerInputNode");
            }
            C0P1Y c0p1yLJIJJ2 = c0p1l.LIZ.LJIJJ();
            if (c0p1yLJIJJ2 != null) {
                c0p1yLJIJJ2.LIZ(VideoPipelineType.VIDEO_RTC_SUBSCRIBE_PIPELINE, "VideoSubscribeMixerPushNode");
            }
            C0P1Y c0p1yLJIJJ3 = c0p1l.LIZ.LJIJJ();
            if (c0p1yLJIJJ3 == null) {
                return;
            }
            c0p1yLJIJJ3.LIZ(VideoPipelineType.VIDEO_RTC_SUBSCRIBE_PIPELINE, "VideoSubscribeMixerFilterNode");
        }
    }
}
