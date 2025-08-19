package kotlin.jvm.internal;

import X.C1401260mSX;
import X.C1402430mUQ;
import X.InterfaceC1367300lZl;
import X.InterfaceC1367630laI;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterTransitionView;
import com.ss.android.ugc.aweme.filter.view.internal.main.IFilterListViewSelectionViewModel;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes24.dex */
public class AFLambdaS487S0000000_29 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(5);
    public final int $t;

    public static AFLambdaS487S0000000_29 get$arr$(int i) {
        AFLambdaS487S0000000_29 aFLambdaS487S0000000_29 = (AFLambdaS487S0000000_29) arr$.get(i);
        if (aFLambdaS487S0000000_29 != null) {
            return aFLambdaS487S0000000_29;
        }
        arr$.compareAndSet(i, null, new AFLambdaS487S0000000_29(i));
        return (AFLambdaS487S0000000_29) arr$.get(i);
    }

    public static final Object invoke$0(AFLambdaS487S0000000_29 aFLambdaS487S0000000_29, Object obj, Object obj2, Object obj3) {
        return obj2 != null ? obj2 : obj3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS487S0000000_29(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS487S0000000_29 aFLambdaS487S0000000_29, Object obj, Object obj2, Object obj3) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS487S0000000_29 aFLambdaS487S0000000_29, Object obj, Object obj2, Object obj3) {
        C1401260mSX.LIZ.getClass();
        C1401260mSX.LIZLLL((View) obj, (C1402430mUQ) obj2, (Fragment) obj3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS487S0000000_29 aFLambdaS487S0000000_29, Object obj, Object obj2, Object obj3) {
        View target = (View) obj;
        InterfaceC1367630laI filterView = (InterfaceC1367630laI) obj3;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(filterView, "filterView");
        return new FilterTransitionView(target, (View) obj2, filterView.LJIJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS487S0000000_29 aFLambdaS487S0000000_29, Object obj, Object obj2, Object obj3) {
        InterfaceC1367300lZl list = (InterfaceC1367300lZl) obj;
        FilterBean filter = (FilterBean) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter((FilterState) obj3, "<unused var>");
        list.LIZIZ(filter, IFilterListViewSelectionViewModel.FilterSelectReason.SELECT_FILTER_AND_UPDATE_UI);
        return Unit.INSTANCE;
    }
}
