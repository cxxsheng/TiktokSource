package com.bytedance.android.ug.expore.cleartips;

import X.AbstractC19823812aX;
import X.C0LNW;
import X.C1120410f9Y;
import X.C112J;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ug.expore.mob.UninstallPreventMobUtil;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.example.ug.explore.api.keva.UninstallPreventSaveKeva;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Calendar;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CacheClearTipsView extends AbstractC19823812aX<DialogFragment> {
    public static final CacheClearTipsView b = new CacheClearTipsView();

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @TriggerDescription(description = "抖音占存储空间超过一定阈值时")
    public static final class CacheClearTipsTrigger implements Trigger {
        public static final CacheClearTipsTrigger LIZ = new CacheClearTipsTrigger();

        @Override // com.bytedance.ies.popviewmanager.Trigger
        public final String[] getBlacklistTags() {
            return new String[0];
        }

        @Override // com.bytedance.ies.popviewmanager.Trigger
        public final String getTag() {
            return C0LNW.LIZ(this);
        }
    }

    public final void LJFF() {
        int i = Calendar.getInstance().get(6);
        if (i != UninstallPreventSaveKeva.LIZ().getInt("storage_dialog_last_showed_day_v2", 0)) {
            UninstallPreventSaveKeva.LIZ().storeInt("storage_dialog_last_showed_day_v2", i);
            UninstallPreventSaveKeva.LIZ().storeInt("storage_dialog_show_times_today_v2", 1);
        } else {
            UninstallPreventSaveKeva.LIZ().storeInt("storage_dialog_show_times_today_v2", UninstallPreventSaveKeva.LIZ().getInt("storage_dialog_show_times_today_v2", 0) + 1);
        }
        UninstallPreventSaveKeva.LIZ().storeInt("storage_dialog_show_times_v2", UninstallPreventSaveKeva.LIZ().getInt("storage_dialog_show_times_v2", 0) + 1);
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ != null && (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) != null) {
            int i = C1120410f9Y.LIZ;
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                BottomUninstallPreventDialog bottomUninstallPreventDialog = new BottomUninstallPreventDialog();
                bottomUninstallPreventDialog.show(supportFragmentManager, "");
                bottomUninstallPreventDialog.setDialogShowCallback(AFLambdaS340S0000000_42.get$arr$(28));
                UninstallPreventMobUtil.LIZIZ("popup");
                return bottomUninstallPreventDialog;
            }
            TopUninstallPreventDialog topUninstallPreventDialog = new TopUninstallPreventDialog();
            topUninstallPreventDialog.show(supportFragmentManager, "");
            topUninstallPreventDialog.setDialogShowCallback(AFLambdaS340S0000000_42.get$arr$(27));
            UninstallPreventMobUtil.LIZIZ("message");
            return topUninstallPreventDialog;
        }
        CrashlyticsWrapper.log(4, "CacheClearTipsView", "the fragmentManager of current activity is null");
        return null;
    }
}
