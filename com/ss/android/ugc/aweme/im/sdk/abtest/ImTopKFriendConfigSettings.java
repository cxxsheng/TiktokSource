package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1856670yJ4;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_topk_friend_query_config_info_key")
/* loaded from: classes31.dex */
public final class ImTopKFriendConfigSettings {
    public static final ImTopKFriendConfigSettings LIZ = new ImTopKFriendConfigSettings();

    @Group(isDefault = true, value = "默认配置")
    public static final C1856670yJ4 LIZIZ = new C1856670yJ4();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(494));

    public static boolean LIZ() {
        Boolean boolLIZ = ((C1856670yJ4) LIZJ.getValue()).LIZ();
        if (boolLIZ != null) {
            return boolLIZ.booleanValue();
        }
        return true;
    }
}
