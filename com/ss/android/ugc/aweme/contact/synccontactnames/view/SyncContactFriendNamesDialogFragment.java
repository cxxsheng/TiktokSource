package com.ss.android.ugc.aweme.contact.synccontactnames.view;

import X.C10JY;
import X.C509110Jr8;
import Y.AObserverS268S0100000_38;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.dialog.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.contact.synccontactnames.model.FansNoticeSyncContactNameConfigSetting;
import com.ss.android.ugc.aweme.contact.synccontactnames.model.SyncContactFriendNamesModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserLiteStruct;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1023S0100000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS975S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SyncContactFriendNamesDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public SyncContactFriendNamesDialogAdapter adapter;
    public DuxTextView countTv;
    public Function0<Unit> dismissCell;
    public boolean isSyncingContactNames;
    public SyncContactFriendNamesModel model;
    public RecyclerView recyclerView;
    public Function1<? super List<String>, Unit> removeExcludeUserIds;
    public DuxTextView selectStateTv;
    public DuxTextView syncBtnTv;
    public DuxTextView titleTv;
    public LiveData<List<UserLiteStruct>> userListLiveData;
    public final C10JY selectHelper = new C10JY();
    public String enterFrom = "";
    public final Lazy loadingDialog$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 167));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/contact/synccontactnames/view/SyncContactFriendNamesDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SyncContactFriendNamesDialogFragment";
    }

    public final Function0<Unit> getDismissCell() {
        return this.dismissCell;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final SyncContactFriendNamesModel getModel() {
        return this.model;
    }

    public final Function1<List<String>, Unit> getRemoveExcludeUserIds() {
        return this.removeExcludeUserIds;
    }

    public final LiveData<List<UserLiteStruct>> getUserListLiveData() {
        return this.userListLiveData;
    }

    private final DoubleBallLoadingDialog getLoadingDialog() {
        return (DoubleBallLoadingDialog) this.loadingDialog$delegate.getValue();
    }

    private final void observeSelectState() {
        this.selectHelper.LIZ.observe(this, new AObserverS268S0100000_38(this, 1));
    }

    private final void mobDialogShow() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("contacts_remark_sync_layer", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action_type", "show")), "com.ss.android.ugc.aweme.contact.synccontactnames.view.SyncContactFriendNamesDialogFragment", "com.ss.android.ugc.aweme.contact.synccontactnames.view.SyncContactFriendNamesDialogFragment", "mobDialogShow", "()V", "0");
    }

    private final void setDismissWhenHide() {
        View viewFindViewById;
        BottomSheetBehavior bottomSheetBehaviorFrom;
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById)) != null) {
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.10JZ
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View p0, int i) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (i == 5) {
                        this.LIZ.dismissAllowingStateLoss();
                    }
                }
            });
        }
    }

    private final void mobCancelSelectAll() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("contacts_remark_sync_layer", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("action_type", "click"), TuplesKt.to("action_status", "cancel_select_all")), "com.ss.android.ugc.aweme.contact.synccontactnames.view.SyncContactFriendNamesDialogFragment", "com.ss.android.ugc.aweme.contact.synccontactnames.view.SyncContactFriendNamesDialogFragment", "mobCancelSelectAll", "()V", "0");
    }

    private final void showLoading() {
        DoubleBallLoadingDialog loadingDialog;
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            if (activity != null && activity.isFinishing()) {
                return;
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && activity2.isDestroyed()) {
                return;
            }
            DoubleBallLoadingDialog loadingDialog2 = getLoadingDialog();
            if ((loadingDialog2 != null && loadingDialog2.isShowing()) || (loadingDialog = getLoadingDialog()) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(loadingDialog);
        }
    }

    public final void dismissLoading() {
        DoubleBallLoadingDialog loadingDialog;
        DoubleBallLoadingDialog loadingDialog2;
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            if (activity != null && activity.isFinishing()) {
                return;
            }
            FragmentActivity activity2 = getActivity();
            if ((activity2 != null && activity2.isDestroyed()) || (loadingDialog = getLoadingDialog()) == null || !loadingDialog.isShowing() || (loadingDialog2 = getLoadingDialog()) == null) {
                return;
            }
            loadingDialog2.dismiss();
        }
    }

    public final void setCountInfo() {
        int size;
        List<UserLiteStruct> value;
        try {
            LiveData<List<UserLiteStruct>> liveData = this.userListLiveData;
            if (liveData != null && (value = liveData.getValue()) != null) {
                size = value.size();
            } else {
                size = 0;
            }
            DuxTextView duxTextView = this.countTv;
            if (duxTextView != null) {
                duxTextView.setText(getResources().getString(R.string.__res_0x7f111ec7, Integer.valueOf(size)));
            }
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con21.syn.v.syn2", "secoui", "java/lang/NullPointerException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public final void syncContactNames() {
        List<UserLiteStruct> listEmptyList;
        Set<String> set = CollectionsKt___CollectionsKt.toSet(this.selectHelper.LIZIZ);
        if (set.isEmpty() || this.isSyncingContactNames) {
            return;
        }
        this.isSyncingContactNames = true;
        showLoading();
        SyncContactFriendNamesModel syncContactFriendNamesModel = this.model;
        if (syncContactFriendNamesModel != null) {
            LiveData<List<UserLiteStruct>> liveData = this.userListLiveData;
            if (liveData == null || (listEmptyList = liveData.getValue()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            syncContactFriendNamesModel.LIZJ(set, listEmptyList, this.enterFrom, new ALambdaS1023S0100000_38(this, 3));
        }
        mobSyncBtnClick(set);
    }

    private final void setPeekHeight() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams3;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        double screenHeight = ScreenUtils.getScreenHeight(getActivity()) * 0.73d;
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
            bottomSheetBehavior.setPeekHeight((int) screenHeight);
            bottomSheetBehavior.setHideable(true);
        }
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) screenHeight;
        }
        View view3 = getView();
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.dsy)) != null && (layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams3.height = (int) screenHeight;
        }
    }

    public final void handleSelectAllOrCancelSelectAll() {
        boolean z;
        ArrayList arrayList;
        List<UserLiteStruct> value;
        C10JY c10jy = this.selectHelper;
        if (c10jy.LIZIZ.size() == c10jy.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C10JY c10jy2 = this.selectHelper;
            c10jy2.LIZIZ.clear();
            c10jy2.LIZ.postValue(null);
            mobCancelSelectAll();
        } else {
            LiveData<List<UserLiteStruct>> liveData = this.userListLiveData;
            if (liveData != null && (value = liveData.getValue()) != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    String uid = ((User) it.next()).getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    arrayList.add(uid);
                }
            } else {
                arrayList = null;
            }
            C10JY c10jy3 = this.selectHelper;
            c10jy3.LIZIZ.clear();
            Set<String> set = c10jy3.LIZIZ;
            Collection collectionEmptyList = arrayList;
            if (arrayList == null) {
                collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            set.addAll(collectionEmptyList);
            c10jy3.LIZ.postValue(null);
        }
        SyncContactFriendNamesDialogAdapter syncContactFriendNamesDialogAdapter = this.adapter;
        if (syncContactFriendNamesDialogAdapter != null) {
            syncContactFriendNamesDialogAdapter.notifyDataSetChanged();
        }
    }

    public final void setSyncButtonStyle() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        try {
            int size = this.selectHelper.LIZIZ.size();
            if (size > 0) {
                DuxTextView duxTextView = this.syncBtnTv;
                if (duxTextView != null) {
                    duxTextView.setEnabled(true);
                }
                DuxTextView duxTextView2 = this.syncBtnTv;
                if (duxTextView2 != null) {
                    duxTextView2.setBackgroundResource(R.drawable.__res_0x7f08528f);
                }
                DuxTextView duxTextView3 = this.syncBtnTv;
                if (duxTextView3 != null) {
                    duxTextView3.setTextColor(-1);
                }
                DuxTextView duxTextView4 = this.syncBtnTv;
                if (duxTextView4 != null) {
                    duxTextView4.setText(getResources().getString(R.string.__res_0x7f111ec9, Integer.valueOf(size)));
                    return;
                }
                return;
            }
            DuxTextView duxTextView5 = this.syncBtnTv;
            if (duxTextView5 != null) {
                duxTextView5.setEnabled(false);
            }
            DuxTextView duxTextView6 = this.syncBtnTv;
            if (duxTextView6 != null) {
                duxTextView6.setBackgroundResource(R.drawable.__res_0x7f085c13);
            }
            DuxTextView duxTextView7 = this.syncBtnTv;
            if (duxTextView7 != null) {
                duxTextView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060096));
            }
            DuxTextView duxTextView8 = this.syncBtnTv;
            if (duxTextView8 != null) {
                duxTextView8.setText(getResources().getString(R.string.__res_0x7f111ec8));
            }
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con21.syn.v.syn2", "sesybutsty", "java/lang/NullPointerException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public final void setDismissCell(Function0<Unit> function0) {
        this.dismissCell = function0;
    }

    public final void setModel(SyncContactFriendNamesModel syncContactFriendNamesModel) {
        this.model = syncContactFriendNamesModel;
    }

    public final void setRemoveExcludeUserIds(Function1<? super List<String>, Unit> function1) {
        this.removeExcludeUserIds = function1;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120708);
        if (bundle != null) {
            dismissAllowingStateLoss();
        }
    }

    public final String getStringById(int i) throws Resources.NotFoundException {
        try {
            String string = getResources().getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con21.syn.v.syn2", "gstrbid", "java/lang/NullPointerException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            return "";
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        setTransparentStatusBar(dialogOnCreateDialog.getWindow());
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public final void setUserListLiveData(LiveData<List<UserLiteStruct>> liveData) {
        if (!Intrinsics.areEqual(this.userListLiveData, liveData)) {
            this.userListLiveData = liveData;
            if (liveData != null) {
                liveData.observe(this, new C509110Jr8(new ALambdaS922S0100000_38(this, 259)));
            }
        }
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        }
    }

    private final void mobSyncBtnClick(Set<String> set) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("contacts_remark_sync_layer", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("action_type", "click"), TuplesKt.to("action_status", SyncSampleEntry.TYPE), TuplesKt.to("user_id_list", CollectionsKt___CollectionsKt.joinToString$default(set, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null))), "com.ss.android.ugc.aweme.contact.synccontactnames.view.SyncContactFriendNamesDialogFragment", "com.ss.android.ugc.aweme.contact.synccontactnames.view.SyncContactFriendNamesDialogFragment", "mobSyncBtnClick", "(Ljava/util/Set;)V", "0");
    }

    private final void initViews(View view) {
        List<UserLiteStruct> value;
        this.titleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        this.countTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2lc_res_0x7f0ab9d7);
        this.selectStateTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2lh_res_0x7f0ab9dc);
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.spn);
        this.syncBtnTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_button);
        DuxTextView duxTextView = this.titleTv;
        if (duxTextView != null) {
            duxTextView.setText(FansNoticeSyncContactNameConfigSetting.LIZ().LIZJ());
        }
        setCountInfo();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS922S0100000_38(this, 255));
        }
        observeSelectState();
        DuxTextView duxTextView2 = this.selectStateTv;
        if (duxTextView2 != null) {
            duxTextView2.setText(getStringById(R.string.__res_0x7f111ec5));
        }
        DuxTextView duxTextView3 = this.selectStateTv;
        if (duxTextView3 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxTextView3, new ALambdaS922S0100000_38(this, 256));
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new WrapLinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            SyncContactFriendNamesDialogAdapter syncContactFriendNamesDialogAdapter = new SyncContactFriendNamesDialogAdapter();
            syncContactFriendNamesDialogAdapter.a = new ALambdaS922S0100000_38(this, 257);
            syncContactFriendNamesDialogAdapter.b = new ALambdaS975S0100000_38(this, 10);
            LiveData<List<UserLiteStruct>> liveData = this.userListLiveData;
            if (liveData != null) {
                value = liveData.getValue();
            } else {
                value = null;
            }
            syncContactFriendNamesDialogAdapter.LLLLIL(value);
            this.adapter = syncContactFriendNamesDialogAdapter;
            recyclerView2.setAdapter(syncContactFriendNamesDialogAdapter);
        }
        setSyncButtonStyle();
        DuxTextView duxTextView4 = this.syncBtnTv;
        if (duxTextView4 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxTextView4, new ALambdaS922S0100000_38(this, 258));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setDismissWhenHide();
        setPeekHeight();
        initViews(view);
        mobDialogShow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a9e, viewGroup, false);
    }
}
