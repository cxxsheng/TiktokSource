package kotlin.jvm.internal;

import X.C0P1F;
import X.C0P1M;
import X.C0P20;
import X.C0P2B;
import X.C0P2N;
import X.C0P35;
import X.C0P3F;
import X.C0P9P;
import X.C0P9S;
import X.C642330P1g;
import X.C642440P1r;
import X.C642490P1w;
import X.InterfaceC642410P1o;
import X.InterfaceC642710P2s;
import com.bytedance.android.live.profit.format.voicechat.rtc.ProfitRTCService;
import com.bytedance.live.livelink.kmp.impl.core.link.LinkManager;
import com.bytedance.live.livelink.kmp.impl.extend.spatialaudio.SpatialAudioManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.VideoEncoderConfig;
import com.ss.bytertc.engine.audio.ISpatialAudio;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class ALambdaS67S2100000_15 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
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
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS67S2100000_15 aLambdaS67S2100000_15) {
        C0P20 c0p20LIZJ;
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = ((LinkManager) aLambdaS67S2100000_15.l2).LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(aLambdaS67S2100000_15.s1)) != null) {
            c0p20LIZJ.LIZ(aLambdaS67S2100000_15.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS67S2100000_15 aLambdaS67S2100000_15) {
        ISpatialAudio iSpatialAudioLJIIJ = C642490P1w.LJIIJ((SpatialAudioManager) aLambdaS67S2100000_15.l2, aLambdaS67S2100000_15.s0);
        if (iSpatialAudioLJIIJ != null) {
            iSpatialAudioLJIIJ.removeRemotePosition(aLambdaS67S2100000_15.s1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS67S2100000_15 aLambdaS67S2100000_15) {
        CopyOnWriteArrayList<C0P9P> copyOnWriteArrayList = ((ProfitRTCService) aLambdaS67S2100000_15.l2).b;
        String str = aLambdaS67S2100000_15.s1;
        String str2 = aLambdaS67S2100000_15.s0;
        Iterator<C0P9P> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().onRoomMessageReceived(str, str2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS67S2100000_15 aLambdaS67S2100000_15) {
        C0P20 c0p20LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveRTCRoom for ");
        sb.append(aLambdaS67S2100000_15.s0);
        sb.append(" from ");
        sb.append(aLambdaS67S2100000_15.s1);
        C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = ((LinkManager) aLambdaS67S2100000_15.l2).LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(aLambdaS67S2100000_15.s0)) != null) {
            LinkManager linkManager = (LinkManager) aLambdaS67S2100000_15.l2;
            String str = aLambdaS67S2100000_15.s0;
            String str2 = aLambdaS67S2100000_15.s1;
            C0P3F c0p3fLJIJI = linkManager.LIZ.LJIJI();
            if (c0p3fLJIJI != null) {
                c0p3fLJIJI.LIZIZ(0L, "LinkManager-leaveRoom", new ALambdaS39S2200000_15(str, str2, c0p20LIZJ, linkManager, 1));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS67S2100000_15 aLambdaS67S2100000_15) throws JSONException {
        C0P2N c0p2n;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRtcExtInfo config ");
        sb.append(aLambdaS67S2100000_15.s0);
        C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
        C0P1M c0p1mLIZ = ((LinkManager) aLambdaS67S2100000_15.l2).LIZ.LIZ();
        if (c0p1mLIZ != null) {
            String info = aLambdaS67S2100000_15.s1;
            Intrinsics.checkNotNullParameter(info, "info");
            c0p1mLIZ.LJIILJJIL = info;
            C0P1F.LIZIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "rtcExtInfo", info);
        }
        C0P2B.LIZ(((LinkManager) aLambdaS67S2100000_15.l2).LIZ, aLambdaS67S2100000_15.s1);
        C0P35 c0p35LIZJ = ((LinkManager) aLambdaS67S2100000_15.l2).LIZ.LIZJ();
        if (c0p35LIZJ != null && (c0p2n = (C0P2N) c0p35LIZJ.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) != null) {
            LinkManager linkManager = (LinkManager) aLambdaS67S2100000_15.l2;
            linkManager.LJJI(c0p2n.LIZIZ);
            C642440P1r c642440P1r = c0p2n.LIZLLL;
            if (c642440P1r != null) {
                C642330P1g c642330P1gLIZ = c642440P1r.LIZ(linkManager.LJIILIIL());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateRtcExtInfo setVideoEncoderConfig ");
                sb2.append(c642330P1gLIZ);
                C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb2));
                InterfaceC642410P1o interfaceC642410P1oLJIILJJIL = linkManager.LJIILJJIL();
                if (interfaceC642410P1oLJIILJJIL != null) {
                    interfaceC642410P1oLJIILJJIL.LJJIII(new VideoEncoderConfig(c642330P1gLIZ.LJ, c642330P1gLIZ.LIZLLL, c642330P1gLIZ.LIZJ, c642330P1gLIZ.LIZ, c642330P1gLIZ.LIZIZ), "LinkManager-updateRtcExtInfo");
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S2100000_15(String str, String str2, LinkManager linkManager, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = linkManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S2100000_15(SpatialAudioManager spatialAudioManager, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = spatialAudioManager;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S2100000_15(ProfitRTCService profitRTCService, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = profitRTCService;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S2100000_15(String str, LinkManager linkManager, String str2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = linkManager;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S2100000_15(LinkManager linkManager, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = linkManager;
        this.s1 = str;
        this.s0 = str2;
    }
}
