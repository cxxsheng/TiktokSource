package com.ss.android.ugc.aweme.im.abtest;

import X.C1447505eo;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;

@SettingsKey("im_chat_disk_manage_config")
/* loaded from: classes23.dex */
public final class ImChatStorageCleanSetting {

    @Group(isDefault = true, value = "对照组")
    public static final C1447505eo LIZ = new C1447505eo();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(128));

    public static C1447505eo LIZIZ() {
        return (C1447505eo) LIZIZ.getValue();
    }

    public static String LIZ(int i) {
        if (i >= 0 && i < LIZIZ().LJIILL().length) {
            return LIZIZ().LJIILL()[i];
        }
        return null;
    }
}
