package com.ss.android.ugc.aweme.im.group.api.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_show_invite_panel_after_create_pbl_group")
/* loaded from: classes31.dex */
public final class ABShowInvitePanelAfterCreatePublicGroupExp {

    @Group(isDefault = true, value = "默认")
    public static final ShowInvitePanelAfterCreatePublicGroupConfig LIZ = new ShowInvitePanelAfterCreatePublicGroupConfig();
    public static final Lazy LIZIZ;

    public static boolean LIZ() {
        Integer addFollowBothMember = ((ShowInvitePanelAfterCreatePublicGroupConfig) LIZIZ.getValue()).getAddFollowBothMember();
        if (addFollowBothMember != null && addFollowBothMember.intValue() == 1) {
            return true;
        }
        return false;
    }

    static {
        ShowInvitePanelAfterCreatePublicGroupConfig showInvitePanelAfterCreatePublicGroupConfig = new ShowInvitePanelAfterCreatePublicGroupConfig();
        showInvitePanelAfterCreatePublicGroupConfig.setShowInvitePanel(1);
        showInvitePanelAfterCreatePublicGroupConfig.setAddFollowBothMember(1);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(343));
    }
}
