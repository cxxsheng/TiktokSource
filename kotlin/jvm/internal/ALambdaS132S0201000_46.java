package kotlin.jvm.internal;

import X.C1BKR;
import X.InterfaceC933860aIf;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFPageChangeComponent;
import com.ss.android.ugc.aweme.miniluna.vip.LunaCJBridgeObserver;
import com.ss.android.ugc.aweme.miniluna.vip.model.PayChannel;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.LyricsViewController;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.viewholder.LyricView;
import com.ss.android.ugc.aweme.specact.feedtab.FeedTabUgServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public class ALambdaS132S0201000_46 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS132S0201000_46 aLambdaS132S0201000_46) {
        LyricsViewController lyricsViewController = (LyricsViewController) aLambdaS132S0201000_46.l1;
        lyricsViewController.LJIIIIZZ = false;
        View viewFindViewByPosition = ((LinearLayoutManager) aLambdaS132S0201000_46.l0).findViewByPosition(aLambdaS132S0201000_46.i2);
        if (viewFindViewByPosition instanceof LyricView) {
            lyricsViewController.LJ = (LyricView) viewFindViewByPosition;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS132S0201000_46 aLambdaS132S0201000_46) {
        Fragment fragmentCq0;
        IMFPageAbility iMFPageAbility = (IMFPageAbility) aLambdaS132S0201000_46.l0;
        if (iMFPageAbility != null) {
            fragmentCq0 = iMFPageAbility.cq0(aLambdaS132S0201000_46.i2);
        } else {
            fragmentCq0 = null;
        }
        ((MFPageChangeComponent) aLambdaS132S0201000_46.l1).getClass();
        if (fragmentCq0 != null && ((fragmentCq0 instanceof InterfaceC933860aIf) || C1BKR.LIZIZ.LJII(fragmentCq0) || FeedTabUgServiceImpl.LIZLLL().LIZ(fragmentCq0))) {
            Intrinsics.checkNotNull(fragmentCq0);
            fragmentCq0.setUserVisibleHint(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS132S0201000_46 aLambdaS132S0201000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkOrder -> start, code: ");
        sb.append(aLambdaS132S0201000_46.i2);
        sb.append(", payMethod: ");
        sb.append((PayChannel) aLambdaS132S0201000_46.l0);
        sb.append(", orderId:");
        sb.append(((LunaCJBridgeObserver) aLambdaS132S0201000_46.l1).LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS132S0201000_46 aLambdaS132S0201000_46) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkOrder -> start, code: ");
        sb.append(aLambdaS132S0201000_46.i2);
        sb.append(", payMethod: ");
        sb.append((PayChannel) aLambdaS132S0201000_46.l0);
        sb.append(", orderId:");
        sb.append(((LunaCJBridgeObserver) aLambdaS132S0201000_46.l1).LIZLLL);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0201000_46(IMFPageAbility iMFPageAbility, int i, MFPageChangeComponent mFPageChangeComponent, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = iMFPageAbility;
        this.i2 = i;
        this.l1 = mFPageChangeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0201000_46(LyricsViewController lyricsViewController, int i, LinearLayoutManager linearLayoutManager, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = lyricsViewController;
        this.i2 = i;
        this.l0 = linearLayoutManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0201000_46(int i, PayChannel payChannel, LunaCJBridgeObserver lunaCJBridgeObserver, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l0 = payChannel;
        this.l1 = lunaCJBridgeObserver;
    }
}
