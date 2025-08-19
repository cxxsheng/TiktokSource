package kotlin.jvm.internal;

import X.C0F5S;
import X.C385010EwS;
import com.bytedance.kmp.live.room.media.MediaTopAreaElementKt;
import com.bytedance.kmp.live.room.media.MediaTopAreaElementUtilKt;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.BannerItemKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class ALambdaS76S0001000_8 extends Lambda implements Function2 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0001000_8(int i, int i2) {
        super(2);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS76S0001000_8 aLambdaS76S0001000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        MediaTopAreaElementKt.LIZLLL((C0F5S) obj, C385010EwS.LIZ(aLambdaS76S0001000_8.i0 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS76S0001000_8 aLambdaS76S0001000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        MediaTopAreaElementUtilKt.LIZIZ((C0F5S) obj, C385010EwS.LIZ(aLambdaS76S0001000_8.i0 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS76S0001000_8 aLambdaS76S0001000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        BannerItemKt.LJ((C0F5S) obj, C385010EwS.LIZ(aLambdaS76S0001000_8.i0 | 1));
        return Unit.INSTANCE;
    }
}
