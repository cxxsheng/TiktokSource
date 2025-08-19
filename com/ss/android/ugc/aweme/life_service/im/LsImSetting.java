package com.ss.android.ugc.aweme.life_service.im;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;

@SettingsKey("poi_im_settings")
/* loaded from: classes43.dex */
public final class LsImSetting {
    public static final LsImSetting INSTANCE = new LsImSetting();

    @Group(isDefault = true, value = "默认配置")
    public static final PoiImConfig LIZ = new PoiImConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(105));

    public final PoiImConfig getConfig() {
        return (PoiImConfig) LIZIZ.getValue();
    }
}
