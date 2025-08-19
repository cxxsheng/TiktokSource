package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C0MZ3;
import X.C0MZ4;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@SettingsKey("im_message_duoshan_config")
/* loaded from: classes45.dex */
public final class ImDoShineMsgSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(583));

    public static C0MZ4 LIZ(int i) {
        C0MZ4 c0mz4 = (C0MZ4) ((Map) LIZ.getValue()).get(Integer.valueOf(i));
        if (c0mz4 == null) {
            return (C0MZ4) ((LinkedHashMap) C0MZ3.LIZ).get(Integer.valueOf(i));
        }
        return c0mz4;
    }
}
