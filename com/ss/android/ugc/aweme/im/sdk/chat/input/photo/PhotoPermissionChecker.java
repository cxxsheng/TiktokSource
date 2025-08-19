package com.ss.android.ugc.aweme.im.sdk.chat.input.photo;

import X.C1740710vI2;
import Y.ACListenerS209S0000000_42;
import Y.ACListenerS562S0100000_42;
import Y.AObjectS223S0300000_42;
import android.app.Activity;
import android.content.Context;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class PhotoPermissionChecker {
    public static boolean LIZ;

    public static PhotoPermissionChecker newInstance() {
        return new PhotoPermissionChecker();
    }

    public static boolean LIZLLL() {
        boolean z;
        try {
            Context contextLIZJ = C1740710vI2.LIZJ();
            boolean z2 = true;
            if (TargetSdkAdaptKt.needAdaptToTarget33()) {
                if (ContextCompat.checkSelfPermission(contextLIZJ, "android.permission.READ_MEDIA_IMAGES") == 0 && ContextCompat.checkSelfPermission(contextLIZJ, "android.permission.READ_MEDIA_VIDEO") == 0) {
                    z = true;
                } else {
                    z = false;
                }
                IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_PERMISSION;
                IMLog2.LJIIJ(iMModuleTag, "hasPermission needAdaptToTarget33 hasPermission " + z, null);
                if (z) {
                    return true;
                }
                if (TargetSdkAdaptKt.needAdaptToTarget34()) {
                    if (ContextCompat.checkSelfPermission(contextLIZJ, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) {
                        z2 = false;
                    }
                    IMLog2.LJIIJ(iMModuleTag, "hasPermission needAdaptToTarget34 checkUserSelected " + z2, null);
                    return z2;
                }
                IMLog2.LJIIJ(iMModuleTag, "hasPermission no permission", null);
                return false;
            }
            if (ContextCompat.checkSelfPermission(contextLIZJ, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                z2 = false;
            }
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA_PERMISSION, "hasPermission writePermissionStorage " + z2, null);
            return z2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.inp.pho.pho2", "hape", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LJ() {
        boolean z;
        try {
            Context contextLIZJ = C1740710vI2.LIZJ();
            boolean z2 = true;
            if (TargetSdkAdaptKt.needAdaptToTarget33()) {
                if (ContextCompat.checkSelfPermission(contextLIZJ, "android.permission.READ_MEDIA_IMAGES") == 0 && ContextCompat.checkSelfPermission(contextLIZJ, "android.permission.READ_MEDIA_VIDEO") == 0) {
                    z = true;
                } else {
                    z = false;
                }
                IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_PERMISSION;
                IMLog2.LJIIJ(iMModuleTag, "hasReadPermission needAdaptToTarget33 hasPermission " + z, null);
                if (z) {
                    return true;
                }
                if (TargetSdkAdaptKt.needAdaptToTarget34()) {
                    if (ContextCompat.checkSelfPermission(contextLIZJ, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) {
                        z2 = false;
                    }
                    IMLog2.LJIIJ(iMModuleTag, "hasReadPermission needAdaptToTarget34 checkUserSelected " + z2, null);
                    return z2;
                }
                IMLog2.LJIIJ(iMModuleTag, "hasReadPermission no permission", null);
                return false;
            }
            if (ContextCompat.checkSelfPermission(C1740710vI2.LIZJ(), "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                z2 = false;
            }
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA_PERMISSION, "hasReadPermission writePermissionStorage " + z2, null);
            return z2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.inp.pho.pho2", "hareape", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static void LIZ(Context context) {
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        builder.setMessage(R.string.__res_0x7f113b42);
        builder.setNegativeButton(R.string.__res_0x7f113bee, new ACListenerS209S0000000_42(4));
        builder.setPositiveButton(R.string.__res_0x7f113d60, new ACListenerS562S0100000_42(context, 7));
        DmtDialog dmtDialogCreate = builder.create();
        Intrinsics.checkNotNullParameter(dmtDialogCreate, "<this>");
        dmtDialogCreate.showDefaultDialog();
    }

    public static void LJFF(Context context) {
        boolean z;
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            LIZ = PlatformAbility.LIZIZ.getPermission().LIZJ(context, "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES");
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_PERMISSION;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshReadPermission needAdaptToTarget33 hasReadPermission ");
            sb.append(LIZ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (!LIZ && TargetSdkAdaptKt.needAdaptToTarget34()) {
                if (ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0) {
                    z = true;
                } else {
                    z = false;
                }
                LIZ = z;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("refreshReadPermission needAdaptToTarget34 hasReadPermission ");
                sb2.append(LIZ);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                return;
            }
            return;
        }
        LIZ = PlatformAbility.LIZIZ.getPermission().LIZJ(context, "android.permission.READ_EXTERNAL_STORAGE");
        IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA_PERMISSION;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("refreshReadPermission storage hasReadPermission ");
        sb3.append(LIZ);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
    }

    public final void LIZIZ(Activity activity, String str, Callback<Boolean> callback) {
        if (LJ()) {
            callback.run(Boolean.TRUE);
        } else {
            LIZJ(activity, str, callback);
        }
    }

    public final void LIZJ(Activity activity, String str, Callback<Boolean> callback) {
        List<String> listSingletonList;
        if (TargetSdkAdaptKt.needAdaptToTarget34()) {
            listSingletonList = Arrays.asList("android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
        } else if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            listSingletonList = Arrays.asList("android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES");
        } else {
            listSingletonList = Collections.singletonList("android.permission.READ_EXTERNAL_STORAGE");
        }
        PlatformAbility.LIZIZ.getPermission().LJII(activity, str, listSingletonList, new AObjectS223S0300000_42(this, activity, callback, 1));
    }

    public void checkPermission(Activity activity, String str, Callback<Boolean> callback) {
        List<String> listSingletonList;
        if (TargetSdkAdaptKt.needAdaptToTarget34()) {
            listSingletonList = Arrays.asList("android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
        } else if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            listSingletonList = Arrays.asList("android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES");
        } else {
            listSingletonList = Collections.singletonList("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_PERMISSION;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkPermission permissionList ");
        sb.append(listSingletonList);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        PlatformAbility.LIZIZ.getPermission().LJII(activity, str, listSingletonList, new AObjectS223S0300000_42(this, activity, callback, 0));
    }
}
