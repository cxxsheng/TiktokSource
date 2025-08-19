package com.ss.android.ugc.aweme.account.business.network.errorhandler;

import X.C05DQ;
import X.C0V73;
import X.C2180508Zk;
import X.C240400pb;
import X.C560250LrQ;
import X.C793650Uy0;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class HotsoonThirdPartyNoAccountHandler extends C0V73 {
    public static final String LIZIZ = C240400pb.LIZ;

    @Override // X.C0V73
    public final boolean LIZ() {
        final Context context = this.LIZ.getContext();
        if (context != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.title(R.string.__res_0x7f110881);
            duxAlertDialogBuilder.body(new StyleController() { // from class: com.ss.android.ugc.aweme.account.business.network.errorhandler.HotsoonThirdPartyNoAccountHandler$handle$1$1
                @Override // com.bytedance.dux.dialog.alert.StyleController
                public final void attachToDialog(DuxAlertDialog dialog) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                }

                @Override // com.bytedance.dux.dialog.alert.StyleController
                public final void attachToParent(Context context2, FrameLayout parent) {
                    Drawable drawableLIZ;
                    SpannableString spannableString;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    DuxTextView duxTextView = new DuxTextView(context2, null, 0);
                    Context context3 = context;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new FrameLayout.LayoutParams(-2, -2, 17));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(context2.getString(R.string.__res_0x7f110887));
                    sb.append(' ');
                    duxTextView.setText(StringBuilderCache.release(sb));
                    duxTextView.setTextSize(1, 14.0f);
                    duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextReverse2));
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.__res_0x7f0601f4);
                    C05DQ.LIZ(duxTextView, "账号找回功能", iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, new ALambdaS897S0100000_13(context3, 60), null, 16);
                    Drawable drawable = ContextCompat.getDrawable(context3, R.drawable.__res_0x7f082aec);
                    if (drawable != null && (drawableLIZ = C560250LrQ.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, drawable)) != null) {
                        float f = 12;
                        drawableLIZ.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    } else {
                        drawableLIZ = null;
                    }
                    C2180508Zk c2180508Zk = new C2180508Zk(drawableLIZ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    CharSequence text = duxTextView.getText();
                    if ((text instanceof SpannableString) && (spannableString = (SpannableString) text) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c2180508Zk, spannableString.length() - 1, spannableString.length(), 33);
                    }
                    parent.addView(duxTextView);
                }
            });
            duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f110888, new ALambdaS956S0100000_19(this, 13));
            DuxAlertDialog duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
            duxAlertDialogLIZ.setCanceledOnTouchOutside(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("params_for_special", "uc_login");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("qq_unbind_window_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.network.errorhandler.HotsoonThirdPartyNoAccountHandler", "com.ss.android.ugc.aweme.account.business.network.errorhandler.HotsoonThirdPartyNoAccountHandler", "handle", "()Z", "0");
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotsoonThirdPartyNoAccountHandler(BaseAccountFlowFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }
}
