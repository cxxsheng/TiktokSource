package com.ss.android.ugc.aweme.privacy.publish;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;

@SettingsKey("publish_post_permission_type_valid_list")
/* loaded from: classes41.dex */
public final class PublishPostPermissionTypeValidList {

    @Group(isDefault = true, value = "default")
    public static final String[] LIZ = {"0", ProfileManager.VERSION, "2", "3", "4", "5", "161", "162", "146", "163", "164"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS343S0000000_45.get$arr$(15));
}
