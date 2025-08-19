package com.ss.android.ugc.aweme.search.relatedword;

import X.C874320YBn;
import X.C884810Yge;
import X.C886340Yj7;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

/* loaded from: classes15.dex */
public final class SearchRecomWordModel extends ViewModel {
    public WeakReference<Fragment> a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(546));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(545));
    public final Set<Integer> d = new HashSet();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(831));
    public final boolean f = ComplianceServiceProvider.businessService().isGuestMode();

    public final NextLiveData<C874320YBn> Yk1() {
        return (NextLiveData) this.c.getValue();
    }

    public final void reset() {
        ((LiveData) this.b.getValue()).setValue(new C884810Yge(0));
        Yk1().setValue(null);
    }

    public final void f70(int i) {
        C874320YBn value = Yk1().getValue();
        if (value != null && value.LIZ == i) {
            Yk1().setValue(new C874320YBn(i, RecomWordFetchStage.FINISHED));
        }
    }

    public final void Zk1(final int i, final String str, final String str2, final C886340Yj7<TypeWords> c886340Yj7, final AwemeVideoType awemeVideoType, final boolean z) {
        new Function1<C874320YBn, Unit>() { // from class: com.ss.android.ugc.aweme.search.relatedword.SearchRecomWordModel$postData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C874320YBn c874320YBn) {
                C874320YBn c874320YBn2 = c874320YBn;
                if (c874320YBn2 != null && c874320YBn2.LIZIZ == RecomWordFetchStage.DATA_FETCHING && i == c874320YBn2.LIZ) {
                    ((LiveData) this.b.getValue()).postValue(new C884810Yge(i, str, str2, c886340Yj7, awemeVideoType, z));
                    this.Yk1().setValue(new C874320YBn(i, RecomWordFetchStage.FINISHED));
                }
                return Unit.INSTANCE;
            }
        }.invoke(Yk1().getValue());
    }
}
