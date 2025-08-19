package com.bytedance.live.livelink.kmp.impl.extend.chorus;

import X.C0P2L;
import X.C0P2S;
import X.C642840P3f;
import X.C642880P3j;
import com.ss.bytertc.engine.data.AudioAlignmentMode;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.type.MediaStreamType;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class ChorusInterceptorManager$init$4 extends FunctionReferenceImpl implements Function1<C0P2L, Unit> {
    public ChorusInterceptorManager$init$4(Object obj) {
        super(1, obj, ChorusInterceptorManager.class, "onRtcRoomEventEx", "onRtcRoomEventEx(Lcom/bytedance/live/livelink/kmp/api/base/event/Event;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0P2L c0p2l) {
        invoke2(c0p2l);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0P2L p0) {
        RemoteStreamKey remoteStreamKey;
        String strLJ;
        RemoteStreamKey remoteStreamKey2;
        String strLJ2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusInterceptorManager chorusInterceptorManager = (ChorusInterceptorManager) this.receiver;
        chorusInterceptorManager.getClass();
        String str = p0.LIZIZ.LIZ;
        HashMap<String, Object> map = p0.LIZJ;
        if (Intrinsics.areEqual(str, "onUserPublishStream")) {
            Object obj = map.get("streamKey");
            if ((obj instanceof RemoteStreamKey) && (remoteStreamKey2 = (RemoteStreamKey) obj) != null) {
                C0P2S c0p2s = chorusInterceptorManager.LIZIZ;
                if (c0p2s.LJI() && (strLJ2 = c0p2s.LJ()) != null && strLJ2.length() != 0 && Intrinsics.areEqual(remoteStreamKey2.userId, c0p2s.LJ())) {
                    if (Intrinsics.areEqual(c0p2s.getRole(), C642840P3f.LIZIZ)) {
                        c0p2s.LJLLLL(c0p2s.LJ(), AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_AUDIOMIXING);
                    }
                    if (Intrinsics.areEqual(c0p2s.getRole(), C642880P3j.LIZIZ)) {
                        c0p2s.LJIILIIL(c0p2s.LJ(), false, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "onUserUnpublishStream")) {
            return;
        }
        Object obj2 = map.get("streamKey");
        if (!(obj2 instanceof RemoteStreamKey) || (remoteStreamKey = (RemoteStreamKey) obj2) == null) {
            return;
        }
        C0P2S c0p2s2 = chorusInterceptorManager.LIZIZ;
        if (!c0p2s2.LJI() || (strLJ = c0p2s2.LJ()) == null || strLJ.length() == 0 || !Intrinsics.areEqual(remoteStreamKey.userId, c0p2s2.LJ()) || !Intrinsics.areEqual(c0p2s2.getRole(), C642840P3f.LIZIZ)) {
            return;
        }
        c0p2s2.LJLLLL(c0p2s2.LJ(), AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_OFF);
    }
}
