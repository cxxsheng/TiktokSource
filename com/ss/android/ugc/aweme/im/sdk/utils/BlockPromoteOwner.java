package com.ss.android.ugc.aweme.im.sdk.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_group_feature_off_promote_owner")
/* loaded from: classes.dex */
public final class BlockPromoteOwner {
    public static final BlockPromoteOwner LIZ = new BlockPromoteOwner();

    @Group(isDefault = true, value = "当前线上, 不做任何改动")
    public static final String DEFAULT = "0";
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((BlockPromoteOwner$BLOCK_PROMOTE_OWNER$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.utils.BlockPromoteOwner$BLOCK_PROMOTE_OWNER$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zAreEqual;
            String stringValue = ABManager.getInstance().getStringValue(true, "im_group_feature_off_promote_owner", 31744, "0");
            if (stringValue != null) {
                zAreEqual = Intrinsics.areEqual(stringValue, ProfileManager.VERSION);
            } else {
                zAreEqual = false;
            }
            return Boolean.valueOf(zAreEqual);
        }
    });
}
