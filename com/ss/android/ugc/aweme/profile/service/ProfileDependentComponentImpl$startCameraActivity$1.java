package com.ss.android.ugc.aweme.profile.service;

import X.C0I88;
import X.C19869912hy;
import X.C19870012hz;
import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public /* synthetic */ class ProfileDependentComponentImpl$startCameraActivity$1 extends FunctionReferenceImpl implements Function5<Activity, Fragment, Integer, String, String, Unit> {
    public static final ProfileDependentComponentImpl$startCameraActivity$1 INSTANCE = new ProfileDependentComponentImpl$startCameraActivity$1();

    public ProfileDependentComponentImpl$startCameraActivity$1() {
        super(5, C19870012hz.class, "startCameraActivity", "startCameraActivity(Landroid/app/Activity;Landroidx/fragment/app/Fragment;ILjava/lang/String;Ljava/lang/String;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Unit invoke(Activity activity, Fragment fragment, Integer num, String str, String str2) {
        invoke(activity, fragment, num.intValue(), str, str2);
        return Unit.INSTANCE;
    }

    public final void invoke(Activity p0, Fragment fragment, int i, String p3, String p4) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p3, "p3");
        Intrinsics.checkNotNullParameter(p4, "p4");
        if (!Intrinsics.areEqual("mounted", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
            UIUtils.displayToastWithIcon(p0, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116708);
            return;
        }
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        File file = new File(p3);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, p4);
        intent.addFlags(1);
        intent.putExtra("output", C0I88.LIZ(p0, file2));
        try {
            if (fragment == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(p0, intent, i);
            } else {
                fragment.startActivityForResult(intent, i);
            }
            ((C19869912hy) BusinessComponentServiceUtils.getIMBusinessService()).getClass();
            NotificationManager.LIZ().LJIJJ(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.cam52", "stcamac", "java/lang/Exception", ProfileManager.VERSION);
            UIUtils.displayToastWithIcon(p0, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116705);
        }
    }
}
