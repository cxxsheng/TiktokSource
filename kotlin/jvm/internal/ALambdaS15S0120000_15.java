package kotlin.jvm.internal;

import X.C0P1F;
import X.C0P1M;
import X.C0P22;
import X.C642490P1w;
import X.C642810P3c;
import X.C642830P3e;
import com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusManager;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import com.ss.bytedance.ies.videoclip.api.timeline.ITimeLine;
import com.ss.bytertc.engine.live.ChorusCacheSyncMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class ALambdaS15S0120000_15 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S0120000_15 aLambdaS15S0120000_15) {
        if (aLambdaS15S0120000_15.z1) {
            SoloKtvTimelineManager soloKtvTimelineManager = (SoloKtvTimelineManager) aLambdaS15S0120000_15.l0;
            final boolean z = aLambdaS15S0120000_15.z2;
            ITimeLine iTimeLine = soloKtvTimelineManager.LJIIIIZZ;
            if (iTimeLine != null) {
                iTimeLine.notifyUpdate(new Function2<IPlayer, Boolean, Unit>() { // from class: com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager$notifyUpdate$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(IPlayer iPlayer, Boolean bool) {
                        IPlayer _player = iPlayer;
                        boolean zBooleanValue = bool.booleanValue();
                        Intrinsics.checkNotNullParameter(_player, "_player");
                        if (zBooleanValue) {
                            _player.play();
                            if (!z) {
                                _player.pause();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S0120000_15 aLambdaS15S0120000_15) {
        MixStreamType mixStreamTypeLJI;
        C0P1M c0p1mLIZIZ;
        if (C642490P1w.LJFF((ChorusManager) aLambdaS15S0120000_15.l0) != null) {
            C0P1M c0p1mLIZIZ2 = C642490P1w.LIZIZ((ChorusManager) aLambdaS15S0120000_15.l0);
            if (c0p1mLIZIZ2 != null) {
                boolean z = aLambdaS15S0120000_15.z2;
                c0p1mLIZIZ2.LJJJJIZL = z;
                C0P1F.LIZIZ(c0p1mLIZIZ2, c0p1mLIZIZ2.LIZ, "chorusOnlySendPts", Boolean.valueOf(z));
            }
            boolean z2 = aLambdaS15S0120000_15.z1;
            if (!z2 && aLambdaS15S0120000_15.z2) {
                ((ChorusManager) aLambdaS15S0120000_15.l0).LJZ(ChorusCacheSyncMode.CHORUS_CACHE_SYNC_MODE_RETRANSMITTER);
            } else {
                if (z2) {
                    C0P1M c0p1mLIZIZ3 = C642490P1w.LIZIZ((ChorusManager) aLambdaS15S0120000_15.l0);
                    if (c0p1mLIZIZ3 != null) {
                        c0p1mLIZIZ3.LJIIZILJ(C642810P3c.LIZIZ);
                    }
                    ChorusManager chorusManager = (ChorusManager) aLambdaS15S0120000_15.l0;
                    C642810P3c c642810P3c = C642810P3c.LIZIZ;
                    chorusManager.getClass();
                    Intrinsics.checkNotNullParameter(c642810P3c, "<set-?>");
                    chorusManager.LJIJI = c642810P3c;
                    C0P1M c0p1mLIZIZ4 = C642490P1w.LIZIZ((ChorusManager) aLambdaS15S0120000_15.l0);
                    if (c0p1mLIZIZ4 != null) {
                        mixStreamTypeLJI = c0p1mLIZIZ4.LJI();
                    } else {
                        mixStreamTypeLJI = null;
                    }
                    if (mixStreamTypeLJI == MixStreamType.CLIENT_MIX && (c0p1mLIZIZ = C642490P1w.LIZIZ((ChorusManager) aLambdaS15S0120000_15.l0)) != null && !c0p1mLIZIZ.LIZJ()) {
                        ((ChorusManager) aLambdaS15S0120000_15.l0).getClass();
                    }
                } else {
                    ChorusManager chorusManager2 = (ChorusManager) aLambdaS15S0120000_15.l0;
                    C642830P3e c642830P3e = C642830P3e.LIZIZ;
                    chorusManager2.getClass();
                    Intrinsics.checkNotNullParameter(c642830P3e, "<set-?>");
                    chorusManager2.LJIJI = c642830P3e;
                    C0P1M c0p1mLIZIZ5 = C642490P1w.LIZIZ((ChorusManager) aLambdaS15S0120000_15.l0);
                    if (c0p1mLIZIZ5 != null) {
                        c0p1mLIZIZ5.LJIIZILJ(c642830P3e);
                    }
                }
                C0P22 c0p22LJII = C642490P1w.LJII((ChorusManager) aLambdaS15S0120000_15.l0);
                if (c0p22LJII != null) {
                    c0p22LJII.LJFF(true, true);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0120000_15(boolean z, SoloKtvTimelineManager soloKtvTimelineManager, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = soloKtvTimelineManager;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0120000_15(ChorusManager chorusManager, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l0 = chorusManager;
        this.z2 = z;
        this.z1 = z2;
    }
}
