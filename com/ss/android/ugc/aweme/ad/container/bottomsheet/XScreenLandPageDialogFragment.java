package com.ss.android.ugc.aweme.ad.container.bottomsheet;

import X.C1301070jqw;
import X.C1554000qQt;
import X.C1554480qRf;
import X.C1555930qU0;
import X.C1569680qqB;
import X.C1569690qqC;
import X.C1673830tYA;
import X.C859600Xh5;
import X.C859610Xh6;
import X.C859620Xh7;
import X.C859660XhB;
import X.InterfaceC1569490qps;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.textswitcher.DuxTextSwitcher;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.NestedScrollBottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.container.api.pad.IAdProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.container.bottomsheet.XScreenLandPageDialogFragment;
import com.ss.android.ugc.aweme.ad.container.profile.delegate.AdProfilePageDelegate;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XScreenLandPageDialogFragment extends BaseXScreenDialogFragment {
    public Aweme aweme;
    public String enterMethod;
    public String eventType;
    public FrameLayout flIndicator;
    public RoundedFrameLayout flRounded;
    public InterfaceC1569490qps fragment;
    public View realView;
    public DuxTextSwitcher textSwitcherPop;
    public final Lazy collapsedHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 267));
    public final Lazy zoomHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 125));
    public final Lazy totalHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 124));
    public final Lazy adFeedPlayerVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 266));

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ad/container/bottomsheet/XScreenLandPageDialogFragment";
    }

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "XScreenLandPageDialogFragment";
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

    private final float getTotalHeight() {
        return ((Number) this.totalHeight$delegate.getValue()).floatValue();
    }

    private final float getZoomHeight() {
        return ((Number) this.zoomHeight$delegate.getValue()).floatValue();
    }

    private final void hideTextSwitcherPop() {
        DuxTextSwitcher duxTextSwitcher = this.textSwitcherPop;
        if (duxTextSwitcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textSwitcherPop");
            duxTextSwitcher = null;
        }
        ViewExtensionsKt.makeGone(duxTextSwitcher);
    }

    public final int getCollapsedHeight() {
        return ((Number) this.collapsedHeight$delegate.getValue()).intValue();
    }

    private final void showTextSwitcherPop() {
        ArrayList<String> textSwitchPopTexts = getTextSwitchPopTexts();
        if (textSwitchPopTexts != null && !textSwitchPopTexts.isEmpty()) {
            DuxTextSwitcher duxTextSwitcher = this.textSwitcherPop;
            if (duxTextSwitcher == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textSwitcherPop");
                duxTextSwitcher = null;
            }
            ViewExtensionsKt.LJIIIIZZ(duxTextSwitcher);
        }
    }

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment
    public C1555930qU0 getXScreenConfig() {
        return new C1555930qU0(R.layout.__res_0x7f0d4578, getCollapsedHeight(), new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0qqF
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View p0, float f) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.LIZ.onBottomSheetDragging(f);
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View p0, int i) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            this.LIZ.dismiss();
                            return;
                        }
                        return;
                    }
                    this.LIZ.onBottomSheetCollapsed();
                    return;
                }
                this.LIZ.onBottomSheetExpanded();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ArrayList<String> getTextSwitchPopTexts() {
        List<String> convertPopTexts;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.aweme);
        if (awemeRawAdLIZIZ != null && (convertPopTexts = awemeRawAdLIZIZ.getConvertPopTexts()) != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            for (Object obj : convertPopTexts) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    private final void hideTitleBar() {
        showTextSwitcherPop();
        RoundedFrameLayout roundedFrameLayout = this.flRounded;
        Window window = null;
        if (roundedFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flRounded");
            roundedFrameLayout = null;
        }
        roundedFrameLayout.setRadius((int) UIUtils.dip2Px(getContext(), 16.0f));
        setStatusBarColor(0);
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        }
        C1301070jqw.LIZ(window, false);
    }

    public final ViewGroup getXScreenContainerView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.container);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void onBottomSheetCollapsed() {
        C1673830tYA<String> c1673830tYA;
        String aid;
        hideTitleBar();
        AdFeedPlayerVM adFeedPlayerVM = getAdFeedPlayerVM();
        FrameLayout frameLayout = null;
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.o) != null) {
            Aweme aweme = this.aweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c1673830tYA.setValue(aid);
        }
        FrameLayout frameLayout2 = this.flIndicator;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flIndicator");
        } else {
            frameLayout = frameLayout2;
        }
        frameLayout.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        AdFeedPlayerVM adFeedPlayerVM;
        C1673830tYA<String> c1673830tYA;
        String aid;
        super.onResume();
        NestedScrollBottomSheetBehavior<View> behavior = getBehavior();
        if (behavior != null && behavior.getState() == 3 && (adFeedPlayerVM = getAdFeedPlayerVM()) != null && (c1673830tYA = adFeedPlayerVM.n) != null) {
            Aweme aweme = this.aweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c1673830tYA.setValue(aid);
        }
    }

    public final void onBottomSheetExpanded() {
        Window window;
        C1673830tYA<String> c1673830tYA;
        String aid;
        hideTextSwitcherPop();
        RoundedFrameLayout roundedFrameLayout = this.flRounded;
        FrameLayout frameLayout = null;
        if (roundedFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flRounded");
            roundedFrameLayout = null;
        }
        roundedFrameLayout.setRadius(0);
        setStatusBarColor(-1);
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        C1301070jqw.LIZ(window, true);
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
        FrameLayout frameLayout2 = this.flIndicator;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flIndicator");
        } else {
            frameLayout = frameLayout2;
        }
        frameLayout.setVisibility(8);
    }

    private final void load() {
        FragmentActivity fragmentActivity;
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            IAdProfilePageDelegate iAdProfilePageDelegateLIZ = AdProfilePageDelegate.LIZ();
            this.fragment = this.fragment;
            final String webUrlByEnterMethod = getWebUrlByEnterMethod(this.aweme, this.enterMethod, this.eventType);
            Bundle params = getParams(this.aweme, fragmentActivity, this.eventType);
            String string = params.getString("qpon_landing_bg_url");
            if (string == null) {
                string = webUrlByEnterMethod;
            }
            final InterfaceC1569490qps interfaceC1569490qpsLJLLL = iAdProfilePageDelegateLIZ.LJLLL(string);
            C1554480qRf c1554480qRfPackNativeSiteConfig = packNativeSiteConfig(this.aweme);
            params.putInt("is_common_entrance", 1);
            params.putBoolean("hide_comment_tab", true);
            C1569690qqC c1569690qqC = new C1569690qqC(1, true, new ALambdaS862S0100000_31(this, 269));
            interfaceC1569490qpsLJLLL.LIZLLL(fragmentActivity, webUrlByEnterMethod, params, c1554480qRfPackNativeSiteConfig, CommonAdUtilsKt.LJIILIIL(this.aweme), null, new Runnable() { // from class: X.0qqG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.dismissAllowingStateLoss();
                }
            }, new ALambdaS915S0100000_31(this, 119), null, null, getChildFragmentManager(), c1569690qqC);
            final C1569680qqB c1569680qqB = new C1569680qqB(fragmentActivity, params, new ALambdaS862S0100000_31(this, 268), null, null, null, false, null, c1569690qqC, null, 760);
            interfaceC1569490qpsLJLLL.LJ(new BaseProfilePageDelegate(c1569680qqB) { // from class: X.0qVB
                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJIIIIZZ(IKitViewService iKitViewService) {
                    View viewRealView;
                    XScreenLandPageDialogFragment xScreenLandPageDialogFragment = this;
                    if (iKitViewService != null) {
                        viewRealView = iKitViewService.realView();
                    } else {
                        viewRealView = null;
                    }
                    xScreenLandPageDialogFragment.realView = viewRealView;
                }

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJIILL(View view) {
                    if (view != null) {
                        view.setPadding(0, 0, 0, 0);
                    }
                    interfaceC1569490qpsLJLLL.LIZ(webUrlByEnterMethod, null);
                }

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJIIL(int i, int i2) {
                    if (i2 != 0 ? i > 0 : i > 0) {
                        NestedScrollBottomSheetBehavior<View> behavior = this.getBehavior();
                        if (behavior != null && behavior.getState() == 3) {
                            NestedScrollBottomSheetBehavior<View> behavior2 = this.getBehavior();
                            if (behavior2 == null) {
                                return;
                            }
                            behavior2.setCustomNestedScrollingChildRef(new WeakReference<>(this.realView));
                            return;
                        }
                    }
                    NestedScrollBottomSheetBehavior<View> behavior3 = this.getBehavior();
                    if (behavior3 != null) {
                        behavior3.setCustomNestedScrollingChildRef(null);
                    }
                }
            });
            AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(this.aweme), "open_url_h5", null).LJIIIZ();
        }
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

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
        }
        return dialogOnCreateDialog;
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
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        AdFeedPlayerVM adFeedPlayerVM = getAdFeedPlayerVM();
        if (adFeedPlayerVM != null && (qLiveData = adFeedPlayerVM.A) != null) {
            qLiveData.postValue(Boolean.TRUE);
        }
        AdFeedPlayerVM adFeedPlayerVM2 = getAdFeedPlayerVM();
        if (adFeedPlayerVM2 != null && (c1673830tYA = adFeedPlayerVM2.o) != null) {
            Aweme aweme = this.aweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c1673830tYA.setValue(aid);
        }
        InterfaceC1569490qps interfaceC1569490qps = this.fragment;
        if (interfaceC1569490qps != null) {
            interfaceC1569490qps.onHide();
        }
        super.onDismiss(dialog);
    }

    public final void replaceRifleFragment(Fragment fragment) {
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.replace(R.id.lpe, fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.bot2.xsc", "repriffr", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void onBottomSheetDragging(float f) {
        C1673830tYA<String> c1673830tYA;
        String aid;
        QLiveData<Pair<Float, Float>> qLiveData;
        if (f < 0.0f) {
            float zoomHeight = getZoomHeight() * (1 + f);
            AdFeedPlayerVM adFeedPlayerVM = getAdFeedPlayerVM();
            if (adFeedPlayerVM != null && (qLiveData = adFeedPlayerVM.y) != null) {
                qLiveData.postValue(new Pair<>(Float.valueOf(zoomHeight), Float.valueOf(getZoomHeight())));
            }
        }
        AdFeedPlayerVM adFeedPlayerVM2 = getAdFeedPlayerVM();
        FrameLayout frameLayout = null;
        if (adFeedPlayerVM2 != null && (c1673830tYA = adFeedPlayerVM2.o) != null) {
            Aweme aweme = this.aweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c1673830tYA.setValue(aid);
        }
        FrameLayout frameLayout2 = this.flIndicator;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flIndicator");
        } else {
            frameLayout = frameLayout2;
        }
        frameLayout.setVisibility(8);
        hideTextSwitcherPop();
        setStatusBarColor(0);
    }

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment
    public void onCreativeXScreenView(View containerView) {
        QLiveData<Float> qLiveData;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id._0d8_res_0x7f0aac0c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.textSwitcherPop = (DuxTextSwitcher) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.i9m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.flRounded = (RoundedFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.i0p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.flIndicator = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        DuxTextSwitcher duxTextSwitcher = this.textSwitcherPop;
        DuxTextSwitcher duxTextSwitcher2 = null;
        if (duxTextSwitcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textSwitcherPop");
            duxTextSwitcher = null;
        }
        ViewExtensionsKt.makeGone(duxTextSwitcher);
        ArrayList<String> textSwitchPopTexts = getTextSwitchPopTexts();
        if (textSwitchPopTexts != null && !textSwitchPopTexts.isEmpty()) {
            DuxTextSwitcher duxTextSwitcher3 = this.textSwitcherPop;
            if (duxTextSwitcher3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textSwitcherPop");
                duxTextSwitcher3 = null;
            }
            ViewExtensionsKt.LJIIIIZZ(duxTextSwitcher3);
            DuxTextSwitcher duxTextSwitcher4 = this.textSwitcherPop;
            if (duxTextSwitcher4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textSwitcherPop");
                duxTextSwitcher4 = null;
            }
            duxTextSwitcher4.LIZ(new C859610Xh6(new C859660XhB(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF")), Float.valueOf(12.0f), null, 12), new C859600Xh5(2000L, 5), new C859620Xh7(textSwitchPopTexts), null, false, 0, null, 422));
            DuxTextSwitcher duxTextSwitcher5 = this.textSwitcherPop;
            if (duxTextSwitcher5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textSwitcherPop");
            } else {
                duxTextSwitcher2 = duxTextSwitcher5;
            }
            duxTextSwitcher2.e = 0;
            duxTextSwitcher2.f = 0;
            duxTextSwitcher2.LIZIZ();
        }
        setStatusBarColor(0);
        load();
        AdFeedPlayerVM adFeedPlayerVM = getAdFeedPlayerVM();
        if (adFeedPlayerVM != null && (qLiveData = adFeedPlayerVM.z) != null) {
            qLiveData.postValue(Float.valueOf(getZoomHeight()));
        }
    }

    public final Bundle getParams(Aweme aweme, Context context, String str) {
        return AdProfilePageDelegate.LIZ().LJLLLL(aweme, context, str);
    }

    public final String getWebUrlByEnterMethod(Aweme aweme, String str, String str2) {
        return AdProfilePageDelegate.LIZ().LJLLLLLL(aweme, str, str2);
    }
}
