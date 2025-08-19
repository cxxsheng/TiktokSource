package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0GHI;
import X.C0TDB;
import X.C0TDF;
import X.C0TIK;
import X.C0XNL;
import X.C13384055n;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C747190TCo;
import X.C748050TFw;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.AdvanceSettingType;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS122S0101000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class DuetPermissionDialog extends BottomSheetDialogFragment implements View.OnClickListener {
    public static final C0TDF Companion = new C0TDF();
    public Function1<? super Boolean, Unit> closeBeforePanel;
    public Function1<? super Boolean, Unit> dismissAction;
    public boolean isGovUser;
    public boolean isPrivacyOrFriendVisibleAweme;
    public boolean isPrivateUser;
    public boolean mCallDismiss;
    public int mSelectedDuetPermission;
    public BaseShortVideoContext shortVideoContext;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public int height = 800;
    public String fromDuetStatus = "public";
    public String toStatus = "public";
    public boolean dismissByScrollDown = true;

    @JvmStatic
    public static final DuetPermissionDialog show(FragmentManager fragmentManager, BaseShortVideoContext baseShortVideoContext, int i, Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function12) {
        Companion.getClass();
        return C0TDF.LIZ(fragmentManager, baseShortVideoContext, i, function1, function12);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_shortvideo_ui_DuetPermissionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        int i = this.height;
        if (i <= 800) {
            i = 800;
        }
        setPeekHeight(i);
    }

    private final void initDownloadSwitch() {
        _$_findCachedViewById(R.id.geo).setVisibility(8);
        _$_findCachedViewById(R.id.gen).setVisibility(8);
    }

    private final void initViews() throws NumberFormatException {
        int i;
        BaseShortVideoContext baseShortVideoContext = this.shortVideoContext;
        if (baseShortVideoContext != null) {
            String duetType = baseShortVideoContext.getEditPermissionModel().getDuetType();
            if (duetType != null) {
                i = Integer.parseInt(duetType);
            } else {
                i = -1;
            }
            this.mSelectedDuetPermission = i;
        }
        initPermissionItems();
        initDownloadSwitch();
    }

    private final void changePermissionItemStatus() {
        boolean z;
        boolean z2;
        DuetPermissionItem duetPermissionItem = (DuetPermissionItem) _$_findCachedViewById(R.id.gnr);
        boolean z3 = false;
        if (this.mSelectedDuetPermission == 0) {
            z = true;
        } else {
            z = false;
        }
        DuetPermissionItem.H1(duetPermissionItem, z);
        DuetPermissionItem duetPermissionItem2 = (DuetPermissionItem) _$_findCachedViewById(R.id.gnq);
        if (this.mSelectedDuetPermission == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        DuetPermissionItem.H1(duetPermissionItem2, z2);
        DuetPermissionItem duetPermissionItem3 = (DuetPermissionItem) _$_findCachedViewById(R.id.gns);
        if (this.mSelectedDuetPermission == 1) {
            z3 = true;
        }
        DuetPermissionItem.H1(duetPermissionItem3, z3);
    }

    private final void initActions() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.u59), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.u5__res_0x7f0a8a93), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.gnr), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.gnq), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.gns), this);
    }

    private final void initData() {
        User curUser = C2268221DjV.LIZ().getAccountService().getCurUser();
        this.isPrivateUser = curUser.isSecret();
        this.isGovUser = curUser.isGovMediaVip();
        BaseShortVideoContext baseShortVideoContext = this.shortVideoContext;
        if (baseShortVideoContext != null) {
            boolean z = true;
            if (!C0TDB.LJFF(baseShortVideoContext, null) && !C0TDB.LJIIJ(baseShortVideoContext, new Integer[]{2})) {
                z = false;
            }
            this.isPrivacyOrFriendVisibleAweme = z;
        }
    }

    private final void savePublishPermissionWhenPermissionDecoupled() {
        C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
        if (currentUser != null && currentUser.isSecret() && PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled()) {
            C748050TFw.LIZ.LIZJ(String.valueOf(this.mSelectedDuetPermission));
        }
    }

    public final void dismissByVerticalAnimation() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.bottom_dialog_anim);
        }
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "DuetPermissionDialog_dismissByVerticalAnimation");
        transmitHandler.post(new Runnable() { // from class: X.0TDx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.dismiss();
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        super.onStop();
        if (!this.mCallDismiss) {
            try {
                Dialog dialog = getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.due15", "osto", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C0GHI.LIZIZ, e);
            }
        }
    }

    private final boolean checkCanSelected() {
        if (this.isPrivateUser && !PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled()) {
            String string = getString(R.string.__res_0x7f116cad);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showToast(string);
            return false;
        }
        if (this.isGovUser) {
            String string2 = getString(R.string.__res_0x7f1137b1);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            showToast(string2);
            return false;
        }
        if (this.isPrivacyOrFriendVisibleAweme && !PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled()) {
            String string3 = getString(R.string.__res_0x7f116c0b);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            showToast(string3);
            return false;
        }
        return true;
    }

    private final void initPermissionItems() {
        IExternalService.Companion companion = IExternalService.Companion;
        String strReplaceBrand$default = ISocialBrandService.DefaultImpls.replaceBrand$default(IExternalService.Companion.getOrDefault$default(companion, null, 1, null).socialBrandService(), "分享到{social_brand}", (Map) null, 2, (Object) null);
        IExternalService orNull = companion.getOrNull();
        if (orNull != null) {
            strReplaceBrand$default = orNull.abTestService().shareToDailyText();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getString(R.string.__res_0x7f116256));
        sb.append(strReplaceBrand$default);
        ((TextView) _$_findCachedViewById(R.id.tv_title)).setText(StringBuilderCache.release(sb));
        DuetPermissionItem.E1((DuetPermissionItem) _$_findCachedViewById(R.id.gnr), 0);
        DuetPermissionItem.E1((DuetPermissionItem) _$_findCachedViewById(R.id.gnq), 3);
        DuetPermissionItem.E1((DuetPermissionItem) _$_findCachedViewById(R.id.gns), 1);
        if (((!this.isPrivateUser && !this.isPrivacyOrFriendVisibleAweme) || PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled()) && !this.isGovUser) {
            int i = this.mSelectedDuetPermission;
            if (i != 0) {
                if (i != 1) {
                    if (i == 3) {
                        DuetPermissionItem.H1((DuetPermissionItem) _$_findCachedViewById(R.id.gnq), true);
                        this.fromDuetStatus = "friends";
                        return;
                    }
                    return;
                }
                DuetPermissionItem.H1((DuetPermissionItem) _$_findCachedViewById(R.id.gns), true);
                this.fromDuetStatus = "private";
                return;
            }
            DuetPermissionItem.H1((DuetPermissionItem) _$_findCachedViewById(R.id.gnr), true);
            this.fromDuetStatus = "public";
            return;
        }
        ((DmtTextView) ((DuetPermissionItem) _$_findCachedViewById(R.id.gnr)).D1(R.id.tv_title)).setAlpha(0.5f);
        ((DmtTextView) ((DuetPermissionItem) _$_findCachedViewById(R.id.gnq)).D1(R.id.tv_title)).setAlpha(0.5f);
        ((DmtTextView) ((DuetPermissionItem) _$_findCachedViewById(R.id.gns)).D1(R.id.tv_title)).setAlpha(0.5f);
        DuetPermissionItem.H1((DuetPermissionItem) _$_findCachedViewById(R.id.gns), true);
        this.fromDuetStatus = "private";
    }

    private final void showToast(String str) {
        CreativeStyleToastFactory.LIZLLL(getContext(), str, CreativeStyleToastFactory.ToastScene.PUBLISH);
    }

    public final void doDuetSetting(int i) {
        this.mSelectedDuetPermission = i;
        this.dismissByScrollDown = false;
        changePermissionItemStatus();
        savePublishPermissionWhenPermissionDecoupled();
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1204e0);
        initData();
    }

    private final void setPeekHeight(int i) {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        View view2 = getView();
        CoordinatorLayout.Behavior behavior = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                behavior = layoutParams2.getBehavior();
            }
        } else {
            layoutParams2 = null;
        }
        if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
            bottomSheetBehavior.setPeekHeight(i);
        }
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = i;
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Window window2;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 2);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f12032c);
        }
    }

    private final void toggleDuetSetting(int i) {
        String duetType;
        EditPermissionModel editPermissionModel;
        Context context = getContext();
        if (context != null && getFragmentManager() != null) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.isVisibleAndPermissionDecoupled() && !privacyPermissionService.hasShowPrivateDuetGuide() && i != 1) {
                BaseShortVideoContext baseShortVideoContext = this.shortVideoContext;
                if (baseShortVideoContext != null && (editPermissionModel = baseShortVideoContext.getEditPermissionModel()) != null) {
                    duetType = editPermissionModel.getDuetType();
                } else {
                    duetType = null;
                }
                if (Intrinsics.areEqual(duetType, ProfileManager.VERSION) && privacyPermissionService.isNonPublicProduction(this.shortVideoContext)) {
                    PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
                    Intrinsics.checkNotNull(context);
                    privacyPermissionService2.showPermissionAlertDialog(getFragmentManager(), privacyPermissionService2.getPermissionAlertDialogParam(context, AdvanceSettingType.DUET), new ALambdaS122S0101000_18(this, i, 3));
                    privacyPermissionService2.setShowPrivateDuetGuide(true);
                    CreativeMonitorExperiment.LJII("allow_duet_notify_show", AFLambdaS375S0000000_18.get$arr$(93));
                    return;
                }
            }
        }
        doDuetSetting(i);
    }

    public void com_ss_android_ugc_aweme_shortvideo_ui_DuetPermissionDialog__onClick$___twin___(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (C13384055n.LIZIZ(v, 500L)) {
            return;
        }
        int id = v.getId();
        if (id == R.id.u59) {
            this.dismissByScrollDown = false;
            dismiss();
            return;
        }
        if (id == R.id.u5__res_0x7f0a8a93) {
            this.dismissByScrollDown = false;
            dismissByVerticalAnimation();
            Function1<? super Boolean, Unit> function1 = this.closeBeforePanel;
            if (function1 == null) {
                return;
            }
            function1.invoke(Boolean.TRUE);
            return;
        }
        if (id == R.id.gnr) {
            if (!checkCanSelected()) {
                return;
            }
            toggleDuetSetting(0);
        } else if (id == R.id.gnq) {
            if (!checkCanSelected()) {
                return;
            }
            toggleDuetSetting(3);
        } else {
            if (id != R.id.gns || !checkCanSelected()) {
                return;
            }
            toggleDuetSetting(1);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) throws NumberFormatException {
        EditPermissionModel editPermissionModel;
        Function1<? super Boolean, Unit> function1;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.mCallDismiss = true;
        if (this.dismissByScrollDown && (function1 = this.closeBeforePanel) != null) {
            function1.invoke(Boolean.TRUE);
        }
        BaseShortVideoContext baseShortVideoContext = this.shortVideoContext;
        if (baseShortVideoContext != null && (editPermissionModel = baseShortVideoContext.getEditPermissionModel()) != null) {
            editPermissionModel.setDuetType(String.valueOf(this.mSelectedDuetPermission));
        }
        Function1<? super Boolean, Unit> function12 = this.dismissAction;
        if (function12 != null) {
            C747190TCo publishAdvanceSettingManagerProxy = PrivacyPermissionService.LIZIZ.getPublishAdvanceSettingManagerProxy();
            boolean z = false;
            if (publishAdvanceSettingManagerProxy != null && publishAdvanceSettingManagerProxy.LJ(this.shortVideoContext)) {
                z = true;
            }
            function12.invoke(Boolean.valueOf(z));
        }
        int i = this.mSelectedDuetPermission;
        if (i != 0) {
            if (i != 1) {
                if (i == 3) {
                    this.toStatus = "friends";
                }
            } else {
                this.toStatus = "private";
            }
        } else {
            this.toStatus = "public";
        }
        CreativeMonitorExperiment.LJII("allow_duet", new ALambdaS902S0100000_18(this, BuildConfig.VERSION_CODE));
    }

    public static void com_ss_android_ugc_aweme_shortvideo_ui_DuetPermissionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(DuetPermissionDialog duetPermissionDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_shortvideo_ui_DuetPermissionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(duetPermissionDialog, view);
        } else {
            OperateMonitor.onClick(view, duetPermissionDialog.getClass().getName());
            com_ss_android_ugc_aweme_shortvideo_ui_DuetPermissionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(duetPermissionDialog, view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws NumberFormatException {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f12032c);
        }
        initViews();
        initActions();
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.04qX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewFindViewById;
                try {
                    Dialog dialog2 = this.a.getDialog();
                    if (dialog2 != null && (viewFindViewById = dialog2.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this.a, 3947));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.DuetPermissionDialog$onViewCreated$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }, 500L);
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0TDy
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4) {
                        this.a.dismissByScrollDown = false;
                    }
                    return false;
                }
            });
        }
    }

    public static void com_ss_android_ugc_aweme_shortvideo_ui_DuetPermissionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(DuetPermissionDialog duetPermissionDialog, View view) {
        String simpleName;
        duetPermissionDialog.com_ss_android_ugc_aweme_shortvideo_ui_DuetPermissionDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(duetPermissionDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.due15", "com_ss_android_ugc_aweme_shortvideo_ui_DuetPermissionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b7a, viewGroup, false);
    }
}
