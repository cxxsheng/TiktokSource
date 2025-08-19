package kotlin.jvm.internal;

import X.C0F5S;
import X.C385010EwS;
import X.InterfaceC387190Ezy;
import androidx.compose.foundation.lazy.LazyListItemProviderImpl;
import androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl;
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl;
import com.bytedance.kmp.live.commonui.feed.DuxListFooterLayoutKt;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class ALambdaS23S0202000_8 extends Lambda implements Function2 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S0202000_8 aLambdaS23S0202000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((LazyListItemProviderImpl) aLambdaS23S0202000_8.l1).LJFF(aLambdaS23S0202000_8.i3, aLambdaS23S0202000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS23S0202000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S0202000_8 aLambdaS23S0202000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((LazyGridItemProviderImpl) aLambdaS23S0202000_8.l1).LJFF(aLambdaS23S0202000_8.i3, aLambdaS23S0202000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS23S0202000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS23S0202000_8 aLambdaS23S0202000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ((LazyStaggeredGridItemProviderImpl) aLambdaS23S0202000_8.l1).LJFF(aLambdaS23S0202000_8.i3, aLambdaS23S0202000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS23S0202000_8.i2 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS23S0202000_8 aLambdaS23S0202000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Function0 function0 = (Function0) aLambdaS23S0202000_8.l0;
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aLambdaS23S0202000_8.l1;
        DuxListFooterLayoutKt.LIZ(C385010EwS.LIZ(aLambdaS23S0202000_8.i2 | 1), aLambdaS23S0202000_8.i3, (C0F5S) obj, interfaceC387190Ezy, function0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS23S0202000_8 aLambdaS23S0202000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Function0 function0 = (Function0) aLambdaS23S0202000_8.l0;
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aLambdaS23S0202000_8.l1;
        DuxListFooterLayoutKt.LIZJ(C385010EwS.LIZ(aLambdaS23S0202000_8.i2 | 1), aLambdaS23S0202000_8.i3, (C0F5S) obj, interfaceC387190Ezy, function0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS23S0202000_8 aLambdaS23S0202000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        SkylightTabsComponentKt.LIZIZ((KMPTabUIInfo) aLambdaS23S0202000_8.l1, (InterfaceC387190Ezy) aLambdaS23S0202000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS23S0202000_8.i2 | 1), aLambdaS23S0202000_8.i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS23S0202000_8(Function0 function0, Function0<Unit> function02, InterfaceC387190Ezy interfaceC387190Ezy, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = function0;
        this.l1 = function02;
        this.i2 = interfaceC387190Ezy;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0202000_8(LazyGridItemProviderImpl lazyGridItemProviderImpl, int i, Object obj, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l1 = lazyGridItemProviderImpl;
        this.i3 = i;
        this.l0 = obj;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0202000_8(LazyListItemProviderImpl lazyListItemProviderImpl, int i, Object obj, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l1 = lazyListItemProviderImpl;
        this.i3 = i;
        this.l0 = obj;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0202000_8(LazyStaggeredGridItemProviderImpl lazyStaggeredGridItemProviderImpl, int i, Object obj, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l1 = lazyStaggeredGridItemProviderImpl;
        this.i3 = i;
        this.l0 = obj;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0202000_8(KMPTabUIInfo kMPTabUIInfo, InterfaceC387190Ezy interfaceC387190Ezy, int i, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l1 = kMPTabUIInfo;
        this.l0 = interfaceC387190Ezy;
        this.i2 = i;
        this.i3 = i2;
    }
}
