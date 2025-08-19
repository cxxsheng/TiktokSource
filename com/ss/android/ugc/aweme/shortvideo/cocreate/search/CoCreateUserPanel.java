package com.ss.android.ugc.aweme.shortvideo.cocreate.search;

import X.C0XDY;
import X.C1322904zo;
import X.C1EDE;
import X.C1EFX;
import X.C1EFY;
import X.C2282381EFd;
import X.C430450GnY;
import X.C430970GoO;
import X.C831970Wdc;
import X.InterfaceC2244531CmO;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.search.CoCreateUserPanel;
import com.ss.android.ugc.aweme.shortvideo.cocreate.ui.CoCreateLockNestedScrollLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@Deprecated(message = "实验观测,不再迭代!. 请使用 CoCreateUserPanelV2 替代,实验后此方法下线")
/* loaded from: classes46.dex */
public final class CoCreateUserPanel extends DuxBasicPanelFragment {
    public static final C1EFY Companion = new C1EFY();
    public C1EDE bottomSheetBehaviorCallback;
    public InterfaceC2244531CmO checker;
    public CommonPanelParams commonPanelParams;
    public CoCreateMobParam mobParam;
    public boolean showingKeyboard;
    public CoCreateSearchFragment userSearchFragment;
    public C1EFX userSelectFragment;
    public C430450GnY userViewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public C2282381EFd keyboardVisibilityListener = new C0XDY() { // from class: X.1EFd
        @Override // X.C0XDY
        public final void onHide() {
            CoCreateUserPanel coCreateUserPanel = this.LIZ;
            coCreateUserPanel.showingKeyboard = false;
            ((CoCreateLockNestedScrollLayout) coCreateUserPanel._$_findCachedViewById(R.id.r3d)).a = false;
        }

        @Override // X.C0XDY
        public final void onShow() {
            CoCreateUserPanel coCreateUserPanel = this.LIZ;
            coCreateUserPanel.showingKeyboard = true;
            ((CoCreateLockNestedScrollLayout) coCreateUserPanel._$_findCachedViewById(R.id.r3d)).a = true;
        }
    };

    @JvmStatic
    public static final CoCreateUserPanel show(FragmentManager fragmentManager, CommonPanelParams commonPanelParams, InterfaceC2244531CmO interfaceC2244531CmO, CoCreateMobParam coCreateMobParam) {
        Companion.getClass();
        return C1EFY.LIZ(fragmentManager, commonPanelParams, interfaceC2244531CmO, coCreateMobParam);
    }

    private final void initFragment() {
        showListFragment();
    }

    public final InterfaceC2244531CmO getChecker() {
        return this.checker;
    }

    public final CommonPanelParams getCommonPanelParams() {
        return this.commonPanelParams;
    }

    public final CoCreateMobParam getMobParam() {
        return this.mobParam;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        releaseKeyboardTouchHandler();
        _$_clearFindViewByIdCache();
    }

