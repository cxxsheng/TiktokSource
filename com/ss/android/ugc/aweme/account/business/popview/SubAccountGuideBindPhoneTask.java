package com.ss.android.ugc.aweme.account.business.popview;

import X.AbstractC1022380cbR;
import X.C0X1W;
import X.C112J;
import X.C549160LYx;
import X.C856600XcF;
import Y.ADListenerS707S0100000_19;
import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.popview.SubAccountBackupDialogSettings;
import com.ss.android.ugc.aweme.account.business.popview.SubAccountConfigData;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.DuxDialogUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.DateUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS432S0000000_19;
import kotlin.jvm.internal.ALambdaS595S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SubAccountGuideBindPhoneTask extends AbstractC1022380cbR {
    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C549160LYx.LIZ(this, true);
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        String bindContent;
        int bindFrequency;
        int bindMaxLimits;
        Intrinsics.checkNotNullParameter(context, "context");
        User curUser = AccountProxyService.userService().getCurUser();
        SubAccountConfigData subAccountConfigDataLIZ = SubAccountBackupDialogSettings.LIZ();
        if (subAccountConfigDataLIZ == null || !subAccountConfigDataLIZ.getBindPhoneEnable()) {
            return false;
        }
        SubAccountConfigData subAccountConfigDataLIZ2 = SubAccountBackupDialogSettings.LIZ();
        if (subAccountConfigDataLIZ2 != null) {
            bindContent = subAccountConfigDataLIZ2.getBindContent();
        } else {
            bindContent = null;
        }
        if (TextUtils.isEmpty(bindContent) || !AccountProxyService.userService().isAccountAssistRegister(curUser.getUid()) || !TextUtils.isEmpty(curUser.getBindPhone())) {
            return false;
        }
        Lazy lazy = SubAccountBackupDialogKeva.LIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Keva kevaLIZ = SubAccountBackupDialogKeva.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_last_guide_bind_phone_day");
        sb.append(curUserId);
        int iLIZIZ = DateUtils.LIZIZ(System.currentTimeMillis()) - kevaLIZ.getInt(StringBuilderCache.release(sb), 0);
        SubAccountConfigData subAccountConfigDataLIZ3 = SubAccountBackupDialogSettings.LIZ();
        if (subAccountConfigDataLIZ3 != null) {
            bindFrequency = subAccountConfigDataLIZ3.getBindFrequency();
        } else {
            bindFrequency = UserPublishActiveness.INVALID_VALUE;
        }
        if (iLIZIZ < bindFrequency) {
            return false;
        }
        String curUserId2 = AccountProxyService.userService().getCurUserId();
        Keva kevaLIZ2 = SubAccountBackupDialogKeva.LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_bind_phone_show_times");
        sb2.append(curUserId2);
        int i = kevaLIZ2.getInt(StringBuilderCache.release(sb2), 0);
        SubAccountConfigData subAccountConfigDataLIZ4 = SubAccountBackupDialogSettings.LIZ();
        if (subAccountConfigDataLIZ4 != null) {
            bindMaxLimits = subAccountConfigDataLIZ4.getBindMaxLimits();
        } else {
            bindMaxLimits = 0;
        }
        if (i >= bindMaxLimits) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        String bindTitle;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context.LIZ);
        SubAccountConfigData subAccountConfigDataLIZ = SubAccountBackupDialogSettings.LIZ();
        if (subAccountConfigDataLIZ == null || (bindTitle = subAccountConfigDataLIZ.getBindTitle()) == null) {
            bindTitle = "";
        }
        duxAlertDialogBuilder.title(bindTitle);
        duxAlertDialogBuilder.body(new StyleController() { // from class: X.0VV2
            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToDialog(DuxAlertDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToParent(Context context2, FrameLayout parent) {
                String bindContent;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                SubAccountConfigData subAccountConfigDataLIZ2 = SubAccountBackupDialogSettings.LIZ();
                if (subAccountConfigDataLIZ2 == null || (bindContent = subAccountConfigDataLIZ2.getBindContent()) == null) {
                    bindContent = "";
                }
                DuxDialogUtils.LIZ(context2, bindContent, parent);
            }
        });
        String string = context.LIZ.getString(R.string.__res_0x7f110199);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duxAlertDialogBuilder.negativeButton(string, AFLambdaS432S0000000_19.get$arr$(8));
        String string2 = context.LIZ.getString(R.string.__res_0x7f110dd2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        duxAlertDialogBuilder.positiveButton(string2, new ALambdaS595S0200000_19(context, this, 9));
        duxAlertDialogBuilder.cancelable(true);
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(duxAlertDialogBuild, new ADListenerS707S0100000_19(wrapper, 8));
        C0X1W.LIZJ(duxAlertDialogBuild);
        AccountMobHelper.LJIIJJI("bind_normal_mobile");
        wrapper.LJ();
        Lazy lazy = SubAccountBackupDialogKeva.LIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Keva kevaLIZ = SubAccountBackupDialogKeva.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_last_guide_bind_phone_day");
        sb.append(curUserId);
        kevaLIZ.storeInt(StringBuilderCache.release(sb), DateUtils.LIZIZ(System.currentTimeMillis()));
        Keva kevaLIZ2 = SubAccountBackupDialogKeva.LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_bind_phone_show_times");
        sb2.append(curUserId);
        kevaLIZ2.storeInt(StringBuilderCache.release(sb2), SubAccountBackupDialogKeva.LIZ().getInt("key_bind_phone_show_times", 0) + 1);
    }
}
