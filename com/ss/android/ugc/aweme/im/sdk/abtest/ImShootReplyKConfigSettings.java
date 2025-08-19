package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C14OQ;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_shoot_reply_config_info_key")
/* loaded from: classes37.dex */
public final class ImShootReplyKConfigSettings {
    public static final ImShootReplyKConfigSettings LIZ = new ImShootReplyKConfigSettings();

    @Group(isDefault = true, value = "默认配置")
    public static final C14OQ LIZIZ = new C14OQ();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(386));

    public static int LIZ() {
        Integer numLIZ = ((C14OQ) LIZJ.getValue()).LIZ();
        if (numLIZ != null) {
            return numLIZ.intValue();
        }
        return 5;
    }
}
