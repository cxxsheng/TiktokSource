package kotlin.jvm.internal;

import X.C112Y;
import X.C19366110iu;
import X.C194774112b;
import X.InterfaceC19312310aE;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel;
import com.ss.android.ugc.aweme.friends.viewmodel.Tuple6;
import com.ss.android.ugc.aweme.mate.add.MateButton;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.userview.AddMateComponentComposer;
import io.reactivex.ObservableEmitter;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty1;

/* loaded from: classes33.dex */
public class ALambdaS31S0600000_38 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S0600000_38 aLambdaS31S0600000_38, Object obj) {
        return new Tuple6(((KProperty1) aLambdaS31S0600000_38.l0).get(obj), ((KProperty1) aLambdaS31S0600000_38.l1).get(obj), ((KProperty1) aLambdaS31S0600000_38.l2).get(obj), ((KProperty1) aLambdaS31S0600000_38.l3).get(obj), ((KProperty1) aLambdaS31S0600000_38.l4).get(obj), ((KProperty1) aLambdaS31S0600000_38.l5).get(obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S0600000_38 aLambdaS31S0600000_38, Object obj) {
        Pair<? extends List<? extends FriendList>, C194774112b> pair = (Pair) obj;
        if (!Intrinsics.areEqual(pair.getSecond().LJ, (List) aLambdaS31S0600000_38.l3)) {
            ((RawFamiliarFriendsViewModel) aLambdaS31S0600000_38.l5).gl1((ObservableEmitter) aLambdaS31S0600000_38.l1, (C112Y) aLambdaS31S0600000_38.l2, (List) aLambdaS31S0600000_38.l4, pair, 10);
        }
        if (!Intrinsics.areEqual(pair.getSecond().LJFF, (List) aLambdaS31S0600000_38.l0)) {
            ((RawFamiliarFriendsViewModel) aLambdaS31S0600000_38.l5).gl1((ObservableEmitter) aLambdaS31S0600000_38.l1, (C112Y) aLambdaS31S0600000_38.l2, (List) aLambdaS31S0600000_38.l4, pair, 10);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS31S0600000_38 aLambdaS31S0600000_38, Object obj) {
        AddMateComponentComposer addMateComponent = (AddMateComponentComposer) obj;
        Intrinsics.checkNotNullParameter(addMateComponent, "$this$addMateComponent");
        ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38((AddMateExtraParams) aLambdaS31S0600000_38.l1, 1028);
        addMateComponent.getClass();
        addMateComponent.LIZIZ = aLambdaS869S0100000_38;
        addMateComponent.LIZJ = new ALambdaS511S0200000_38((Function0) aLambdaS31S0600000_38.l4, (Function0<Unit>) aLambdaS31S0600000_38.l3, (InterfaceC19312310aE) 169);
        addMateComponent.LIZLLL = new ALambdaS115S0400000_38((MateButton) aLambdaS31S0600000_38.l0, (MateButton) addMateComponent, (AddMateComponentComposer) aLambdaS31S0600000_38.l5, (Function1<? super C19366110iu, Unit>) aLambdaS31S0600000_38.l2, (Function0<Boolean>) 14);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS31S0600000_38(AddMateExtraParams addMateExtraParams, AddMateExtraParams addMateExtraParams2, Function0<Unit> function0, InterfaceC19312310aE interfaceC19312310aE, MateButton mateButton, Function1<? super C19366110iu, Unit> function1, Function0<Boolean> function02) {
        super(1);
        this.$t = function02;
        this.l1 = addMateExtraParams;
        this.l4 = addMateExtraParams2;
        this.l3 = function0;
        this.l0 = interfaceC19312310aE;
        this.l5 = mateButton;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS31S0600000_38(KProperty1 kProperty1, KProperty1<Object, Object> kProperty12, KProperty1<Object, Object> kProperty13, KProperty1<Object, Object> kProperty14, KProperty1<Object, Object> kProperty15, KProperty1<Object, Object> kProperty16, KProperty1<Object, Object> kProperty17) {
        super(1);
        this.$t = kProperty17;
        this.l0 = kProperty1;
        this.l1 = kProperty12;
        this.l2 = kProperty13;
        this.l3 = kProperty14;
        this.l4 = kProperty15;
        this.l5 = kProperty16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS31S0600000_38(List list, List<String> list2, RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel, ObservableEmitter<Pair<List<FriendList>, C194774112b>> observableEmitter, C112Y c112y, List<? extends User> list3, List<String> list4) {
        super(1);
        this.$t = list4;
        this.l3 = list;
        this.l5 = list2;
        this.l1 = rawFamiliarFriendsViewModel;
        this.l2 = observableEmitter;
        this.l4 = c112y;
        this.l0 = list3;
    }
}
