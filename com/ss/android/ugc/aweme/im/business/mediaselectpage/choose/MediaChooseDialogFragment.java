package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose;

import X.C0M5I;
import X.C0M5T;
import X.C0M5U;
import X.C0MXZ;
import X.C1286204tt;
import X.C1847060y3Z;
import X.C399000Fdv;
import X.C553330LgG;
import X.C560550Lru;
import X.C566920M5f;
import X.C566940M5h;
import X.C567130M6a;
import X.C567350M6w;
import X.InterfaceC398260Fcj;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseDialogFragment;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.exview.ImImageView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class MediaChooseDialogFragment extends BottomSheetDialogFragment implements InterfaceC398260Fcj, SceneInterface {
    public static final C553330LgG Companion = new C553330LgG();
    public static final int FRAGMENT_TOP_MARGIN = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public FragmentManager chatRoomFragmentManager;
    public MediaChooseHelper mediaChooseHelper;
    public MediaChooseParameters mediaChooseParams;
    public View rootView;
    public final /* synthetic */ C1847060y3Z $$delegate_0 = new C1847060y3Z(0);
    public final Lazy mixMediaChooseFragment$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 456));
    public Integer origin = 0;
    public final Lazy fragmentHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 455));

    @Override // X.InterfaceC398260Fcj
    public int getDp(int i) {
        return this.$$delegate_0.getDp(i);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/mediaselectpage/choose/MediaChooseDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MediaChooseDialogFragment";
    }

    public <T> T hookLayoutInflater(Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return (T) this.$$delegate_0.LIZ(block);
    }

    private final MixMediaChooseFragment2 getMixMediaChooseFragment() {
        return (MixMediaChooseFragment2) this.mixMediaChooseFragment$delegate.getValue();
    }

    public final int getFragmentHeight() {
        return ((Number) this.fragmentHeight$delegate.getValue()).intValue();
    }

    public final int getMarginTop() {
        Integer numValueOf;
        MediaChooseParameters mediaChooseParameters = this.mediaChooseParams;
        if (mediaChooseParameters != null && (numValueOf = Integer.valueOf(mediaChooseParameters.getScene())) != null && numValueOf.intValue() == 7) {
            return 0;
        }
        return FRAGMENT_TOP_MARGIN;
    }

    public final void initView() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.hkp, getMixMediaChooseFragment());
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        MediaChooseHelper mediaChooseHelper = this.mediaChooseHelper;
        if (mediaChooseHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaChooseHelper");
            mediaChooseHelper = null;
        }
        mediaChooseHelper.getClass();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        MediaChooseHelper mediaChooseHelper = this.mediaChooseHelper;
        if (mediaChooseHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaChooseHelper");
            mediaChooseHelper = null;
        }
        if (mediaChooseHelper.i) {
            mediaChooseHelper.i = false;
            mediaChooseHelper.LJ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C0M5U c0m5u;
        super.onDestroy();
        EventBusWrapper.unregister(this);
        MediaChooseHelper mediaChooseHelper = this.mediaChooseHelper;
        if (mediaChooseHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaChooseHelper");
            mediaChooseHelper = null;
        }
        C0M5T c0m5t = mediaChooseHelper.g;
        if (c0m5t != null && (c0m5u = c0m5t.LIZ) != null) {
            c0m5u.onDestroy();
        }
        if (!ImAlbumRefactorExp.LIZ()) {
            C567130M6a.LIZ.getClass();
            Iterator it = ((ArrayList) C567130M6a.LJ).iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
            return;
        }
        EventBusWrapper.unregister(mediaChooseHelper);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        EventBusWrapper.post(new C1286204tt());
        super.onCancel(dialog);
    }

    @Subscribe(priority = 1, threadMode = ThreadMode.MAIN)
    public final void onEvent(C399000Fdv event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getLifecycle().getCurrentState().compareTo(Lifecycle.State.DESTROYED) >= 0) {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        Object objHookLayoutInflater = hookLayoutInflater(new ALambdaS538S0200000_13(this, bundle, 33));
        Intrinsics.checkNotNullExpressionValue(objHookLayoutInflater, "hookLayoutInflater(...)");
        return (LayoutInflater) objHookLayoutInflater;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mediaChooseParams = (MediaChooseParameters) arguments.getSerializable("extra_choose_parameters");
            this.origin = (Integer) arguments.getSerializable("picure_choose_origin");
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.mediaChooseHelper = new MediaChooseHelper(activity, C567350M6w.LIZIZ(), this.mediaChooseParams, getMixMediaChooseFragment(), this);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.04v8
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                ViewParent parent;
                Dialog dialog = dialogOnCreateDialog;
                View view = null;
                if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                    final MediaChooseDialogFragment mediaChooseDialogFragment = this;
                    viewFindViewById.setBackground(ContextCompat.getDrawable(viewFindViewById.getContext(), R.drawable.__res_0x7f080ac8));
                    Object parent2 = viewFindViewById.getParent();
                    if (parent2 instanceof CoordinatorLayout) {
                        view = (View) parent2;
                    }
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    if (bottomSheetBehaviorFrom != null) {
                        bottomSheetBehaviorFrom.setPeekHeight(mediaChooseDialogFragment.getFragmentHeight());
                        bottomSheetBehaviorFrom.setFitToContents(true);
                        bottomSheetBehaviorFrom.setSkipCollapsed(true);
                        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04tu
                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View bottomSheet, float f) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            }

                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View bottomSheet, int i) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                if (i != 1) {
                                    if (i == 5) {
                                        mediaChooseDialogFragment.dismissAllowingStateLoss();
                                        return;
                                    }
                                    return;
                                }
                                EventBusWrapper.post(new C1286204tt());
                            }
                        });
                    }
                    if (view != null && (parent = view.getParent()) != null) {
                        parent.requestLayout();
                    }
                }
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, getFragmentHeight());
            window.setGravity(80);
            window.setSoftInputMode(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0LgU
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismissAllowingStateLoss();
                    }
                    return true;
                }
                return false;
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPreloadActivityDestroy(C0M5I event) {
        Intrinsics.checkNotNullParameter(event, "event");
        FragmentActivity activity = getActivity();
        if (activity != null && activity.isDestroyed()) {
            return;
        }
        com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper.LIZIZ("onPreloadActivityDestroy reInit");
        MediaChooseHelper mediaChooseHelper = this.mediaChooseHelper;
        if (mediaChooseHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaChooseHelper");
            mediaChooseHelper = null;
        }
        mediaChooseHelper.b = null;
        int i = MediaChooseViewModel2.z;
        MediaChooseViewModel2 mediaChooseViewModel2LIZ = C560550Lru.LIZ(mediaChooseHelper.e);
        Intrinsics.checkNotNullParameter(mediaChooseViewModel2LIZ, "<set-?>");
        mediaChooseHelper.f = mediaChooseViewModel2LIZ;
        MediaChooseParameters mediaChooseParameters = mediaChooseHelper.c;
        if (mediaChooseParameters != null) {
            MediaChooseViewModel2 mediaChooseViewModel2LIZIZ = mediaChooseHelper.LIZIZ();
            mediaChooseViewModel2LIZIZ.getClass();
            mediaChooseViewModel2LIZIZ.f = mediaChooseParameters;
        }
        mediaChooseHelper.LIZIZ().tl1().observe(mediaChooseHelper.e, new C566940M5h(new ALambdaS897S0100000_13(mediaChooseHelper, 432)));
        mediaChooseHelper.LIZJ();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MediaChooseViewModel2 mediaChooseViewModel2LIZ;
        boolean z;
        C0M5U c0m5u;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        IMViewExtKt.LIZIZ(this.rootView, getFragmentHeight());
        MediaChooseHelper mediaChooseHelper = this.mediaChooseHelper;
        MediaChooseHelper mediaChooseHelper2 = null;
        if (mediaChooseHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaChooseHelper");
            mediaChooseHelper = null;
        }
        View view2 = mediaChooseHelper.e.getView();
        if (view2 != null) {
            mediaChooseHelper.l = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cjk);
            mediaChooseHelper.k = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.asb);
            mediaChooseHelper.f10532m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1nt_res_0x7f0ab3ec);
            mediaChooseHelper.n = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.mj6);
            mediaChooseHelper.o = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.title_bar);
        }
        if (ImAlbumRefactorExp.LIZ()) {
            int i = MediaChooseViewModel2.z;
            mediaChooseViewModel2LIZ = C560550Lru.LIZIZ(mediaChooseHelper.a);
        } else {
            mediaChooseViewModel2LIZ = mediaChooseHelper.b;
            if (mediaChooseViewModel2LIZ == null) {
                int i2 = MediaChooseViewModel2.z;
                mediaChooseViewModel2LIZ = C560550Lru.LIZ(mediaChooseHelper.e);
            }
        }
        Intrinsics.checkNotNullParameter(mediaChooseViewModel2LIZ, "<set-?>");
        mediaChooseHelper.f = mediaChooseViewModel2LIZ;
        MediaChooseParameters mediaChooseParameters = mediaChooseHelper.c;
        if (mediaChooseParameters != null) {
            MediaChooseViewModel2 mediaChooseViewModel2LIZIZ = mediaChooseHelper.LIZIZ();
            mediaChooseViewModel2LIZIZ.getClass();
            mediaChooseViewModel2LIZIZ.f = mediaChooseParameters;
        }
        FragmentActivity fragmentActivity = mediaChooseHelper.a;
        if (mediaChooseHelper.b != null) {
            z = true;
        } else {
            z = false;
        }
        mediaChooseHelper.g = new C0M5T(fragmentActivity, z, mediaChooseHelper.LIZIZ());
        ImImageView imImageView = mediaChooseHelper.k;
        if (imImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imImageView, new ACListenerS40S0100000_2(mediaChooseHelper, 2493));
        }
        ImImageView imImageView2 = mediaChooseHelper.l;
        if (imImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imImageView2, new ACListenerS40S0100000_2(mediaChooseHelper, 2494));
        }
        ImImageView imImageView3 = mediaChooseHelper.n;
        if (imImageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imImageView3, new ACListenerS40S0100000_2(mediaChooseHelper, 2495));
        }
        DmtTextView dmtTextView = mediaChooseHelper.f10532m;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(mediaChooseHelper, 2496));
        }
        mediaChooseHelper.LIZIZ().tl1().observe(mediaChooseHelper.e, new C566940M5h(new ALambdaS897S0100000_13(mediaChooseHelper, 431)));
        new C0MXZ().LJIIJ(mediaChooseHelper.k, mediaChooseHelper.l, mediaChooseHelper.n, mediaChooseHelper.f10532m);
        mediaChooseHelper.LIZJ();
        if (!ImAlbumRefactorExp.LIZ()) {
            C567130M6a.LIZ.getClass();
            C567130M6a.LIZIZ(mediaChooseHelper);
        } else {
            EventBusWrapper.register(mediaChooseHelper);
        }
        MediaChooseHelper mediaChooseHelper3 = this.mediaChooseHelper;
        if (mediaChooseHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaChooseHelper");
        } else {
            mediaChooseHelper2 = mediaChooseHelper3;
        }
        mediaChooseHelper2.getClass();
        C566920M5f.LIZ("onEnterAnimationComplete start");
        C0M5T c0m5t = mediaChooseHelper2.g;
        if (c0m5t != null && (c0m5u = c0m5t.LIZ) != null) {
            c0m5u.onAnimEnd();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d18c7, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        initView();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
