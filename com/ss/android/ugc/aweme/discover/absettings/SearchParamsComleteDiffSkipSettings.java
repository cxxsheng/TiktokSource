package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

@ABKey("search_params_complete_diff_skip")
/* loaded from: classes.dex */
public final class SearchParamsComleteDiffSkipSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchParamsComleteDiffSkipSettings$skipParams$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.discover.absettings.SearchParamsComleteDiffSkipSettings$skipParams$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "search_params_complete_diff_skip", 31744, "prefetch_id,client_prefetch_type,bcm_chain,search_rerank_info");
            if (stringValue != null && stringValue.length() != 0) {
                return StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsJVMKt.replace$default(stringValue, " ", "", false, 4, (Object) null), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
    });
}
