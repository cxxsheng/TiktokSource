package kotlin.jvm.internal;

import X.InterfaceC372880Ect;
import androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$1$1;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollByAction$1$1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public class ALambdaS100S0210000_8 extends Lambda implements Function2 {
    public final int $t;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS100S0210000_8 aLambdaS100S0210000_8, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) aLambdaS100S0210000_8.l0, null, null, new ScrollKt$scroll$2$semantics$1$1$1(aLambdaS100S0210000_8.z2, (ScrollState) aLambdaS100S0210000_8.l1, ((Number) obj2).floatValue(), fFloatValue, null), 3, null);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS100S0210000_8 aLambdaS100S0210000_8, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        if (aLambdaS100S0210000_8.z2) {
            fFloatValue = fFloatValue2;
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) aLambdaS100S0210000_8.l0, null, null, new LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollByAction$1$1((InterfaceC372880Ect) aLambdaS100S0210000_8.l1, fFloatValue, null), 3, null);
        return Boolean.TRUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S0210000_8(boolean z, CoroutineScope coroutineScope, InterfaceC372880Ect interfaceC372880Ect, int i) {
        super(2);
        this.$t = i;
        this.z2 = z;
        this.l0 = coroutineScope;
        this.l1 = interfaceC372880Ect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S0210000_8(CoroutineScope coroutineScope, boolean z, ScrollState scrollState, int i) {
        super(2);
        this.$t = i;
        this.l0 = coroutineScope;
        this.z2 = z;
        this.l1 = scrollState;
    }
}
