package com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel;

import X.C1081040e83;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@SettingsKey("wechat_config_in_share_panel")
/* loaded from: classes18.dex */
public final class SharePanelWeChatFriendConfigSettings {

    @Group
    public static final C1081040e83 LIZ = new C1081040e83(null, null, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(53));

    public static String LIZ() {
        String strLIZIZ = ((C1081040e83) LIZIZ.getValue()).LIZIZ();
        if (strLIZIZ == null) {
            return "加微信朋友";
        }
        return strLIZIZ;
    }
}
