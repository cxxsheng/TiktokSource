package com.bytedance.android.sif.container.xscreen;

import X.AbstractC1545270qCo;
import X.AbstractC1545290qCq;
import X.AbstractC1553150qPW;
import X.C0KXG;
import X.C1542390q8A;
import X.C1542410q8C;
import X.C1542440q8F;
import X.C1548050qHI;
import X.C1552460qOP;
import X.C1552480qOR;
import X.C1552500qOT;
import X.C1552520qOV;
import X.C1552530qOW;
import X.C1552540qOX;
import X.C1555930qU0;
import X.C19567211aF;
import X.InterfaceC1541730q76;
import X.InterfaceC1544340qBJ;
import X.InterfaceC1544350qBK;
import X.InterfaceC1544640qBn;
import X.InterfaceC1552550qOY;
import X.InterfaceC1553110qPS;
import Y.ARunnableS367S0100000_31;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.sif.Sif;
import com.bytedance.android.sif.container.xscreen.SifXScreenDialogFragment;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.NestedScrollBottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SifXScreenDialogFragment extends BaseXScreenDialogFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy collapsedHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 75));
    public AbstractC1545290qCq containerXScreenStrategy;
    public View realViewContainer;
    public InterfaceC1552550qOY sifHandler;
    public SifLoaderBuilder sifLoaderBuilder;

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment
    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = map.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) == null) {
                return null;
            }
            map.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/sif/container/xscreen/SifXScreenDialogFragment";
    }

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SifXScreenDialogFragment";
    }

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final SifLoaderBuilder getSifLoaderBuilder() {
        return this.sifLoaderBuilder;
    }

    public final void onBottomSheetHidden() {
        dismissAllowingStateLoss();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qOT] */
    private final C1552500qOT getLynxDelegate() {
        return new C1548050qHI() { // from class: X.0qOT
            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadSuccess(IKitViewService iKitViewService) {
                View viewRealView;
                SifXScreenDialogFragment sifXScreenDialogFragment = this.a;
                if (iKitViewService != null) {
                    viewRealView = iKitViewService.realView();
                } else {
                    viewRealView = null;
                }
                sifXScreenDialogFragment.setRealViewContainer(viewRealView);
                this.a.onLoadSuccess();
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qOV] */
    private final C1552520qOV getLynxScrollListener() {
        return new AbstractC1553150qPW() { // from class: X.0qOV
            @Override // X.AbstractC1553150qPW
            public final String LIZ() {
                return "lynx-landing-page-scroll-view-container";
            }

            @Override // X.AbstractC1553150qPW
            public final void LIZIZ(int i, int i2, int i3, int i4, float f, float f2) {
                this.LIZ.setScrollChanged(i2, i4);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qOW] */
    private final C1552530qOW getOnContainerCloseCallback() {
        return new InterfaceC1544350qBK() { // from class: X.0qOW
            @Override // X.InterfaceC1544350qBK
            public final void onClosed() {
                this.LIZ.onBottomSheetHidden();
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qOP] */
    private final C1552460qOP getWebDelegate() {
        return new InterfaceC1544640qBn() { // from class: X.0qOP
            @Override // X.InterfaceC1544640qBn
            public final void LIZ(IWebKitViewService iWebKitViewService) {
            }

            @Override // X.InterfaceC1544640qBn
            public final void LIZIZ(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
            }

            @Override // X.InterfaceC1544640qBn
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
            }

            @Override // X.InterfaceC1544640qBn
            public final void onPageFinished(WebView webView, String str) {
                this.LIZ.onLoadSuccess();
            }

            @Override // X.InterfaceC1544640qBn
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                this.LIZ.setRealViewContainer(webView);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qOX] */
    private final C1552540qOX getWebScrollListener() {
        return new InterfaceC1544340qBJ() { // from class: X.0qOX
            @Override // X.InterfaceC1544340qBJ
            public final void onScrollChanged(int i, int i2, int i3, int i4, int i5, int i6) {
                this.LIZ.setScrollChanged(i2, i4);
            }
        };
    }

    public final void onBottomSheetExpanded() {
        setFragmentRoundCorner(0);
    }

    private final int getCollapsedHeight() {
        return ((Number) this.collapsedHeight$delegate.getValue()).intValue();
    }

    public final void onBottomSheetCollapsed() {
        if (splitSize() != 10.0f) {
            setFragmentRoundCorner(16);
        }
    }

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment
    public C1555930qU0 getXScreenConfig() {
        InterfaceC1541730q76 interfaceC1541730q76;
        AbstractC1545290qCq abstractC1545290qCq;
        SifLoaderBuilder sifLoaderBuilder = this.sifLoaderBuilder;
        final BottomSheetBehavior.BottomSheetCallback bottomSheetCallbackLIZJ = null;
        if (sifLoaderBuilder != null) {
            interfaceC1541730q76 = sifLoaderBuilder.LIZIZ;
        } else {
            interfaceC1541730q76 = null;
        }
        if ((interfaceC1541730q76 instanceof AbstractC1545290qCq) && (abstractC1545290qCq = (AbstractC1545290qCq) interfaceC1541730q76) != null) {
            bottomSheetCallbackLIZJ = abstractC1545290qCq.LIZJ();
        }
        return new C1555930qU0(R.layout.__res_0x7f0d350f, getCollapsedHeight(), new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0qOQ
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                BottomSheetBehavior.BottomSheetCallback bottomSheetCallback = bottomSheetCallbackLIZJ;
                if (bottomSheetCallback != null) {
                    bottomSheetCallback.onSlide(bottomSheet, f);
                }
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            this.LIZ.onBottomSheetHidden();
                        }
                    } else {
                        this.LIZ.onBottomSheetCollapsed();
                    }
                } else {
                    this.LIZ.onBottomSheetExpanded();
                }
                BottomSheetBehavior.BottomSheetCallback bottomSheetCallback = bottomSheetCallbackLIZJ;
                if (bottomSheetCallback != null) {
                    bottomSheetCallback.onStateChanged(bottomSheet, i);
                }
            }
        });
    }

    public final void onLoadSuccess() {
        Boolean boolValueOf;
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        if (c1542440q8F != null) {
            boolValueOf = Boolean.valueOf(c1542440q8F.LJIIL());
        } else {
            boolValueOf = null;
        }
        if (C0KXG.LIZ(boolValueOf)) {
            C1542390q8A.LIZ.getClass();
            if (C1542390q8A.LIZJ) {
                ExtensionsKt.runOnUiThread(new ARunnableS367S0100000_31(this, 2));
            }
        }
    }

    public final float splitSize() {
        AbstractC1545290qCq abstractC1545290qCq = this.containerXScreenStrategy;
        if (abstractC1545290qCq == null || this.sifLoaderBuilder == null || abstractC1545290qCq.LIZIZ() <= 0.0f) {
            return 7.0f;
        }
        if (abstractC1545290qCq.LIZIZ() >= 10.0f) {
            return 10.0f;
        }
        return abstractC1545290qCq.LIZIZ();
    }

    private final void initSifView() {
        InterfaceC1552550qOY interfaceC1552550qOY;
        final FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContainerView(), R.id.ggv);
        SifLoaderBuilder sifLoaderBuilder = this.sifLoaderBuilder;
        if (sifLoaderBuilder != null) {
            sifLoaderBuilder.LIZIZ = new AbstractC1545270qCo() { // from class: X.0qCt
                @Override // X.AbstractC1545270qCo
                public final ViewGroup LIZ() {
                    FrameLayout solidContainerView = frameLayout;
                    Intrinsics.checkNotNullExpressionValue(solidContainerView, "solidContainerView");
                    return solidContainerView;
                }
            };
            sifLoaderBuilder.LJII = getLynxDelegate();
            sifLoaderBuilder.LJI = getWebDelegate();
            sifLoaderBuilder.LJIILLIIL = getLynxScrollListener();
            sifLoaderBuilder.LJIIL = getWebScrollListener();
            sifLoaderBuilder.LJIIJJI = getOnContainerCloseCallback();
            Lazy<Sif> lazy = Sif.LIZIZ;
            InterfaceC1553110qPS interfaceC1553110qPSLIZIZ = C1542410q8C.LIZIZ(sifLoaderBuilder);
            if (interfaceC1553110qPSLIZIZ instanceof InterfaceC1552550qOY) {
                interfaceC1552550qOY = (InterfaceC1552550qOY) interfaceC1553110qPSLIZIZ;
            } else {
                interfaceC1552550qOY = null;
            }
            this.sifHandler = interfaceC1552550qOY;
        }
    }

    public final void setSifLoaderBuilder(SifLoaderBuilder sifLoaderBuilder) {
        this.sifLoaderBuilder = sifLoaderBuilder;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AbstractC1545290qCq abstractC1545290qCq = this.containerXScreenStrategy;
        boolean z = true;
        if (abstractC1545290qCq != null) {
            z = true ^ (abstractC1545290qCq instanceof C1552480qOR);
        }
        setCancelable(z);
    }

    public static final void onLoadSuccess$lambda$4(SifXScreenDialogFragment this$0) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this$0.getContainerView(), R.id.ggv);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams.height = -2;
        }
    }

    public final void bind(SifLoaderBuilder sifLoaderBuilder) {
        AbstractC1545290qCq abstractC1545290qCq;
        Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
        this.sifLoaderBuilder = sifLoaderBuilder;
        InterfaceC1541730q76 interfaceC1541730q76 = sifLoaderBuilder.LIZIZ;
        if (interfaceC1541730q76 instanceof AbstractC1545290qCq) {
            abstractC1545290qCq = (AbstractC1545290qCq) interfaceC1541730q76;
        } else {
            abstractC1545290qCq = null;
        }
        this.containerXScreenStrategy = abstractC1545290qCq;
    }

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
        }
        AbstractC1545290qCq abstractC1545290qCq = this.containerXScreenStrategy;
        if (abstractC1545290qCq != null) {
            abstractC1545290qCq.LIZLLL(dialogOnCreateDialog);
        }
        getContainerView().setBackgroundColor(-1);
        return dialogOnCreateDialog;
    }

    private final void setFragmentRoundCorner(final int i) {
        Boolean bool;
        if (this.containerXScreenStrategy != null) {
            bool = Boolean.FALSE;
        } else {
            bool = null;
        }
        if (!C0KXG.LIZ(bool)) {
            return;
        }
        View itemView = getContainerView();
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        itemView.setOutlineProvider(new ViewOutlineProvider() { // from class: X.045y
            public final /* synthetic */ boolean LIZIZ = true;
            public final /* synthetic */ boolean LIZJ = false;
            public final /* synthetic */ boolean LIZLLL = true;
            public final /* synthetic */ boolean LJ = false;

            /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0056 A[PHI: r4
              0x0056: PHI (r4v1 int) = (r4v0 int), (r4v3 int) binds: [B:25:0x0053, B:8:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // android.view.ViewOutlineProvider
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void getOutline(android.view.View r10, android.graphics.Outline r11) {
                /*
                    r9 = this;
                    java.lang.String r0 = "view"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r0 = "outline"
                    r3 = r11
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    int r0 = r3
                    float r2 = (float) r0
                    android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
                    android.util.DisplayMetrics r1 = r0.getDisplayMetrics()
                    r0 = 1
                    float r8 = android.util.TypedValue.applyDimension(r0, r2, r1)
                    int r2 = (int) r8
                    boolean r1 = r9.LIZIZ
                    if (r1 != 0) goto L52
                    boolean r0 = r9.LIZJ
                    if (r0 != 0) goto L52
                    int r4 = -r2
                L25:
                    boolean r0 = r9.LIZLLL
                    if (r0 != 0) goto L56
                    int r5 = -r2
                L2a:
                    boolean r0 = r9.LIZLLL
                    if (r0 != 0) goto L4d
                    boolean r0 = r9.LJ
                    if (r0 != 0) goto L4d
                    int r6 = r10.getWidth()
                    int r6 = r6 + r2
                L37:
                    boolean r0 = r9.LIZJ
                    if (r0 != 0) goto L48
                    boolean r0 = r9.LJ
                    if (r0 != 0) goto L48
                    int r7 = r10.getHeight()
                    int r7 = r7 + r2
                L44:
                    r3.setRoundRect(r4, r5, r6, r7, r8)
                    return
                L48:
                    int r7 = r10.getHeight()
                    goto L44
                L4d:
                    int r6 = r10.getWidth()
                    goto L37
                L52:
                    r4 = 0
                    if (r1 != 0) goto L56
                    goto L25
                L56:
                    r5 = 0
                    goto L2a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C10847045y.getOutline(android.view.View, android.graphics.Outline):void");
            }
        });
        itemView.setClipToOutline(true);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        InterfaceC1544350qBK interfaceC1544350qBK;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        InterfaceC1552550qOY interfaceC1552550qOY = this.sifHandler;
        if (interfaceC1552550qOY != null) {
            interfaceC1552550qOY.onViewDismiss();
        }
        InterfaceC1552550qOY interfaceC1552550qOY2 = this.sifHandler;
        if (interfaceC1552550qOY2 != null) {
            interfaceC1552550qOY2.release();
        }
        SifLoaderBuilder sifLoaderBuilder = this.sifLoaderBuilder;
        if (sifLoaderBuilder != null && (interfaceC1544350qBK = sifLoaderBuilder.LJIIJJI) != null) {
            getContext();
            interfaceC1544350qBK.onClosed();
        }
    }

    public final void setRealViewContainer(View view) {
        this.realViewContainer = view;
        if (splitSize() == 10.0f) {
            NestedScrollBottomSheetBehavior<View> behavior = getBehavior();
            if (behavior != null) {
                behavior.setState(3);
            }
            setFragmentRoundCorner(0);
            return;
        }
        setFragmentRoundCorner(16);
    }

    @Override // com.bytedance.ies.android.xscreen.BaseXScreenDialogFragment
    public void onCreativeXScreenView(View containerView) {
        Boolean boolValueOf;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        if (c1542440q8F != null) {
            boolValueOf = Boolean.valueOf(c1542440q8F.LJIIL());
        } else {
            boolValueOf = null;
        }
        if (C0KXG.LIZ(boolValueOf)) {
            C1542390q8A.LIZ.getClass();
            if (C1542390q8A.LIZJ && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContainerView(), R.id.ggv)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                layoutParams.height = getCollapsedHeight();
            }
        }
        NestedScrollBottomSheetBehavior<View> behavior = getBehavior();
        if (behavior != null) {
            behavior.setHideable(isCancelable());
        }
        initSifView();
    }

    public final void setScrollChanged(int i, int i2) {
        View view;
        if (i2 != 0 ? i > 0 : i > 0) {
            NestedScrollBottomSheetBehavior<View> behavior = getBehavior();
            if (behavior != null && behavior.getState() == 3) {
                NestedScrollBottomSheetBehavior<View> behavior2 = getBehavior();
                if (behavior2 == null || (view = this.realViewContainer) == null) {
                    return;
                }
                behavior2.setCustomNestedScrollingChildRef(new WeakReference<>(view));
                return;
            }
        }
        NestedScrollBottomSheetBehavior<View> behavior3 = getBehavior();
        if (behavior3 != null) {
            behavior3.setCustomNestedScrollingChildRef(null);
        }
    }
}
