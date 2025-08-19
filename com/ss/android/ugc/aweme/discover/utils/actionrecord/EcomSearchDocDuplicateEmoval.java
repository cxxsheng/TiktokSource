package com.ss.android.ugc.aweme.discover.utils.actionrecord;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@SettingsKey("ecom_search_doc_duplicate_emoval")
/* loaded from: classes18.dex */
public final class EcomSearchDocDuplicateEmoval {

    @Group(isDefault = true, value = "默认配置")
    public static final EcomSearchDocDuplicateEmovalConfig LIZ = new EcomSearchDocDuplicateEmovalConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(295));

    public static int LIZ() {
        Integer maxSecond = ((EcomSearchDocDuplicateEmovalConfig) LIZIZ.getValue()).getMaxSecond();
        if (maxSecond != null) {
            return maxSecond.intValue();
        }
        return 5;
    }
}
