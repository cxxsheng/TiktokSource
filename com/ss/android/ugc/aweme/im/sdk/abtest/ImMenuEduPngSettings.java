package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_menu_edu_png_settings")
/* loaded from: classes.dex */
public final class ImMenuEduPngSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.ImMenuEduPngSettings$url$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("im_menu_edu_png_settings", "https://p1.douyinpic.com/obj/im-resource/ic_im_private_menu_edu.png");
        }
    });
}
