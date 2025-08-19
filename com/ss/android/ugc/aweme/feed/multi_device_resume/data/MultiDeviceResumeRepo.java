package com.ss.android.ugc.aweme.feed.multi_device_resume.data;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes28.dex */
public final class MultiDeviceResumeRepo {
    public static final Keva LIZ = Keva.getRepo("multi_device_resume");

    public static void LIZIZ() {
        Activity currentActivity;
        Keva keva = LIZ;
        int i = keva.getInt("passive_notice_deny_times", 0) + 1;
        keva.storeInt("passive_notice_deny_times", i);
        if (i >= 5 && !keva.getBoolean("user_enable_by_manual", false) && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
            MultiDeviceResumeManager.LIZIZ(currentActivity, false, false, AFLambdaS391S0000000_33.get$arr$(125));
        }
    }

    public static boolean LIZ(Date data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String str = new SimpleDateFormat("yyyy-MM-dd HH", Locale.getDefault()).format(data);
        Intrinsics.checkNotNull(str);
        int intSafely = DataTransferHelperKt.toIntSafely(StringsKt___StringsKt.takeLast(str, 2));
        int iLJIJI = MultiDeviceResumeExperiment.LIZJ().LJIJI();
        if (intSafely <= MultiDeviceResumeExperiment.LIZJ().LJIJ() && iLJIJI <= intSafely) {
            return true;
        }
        return false;
    }
}
