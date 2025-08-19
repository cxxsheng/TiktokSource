package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C388101Wa;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_bullet_card_hint_opt_v2_setting")
/* loaded from: classes.dex */
public final class IMBulletCardHintV2OptSetting {

    @Group(isDefault = true, value = "默认")
    public static final C388101Wa LIZ = new C388101Wa(new LinkedHashMap());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((IMBulletCardHintV2OptSetting$value$2) new Function0<C388101Wa>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.IMBulletCardHintV2OptSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C388101Wa invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C388101Wa c388101Wa = IMBulletCardHintV2OptSetting.LIZ;
            C388101Wa c388101Wa2 = (C388101Wa) settingsManager.getValueSafely("im_bullet_card_hint_opt_v2_setting", C388101Wa.class, c388101Wa);
            if (c388101Wa2 == null) {
                C388101Wa c388101Wa3 = IMBulletCardHintV2OptSetting.LIZ;
                return c388101Wa;
            }
            return c388101Wa2;
        }
    });
}
