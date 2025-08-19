package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_new_manage_setting")
/* loaded from: classes29.dex */
public final class ImGroupNewMangeSetting {

    @Group(isDefault = true, value = "默认")
    public static final int[] LIZ;
    public static final Lazy LIZIZ;

    static {
        CreateGroupParams.Companion.getClass();
        LIZ = CollectionsKt___CollectionsKt.toIntArray(CreateGroupParams.socialGroupTypes);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(557));
    }
}
