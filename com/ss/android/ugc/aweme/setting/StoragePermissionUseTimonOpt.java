package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("storage_permission_use_timon_opt")
/* loaded from: classes11.dex */
public final class StoragePermissionUseTimonOpt {

    @Group(isDefault = true)
    public static final boolean DEFAULT = false;
    public static final StoragePermissionUseTimonOpt INSTANCE = new StoragePermissionUseTimonOpt();
    public static final Lazy isOpen$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(360));
    public static final Lazy isSdkSupport$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(361));

    public final boolean isOpen() {
        return ((Boolean) isOpen$delegate.getValue()).booleanValue();
    }

    public final boolean isSdkSupport() {
        return ((Boolean) isSdkSupport$delegate.getValue()).booleanValue();
    }
}
