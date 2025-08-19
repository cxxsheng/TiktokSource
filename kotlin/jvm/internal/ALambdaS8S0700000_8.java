package kotlin.jvm.internal;

import androidx.compose.foundation.lazy.LazyListState;
import com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt$LiveTabCapsuleTab$3$1$2$2$2$1;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$3$2$2$2$1;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public class ALambdaS8S0700000_8 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0700000_8 aLambdaS8S0700000_8) {
        ((SkylightTabsViewModel) aLambdaS8S0700000_8.l6).LJIIIZ((KMPTabUIInfo) aLambdaS8S0700000_8.l2);
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) aLambdaS8S0700000_8.l1, null, null, new LiveTabCapsuleKt$LiveTabCapsuleTab$3$1$2$2$2$1((LazyListState) aLambdaS8S0700000_8.l3, (KMPTabUIInfo) aLambdaS8S0700000_8.l2, (Ref.IntRef) aLambdaS8S0700000_8.l0, (Ref.FloatRef) aLambdaS8S0700000_8.l4, (Ref.IntRef) aLambdaS8S0700000_8.l5, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0700000_8 aLambdaS8S0700000_8) {
        ((SkylightTabsViewModel) aLambdaS8S0700000_8.l6).LJIIIZ((KMPTabUIInfo) aLambdaS8S0700000_8.l2);
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) aLambdaS8S0700000_8.l1, null, null, new SkylightTabsComponentKt$SkylightTabsComponent$3$2$2$2$1((LazyListState) aLambdaS8S0700000_8.l3, (KMPTabUIInfo) aLambdaS8S0700000_8.l2, (Ref.IntRef) aLambdaS8S0700000_8.l0, (Ref.FloatRef) aLambdaS8S0700000_8.l4, (Ref.IntRef) aLambdaS8S0700000_8.l5, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0700000_8(SkylightTabsViewModel skylightTabsViewModel, KMPTabUIInfo kMPTabUIInfo, CoroutineScope coroutineScope, LazyListState lazyListState, Ref.IntRef intRef, Ref.FloatRef floatRef, Ref.IntRef intRef2, int i) {
        super(0);
        this.$t = i;
        this.l6 = skylightTabsViewModel;
        this.l2 = kMPTabUIInfo;
        this.l1 = coroutineScope;
        this.l3 = lazyListState;
        this.l0 = intRef;
        this.l4 = floatRef;
        this.l5 = intRef2;
    }
}
