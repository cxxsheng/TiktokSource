package com.bytedance.android.livesdk.livecommerce.utils;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ECLiveEntranceInfoHelperKt$putStringIf$1 extends Lambda implements Function2<Object, Object, Boolean> {
    public final /* synthetic */ Function2<String, String, Boolean> $condition;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ECLiveEntranceInfoHelperKt$putStringIf$1(Function2<? super String, ? super String, Boolean> function2) {
        super(2);
        this.$condition = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(Object obj, Object obj2) {
        if ((obj == null || (obj instanceof String)) && (obj2 == null || (obj2 instanceof String))) {
            Function2<String, String, Boolean> function2 = this.$condition;
            Object obj3 = null;
            if (!(obj instanceof String)) {
                obj = null;
            }
            if (obj2 instanceof String) {
                obj3 = obj2;
            }
            return (Boolean) function2.invoke(obj, obj3);
        }
        return Boolean.FALSE;
    }
}
