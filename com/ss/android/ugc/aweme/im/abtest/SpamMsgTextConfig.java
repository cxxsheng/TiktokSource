package com.ss.android.ugc.aweme.im.abtest;

import X.C2065207wF;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

@SettingsKey("im_spam_message_setting")
/* loaded from: classes5.dex */
public final class SpamMsgTextConfig {

    @Group(isDefault = true)
    public static final Map<String, C2065207wF> LIZ = new LinkedHashMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(176));

    public static Map LIZ() {
        return (Map) LIZIZ.getValue();
    }
}
