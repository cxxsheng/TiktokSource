package com.ss.android.ugc.aweme.landpage;

import X.C1554000qQt;
import X.C1554480qRf;
import X.C1569680qqB;
import X.C1673830tYA;
import X.InterfaceC1569490qps;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.container.api.exp.AdLandPageAdjustBrightnessExp;
import com.ss.android.ugc.aweme.ad.container.api.pad.IAdProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.container.profile.delegate.AdProfilePageDelegate;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.landpage.LandPageDialogFragment;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class LandPageDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public final Lazy adFeedPlayerVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 382));
    public Aweme aweme;
    public BottomSheetBehavior<View> behavior;
    public View containerView;
    public String enterMethod;
    public String eventType;

    /* loaded from: classes14.dex */
    public static final class NotInterceptTouchBottomSheetBehavior<V extends View> extends BottomSheetBehavior<V> {
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(child, "child");
            Intrinsics.checkNotNullParameter(event, "event");
            return false;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V child, View directTargetChild, View target, int i, int i2) {
            Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
            Intrinsics.checkNotNullParameter(child, "child");
            Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
            Intrinsics.checkNotNullParameter(target, "target");
            return false;
        }
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/landpage/LandPageDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LandPageDialogFragment";
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEventType() {
        return this.eventType;
    }

    private final AdFeedPlayerVM getAdFeedPlayerVM() {
        return (AdFeedPlayerVM) this.adFeedPlayerVM$delegate.getValue();
    }

    private final void cancelBrightAdjustment() {
        Activity activity;
        if (!AdLandPageAdjustBrightnessExp.LIZ()) {
            return;
        }
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null) {
            VideoBrightHelper.getInstance().LJFF(activity);
        }
    }

    public final void adjustPageWindowBright() {
        Activity activity;
        if (!AdLandPageAdjustBrightnessExp.LIZ()) {
            return;
        }
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null && getUserVisibleHint()) {
            VideoBrightHelper.getInstance().LIZJ(activity);
        }
    }

    private final void load() {
        FragmentActivity fragmentActivity;
        Context context = getContext();
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || this.containerView == null) {
            return;
        }
        IAdProfilePageDelegate iAdProfilePageDelegateLIZ = AdProfilePageDelegate.LIZ();
        final String webUrlByEnterMethod = getWebUrlByEnterMethod(this.aweme, this.enterMethod, this.eventType);
        final Bundle params = getParams(this.aweme, fragmentActivity, this.eventType);
        if (params == null) {
            return;
        }
        String string = params.getString("qpon_landing_bg_url");
        if (string == null) {
            string = webUrlByEnterMethod;
        }
        final InterfaceC1569490qps interfaceC1569490qpsLJLLL = iAdProfilePageDelegateLIZ.LJLLL(string);
        C1554480qRf c1554480qRfPackNativeSiteConfig = packNativeSiteConfig(this.aweme);
        params.putBoolean("hide_nav_bar", false);
        interfaceC1569490qpsLJLLL.LIZLLL(fragmentActivity, webUrlByEnterMethod, params, c1554480qRfPackNativeSiteConfig, CommonAdUtilsKt.LJIILIIL(this.aweme), null, new Runnable() { // from class: X.0qq8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.dismissAllowingStateLoss();
            }
        }, new ALambdaS915S0100000_31(this, 178), null, null, getChildFragmentManager(), null);
        final C1569680qqB c1569680qqB = new C1569680qqB(fragmentActivity, params, AFLambdaS329S0000000_31.get$arr$(327), null, null, null, false, null, null, null, 1016);
        interfaceC1569490qpsLJLLL.LJ(new BaseProfilePageDelegate(c1569680qqB) { // from class: X.0qq6
            @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
            public final void LIZ() {
                FragmentBundleDataDelegateKt.put(params, "hide_nav_bar", Boolean.FALSE);
            }

            @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
            public final void LJII() {
                final LandPageDialogFragment landPageDialogFragment = this.LIZJ;
                View view = landPageDialogFragment.containerView;
                if (view != null) {
                    TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0qq9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            landPageDialogFragment.adjustPageWindowBright();
                        }
                    }, 200L);
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
            public final void LJIILL(View view) {
                Window window;
                View viewLIZIZ;
                InterfaceC1553110qPS interfaceC1553110qPS = this.LIZ.LJIIIZ;
                if (interfaceC1553110qPS != null && (viewLIZIZ = interfaceC1553110qPS.LIZIZ()) != null) {
                    viewLIZIZ.setVisibility(8);
                }
                if (view != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9v);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    }
                    view.setPadding(0, 0, 0, 0);
                }
                Dialog dialog = this.LIZJ.getDialog();
                if (dialog != null) {
                    window = dialog.getWindow();
                } else {
                    window = null;
                }
                C1301070jqw.LIZ(window, true);
                interfaceC1569490qpsLJLLL.LIZ(webUrlByEnterMethod, null);
            }
        });
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEventType(String str) {
        this.eventType = str;
    }

    private final C1554480qRf packNativeSiteConfig(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        NativeSiteConfig nativeSiteConfig;
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (nativeSiteConfig = awemeRawAdLIZIZ.getNativeSiteConfig()) == null) {
            return null;
        }
        List<String> geckoChannel = nativeSiteConfig.getGeckoChannel();
        List<String> secondPageGeckoChannel = nativeSiteConfig.getSecondPageGeckoChannel();
        String lynxScheme = nativeSiteConfig.getLynxScheme();
        if (lynxScheme == null) {
            return null;
        }
        return new C1554480qRf(new C1554000qQt(geckoChannel, secondPageGeckoChannel, lynxScheme), awemeRawAdLIZIZ2.getNativeSiteAdInfo(), awemeRawAdLIZIZ2.getAppData());
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        C1673830tYA<String> c1673830tYA;
        String aid;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        AdFeedPlayerVM adFeedPlayerVM = getAdFeedPlayerVM();
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.o) != null) {
            Aweme aweme = this.aweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c1673830tYA.setValue(aid);
        }
        cancelBrightAdjustment();
    }

    public final void replaceRifleFragment(Fragment fragment) {
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.replace(R.id.uy_, fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lan6.lan48", "repriffr", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        ViewGroup.LayoutParams layoutParams = null;
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d2b3d, null);
        if (viewInflate == null) {
            return dialogOnCreateDialog;
        }
        this.containerView = viewInflate;
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        dialogOnCreateDialog.setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        Window window2 = dialogOnCreateDialog.getWindow();
        if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.ehu)) != null) {
            layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        }
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(new NotInterceptTouchBottomSheetBehavior());
        }
        if (layoutParams != null) {
            layoutParams.height = -1;
        }
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        View view = (View) parent;
        Object parent2 = view.getParent().getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
        ((View) parent2).setBackgroundColor(-1);
        view.setBackgroundColor(-1);
        BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from(view);
        this.behavior = bottomSheetBehaviorFrom;
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setHideable(false);
        }
        BottomSheetBehavior<View> bottomSheetBehavior = this.behavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
        load();
        return dialogOnCreateDialog;
    }

    public final Bundle getParams(Aweme aweme, Context context, String str) {
        return AdProfilePageDelegate.LIZ().LJLLLL(aweme, context, str);
    }

    public final String getWebUrlByEnterMethod(Aweme aweme, String str, String str2) {
        return AdProfilePageDelegate.LIZ().LJLLLLLL(aweme, str, str2);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C1673830tYA<String> c1673830tYA;
        String aid;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        AdFeedPlayerVM adFeedPlayerVM = getAdFeedPlayerVM();
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.n) != null) {
            Aweme aweme = this.aweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c1673830tYA.setValue(aid);
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
