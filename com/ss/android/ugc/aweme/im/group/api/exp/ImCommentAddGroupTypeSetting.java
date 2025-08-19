package com.ss.android.ugc.aweme.im.group.api.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("comment_group_type_filter")
/* loaded from: classes31.dex */
public final class ImCommentAddGroupTypeSetting {

    @Group(isDefault = true, value = "默认")
    public static final int[] LIZ;
    public static final Lazy LIZIZ;

    static {
        CreateGroupParams.Companion.getClass();
        LIZ = CollectionsKt___CollectionsKt.toIntArray(CreateGroupParams.allTypes);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(351));
    }
}
