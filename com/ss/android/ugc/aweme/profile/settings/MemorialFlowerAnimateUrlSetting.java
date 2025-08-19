package com.ss.android.ugc.aweme.profile.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("memorial_flower_lottie_zip_download")
/* loaded from: classes.dex */
public final class MemorialFlowerAnimateUrlSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<String>() { // from class: com.ss.android.ugc.aweme.profile.settings.MemorialFlowerAnimateUrlSetting$url$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = SettingsManager.getInstance().getStringValue("memorial_flower_lottie_zip_download", "https://sf3-cdn-tos.douyinstatic.com/obj/nearby-resource/lottie.zip");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.set1.MemorialFlowerAnimateUrlSetting$url$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str == null) {
                Lazy lazy = MemorialFlowerAnimateUrlSetting.LIZ;
                return "https://sf3-cdn-tos.douyinstatic.com/obj/nearby-resource/lottie.zip";
            }
            return str;
        }
    });
}
