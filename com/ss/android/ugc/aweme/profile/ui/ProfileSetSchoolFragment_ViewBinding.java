package com.ss.android.ugc.aweme.profile.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes33.dex */
public class ProfileSetSchoolFragment_ViewBinding implements Unbinder {
    public ProfileSetSchoolFragment LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;
    public View LJFF;
    public View LJI;
    public View LJII;

    @Override // butterknife.Unbinder
    public final void unbind() {
        ProfileSetSchoolFragment profileSetSchoolFragment = this.LIZ;
        if (profileSetSchoolFragment != null) {
            this.LIZ = null;
            profileSetSchoolFragment.mDmtStatusView = null;
            profileSetSchoolFragment.textTitleBar = null;
            profileSetSchoolFragment.saveButton = null;
            profileSetSchoolFragment.clearButton = null;
            profileSetSchoolFragment.newButtonLayout = null;
            profileSetSchoolFragment.mCollegeText = null;
            profileSetSchoolFragment.mSchoolText = null;
            profileSetSchoolFragment.mEnrollYearText = null;
            profileSetSchoolFragment.mDegreeText = null;
            profileSetSchoolFragment.mShowRangeText = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, null);
            this.LIZJ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, null);
            this.LIZLLL = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJ, null);
            this.LJ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJFF, null);
            this.LJFF = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJI, null);
            this.LJI = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJII, null);
            this.LJII = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public ProfileSetSchoolFragment_ViewBinding(final ProfileSetSchoolFragment profileSetSchoolFragment, View view) {
        this.LIZ = profileSetSchoolFragment;
        profileSetSchoolFragment.mDmtStatusView = (DmtStatusView) Utils.findRequiredViewAsType(view, R.id.uje, "field 'mDmtStatusView'", DmtStatusView.class);
        profileSetSchoolFragment.textTitleBar = (TextTitleBar) Utils.findRequiredViewAsType(view, R.id.title_bar, "field 'textTitleBar'", TextTitleBar.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.wsk, "field 'saveButton' and method 'saveSchoolInfo'");
        profileSetSchoolFragment.saveButton = (DuxButton) Utils.castView(viewFindRequiredView, R.id.wsk, "field 'saveButton'", DuxButton.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.10oE
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                profileSetSchoolFragment.saveSchoolInfo(view2);
            }
        });
        View viewFindRequiredView2 = Utils.findRequiredView(view, R.id.du8, "field 'clearButton' and method 'clearSchoolInfo'");
        profileSetSchoolFragment.clearButton = (DuxButton) Utils.castView(viewFindRequiredView2, R.id.du8, "field 'clearButton'", DuxButton.class);
        this.LIZJ = viewFindRequiredView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView2, new DebouncingOnClickListener() { // from class: X.10oF
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                profileSetSchoolFragment.clearSchoolInfo(view2);
            }
        });
        profileSetSchoolFragment.newButtonLayout = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.r4x, "field 'newButtonLayout'", LinearLayout.class);
        View viewFindRequiredView3 = Utils.findRequiredView(view, R.id.d74, "field 'mCollegeText' and method 'selectCollege'");
        profileSetSchoolFragment.mCollegeText = (CommonItemView) Utils.castView(viewFindRequiredView3, R.id.d74, "field 'mCollegeText'", CommonItemView.class);
        this.LIZLLL = viewFindRequiredView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView3, new DebouncingOnClickListener() { // from class: X.10oG
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                profileSetSchoolFragment.selectCollege(view2);
            }
        });
        View viewFindRequiredView4 = Utils.findRequiredView(view, R.id.ww5, "field 'mSchoolText' and method 'selectSchool'");
        profileSetSchoolFragment.mSchoolText = (CommonItemView) Utils.castView(viewFindRequiredView4, R.id.ww5, "field 'mSchoolText'", CommonItemView.class);
        this.LJ = viewFindRequiredView4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView4, new DebouncingOnClickListener() { // from class: X.10oH
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                profileSetSchoolFragment.selectSchool(view2);
            }
        });
        View viewFindRequiredView5 = Utils.findRequiredView(view, R.id.hq0, "field 'mEnrollYearText' and method 'setEnrollYear'");
        profileSetSchoolFragment.mEnrollYearText = (CommonItemView) Utils.castView(viewFindRequiredView5, R.id.hq0, "field 'mEnrollYearText'", CommonItemView.class);
        this.LJFF = viewFindRequiredView5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView5, new DebouncingOnClickListener() { // from class: X.10oI
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                profileSetSchoolFragment.setEnrollYear(view2);
            }
        });
        View viewFindRequiredView6 = Utils.findRequiredView(view, R.id.ful, "field 'mDegreeText' and method 'selectDegree'");
        profileSetSchoolFragment.mDegreeText = (CommonItemView) Utils.castView(viewFindRequiredView6, R.id.ful, "field 'mDegreeText'", CommonItemView.class);
        this.LJI = viewFindRequiredView6;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView6, new DebouncingOnClickListener() { // from class: X.10oJ
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws Resources.NotFoundException {
                profileSetSchoolFragment.selectDegree(view2);
            }
        });
        View viewFindRequiredView7 = Utils.findRequiredView(view, R.id._4vf_res_0x7f0ac80a, "field 'mShowRangeText' and method 'changeShowRange'");
        profileSetSchoolFragment.mShowRangeText = (CommonItemView) Utils.castView(viewFindRequiredView7, R.id._4vf_res_0x7f0ac80a, "field 'mShowRangeText'", CommonItemView.class);
        this.LJII = viewFindRequiredView7;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView7, new DebouncingOnClickListener() { // from class: X.10oK
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                profileSetSchoolFragment.changeShowRange(view2);
            }
        });
    }
}
