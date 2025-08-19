package kotlin.jvm.internal;

import com.bytedance.android.live.broadcastgame.channel.ContinuousTimeTicker;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.sticker.music.MusicInteractStickerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS64S0200100_28 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS64S0200100_28 aLambdaS64S0200100_28) {
        ((ContinuousTimeTicker) aLambdaS64S0200100_28.l1).LIZ(aLambdaS64S0200100_28.j2, (Function1) aLambdaS64S0200100_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS64S0200100_28 aLambdaS64S0200100_28) {
        MusicInteractStickerView musicInteractStickerView = (MusicInteractStickerView) aLambdaS64S0200100_28.l1;
        Music music = (Music) aLambdaS64S0200100_28.l0;
        musicInteractStickerView.LIZ(music, music, aLambdaS64S0200100_28.j2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS64S0200100_28) (LINE:67239943) kotlin.jvm.internal.ALambdaS64S0200100_28.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS64S0200100_28(ContinuousTimeTicker continuousTimeTicker, ContinuousTimeTicker continuousTimeTicker2, long j, Function1<? super Long, Unit> function1) {
        Object obj;
        super(0);
        this.$t = function1;
        this.l1 = continuousTimeTicker;
        this.j2 = continuousTimeTicker2;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0200100_28(MusicInteractStickerView musicInteractStickerView, Music music, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = musicInteractStickerView;
        this.l0 = music;
        this.j2 = j;
    }
}
