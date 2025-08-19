package com.bytedance.live.livelink.kmp.impl.core.sei;

import X.C0P1F;
import X.C0P1M;
import X.C0P22;
import X.C0P2L;
import X.C0P5L;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class CommonSeiManager$init$2 extends FunctionReferenceImpl implements Function1<C0P2L, Unit> {
    public CommonSeiManager$init$2(Object obj) {
        super(1, obj, CommonSeiManager.class, "seiUpdateByTalkingStateChange", "seiUpdateByTalkingStateChange(Lcom/bytedance/live/livelink/kmp/api/base/event/Event;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0P2L c0p2l) {
        invoke2(c0p2l);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0P2L p0) {
        Boolean bool;
        int iIntValue;
        Integer num;
        C0P22 c0p22LJIJ;
        C0P22 c0p22LJIJ2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        CommonSeiManager commonSeiManager = (CommonSeiManager) this.receiver;
        commonSeiManager.getClass();
        if (p0.LIZ == EventCategory.AUDIO_MANAGER && Intrinsics.areEqual(p0.LIZIZ, C0P5L.LIZIZ)) {
            HashMap<String, Object> map = p0.LIZJ;
            Object obj = null;
            if (map != null) {
                obj = map.get("updateMixTalkingState");
            }
            if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                boolean zBooleanValue = bool.booleanValue();
                C0P1M c0p1mLIZ = commonSeiManager.LIZ.LIZ();
                if (c0p1mLIZ != null) {
                    if (!c0p1mLIZ.LJIILJJIL()) {
                        if (zBooleanValue && (c0p22LJIJ2 = commonSeiManager.LIZ.LJIJ()) != null) {
                            c0p22LJIJ2.LJFF(false, false);
                            return;
                        }
                        return;
                    }
                    if (zBooleanValue) {
                        commonSeiManager.LIZJ = true;
                        if (c0p1mLIZ.LJI() == MixStreamType.SERVER_MIX && (c0p22LJIJ = commonSeiManager.LIZ.LJIJ()) != null) {
                            c0p22LJIJ.LJFF(false, false);
                        }
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (!commonSeiManager.LIZJ) {
                        return;
                    }
                    long j = jCurrentTimeMillis - commonSeiManager.LJ;
                    Object objLIZ = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "updateTalkSeiInterval");
                    if ((objLIZ instanceof Integer) && (num = (Integer) objLIZ) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = c0p1mLIZ.LJJIJIIJIL;
                    }
                    if (j < iIntValue || !c0p1mLIZ.LJIILLIIL()) {
                        return;
                    }
                    C0P22 c0p22LJIJ3 = commonSeiManager.LIZ.LJIJ();
                    if (c0p22LJIJ3 != null) {
                        c0p22LJIJ3.LJFF(false, false);
                    }
                    commonSeiManager.LJ = jCurrentTimeMillis;
                    commonSeiManager.LIZJ = false;
                }
            }
        }
    }
}
