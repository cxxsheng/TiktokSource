package com.ss.android.ugc.aweme.miniluna.vip;

import X.C21713119ra;
import X.C2191661AjJ;
import X.C2194571Ao0;
import X.InterfaceC2195121Aot;
import com.luna.biz.entitlement.bean.SubsInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class TrackVipListener implements InterfaceC2195121Aot {
    public static final Lazy<TrackVipListener> b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS344S0000000_46.get$arr$(393));
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(732));

    @Override // X.InterfaceC2195121Aot
    public final void HI0() {
    }

    @Override // X.InterfaceC2195121Aot
    public final void tZ0() {
    }

    public final List<WeakReference<Track>> LIZIZ() {
        return (List) this.a.getValue();
    }

    public TrackVipListener() {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        C2191661AjJ.LIZ().LIZJ(this);
    }

    public final void LIZ() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (LIZIZ()) {
            for (int size = LIZIZ().size() - 1; -1 < size; size--) {
                if (LIZIZ().get(size).get() == null) {
                    LIZIZ().remove(size);
                }
            }
        }
        C21713119ra.LIZIZ.LJ("xcq-test", new Function0<String>() { // from class: com.ss.android.ugc.aweme.miniluna.vip.TrackVipListener$clear$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                return String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
            }
        });
    }

    @Override // X.InterfaceC2195121Aot
    public final void oP() {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        boolean zLJIIIIZZ = C2191661AjJ.LIZ().LJIIIIZZ();
        synchronized (LIZIZ()) {
            for (int size = LIZIZ().size() - 1; -1 < size; size--) {
                Track track = LIZIZ().get(size).get();
                if (track == null) {
                    LIZIZ().remove(size);
                } else if ((C2194571Ao0.LJII(track) && zLJIIIIZZ) || (!C2194571Ao0.LJII(track) && !zLJIIIIZZ)) {
                    track.setPlayerInfo(null);
                }
            }
        }
    }

    @Override // X.InterfaceC2195121Aot
    public final void cW(SubsInfo oldState, SubsInfo newState) {
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        Lazy<VipRefresher> lazy = VipRefresher.f;
        boolean zLJIIIIZZ = C2191661AjJ.LIZ().LJIIIIZZ();
        synchronized (LIZIZ()) {
            for (int size = LIZIZ().size() - 1; -1 < size; size--) {
                Track track = LIZIZ().get(size).get();
                if (track == null) {
                    LIZIZ().remove(size);
                } else if ((C2194571Ao0.LJII(track) && zLJIIIIZZ) || (!C2194571Ao0.LJII(track) && !zLJIIIIZZ)) {
                    track.setPlayerInfo(null);
                }
            }
        }
    }
}
