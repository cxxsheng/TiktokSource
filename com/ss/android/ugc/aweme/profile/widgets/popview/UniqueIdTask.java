package com.ss.android.ugc.aweme.profile.widgets.popview;

import X.AbstractC19824012aZ;
import X.C10WB;
import X.C1115700f1x;
import X.C112J;
import X.C1323900kRl;
import X.C19400110oO;
import X.C19400310oQ;
import X.C19400710oU;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillNicknameDialogFragment;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileState;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes33.dex */
public final class UniqueIdTask extends AbstractC19824012aZ<DialogFragment> {
    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        ProfileViewModel profileViewModelLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ != null && (profileViewModelLIZ = myProfileGuideWidgetLIZJ.LIZ()) != null) {
            profileViewModelLIZ.Yk1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.profile.widgets.popview.UniqueIdTask.runAsyncTask.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ProfileState) obj).isPostGuideShow();
                }
            }, new ALambdaS922S0100000_38(this, 798));
        }
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(700)) {
            return true;
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "personal_homepage");
        boolean zLIZIZ = C19400110oO.LIZIZ(bundle);
        if (C10WB.LIZ() && zLIZIZ) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        FragmentManager supportFragmentManager;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = context.LIZ;
        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        } else {
            supportFragmentManager = null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("show_type", "show_type_default");
        bundle.putString("enter_from", "personal_homepage");
        bundle.putString("enter_method", "enter_homepage_guide");
        if (supportFragmentManager != null && (C19400110oO.LIZ() || C19400110oO.LIZIZ(bundle))) {
            User curUser = AccountProxyService.userService().getCurUser();
            String str = "";
            if (curUser.nicknameUpdateReminder() && C19400110oO.LIZ()) {
                bundle.putBoolean("complete_avatar", curUser.avatarUpdateReminder());
                C19400110oO.LJ();
                String string = bundle.getString("enter_from");
                if (string == null) {
                    string = "";
                }
                String string2 = bundle.getString("enter_method");
                if (string2 != null) {
                    str = string2;
                }
                C1323900kRl.LIZIZ("nickname", "show", string, str, null);
                ProfileGuideFillNicknameDialogFragment.Companion.getClass();
                return C19400310oQ.LIZ(supportFragmentManager, bundle);
            }
            if (C19400110oO.LIZIZ(bundle)) {
                String string3 = bundle.getString("enter_from");
                if (string3 == null) {
                    string3 = "";
                }
                String string4 = bundle.getString("enter_method");
                if (string4 != null) {
                    str = string4;
                }
                C1323900kRl.LIZIZ("id", "show", string3, str, null);
                ProfileGuideFillUniqueIdDialogFragment.Companion.getClass();
                return C19400710oU.LIZ(supportFragmentManager, bundle);
            }
        }
        return null;
    }
}
