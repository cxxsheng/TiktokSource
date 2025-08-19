package com.ss.android.ugc.aweme.account.ui.dialog;

import X.C675920QWl;
import X.C806930VeK;
import X.C806940VeL;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.utils.DuxDialogUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.main.service.IAppUpdateService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS293S0300000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ForceUpdateDialog {
    public DuxBasicPanel LIZJ;
    public C675920QWl LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(331));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 383));
    public UpdateStatus LJ = UpdateStatus.UPDATE_SHOW;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UpdateStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UpdateStatus[] $VALUES;
        public static final UpdateStatus UPDATED;
        public static final UpdateStatus UPDATE_SHOW;
        public static final UpdateStatus UPDATING;
        public final String value;

        public static EnumEntries<UpdateStatus> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static UpdateStatus[] values() {
            return (UpdateStatus[]) $VALUES.clone();
        }

        static {
            UpdateStatus updateStatus = new UpdateStatus("UPDATE_SHOW", 0, "update_show");
            UPDATE_SHOW = updateStatus;
            UpdateStatus updateStatus2 = new UpdateStatus("UPDATING", 1, "updating");
            UPDATING = updateStatus2;
            UpdateStatus updateStatus3 = new UpdateStatus("UPDATED", 2, "updated");
            UPDATED = updateStatus3;
            UpdateStatus[] updateStatusArr = {updateStatus, updateStatus2, updateStatus3};
            $VALUES = updateStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(updateStatusArr);
        }

        public static UpdateStatus valueOf(String str) {
            return (UpdateStatus) Enum.valueOf(UpdateStatus.class, str);
        }

        public UpdateStatus(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public final IAppUpdateService LIZ() {
        return (IAppUpdateService) this.LIZ.getValue();
    }

    public final void LIZJ(BaseAccountFlowFragment fragment, String errorMsg) {
        String str;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        LIZ().addUpdateListener((C806940VeL) this.LIZIZ.getValue());
        Context context = fragment.getContext();
        if (context != null) {
            C806930VeK c806930VeK = new C806930VeK(null);
            c806930VeK.LIZ = "应用版本过低";
            c806930VeK.LIZIZ = errorMsg;
            if (LIZ().isUpdating()) {
                str = "正在升级";
            } else {
                str = "立即升级";
            }
            C806930VeK.LIZ(c806930VeK, str, new ALambdaS293S0300000_19(this, context, fragment, 7));
            c806930VeK.LJIIIZ = new ALambdaS544S0200000_19(this, fragment, 46);
            int i = 0;
            c806930VeK.LJIILJJIL = false;
            c806930VeK.LJIILIIL = true;
            c806930VeK.LJIIL = new ALambdaS544S0200000_19(this, fragment, 47);
            Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
            ALambdaS544S0200000_19 aLambdaS544S0200000_19 = new ALambdaS544S0200000_19(this, fragment, 48);
            c806930VeK.LJFF = "暂不升级";
            c806930VeK.LJI = numValueOf;
            c806930VeK.LJII = aLambdaS544S0200000_19;
            c806930VeK.LJIIJ = new ALambdaS850S0100000_19(this, 382);
            c806930VeK.LJIILLIIL = new ALambdaS903S0100000_19(this, 393);
            this.LIZJ = DuxDialogUtils.LIZIZ(context, c806930VeK, "force_update_dialog");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", fragment.getEnterFrom());
            eventMapBuilderNewBuilder.appendParam("enter_method", fragment.getEnterMethod());
            eventMapBuilderNewBuilder.appendParam("login_method", fragment.getSuggestMethod());
            Bundle arguments = fragment.getArguments();
            if (arguments != null && arguments.getBoolean("is_login_guide")) {
                i = 1;
            }
            eventMapBuilderNewBuilder.appendParam("is_login_guide", i);
            eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_login_force_update_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.ui.dialog.ForceUpdateDialog", "com.ss.android.ugc.aweme.account.ui.dialog.ForceUpdateDialog", "mobDialogShow", "(Lcom/ss/android/ugc/aweme/account/business/common/BaseAccountFlowFragment;)V", "0");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment r8, java.lang.String r9, java.lang.String r10) {
        /*
            java.lang.String r4 = "uc_login_force_update_popup_click"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = r8.getEnterFrom()
            java.lang.String r0 = "enter_from"
            r3.appendParam(r0, r1)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = r8.getEnterMethod()
            r3.appendParam(r1, r0)
            java.lang.String r1 = "login_method"
            java.lang.String r0 = r8.getSuggestMethod()
            r3.appendParam(r1, r0)
            android.os.Bundle r0 = r8.getArguments()
            java.lang.String r2 = "is_login_guide"
            if (r0 == 0) goto L56
            boolean r1 = r0.getBoolean(r2)
            r0 = 1
            if (r1 != r0) goto L56
        L30:
            r3.appendParam(r2, r0)
            java.lang.String r1 = "params_for_special"
            java.lang.String r0 = "uc_login"
            r3.appendParam(r1, r0)
            java.lang.String r0 = "click_type"
            r3.appendParam(r0, r9)
            java.lang.String r0 = "update_status"
            r3.appendParam(r0, r10)
            java.util.Map r5 = r3.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.account.ui.dialog.ForceUpdateDialog"
            java.lang.String r7 = "com.ss.android.ugc.aweme.account.ui.dialog.ForceUpdateDialog"
            java.lang.String r8 = "mobDialogClick"
            java.lang.String r9 = "(Lcom/ss/android/ugc/aweme/account/business/common/BaseAccountFlowFragment;Ljava/lang/String;Ljava/lang/String;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            return
        L56:
            r0 = 0
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.ui.dialog.ForceUpdateDialog.LIZIZ(com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, java.lang.String, java.lang.String):void");
    }
}
