package com.ss.android.ugc.aweme.commercialize.util;

import X.C385001Uv;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("enable_async_action_mask_record")
/* loaded from: classes.dex */
public final class AsyncActionMaskRecord {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AsyncActionMaskRecord$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.util.AsyncActionMaskRecord$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AsyncActionMaskRecord.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("enable_async_action_mask_record", "com/ss/android/ugc/aweme/commercialize/util/AsyncActionMaskRecord", "ExpGroup1", true));
        }
    });
}
