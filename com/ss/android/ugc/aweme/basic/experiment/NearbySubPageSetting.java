package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("nearby_sub_page_setting")
/* loaded from: classes13.dex */
public final class NearbySubPageSetting {

    @Group(isDefault = true)
    public static final SubPageConfig LIZ = new SubPageConfig(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{ProfileManager.VERSION, "2"}), 200);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(378));
}
