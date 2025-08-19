package com.ss.android.ugc.aweme.qrcode.ecom.util;

import X.C03BT;
import android.app.Activity;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ScanPermissionHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
        duxAlertDialogBuilder.message("你还没有开启存储权限,开启后即可上传照片");
        duxAlertDialogBuilder.title("开启存储权限");
        duxAlertDialogBuilder.horizontalButton();
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "以后再说", (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.positiveButton("继续", new ALambdaS939S0100000_2((Activity) activity, 63));
        duxAlertDialogBuilder.show();
    }

    public static void LIZIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String strPermissionRequestText = C03BT.LIZIZ.permissionRequestText();
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
        duxAlertDialogBuilder.message(strPermissionRequestText);
        duxAlertDialogBuilder.title("开启相机权限");
        duxAlertDialogBuilder.horizontalButton();
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "以后再说", (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.positiveButton("继续", new ALambdaS939S0100000_2(activity, 64));
        duxAlertDialogBuilder.show();
    }
}
