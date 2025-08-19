package com.ss.android.ugc.aweme.profile.edit.fragment.module;

import X.AnonymousClass1082;
import X.C0XNL;
import X.C107W;
import X.C871503Ly;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.edit.EditGenderHelper;
import com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditFragmentV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.ProfileDynamicTextHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class GenderItemModule extends C107W {
    public String[] f;

    @Override // X.C107W
    public final boolean LJIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return true;
    }

    @Override // X.C107W
    public final void LJIIIIZZ() {
        LIZLLL().g.observe(LIZIZ().getViewLifecycleOwner(), new C871503Ly(new ALambdaS922S0100000_38(this, 670)));
    }

    @Override // X.C107W, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIL(this, view);
        } else {
            OperateMonitor.onClick(view, GenderItemModule.class.getName());
            LJIIL(this, view);
        }
    }

    @Override // X.C107W
    public final void LJI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LIZJ().setLeftText(LJ(R.string.__res_0x7f11019e));
        LIZJ().setHintText(ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.EDIT_GENDER));
        String strLJIIJJI = LJIIJJI(user);
        if (!StringsKt__StringsKt.isBlank(strLJIIJJI)) {
            LIZJ().setRightText(strLJIIJJI);
        }
        LJII("edit_profile_gender_show");
    }

    public final String LJIIJJI(User user) {
        if (user.getShowGenderStrategy() == 1) {
            return LJ(R.string.__res_0x7f1160e2);
        }
        if (user.getGender() == 1) {
            return LJ(R.string.__res_0x7f11566b);
        }
        if (user.getGender() == 2) {
            return LJ(R.string.__res_0x7f113068);
        }
        return "";
    }

    public static void LJIIL(GenderItemModule genderItemModule, View view) {
        genderItemModule.LJII("edit_profile_gender_click");
        FragmentManager childFragmentManager = genderItemModule.LIZIZ().getChildFragmentManager();
        String[] strArr = genderItemModule.f;
        String simpleName = null;
        if (strArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("choseAvatar");
            strArr = null;
        }
        EditGenderHelper.LIZ(childFragmentManager, strArr, new ALambdaS922S0100000_38(genderItemModule, 671));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "edit_profile_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_gender", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.edit.fragment.module.GenderItemModule", "com.ss.android.ugc.aweme.profile.edit.fragment.module.GenderItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_GenderItemModule__onClick$___twin___", "(Landroid/view/View;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(genderItemModule.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.GenderItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_GenderItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C107W
    public final void LJFF(ProfileEditFragmentV2 fragment, ViewGroup viewGroup, AnonymousClass1082 committer) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(committer, "committer");
        super.LJFF(fragment, viewGroup, committer);
        this.f = new String[]{LJ(R.string.__res_0x7f11566b), LJ(R.string.__res_0x7f113068), LJ(R.string.__res_0x7f1160e2)};
    }
}
