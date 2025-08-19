package com.ss.android.ugc.aweme.profile.edit.fragment.module;

import X.C0XNL;
import X.C107W;
import X.C192374107t;
import X.C864903Jk;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.SchoolViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.ProfileSetSchoolFragment;
import com.ss.android.ugc.aweme.profile.util.ProfileDynamicTextHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SchoolItemModule extends C107W {
    public SchoolViewModel f;

    @Override // X.C107W
    public final boolean LJIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return true;
    }

    @Override // X.C107W
    public final void LJIIIIZZ() {
        SchoolViewModel schoolViewModel;
        MutableLiveData mutableLiveDataBl1;
        FragmentActivity activity = LIZIZ().getActivity();
        if (activity != null) {
            schoolViewModel = (SchoolViewModel) ViewModelProviders.of(activity).get(SchoolViewModel.class);
        } else {
            schoolViewModel = null;
        }
        this.f = schoolViewModel;
        if (schoolViewModel != null && (mutableLiveDataBl1 = schoolViewModel.bl1()) != null) {
            mutableLiveDataBl1.observe(LIZIZ(), new C864903Jk(new ALambdaS922S0100000_38(this, 678)));
        }
    }

    @Override // X.C107W, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIJJI(this, view);
        } else {
            OperateMonitor.onClick(view, SchoolItemModule.class.getName());
            LJIIJJI(this, view);
        }
    }

    @Override // X.C107W
    public final void LJI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        ViewGroup viewGroup = null;
        if (LIZLLL().e) {
            onClick(null);
        }
        SchoolViewModel schoolViewModel = this.f;
        if (schoolViewModel != null) {
            String str = user.schoolName;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            schoolViewModel.gl1(str);
            String collegeName = user.getCollegeName();
            if (collegeName == null) {
                collegeName = "";
            }
            schoolViewModel.dl1(collegeName);
            String enrollYear = user.getEnrollYear();
            if (enrollYear != null) {
                str2 = enrollYear;
            }
            schoolViewModel.fl1(str2);
            schoolViewModel.el1(user.getEducation());
            schoolViewModel.hl1(user.getSchoolInfoShowRange());
        }
        if (!C192374107t.LIZJ(AccountProxyService.userService().getCurUser())) {
            SpannableString spannableString = new SpannableString(LJ(R.string.__res_0x7f1101a3));
            ViewGroup viewGroup2 = this.d;
            if (viewGroup2 != null) {
                viewGroup = viewGroup2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("viewGroup");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewGroup.getContext(), R.color.__res_0x7f060198)), spannableString.length(), spannableString.length(), 17);
            LIZJ().setLeftText(spannableString);
        } else {
            LIZJ().setLeftText(LJ(R.string.__res_0x7f1101a3));
        }
        LIZJ().setHintText(ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.EDIT_SCHOOL));
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(user.schoolName)) {
            sb.append(user.schoolName);
            if (!TextUtils.isEmpty(user.getCollegeName())) {
                sb.append(user.getCollegeName());
            }
        }
        String string = sb.toString();
        if (!TextUtils.isEmpty(string)) {
            LIZJ().setRightText(string);
        }
        LJII("edit_profile_school_show");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIJJI(SchoolItemModule schoolItemModule, View view) {
        String str;
        String str2;
        String str3;
        int iIntValue;
        int iIntValue2;
        FragmentManager supportFragmentManager;
        MutableLiveData<Integer> mutableLiveDataCl1;
        Integer value;
        MutableLiveData<Integer> mutableLiveDataZk1;
        Integer value2;
        MutableLiveData mutableLiveDataAl1;
        MutableLiveData mutableLiveDataYk1;
        MutableLiveData mutableLiveDataBl1;
        schoolItemModule.LJII("edit_profile_school_click");
        boolean z = schoolItemModule.LIZLLL().e;
        String str4 = schoolItemModule.LIZLLL().d;
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "banner");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_school", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.edit.fragment.module.SchoolItemModule", "com.ss.android.ugc.aweme.profile.edit.fragment.module.SchoolItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_SchoolItemModule__onClick$___twin___", "(Landroid/view/View;)V", "0");
        } else {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "edit_profile_page");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_school", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.edit.fragment.module.SchoolItemModule", "com.ss.android.ugc.aweme.profile.edit.fragment.module.SchoolItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_SchoolItemModule__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        SchoolViewModel schoolViewModel = schoolItemModule.f;
        String simpleName = null;
        if (schoolViewModel != null && (mutableLiveDataBl1 = schoolViewModel.bl1()) != null) {
            str = (String) mutableLiveDataBl1.getValue();
        } else {
            str = null;
        }
        SchoolViewModel schoolViewModel2 = schoolItemModule.f;
        if (schoolViewModel2 != null && (mutableLiveDataYk1 = schoolViewModel2.Yk1()) != null) {
            str2 = (String) mutableLiveDataYk1.getValue();
        } else {
            str2 = null;
        }
        SchoolViewModel schoolViewModel3 = schoolItemModule.f;
        if (schoolViewModel3 != null && (mutableLiveDataAl1 = schoolViewModel3.al1()) != null) {
            str3 = (String) mutableLiveDataAl1.getValue();
        } else {
            str3 = null;
        }
        SchoolViewModel schoolViewModel4 = schoolItemModule.f;
        if (schoolViewModel4 != null && (mutableLiveDataZk1 = schoolViewModel4.Zk1()) != null && (value2 = mutableLiveDataZk1.getValue()) != null) {
            iIntValue = value2.intValue();
        } else {
            iIntValue = 0;
        }
        SchoolViewModel schoolViewModel5 = schoolItemModule.f;
        if (schoolViewModel5 != null && (mutableLiveDataCl1 = schoolViewModel5.cl1()) != null && (value = mutableLiveDataCl1.getValue()) != null) {
            iIntValue2 = value.intValue();
        } else {
            iIntValue2 = 1;
        }
        ProfileSetSchoolFragment profileSetSchoolFragmentNewInstance = ProfileSetSchoolFragment.newInstance(str, str2, str3, iIntValue, iIntValue2, z, str4);
        profileSetSchoolFragmentNewInstance.setUserVisibleHint(true);
        FragmentActivity activity = schoolItemModule.LIZIZ().getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            profileSetSchoolFragmentNewInstance.show(supportFragmentManager, "SetSchoolDialog");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(schoolItemModule.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.SchoolItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_SchoolItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
