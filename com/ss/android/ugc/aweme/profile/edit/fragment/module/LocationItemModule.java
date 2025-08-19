package com.ss.android.ugc.aweme.profile.edit.fragment.module;

import X.C0XNL;
import X.C107W;
import X.C1175004bx;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditLocationFragmentV2;
import com.ss.android.ugc.aweme.profile.util.ProfileDynamicTextHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes33.dex */
public final class LocationItemModule extends C107W {
    @Override // X.C107W
    public final boolean LJIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return true;
    }

    @Override // X.C107W
    public final void LJIIIIZZ() {
        LIZLLL().g.observe(LIZIZ().getViewLifecycleOwner(), new C1175004bx(new ALambdaS922S0100000_38(this, 675)));
    }

    @Override // X.C107W, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIJJI(this, view);
        } else {
            OperateMonitor.onClick(view, LocationItemModule.class.getName());
            LJIIJJI(this, view);
        }
    }

    @Override // X.C107W
    public final void LJI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LIZJ().setLeftText(LJ(R.string.__res_0x7f116f6e));
        LIZJ().setHintText(ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.EDIT_LOCATION));
        LJIIL(user);
        LJII("edit_profile_location_show");
    }

    public final void LJIIL(User user) {
        if (user.isHideCity()) {
            LIZJ().setRightText(LJ(R.string.__res_0x7f11258e));
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(user.getCountry())) {
            sb.append(user.getCountry());
        }
        if (!TextUtils.isEmpty(user.getProvince())) {
            sb.append(" · ");
            sb.append(user.getProvince());
            if (!TextUtils.isEmpty(user.getCityName()) && !StringsKt__StringsJVMKt.equals(user.getProvince(), user.getCityName(), true)) {
                sb.append(" · ");
                sb.append(user.getCityName());
            }
        } else if (!TextUtils.isEmpty(user.getCityName())) {
            sb.append(" · ");
            sb.append(user.getCityName());
        }
        if (!TextUtils.isEmpty(user.getDistrict())) {
            sb.append(" · ");
            sb.append(user.getDistrict());
        }
        if (!TextUtils.isEmpty(sb)) {
            LIZJ().setRightText(sb.toString());
        } else {
            LIZJ().setRightText("");
        }
    }

    public static void LJIIJJI(LocationItemModule locationItemModule, View view) {
        String simpleName;
        locationItemModule.getClass();
        ProfileEditLocationFragmentV2.Companion.getClass();
        ProfileEditLocationFragmentV2 profileEditLocationFragmentV2 = new ProfileEditLocationFragmentV2();
        profileEditLocationFragmentV2.setArguments(new Bundle());
        profileEditLocationFragmentV2.setOnLocationSelectedListener(new ALambdaS869S0100000_38(locationItemModule, 541));
        profileEditLocationFragmentV2.setUserVisibleHint(true);
        FragmentTransaction fragmentTransactionBeginTransaction = locationItemModule.LIZIZ().getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.profile_slide_in_horizontal, R.anim.profile_slide_out_horizontal, R.anim.profile_slide_out_horizontal, R.anim.profile_slide_in_horizontal);
        fragmentTransactionBeginTransaction.add(profileEditLocationFragmentV2, "ProfileEditLocation");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "edit_profile_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_district", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.edit.fragment.module.LocationItemModule", "com.ss.android.ugc.aweme.profile.edit.fragment.module.LocationItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_LocationItemModule__onClick$___twin___", "(Landroid/view/View;)V", "0");
        locationItemModule.LJII("edit_profile_location_click");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(locationItemModule.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.LocationItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_LocationItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
