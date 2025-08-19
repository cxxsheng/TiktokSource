package com.ss.android.ugc.aweme.account.utils;

import X.C05DQ;
import X.C0V6W;
import X.C793650Uy0;
import X.C798140VCn;
import X.C806930VeK;
import X.C806950VeM;
import X.C806970VeO;
import X.InterfaceC806980VeP;
import android.content.Context;
import android.text.SpannableString;
import android.widget.FrameLayout;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.experiment.ThirdPartyLoginMessageSetting;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS40S1400000_19;
import kotlin.jvm.internal.ALambdaS88S1300000_19;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ThirdPartyUtil {
    public static final ThirdPartyUtil LIZ = new ThirdPartyUtil();

    public static void LIZ(ThirdPartyLoginMessageSetting.DialogType dialogType, String str) {
        String str2;
        int i = C806970VeO.LIZ[dialogType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    str2 = "weixinlogin_fail_window_click";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str2 = "weixinlogin_block_window_click";
            }
        } else {
            str2 = "QQlogin_block_window_click";
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("button", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.ThirdPartyUtil", "com.ss.android.ugc.aweme.account.utils.ThirdPartyUtil", "mobDialogClick", "(Lcom/ss/android/ugc/aweme/account/experiment/ThirdPartyLoginMessageSetting$DialogType;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(BaseAccountFlowFragment fragment, String str) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Context context = fragment.getContext();
        if (context != null && str != null && str.length() != 0) {
            MediatorLiveData mediatorLiveDataLIZIZ = C0V6W.LIZIZ(fragment.getActivity());
            if (mediatorLiveDataLIZIZ != null) {
                mediatorLiveDataLIZIZ.setValue(Boolean.TRUE);
            }
            LIZIZ(context, str, new ALambdaS956S0100000_19(fragment, 26));
        }
    }

    public static void LIZIZ(Context context, final String mobile, Function2 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(listener, "listener");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(R.string.__res_0x7f110906);
        duxAlertDialogBuilder.body(new StyleController() { // from class: com.ss.android.ugc.aweme.account.utils.ThirdPartyUtil$realShowDialog$1
            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToDialog(DuxAlertDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToParent(Context context2, FrameLayout parent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                DuxTextView duxTextView = new DuxTextView(context2, null, 0);
                String str = mobile;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new FrameLayout.LayoutParams(-2, -2, 17));
                String string = context2.getString(R.string.__res_0x7f110883);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                duxTextView.setText(new SpannableString(str2));
                duxTextView.setTextSize(1, 14.0f);
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextReverse2));
                C05DQ.LIZ(duxTextView, "请您使用手机号登录", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060156), AFLambdaS354S0000000_2.get$arr$(100), null, 16);
                parent.addView(duxTextView);
            }
        });
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f110888, listener);
        DuxAlertDialog duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
        duxAlertDialogLIZ.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("qq_bind_window_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.ThirdPartyUtil", "com.ss.android.ugc.aweme.account.utils.ThirdPartyUtil", "realShowDialog", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "0");
    }

    public static void LIZLLL(Context context, String platform, boolean z, BaseAccountFlowFragment baseAccountFlowFragment, InterfaceC806980VeP interfaceC806980VeP) {
        Pair pair;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(platform, "platform");
        String str3 = null;
        if (Intrinsics.areEqual(platform, "qzone_sns")) {
            pair = TuplesKt.to(ThirdPartyLoginMessageSetting.DialogType.QQ, ThirdPartyLoginMessageSetting.LIZ.LIZ());
        } else if (Intrinsics.areEqual(platform, "weixin")) {
            if (!z) {
                pair = TuplesKt.to(ThirdPartyLoginMessageSetting.DialogType.WEIXIN, ThirdPartyLoginMessageSetting.LIZ.LIZJ());
            } else {
                pair = TuplesKt.to(ThirdPartyLoginMessageSetting.DialogType.WEIXIN_FAILED, ThirdPartyLoginMessageSetting.LIZ.LIZIZ());
            }
        } else {
            return;
        }
        if (pair != null) {
            ThirdPartyLoginMessageSetting.DialogType dialogType = (ThirdPartyLoginMessageSetting.DialogType) pair.getFirst();
            C806950VeM c806950VeM = (C806950VeM) pair.getSecond();
            if (c806950VeM == null) {
                return;
            }
            C806930VeK c806930VeK = new C806930VeK(null);
            int[] iArr = C806970VeO.LIZ;
            int i = iArr[dialogType.ordinal()];
            if (i == 1) {
                str = "qq";
            } else if (i == 2 || i == 3) {
                str = "weixin";
            } else {
                str = null;
            }
            String str4 = str;
            c806930VeK.LJIIL = new ALambdaS88S1300000_19(dialogType, baseAccountFlowFragment, c806950VeM, str4, 0);
            c806930VeK.LJIIIZ = new ALambdaS88S1300000_19(dialogType, baseAccountFlowFragment, c806950VeM, str4, 1);
            if (dialogType == ThirdPartyLoginMessageSetting.DialogType.WEIXIN_FAILED) {
                c806930VeK.LIZ = c806950VeM.LJ();
                c806930VeK.LIZIZ = c806950VeM.LIZ();
                String strLIZJ = c806950VeM.LIZJ();
                ALambdaS88S1300000_19 aLambdaS88S1300000_19 = new ALambdaS88S1300000_19(dialogType, baseAccountFlowFragment, c806950VeM, str4, 2);
                c806930VeK.LIZJ = strLIZJ;
                c806930VeK.LIZLLL = R.style.__res_0x7f1201b3;
                c806930VeK.LJ = aLambdaS88S1300000_19;
            } else {
                c806930VeK.LIZ = c806950VeM.LJ();
                c806930VeK.LIZIZ = c806950VeM.LIZ();
                C806930VeK.LIZ(c806930VeK, c806950VeM.LIZLLL(), new ALambdaS40S1400000_19(interfaceC806980VeP, dialogType, baseAccountFlowFragment, c806950VeM, str4, 0));
                String strLIZIZ = c806950VeM.LIZIZ();
                ALambdaS40S1400000_19 aLambdaS40S1400000_19 = new ALambdaS40S1400000_19(interfaceC806980VeP, dialogType, baseAccountFlowFragment, c806950VeM, str4, 1);
                c806930VeK.LJFF = strLIZIZ;
                c806930VeK.LJI = null;
                c806930VeK.LJII = aLambdaS40S1400000_19;
            }
            if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                c806930VeK.LJIILIIL = false;
                c806930VeK.LJIILL = 17;
            }
            DuxDialogUtils.LIZIZ(context, c806930VeK, "third_party_block_dialog");
            int i2 = iArr[dialogType.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        str2 = "weixinlogin_fail_window_show";
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    str2 = "weixinlogin_block_window_show";
                }
            } else {
                str2 = "QQlogin_block_window_show";
            }
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("params_for_special", "uc_login");
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.ThirdPartyUtil", "com.ss.android.ugc.aweme.account.utils.ThirdPartyUtil", "mobDialogShow", "(Lcom/ss/android/ugc/aweme/account/experiment/ThirdPartyLoginMessageSetting$DialogType;)V", "0");
            String strLJ = c806950VeM.LJ();
            if (strLJ == null) {
                strLJ = "";
            }
            C798140VCn c798140VCn = new C798140VCn("window", "submit", strLJ);
            int i3 = iArr[dialogType.ordinal()];
            if (i3 == 1) {
                str3 = "qq";
            } else if (i3 == 2 || i3 == 3) {
                str3 = "weixin";
            }
            AccountMobHelper.LJIILLIIL(baseAccountFlowFragment, c798140VCn, false, str3);
        }
    }
}
