package kotlin.jvm.internal;

import X.C1854550yFe;
import X.C539130KyS;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes23.dex */
public class ALambdaS50S2200000_2 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS50S2200000_2 aLambdaS50S2200000_2, Object obj, Object obj2) {
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C539130KyS.LIZIZ((FragmentActivity) aLambdaS50S2200000_2.l2, aLambdaS50S2200000_2.s0, aLambdaS50S2200000_2.s1, (Function1) aLambdaS50S2200000_2.l3);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS50S2200000_2 aLambdaS50S2200000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Function2) aLambdaS50S2200000_2.l2).invoke(0, Boolean.FALSE);
        String str = aLambdaS50S2200000_2.s1;
        List list = (List) aLambdaS50S2200000_2.l3;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Object obj3 : list) {
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
            arrayList.add(obj3);
        }
        C1854550yFe.LJJLIIIJLJLI("add", str, "cancel", aLambdaS50S2200000_2.s0, arrayList);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS50S2200000_2(Function2 function2, Function2<? super Integer, ? super Boolean, Unit> function22, String str, List<? extends IMUser> list, String str2) {
        super(2);
        this.$t = str2;
        this.l2 = function2;
        this.s1 = function22;
        this.l3 = str;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS50S2200000_2(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, String str, String str2, Function1<? super Throwable, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l2 = fragmentActivity;
        this.s0 = fragmentActivity2;
        this.s1 = str;
        this.l3 = str2;
    }
}
