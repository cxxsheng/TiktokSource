package com.bytedance.ies.abmock.annotations;

import com.bytedance.ies.abmock.scope.IScope;

/* loaded from: classes21.dex */
public @interface Scope {
    Class<? extends IScope>[] businesses() default {};

    Class<? extends IScope>[] modules() default {};
}
