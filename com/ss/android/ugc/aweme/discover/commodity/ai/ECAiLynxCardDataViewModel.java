package com.ss.android.ugc.aweme.discover.commodity.ai;

import X.C1183290gmy;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* loaded from: classes20.dex */
public final class ECAiLynxCardDataViewModel extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public C1183290gmy b;
    public Object f;
    public final Lazy a = LazyKt__LazyJVMKt.lazy((ECAiLynxCardDataViewModel$streamContent$2) new Function0<Map<String, List<Object>>>() { // from class: com.ss.android.ugc.aweme.discover.commodity.ai.ECAiLynxCardDataViewModel$streamContent$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, List<Object>> invoke() {
            return new LinkedHashMap();
        }
    });
    public final MutableLiveData<Object> c = new MutableLiveData<>();
    public final MutableLiveData<Integer> d = new MutableLiveData<>();
    public final MutableLiveData<Pair<Integer, Boolean>> e = new MutableLiveData<>();
}
