package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_not_display_config")
/* loaded from: classes17.dex */
public final class NotDisplayDoubleCheckSetting {

    @Group(isDefault = true)
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("sheet_title", "不显示的会话，可以通过搜索找回"), TuplesKt.to("confirm_title", "不显示该聊天"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(699));
}
