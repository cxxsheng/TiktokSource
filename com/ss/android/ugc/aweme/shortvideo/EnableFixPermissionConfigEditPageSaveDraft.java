package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("tool_fix_permission_config_edit_page_save_draft")
/* loaded from: classes11.dex */
public final class EnableFixPermissionConfigEditPageSaveDraft {
    public static final Lazy LIZ;

    public static final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    static {
        new EnableFixPermissionConfigEditPageSaveDraft();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(389));
    }
}
