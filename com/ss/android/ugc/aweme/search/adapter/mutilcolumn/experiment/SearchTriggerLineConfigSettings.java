package com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_trigger_line_config")
/* loaded from: classes15.dex */
public final class SearchTriggerLineConfigSettings {

    @Group(isDefault = true, value = "默认")
    public static final SearchTriggerLineConfig LIZ = new SearchTriggerLineConfig(40, 8, 45);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(463));

    public static SearchTriggerLineConfig LIZ() {
        return (SearchTriggerLineConfig) LIZIZ.getValue();
    }
}
