package kotlin.jvm.internal;

import X.C0RJL;
import X.C1IQ0;
import android.animation.ValueAnimator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.sticker.text.DefaultTextStickerInputMobListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes49.dex */
public class ALambdaS148S0101000_52 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS148S0101000_52 aLambdaS148S0101000_52, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ((C1IQ0) aLambdaS148S0101000_52.l0).LIZ.setScrollY(iIntValue);
        if (iIntValue == aLambdaS148S0101000_52.i1) {
            C1IQ0 c1iq0 = (C1IQ0) aLambdaS148S0101000_52.l0;
            ValueAnimator valueAnimator = c1iq0.LJ;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            c1iq0.LJ = null;
            c1iq0.LIZLLL.LJIJJ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS148S0101000_52 aLambdaS148S0101000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        DefaultTextStickerInputMobListener defaultTextStickerInputMobListener = (DefaultTextStickerInputMobListener) aLambdaS148S0101000_52.l0;
        String str = defaultTextStickerInputMobListener.LIZ;
        String str2 = defaultTextStickerInputMobListener.LIZIZ;
        EventMapBuilder eventMapBuilderLIZ = C0RJL.LIZ(defaultTextStickerInputMobListener.LIZJ, str, str2, defaultTextStickerInputMobListener.LJFF, defaultTextStickerInputMobListener.LIZLLL, defaultTextStickerInputMobListener.LJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(Integer.toHexString(aLambdaS148S0101000_52.i1));
        eventMapBuilderLIZ.appendParam("color", StringBuilderCache.release(sb));
        eventMapBuilderLIZ.appendParam("is_subtitle", 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS148S0101000_52 aLambdaS148S0101000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        DefaultTextStickerInputMobListener defaultTextStickerInputMobListener = (DefaultTextStickerInputMobListener) aLambdaS148S0101000_52.l0;
        String str = defaultTextStickerInputMobListener.LIZ;
        String str2 = defaultTextStickerInputMobListener.LIZIZ;
        EventMapBuilder eventMapBuilderLIZ = C0RJL.LIZ(defaultTextStickerInputMobListener.LIZJ, str, str2, defaultTextStickerInputMobListener.LJFF, defaultTextStickerInputMobListener.LIZLLL, defaultTextStickerInputMobListener.LJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(aLambdaS148S0101000_52.i1);
        eventMapBuilderLIZ.appendParam("text_style", StringBuilderCache.release(sb));
        eventMapBuilderLIZ.appendParam("is_subtitle", 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S0101000_52(C1IQ0 c1iq0, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1iq0;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S0101000_52(DefaultTextStickerInputMobListener defaultTextStickerInputMobListener, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = defaultTextStickerInputMobListener;
        this.i1 = i;
    }
}
