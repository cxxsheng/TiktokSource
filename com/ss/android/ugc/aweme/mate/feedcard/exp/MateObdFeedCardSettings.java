package com.ss.android.ugc.aweme.mate.feedcard.exp;

import X.C19389310me;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("familiar_feed_obd_card_settings")
/* loaded from: classes33.dex */
public final class MateObdFeedCardSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C19389310me LIZ = new C19389310me("添加新朋友", "成为朋友需要双方都确认\n你发的内容 朋友会先看到\n试试从互关中选择你想添加的朋友", "忽略", "去添加朋友", "", "", 2, 1, 24);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(426));

    public static C19389310me LIZ() {
        return (C19389310me) LIZIZ.getValue();
    }

    public static int LIZIZ() {
        if (LIZ().LIZLLL() <= 0) {
            return 1;
        }
        return LIZ().LIZLLL() - 1;
    }
}
