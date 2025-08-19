package com.ss.android.ugc.aweme.feed.multi_device_resume.utils;

import X.C1690690tzM;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeNewExperiment;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.ui.ToastOpt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class MultiDeviceResumeUtils {
    public static final Lazy LIZ = FeedDescExternalKt.LIZLLL(AFLambdaS300S0000000_4.get$arr$(393));
    public static final boolean LIZIZ = IPadCommonServiceDelegate.INSTANCE.isPad();

    public static long LIZLLL() {
        return DataTransferHelperKt.LJFF(AccountProxyService.userService().getCurUserId());
    }

    public static long LIZIZ(IPlayerManager iPlayerManager) {
        if (iPlayerManager != null) {
            return MathKt__MathJVMKt.roundToLong(iPlayerManager.getCurrentPosition() / 1000.0f);
        }
        return MathKt__MathJVMKt.roundToLong(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() / 1000.0f);
    }

    public static int LJI(boolean z) {
        if (z) {
            return ((Number) MultiDeviceResumeExperiment.LIZLLL.getValue()).intValue();
        }
        return ((Number) MultiDeviceResumeExperiment.LJ.getValue()).intValue();
    }

    public static void LJII(String text) {
        Activity validTopActivity;
        Intrinsics.checkNotNullParameter(text, "text");
        if (((Boolean) MultiDeviceResumeExperiment.LIZJ.getValue()).booleanValue() && (validTopActivity = ActivityStack.getValidTopActivity()) != null) {
            DuxToast.showText(validTopActivity, text);
        }
    }

    public static boolean LIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        try {
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mul7.ut.mul133", "isVideoType", "java/lang/NullPointerException", ProfileManager.VERSION);
        }
        if (!CollectionsKt___CollectionsKt.contains((Set) LIZ.getValue(), Integer.valueOf(aweme.getAwemeType())) || aweme.isRelieve() || !PrivacyPermissionService.LIZIZ.LJFF(aweme)) {
            return false;
        }
        return true;
    }

    public static void LJ(Activity activity, Integer num) {
        int iLJI;
        int i;
        if (activity == null) {
            ALog.e("MultiDeviceResumeUtils", "showEntranceClickToast >>> context is null", new Throwable("showEntranceClickToast >>> context is null"));
            return;
        }
        if (num != null) {
            iLJI = num.intValue();
        } else {
            iLJI = LJI(false);
        }
        if (iLJI != 1) {
            if (iLJI != 2) {
                if (iLJI != 3) {
                    if (LIZIZ) {
                        i = R.string.__res_0x7f111c0f;
                    } else {
                        i = R.string.__res_0x7f111c09;
                    }
                } else {
                    i = R.string.__res_0x7f111c0d;
                }
            } else {
                i = R.string.__res_0x7f111c0a;
            }
        } else {
            i = R.string.__res_0x7f111c10;
        }
        ToastOpt.LIZIZ(i, activity);
    }

    public static void LJFF(int i, Activity activity) {
        int i2;
        if (activity == null) {
            ALog.e("MultiDeviceResumeUtils", "showResumeSuccessToast >>> context is null", new Throwable("showResumeSuccessToast >>> context is null"));
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    i2 = R.string.__res_0x7f111c00;
                } else {
                    i2 = R.string.__res_0x7f111c02;
                }
            } else {
                i2 = R.string.__res_0x7f111c01;
            }
        } else if (MultiDeviceResumeNewExperiment.LIZIZ()) {
            i2 = R.string.__res_0x7f111c05;
        } else {
            i2 = R.string.__res_0x7f111c03;
        }
        ToastOpt.LIZIZ(i2, activity);
    }

    public static String LIZJ(Activity activity, Integer num) {
        int iLJI;
        int i;
        if (activity == null) {
            ALog.e("MultiDeviceResumeUtils", "showEntranceClickToast >>> context is null", new Throwable("showEntranceClickToast >>> context is null"));
            return "";
        }
        try {
            if (num != null) {
                iLJI = num.intValue();
            } else {
                iLJI = LJI(false);
            }
            if (iLJI != 1) {
                if (iLJI != 2) {
                    if (iLJI != 3) {
                        if (LIZIZ) {
                            i = R.string.__res_0x7f111c0f;
                        } else {
                            i = R.string.__res_0x7f111c09;
                        }
                    } else {
                        i = R.string.__res_0x7f111c0d;
                    }
                } else {
                    i = R.string.__res_0x7f111c0a;
                }
            } else {
                i = R.string.__res_0x7f111c10;
            }
            return activity.getText(i).toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mul7.ut.mul133", "gtoadet", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
