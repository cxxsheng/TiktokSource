package com.bytedance.live.livelink.kmp.impl.extend.chorus;

import X.C0P2S;
import X.C642840P3f;
import X.C642880P3j;
import com.ss.bytertc.engine.data.AudioAlignmentMode;
import com.ss.bytertc.engine.type.MediaStreamType;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusInterceptorManager$onRtcRoomEvent$func$2 extends FunctionReferenceImpl implements Function1<String, C0P2S> {
    public ChorusInterceptorManager$onRtcRoomEvent$func$2(Object obj) {
        super(1, obj, ChorusInterceptorManager.class, "onUserUnpublishStreamAudio", "onUserUnpublishStreamAudio(Ljava/lang/String;)Lcom/bytedance/live/livelink/kmp/impl/extend/chorus/ChorusScope;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C0P2S invoke(String p0) {
        String strLJ;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0P2S c0p2s = ((ChorusInterceptorManager) this.receiver).LIZIZ;
        if (c0p2s.LJI() && (strLJ = c0p2s.LJ()) != null && strLJ.length() != 0 && Intrinsics.areEqual(p0, c0p2s.LJ())) {
            if (Intrinsics.areEqual(c0p2s.getRole(), C642840P3f.LIZIZ)) {
                c0p2s.LJLLLL(c0p2s.LJ(), AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_AUDIOMIXING);
            }
            if (Intrinsics.areEqual(c0p2s.getRole(), C642880P3j.LIZIZ)) {
                c0p2s.LJIILIIL(c0p2s.LJ(), false, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
            }
        }
        return c0p2s;
    }
}
