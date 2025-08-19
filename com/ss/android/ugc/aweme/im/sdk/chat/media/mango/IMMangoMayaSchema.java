package com.ss.android.ugc.aweme.im.sdk.chat.media.mango;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_mango25_playsticker_duoshan_schema")
/* loaded from: classes.dex */
public final class IMMangoMayaSchema {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMMangoMayaSchema$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.IMMangoMayaSchema$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            Lazy lazy = IMMangoMayaSchema.LIZ;
            String str = (String) settingsManager.getValueSafely("im_mango25_playsticker_duoshan_schema", String.class, "sslocal://polaris/proxy?scene_key=ds_driving_popup&ug_activity_id=mango_ever_fission");
            if (str == null) {
                Lazy lazy2 = IMMangoMayaSchema.LIZ;
                return "sslocal://polaris/proxy?scene_key=ds_driving_popup&ug_activity_id=mango_ever_fission";
            }
            return str;
        }
    });
}
