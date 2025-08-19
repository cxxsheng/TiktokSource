package com.ss.android.ugc.aweme.ad.container.container;

import X.C1544500qBZ;
import X.C1545680qDT;
import X.C1550810qLk;
import X.C1552850qP2;
import X.C1554190qRC;
import Y.ADListenerS715S0100000_31;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter;
import com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdContainerDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public C1554190qRC adParams;
    public BottomSheetBehavior<View> behavior;
    public BottomSheetDialog dialog;
    public RifleLoaderBuilder rifleLoader;
    public ViewGroup viewContainer;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ad/container/container/AdContainerDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AdContainerDialogFragment";
    }

    public final RifleLoaderBuilder getRifleLoader() {
        RifleLoaderBuilder rifleLoaderBuilder = this.rifleLoader;
        if (rifleLoaderBuilder != null) {
            return rifleLoaderBuilder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rifleLoader");
        return null;
    }

    private final void initBehavior() {
        BottomSheetBehavior<View> bottomSheetBehavior = this.behavior;
        BottomSheetBehavior<View> bottomSheetBehavior2 = null;
        if (bottomSheetBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("behavior");
            bottomSheetBehavior = null;
        }
        bottomSheetBehavior.setState(3);
        BottomSheetBehavior<View> bottomSheetBehavior3 = this.behavior;
        if (bottomSheetBehavior3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("behavior");
            bottomSheetBehavior3 = null;
        }
        bottomSheetBehavior3.setHideable(false);
        BottomSheetBehavior<View> bottomSheetBehavior4 = this.behavior;
        if (bottomSheetBehavior4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("behavior");
        } else {
            bottomSheetBehavior2 = bottomSheetBehavior4;
        }
        bottomSheetBehavior2.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0qRZ
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View dialog, float f) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View dialog, int i) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                if (i == 1) {
                    BottomSheetBehavior<View> bottomSheetBehavior5 = this.LIZ.behavior;
                    if (bottomSheetBehavior5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("behavior");
                        bottomSheetBehavior5 = null;
                    }
                    bottomSheetBehavior5.setState(3);
                }
            }
        });
    }

    public final AdContainerDialogFragment params(C1554190qRC params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.adParams = params;
        return this;
    }

    public final void setRifleLoader(RifleLoaderBuilder rifleLoaderBuilder) {
        Intrinsics.checkNotNullParameter(rifleLoaderBuilder, "<set-?>");
        this.rifleLoader = rifleLoaderBuilder;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            dismiss();
        }
    }

    private final void initView(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(0);
        frameLayout.setPadding(0, 0, 0, 0);
        this.viewContainer = frameLayout;
    }

    public final void setStatusBarColor(boolean z) {
        String skinType;
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null) {
            skinType = iHostContextDepend.getSkinType();
        } else {
            skinType = null;
        }
        if (Intrinsics.areEqual(skinType, "white")) {
            setStatusBarFont(z);
        }
    }

    private final void setStatusBarFont(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        if (getActivity() != null) {
            BottomSheetDialog bottomSheetDialog = this.dialog;
            BottomSheetDialog bottomSheetDialog2 = null;
            if (bottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
                bottomSheetDialog = null;
            }
            Window window = bottomSheetDialog.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                if (z) {
                    i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192;
                } else {
                    i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193);
                }
                if (i != iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility) {
                    BottomSheetDialog bottomSheetDialog3 = this.dialog;
                    if (bottomSheetDialog3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dialog");
                    } else {
                        bottomSheetDialog2 = bottomSheetDialog3;
                    }
                    Window window2 = bottomSheetDialog2.getWindow();
                    if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, i);
                    }
                }
            }
        }
    }

    private final void load(Bundle bundle) {
        Rifle.Companion companion = Rifle.Companion;
        C1554190qRC c1554190qRC = this.adParams;
        C1554190qRC c1554190qRC2 = null;
        if (c1554190qRC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            c1554190qRC = null;
        }
        String str = c1554190qRC.LIZIZ;
        if (str == null) {
            str = "";
        }
        RifleLoaderBuilder rifleLoaderBuilderWith = companion.with(str, new ContainerViewStrategy() { // from class: X.0qRa
            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
            public final ViewGroup.LayoutParams getLayoutParams() {
                return new ViewGroup.LayoutParams(-1, -1);
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
            public final ViewGroup getContainerView() {
                ViewGroup viewGroup = this.LIZ.viewContainer;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewContainer");
                    return null;
                }
                return viewGroup;
            }
        });
        C1554190qRC c1554190qRC3 = this.adParams;
        if (c1554190qRC3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            c1554190qRC3 = null;
        }
        String str2 = c1554190qRC3.LIZIZ;
        FeedAdLynxOptScene feedAdLynxOptScene = FeedAdLynxOptScene.AD_RIFLE_LAND_PAGE;
        C1552850qP2 c1552850qP2 = new C1552850qP2(str2, bundle, feedAdLynxOptScene);
        c1552850qP2.LIZLLL();
        rifleLoaderBuilderWith.params(c1552850qP2.LIZIZ());
        rifleLoaderBuilderWith.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0kah
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri, e);
                try {
                    this.a.dismissAllowingStateLoss();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.con.con.AdContainerDialogFragment$load$2", "olofa", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
        rifleLoaderBuilderWith.LJIILL = new OnContainerCloseCallback() { // from class: X.0qRY
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback
            public final void onClosed() {
                try {
                    this.LIZIZ.dismissAllowingStateLoss();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.con.con.AdContainerDialogFragment$load$3", "onClosed", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
        C1554190qRC c1554190qRC4 = this.adParams;
        if (c1554190qRC4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            c1554190qRC4 = null;
        }
        rifleLoaderBuilderWith.LJJIIJZLJL = c1554190qRC4.LIZLLL;
        C1554190qRC c1554190qRC5 = this.adParams;
        if (c1554190qRC5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            c1554190qRC5 = null;
        }
        rifleLoaderBuilderWith.LJJIZ = C1550810qLk.LIZ(c1554190qRC5.LIZIZ, feedAdLynxOptScene);
        setRifleLoader(rifleLoaderBuilderWith);
        C1554190qRC c1554190qRC6 = this.adParams;
        if (c1554190qRC6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            c1554190qRC6 = null;
        }
        if (c1554190qRC6.LJIIIIZZ != null) {
            RifleLoaderBuilder rifleLoader = getRifleLoader();
            C1554190qRC c1554190qRC7 = this.adParams;
            if (c1554190qRC7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adParams");
                c1554190qRC7 = null;
            }
            rifleLoader.resourceLoaderDepend(c1554190qRC7.LJIIIIZZ);
        } else {
            getRifleLoader().resourceLoaderDepend(new C1545680qDT());
        }
        C1554190qRC c1554190qRC8 = this.adParams;
        if (c1554190qRC8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            c1554190qRC8 = null;
        }
        IBridgeMethodProvider iBridgeMethodProvider = c1554190qRC8.LJI;
        if (iBridgeMethodProvider != null) {
            getRifleLoader().bridgeMethodProvider(iBridgeMethodProvider);
        }
        C1554190qRC c1554190qRC9 = this.adParams;
        if (c1554190qRC9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
        } else {
            c1554190qRC2 = c1554190qRC9;
        }
        ContextProviderFactory contextProviderFactory = c1554190qRC2.LJFF;
        if (contextProviderFactory != null) {
            getRifleLoader().LJ.merge(contextProviderFactory);
        }
        getRifleLoader().loadingViewSetter(new ILoadingViewSetter() { // from class: X.0qR3
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final int getGravity() {
                return 17;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final void onWebProgressUpdate(WebView webView, int i) {
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final void onLoadStart() {
                ILoadingViewSetter.DefaultImpls.onLoadStart(this);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final FrameLayout.LayoutParams getLayoutParams() {
                return ILoadingViewSetter.DefaultImpls.getLayoutParams(this);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final int[] getMargin() {
                return ILoadingViewSetter.DefaultImpls.getMargin(this);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final View getLoadingView(Context context) {
                return ILoadingViewSetter.DefaultImpls.getLoadingView(this, context);
            }
        });
        IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
        if (iAdHybridServiceLIZ != null) {
            RifleLoaderBuilder rifleLoader2 = getRifleLoader();
            iAdHybridServiceLIZ.LJI(rifleLoader2);
            if (rifleLoader2 != null) {
                rifleLoader2.load();
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        C1554190qRC c1554190qRC = this.adParams;
        if (c1554190qRC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            c1554190qRC = null;
        }
        Bundle bundle2 = c1554190qRC.LIZJ;
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.putBoolean("hide_nav_bar", true);
        bundle2.putInt("container_bg_color", 0);
        bundle2.putBoolean("hide_status_bar", false);
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        this.dialog = new BottomSheetDialog(context, R.style.__res_0x7f120298);
        Context context2 = getContext();
        if (context2 != null) {
            initView(context2);
        }
        BottomSheetDialog bottomSheetDialog = this.dialog;
        if (bottomSheetDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            bottomSheetDialog = null;
        }
        ViewGroup viewGroup = this.viewContainer;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewContainer");
            viewGroup = null;
        }
        bottomSheetDialog.setContentView(viewGroup);
        ViewGroup viewGroup2 = this.viewContainer;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewContainer");
            viewGroup2 = null;
        }
        Object parent = viewGroup2.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        View view = (View) parent;
        view.getLayoutParams().height = -1;
        view.setBackgroundColor(0);
        BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from(view);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        this.behavior = bottomSheetBehaviorFrom;
        initBehavior();
        BottomSheetDialog bottomSheetDialog2 = this.dialog;
        if (bottomSheetDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            bottomSheetDialog2 = null;
        }
        bottomSheetDialog2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0qRb
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.setStatusBarColor(true);
            }
        });
        BottomSheetDialog bottomSheetDialog3 = this.dialog;
        if (bottomSheetDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            bottomSheetDialog3 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(bottomSheetDialog3, new ADListenerS715S0100000_31(this, 0));
        load(bundle2);
        BottomSheetDialog bottomSheetDialog4 = this.dialog;
        if (bottomSheetDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            return null;
        }
        return bottomSheetDialog4;
    }
}
