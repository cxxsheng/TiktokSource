package com.ss.android.ugc.aweme.setting;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_brush_default_color_key")
/* loaded from: classes.dex */
public final class ImBrushDefaultColorConfig {
    public static final ImBrushDefaultColorConfig INSTANCE = new ImBrushDefaultColorConfig();

    @Group(isDefault = true, value = "默认值")
    public static final String DEFAULT = "#FFEA4040";
    public static final Lazy brushColor$delegate = LazyKt__LazyJVMKt.lazy((ImBrushDefaultColorConfig$brushColor$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.ImBrushDefaultColorConfig$brushColor$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("im_brush_default_color_key", "#FFEA4040");
        }
    });

    public final String getBrushColor() {
        return (String) brushColor$delegate.getValue();
    }

    public final int getConfigDefaultColor() {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(getBrushColor());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.imb1", "gcondefcol", "java/lang/Exception", ProfileManager.VERSION);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(DEFAULT);
        }
    }
}
