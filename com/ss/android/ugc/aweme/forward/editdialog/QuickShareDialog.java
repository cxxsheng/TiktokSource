package com.ss.android.ugc.aweme.forward.editdialog;

import X.C0WFW;
import X.C1254720ieB;
import X.C1273204rn;
import X.C1656140t5d;
import X.C1677660teL;
import X.C2238431CcY;
import X.C2243611Cku;
import X.C2256591DDy;
import X.C509390Jra;
import X.C763260Tq5;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import X.InterfaceC20724115wS;
import X.InterfaceC2256481DDn;
import Y.ADListenerS727S0100000_48;
import Y.ATListenerS652S0100000_48;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.forward.editdialog.QuickShareDialog;
import com.ss.android.ugc.aweme.forward.editdialog.quick.QuickShareRootModule;
import com.ss.android.ugc.aweme.forward.editdialog.quick.common.DialogEvent;
import com.ss.android.ugc.aweme.forward.editdialog.quick.common.DialogState;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class QuickShareDialog extends BottomSheetDialog implements InterfaceC20724115wS, InterfaceC2256481DDn {
    public static final C2243611Cku Companion = new Object() { // from class: X.1Cku
    };
    public final C763260Tq5 config;
    public final Lazy dialogShowingManager$delegate;
    public DialogInterface.OnDismissListener outerOnDismissListener;
    public DialogInterface.OnShowListener outerOnShowListener;
    public View rootView;
    public final QUIManager uiManager;
    public final Fragment vmContainerFragment;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public final C763260Tq5 getConfig() {
        return this.config;
    }

    @Override // X.InterfaceC20723815wP
    public void hideSheet() {
        dismiss();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // X.InterfaceC20723815wP
    public boolean isShow() {
        return isShowing();
    }

    private final DialogShowingManager getDialogShowingManager() {
        return (DialogShowingManager) this.dialogShowingManager$delegate.getValue();
    }

    private final void bindUIManager() {
        C1677660teL.LIZ("qsd", "bindUIManager");
        QUIManager qUIManager = this.uiManager;
        qUIManager.bind(QuickShareRootModule.class, new C1656140t5d(this.vmContainerFragment, this.config, qUIManager));
    }

    private final void initOutside() {
        View viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundDrawable(new ColorDrawable(0));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewById, new ATListenerS652S0100000_48(this, 2));
        }
    }

    private final void observe() {
        super.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1Ccs
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.initBehavior();
                QuickShareDialog quickShareDialog = this.a;
                DialogInterface.OnShowListener onShowListener = quickShareDialog.outerOnShowListener;
                if (onShowListener != null) {
                    onShowListener.onShow(quickShareDialog);
                }
                C1677660teL.LIZ("qsd", "onShow");
            }
        });
        INVOKESPECIAL_com_ss_android_ugc_aweme_forward_editdialog_QuickShareDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, new ADListenerS727S0100000_48(this, 5));
    }

    private final void observeDialogState() {
        MutableLiveData<DialogEvent> mutableLiveData;
        C2238431CcY vm = getVM();
        if (vm != null && (mutableLiveData = vm.b) != null) {
            mutableLiveData.observe(this.vmContainerFragment, new C509390Jra(new ALambdaS932S0100000_48(this, 134)));
        }
    }

    public final C2238431CcY getVM() {
        if (!this.vmContainerFragment.isAdded()) {
            return null;
        }
        return (C2238431CcY) ViewModelProviders.of(this.vmContainerFragment).get(C2238431CcY.class);
    }

    public final void initBehavior() {
        View view;
        final View viewFindViewById = findViewById(R.id.ehu);
        Object parent = null;
        if (viewFindViewById != null) {
            parent = viewFindViewById.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Bfw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CoordinatorLayout.LayoutParams layoutParams;
                    ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                    if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.setBehavior(null);
                        layoutParams.gravity = 80;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
                    }
                }
            });
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        MutableLiveData<DialogEvent> mutableLiveData;
        C2238431CcY vm = getVM();
        if (vm != null && (mutableLiveData = vm.b) != null) {
            mutableLiveData.postValue(DialogEvent.HIDE_CANCEL);
        }
        super.onBackPressed();
    }

    public final void onVMContainerReady() {
        MutableLiveData<DialogState> mutableLiveData;
        bindUIManager();
        observeDialogState();
        C2238431CcY vm = getVM();
        if (vm != null && (mutableLiveData = vm.a) != null) {
            mutableLiveData.postValue(DialogState.SHOW);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (!ABManager.getInstance().getBooleanValue(true, "quick_share_dialog_fix_crash_when_dismiss", 31744, true) || ((window = getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.isAttachedToWindow())) {
            super.dismiss();
            dismiss$notifyDialogDismiss(this);
        } else {
            dismiss$notifyDialogDismiss(this);
        }
    }

    @Override // X.InterfaceC20723815wP
    public void showSheet() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
            if (FollowUpPlaybackSequenceExperiment.LIZIZ()) {
                getDialogShowingManager().setQuickShareDialogShowing(true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.for1.edi41.QuickShareDialog", "sshe1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public final void unMountFakeFragment() {
        Context context;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        ContextWrapper contextWrapper;
        C1677660teL.LIZ("qsd", "unMountFakeFragment");
        Context context2 = getContext();
        if (!(context2 instanceof ContextThemeWrapper) || (contextWrapper = (ContextWrapper) context2) == null || (context = contextWrapper.getBaseContext()) == null) {
            context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        }
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this.vmContainerFragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    private final void initWindow() {
        Window window = getWindow();
        if (window != null) {
            int screenHeight = UIUtils.getScreenHeight(window.getContext()) - UIUtils.getStatusBarHeight(window.getContext());
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.getAttributes().gravity = 80;
            window.getAttributes().width = -1;
            window.getAttributes().height = -2;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu).setBackgroundDrawable(new ColorDrawable(0));
            setCanceledOnTouchOutside(true);
            if (!this.config.LJIILJJIL) {
                window.setDimAmount(0.0f);
            }
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(48);
        }
        initOutside();
    }

    private final void mountFakeFragment() {
        Context context;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        ContextWrapper contextWrapper;
        C1677660teL.LIZ("qsd", "mountFakeFragment");
        getContext().getClass();
        Context context2 = getContext();
        if (!(context2 instanceof ContextThemeWrapper) || (contextWrapper = (ContextWrapper) context2) == null || (context = contextWrapper.getBaseContext()) == null) {
            context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        }
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(this.vmContainerFragment, "fake_fragment");
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            this.vmContainerFragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1Ckt
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
                    if (event == Lifecycle.Event.ON_CREATE) {
                        onCreate();
                    } else if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                public final void onCreate() {
                    C1677660teL.LIZ("qsd", "fragment onCreate");
                    this.a.onVMContainerReady();
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() throws JSONException {
                    C1677660teL.LIZ("qsd", "fragment onDestroy");
                    this.a.uiManager.unbind(QuickShareRootModule.class);
                }
            });
        }
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.outerOnDismissListener = onDismissListener;
    }

    @Override // android.app.Dialog
    public void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.outerOnShowListener = onShowListener;
    }

    public static final void dismiss$notifyDialogDismiss(QuickShareDialog quickShareDialog) {
        if (FollowUpPlaybackSequenceExperiment.LIZIZ()) {
            quickShareDialog.getDialogShowingManager().setQuickShareDialogShowing(false);
        }
    }

    public static final void observeDialogState$localHideSheet(QuickShareDialog quickShareDialog) {
        KeyboardUtils.dismissKeyboard(quickShareDialog.rootView);
        quickShareDialog.hideSheet();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1677660teL.LIZ("qsd", "onCreate");
        QUIManager qUIManager = this.uiManager;
        QuickShareRootModule quickShareRootModule = new QuickShareRootModule(null);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init((QUIModule) quickShareRootModule, context, true);
        View viewRootView = this.uiManager.rootView();
        setContentView(viewRootView);
        this.rootView = viewRootView;
        mountFakeFragment();
        observe();
        initWindow();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        DialogState dialogState;
        MutableLiveData<DialogState> mutableLiveData;
        super.onWindowFocusChanged(z);
        if (z) {
            dialogState = DialogState.FOCUS_GET;
        } else {
            dialogState = DialogState.FOCUS_LOSS;
        }
        C2238431CcY vm = getVM();
        if (vm != null && (mutableLiveData = vm.a) != null) {
            mutableLiveData.postValue(dialogState);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWindowFocusChanged: ");
        sb.append(z);
        C1677660teL.LIZ("qsd", StringBuilderCache.release(sb));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_forward_editdialog_QuickShareDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(BottomSheetDialog bottomSheetDialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_forward_editdialog_QuickShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(bottomSheetDialog, onDismissListener);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_forward_editdialog_QuickShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(BottomSheetDialog bottomSheetDialog, DialogInterface.OnDismissListener onDismissListener) {
        try {
            if (!(onDismissListener instanceof C0WFW)) {
                onDismissListener = new C0WFW(onDismissListener);
            }
            super.setOnDismissListener(onDismissListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.for1.edi41.QuickShareDialog", "INVOKESPECIAL_com_ss_android_ugc_aweme_forward_editdialog_QuickShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener", "java/lang/Exception", ProfileManager.VERSION);
            e.printStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickShareDialog(Context context, C763260Tq5 config) {
        super(context, R.style.__res_0x7f120718);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.uiManager = new QUIManager();
        this.dialogShowingManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(context, 263));
        this.vmContainerFragment = new Fragment();
    }
}
