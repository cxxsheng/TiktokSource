package kotlin.jvm.internal;

import X.C13F5;
import X.C13QJ;
import X.C13QU;
import X.C20020913Fc;
import X.C20285214It;
import X.C20285714Iy;
import X.InterfaceC20285514Iw;
import X.InterfaceC20285614Ix;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.ContextTargetAwemeManager;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.tools.music.ability.uniplayer.player.UniMusicPlaySession;
import com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.android.ugc.playerkit.model.ExCacheDir;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ttvideoengine.SeekCompletionListener;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public class ALambdaS128S0201000_40 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS128S0201000_40 aLambdaS128S0201000_40) {
        ((DVideoPreloadManager) aLambdaS128S0201000_40.l1).LIZLLL.LJIIJJI((ExCacheDir) aLambdaS128S0201000_40.l0, aLambdaS128S0201000_40.i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.14Iv] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS128S0201000_40 aLambdaS128S0201000_40) {
        final WeakReference weakReference = new WeakReference((InterfaceC20285614Ix) aLambdaS128S0201000_40.l0);
        final C20285714Iy c20285714IyLJII = ((UniMusicPlaySession) aLambdaS128S0201000_40.l1).LJII();
        int i = aLambdaS128S0201000_40.i2;
        final ?? r2 = new InterfaceC20285514Iw() { // from class: X.14Iv
            @Override // X.InterfaceC20285514Iw
            public final void onCompletion(boolean z) {
                InterfaceC20285614Ix interfaceC20285614Ix = weakReference.get();
                if (interfaceC20285614Ix != null) {
                    interfaceC20285614Ix.onCompletion(z);
                }
            }
        };
        c20285714IyLJII.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seek. seekTime: ");
        sb.append(i);
        C20285214It.LIZJ(StringBuilderCache.release(sb));
        c20285714IyLJII.LIZ().seekTo(i, new SeekCompletionListener() { // from class: X.14Iu
            @Override // com.ss.ttvideoengine.SeekCompletionListener
            public final void onCompletion(boolean z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("seek result: ");
                sb2.append(z);
                C20285214It.LIZJ(StringBuilderCache.release(sb2));
                InterfaceC20285514Iw interfaceC20285514Iw = r2;
                if (interfaceC20285514Iw != null) {
                    interfaceC20285514Iw.onCompletion(z);
                }
                c20285714IyLJII.getClass();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS128S0201000_40 aLambdaS128S0201000_40) {
        AwemeAdRankPitayaService awemeAdRankPitayaService = AwemeAdRankPitayaService.LIZ;
        AwemeAdRankPitayaService.LJIIJ = (C13F5) aLambdaS128S0201000_40.l1;
        AwemeAdRankPitayaService awemeAdRankPitayaService2 = AwemeAdRankPitayaService.LIZ;
        Aweme aweme = (Aweme) aLambdaS128S0201000_40.l0;
        if (aweme != null) {
            Lazy<AdPitayaReRankClientAbModel> lazy = ContextTargetAwemeManager.LIZ;
            String groupIdForMob = aweme.getGroupIdForMob();
            if (groupIdForMob == null) {
                groupIdForMob = "";
            }
            if (C20020913Fc.LIZIZ(groupIdForMob) != null) {
                awemeAdRankPitayaService2.LJIILLIIL(5, "context_target_aweme_show", "有刷广告绑定的自然内容视频展示", null);
            }
        }
        if (awemeAdRankPitayaService2.LJIIJ() != -1 || aLambdaS128S0201000_40.i2 <= 1) {
            if (aLambdaS128S0201000_40.i2 > awemeAdRankPitayaService2.LJIIJ()) {
                AwemeAdRankPitayaService.LIZJ = aLambdaS128S0201000_40.i2;
            }
            AwemeAdRankPitayaService.LIZJ = Math.max(AwemeAdRankPitayaService.LIZJ, aLambdaS128S0201000_40.i2);
            if (awemeAdRankPitayaService2.LJIIIIZZ().LJIIZILJ()) {
                awemeAdRankPitayaService2.LJIJJ(0, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS128S0201000_40 aLambdaS128S0201000_40) {
        boolean z;
        if (((DVideoPreloadManager) aLambdaS128S0201000_40.l1).LJ) {
            DVideoPreloadManager.LJL((SimVideoUrlModel) aLambdaS128S0201000_40.l0);
            if (((DVideoPreloadManager) aLambdaS128S0201000_40.l1).LIZ.booleanValue()) {
                ICacheManager.LIZ.getClass();
                C13QJ c13qjLIZLLL = C13QU.LIZ().LIZLLL((SimVideoUrlModel) aLambdaS128S0201000_40.l0, ICacheManager.CacheMode.FirstMemoryThenDisk);
                int i = aLambdaS128S0201000_40.i2;
                if (!c13qjLIZLLL.LJFF() && c13qjLIZLLL.LIZIZ() < i) {
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            return Boolean.valueOf(((DVideoPreloadManager) aLambdaS128S0201000_40.l1).LIZLLL.isCacheAboveOrComplete((SimVideoUrlModel) aLambdaS128S0201000_40.l0, aLambdaS128S0201000_40.i2));
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS128S0201000_40 r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS128S0201000_40.invoke$1(kotlin.jvm.internal.ALambdaS128S0201000_40):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0201000_40(C13F5 c13f5, Aweme aweme, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c13f5;
        this.l0 = aweme;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0201000_40(Aweme aweme, int i, C13F5 c13f5, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = aweme;
        this.i2 = i;
        this.l1 = c13f5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0201000_40(DVideoPreloadManager dVideoPreloadManager, ExCacheDir exCacheDir, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = dVideoPreloadManager;
        this.l0 = exCacheDir;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0201000_40(DVideoPreloadManager dVideoPreloadManager, SimVideoUrlModel simVideoUrlModel, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = dVideoPreloadManager;
        this.l0 = simVideoUrlModel;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S0201000_40(InterfaceC20285614Ix interfaceC20285614Ix, UniMusicPlaySession uniMusicPlaySession, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = interfaceC20285614Ix;
        this.l1 = uniMusicPlaySession;
        this.i2 = i;
    }
}
