package com.ss.android.ugc.aweme.setting;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

@SettingsKey("jank_data_manager_setting")
/* loaded from: classes36.dex */
public final class JankDataManagerSetting {
    public static final Lazy delay$delegate;
    public static final Lazy enable$delegate;
    public static final JankDataManagerSetting INSTANCE = new JankDataManagerSetting();

    @Group(isDefault = true, value = "disable")
    public static final JankDataSettingType DEFAULT = new JankDataSettingType();
    public static final Lazy setting$delegate = LazyKt__LazyJVMKt.lazy((JankDataManagerSetting$setting$2) new Function0<JankDataSettingType>() { // from class: com.ss.android.ugc.aweme.setting.JankDataManagerSetting$setting$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JankDataSettingType invoke() {
            try {
                Object value = SettingsManager.getInstance().getValue("jank_data_manager_setting", JankDataSettingType.class);
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.setting.JankDataSettingType");
                return (JankDataSettingType) value;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.JankDataManagerSetting$setting$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return JankDataManagerSetting.DEFAULT;
            }
        }
    });

    @JvmStatic
    public static /* synthetic */ void getDelay$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSetting$annotations() {
    }

    public static final long getDelay() {
        return ((Number) delay$delegate.getValue()).longValue();
    }

    public static final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }

    public static final JankDataSettingType getSetting() {
        return (JankDataSettingType) setting$delegate.getValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        enable$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.JankDataManagerSetting$enable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(JankDataManagerSetting.getSetting().getEnable());
            }
        });
        delay$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.setting.JankDataManagerSetting$delay$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                return Long.valueOf(RangesKt___RangesKt.coerceAtLeast(JankDataManagerSetting.getSetting().getDelay(), 1000L));
            }
        });
    }
}
