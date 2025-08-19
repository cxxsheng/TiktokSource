package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

@ABKey("search_second_predict_from")
/* loaded from: classes.dex */
public final class SearchSecondPredictFromExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchSecondPredictFromExperiment$predictSecondFromRange$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.search.abtest.experiment.SearchSecondPredictFromExperiment$predictSecondFromRange$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "search_second_predict_from", 31744, "");
            if (stringValue != null && stringValue.length() != 0) {
                return CollectionsKt___CollectionsKt.toList(StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsJVMKt.replace$default(stringValue, " ", "", false, 4, (Object) null), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
    });
}
