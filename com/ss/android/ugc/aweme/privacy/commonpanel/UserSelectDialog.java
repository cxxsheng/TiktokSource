package com.ss.android.ugc.aweme.privacy.commonpanel;

import X.C1DA9;
import X.C1DC1;
import X.C1DC3;
import X.C1DC4;
import X.C2256591DDy;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS183S0100000_48;
import Y.AObjectS97S0200000_48;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.experminent.PermissionPanelPCEntranceExperiment;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.privacy.model.UserSelectCallBack;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class UserSelectDialog extends BottomSheetDialogFragment implements InterfaceC2256481DDn, C1DC3 {
    public static final C1DA9 Companion = new C1DA9();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public CommonPanelParams commonPanelParams;
    public int peekHeight;
    public UserSelectFragment userSelectFragment;
    public UserSelectSearchFragment userSelectSearchFragment;
    public C1DC4 userSelectViewModel;

    @JvmStatic
    public static final C1DC3 show(FragmentManager fragmentManager, CommonPanelParams commonPanelParams) {
        Companion.getClass();
        return C1DA9.LIZ(fragmentManager, commonPanelParams);
    }

    public DialogFragment asDialogFragment() {
        return this;
    }

    private final void initFragment() {
        showListFragment();
    }

    public final CommonPanelParams getCommonPanelParams() {
        return this.commonPanelParams;
    }

    private final int getPeekHeight() {
        return getPanelHeight();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final boolean hasBottomEntrance() {
        if (isVideoConsumerScene() && PermissionPanelPCEntranceExperiment.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.klx);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
    }

    public final void resetEditText() {
        _$_findCachedViewById(R.id.w8m).clearFocus();
        hideSoftKeyboard();
    }

    private final int getPanelHeight() {
        float f;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (hasBottomEntrance()) {
            f = 562.0f;
        } else {
            f = 547.0f;
        }
        return DimensUtilKt.dp2Px(applicationContext, f);
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.__res_0x7f060123, false, null, null, false, false, false, false, false, false, 4094);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View view;
        super.onStart();
        setPeekHeight();
        View view2 = getView();
        Object parent = null;
        if (view2 != null) {
            parent = view2.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            view.setBackgroundColor(0);
        }
    }

    private final boolean isVideoConsumerScene() {
        CommonPanelParams commonPanelParams = this.commonPanelParams;
        if (commonPanelParams != null && commonPanelParams.getEnterFrom() == 2) {
            return true;
        }
        CommonPanelParams commonPanelParams2 = this.commonPanelParams;
        if (commonPanelParams2 != null && commonPanelParams2.getEnterFrom() == 3) {
            return true;
        }
        CommonPanelParams commonPanelParams3 = this.commonPanelParams;
        if (commonPanelParams3 != null && commonPanelParams3.getEnterFrom() == 4) {
            return true;
        }
        return false;
    }

    public final void hideSoftKeyboard() {
        InputMethodManager inputMethodManager;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        Object systemService = null;
        if (currentActivity != null) {
            systemService = currentActivity.getSystemService("input_method");
        }
        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
            inputMethodManager.hideSoftInputFromWindow(_$_findCachedViewById(R.id.w8m).getWindowToken(), 0);
        }
    }

    public final void showListFragment() {
        UserSelectFragment userSelectFragment;
        MutableLiveData<String> mutableLiveData;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("list_fragment");
        if (!(fragmentFindFragmentByTag instanceof UserSelectFragment) || (userSelectFragment = (UserSelectFragment) fragmentFindFragmentByTag) == null) {
            userSelectFragment = new UserSelectFragment();
            userSelectFragment.setArguments(new Bundle());
        }
        this.userSelectFragment = userSelectFragment;
        userSelectFragment.f = this.commonPanelParams;
        showOrReplaceFragment(userSelectFragment, "list_fragment");
        C1DC4 c1dc4 = this.userSelectViewModel;
        if (c1dc4 != null && (mutableLiveData = c1dc4.h) != null) {
            mutableLiveData.setValue("list_fragment");
        }
    }

    public final void showSearchFragment() {
        UserSelectSearchFragment userSelectSearchFragment;
        MutableLiveData<String> mutableLiveData;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("search_fragment");
        if (!(fragmentFindFragmentByTag instanceof UserSelectSearchFragment) || (userSelectSearchFragment = (UserSelectSearchFragment) fragmentFindFragmentByTag) == null) {
            userSelectSearchFragment = new UserSelectSearchFragment();
        }
        this.userSelectSearchFragment = userSelectSearchFragment;
        userSelectSearchFragment.f = this.commonPanelParams;
        showOrReplaceFragment(userSelectSearchFragment, "search_fragment");
        C1DC4 c1dc4 = this.userSelectViewModel;
        if (c1dc4 != null && (mutableLiveData = c1dc4.h) != null) {
            mutableLiveData.setValue("search_fragment");
        }
    }

    private final void initViewModel() {
        C1DC4 c1dc4;
        MutableLiveData<Unit> mutableLiveData;
        CommonPanelParams commonPanelParams = this.commonPanelParams;
        if (commonPanelParams != null) {
            c1dc4 = (C1DC4) ViewModelProviders.of(this, new C1DC1(commonPanelParams)).get(C1DC4.class);
        } else {
            c1dc4 = null;
        }
        this.userSelectViewModel = c1dc4;
        if (c1dc4 != null) {
            c1dc4.j.observe(this, new AObjectS183S0100000_48(this, 62));
            c1dc4.f4687m.observe(this, new AObjectS97S0200000_48(this, c1dc4, 0));
        }
        C1DC4 c1dc42 = this.userSelectViewModel;
        if (c1dc42 != null && (mutableLiveData = c1dc42.n) != null) {
            mutableLiveData.observe(this, new AObjectS183S0100000_48(this, 63));
        }
    }

    private final void initViews() {
        String title;
        TextView textView = (TextView) _$_findCachedViewById(R.id.yci);
        CommonPanelParams commonPanelParams = this.commonPanelParams;
        if (commonPanelParams != null) {
            title = commonPanelParams.getTitle();
        } else {
            title = null;
        }
        textView.setText(title);
        ((TextView) _$_findCachedViewById(R.id.w8m)).addTextChangedListener(new TextWatcher() { // from class: X.1DC0
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                MutableLiveData<String> mutableLiveData;
                if (!TextUtils.isEmpty(String.valueOf(editable))) {
                    this.a.showSearchFragment();
                    C1DC4 c1dc4 = this.a.userSelectViewModel;
                    if (c1dc4 != null && (mutableLiveData = c1dc4.l) != null) {
                        mutableLiveData.setValue(String.valueOf(editable));
                        return;
                    }
                    return;
                }
                this.a.showListFragment();
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
                if (!TextUtils.isEmpty(s) && this.a._$_findCachedViewById(R.id.dtd).getVisibility() == 8) {
                    ((ImageView) this.a._$_findCachedViewById(R.id.dtd)).setVisibility(0);
                } else {
                    if (!TextUtils.isEmpty(s) || this.a._$_findCachedViewById(R.id.dtd).getVisibility() != 0) {
                        return;
                    }
                    ((ImageView) this.a._$_findCachedViewById(R.id.dtd)).setVisibility(8);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.dtd), new ACListenerS40S0100000_2(this, 3449));
        _$_findCachedViewById(R.id.w8m).setOnKeyListener(new View.OnKeyListener() { // from class: X.1DC2
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (i == 66) {
                    this.a.resetEditText();
                    return true;
                }
                return false;
            }
        });
    }

    public final void setPeekHeight() {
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
            bottomSheetBehavior.setPeekHeight(getPeekHeight());
        }
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = getPeekHeight();
        }
    }

    public final void setCommonPanelParams(CommonPanelParams commonPanelParams) {
        this.commonPanelParams = commonPanelParams;
        setPeekHeight();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12078e);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        UserSelectCallBack userSelectCallBack;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        CommonPanelParams commonPanelParams = this.commonPanelParams;
        if (commonPanelParams != null && (userSelectCallBack = commonPanelParams.getUserSelectCallBack()) != null) {
            userSelectCallBack.onDismiss();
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

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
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

    private final void hideFragment(FragmentTransaction fragmentTransaction, Fragment fragment) {
        if (fragment != null) {
            fragmentTransaction.hide(fragment);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViewModel();
        initFragment();
        initViews();
    }

    private final void showOrReplaceFragment(Fragment fragment, String str) {
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (Intrinsics.areEqual(str, "list_fragment")) {
            hideFragment(fragmentTransactionBeginTransaction, this.userSelectSearchFragment);
            if (fragment.isAdded()) {
                fragmentTransactionBeginTransaction.show(fragment);
            } else {
                fragmentTransactionBeginTransaction.add(R.id.hkp, fragment, str);
            }
        } else if (Intrinsics.areEqual(str, "search_fragment")) {
            hideFragment(fragmentTransactionBeginTransaction, this.userSelectFragment);
            if (fragment.isAdded()) {
                fragmentTransactionBeginTransaction.show(fragment);
            } else {
                fragmentTransactionBeginTransaction.add(R.id.hkp, fragment, str);
            }
        }
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d10cd, viewGroup, false);
    }
}
