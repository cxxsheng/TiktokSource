package com.ss.android.ugc.aweme.detail.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

@ABKey("search_restore_fallback")
/* loaded from: classes.dex */
public final class SearchDetailRestoreFallbackExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchDetailRestoreFallbackExperiment$fallbackSet$2) new Function0<HashSet<String>>() { // from class: com.ss.android.ugc.aweme.detail.experiment.SearchDetailRestoreFallbackExperiment$fallbackSet$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashSet<String> invoke() {
            String str = "";
            String stringValue = ABManager.getInstance().getStringValue(true, "search_restore_fallback", 31744, "");
            if (stringValue != null) {
                str = stringValue;
            }
            return CollectionsKt___CollectionsKt.toHashSet(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
        }
    });
}
