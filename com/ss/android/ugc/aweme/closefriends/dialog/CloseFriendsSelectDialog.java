package com.ss.android.ugc.aweme.closefriends.dialog;

import X.C1069780dpt;
import X.C1080120e6Z;
import X.C1121080fAd;
import X.C117Y;
import X.C117Z;
import X.C194903117a;
import X.C194905117c;
import X.C194907117e;
import X.C194909117g;
import X.C194911117i;
import X.C507990JpK;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.closefriends.dialog.vm.CFSelectPanelCombineViewModel;
import com.ss.android.ugc.aweme.closefriends.dialog.vm.CFSelectPanelFirstViewModel;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CloseFriendsSelectDialog extends BottomSheetDialogFragment {
    public static final C194911117i Companion = new Object() { // from class: X.117i
    };
    public CFSelectPanelFirstViewModel cfFirstFragmentVM;
    public C117Z cfFirstListFragment;
    public C194905117c cfSearchFragment;
    public C194903117a cfSearchFragmentVM;
    public CFSelectPanelCombineViewModel cfSelectPanelCombineViewModel;
    public C117Y cfSelectPanelParams;
    public String dialogEventType = "cf_invite_dialog";
    public DuxTextView subTitleTextView;
    public DuxImageView titleIcon;
    public DuxTextView titleTextView;

    private final void fetchData() {
        CFSelectPanelCombineViewModel cFSelectPanelCombineViewModel = this.cfSelectPanelCombineViewModel;
        if (cFSelectPanelCombineViewModel != null) {
            cFSelectPanelCombineViewModel.Yk1();
        }
    }

    private final void observeAfterBtn() {
        MutableLiveData mutableLiveData;
        CFSelectPanelCombineViewModel cFSelectPanelCombineViewModel = this.cfSelectPanelCombineViewModel;
        if (cFSelectPanelCombineViewModel != null && (mutableLiveData = cFSelectPanelCombineViewModel.s) != null) {
            mutableLiveData.observe(this, new C507990JpK(new ALambdaS922S0100000_38(this, 167)));
        }
    }

    private final void observeExitFirst() {
        MutableLiveData mutableLiveData;
        CFSelectPanelFirstViewModel cFSelectPanelFirstViewModel = this.cfFirstFragmentVM;
        if (cFSelectPanelFirstViewModel != null && (mutableLiveData = cFSelectPanelFirstViewModel.h) != null) {
            mutableLiveData.observe(this, new C507990JpK(new ALambdaS922S0100000_38(this, 168)));
        }
    }

    private final void observeExitSearch() {
        MutableLiveData mutableLiveData;
        C194903117a c194903117a = this.cfSearchFragmentVM;
        if (c194903117a != null && (mutableLiveData = c194903117a.d) != null) {
            mutableLiveData.observe(this, new C507990JpK(new ALambdaS922S0100000_38(this, 169)));
        }
    }

    private final void observeSelectOption() {
        MutableLiveData mutableLiveData;
        CFSelectPanelCombineViewModel cFSelectPanelCombineViewModel = this.cfSelectPanelCombineViewModel;
        if (cFSelectPanelCombineViewModel != null && (mutableLiveData = cFSelectPanelCombineViewModel.r) != null) {
            mutableLiveData.observe(this, new C507990JpK(new ALambdaS922S0100000_38(this, 170)));
        }
    }

    private final void observeShowingFragment() {
        MutableLiveData mutableLiveData;
        CFSelectPanelCombineViewModel cFSelectPanelCombineViewModel = this.cfSelectPanelCombineViewModel;
        if (cFSelectPanelCombineViewModel != null && (mutableLiveData = cFSelectPanelCombineViewModel.o) != null) {
            mutableLiveData.observe(this, new C507990JpK(new ALambdaS922S0100000_38(this, 171)));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View view;
        super.onStart();
        View view2 = getView();
        Object parent = null;
        if (view2 != null) {
            parent = view2.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            view.setBackgroundColor(0);
        }
    }

    private final BottomSheetBehavior<View> getBottomSheetBehavior() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.Behavior behavior;
        CoordinatorLayout.LayoutParams layoutParams2;
        View view;
        View view2 = getView();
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
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        } else {
            behavior = null;
        }
        if (!(behavior instanceof BottomSheetBehavior)) {
            return null;
        }
        return (BottomSheetBehavior) behavior;
    }

    private final void initViewModel() {
        this.cfSelectPanelCombineViewModel = C1069780dpt.LIZ(this);
        this.cfFirstFragmentVM = C194907117e.LIZ(this);
        this.cfSearchFragmentVM = C194909117g.LIZ(this);
        observeSelectOption();
        observeAfterBtn();
        observeExitSearch();
        observeExitFirst();
        observeShowingFragment();
    }

    public final void showFirstFragment() {
        C117Z c117z;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("cf_panel_first_list_fragment");
        if (!(fragmentFindFragmentByTag instanceof C117Z) || (c117z = (C117Z) fragmentFindFragmentByTag) == null) {
            C117Y c117y = this.cfSelectPanelParams;
            c117z = new C117Z();
            c117z.c = c117y;
        }
        this.cfFirstListFragment = c117z;
        showObjectFragment(c117z, "cf_panel_first_list_fragment");
    }

    public final void showSearchFragment() {
        C194905117c c194905117c;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("cf_panel_search_fragment");
        if (!(fragmentFindFragmentByTag instanceof C194905117c) || (c194905117c = (C194905117c) fragmentFindFragmentByTag) == null) {
            C117Y c117y = this.cfSelectPanelParams;
            c194905117c = new C194905117c();
            c194905117c.c = c117y;
        }
        this.cfSearchFragment = c194905117c;
        showObjectFragment(c194905117c, "cf_panel_search_fragment");
    }

    private final void mobShow() {
        CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig;
        String mobEnterFrom;
        C117Y c117y = this.cfSelectPanelParams;
        String momentPreviousPage = null;
        if (c117y != null) {
            closeFriendsInviteDialogConfig = c117y.LIZLLL;
        } else {
            closeFriendsInviteDialogConfig = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (closeFriendsInviteDialogConfig == null || (mobEnterFrom = closeFriendsInviteDialogConfig.getMobEnterFrom()) == null) {
            mobEnterFrom = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", mobEnterFrom);
        if (closeFriendsInviteDialogConfig != null) {
            momentPreviousPage = closeFriendsInviteDialogConfig.getMomentPreviousPage();
        }
        if (momentPreviousPage != null) {
            eventMapBuilderNewBuilder.appendParam("previous_page", closeFriendsInviteDialogConfig.getMomentPreviousPage());
        } else if (closeFriendsInviteDialogConfig != null) {
            if (closeFriendsInviteDialogConfig.isClickTopIcon()) {
                eventMapBuilderNewBuilder.appendParam("previous_page", "moment_page_add_friend");
            } else if (closeFriendsInviteDialogConfig.isFromCamera()) {
                eventMapBuilderNewBuilder.appendParam("previous_page", "moment_camera_post_page");
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_choose_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.dialog.utils.CFSelectPanelMob", "com.ss.android.ugc.aweme.closefriends.dialog.utils.CFSelectPanelMob", "mobCloseFriendsPopupShow", "(Lcom/ss/android/ugc/aweme/closefriends/relation/CloseFriendsInviteDialogConfig;)V", "0");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1207e4);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        EventBusWrapper.post(new C1121080fAd(false, this.dialogEventType));
    }

    private final void initView(View view) {
        String str;
        this.titleTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b_res_0x7f0a1995);
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_8);
        this.titleIcon = duxImageView;
        if (duxImageView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxImageView, new ALambdaS922S0100000_38(this, 166));
        }
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_a_res_0x7f0a1994);
        this.subTitleTextView = duxTextView;
        if (duxTextView != null) {
            C117Y c117y = this.cfSelectPanelParams;
            if (c117y != null) {
                str = c117y.LJ;
            } else {
                str = null;
            }
            duxTextView.setText(str);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        EventBusWrapper.post(new C1121080fAd(true, this.dialogEventType));
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0LkK
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Object parent;
                ViewGroup.LayoutParams layoutParams;
                BottomSheetBehavior bottomSheetBehavior;
                CoordinatorLayout.LayoutParams layoutParams2;
                View view;
                View view2 = this.a.getView();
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
                if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
                    behavior = layoutParams2.getBehavior();
                }
                if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
                    bottomSheetBehavior.setHideable(true);
                    bottomSheetBehavior.setState(3);
                }
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        return dialogOnCreateDialog;
    }

    public final void setPeekHeight(boolean z) {
        double screenHeight;
        double d;
        Object parent;
        ViewParent parent2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view;
        if (z) {
            screenHeight = ScreenUtils.getScreenHeight(getContext());
            d = 0.73d;
        } else {
            screenHeight = ScreenUtils.getScreenHeight(getContext());
            d = 0.9d;
        }
        int i = (int) (screenHeight * d);
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setPeekHeight(i);
            View view2 = getView();
            ViewGroup.LayoutParams layoutParams = null;
            if (view2 != null) {
                parent = view2.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof View) && (view = (View) parent) != null) {
                layoutParams = view.getLayoutParams();
            }
            if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.height = i;
            }
            View view3 = getView();
            if (view3 != null && (parent2 = view3.getParent()) != null) {
                parent2.requestLayout();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        initViewModel();
        setPeekHeight(true);
        fetchData();
        showFirstFragment();
        mobShow();
    }

    private final void showObjectFragment(Fragment fragment, String showingFragmentTag) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseFriendsSelectDialog, show object fragment in dialog -> ");
        sb.append(showingFragmentTag);
        C1080120e6Z.LIZ(StringBuilderCache.release(sb));
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (Intrinsics.areEqual(showingFragmentTag, "cf_panel_first_list_fragment")) {
            C194905117c c194905117c = this.cfSearchFragment;
            if (c194905117c != null) {
                fragmentTransactionBeginTransaction.hide(c194905117c);
            }
            if (fragment.isAdded()) {
                fragmentTransactionBeginTransaction.show(fragment);
            } else {
                fragmentTransactionBeginTransaction.add(R.id.c_7, fragment, showingFragmentTag);
            }
        } else if (Intrinsics.areEqual(showingFragmentTag, "cf_panel_search_fragment")) {
            C117Z c117z = this.cfFirstListFragment;
            if (c117z != null) {
                fragmentTransactionBeginTransaction.hide(c117z);
            }
            if (fragment.isAdded()) {
                fragmentTransactionBeginTransaction.show(fragment);
            } else {
                fragmentTransactionBeginTransaction.add(R.id.c_7, fragment, showingFragmentTag);
            }
        }
        fragmentTransactionBeginTransaction.commit();
        CFSelectPanelCombineViewModel cFSelectPanelCombineViewModel = this.cfSelectPanelCombineViewModel;
        if (cFSelectPanelCombineViewModel != null) {
            Intrinsics.checkNotNullParameter(showingFragmentTag, "showingFragmentTag");
            if (!Intrinsics.areEqual(cFSelectPanelCombineViewModel.b.getValue(), showingFragmentTag)) {
                cFSelectPanelCombineViewModel.b.setValue(showingFragmentTag);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12e9, viewGroup, false);
    }
}
