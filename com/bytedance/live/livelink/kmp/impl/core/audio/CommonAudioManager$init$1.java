package com.bytedance.live.livelink.kmp.impl.core.audio;

import X.C0P1F;
import X.C0P1M;
import X.C0P2L;
import X.C0P2M;
import X.C0P2N;
import X.C0P5L;
import X.InterfaceC642540P2b;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.StreamIndex;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class CommonAudioManager$init$1 extends FunctionReferenceImpl implements Function1<C0P2L, Unit> {
    public CommonAudioManager$init$1(Object obj) {
        super(1, obj, CommonAudioManager.class, "rtcEngineTalkingStatusEventCB", "rtcEngineTalkingStatusEventCB(Lcom/bytedance/live/livelink/kmp/api/base/event/Event;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0P2L c0p2l) {
        invoke2(c0p2l);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0P2L p0) {
        Object obj;
        Object obj2;
        RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr;
        Object obj3;
        LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr;
        int iIntValue;
        boolean z;
        String str;
        C0P2M c0p2m;
        String str2;
        String str3;
        C0P2M c0p2m2;
        Integer num;
        Intrinsics.checkNotNullParameter(p0, "p0");
        CommonAudioManager commonAudioManager = (CommonAudioManager) this.receiver;
        commonAudioManager.getClass();
        if (p0.LIZ == EventCategory.RTC_ENGINE_EVENT) {
            String str4 = p0.LIZIZ.LIZ;
            int iHashCode = str4.hashCode();
            if (iHashCode != -1417685448) {
                if (iHashCode != -891080437) {
                    if (iHashCode == 765010641 && str4.equals("onLocalAudioPropertiesReport")) {
                        HashMap<String, Object> map = p0.LIZJ;
                        if (map != null) {
                            obj3 = map.get("audioPropertiesInfos");
                        } else {
                            obj3 = null;
                        }
                        if ((obj3 instanceof LocalAudioPropertiesInfo[]) && (localAudioPropertiesInfoArr = (LocalAudioPropertiesInfo[]) obj3) != null) {
                            C0P1M c0p1mLIZ = commonAudioManager.LIZ.LIZ();
                            if (c0p1mLIZ != null) {
                                Object objLIZ = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "volumeThreshold");
                                if ((objLIZ instanceof Integer) && (num = (Integer) objLIZ) != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            } else {
                                iIntValue = 30;
                            }
                            String[] strArr = new String[1];
                            boolean[] zArr = new boolean[1];
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[1];
                            StreamIndex streamIndex = StreamIndex.STREAM_INDEX_MAIN;
                            if (commonAudioManager.LJIIIZ) {
                                streamIndex = StreamIndex.STREAM_INDEX_3RD;
                            }
                            int length = localAudioPropertiesInfoArr.length;
                            boolean z2 = false;
                            for (int i = 0; i < length; i++) {
                                LocalAudioPropertiesInfo localAudioPropertiesInfo = localAudioPropertiesInfoArr[i];
                                if (localAudioPropertiesInfo.streamIndex == streamIndex) {
                                    int i2 = localAudioPropertiesInfo.audioPropertiesInfo.linearVolume;
                                    if (i2 > iIntValue) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    C0P2N c0p2n = commonAudioManager.LIZJ;
                                    if (c0p2n != null && (c0p2m2 = c0p2n.LIZJ) != null) {
                                        str = c0p2m2.LJ;
                                    } else {
                                        str = null;
                                    }
                                    strArr[0] = str;
                                    zArr[0] = z;
                                    iArr[0] = i2;
                                    iArr2[0] = localAudioPropertiesInfoArr[i].audioPropertiesInfo.vad;
                                    if (c0p2n != null && (c0p2m = c0p2n.LIZJ) != null && (str2 = c0p2m.LJ) != null) {
                                        if (commonAudioManager.LJIJ(commonAudioManager.LJIIZILJ(), str2) != z) {
                                            str3 = null;
                                            z2 = true;
                                        } else {
                                            str3 = null;
                                        }
                                        commonAudioManager.LJJII(str3, str2, z);
                                    }
                                }
                            }
                            InterfaceC642540P2b interfaceC642540P2bLJIILL = commonAudioManager.LIZ.LJIILL();
                            if (interfaceC642540P2bLJIILL != null) {
                                interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.AUDIO_MANAGER, C0P5L.LIZIZ, MapsKt__MapsKt.hashMapOf(TuplesKt.to("updateMixTalkingState", Boolean.valueOf(z2)), TuplesKt.to("ids", strArr), TuplesKt.to("talkStates", zArr), TuplesKt.to("volumes", iArr), TuplesKt.to("vads", iArr2))));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                Object obj4 = null;
                if (str4.equals("onRemoteAudioPropertiesReportEx")) {
                    HashMap<String, Object> map2 = p0.LIZJ;
                    if (map2 != null) {
                        obj4 = map2.get("audioPropertiesInfos");
                    }
                    if ((obj4 instanceof RemoteAudioPropertiesInfo[]) && (remoteAudioPropertiesInfoArr = (RemoteAudioPropertiesInfo[]) obj4) != null) {
                        commonAudioManager.LJIJI(false, remoteAudioPropertiesInfoArr);
                        return;
                    }
                    return;
                }
                return;
            }
            Object obj5 = null;
            if (str4.equals("onRemoteAudioPropertiesReport")) {
                HashMap<String, Object> map3 = p0.LIZJ;
                if (map3 != null) {
                    obj = map3.get("audioPropertiesInfos");
                } else {
                    obj = null;
                }
                if (!(obj instanceof RemoteAudioPropertiesInfo[])) {
                    obj = null;
                }
                HashMap<String, Object> map4 = p0.LIZJ;
                if (map4 != null) {
                    obj2 = map4.get("totalRemoteVolume");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof Integer) {
                    obj5 = obj2;
                }
                ALambdaS952S0100000_15 aLambdaS952S0100000_15 = new ALambdaS952S0100000_15(commonAudioManager, 89);
                if (obj != null && obj5 != null) {
                    aLambdaS952S0100000_15.invoke(obj, obj5);
                }
            }
        }
    }
}
