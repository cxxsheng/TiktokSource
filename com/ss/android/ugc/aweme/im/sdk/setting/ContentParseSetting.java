package com.ss.android.ugc.aweme.im.sdk.setting;

import X.C1734820v8X;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_content_parse_version")
/* loaded from: classes29.dex */
public final class ContentParseSetting {

    @Group("默认配置")
    public static final C1734820v8X LIZ = new C1734820v8X(5, 2, 7, 2, 1, 2, 5, 2, 4, 2, 1, 3, 6, 1, 1, 3, 4);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(683));

    @JvmStatic
    public static final byte LIZ() {
        return (byte) LIZJ().LIZIZ();
    }

    @JvmStatic
    public static final byte LIZIZ() {
        return (byte) (LIZJ().LJIIIZ() + LIZ());
    }

    public static C1734820v8X LIZJ() {
        return (C1734820v8X) LIZIZ.getValue();
    }
}
