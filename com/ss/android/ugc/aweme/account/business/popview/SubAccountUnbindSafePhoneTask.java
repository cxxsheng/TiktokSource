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
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SubAccountUnbindSafePhoneTask extends AbstractC1022380cbR {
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
        String unbindBeforeContent;
        int unbindFrequency;
        int unbindMaxLimits;
        Intrinsics.checkNotNullParameter(context, "context");
        User curUser = AccountProxyService.userService().getCurUser();
        SubAccountConfigData subAccountConfigDataLIZ = SubAccountBackupDialogSettings.LIZ();
        if (subAccountConfigDataLIZ == null || !subAccountConfigDataLIZ.getUnbindSafePhoneEnable()) {
            return false;
        }
        SubAccountConfigData subAccountConfigDataLIZ2 = SubAccountBackupDialogSettings.LIZ();
        String unbindAfterContent = null;
        if (subAccountConfigDataLIZ2 != null) {
            unbindBeforeContent = subAccountConfigDataLIZ2.getUnbindBeforeContent();
        } else {
            unbindBeforeContent = null;
        }
        if (TextUtils.isEmpty(unbindBeforeContent)) {
            SubAccountConfigData subAccountConfigDataLIZ3 = SubAccountBackupDialogSettings.LIZ();
            if (subAccountConfigDataLIZ3 != null) {
                unbindAfterContent = subAccountConfigDataLIZ3.getUnbindAfterContent();
            }
            if (TextUtils.isEmpty(unbindAfterContent)) {
                return false;
            }
        }
        if (!AccountProxyService.userService().isAccountAssistRegister(curUser.getUid()) || TextUtils.isEmpty(curUser.getBindPhone()) || TextUtils.isEmpty(AccountProxyService.userService().getSafeMobileInfo())) {
            return false;
        }
        Lazy lazy = SubAccountBackupDialogKeva.LIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Keva kevaLIZ = SubAccountBackupDialogKeva.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_last_unbind_safe_phone_day");
        sb.append(curUserId);
        int iLIZIZ = DateUtils.LIZIZ(System.currentTimeMillis()) - kevaLIZ.getInt(StringBuilderCache.release(sb), 0);
        SubAccountConfigData subAccountConfigDataLIZ4 = SubAccountBackupDialogSettings.LIZ();
        if (subAccountConfigDataLIZ4 != null) {
            unbindFrequency = subAccountConfigDataLIZ4.getUnbindFrequency();
        } else {
            unbindFrequency = UserPublishActiveness.INVALID_VALUE;
        }
        if (iLIZIZ < unbindFrequency) {
            return false;
        }
        String curUserId2 = AccountProxyService.userService().getCurUserId();
        Keva kevaLIZ2 = SubAccountBackupDialogKeva.LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_unbind_safe_phone_show_times");
        sb2.append(curUserId2);
        int i = kevaLIZ2.getInt(StringBuilderCache.release(sb2), 0);
        SubAccountConfigData subAccountConfigDataLIZ5 = SubAccountBackupDialogSettings.LIZ();
        if (subAccountConfigDataLIZ5 != null) {
            unbindMaxLimits = subAccountConfigDataLIZ5.getUnbindMaxLimits();
        } else {
            unbindMaxLimits = 0;
        }
        if (i >= unbindMaxLimits) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        String unbindTitle;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context.LIZ);
        SubAccountConfigData subAccountConfigDataLIZ = SubAccountBackupDialogSettings.LIZ();
        if (subAccountConfigDataLIZ == null || (unbindTitle = subAccountConfigDataLIZ.getUnbindTitle()) == null) {
            unbindTitle = "";
        }
        duxAlertDialogBuilder.title(unbindTitle);
        duxAlertDialogBuilder.body(new StyleController() { // from class: X.0VV1
            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToDialog(DuxAlertDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToParent(Context context2, FrameLayout parent) {
                String unbindBeforeContent;
                String unbindAfterContent;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                StringBuilder sb = StringBuilderCache.get();
                SubAccountConfigData subAccountConfigDataLIZ2 = SubAccountBackupDialogSettings.LIZ();
                String str = "";
                if (subAccountConfigDataLIZ2 == null || (unbindBeforeContent = subAccountConfigDataLIZ2.getUnbindBeforeContent()) == null) {
                    unbindBeforeContent = "";
                }
                sb.append(unbindBeforeContent);
                sb.append(AccountProxyService.userService().getSafeMobileInfo());
                SubAccountConfigData subAccountConfigDataLIZ3 = SubAccountBackupDialogSettings.LIZ();
                if (subAccountConfigDataLIZ3 != null && (unbindAfterContent = subAccountConfigDataLIZ3.getUnbindAfterContent()) != null) {
                    str = unbindAfterContent;
                }
                sb.append(str);
                DuxDialogUtils.LIZ(context2, StringBuilderCache.release(sb), parent);
            }
        });
        String string = context.LIZ.getString(R.string.__res_0x7f110199);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duxAlertDialogBuilder.negativeButton(string, AFLambdaS432S0000000_19.get$arr$(10));
        String string2 = context.LIZ.getString(R.string.__res_0x7f110900);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        duxAlertDialogBuilder.positiveButton(string2, new ALambdaS956S0100000_19(context, 19));
        duxAlertDialogBuilder.cancelable(true);
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(duxAlertDialogBuild, new ADListenerS707S0100000_19(wrapper, 9));
        C0X1W.LIZJ(duxAlertDialogBuild);
        AccountMobHelper.LJIIJJI("delete_second_mobile");
        wrapper.LJ();
        Lazy lazy = SubAccountBackupDialogKeva.LIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Keva kevaLIZ = SubAccountBackupDialogKeva.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_last_unbind_safe_phone_day");
        sb.append(curUserId);
        kevaLIZ.storeInt(StringBuilderCache.release(sb), DateUtils.LIZIZ(System.currentTimeMillis()));
        Keva kevaLIZ2 = SubAccountBackupDialogKeva.LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_unbind_safe_phone_show_times");
        sb2.append(curUserId);
        kevaLIZ2.storeInt(StringBuilderCache.release(sb2), SubAccountBackupDialogKeva.LIZ().getInt("key_unbind_safe_phone_show_times", 0) + 1);
    }
}
