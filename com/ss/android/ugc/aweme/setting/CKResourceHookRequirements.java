package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

@ABKey("ckresource_hook_requirements")
/* loaded from: classes47.dex */
public final class CKResourceHookRequirements {
    public static final CKResourceHookRequirements INSTANCE = new CKResourceHookRequirements();

    /* renamed from: default, reason: not valid java name */
    @Group(isDefault = true, value = "default")
    public static final CKResourceHookRequirementsABConfig f56default = new CKResourceHookRequirementsABConfig();
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(443));

    public final CKResourceHookRequirementsABConfig getDefault() {
        return f56default;
    }

    public final CKResourceHookRequirementsABConfig getConfig() {
        return (CKResourceHookRequirementsABConfig) config$delegate.getValue();
    }
}
