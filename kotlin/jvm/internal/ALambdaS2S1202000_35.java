package kotlin.jvm.internal;

import android.widget.TextView;
import com.bytedance.minigame.merge.app.minigame.live.module.living.img.GLiveMsgDrawable;
import com.minigame.merge.miniapp.livecast.message.LiveMessageDrawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class ALambdaS2S1202000_35 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public int i4;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1202000_35 aLambdaS2S1202000_35) {
        ((GLiveMsgDrawable) aLambdaS2S1202000_35.l2).fetchImage((TextView) aLambdaS2S1202000_35.l1, aLambdaS2S1202000_35.s0, aLambdaS2S1202000_35.i4, aLambdaS2S1202000_35.i3, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1202000_35 aLambdaS2S1202000_35) {
        ((LiveMessageDrawable) aLambdaS2S1202000_35.l2).LIZ((TextView) aLambdaS2S1202000_35.l1, aLambdaS2S1202000_35.s0, aLambdaS2S1202000_35.i4, aLambdaS2S1202000_35.i3, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1202000_35(LiveMessageDrawable liveMessageDrawable, TextView textView, String str, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l2 = liveMessageDrawable;
        this.l1 = textView;
        this.s0 = str;
        this.i4 = i;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1202000_35(GLiveMsgDrawable gLiveMsgDrawable, TextView textView, String str, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l2 = gLiveMsgDrawable;
        this.l1 = textView;
        this.s0 = str;
        this.i4 = i;
        this.i3 = i2;
    }
}
