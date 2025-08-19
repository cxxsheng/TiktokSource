package com.ss.android.ugc.aweme.location.permission.bottombarv2;

import X.C0WX3;
import X.C0WX4;
import X.C840850Wrw;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BottomBarDialog extends AppCompatDialog {
    public static final C0WX3 Companion = new Object() { // from class: X.0WX3
    };
    public int bottomMargin;
    public C0WX4 listsener;

    public final int getBottomMargin() {
        return this.bottomMargin;
    }

    public final C0WX4 getListsener() {
        return this.listsener;
    }

    public final void setBottomMargin(int i) {
        this.bottomMargin = i;
    }

    public final void setListsener(C0WX4 c0wx4) {
        this.listsener = c0wx4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarDialog(Context context) {
        super(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.bottomMargin = 34;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        C0WX4 c0wx4;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        WindowInsetsControllerCompat windowInsetsController;
        int iLIZIZ;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            supportRequestWindowFeature(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
        }
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        setContentView(R.layout.__res_0x7f0d28b6);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawableResource(R.color.transparent);
            window2.setLayout(-1, -2);
            WindowCompat.setDecorFitsSystemWindows(window2, false);
            window2.setLayout(-1, -2);
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = window2.getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                window2.setAttributes(attributes);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
            window2.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2), 9472);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 131072);
            WindowManager.LayoutParams attributes2 = window2.getAttributes();
            Context context = window2.getContext();
            if (context instanceof Activity) {
                iLIZIZ = ((Activity) context).findViewById(android.R.id.content).getHeight();
            } else {
                iLIZIZ = C840850Wrw.LIZIZ();
            }
            attributes2.y = iLIZIZ - DimensUtilKt.LIZIZ(Integer.valueOf(this.bottomMargin));
            attributes2.gravity = 48;
            window2.setAttributes(attributes2);
        }
        Window window3 = getWindow();
        if (window3 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null && (windowInsetsController = ViewCompat.getWindowInsetsController(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView)) != null) {
            windowInsetsController.setAppearanceLightStatusBars(false);
        }
        View viewFindViewById = findViewById(R.id.b4z);
        if (viewFindViewById != null && (c0wx4 = this.listsener) != null) {
            c0wx4.onCreated(viewFindViewById);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.bottomMargin = 34;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarDialog(Context context, boolean z, DialogInterface.OnCancelListener cancelListener) {
        super(context, z, cancelListener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cancelListener, "cancelListener");
        this.bottomMargin = 34;
    }
}
