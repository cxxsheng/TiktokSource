package kotlin.jvm.internal;

import X.C0F5S;
import X.C385010EwS;
import X.C385680ExX;
import androidx.compose.animation.core.Animatable;
import com.bytedance.kmp.live.bean.SpliceLabel;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui.SkyLightOftenWatchComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.vm.SkyLightOftenWatchViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.BannerItemKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class ALambdaS10S0211000_8 extends Lambda implements Function2 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0211000_8 aLambdaS10S0211000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        SkyLightOftenWatchComponentKt.LIZ((SkyLightOftenWatchViewModel) aLambdaS10S0211000_8.l0, (Animatable) aLambdaS10S0211000_8.l1, aLambdaS10S0211000_8.z2, (C0F5S) obj, C385010EwS.LIZ(aLambdaS10S0211000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0211000_8 aLambdaS10S0211000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        BannerItemKt.LIZJ((SpliceLabel) aLambdaS10S0211000_8.l1, aLambdaS10S0211000_8.z2, (C385680ExX) aLambdaS10S0211000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS10S0211000_8.i3 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS10S0211000_8(SkyLightOftenWatchViewModel skyLightOftenWatchViewModel, SkyLightOftenWatchViewModel skyLightOftenWatchViewModel2, Animatable<Float, ?> animatable, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = skyLightOftenWatchViewModel;
        this.l1 = skyLightOftenWatchViewModel2;
        this.z2 = animatable;
        this.i3 = z ? 1 : 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0211000_8(SpliceLabel spliceLabel, boolean z, C385680ExX c385680ExX, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = spliceLabel;
        this.z2 = z;
        this.l0 = c385680ExX;
        this.i3 = i;
    }
}
