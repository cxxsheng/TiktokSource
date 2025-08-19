package com.ss.android.ugc.aweme.search;

import X.C1189600gx9;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes20.dex */
public interface ILifeSearchService {
    void LIZ(FragmentActivity fragmentActivity, C1189600gx9 c1189600gx9, Function2<? super List<Word>, ? super SuggestWordResponse, Unit> function2, Function1<? super Exception, Unit> function1);
}
