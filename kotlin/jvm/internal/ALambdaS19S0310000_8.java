package kotlin.jvm.internal;

import X.AnonymousClass0974;
import X.C0EV9;
import X.C0F3W;
import X.C0F45;
import X.C0F4Y;
import X.C0F5S;
import X.C384530Evg;
import X.C384590Evm;
import X.C387310F0k;
import X.InterfaceC384950EwM;
import X.InterfaceC385220Ewn;
import X.InterfaceC387190Ezy;
import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveRoomAvatarItemComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.history.SkyLightHistoryViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui.SkyLightOftenWatchComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.vm.SkyLightOftenWatchViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes54.dex */
public class ALambdaS19S0310000_8 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S0310000_8 aLambdaS19S0310000_8, Object obj) {
        C0F45 c0f45 = (C0F45) obj;
        List list = (List) aLambdaS19S0310000_8.l2;
        C387310F0k c387310F0k = (C387310F0k) aLambdaS19S0310000_8.l0;
        boolean z = aLambdaS19S0310000_8.z3;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C387310F0k c387310F0k2 = (C387310F0k) list.get(i);
            if (c387310F0k2 != c387310F0k) {
                c387310F0k2.LIZLLL(c0f45, z);
            }
        }
        C387310F0k c387310F0k3 = (C387310F0k) aLambdaS19S0310000_8.l0;
        if (c387310F0k3 != null) {
            c387310F0k3.LIZLLL(c0f45, aLambdaS19S0310000_8.z3);
        }
        ((AnonymousClass0974) aLambdaS19S0310000_8.l1).getValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S0310000_8 aLambdaS19S0310000_8, Object obj) {
        MutableStateFlow<C384530Evg> mutableStateFlow;
        C384530Evg value;
        InterfaceC384950EwM LazyRow = (InterfaceC384950EwM) obj;
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        Function1<Integer, Object> function1 = null;
        if (!SkyLightOftenWatchComponentKt.LIZIZ((C0EV9) aLambdaS19S0310000_8.l2).LIZ.isEmpty()) {
            final List<FeedItem> list = SkyLightOftenWatchComponentKt.LIZIZ((C0EV9) aLambdaS19S0310000_8.l2).LIZ;
            final AFLambdaS421S0000000_8 aFLambdaS421S0000000_8 = AFLambdaS421S0000000_8.get$arr$(78);
            final SkyLightOftenWatchViewModel skyLightOftenWatchViewModel = (SkyLightOftenWatchViewModel) aLambdaS19S0310000_8.l0;
            final Animatable animatable = (Animatable) aLambdaS19S0310000_8.l1;
            final boolean z = aLambdaS19S0310000_8.z3;
            final C0EV9 c0ev9 = (C0EV9) aLambdaS19S0310000_8.l2;
            int size = list.size();
            if (aFLambdaS421S0000000_8 != null) {
                function1 = new Function1<Integer, Object>() { // from class: com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui.SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$3$1$1$invoke$$inlined$itemsIndexed$default$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        int iIntValue = num.intValue();
                        return aFLambdaS421S0000000_8.invoke(Integer.valueOf(iIntValue), list.get(iIntValue));
                    }
                };
            }
            LazyRow.LIZIZ(size, function1, new ALambdaS885S0100000_1(list, (List<Long>) 35), new ComposableLambdaImpl(-1091073711, new Function4<InterfaceC385220Ewn, Integer, C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui.SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$3$1$1$invoke$$inlined$itemsIndexed$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC385220Ewn interfaceC385220Ewn, Integer num, C0F5S c0f5s, Integer num2) {
                    int i;
                    SkyLightHistoryViewModel skyLightHistoryViewModel;
                    MutableStateFlow<C384530Evg> mutableStateFlow2;
                    C384530Evg value2;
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
                        Object obj2 = list.get(iIntValue);
                        int i4 = (i & 112) | (i & 14);
                        c0f5s2.LJIILJJIL(-360456644);
                        LiveRoomAvatarItemComponentKt.LJII((FeedItem) obj2, iIntValue, skyLightOftenWatchViewModel, animatable, c0f5s2, (i4 & 112) | ((i4 >> 6) & 14) | 4096);
                        c0f5s2.LJIILJJIL(819658498);
                        if (iIntValue == SkyLightOftenWatchComponentKt.LIZIZ(c0ev9).LIZ.size() - 1 && (skyLightHistoryViewModel = skyLightOftenWatchViewModel.LJII) != null && (mutableStateFlow2 = skyLightHistoryViewModel.LJFF) != null && (value2 = mutableStateFlow2.getValue()) != null && value2.LIZIZ != null) {
                            C0F4Y.LIZ(C0F3W.LJIIIZ(InterfaceC387190Ezy.LIZ, 12), c0f5s2);
                            LiveRoomAvatarItemComponentKt.LJFF(skyLightOftenWatchViewModel.LJII, false, z, c0f5s2, 48);
                        }
                        c0f5s2.LJJIJIIJI();
                        c0f5s2.LJJIJIIJI();
                    }
                    return Unit.INSTANCE;
                }
            }, true));
        } else {
            SkyLightHistoryViewModel skyLightHistoryViewModel = ((SkyLightOftenWatchViewModel) aLambdaS19S0310000_8.l0).LJII;
            if (skyLightHistoryViewModel != null && (mutableStateFlow = skyLightHistoryViewModel.LJFF) != null && (value = mutableStateFlow.getValue()) != null && value.LIZIZ != null) {
                final List listListOf = CollectionsKt__CollectionsJVMKt.listOf(((SkyLightOftenWatchViewModel) aLambdaS19S0310000_8.l0).LJII);
                final AFLambdaS421S0000000_8 aFLambdaS421S0000000_82 = AFLambdaS421S0000000_8.get$arr$(79);
                final boolean z2 = aLambdaS19S0310000_8.z3;
                int size2 = listListOf.size();
                if (aFLambdaS421S0000000_82 != null) {
                    function1 = new Function1<Integer, Object>() { // from class: com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui.SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$3$1$1$invoke$$inlined$itemsIndexed$default$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                            int iIntValue = num.intValue();
                            return aFLambdaS421S0000000_82.invoke(Integer.valueOf(iIntValue), listListOf.get(iIntValue));
                        }
                    };
                }
                LazyRow.LIZIZ(size2, function1, new ALambdaS885S0100000_1(listListOf, (List<Long>) 36), new ComposableLambdaImpl(-1091073711, new Function4<InterfaceC385220Ewn, Integer, C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui.SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$3$1$1$invoke$$inlined$itemsIndexed$default$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC385220Ewn interfaceC385220Ewn, Integer num, C0F5S c0f5s, Integer num2) {
                        int i;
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
                            c0f5s2.LJIILJJIL(-359854252);
                            LiveRoomAvatarItemComponentKt.LJFF((SkyLightHistoryViewModel) listListOf.get(iIntValue), true, z2, c0f5s2, ((((i & 112) | (i & 14)) >> 6) & 14) | 48);
                            c0f5s2.LJJIJIIJI();
                        }
                        return Unit.INSTANCE;
                    }
                }, true));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS19S0310000_8(SkyLightOftenWatchViewModel skyLightOftenWatchViewModel, SkyLightOftenWatchViewModel skyLightOftenWatchViewModel2, C0EV9<C384590Evm> c0ev9, Animatable<Float, ?> animatable, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = skyLightOftenWatchViewModel;
        this.l2 = skyLightOftenWatchViewModel2;
        this.l1 = c0ev9;
        this.z3 = animatable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS19S0310000_8(List list, List<C387310F0k> list2, C387310F0k c387310F0k, boolean z, AnonymousClass0974<Unit> anonymousClass0974) {
        super(1);
        this.$t = anonymousClass0974;
        this.l2 = list;
        this.l0 = list2;
        this.z3 = c387310F0k;
        this.l1 = z;
    }
}
