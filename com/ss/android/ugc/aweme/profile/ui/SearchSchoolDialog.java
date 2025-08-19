package com.ss.android.ugc.aweme.profile.ui;

import X.C0XH9;
import X.C0XNL;
import X.C1220130hkO;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1271630j5S;
import X.C1289540jYL;
import X.C1327570kXg;
import X.C1327680kXr;
import X.C1327710kXu;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.InterfaceC1327740kXx;
import X.InterfaceC1512505pI;
import X.InterfaceC2239708jI;
import X.InterfaceC817150Vuo;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import Y.ACallableS415S0100000_28;
import Y.ATListenerS634S0100000_28;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Message;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.api.SchoolApiManager;
import com.ss.android.ugc.aweme.profile.model.SchoolStruct;
import com.ss.android.ugc.aweme.profile.model.SearchSchoolModel;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.SearchSchoolDialog;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class SearchSchoolDialog extends Dialog implements View.OnClickListener, InterfaceC1512505pI, C0XH9<SchoolStruct.School>, InterfaceC2239708jI, TextWatcher, TextView.OnEditorActionListener, WeakHandler.IHandler {
    public String keyWord;
    public C1327680kXr mAdapter;
    public DmtTextView mBtnSearch;
    public View mClearBtn;
    public Context mContext;
    public String mEnterFrom;
    public EditText mEtSearch;
    public ImageView mIvSearch;
    public SearchSchoolModel mModel;
    public WeakHandler mNearestSchoolHandler;
    public C1327570kXg mPresenter;
    public RecyclerView mRvContent;
    public DmtStatusView mStatusView;
    public TextTitleBar mTitleBar;
    public InterfaceC1327740kXx onSchoolSelectListener;

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // X.C0XH9
    public void onLoadLatestResult(List<SchoolStruct.School> list, boolean z) {
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // X.C0XH9
    public void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public void showLoadLatestLoading() {
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void onResume() {
        checkLocationPermission();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        hideIME();
        super.dismiss();
    }

    @Override // X.C0XH9
    public void showLoadMoreLoading() {
        this.mAdapter.showLoadMoreLoading();
    }

    private void initData() {
        this.mRvContent.setAdapter(this.mAdapter);
        this.mStatusView.showLoading();
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.mEtSearch.getText().clear();
        checkLocationPermission();
    }

    @Override // X.C0XH9
    public void showLoading() {
        this.mRvContent.setVisibility(4);
        this.mStatusView.showLoading();
    }

    private void checkLocationPermission() {
        if (!SimpleLocationHelper.isLocationPermissionsGranted()) {
            C1327680kXr c1327680kXr = this.mAdapter;
            c1327680kXr.z = 1;
            ((ArrayList) c1327680kXr.A).clear();
            c1327680kXr.notifyDataSetChanged();
            searchSchool();
            return;
        }
        requestSearchNearSchool();
        searchSchool();
    }

    private void hideIME() {
        if (getOwnerActivity() == null) {
            return;
        }
        C1220130hkO.LIZJ(getOwnerActivity(), this.mEtSearch);
        EditText editText = this.mEtSearch;
        if (editText != null) {
            editText.clearFocus();
        }
    }

    public List<SchoolStruct.School> createFailFetchLocationList() {
        ArrayList arrayList = new ArrayList();
        SchoolStruct.School school = new SchoolStruct.School();
        school.LIZLLL(getContext().getString(R.string.__res_0x7f11695d));
        arrayList.add(school);
        return arrayList;
    }

    public void declareSchool() {
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(0);
        }
        Intent intent = new Intent();
        intent.setData(Uri.parse("https://aweme.snssdk.com/falcon/school_declare?hide_nav_bar=1"));
        AppBaseUtils.LIZJ(getContext(), intent);
    }

    @Override // X.InterfaceC1512505pI
    public void loadMore() {
        C1327570kXg c1327570kXg = this.mPresenter;
        if (c1327570kXg != null) {
            c1327570kXg.sendRequest(4);
        }
    }

    private void initEvent() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBtnSearch, this);
        this.mEtSearch.addTextChangedListener(this);
        this.mEtSearch.setOnEditorActionListener(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mClearBtn, this);
        C1327680kXr c1327680kXr = this.mAdapter;
        c1327680kXr.o = this;
        c1327680kXr.LLLLLLLLLL();
        this.mAdapter.setShowFooter(true);
        this.mAdapter.notifyDataSetChanged();
        this.mAdapter.x = new C1327710kXu(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mRvContent, new ATListenerS634S0100000_28(this, 6));
    }

    private void monitorNullResult() {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("service", "search location");
        eventJsonBuilderNewBuilder.addValuePair("errorDesc", "no available locations near by");
        eventJsonBuilderNewBuilder.addValuePair("action", this.keyWord);
        C1271630j5S.monitorCommonLog("location_log", "", eventJsonBuilderNewBuilder.build());
    }

    private void searchSchool() {
        this.keyWord = this.mEtSearch.getText().toString();
        this.mPresenter.sendRequest(1, this.keyWord);
        this.mAdapter.setKeyword(this.keyWord);
        reportSearchEvent();
    }

    public void requestSearchNearSchool() {
        C1327680kXr c1327680kXr = this.mAdapter;
        c1327680kXr.z = 0;
        ((ArrayList) c1327680kXr.A).clear();
        c1327680kXr.notifyDataSetChanged();
        SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(TokenCert.with("bpea-profile_nearby_school_request_location_fix"), new LocationCallback() { // from class: X.0kXt
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                SearchSchoolDialog searchSchoolDialog = this.a;
                C1327680kXr c1327680kXr2 = searchSchoolDialog.mAdapter;
                if (c1327680kXr2 != null) {
                    c1327680kXr2.LLLLZIL(searchSchoolDialog.createFailFetchLocationList());
                }
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
                WeakHandler weakHandler = this.a.mNearestSchoolHandler;
                Boolean boolValueOf = Boolean.valueOf(SimpleLocationHelper.isLocationEnabled());
                SchoolApiManager.SchoolApi schoolApi = SchoolApiManager.LIZ;
                C1008460cEz.LIZIZ().LIZ(weakHandler, new ACallableS415S0100000_28(boolValueOf, 21), 1);
            }
        });
    }

    @Override // X.C0XH9
    public void showLoadEmpty() {
        if (this.mAdapter.isShowFooter()) {
            this.mAdapter.setShowFooter(false);
            this.mAdapter.notifyDataSetChanged();
            this.mAdapter.LLLLLLLLLL();
        }
        this.mRvContent.setVisibility(4);
        this.mStatusView.showEmpty();
        monitorNullResult();
        reportSearchResult(false);
    }

    private void adapterForLargeFontMode() {
        TextTitleBar textTitleBar = this.mTitleBar;
        if (textTitleBar != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            textTitleBar.setEndTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
            this.mTitleBar.setTitleSize(0, ProfileLargeFontModeUtil.LJIIZILJ(17));
            ImageView backBtn = this.mTitleBar.getBackBtn();
            if (backBtn != null) {
                double dLJIJI = (ProfileLargeFontModeUtil.LJIJI() * 24.0f) + 20.0f;
                PandaViewUtils.LJIILL(backBtn, UnitUtils.dp2px(dLJIJI));
                PandaViewUtils.LJIILIIL(backBtn, UnitUtils.dp2px(dLJIJI));
            }
        }
        DmtTextView dmtTextView = this.mBtnSearch;
        if (dmtTextView != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            dmtTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        EditText editText = this.mEtSearch;
        if (editText != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            editText.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        ImageView imageView = this.mIvSearch;
        if (imageView != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            PandaViewUtils.LJIILL(imageView, ProfileLargeFontModeUtil.LJIIZILJ(24));
            PandaViewUtils.LJIILIIL(this.mIvSearch, ProfileLargeFontModeUtil.LJIIZILJ(24));
        }
    }

    private void reportSearchEvent() {
        MobClick mobClick = new MobClick();
        mobClick.setLabelName("video_publish_page");
        mobClick.setEventName("search_poi");
        C1289540jYL c1289540jYL = new C1289540jYL();
        c1289540jYL.LIZIZ("key_word", this.keyWord);
        mobClick.setJsonObject(c1289540jYL.LIZJ());
        MobClickHelper.onEvent(mobClick);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_publish_page");
        eventMapBuilderNewBuilder.appendParam("key_word", this.keyWord);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_poi", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.SearchSchoolDialog", "com.ss.android.ugc.aweme.profile.ui.SearchSchoolDialog", "reportSearchEvent", "()V", "0");
    }

    private void initView() {
        this.mTitleBar = (TextTitleBar) findViewById(R.id.title_bar);
        this.mEtSearch = (EditText) findViewById(R.id.t9_);
        this.mBtnSearch = (DmtTextView) findViewById(R.id.t98);
        this.mIvSearch = (ImageView) findViewById(R.id.t_c_res_0x7f0a84cb);
        this.mStatusView = (DmtStatusView) findViewById(R.id.uje);
        this.mRvContent = (RecyclerView) findViewById(R.id.t_i_res_0x7f0a84d1);
        this.mClearBtn = findViewById(R.id.btn_clear);
        this.mAdapter = new C1327680kXr();
        this.mRvContent.setLayoutManager(new WrapLinearLayoutManager(getContext()));
        this.mPresenter = new C1327570kXg();
        this.mModel = new SearchSchoolModel();
        this.mPresenter.LJJ(this);
        this.mPresenter.bindModel(this.mModel);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.LIZLLL(R.drawable.__res_0x7f0840c0);
        builder.title(R.string.__res_0x7f11b499);
        builder.desc(R.string.__res_0x7f11b49a);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f116331, new ACListenerS40S0100000_2(this, 3566));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
        this.mStatusView.setBuilder(builderCreateDefaultBuilder);
        this.mTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0kXw
            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.dismiss();
            }

            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
                this.a.declareSchool();
            }
        });
        this.mTitleBar.showDividerLine(false);
        adapterForLargeFontMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createErrorStatus$1(View view) {
        searchSchool();
    }

    public void setOnSchoolChangeListener(InterfaceC1327740kXx interfaceC1327740kXx) {
        this.onSchoolSelectListener = interfaceC1327740kXx;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    @Override // X.C0XH9
    public void showLoadMoreError(Exception exc) {
        this.mAdapter.showLoadMoreError();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SearchSchoolDialog searchSchoolDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(searchSchoolDialog, false);
        }
        searchSchoolDialog.com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SearchSchoolDialog searchSchoolDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(searchSchoolDialog, true);
        }
        searchSchoolDialog.com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SearchSchoolDialog searchSchoolDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(searchSchoolDialog, false);
        }
        searchSchoolDialog.com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        Window window;
        super.onWindowFocusChanged(z);
        if (z && (window = getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f120a2e);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    private DmtDefaultStatus createErrorStatus(String str) {
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.title(R.string.__res_0x7f11b48d);
        builder.LIZJ(str);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS65S0100000_28(this, 71));
        return builder.build();
    }

    private void reportSearchResult(boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_publish_page");
        eventMapBuilderNewBuilder.appendParam("key_word", this.keyWord);
        eventMapBuilderNewBuilder.appendParam("is_success", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_poi_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.SearchSchoolDialog", "com.ss.android.ugc.aweme.profile.ui.SearchSchoolDialog", "reportSearchResult", "(Z)V", "0");
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string = editable.toString();
        if (string.contains("\n")) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116341).show();
            int iIndexOf = string.indexOf("\n");
            editable.replace(iIndexOf, iIndexOf + 1, "");
        }
    }

    public void com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog__onClick$___twin___(View view) {
        int id = view.getId();
        if (id == R.id.t98) {
            searchSchool();
            hideIME();
        } else {
            if (id != R.id.btn_clear) {
                return;
            }
            this.mEtSearch.setText("");
            if (StringUtils.isEmpty(this.keyWord)) {
                return;
            }
            searchSchool();
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message.what == 1) {
            Object obj = message.obj;
            if (obj instanceof Exception) {
                C1327680kXr c1327680kXr = this.mAdapter;
                if (c1327680kXr != null) {
                    c1327680kXr.LLLLZIL(createFailFetchLocationList());
                    return;
                }
                return;
            }
            if (!(obj instanceof SchoolStruct)) {
                return;
            }
            SchoolStruct schoolStruct = (SchoolStruct) obj;
            if (this.mAdapter == null) {
                return;
            }
            if (CollectionUtils.isEmpty(schoolStruct.LJJLIIIJLJLI())) {
                this.mAdapter.LLLLZIL(createFailFetchLocationList());
            } else {
                this.mAdapter.LLLLZIL(schoolStruct.LJJLIIIJLJLI());
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    @Override // X.C0XH9
    public void showLoadError(Exception exc) {
        this.mRvContent.setVisibility(4);
        if (this.mAdapter.isShowFooter()) {
            this.mAdapter.setShowFooter(false);
            this.mAdapter.notifyDataSetChanged();
        }
        if (exc instanceof ApiServerException) {
            DmtStatusView dmtStatusView = this.mStatusView;
            DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
            builderNewBuilder.setErrorViewStatus(createErrorStatus(((ApiServerException) exc).getErrorMsg()));
            dmtStatusView.setBuilder(builderNewBuilder);
        }
        if (exc instanceof NetworkNotAvailabeException) {
            DmtStatusView dmtStatusView2 = this.mStatusView;
            DmtStatusView.Builder builderNewBuilder2 = dmtStatusView2.newBuilder();
            builderNewBuilder2.setErrorViewStatus(createErrorStatus(getContext().getString(R.string.__res_0x7f11b489)));
            dmtStatusView2.setBuilder(builderNewBuilder2);
        }
        this.mStatusView.showError();
        reportSearchResult(false);
        monitorNullResult();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$initEvent$0(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            hideIME();
            return false;
        }
        return false;
    }

    public static void com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(SearchSchoolDialog searchSchoolDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(searchSchoolDialog, view);
        } else {
            OperateMonitor.onClick(view, searchSchoolDialog.getClass().getName());
            com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(searchSchoolDialog, view);
        }
    }

    @Override // X.C0XH9
    public void onLoadMoreResult(List<SchoolStruct.School> list, boolean z) {
        if (list != null && !list.isEmpty() && z) {
            this.mAdapter.resetLoadMoreState();
        } else {
            this.mAdapter.LLLLLLLLLL();
        }
        this.mAdapter.LLLLZI(list);
    }

    private boolean beyondMaxLength(EditText editText, int i) {
        Editable text = editText.getText();
        if (text.length() <= i) {
            return false;
        }
        DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f110d33).show();
        int selectionEnd = Selection.getSelectionEnd(text);
        editText.setText(text.subSequence(0, i));
        Editable text2 = editText.getText();
        if (selectionEnd > text2.length()) {
            selectionEnd = text2.length();
        }
        Selection.setSelection(text2, selectionEnd);
        return true;
    }

    @Override // X.C0XH9
    public void onRefreshResult(List<SchoolStruct.School> list, boolean z) {
        this.mAdapter.setShowFooter(true);
        if (!z) {
            this.mAdapter.LLLLLLLLLL();
        } else {
            this.mAdapter.resetLoadMoreState();
        }
        this.mAdapter.setData(list);
        this.mRvContent.setVisibility(0);
        this.mStatusView.reset();
        reportSearchResult(true);
    }

    public SearchSchoolDialog(Context context, String str) {
        super(context, R.style.__res_0x7f120a4a);
        this.keyWord = "";
        setContentView(R.layout.__res_0x7f0d2a6c);
        this.mContext = context;
        this.mEnterFrom = str;
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(34);
        }
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "SearchSchoolDialog_<init>_mNearestSchoolHandler");
        this.mNearestSchoolHandler = weakHandler;
        initView();
        initEvent();
        initData();
        String str2 = this.mEnterFrom;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_university_choose_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "mobShowSchoolChoosePage", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(SearchSchoolDialog searchSchoolDialog, View view) {
        String simpleName;
        searchSchoolDialog.com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(searchSchoolDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.SearchSchoolDialog", "com_ss_android_ugc_aweme_profile_ui_SearchSchoolDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (3 == i) {
            hideIME();
            searchSchool();
            return false;
        }
        return false;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (!beyondMaxLength(this.mEtSearch, 20) && i3 == 1 && !TextUtils.isEmpty(charSequence) && '\n' == charSequence.toString().charAt(i)) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116341).show();
            this.mEtSearch.getEditableText().delete(i, i + 1);
        }
        if (TextUtils.isEmpty(charSequence)) {
            if (!StringUtils.isEmpty(this.keyWord)) {
                searchSchool();
            }
            this.mClearBtn.setVisibility(8);
            return;
        }
        this.mClearBtn.setVisibility(0);
    }
}
