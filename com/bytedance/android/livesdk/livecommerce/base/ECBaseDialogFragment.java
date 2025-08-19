package com.bytedance.android.livesdk.livecommerce.base;

import X.C20596815bv;
import X.InterfaceC20599315cK;
import X.InterfaceC20600515cW;
import X.InterfaceC20601415cf;
import X.InterfaceC828310WUo;
import Y.AObjectS141S0100000_1;
import Y.AObjectS179S0100000_42;
import Y.AObjectS203S0200000_42;
import Y.AObjectS284S0000000_28;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IFragmentDispatcher;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.dialog.ECBottomDialog;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Unit;

/* loaded from: classes38.dex */
public abstract class ECBaseDialogFragment<VM extends ViewModel> extends DialogFragment implements View.OnClickListener, InterfaceC828310WUo, InterfaceC20601415cf, SceneInterface {
    public IFragmentDispatcher dispatcher;
    public View mContentView;
    public InterfaceC20600515cW mFragmentLifecycle;
    public FrameLayout mRootLayout;
    public VM mViewModel;

    public void findViews() {
    }

    public int getAnimationType() {
        return 2;
    }

    public float getContentHeightRatio() {
        return 0.73f;
    }

    public int getDialogHeight() {
        return -1;
    }

    public InterfaceC20600515cW getFragmentLifecycle() {
        return null;
    }

