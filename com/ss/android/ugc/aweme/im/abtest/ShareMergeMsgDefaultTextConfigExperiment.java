package com.ss.android.ugc.aweme.im.abtest;

import X.C1727200uwF;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("share_merge_msg_default_text_config")
/* loaded from: classes29.dex */
public final class ShareMergeMsgDefaultTextConfigExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C1727200uwF LIZ = new C1727200uwF();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(282));

    public static String LIZ(int i, int i2) {
        Map<String, String> map = ((C1727200uwF) LIZIZ.getValue()).LIZIZ().get(String.valueOf(i));
        if (map == null) {
            return null;
        }
        String str = map.get(String.valueOf(i2));
        if (str == null) {
            return map.get("default_text");
        }
        return str;
    }
}
