package kotlin.jvm.internal;

import X.C0EV9;
import X.C0F5S;
import X.C1F8P;
import X.C387080Ezn;
import X.C387120Ezr;
import X.InterfaceC384890EwG;
import X.InterfaceC384950EwM;
import X.InterfaceC385220Ewn;
import X.InterfaceC387190Ezy;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS8S0700000_8;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public class ALambdaS1S0700000_8 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0700000_8 aLambdaS1S0700000_8, Object obj) {
        Function1<Integer, Object> function1;
        InterfaceC384950EwM LazyRow = (InterfaceC384950EwM) obj;
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        final ArrayList arrayList = (ArrayList) ((C0EV9) aLambdaS1S0700000_8.l4).getValue();
        final AFLambdaS360S0000000_8 aFLambdaS360S0000000_8 = AFLambdaS360S0000000_8.get$arr$(148);
        final SkylightTabsViewModel skylightTabsViewModel = (SkylightTabsViewModel) aLambdaS1S0700000_8.l6;
        final Ref.IntRef intRef = (Ref.IntRef) aLambdaS1S0700000_8.l0;
        final CoroutineScope coroutineScope = (CoroutineScope) aLambdaS1S0700000_8.l1;
        final LazyListState lazyListState = (LazyListState) aLambdaS1S0700000_8.l2;
        final Ref.FloatRef floatRef = (Ref.FloatRef) aLambdaS1S0700000_8.l3;
        final Ref.IntRef intRef2 = (Ref.IntRef) aLambdaS1S0700000_8.l5;
        final AFLambdaS360S0000000_8 aFLambdaS360S0000000_82 = AFLambdaS360S0000000_8.get$arr$(149);
        int size = arrayList.size();
        if (aFLambdaS360S0000000_8 != null) {
            function1 = new Function1<Integer, Object>() { // from class: com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt$LiveTabCapsuleTab$3$1$2$invoke$$inlined$items$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return aFLambdaS360S0000000_8.invoke(arrayList.get(num.intValue()));
                }
            };
        } else {
            function1 = null;
        }
        LazyRow.LIZIZ(size, function1, new Function1<Integer, Object>() { // from class: com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt$LiveTabCapsuleTab$3$1$2$invoke$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return aFLambdaS360S0000000_82.invoke(arrayList.get(num.intValue()));
            }
        }, new ComposableLambdaImpl(-632812321, new Function4<InterfaceC385220Ewn, Integer, C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt$LiveTabCapsuleTab$3$1$2$invoke$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC385220Ewn interfaceC385220Ewn, Integer num, C0F5S c0f5s, Integer num2) {
                int i;
                InterfaceC384890EwG interfaceC384890EwG;
                int i2;
                int i3;
                InterfaceC385220Ewn interfaceC385220Ewn2 = interfaceC385220Ewn;
                int iIntValue = num.intValue();
                C0F5S c0f5s2 = c0f5s;
                int iIntValue2 = num2.intValue();
                if ((iIntValue2 & 14) == 0) {
                    if (c0f5s2.LJIIJJI(interfaceC385220Ewn2)) {
                        i3 = 4;
                    } else {
                        i3 = 2;
                    }
                    i = i3 | iIntValue2;
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 112) == 0) {
                    if (c0f5s2.LJJIIJ(iIntValue)) {
                        i2 = 32;
                    } else {
                        i2 = 16;
                    }
                    i |= i2;
                }
                if ((i & 731) == 146 && c0f5s2.LJIIZILJ()) {
                    c0f5s2.LJIJ();
                } else {
                    KMPTabUIInfo kMPTabUIInfo = (KMPTabUIInfo) arrayList.get(iIntValue);
                    c0f5s2.LJIILJJIL(-999474031);
                    SkylightTabsComponentKt.LIZIZ(kMPTabUIInfo, C387080Ezn.LIZJ(C387120Ezr.LIZ(InterfaceC387190Ezy.LIZ, new ALambdaS892S0100000_8(intRef, 109)), false, new ALambdaS8S0700000_8(skylightTabsViewModel, kMPTabUIInfo, coroutineScope, lazyListState, intRef, floatRef, intRef2, 0), 7), c0f5s2, ((i & 14) >> 3) & 14, 0);
                    LiveTabSkylightEnvironment liveTabSkylightEnvironment = skylightTabsViewModel.LIZ.LIZIZ;
                    if (liveTabSkylightEnvironment != null && (interfaceC384890EwG = liveTabSkylightEnvironment.LJ) != null) {
                        interfaceC384890EwG.LIZ(C1F8P.LIZ().LIZIZ());
                    }
                    c0f5s2.LJJIJIIJI();
                }
                return Unit.INSTANCE;
            }
        }, true));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0700000_8 aLambdaS1S0700000_8, Object obj) {
        Function1<Integer, Object> function1;
        InterfaceC384950EwM LazyRow = (InterfaceC384950EwM) obj;
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        final ArrayList arrayList = (ArrayList) ((C0EV9) aLambdaS1S0700000_8.l4).getValue();
        final AFLambdaS360S0000000_8 aFLambdaS360S0000000_8 = AFLambdaS360S0000000_8.get$arr$(151);
        final SkylightTabsViewModel skylightTabsViewModel = (SkylightTabsViewModel) aLambdaS1S0700000_8.l6;
        final Ref.IntRef intRef = (Ref.IntRef) aLambdaS1S0700000_8.l0;
        final CoroutineScope coroutineScope = (CoroutineScope) aLambdaS1S0700000_8.l1;
        final LazyListState lazyListState = (LazyListState) aLambdaS1S0700000_8.l2;
        final Ref.FloatRef floatRef = (Ref.FloatRef) aLambdaS1S0700000_8.l3;
        final Ref.IntRef intRef2 = (Ref.IntRef) aLambdaS1S0700000_8.l5;
        final AFLambdaS360S0000000_8 aFLambdaS360S0000000_82 = AFLambdaS360S0000000_8.get$arr$(152);
        int size = arrayList.size();
        if (aFLambdaS360S0000000_8 != null) {
            function1 = new Function1<Integer, Object>() { // from class: com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$3$2$invoke$$inlined$items$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return aFLambdaS360S0000000_8.invoke(arrayList.get(num.intValue()));
                }
            };
        } else {
            function1 = null;
        }
        LazyRow.LIZIZ(size, function1, new Function1<Integer, Object>() { // from class: com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$3$2$invoke$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return aFLambdaS360S0000000_82.invoke(arrayList.get(num.intValue()));
            }
        }, new ComposableLambdaImpl(-632812321, new Function4<InterfaceC385220Ewn, Integer, C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$3$2$invoke$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC385220Ewn interfaceC385220Ewn, Integer num, C0F5S c0f5s, Integer num2) {
                int i;
                InterfaceC384890EwG interfaceC384890EwG;
                int i2;
                int i3;
                InterfaceC385220Ewn interfaceC385220Ewn2 = interfaceC385220Ewn;
                int iIntValue = num.intValue();
                C0F5S c0f5s2 = c0f5s;
                int iIntValue2 = num2.intValue();
                if ((iIntValue2 & 14) == 0) {
                    if (c0f5s2.LJIIJJI(interfaceC385220Ewn2)) {
                        i3 = 4;
                    } else {
                        i3 = 2;
                    }
                    i = i3 | iIntValue2;
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 112) == 0) {
                    if (c0f5s2.LJJIIJ(iIntValue)) {
                        i2 = 32;
                    } else {
                        i2 = 16;
                    }
                    i |= i2;
                }
                if ((i & 731) == 146 && c0f5s2.LJIIZILJ()) {
                    c0f5s2.LJIJ();
                } else {
                    KMPTabUIInfo kMPTabUIInfo = (KMPTabUIInfo) arrayList.get(iIntValue);
                    c0f5s2.LJIILJJIL(847859630);
                    SkylightTabsComponentKt.LIZIZ(kMPTabUIInfo, C387080Ezn.LIZJ(C387120Ezr.LIZ(InterfaceC387190Ezy.LIZ, new ALambdaS892S0100000_8(intRef, 115)), false, new ALambdaS8S0700000_8(skylightTabsViewModel, kMPTabUIInfo, coroutineScope, lazyListState, intRef, floatRef, intRef2, 1), 7), c0f5s2, ((i & 14) >> 3) & 14, 0);
                    LiveTabSkylightEnvironment liveTabSkylightEnvironment = skylightTabsViewModel.LIZ.LIZIZ;
                    if (liveTabSkylightEnvironment != null && (interfaceC384890EwG = liveTabSkylightEnvironment.LJ) != null) {
                        interfaceC384890EwG.LIZ(C1F8P.LIZ().LIZIZ());
                    }
                    c0f5s2.LJJIJIIJI();
                }
                return Unit.INSTANCE;
            }
        }, true));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0700000_8(C0EV9 c0ev9, C0EV9<? extends ArrayList<KMPTabUIInfo>> c0ev92, SkylightTabsViewModel skylightTabsViewModel, Ref.IntRef intRef, CoroutineScope coroutineScope, LazyListState lazyListState, Ref.FloatRef floatRef, Ref.IntRef intRef2) {
        super(1);
        this.$t = intRef2;
        this.l4 = c0ev9;
        this.l6 = c0ev92;
        this.l0 = skylightTabsViewModel;
        this.l1 = intRef;
        this.l2 = coroutineScope;
        this.l3 = lazyListState;
        this.l5 = floatRef;
    }
}
