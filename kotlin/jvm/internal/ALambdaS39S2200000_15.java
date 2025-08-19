package kotlin.jvm.internal;

import X.C0P20;
import X.C0P23;
import X.C0P2U;
import X.C0P2V;
import X.C0P9S;
import X.C642490P1w;
import X.C659990Pnu;
import X.InterfaceC642710P2s;
import X.InterfaceC660150PoA;
import com.bytedance.android.live.soloktv.view.MvControlTabWrapper;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.live.livelink.kmp.impl.core.link.LinkManager;
import com.bytedance.live.livelink.kmp.impl.extend.spatialaudio.SpatialAudioManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.audio.ISpatialAudio;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public class ALambdaS39S2200000_15 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS39S2200000_15 aLambdaS39S2200000_15) {
        ISpatialAudio iSpatialAudioLJIIJ = C642490P1w.LJIIJ((SpatialAudioManager) aLambdaS39S2200000_15.l3, aLambdaS39S2200000_15.s0);
        if (iSpatialAudioLJIIJ != null) {
            iSpatialAudioLJIIJ.updateRemotePosition(aLambdaS39S2200000_15.s1, C0P23.LIZ((C0P2U) aLambdaS39S2200000_15.l2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S2200000_15 aLambdaS39S2200000_15) {
        InterfaceC660150PoA second;
        ((MvControlTabWrapper) aLambdaS39S2200000_15.l3).LJJII.remove(((KtvMVInfo) aLambdaS39S2200000_15.l2).getVideoId());
        Pair<Integer, ? extends InterfaceC660150PoA> pair = ((MvControlTabWrapper) aLambdaS39S2200000_15.l3).LJJ;
        if (pair != null) {
            second = pair.getSecond();
        } else {
            second = null;
        }
        if ((second instanceof C659990Pnu) && Intrinsics.areEqual((KtvMVInfo) aLambdaS39S2200000_15.l2, ((C659990Pnu) second).LIZ)) {
            ((MvControlTabWrapper) aLambdaS39S2200000_15.l3).LJI.invoke(CollectionsKt__CollectionsKt.arrayListOf(aLambdaS39S2200000_15.s1), aLambdaS39S2200000_15.s0, ((KtvMVInfo) aLambdaS39S2200000_15.l2).getVideoId());
        }
        ((MvControlTabWrapper) aLambdaS39S2200000_15.l3).LJFF((KtvMVInfo) aLambdaS39S2200000_15.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S2200000_15 aLambdaS39S2200000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveRTCRoom ");
        sb.append(aLambdaS39S2200000_15.s0);
        sb.append(" from ");
        sb.append(aLambdaS39S2200000_15.s1);
        C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
        ((C0P20) aLambdaS39S2200000_15.l2).leaveRoom();
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = ((LinkManager) aLambdaS39S2200000_15.l3).LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ != null) {
            interfaceC642710P2sLJIIIIZZ.destroy(aLambdaS39S2200000_15.s0);
        }
        C0P2V c0p2vLJI = ((LinkManager) aLambdaS39S2200000_15.l3).LIZ.LJI();
        if (c0p2vLJI != null) {
            c0p2vLJI.LIZIZ(aLambdaS39S2200000_15.s0, aLambdaS39S2200000_15.s1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S2200000_15(String str, String str2, C0P20 c0p20, LinkManager linkManager, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = c0p20;
        this.l3 = linkManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S2200000_15(MvControlTabWrapper mvControlTabWrapper, KtvMVInfo ktvMVInfo, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = mvControlTabWrapper;
        this.l2 = ktvMVInfo;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S2200000_15(SpatialAudioManager spatialAudioManager, String str, String str2, C0P2U c0p2u, int i) {
        super(0);
        this.$t = i;
        this.l3 = spatialAudioManager;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = c0p2u;
    }
}