    public abstract int getLayoutId();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/livecommerce/base/ECBaseDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ECBaseDialogFragment";
    }

    public int getWindowAnimationStyle() {
        return R.style.__res_0x7f120217;
    }

    public void initArgs(Bundle bundle) {
    }

    public View initRootView(View view) {
        return view;
    }

    public boolean onCloseDialog() {
        return false;
    }

    public void onLoadingData() {
    }

    public void onLoadingError() {
    }

    public void onLoadingFinish() {
    }

    public void onPermissionDenied(String str) {
    }

    public void onRestart() {
    }

    public void setFragmentLifecycle(InterfaceC20600515cW interfaceC20600515cW) {
    }

    public boolean transparentDialogBackground() {
        return false;
    }

    public VM getViewModel() {
        return this.mViewModel;
    }

    @Override // X.InterfaceC20601415cf
    public void onLiveEnd() {
        dismiss();
    }

    public void dismissWithJudge() {
        if (!onCloseDialog()) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public ECBottomDialog getDialog() {
        return (ECBottomDialog) super.getDialog();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        callDispatcher(new InterfaceC20599315cK() { // from class: X.15cP
            @Override // X.InterfaceC20599315cK
            public final void LIZ(IFragmentDispatcher iFragmentDispatcher) {
                this.LIZ.lambda$onDestroyView$8(iFragmentDispatcher);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        callDispatcher(new InterfaceC20599315cK() { // from class: X.15cM
            @Override // X.InterfaceC20599315cK
            public final void LIZ(IFragmentDispatcher iFragmentDispatcher) {
                this.LIZ.lambda$onPause$5(iFragmentDispatcher);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        callDispatcher(new InterfaceC20599315cK() { // from class: X.15cU
            @Override // X.InterfaceC20599315cK
            public final void LIZ(IFragmentDispatcher iFragmentDispatcher) {
                this.LIZ.lambda$onResume$4(iFragmentDispatcher);
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        callDispatcher(new InterfaceC20599315cK() { // from class: X.15cN
            @Override // X.InterfaceC20599315cK
            public final void LIZ(IFragmentDispatcher iFragmentDispatcher) {
                this.LIZ.lambda$onStart$3(iFragmentDispatcher);
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        callDispatcher(new InterfaceC20599315cK() { // from class: X.15cT
            @Override // X.InterfaceC20599315cK
            public final void LIZ(IFragmentDispatcher iFragmentDispatcher) {
                this.LIZ.lambda$onStop$9(iFragmentDispatcher);
            }
        });
    }

    public void setSoftInputAttribute() {
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (getDialog() != null && getDialog().isShowing()) {
            beginExitAnimation(getAnimationType(), new Runnable() { // from class: X.0WQ4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ba.ECBaseDialogFragment$11", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        try {
            super.dismissAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ba.ecb2", "disall1sta1los", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ViewGroup.MarginLayoutParams newContentLayoutParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = (int) (ECDisplayUtils.LIZ(getContext()) * (1.0f - getContentHeightRatio()));
        return layoutParams;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        callDispatcher(new InterfaceC20599315cK() { // from class: X.15cQ
            @Override // X.InterfaceC20599315cK
            public final void LIZ(IFragmentDispatcher iFragmentDispatcher) {
                this.LIZ.lambda$onDestroy$7(iFragmentDispatcher);
            }
        });
        ControllerCenter.LIZJ(null, null).LJJJLZIJ(this);
    }

    public void setDialogFullWidth() {
        Window window = getDialog().getWindow();
        if (window != null && getContext() != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = getDialogHeight();
            window.setAttributes(attributes);
            window.setGravity(80);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.setWindowAnimations(getWindowAnimationStyle());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityCreated$6(IFragmentDispatcher iFragmentDispatcher) {
        iFragmentDispatcher.onActivityCreated(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(IFragmentDispatcher iFragmentDispatcher) {
        iFragmentDispatcher.onCreate(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDestroy$7(IFragmentDispatcher iFragmentDispatcher) {
        iFragmentDispatcher.onDestroy(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDestroyView$8(IFragmentDispatcher iFragmentDispatcher) {
        iFragmentDispatcher.onDestroyView(this, this.mRootLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDismiss$10(IFragmentDispatcher iFragmentDispatcher) {
        iFragmentDispatcher.onDismiss(this, this.mRootLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPause$5(IFragmentDispatcher iFragmentDispatcher) {
        iFragmentDispatcher.onPause(this, this.mRootLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResume$4(IFragmentDispatcher iFragmentDispatcher) {
        iFragmentDispatcher.onResume(this, this.mRootLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStart$3(IFragmentDispatcher iFragmentDispatcher) {
        iFragmentDispatcher.onStart(this, this.mRootLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStop$9(IFragmentDispatcher iFragmentDispatcher) {
        iFragmentDispatcher.onStop(this, this.mRootLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$2(IFragmentDispatcher iFragmentDispatcher) {
        iFragmentDispatcher.onViewCreated(this, this.mRootLayout);
    }

    public final <T extends View> T findViewById(int i) {
        View view = getView();
        if (view != null) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (view == this.mRootLayout) {
            dismissWithJudge();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        callDispatcher(new InterfaceC20599315cK() { // from class: X.15cS
            @Override // X.InterfaceC20599315cK
            public final void LIZ(IFragmentDispatcher iFragmentDispatcher) {
                this.LIZ.lambda$onCreate$1(iFragmentDispatcher);
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        callDispatcher(new InterfaceC20599315cK() { // from class: X.15cR
            @Override // X.InterfaceC20599315cK
            public final void LIZ(IFragmentDispatcher iFragmentDispatcher) {
                this.LIZ.lambda$onDismiss$10(iFragmentDispatcher);
            }
        });
    }

    private void callDispatcher(InterfaceC20599315cK<IFragmentDispatcher> interfaceC20599315cK) {
        IFragmentDispatcher iFragmentDispatcher = this.dispatcher;
        if (iFragmentDispatcher != null) {
            interfaceC20599315cK.LIZ(iFragmentDispatcher);
        } else {
            ECSdk.INSTANCE.getService(IAdapterService.class, new AObjectS203S0200000_42(this, interfaceC20599315cK, 0));
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public ECBottomDialog onCreateDialog(Bundle bundle) {
        ECBottomDialog eCBottomDialogCreateDialog;
        if (transparentDialogBackground()) {
            eCBottomDialogCreateDialog = ECBottomDialog.createTransparentDialog(getActivity());
        } else {
            eCBottomDialogCreateDialog = ECBottomDialog.createDialog(getActivity());
        }
        eCBottomDialogCreateDialog.setOnPreCancelListener(this);
        return eCBottomDialogCreateDialog;
    }

    @Override // X.InterfaceC828310WUo
    public void onDialogKeyBackPressed(final Runnable runnable) {
        if (!onCloseDialog()) {
            beginExitAnimation(getAnimationType(), new Runnable() { // from class: X.12mD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    runnable.run();
                }
            });
        }
    }

    public void beginEnterAnimation(int i) {
        TranslateAnimation translateAnimation;
        if (i == 3) {
            translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        } else if (i != 2) {
            return;
        } else {
            translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        }
        translateAnimation.setDuration(200L);
        this.mContentView.startAnimation(translateAnimation);
    }

    public VM bindViewModel(Fragment fragment) {
        try {
            Type genericSuperclass = fragment.getClass().getGenericSuperclass();
            if (genericSuperclass instanceof ParameterizedType) {
                return (VM) ViewModelProviders.of(fragment).get((Class) ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ba.ecb2", "bivmod", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        initArgs(getArguments());
        findViews();
        initViewModel(this);
        if (getViewModel() != null) {
            setDialogFullWidth();
            setSoftInputAttribute();
            beginEnterAnimation(getAnimationType());
            ControllerCenter.LIZJ(null, null).LJJJJZ(this);
        }
        callDispatcher(new InterfaceC20599315cK() { // from class: X.15cV
            @Override // X.InterfaceC20599315cK
            public final void LIZ(IFragmentDispatcher iFragmentDispatcher) {
                this.LIZ.lambda$onActivityCreated$6(iFragmentDispatcher);
            }
        });
    }

    public void initViewModel(Fragment fragment) {
        C20596815bv c20596815bv = (VM) bindViewModel(fragment);
        this.mViewModel = c20596815bv;
        if (c20596815bv != null && (c20596815bv instanceof C20596815bv)) {
            C20596815bv c20596815bv2 = c20596815bv;
            if (c20596815bv2.a == null) {
                c20596815bv2.a = new MutableLiveData<>();
            }
            c20596815bv2.a.observe(fragment, new AObjectS179S0100000_42(this, 2));
            if (c20596815bv2.b == null) {
                c20596815bv2.b = new MutableLiveData<>();
            }
            c20596815bv2.b.observe(fragment, new AObjectS179S0100000_42(this, 3));
            if (c20596815bv2.c == null) {
                c20596815bv2.c = new MutableLiveData<>();
            }
            c20596815bv2.c.observe(fragment, new AObjectS284S0000000_28(1));
            if (c20596815bv2.d == null) {
                c20596815bv2.d = new MutableLiveData<>();
            }
            c20596815bv2.d.observe(fragment, new AObjectS284S0000000_28(2));
            if (c20596815bv2.e == null) {
                c20596815bv2.e = new MutableLiveData<>();
            }
            c20596815bv2.e.observe(fragment, new AObjectS179S0100000_42(this, 4));
            if (c20596815bv2.f == null) {
                c20596815bv2.f = new MutableLiveData<>();
            }
            c20596815bv2.f.observe(fragment, new AObjectS179S0100000_42(this, 5));
            if (c20596815bv2.g == null) {
                c20596815bv2.g = new MutableLiveData<>();
            }
            c20596815bv2.g.observe(fragment, new AObjectS179S0100000_42(this, 6));
            if (c20596815bv2.h == null) {
                c20596815bv2.h = new MutableLiveData<>();
            }
            c20596815bv2.h.observe(fragment, new AObjectS179S0100000_42(this, 7));
            if (c20596815bv2.i == null) {
                c20596815bv2.i = new MutableLiveData<>();
            }
            c20596815bv2.i.observe(fragment, new AObjectS141S0100000_1(fragment, 2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$callDispatcher$0(InterfaceC20599315cK interfaceC20599315cK, IAdapterService iAdapterService) {
        if (iAdapterService != null) {
            IFragmentDispatcher fragmentDispatcher = iAdapterService.getFragmentDispatcher();
            this.dispatcher = fragmentDispatcher;
            if (fragmentDispatcher != null) {
                interfaceC20599315cK.LIZ(fragmentDispatcher);
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        callDispatcher(new InterfaceC20599315cK() { // from class: X.15cO
            @Override // X.InterfaceC20599315cK
            public final void LIZ(IFragmentDispatcher iFragmentDispatcher) {
                this.LIZ.lambda$onViewCreated$2(iFragmentDispatcher);
            }
        });
    }

    public void beginExitAnimation(int i, final Runnable runnable) {
        TranslateAnimation translateAnimation;
        if (i == 3) {
            translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
        } else if (i == 2) {
            translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        } else {
            runnable.run();
            return;
        }
        translateAnimation.setDuration(200L);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.15cL
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        translateAnimation.setFillAfter(true);
        this.mContentView.startAnimation(translateAnimation);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        try {
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str);
            if (fragmentFindFragmentByTag != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return;
            }
            super.show(fragmentManager, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ba.ecb2", "s", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mRootLayout = (FrameLayout) PluginResourcesKt.inflate(getActivity(), R.layout.__res_0x7f0d0dd2, viewGroup, false);
        View viewInflate = PluginResourcesKt.inflate(getActivity(), getLayoutId(), this.mRootLayout, false);
        this.mContentView = viewInflate;
        viewInflate.setClickable(true);
        initRootView(this.mContentView);
        this.mRootLayout.addView(this.mContentView, newContentLayoutParams());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mRootLayout, this);
        return this.mRootLayout;
    }
}