    private final void initKeyboardTouchHandler() {
        BottomSheetDialog bottomSheetDialog;
        Dialog dialog = getDialog();
        final BottomSheetBehavior<FrameLayout> behavior = null;
        if ((dialog instanceof BottomSheetDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog) != null) {
            behavior = bottomSheetDialog.getBehavior();
        }
        C1EDE c1ede = new C1EDE() { // from class: X.1EFc
            @Override // X.C1EDE
            public final void LIZJ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.C1EDE
            public final void LIZLLL(View bottomSheet, int i) {
                BottomSheetBehavior<FrameLayout> bottomSheetBehavior;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i != 1) {
                    if (i == 3) {
                        ((CoCreateLockNestedScrollLayout) this.a._$_findCachedViewById(R.id.r3d)).setParentDragging(false);
                    }
                } else {
                    if (this.a.showingKeyboard && (bottomSheetBehavior = behavior) != null) {
                        bottomSheetBehavior.setState(3);
                    }
                    ((CoCreateLockNestedScrollLayout) this.a._$_findCachedViewById(R.id.r3d)).setParentDragging(true);
                }
            }
        };
        if (behavior != null) {
            behavior.LJFF(c1ede);
        }
        this.bottomSheetBehaviorCallback = c1ede;
    }

    private final void releaseKeyboardTouchHandler() {
        BottomSheetDialog bottomSheetDialog;
        Dialog dialog = getDialog();
        BottomSheetBehavior<FrameLayout> behavior = null;
        if ((dialog instanceof BottomSheetDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog) != null) {
            behavior = bottomSheetDialog.getBehavior();
        }
        C1EDE c1ede = this.bottomSheetBehaviorCallback;
        if (c1ede != null && behavior != null) {
            behavior.A.remove(c1ede);
        }
    }

    public final void resetEditText() {
        ((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).getDuxInputView().clearFocus();
        KeyboardUtils.dismissKeyboard(((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).getDuxInputView());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onResume();
        this.showingKeyboard = false;
        ((CoCreateLockNestedScrollLayout) _$_findCachedViewById(R.id.r3d)).a = false;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            KeyboardUtils.LIZ(this, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, this.keyboardVisibilityListener);
        }
    }

    public final void showListFragment() {
        C1EFX c1efx;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("list_fragment");
        if (!(fragmentFindFragmentByTag instanceof C1EFX) || (c1efx = (C1EFX) fragmentFindFragmentByTag) == null) {
            c1efx = new C1EFX();
        }
        this.userSelectFragment = c1efx;
        c1efx.c = this.commonPanelParams;
        showOrReplaceFragment("list_fragment");
    }

    public final void showSearchFragment() {
        CoCreateSearchFragment coCreateSearchFragment;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("search_fragment");
        if (!(fragmentFindFragmentByTag instanceof CoCreateSearchFragment) || (coCreateSearchFragment = (CoCreateSearchFragment) fragmentFindFragmentByTag) == null) {
            coCreateSearchFragment = new CoCreateSearchFragment();
        }
        this.userSearchFragment = coCreateSearchFragment;
        coCreateSearchFragment.g = this.commonPanelParams;
        coCreateSearchFragment.d = this.checker;
        coCreateSearchFragment.h = this.mobParam;
        showOrReplaceFragment("search_fragment");
    }

    private final void initViewModel() {
        C430450GnY c430450GnY;
        MutableLiveData<Unit> mutableLiveData;
        CommonPanelParams commonPanelParams = this.commonPanelParams;
        if (commonPanelParams != null) {
            c430450GnY = (C430450GnY) ViewModelProviders.of(this, new C430970GoO(commonPanelParams)).get(C430450GnY.class);
        } else {
            c430450GnY = null;
        }
        this.userViewModel = c430450GnY;
        if (c430450GnY != null) {
            c430450GnY.f.observe(this, new C1322904zo(new ALambdaS520S0200000_48(c430450GnY, this, 117)));
        }
        C430450GnY c430450GnY2 = this.userViewModel;
        if (c430450GnY2 != null && (mutableLiveData = c430450GnY2.h) != null) {
            mutableLiveData.observe(this, new C1322904zo(new ALambdaS933S0100000_49(this, 228)));
        }
    }

    private final void initViews() {
        DuxSearchBar duxSearchBar = (DuxSearchBar) _$_findCachedViewById(R.id.sv9);
        DuxSearchBar.Config config = duxSearchBar.getConfig();
        config.LJIILL = new TextWatcher() { // from class: X.1EFZ
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                MutableLiveData<String> mutableLiveData;
                if (!TextUtils.isEmpty(String.valueOf(editable))) {
                    this.a.showSearchFragment();
                    C430450GnY c430450GnY = this.a.userViewModel;
                    if (c430450GnY != null && (mutableLiveData = c430450GnY.g) != null) {
                        mutableLiveData.setValue(String.valueOf(editable));
                        return;
                    }
                    return;
                }
                this.a.showListFragment();
            }
        };
        config.LJIILIIL = "搜索用户昵称或抖音ID";
        config.LJI = new ACListenerS40S0100000_2(this, 3884);
        config.LJIIJ = false;
        config.LJII = false;
        duxSearchBar.E1(config);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).getDuxInputView().getIvClear(), new ACListenerS43S0100000_6(this, 577));
        ((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).getDuxInputView().getEditText().setImeOptions(3);
        ((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).getDuxInputView().getEditText().setOnKeyListener(new View.OnKeyListener() { // from class: X.1EFf
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (i == 66) {
                    this.a.resetEditText();
                    return true;
                }
                return false;
            }
        });
        showSoftKeyBoard(((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).getDuxInputView().getEditText());
        ((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).getTvSearchAction().setText("取消");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).getTvSearchAction(), new ACListenerS40S0100000_2(this, 3885));
    }

    public final void setChecker(InterfaceC2244531CmO interfaceC2244531CmO) {
        this.checker = interfaceC2244531CmO;
    }

    public final void setCommonPanelParams(CommonPanelParams commonPanelParams) {
        this.commonPanelParams = commonPanelParams;
    }

    public final void setMobParam(CoCreateMobParam coCreateMobParam) {
        this.mobParam = coCreateMobParam;
    }

    public final void showSoftKeyBoard(final View view) {
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0gH3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.requestFocus();
                KeyboardUtils.openKeyboardImplicit(view);
            }
        }, 200L);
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setAutoSwitchDayNight(true);
        setMaxPanelHeight((int) UIUtils.dip2Px(getContext(), 640.0f));
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.BGPrimary);
        setAdaptNavBarColor(true);
        setNavBarColor(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        setPanelHeader(new C831970Wdc(contextRequireContext, true));
    }

    private final void showOrReplaceFragment(String str) {
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (Intrinsics.areEqual(str, "list_fragment")) {
            hideFragment(fragmentTransactionBeginTransaction, this.userSearchFragment);
            C1EFX c1efx = this.userSelectFragment;
            if (c1efx == null) {
                return;
            }
            if (c1efx.isAdded()) {
                fragmentTransactionBeginTransaction.show(c1efx);
            } else {
                fragmentTransactionBeginTransaction.add(R.id.hkp, c1efx, str);
            }
        } else if (Intrinsics.areEqual(str, "search_fragment")) {
            hideFragment(fragmentTransactionBeginTransaction, this.userSelectFragment);
            CoCreateSearchFragment coCreateSearchFragment = this.userSearchFragment;
            if (coCreateSearchFragment == null) {
                return;
            }
            if (coCreateSearchFragment.isAdded()) {
                fragmentTransactionBeginTransaction.show(coCreateSearchFragment);
            } else {
                fragmentTransactionBeginTransaction.add(R.id.hkp, coCreateSearchFragment, str);
            }
        }
        fragmentTransactionBeginTransaction.commit();
    }

    private final void hideFragment(FragmentTransaction fragmentTransaction, Fragment fragment) {
        if (fragment != null) {
            fragmentTransaction.hide(fragment);
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViewModel();
        initFragment();
        initKeyboardTouchHandler();
        initViews();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d06d7, viewGroup);
    }
}
