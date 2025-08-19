package com.ss.android.ugc.aweme.serviceimpl;

import X.InterfaceC1326460kVt;
import X.InterfaceC414700G7t;
import com.ss.android.ugc.aweme.tabs.template.api.TemplateApiManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ProfileTemplateManagerImpl implements InterfaceC1326460kVt {
    public static final Lazy<ProfileTemplateManagerImpl> LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS326S0000000_28.get$arr$(493));

    @Override // X.InterfaceC1326460kVt
    public final void LIZ(String templateId, int i, InterfaceC414700G7t callback) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TemplateApiManager.LIZ(templateId, i, callback);
    }
}
