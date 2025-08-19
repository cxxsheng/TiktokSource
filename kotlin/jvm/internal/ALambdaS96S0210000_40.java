package kotlin.jvm.internal;

import X.C13QU;
import android.view.Surface;
import com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager;
import com.ss.android.ugc.aweme.video.simplayer.tt.TTAsyncSimPlayer;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public class ALambdaS96S0210000_40 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS96S0210000_40 aLambdaS96S0210000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.setMidRollSurface((Surface) aLambdaS96S0210000_40.l0, aLambdaS96S0210000_40.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS96S0210000_40 aLambdaS96S0210000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.setSurface((Surface) aLambdaS96S0210000_40.l0, aLambdaS96S0210000_40.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS96S0210000_40 aLambdaS96S0210000_40) {
        String urlKey;
        SimUrlModel playAddr;
        DVideoPreloadManager dVideoPreloadManager = (DVideoPreloadManager) aLambdaS96S0210000_40.l1;
        if (dVideoPreloadManager.LJ) {
            if (dVideoPreloadManager.LIZ.booleanValue()) {
                DVideoPreloadManager dVideoPreloadManager2 = (DVideoPreloadManager) aLambdaS96S0210000_40.l1;
                SimBitRate simBitRate = (SimBitRate) aLambdaS96S0210000_40.l0;
                boolean z = aLambdaS96S0210000_40.z2;
                dVideoPreloadManager2.getClass();
                if (z) {
                    if (simBitRate != null && (playAddr = simBitRate.getPlayAddr()) != null) {
                        urlKey = playAddr.getFileHash();
                        if (urlKey == null) {
                        }
                    }
                    urlKey = "";
                } else {
                    if (simBitRate != null) {
                        urlKey = simBitRate.getUrlKey();
                        if (urlKey == null) {
                        }
                    }
                    urlKey = "";
                }
                ICacheManager.LIZ.getClass();
                return Long.valueOf(C13QU.LIZ().LJFF(urlKey).LIZJ());
            }
            return Long.valueOf(((DVideoPreloadManager) aLambdaS96S0210000_40.l1).LIZLLL.LJIJI((SimBitRate) aLambdaS96S0210000_40.l0, aLambdaS96S0210000_40.z2));
        }
        return 0L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0210000_40(TTAsyncSimPlayer tTAsyncSimPlayer, Surface surface, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = tTAsyncSimPlayer;
        this.l0 = surface;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0210000_40(DVideoPreloadManager dVideoPreloadManager, SimBitRate simBitRate, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = dVideoPreloadManager;
        this.l0 = simBitRate;
        this.z2 = z;
    }
}
