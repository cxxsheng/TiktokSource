package com.ss.android.ugc.aweme.homepage.experiment;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@SettingsKey("home_dot_async_degrade")
/* loaded from: classes.dex */
public final class HomeDotTabAsyncSetting {

    @Group(isDefault = true, value = "默认各tab均异步")
    public static final String[] LIZ = {""};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.homepage.experiment.HomeDotTabAsyncSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                String[] strArr = HomeDotTabAsyncSetting.LIZ;
                String[] strArr2 = (String[]) settingsManager.getValueSafely("home_dot_async_degrade", String[].class, strArr);
                if (strArr2 != null) {
                    return strArr2;
                }
                return strArr;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ex.HomeDotTabAsyncSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return HomeDotTabAsyncSetting.LIZ;
            }
        }
    });

    @JvmStatic
    public static final boolean LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return ArraysKt___ArraysKt.contains((String[]) LIZIZ.getValue(), str);
    }
}
