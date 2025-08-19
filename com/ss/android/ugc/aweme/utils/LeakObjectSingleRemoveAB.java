package com.ss.android.ugc.aweme.utils;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("leak_object_single_remove_ab")
/* loaded from: classes.dex */
public final class LeakObjectSingleRemoveAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LeakObjectSingleRemoveAB$open$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.utils.LeakObjectSingleRemoveAB$open$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "leak_object_single_remove_ab", 31744, false));
        }
    });
}
