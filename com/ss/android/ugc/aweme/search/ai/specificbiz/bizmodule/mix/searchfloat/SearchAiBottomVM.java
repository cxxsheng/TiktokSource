package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat;

import X.C1191550h0I;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes20.dex */
public final class SearchAiBottomVM extends QViewModel {
    public static final /* synthetic */ int h = 0;
    public Function0<Unit> d;
    public Function0<Unit> e;
    public boolean g;
    public final QLiveData<Boolean> a = new QLiveData<>();
    public final QLiveData<Unit> b = new QLiveData<>();
    public final QLiveData<Integer> c = new QLiveData<>();
    public final C1191550h0I f = new C1191550h0I();

    public static void Yk1(int i) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new SearchAiBottomVM$postSummaryAction$1(i, null), 2, null);
    }
}
