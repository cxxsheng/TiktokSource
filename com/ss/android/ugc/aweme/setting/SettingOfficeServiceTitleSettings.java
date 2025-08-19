package com.ss.android.ugc.aweme.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("setting_office_service_title")
/* loaded from: classes.dex */
public final class SettingOfficeServiceTitleSettings {

    @Group(isDefault = true, value = "default")
    public static final String DEFAULT = "抖音官方服务热线";

    @Group(defaultIn = {4}, value = "jingxuan")
    public static final String DEFAULT_JINGXUAN = "客户服务热线";
    public static final SettingOfficeServiceTitleSettings INSTANCE = new SettingOfficeServiceTitleSettings();
    public static final Lazy title$delegate = LazyKt__LazyJVMKt.lazy((SettingOfficeServiceTitleSettings$title$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.SettingOfficeServiceTitleSettings$title$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingOfficeServiceTitleSettings.DEFAULT;
            try {
                stringValue = ABManager.getInstance().getStringValue(true, "setting_office_service_title", 31744, SettingOfficeServiceTitleSettings.DEFAULT);
                return stringValue;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.SettingOfficeServiceTitleSettings$title$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return stringValue;
            }
        }
    });

    public final String getTitle() {
        Object value = title$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }
}
