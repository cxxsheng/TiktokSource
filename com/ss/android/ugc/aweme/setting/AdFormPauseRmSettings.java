package com.ss.android.ugc.aweme.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@SettingsKey("ad_form_remove_pause")
/* loaded from: classes.dex */
public final class AdFormPauseRmSettings {
    public static final AdFormPauseRmSettings INSTANCE = new AdFormPauseRmSettings();

    @Group(isDefault = true, value = "开启")
    public static final boolean DEFAULT = true;
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((AdFormPauseRmSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.AdFormPauseRmSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ad_form_remove_pause", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.AdFormPauseRmSettings$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Boolean.valueOf(AdFormPauseRmSettings.INSTANCE.getDEFAULT());
            }
            return (Boolean) objCreateFailure;
        }
    });

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public static final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
