package com.ss.android.ugc.aweme.im.group.api.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_create_group_panel_order_config")
/* loaded from: classes31.dex */
public final class IMCreateGroupPanelDataConfigExp {

    @Group(isDefault = true)
    public static final CreateGroupPanelDataConfigModel LIZ = new CreateGroupPanelDataConfigModel();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(345));

    public static boolean LIZ() {
        Integer friendTagShow = ((CreateGroupPanelDataConfigModel) LIZIZ.getValue()).getFriendTagShow();
        if (friendTagShow != null && friendTagShow.intValue() == 1) {
            return true;
        }
        return false;
    }
}
