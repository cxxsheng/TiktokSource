package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

@ABKey("no_close_wechat_intercept")
/* loaded from: classes26.dex */
public final class AppLinkWeChatInterceptAB {
    public static final AppLinkWeChatInterceptAB INSTANCE = new AppLinkWeChatInterceptAB();

    @Group(isDefault = true, value = "不开启拦截")
    public static final InterceptAbModel NO_OPEN = new InterceptAbModel();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(359));

    public final InterceptAbModel getNO_OPEN() {
        return NO_OPEN;
    }

    public final Long getInterceptToastTime() {
        return getValue().getInterceptToastTime();
    }

    public final InterceptAbModel getValue() {
        return (InterceptAbModel) value$delegate.getValue();
    }

    public final boolean isDialogIntercept() {
        Integer interceptType = getValue().getInterceptType();
        if (interceptType != null && interceptType.intValue() == 3) {
            return true;
        }
        return false;
    }

    public final boolean isPopIntercept() {
        Integer interceptType = getValue().getInterceptType();
        if (interceptType != null && interceptType.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final boolean isToastIntercept() {
        Integer interceptType = getValue().getInterceptType();
        if (interceptType != null && interceptType.intValue() == 1) {
            return true;
        }
        return false;
    }
}
