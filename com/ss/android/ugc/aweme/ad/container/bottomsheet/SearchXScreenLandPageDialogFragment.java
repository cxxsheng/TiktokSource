package com.ss.android.ugc.aweme.ad.container.bottomsheet;

import X.C0XNL;
import X.C0YV0;
import X.C10W6;
import X.C1301070jqw;
import X.C1554000qQt;
import X.C1554480qRf;
import X.C1555930qU0;
import X.C1569680qqB;
import X.C1673830tYA;
import X.C193I;
import X.C2227308hI;
import X.InterfaceC1569490qps;
import Y.ACListenerS58S0100000_21;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.NestedScrollBottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.container.api.pad.IAdProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.container.bottomsheet.SearchXScreenLandPageDialogFragment;
import com.ss.android.ugc.aweme.ad.container.profile.delegate.AdProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.LandingPageSheet;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdManager;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SearchXScreenLandPageDialogFragment extends BaseXScreenDialogFragment implements View.OnClickListener {
    public Aweme aweme;
    public View bottomArea;
    public C0YV0 bottomBarManager;
    public Bundle bundle;
    public boolean dismissFromSlide;
    public String enterMethod;
    public String eventType;
    public FrameLayout flIndicator;
    public RoundedFrameLayout flRounded;
    public InterfaceC1569490qps fragment;
    public boolean fullScreenFromClick;
    public boolean isFullScreen;
    public View realView;
    public ViewGroup sifTitleBarContainer;
    public final Lazy isDoubleColumnType$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 264));
    public final Lazy zoomHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 68));
    public final Lazy adFeedPlayerVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 263));

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ad/container/bottomsheet/SearchXScreenLandPageDialogFragment";
    }

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchXScreenLandPageDialogFragment";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_ad_container_bottomsheet_SearchXScreenLandPageDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final boolean isFullScreen() {
        return this.isFullScreen;
    }

    private final String getReferByColumnType() {
        if (isDoubleColumnType()) {
            return "six_split_screen";
        }
        return "seven_split_screen";
    }

    private final boolean isDoubleColumnType() {
        return ((Boolean) this.isDoubleColumnType$delegate.getValue()).booleanValue();
    }

    public final AdFeedPlayerVM getAdFeedPlayerVM() {
        return (AdFeedPlayerVM) this.adFeedPlayerVM$delegate.getValue();
    }

    public final float getZoomHeight() {
        return ((Number) this.zoomHeight$delegate.getValue()).floatValue();
    }

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment
    public C1555930qU0 getXScreenConfig() {
        return new C1555930qU0(R.layout.__res_0x7f0d3258, (int) getZoomHeight(), new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0qqH
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View p0, float f) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.LIZ.onBottomSheetDragging(f);
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View p0, int i) throws JSONException {
                Intrinsics.checkNotNullParameter(p0, "p0");
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            this.LIZ.onBottomSheetDismissed();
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

    private final ViewGroup getXScreenContainerView() {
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

    private final void hideTitleBar() {
        Window window;
        RoundedFrameLayout roundedFrameLayout = this.flRounded;
        if (roundedFrameLayout != null) {
            roundedFrameLayout.setRadius((int) UIUtils.dip2Px(getContext(), 16.0f));
        }
        setStatusBarColor(0);
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        C1301070jqw.LIZ(window, false);
    }

    public final void onBottomSheetDismissed() {
        AwemeRawAd awemeRawAdLIZIZ;
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme aweme = this.aweme;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        iAdLogServiceLJI.onAdEventWithRefer("landing_page", "slide_down", awemeRawAdLIZIZ, getReferByColumnType()).LJIIIZ();
        this.dismissFromSlide = true;
        dismiss();
    }

    private final boolean shouldShowBottomArea() {
        AwemeRawAd awemeRawAdLIZIZ;
        SearchData searchAdData;
        LandingPageSheet landingPageSheet;
        Integer numValueOf;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ2;
        PkgInfos pkgInfos;
        Aweme aweme2 = this.aweme;
        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (searchAdData = awemeRawAdLIZIZ.getSearchAdData()) != null && (landingPageSheet = searchAdData.getLandingPageSheet()) != null && (numValueOf = Integer.valueOf(landingPageSheet.getLandingPageSheetType())) != null) {
            if (numValueOf.intValue() == 1 || (numValueOf.intValue() == 3 && (aweme = this.aweme) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (pkgInfos = awemeRawAdLIZIZ2.getPkgInfos()) != null && !TextUtils.isEmpty(pkgInfos.getAppName()) && !TextUtils.isEmpty(pkgInfos.getDeveloperName()) && !TextUtils.isEmpty(pkgInfos.getVersionName()) && !TextUtils.isEmpty(pkgInfos.getPermissionUrl()) && !TextUtils.isEmpty(pkgInfos.getPolicyUrl()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void onBottomSheetCollapsed() throws JSONException {
        String aid;
        C1673830tYA<String> c1673830tYA;
        View view;
        hideTitleBar();
        FrameLayout frameLayout = this.flIndicator;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        if (shouldShowBottomArea() && (view = this.bottomArea) != null) {
            view.setVisibility(0);
        }
        IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
        FragmentActivity activity = getActivity();
        Aweme aweme = this.aweme;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        iInterceptVideoPlayLIZJ.LIZIZ(false, "general_search", "BottomSheetDialogFragment", activity, false, true, aid);
        AdFeedPlayerVM adFeedPlayerVM = getAdFeedPlayerVM();
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.o) != null) {
            Aweme aweme2 = this.aweme;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            c1673830tYA.setValue(aid2);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        ExtensionsKt.LJ(jSONObject, "state", 2);
        EventCenter.enqueueEvent(new Event("ad.searchADLandingPageState", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }

    private final void load() {
        FragmentActivity fragmentActivity;
        IAdProfilePageDelegate iAdProfilePageDelegateLIZ;
        AwemeRawAd awemeRawAdLIZIZ;
        Context context = getContext();
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || (iAdProfilePageDelegateLIZ = AdProfilePageDelegate.LIZ()) == null) {
            return;
        }
        this.fragment = this.fragment;
        final String webUrlByEnterMethod = getWebUrlByEnterMethod(this.aweme, this.enterMethod, this.eventType);
        if (webUrlByEnterMethod != null && webUrlByEnterMethod.length() != 0) {
            Bundle params = getParams(this.aweme, fragmentActivity, this.eventType);
            String string = params.getString("qpon_landing_bg_url");
            if (string == null) {
                string = webUrlByEnterMethod;
            }
            final InterfaceC1569490qps interfaceC1569490qpsLJLLL = iAdProfilePageDelegateLIZ.LJLLL(string);
            C1554480qRf c1554480qRfPackNativeSiteConfig = packNativeSiteConfig(this.aweme);
            params.putInt("is_common_entrance", 1);
            params.putBoolean("hide_comment_tab", true);
            interfaceC1569490qpsLJLLL.LIZLLL(fragmentActivity, webUrlByEnterMethod, params, c1554480qRfPackNativeSiteConfig, CommonAdUtilsKt.LJIILIIL(this.aweme), null, new Runnable() { // from class: X.0qqI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.dismissAllowingStateLoss();
                }
            }, new ALambdaS915S0100000_31(this, 118), null, null, getChildFragmentManager(), null);
            final C1569680qqB c1569680qqB = new C1569680qqB(fragmentActivity, params, new ALambdaS862S0100000_31(this, 265), null, null, null, false, null, null, null, 1016);
            interfaceC1569490qpsLJLLL.LJ(new BaseProfilePageDelegate(c1569680qqB) { // from class: X.0qVC
                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJIIIIZZ(IKitViewService iKitViewService) {
                    View viewRealView;
                    SearchXScreenLandPageDialogFragment searchXScreenLandPageDialogFragment = this.LIZJ;
                    if (iKitViewService != null) {
                        viewRealView = iKitViewService.realView();
                    } else {
                        viewRealView = null;
                    }
                    searchXScreenLandPageDialogFragment.realView = viewRealView;
                }

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJIILL(View view) {
                    ViewGroup viewGroupJh;
                    QLiveData<Float> qLiveData;
                    SearchXScreenLandPageDialogFragment searchXScreenLandPageDialogFragment = this.LIZJ;
                    InterfaceC1553110qPS interfaceC1553110qPS = this.LIZ.LJIIIZ;
                    if (interfaceC1553110qPS != null) {
                        viewGroupJh = interfaceC1553110qPS.jh();
                    } else {
                        viewGroupJh = null;
                    }
                    searchXScreenLandPageDialogFragment.sifTitleBarContainer = viewGroupJh;
                    if (view != null) {
                        view.setPadding(0, 0, 0, 0);
                    }
                    interfaceC1569490qpsLJLLL.LIZ(webUrlByEnterMethod, null);
                    this.LIZJ.bindBottomArea();
                    AdFeedPlayerVM adFeedPlayerVM = this.LIZJ.getAdFeedPlayerVM();
                    if (adFeedPlayerVM != null && (qLiveData = adFeedPlayerVM.z) != null) {
                        qLiveData.postValue(Float.valueOf(this.LIZJ.getZoomHeight()));
                    }
                }

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJI(SchemaModelUnion schemaModelUnion) {
                    ViewGroup viewGroupJh;
                    View viewLIZIZ;
                    Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                    InterfaceC1553110qPS interfaceC1553110qPS = this.LIZ.LJIIIZ;
                    if (interfaceC1553110qPS != null && (viewLIZIZ = interfaceC1553110qPS.LIZIZ()) != null) {
                        viewLIZIZ.setVisibility(8);
                    }
                    InterfaceC1553110qPS interfaceC1553110qPS2 = this.LIZ.LJIIIZ;
                    if (interfaceC1553110qPS2 != null && (viewGroupJh = interfaceC1553110qPS2.jh()) != null) {
                        viewGroupJh.setVisibility(8);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ.getContainerView(), R.id.v9v);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ.getContainerView(), R.id.v91);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                    }
                }

                @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
                public final void LJIIL(int i, int i2) {
                    if (i2 != 0 ? i > 0 : i > 0) {
                        NestedScrollBottomSheetBehavior<View> behavior = this.LIZJ.getBehavior();
                        if (behavior != null && behavior.getState() == 3) {
                            NestedScrollBottomSheetBehavior<View> behavior2 = this.LIZJ.getBehavior();
                            if (behavior2 == null) {
                                return;
                            }
                            behavior2.setCustomNestedScrollingChildRef(new WeakReference<>(this.LIZJ.realView));
                            return;
                        }
                    }
                    NestedScrollBottomSheetBehavior<View> behavior3 = this.LIZJ.getBehavior();
                    if (behavior3 != null) {
                        behavior3.setCustomNestedScrollingChildRef(null);
                    }
                }
            });
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme aweme = this.aweme;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            iAdLogServiceLJI.onAdEventWithRefer("landing_page", "othershow", awemeRawAdLIZIZ, getReferByColumnType()).LJIIIZ();
            return;
        }
        super.dismiss();
    }

    public final void onBottomSheetExpanded() throws JSONException {
        Window window;
        String aid;
        C1673830tYA<String> c1673830tYA;
        String aid2;
        RoundedFrameLayout roundedFrameLayout = this.flRounded;
        if (roundedFrameLayout != null) {
            roundedFrameLayout.setRadius(0);
        }
        setStatusBarColor(-1);
        Dialog dialog = getDialog();
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        C1301070jqw.LIZ(window, true);
        FrameLayout frameLayout = this.flIndicator;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        View view = this.bottomArea;
        if (view != null) {
            view.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContainerView(), R.id.v91);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        ViewGroup viewGroup = this.sifTitleBarContainer;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
        FragmentActivity activity = getActivity();
        Aweme aweme = this.aweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        iInterceptVideoPlayLIZJ.LIZIZ(true, "general_search", "BottomSheetDialogFragment", activity, false, true, aid);
        AdFeedPlayerVM adFeedPlayerVM = getAdFeedPlayerVM();
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.n) != null) {
            Aweme aweme2 = this.aweme;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            c1673830tYA.setValue(aid2);
        }
        if (this.fullScreenFromClick) {
            this.fullScreenFromClick = false;
            return;
        }
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme aweme3 = this.aweme;
        if (aweme3 != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3);
        }
        iAdLogServiceLJI.onAdEventWithRefer("landing_page", "slide_up", awemeRawAdLIZIZ, getReferByColumnType()).LJIIIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        ExtensionsKt.LJ(jSONObject, "state", 1);
        EventCenter.enqueueEvent(new Event("ad.searchADLandingPageState", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }

    public final void bindBottomArea() {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        AwemeRawAd awemeRawAdLIZIZ;
        String buttonText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        SearchAdDownloadButton searchAdDownloadButton;
        View view;
        String buttonText2;
        AwemeRawAd awemeRawAdLIZIZ2;
        SearchData searchAdData;
        LandingPageSheet landingPageSheet;
        TextView textView2;
        String mainTitle;
        AwemeRawAd awemeRawAdLIZIZ3;
        TextView textView3;
        String nickname;
        User author;
        SmartImageView smartImageView;
        if (!shouldShowBottomArea()) {
            View view2 = this.bottomArea;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        User author2 = null;
        this.bottomArea = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3257, null, false);
        ViewGroup xScreenContainerView = getXScreenContainerView();
        if (xScreenContainerView != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            xScreenContainerView.addView(this.bottomArea, layoutParams);
        }
        View view3 = this.bottomArea;
        if (view3 != null && (smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.user_avatar)) != null) {
            Aweme aweme = this.aweme;
            if (aweme != null) {
                author2 = aweme.getAuthor();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(C10W6.LIZ(author2)));
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
        View view4 = this.bottomArea;
        String str = "";
        if (view4 != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.user_name)) != null) {
            Aweme aweme2 = this.aweme;
            if (aweme2 == null || (author = aweme2.getAuthor()) == null || (nickname = author.getNickname()) == null) {
                nickname = "";
            }
            textView3.setText(nickname);
        }
        View view5 = this.bottomArea;
        if (view5 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._30r_res_0x7f0ac294)) != null) {
            Aweme aweme3 = this.aweme;
            if (aweme3 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3)) == null || (mainTitle = awemeRawAdLIZIZ3.getMainTitle()) == null) {
                mainTitle = "";
            }
            textView2.setText(mainTitle);
        }
        Aweme aweme4 = this.aweme;
        if (aweme4 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && (searchAdData = awemeRawAdLIZIZ2.getSearchAdData()) != null && (landingPageSheet = searchAdData.getLandingPageSheet()) != null && landingPageSheet.getLandingPageSheetType() == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View view6 = this.bottomArea;
            if (view6 != null && (searchAdDownloadButton = (SearchAdDownloadButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.w08)) != null) {
                searchAdDownloadButton.setVisibility(0);
                ViewGroup xScreenContainerView2 = getXScreenContainerView();
                Aweme aweme5 = this.aweme;
                C0YV0 c0yv0 = new C0YV0(xScreenContainerView2, aweme5);
                this.bottomBarManager = c0yv0;
                c0yv0.LJ = searchAdDownloadButton;
                AwemeRawAdManager.INSTANCE.getClass();
                AwemeRawAd awemeRawAdLIZ = AwemeRawAdManager.LIZ(aweme5);
                c0yv0.LIZJ = awemeRawAdLIZ;
                searchAdDownloadButton.b = false;
                searchAdDownloadButton.c = 0;
                searchAdDownloadButton.h = awemeRawAdLIZ;
                TextView textView4 = (TextView) searchAdDownloadButton.D1(R.id.y1f);
                if (textView4 != null && awemeRawAdLIZ != null && (buttonText2 = awemeRawAdLIZ.getButtonText()) != null) {
                    textView4.setText(buttonText2);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchAdDownloadButton, new ACListenerS58S0100000_21(c0yv0, 0));
                C0YV0 c0yv02 = this.bottomBarManager;
                if (c0yv02 != null && (view = c0yv02.LIZ) != null && view.getContext() != null) {
                    c0yv02.LIZ();
                    String strLIZIZ = C193I.LIZIZ(c0yv02.LIZJ);
                    c0yv02.LIZLLL = strLIZIZ;
                    if (strLIZIZ != null && strLIZIZ.length() != 0) {
                        AppDownloadServiceDelegate.LJIIL().LJIIJ().bind(c0yv02.hashCode(), c0yv02.LJFF, AppDownloadServiceDelegate.LJIIL().createDownloadModel(c0yv02.LIZ.getContext(), c0yv02.LIZJ));
                    }
                }
            }
            View view7 = this.bottomArea;
            if (view7 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.fyc)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        } else {
            View view8 = this.bottomArea;
            if (view8 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.fyc)) != null) {
                textView.setVisibility(0);
                Aweme aweme6 = this.aweme;
                if (aweme6 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme6)) != null && (buttonText = awemeRawAdLIZIZ.getButtonText()) != null) {
                    str = buttonText;
                }
                textView.setText(str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
            }
            View view9 = this.bottomArea;
            if (view9 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.w08)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
        View view10 = this.bottomArea;
        if (view10 != null) {
            view10.setVisibility(0);
        }
        View view11 = this.bottomArea;
        if (view11 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view11, this);
        }
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setBundle(Bundle bundle) {
        this.bundle = bundle;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEventType(String str) {
        this.eventType = str;
    }

    public final void setFullScreen(boolean z) {
        this.isFullScreen = z;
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
        AwemeRawAd awemeRawAdLIZIZ2;
        NativeSiteConfig nativeSiteConfig;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (nativeSiteConfig = awemeRawAdLIZIZ2.getNativeSiteConfig()) == null) {
            return null;
        }
        List<String> geckoChannel = nativeSiteConfig.getGeckoChannel();
        List<String> secondPageGeckoChannel = nativeSiteConfig.getSecondPageGeckoChannel();
        String lynxScheme = nativeSiteConfig.getLynxScheme();
        if (lynxScheme == null) {
            return null;
        }
        return new C1554480qRf(new C1554000qQt(geckoChannel, secondPageGeckoChannel, lynxScheme), awemeRawAdLIZIZ.getNativeSiteAdInfo(), awemeRawAdLIZIZ.getAppData());
    }

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment
    public void onCreativeXScreenView(View containerView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.flRounded = (RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.i9m);
        this.flIndicator = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.i0p);
        int iHashCode = 0;
        setStatusBarColor(0);
        load();
        PhotosScaleService photosScaleService = PhotosScaleService.INSTANCE;
        PhotoScaleScene photoScaleScene = PhotoScaleScene.AD_LANDING_PAGE;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            iHashCode = activity.hashCode();
        }
        photosScaleService.LJ(true, photoScaleScene, iHashCode);
    }

    public final void replaceRifleFragment(Fragment fragment) {
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.replace(R.id.lpe, fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.bot2.sea233", "repriffr", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void com_ss_android_ugc_aweme_ad_container_bottomsheet_SearchXScreenLandPageDialogFragment__onClick$___twin___(View view) {
        Integer numValueOf;
        String str;
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.bsm || numValueOf.intValue() == R.id.fyc) {
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                Aweme aweme = this.aweme;
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                }
                if (view != null && view.getId() == R.id.fyc) {
                    str = "bt_structure_button";
                } else {
                    str = "other_structure_button";
                }
                iAdLogServiceLJI.onAdEventWithRefer("landing_page", "click", awemeRawAdLIZIZ, str).LJIIIZ();
                NestedScrollBottomSheetBehavior<View> behavior = getBehavior();
                if (behavior != null) {
                    behavior.setState(3);
                }
                this.fullScreenFromClick = true;
                ViewGroup xScreenContainerView = getXScreenContainerView();
                if (xScreenContainerView != null) {
                    xScreenContainerView.requestLayout();
                }
            }
        }
    }

    public final void onBottomSheetDragging(float f) {
        View view;
        C1673830tYA<String> c1673830tYA;
        String aid;
        QLiveData<Pair<Float, Float>> qLiveData;
        float f2 = 1;
        float zoomHeight = getZoomHeight() * (f2 + f);
        AdFeedPlayerVM adFeedPlayerVM = getAdFeedPlayerVM();
        if (adFeedPlayerVM != null && (qLiveData = adFeedPlayerVM.y) != null) {
            qLiveData.postValue(new Pair<>(Float.valueOf(zoomHeight), Float.valueOf(getZoomHeight())));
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
        FrameLayout frameLayout = this.flIndicator;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        setStatusBarColor(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContainerView(), R.id.v91);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        ViewGroup viewGroup = this.sifTitleBarContainer;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        if (shouldShowBottomArea() && (view = this.bottomArea) != null) {
            view.setVisibility(0);
        }
        View view2 = this.bottomArea;
        if (view2 != null) {
            view2.setAlpha(f2 - Math.abs(f));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        String aid;
        int iHashCode;
        C1673830tYA<String> c1673830tYA;
        String aid2;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
        FragmentActivity activity = getActivity();
        Aweme aweme = this.aweme;
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        iInterceptVideoPlayLIZJ.LIZIZ(false, "general_search", "BottomSheetDialogFragment", activity, false, true, aid);
        AdFeedPlayerVM adFeedPlayerVM = getAdFeedPlayerVM();
        if (adFeedPlayerVM != null && (qLiveData = adFeedPlayerVM.A) != null) {
            qLiveData.postValue(Boolean.TRUE);
        }
        AdFeedPlayerVM adFeedPlayerVM2 = getAdFeedPlayerVM();
        if (adFeedPlayerVM2 != null && (c1673830tYA = adFeedPlayerVM2.o) != null) {
            Aweme aweme2 = this.aweme;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            c1673830tYA.setValue(aid2);
        }
        InterfaceC1569490qps interfaceC1569490qps = this.fragment;
        if (interfaceC1569490qps != null) {
            interfaceC1569490qps.onHide();
        }
        PhotosScaleService photosScaleService = PhotosScaleService.INSTANCE;
        PhotoScaleScene photoScaleScene = PhotoScaleScene.AD_LANDING_PAGE;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            iHashCode = activity2.hashCode();
        } else {
            iHashCode = 0;
        }
        photosScaleService.LJ(false, photoScaleScene, iHashCode);
        if (!this.dismissFromSlide) {
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme aweme3 = this.aweme;
            if (aweme3 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3);
            }
            iAdLogServiceLJI.onAdEventWithRefer("landing_page", "close", awemeRawAdLIZIZ, "blank").LJIIIZ();
        }
        C0YV0 c0yv0 = this.bottomBarManager;
        if (c0yv0 != null) {
            c0yv0.LIZ();
        }
        super.onDismiss(dialog);
    }

    public static void com_ss_android_ugc_aweme_ad_container_bottomsheet_SearchXScreenLandPageDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(SearchXScreenLandPageDialogFragment searchXScreenLandPageDialogFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_ad_container_bottomsheet_SearchXScreenLandPageDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(searchXScreenLandPageDialogFragment, view);
        } else {
            OperateMonitor.onClick(view, searchXScreenLandPageDialogFragment.getClass().getName());
            com_ss_android_ugc_aweme_ad_container_bottomsheet_SearchXScreenLandPageDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(searchXScreenLandPageDialogFragment, view);
        }
    }

    public static void com_ss_android_ugc_aweme_ad_container_bottomsheet_SearchXScreenLandPageDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(SearchXScreenLandPageDialogFragment searchXScreenLandPageDialogFragment, View view) {
        String simpleName;
        searchXScreenLandPageDialogFragment.com_ss_android_ugc_aweme_ad_container_bottomsheet_SearchXScreenLandPageDialogFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(searchXScreenLandPageDialogFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.bot2.sea233", "com_ss_android_ugc_aweme_ad_container_bottomsheet_SearchXScreenLandPageDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final Bundle getParams(Aweme aweme, Context context, String str) {
        return AdProfilePageDelegate.LIZ().LJLLLL(aweme, context, str);
    }

    public final String getWebUrlByEnterMethod(Aweme aweme, String str, String str2) {
        return AdProfilePageDelegate.LIZ().LJLLLLLL(aweme, str, str2);
    }
}
