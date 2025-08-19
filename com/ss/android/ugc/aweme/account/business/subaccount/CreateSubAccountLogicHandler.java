package com.ss.android.ugc.aweme.account.business.subaccount;

import X.C0X1W;
import X.C793650Uy0;
import Y.ACListenerS252S0200000_19;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.SubAccountCallbackType;
import com.ss.android.ugc.aweme.base.ui.MaxHeightScrollView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS940S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CreateSubAccountLogicHandler {
    public final Activity LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final BottomSheetDialog LJFF;
    public final Function2<SubAccountCallbackType, Map<String, ? extends Object>, Unit> LJI;

    public final void LIZJ() {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.LIZ);
        duxAlertDialogBuilder.verticalButton();
        duxAlertDialogBuilder.title("提示");
        duxAlertDialogBuilder.body(new StyleController() { // from class: X.0VKJ
            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToDialog(DuxAlertDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToParent(Context context, FrameLayout parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                this.LIZ.LIZIZ(context, parent);
            }
        });
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f110888, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        C0X1W.LIZJ(duxAlertDialogBuilder.build());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show error dialog, error code = ");
        sb.append(this.LIZLLL);
        AccountLog.LIZJ("CreateSubAccountDialog", StringBuilderCache.release(sb));
    }

    public final void LIZ(String str) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("enter_from", this.LIZIZ);
        c793650Uy0.LJFF("click_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_account_block_window_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountLogicHandler", "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountLogicHandler", "mobSubAccountDialog", "(Ljava/lang/String;)V", "0");
    }

    public final void LIZIZ(Context context, FrameLayout frameLayout) {
        MaxHeightScrollView maxHeightScrollView = new MaxHeightScrollView(context, null, 6);
        maxHeightScrollView.setVerticalScrollBarEnabled(true);
        maxHeightScrollView.setMaxHeight(UnitUtils.dp2px(284.0d));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse2));
        textView.setGravity(17);
        textView.setText(this.LJ);
        maxHeightScrollView.addView(textView, layoutParams);
        frameLayout.addView(maxHeightScrollView, new FrameLayout.LayoutParams(-1, -2));
    }

    public final void LIZLLL(Activity activity, String str, Function0<Unit> function0, int i, Function0<Unit> function02) {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
        duxAlertDialogBuilder.title("提示");
        duxAlertDialogBuilder.body(new StyleController() { // from class: X.0VKK
            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToDialog(DuxAlertDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToParent(Context context, FrameLayout parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                this.LIZ.LIZIZ(context, parent);
            }
        });
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, str, new ACListenerS252S0200000_19(function0, this, 6), (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.LJIIIIZZ(i, new ALambdaS940S0100000_3(function02, (Function0<Unit>) 25));
        C0X1W.LIZJ(duxAlertDialogBuilder.build());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show error dialog,error code = ");
        sb.append(this.LIZLLL);
        AccountLog.LIZJ("CreateSubAccountDialog", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CreateSubAccountLogicHandler(Activity activity, String str, Integer num, Integer num2, String str2, BottomSheetDialog bottomSheetDialog, Function2<? super SubAccountCallbackType, ? super Map<String, ? extends Object>, Unit> function2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = str2;
        this.LJFF = bottomSheetDialog;
        this.LJI = function2;
    }
}
