package com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar;

import X.C1189600gx9;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.ILifeSearchService;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.guess.RequestSearchGuessWordViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchLifeService implements ILifeSearchService {
    public static volatile SearchLifeService LIZ;

    public static SearchLifeService LIZIZ() {
        if (LIZ == null) {
            synchronized (SearchLifeService.class) {
                if (LIZ == null) {
                    LIZ = new SearchLifeService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ILifeSearchService
    public final void LIZ(FragmentActivity fragmentActivity, C1189600gx9 lifeSearchParams, Function2<? super List<Word>, ? super SuggestWordResponse, Unit> consumer, Function1<? super Exception, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(lifeSearchParams, "lifeSearchParams");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        if (ViewModelProviders.of(fragmentActivity).get(RequestSearchGuessWordViewModel.class) != null) {
            RequestSearchGuessWordViewModel.Yk1(lifeSearchParams, lifeSearchParams.LJ, new ALambdaS959S0100000_22((Function2) consumer, 38), onFailed);
        }
    }
}
