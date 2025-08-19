package kotlin.jvm.internal;

import X.InterfaceC688630Qt0;
import android.view.Choreographer;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes46.dex */
public class ALambdaS173S1200000_49 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS173S1200000_49 aLambdaS173S1200000_49) {
        GoodsShelvesDialogFragment goodsShelvesDialogFragment = (GoodsShelvesDialogFragment) aLambdaS173S1200000_49.l2;
        FragmentManager supportFragmentManager = ((FragmentActivity) aLambdaS173S1200000_49.l1).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "currentFragmentActivity.supportFragmentManager");
        goodsShelvesDialogFragment.show(supportFragmentManager, aLambdaS173S1200000_49.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS173S1200000_49 aLambdaS173S1200000_49) {
        Choreographer choreographer = Choreographer.getInstance();
        final RecordFlashMobStickerScene recordFlashMobStickerScene = (RecordFlashMobStickerScene) aLambdaS173S1200000_49.l2;
        final String str = aLambdaS173S1200000_49.s0;
        final InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) aLambdaS173S1200000_49.l1;
        choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: X.1DxI
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                recordFlashMobStickerScene.LLLLJ(str, interfaceC688630Qt0);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S1200000_49(RecordFlashMobStickerScene recordFlashMobStickerScene, String str, InterfaceC688630Qt0 interfaceC688630Qt0, int i) {
        super(0);
        this.$t = i;
        this.l2 = recordFlashMobStickerScene;
        this.s0 = str;
        this.l1 = interfaceC688630Qt0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS173S1200000_49(GoodsShelvesDialogFragment goodsShelvesDialogFragment, FragmentActivity fragmentActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = goodsShelvesDialogFragment;
        this.l1 = fragmentActivity;
        this.s0 = str;
    }
}
