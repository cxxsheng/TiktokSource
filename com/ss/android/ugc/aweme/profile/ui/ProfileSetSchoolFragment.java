package com.ss.android.ugc.aweme.profile.ui;

import X.C00E6;
import X.C0L4L;
import X.C108Q;
import X.C1327770kY0;
import X.C1328250kYm;
import X.C19398910oC;
import X.C19399910oM;
import X.C819590Vyk;
import X.InterfaceC1327740kXx;
import X.InterfaceC19400010oN;
import X.InterfaceC817150Vuo;
import X.ViewOnTouchListenerC2204408db;
import Y.ACListenerS51S0110000_38;
import Y.ACListenerS560S0100000_38;
import Y.ADListenerS719S0100000_38;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.feed.ui.YearPickerDialog;
import com.ss.android.ugc.aweme.profile.model.CollegeSearchModel;
import com.ss.android.ugc.aweme.profile.model.SchoolViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.ui.ProfileSetSchoolFragment;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.List;

/* loaded from: classes33.dex */
public class ProfileSetSchoolFragment extends ProfileDetailEditFragment implements CollegeSearchModel.SearchCollegeListener, C108Q {
    public DuxButton clearButton;
    public DmtTextView endTextView;
    public boolean isClearEnabled;
    public boolean isSaveEnabled;
    public boolean isShowingAlertDialog;
    public CollegeSearchModel mCollegeSearchModel;
    public CommonItemView mCollegeText;
    public CommonItemView mDegreeText;
    public DmtStatusView mDmtStatusView;
    public CommonItemView mEnrollYearText;
    public volatile boolean mHasCollege;
    public boolean mIsJustEditSchool;
    public String mNewCollegeName;
    public int mNewDegree;
    public String mNewEnrollYear;
    public String mNewEventType;
    public String mNewSchoolName;
    public int mNewShowRange;
    public String mOldCollegeName;
    public int mOldDegree;
    public String mOldEnrollYear;
    public String mOldEventType;
    public String mOldSchoolName;
    public int mOldShowRange;
    public CommonItemView mSchoolText;
    public InterfaceC19400010oN mSchoolUpdateListener;
    public SchoolViewModel mSchoolViewModel;
    public SearchSchoolDialog mSearchSchoolDialog;
    public CommonItemView mShowRangeText;
    public C19399910oM mTwiceCheck;
    public UserPresenter mUserPresenter;
    public LinearLayout newButtonLayout;
    public DuxButton saveButton;
    public TextTitleBar textTitleBar;

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/ProfileSetSchoolFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileSetSchoolFragment";
    }

    @Override // X.C108Q
    public void onAllUpdateFinish(boolean z) {
    }

    private boolean canChangeSchoolInfo() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            return curUser.isCanModifySchoolInfo();
        }
        return false;
    }

    private void disableSaveBtn() {
        this.isSaveEnabled = false;
        this.saveButton.setEnabled(false);
        this.saveButton.setAlpha(0.5f);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.saveButton, null);
        this.endTextView.setAlpha(0.5f);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.endTextView, null);
    }

    private void showSearchSchoolDialog() {
        SearchSchoolDialog searchSchoolDialog = new SearchSchoolDialog(getActivity(), "edit_profile_page");
        searchSchoolDialog.setOwnerActivity(getActivity());
        searchSchoolDialog.setOnSchoolChangeListener(new InterfaceC1327740kXx() { // from class: X.10oL
            @Override // X.InterfaceC1327740kXx
            public final void LIZ(String str) {
                this.LIZ.onSchoolChanged(str);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(searchSchoolDialog);
        this.mSearchSchoolDialog = searchSchoolDialog;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (this.mIsJustEditSchool && getActivity() != null) {
            getActivity().finish();
        } else {
            super.dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        SearchSchoolDialog searchSchoolDialog = this.mSearchSchoolDialog;
        if (searchSchoolDialog != null && searchSchoolDialog.isShowing()) {
            this.mSearchSchoolDialog.onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.model.CollegeSearchModel.SearchCollegeListener
    public void onSearchCollegeFail() {
        if (getActivity() != null && getContext() != null) {
            DmtToast.makeNeutralToast(getActivity(), R.string.__res_0x7f115413).show();
        }
    }

    private void enableSaveBtn() {
        this.isSaveEnabled = true;
        this.saveButton.setEnabled(true);
        ViewOnTouchListenerC2204408db viewOnTouchListenerC2204408db = new ViewOnTouchListenerC2204408db(0.5f, 1.0f);
        this.saveButton.setAlpha(1.0f);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.saveButton, viewOnTouchListenerC2204408db);
        this.endTextView.setAlpha(1.0f);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.endTextView, viewOnTouchListenerC2204408db);
    }

    private boolean hasInfo() {
        if (TextUtils.isEmpty(this.mNewCollegeName) && TextUtils.isEmpty(this.mNewSchoolName) && TextUtils.isEmpty(this.mNewEnrollYear) && TextUtils.isEmpty(getDegreeString(this.mNewDegree))) {
            return false;
        }
        return true;
    }

    public void onBackPressed() {
        if (!this.isSaveEnabled) {
            dismiss();
            return;
        }
        String string = getString(R.string.__res_0x7f1177be);
        if (onlyShowRangeChanged()) {
            string = getString(R.string.__res_0x7f117768);
        }
        showSaveConfirmDialog(string, getString(R.string.__res_0x7f113616), getString(R.string.__res_0x7f11772f), true);
    }

    public boolean onlyShowRangeChanged() {
        if (TextUtils.equals(this.mNewSchoolName, this.mOldSchoolName) && TextUtils.equals(this.mNewCollegeName, this.mOldCollegeName) && TextUtils.equals(this.mNewEnrollYear, this.mOldEnrollYear) && this.mNewDegree == this.mOldDegree && this.mNewShowRange != this.mOldShowRange) {
            return true;
        }
        return false;
    }

    public void updateSaveState() {
        if (TextUtils.equals(this.mNewSchoolName, this.mOldSchoolName) && TextUtils.equals(this.mNewCollegeName, this.mOldCollegeName) && TextUtils.equals(this.mNewEnrollYear, this.mOldEnrollYear) && this.mNewDegree == this.mOldDegree && this.mNewShowRange == this.mOldShowRange) {
            disableSaveBtn();
        } else {
            enableSaveBtn();
        }
    }

    public void saveSchoolInfo() {
        this.mDmtStatusView.showLoading();
        if (onlyShowRangeChanged()) {
            this.mUserPresenter.updateSchoolShowRange(this.mNewShowRange);
        } else {
            this.mUserPresenter.updateSchool(this.mNewSchoolName, this.mNewCollegeName, this.mNewEnrollYear, this.mNewDegree, this.mNewShowRange);
        }
        String str = this.mNewSchoolName;
        int i = this.mNewShowRange;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "edit_profile_page");
        eventMapBuilderNewBuilder.appendParam("university_name", str);
        eventMapBuilderNewBuilder.appendParam("show_range", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("choose_university", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "mobChooseSchool", "(Ljava/lang/String;Ljava/lang/String;I)V", ProfileManager.VERSION);
    }

    private void initLargeFontMode() {
        if (this.textTitleBar.getBackBtn() != null) {
            this.textTitleBar.getBackBtn().setScaleType(ImageView.ScaleType.FIT_CENTER);
            ProfileLargeFontModeUtil.LIZ.LIZLLL(40, this.textTitleBar.getBackBtn());
        }
        if (this.textTitleBar.getTitleView() != null) {
            DmtTextView titleView = this.textTitleBar.getTitleView();
            ProfileLargeFontModeUtil.LIZ.getClass();
            titleView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(17));
        }
        if (this.textTitleBar.getEndText() != null) {
            DmtTextView endText = this.textTitleBar.getEndText();
            ProfileLargeFontModeUtil.LIZ.getClass();
            endText.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        adaptLargeFontMode(this.mSchoolText);
        adaptLargeFontMode(this.mCollegeText);
        adaptLargeFontMode(this.mEnrollYearText);
        adaptLargeFontMode(this.mDegreeText);
        adaptLargeFontMode(this.mShowRangeText);
        DuxButton duxButton = this.clearButton;
        if (duxButton != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            duxButton.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        DuxButton duxButton2 = this.saveButton;
        if (duxButton2 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            duxButton2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.model.CollegeSearchModel.SearchCollegeListener
    public void onCheckCollegeResult(boolean z) {
        this.mHasCollege = z;
        if (!this.mHasCollege) {
            this.mNewCollegeName = "";
            setEmpty(this.mCollegeText);
        }
    }

    private void setEmpty(CommonItemView commonItemView) {
        if (getContext() == null) {
            return;
        }
        commonItemView.setRightText(getString(R.string.__res_0x7f111488));
    }

    public void changeShowRange(View view) {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        SchoolShowRangeDialog.show(getContext(), new C1328250kYm(this), this.mNewShowRange);
    }

    public void selectSchool(View view) {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        if (!canChangeSchoolInfo()) {
            DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f1177bf).show();
        } else {
            showSearchSchoolDialog();
        }
    }

    public String getShowRangeString(int i) {
        if (getContext() == null) {
            return "";
        }
        if (i == 1) {
            return getString(R.string.__res_0x7f1183a4);
        }
        if (i == 2) {
            return getString(R.string.__res_0x7f1183a5);
        }
        if (i != 3) {
            return "";
        }
        return getString(R.string.__res_0x7f1183a3);
    }

    public void mobSaveSchool(boolean z) {
        String str;
        int i = this.mNewShowRange;
        if (i == 1) {
            str = "public";
        } else if (i == 2) {
            str = "schoolmates";
        } else {
            str = "self";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "edit_profile_page");
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        eventMapBuilderNewBuilder.appendParam("is_success", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_school_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileSetSchoolFragment", "com.ss.android.ugc.aweme.profile.ui.ProfileSetSchoolFragment", "mobSaveSchool", "(Z)V", "0");
    }

    public void onSchoolChanged(String str) {
        if (!TextUtils.equals(str, this.mNewSchoolName)) {
            this.mNewSchoolName = str;
            this.mHasCollege = false;
            this.mNewCollegeName = "";
            this.mNewEnrollYear = "";
            this.mNewDegree = 0;
            setText(this.mSchoolText, this.mNewSchoolName);
            setEmpty(this.mCollegeText);
            setEmpty(this.mEnrollYearText);
            setEmpty(this.mDegreeText);
            if (!TextUtils.isEmpty(str)) {
                this.mCollegeSearchModel.LIZ(str);
            }
        }
        updateSaveState();
    }

    @Override // com.ss.android.ugc.aweme.profile.model.CollegeSearchModel.SearchCollegeListener
    public void onSearchCollegeSuccess(List<String> list) {
        if (getActivity() != null && getContext() != null) {
            CollegePickDialog collegePickDialog = new CollegePickDialog(getContext(), list);
            collegePickDialog.setPickListener(new C1327770kY0(this));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(collegePickDialog);
        }
    }

    private void adaptLargeFontMode(CommonItemView commonItemView) {
        if (commonItemView == null) {
            return;
        }
        if (commonItemView.getIvwRight() != null) {
            LayoutParamExtensionsKt.LJII(0, commonItemView.getIvwRight());
        }
        if (commonItemView.getIvwLeft() != null) {
            ProfileLargeFontModeUtil.LIZ.LIZLLL(20, commonItemView.getIvwLeft());
        }
        if (commonItemView.getTvwLeft() != null) {
            TextView tvwLeft = commonItemView.getTvwLeft();
            ProfileLargeFontModeUtil.LIZ.getClass();
            tvwLeft.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        if (commonItemView.getTvwRight() != null) {
            TextView tvwRight = commonItemView.getTvwRight();
            ProfileLargeFontModeUtil.LIZ.getClass();
            tvwRight.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        if (commonItemView.getIvwRight() != null) {
            ProfileLargeFontModeUtil.LIZ.LIZLLL(20, commonItemView.getIvwRight());
        }
    }

    public void clearSchoolInfo(View view) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_clear_school_information", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileSetSchoolFragment", "com.ss.android.ugc.aweme.profile.ui.ProfileSetSchoolFragment", "clearSchoolInfo", "(Landroid/view/View;)V", "0");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(getContext());
        duxAlertDialogBuilder.title(getString(R.string.__res_0x7f1177c6));
        duxAlertDialogBuilder.message(getString(R.string.__res_0x7f1177c5));
        duxAlertDialogBuilder.LJIIIZ(getString(R.string.__res_0x7f1177c3), new ACListenerS560S0100000_38(this, 7));
        duxAlertDialogBuilder.LJIILJJIL(getString(R.string.__res_0x7f1177c4), new ACListenerS560S0100000_38(this, 6));
        duxAlertDialogBuilder.show();
    }

    public String getDegreeString(int i) {
        if (getContext() == null) {
            return "";
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return "";
                        }
                        return getString(R.string.__res_0x7f112576);
                    }
                    return getString(R.string.__res_0x7f11b4d8);
                }
                return getString(R.string.__res_0x7f114f90);
            }
            return getString(R.string.__res_0x7f1137be);
        }
        return getString(R.string.__res_0x7f110bd0);
    }

    public void selectCollege(View view) {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        if (!canChangeSchoolInfo()) {
            DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f1177bf).show();
            return;
        }
        if (TextUtils.isEmpty(this.mNewSchoolName)) {
            DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f117a8f).show();
        } else if (!this.mHasCollege) {
            DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f1162ff).show();
        } else {
            this.mCollegeSearchModel.LIZIZ(this.mNewSchoolName);
        }
    }

    public void selectDegree(View view) throws Resources.NotFoundException {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        if (!canChangeSchoolInfo()) {
            DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f1177bf).show();
            return;
        }
        if (TextUtils.isEmpty(this.mNewSchoolName)) {
            DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f117a8f).show();
            return;
        }
        String[] stringArray = getResources().getStringArray(R.array.__res_0x7f030018);
        AlertDialogHelper alertDialogHelper = new AlertDialogHelper(getContext());
        alertDialogHelper.setItems(stringArray, new ACListenerS560S0100000_38(this, 5));
        alertDialogHelper.show();
    }

    public void setEnrollYear(View view) {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        if (!canChangeSchoolInfo()) {
            DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f1177bf).show();
            return;
        }
        if (TextUtils.isEmpty(this.mNewSchoolName)) {
            DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f117a8f).show();
            return;
        }
        YearPickerDialog yearPickerDialog = new YearPickerDialog(getActivity());
        yearPickerDialog.setOnYearChangeListener(new C19398910oC(this));
        if (!TextUtils.isEmpty(this.mEnrollYearText.getTextRight())) {
            try {
                yearPickerDialog.setYear(Integer.parseInt(this.mEnrollYearText.getTextRight().toString()));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.pro242", "seenrye", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(yearPickerDialog);
    }

    public void initView(View view) {
        UserPresenter userPresenter = new UserPresenter();
        this.mUserPresenter = userPresenter;
        userPresenter.bindView(this);
        DmtStatusView dmtStatusView = this.mDmtStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
        }
        if (!TextUtils.isEmpty(this.mOldSchoolName)) {
            setText(this.mSchoolText, this.mOldSchoolName);
            this.mCollegeSearchModel.LIZ(this.mOldSchoolName);
        }
        if (!TextUtils.isEmpty(this.mOldCollegeName)) {
            setText(this.mCollegeText, this.mOldCollegeName);
        }
        if (!TextUtils.isEmpty(this.mOldEnrollYear)) {
            setText(this.mEnrollYearText, this.mOldEnrollYear);
        }
        setText(this.mDegreeText, getDegreeString(this.mOldDegree));
        setText(this.mShowRangeText, getShowRangeString(this.mOldShowRange));
        if (C00E6.LIZ) {
            ViewUtils.LJ(this.textTitleBar.getEndText());
            ViewUtils.LJIILLIIL(this.newButtonLayout);
            if (hasInfo()) {
                ViewUtils.LJIILLIIL(this.clearButton);
            } else {
                ViewUtils.LJ(this.clearButton);
            }
        } else {
            ViewUtils.LJ(this.newButtonLayout);
            ViewUtils.LJIILLIIL(this.textTitleBar.getEndText());
        }
        this.textTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.10oB
            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view2) {
                this.a.onBackPressed();
            }

            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view2) {
                ProfileSetSchoolFragment profileSetSchoolFragment = this.a;
                if (profileSetSchoolFragment.isSaveEnabled) {
                    if (profileSetSchoolFragment.onlyShowRangeChanged()) {
                        this.a.saveSchoolInfo();
                        return;
                    }
                    String string = this.a.getString(R.string.__res_0x7f1177c0);
                    if (TextUtils.isEmpty(this.a.mNewSchoolName) || TextUtils.isEmpty(this.a.mNewCollegeName) || TextUtils.isEmpty(this.a.mNewEnrollYear) || this.a.mNewDegree == 0) {
                        string = this.a.getString(R.string.__res_0x7f1177c1);
                    }
                    this.a.showSaveConfirmDialog(string, this.a.getString(R.string.__res_0x7f110cca), this.a.getString(R.string.__res_0x7f113059), false);
                }
            }
        });
        this.endTextView = this.textTitleBar.getEndText();
        disableSaveBtn();
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.10oD
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i == 4) {
                    this.a.onBackPressed();
                    return true;
                }
                return false;
            }
        });
        initLargeFontMode();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.mOldSchoolName = getArguments().getString("school_name");
            this.mOldCollegeName = getArguments().getString("college_name");
            this.mOldEnrollYear = getArguments().getString("enroll_year");
            this.mOldDegree = getArguments().getInt("degree");
            this.mOldShowRange = getArguments().getInt("show_range");
            this.mIsJustEditSchool = getArguments().getBoolean("just_edit_school");
            String string = getArguments().getString("event_type");
            this.mOldEventType = string;
            if (this.mOldShowRange == 0) {
                this.mOldShowRange = 1;
            }
            this.mNewSchoolName = this.mOldSchoolName;
            this.mNewCollegeName = this.mOldCollegeName;
            this.mNewEnrollYear = this.mOldEnrollYear;
            this.mNewDegree = this.mOldDegree;
            this.mNewShowRange = this.mOldShowRange;
            this.mNewEventType = string;
        }
        setStyle(1, R.style.__res_0x7f120a4a);
        this.mSchoolViewModel = (SchoolViewModel) ViewModelProviders.of(getActivity()).get(SchoolViewModel.class);
        this.mCollegeSearchModel = new CollegeSearchModel(this);
        this.mTwiceCheck = new C19399910oM(this);
    }

    public void saveSchoolInfo(View view) {
        if (this.isSaveEnabled) {
            if (onlyShowRangeChanged()) {
                saveSchoolInfo();
                return;
            }
            String string = getString(R.string.__res_0x7f1177c0);
            if (TextUtils.isEmpty(this.mNewSchoolName) || TextUtils.isEmpty(this.mNewCollegeName) || TextUtils.isEmpty(this.mNewEnrollYear) || this.mNewDegree == 0) {
                string = getString(R.string.__res_0x7f1177c1);
            }
            showSaveConfirmDialog(string, getString(R.string.__res_0x7f110cca), getString(R.string.__res_0x7f113059), false);
        }
    }

    public void setText(CommonItemView commonItemView, CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            commonItemView.setRightText(charSequence);
        } else {
            setEmpty(commonItemView);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // X.C108Q
    public void onHitIllegalMsg(String str, boolean z) {
        DmtStatusView dmtStatusView = this.mDmtStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
        if (z && getActivity() != null) {
            getActivity().finish();
        }
    }

    @Override // X.C108Q
    public void onUserUpdateFailed(Exception exc, int i) {
        if (this.mUserPresenter == null) {
            return;
        }
        this.mDmtStatusView.setVisibility(8);
        if (!TwiceVerifyManager.LIZIZ().LIZ(getActivity(), exc, new SingleObserver<String>() { // from class: X.10oA
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(String str) {
                ProfileSetSchoolFragment profileSetSchoolFragment = this.a.mTwiceCheck.LIZ;
                if (profileSetSchoolFragment != null) {
                    profileSetSchoolFragment.saveSchoolInfo();
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                FragmentActivity activity = this.a.getActivity();
                if (activity != null) {
                    this.a.mobSaveSchool(false);
                    DmtToast.makeNeutralToast(activity, R.string.__res_0x7f1170f7).show();
                }
            }
        })) {
            mobSaveSchool(false);
            C819590Vyk.LJFF(getActivity(), exc, R.string.__res_0x7f1170f7);
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2ac6, viewGroup, false);
        new ProfileSetSchoolFragment_ViewBinding(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public void showSaveConfirmDialog(String str, String str2, String str3, boolean z) {
        if (this.isShowingAlertDialog) {
            return;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(getContext());
        duxAlertDialogBuilder.title(str);
        duxAlertDialogBuilder.LJIILJJIL(str3, new ACListenerS560S0100000_38(this, 8));
        duxAlertDialogBuilder.LJIIIZ(str2, new ACListenerS51S0110000_38(this, z, 1));
        duxAlertDialogBuilder.onDismiss(new ADListenerS719S0100000_38(this, 6));
        duxAlertDialogBuilder.show();
        this.isShowingAlertDialog = true;
    }

    @Override // X.C108Q
    public void onUserInfoReviewResult(int i, User user, String str, boolean z, int i2) {
        if (i == 2) {
            onHitIllegalMsg(str, z);
            return;
        }
        if (i == 1) {
            onHitIllegalMsg(str, z);
        }
        if (getActivity() != null && getContext() != null) {
            if (i2 == 8) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (!TextUtils.isEmpty(this.mNewEventType)) {
                    eventMapBuilderNewBuilder.appendParam("event_type", this.mNewEventType);
                }
                C0L4L.LIZ(eventMapBuilderNewBuilder);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_profile_school_save", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileSetSchoolFragment", "com.ss.android.ugc.aweme.profile.ui.ProfileSetSchoolFragment", "onUserInfoReviewResult", "(ILcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;ZI)V", "0");
                if (this.isClearEnabled) {
                    this.mNewCollegeName = "";
                    this.mNewEnrollYear = "";
                    this.mNewDegree = 0;
                    this.mNewSchoolName = "";
                    this.isClearEnabled = false;
                }
                String str2 = this.mNewSchoolName;
                String str3 = this.mNewCollegeName;
                String str4 = this.mNewEnrollYear;
                int i3 = this.mNewDegree;
                int i4 = this.mNewShowRange;
                User curUser = AccountProxyService.userService().getCurUser();
                curUser.setSchoolName(str2);
                curUser.setCollegeName(str3);
                curUser.setEnrollYear(str4);
                curUser.setEducation(i3);
                curUser.setSchoolInfoShowRange(i4);
                AccountProxyService.userService().updateCurUser(curUser, "profile_edit");
                this.mSchoolViewModel.gl1(this.mNewSchoolName);
                this.mSchoolViewModel.dl1(this.mNewCollegeName);
                this.mSchoolViewModel.fl1(this.mNewEnrollYear);
                this.mSchoolViewModel.el1(this.mNewDegree);
                this.mSchoolViewModel.hl1(this.mNewShowRange);
                if (!onlyShowRangeChanged()) {
                    User curUser2 = AccountProxyService.userService().getCurUser();
                    curUser2.setCanModifySchoolInfo(false);
                    AccountProxyService.userService().updateCurUser(curUser2, "profile_edit");
                }
            }
            mobSaveSchool(true);
            this.mDmtStatusView.setVisibility(8);
            if (i == 0) {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                DmtToast.makePositiveToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getString(R.string.__res_0x7f1101c0)).show();
            }
            dismiss();
        }
    }

    public static ProfileSetSchoolFragment newInstance(String str, String str2, String str3, int i, int i2, boolean z, String str4) {
        ProfileSetSchoolFragment profileSetSchoolFragment = new ProfileSetSchoolFragment();
        Bundle bundle = new Bundle();
        bundle.putString("school_name", str);
        bundle.putString("college_name", str2);
        bundle.putString("enroll_year", str3);
        bundle.putInt("degree", i);
        bundle.putInt("show_range", i2);
        bundle.putBoolean("just_edit_school", z);
        bundle.putString("event_type", str4);
        profileSetSchoolFragment.setArguments(bundle);
        return profileSetSchoolFragment;
    }
}
