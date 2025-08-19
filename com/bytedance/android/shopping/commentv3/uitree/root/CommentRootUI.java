package com.bytedance.android.shopping.commentv3.uitree.root;

import X.C03KW;
import X.C15QQ;
import X.C15QZ;
import X.C15RF;
import X.C15RP;
import X.C20558915Qa;
import X.C20559515Qg;
import X.C20559715Qi;
import X.C20559815Qj;
import X.InterfaceC20556715Pe;
import X.InterfaceC20559015Qb;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.model.response.LynxCellDataConfig;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv3.comment.model.BottomProductCardInfo;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment;
import com.bytedance.android.shopping.commentv3.base.BaseCommentUI;
import com.bytedance.android.shopping.commentv3.base.CommentApiCenter;
import com.bytedance.android.shopping.commentv3.uitree.list.CommentListUI;
import com.bytedance.android.shopping.commentv3.uitree.p012float.FloatWindowUI;
import com.bytedance.android.shopping.commentv3.uitree.title.CommentTitleLogic;
import com.bytedance.android.shopping.commentv3.uitree.title.CommentTitleUI;
import com.bytedance.android.shopping.commentv3.utils.InteractionPerfMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommentRootUI extends BaseCommentUI<C20558915Qa, CommentRootLogic> implements InterfaceC20559015Qb {
    public Lifecycle i;
    public boolean j;

    @Override // com.bytedance.android.shopping.commentv3.base.BaseCommentUI, X.C15QT, X.C15QV, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C15QT
    public final InterfaceC20556715Pe LJI() {
        return new C20558915Qa(null);
    }

    @Override // com.bytedance.android.shopping.commentv3.base.BaseCommentUI, X.C0B0X
    public final Lifecycle bW() {
        Lifecycle lifecycle = this.i;
        if (lifecycle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_lifecycle");
            return null;
        }
        return lifecycle;
    }

    @Override // X.InterfaceC20559015Qb
    public final int LIZLLL() {
        Fragment fragment;
        C20559515Qg c20559515Qg = this.g;
        Fragment parentFragment = null;
        if (c20559515Qg != null && (fragment = c20559515Qg.LIZIZ) != null) {
            parentFragment = fragment.getParentFragment();
        }
        if (parentFragment instanceof AnchorV4Fragment) {
            return 0;
        }
        return StatusBarUtils.getStatusBarHeight(this.d);
    }

    @Override // X.C15QT, X.C15QV
    public final void onDestroy() {
        super.onDestroy();
        InteractionPerfMonitor.LJIIIIZZ.getValue().clear();
        C15RF.LIZ.clear();
        C15RF.LIZIZ = 4;
        C15RF.LIZJ = 1;
    }

    public CommentRootUI() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        this.f = this;
        try {
            Object objNewInstance = CommentRootLogic.class.getConstructors()[0].newInstance(new Object[0]);
            CommentRootLogic commentRootLogic = (CommentRootLogic) (objNewInstance instanceof CommentRootLogic ? objNewInstance : null);
            if (commentRootLogic != null) {
                this.a = commentRootLogic;
                commentRootLogic.LIZLLL(LJI(), new ALambdaS926S0100000_42((BaseCommentUI) this, 77));
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.commentv3.uitree.roo.com32", "<i", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            ECLogService eCLogService = ECLogService.INSTANCE;
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            eCLogService.tag(simpleName).e(e.getMessage(), e);
        }
        ECLogService.INSTANCE.tag("BaseUI_v3").i("logicInstance or stateInstance is null");
    }

    @Override // com.bytedance.android.shopping.commentv3.base.BaseCommentUI, X.C15QT, X.C15QV
    public final void onCreate() {
        Fragment fragment;
        super.onCreate();
        C20559515Qg c20559515Qg = this.g;
        Fragment parentFragment = null;
        if (c20559515Qg != null && (fragment = c20559515Qg.LIZIZ) != null) {
            parentFragment = fragment.getParentFragment();
        }
        if (parentFragment instanceof AnchorV4Fragment) {
            ((AnchorV4Fragment) parentFragment).notifyUpdateStatusBarColor(R.color.__res_0x7f060ad3);
        } else {
            int statusBarHeight = StatusBarUtils.getStatusBarHeight(this.d);
            View view = this.c;
            if (view != null) {
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + statusBarHeight, view.getPaddingRight(), view.getPaddingBottom());
            }
        }
        ECLogService.INSTANCE.tag("CommentRootUI_v3").i("onCreate");
    }

    @Override // com.bytedance.android.shopping.commentv3.base.BaseCommentUI
    public final void LJIIIIZZ() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        CommentParams commentParams;
        BottomProductCardInfo bottomProductCardInfo;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C15QZ c15qz;
        C20559715Qi c20559715Qi;
        C20559815Qj c20559815Qj;
        CommentTitleLogic commentTitleLogic;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ViewGroup viewGroup;
        View viewInflate;
        View view;
        CommentTitleUI commentTitleUI = new CommentTitleUI();
        if (LJIIIZ(commentTitleUI)) {
            if (!(commentTitleUI instanceof CommentRootUI)) {
                BaseCommentUI<?, ?> baseCommentUI = this.f;
                if (baseCommentUI != null && (view = baseCommentUI.c) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vx1);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                }
                int iLJIIJ = commentTitleUI.LJIIJ();
                String simpleName = getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 == null) {
                    ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("CommentViewHelper_v3");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("rawView is null, enterFrom: ");
                    sb.append(simpleName);
                    eCLoggerTag.i(StringBuilderCache.release(sb));
                } else {
                    ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("CommentViewHelper_v3");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("enterFrom: ");
                        sb2.append(simpleName);
                        eCLoggerTag2.i(StringBuilderCache.release(sb2));
                        int iIndexOfChild = viewGroup.indexOfChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
                        Context context = viewGroup.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        viewInflate = PluginResourcesKt.inflate(context, iLJIIJ, viewGroup, false);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                        if (layoutParams != null) {
                            viewGroup.addView(viewInflate, iIndexOfChild, layoutParams);
                        } else {
                            viewGroup.addView(viewInflate, iIndexOfChild);
                        }
                        commentTitleUI.c = viewInflate;
                    } else {
                        ECLogService.ECLogger eCLoggerTag3 = ECLogService.INSTANCE.tag("CommentViewHelper_v3");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("parent is null, enterFrom: ");
                        sb3.append(simpleName);
                        eCLoggerTag3.i(StringBuilderCache.release(sb3));
                    }
                }
                viewInflate = null;
                commentTitleUI.c = viewInflate;
            }
            try {
                Object objNewInstance = CommentTitleLogic.class.getConstructors()[0].newInstance(new Object[0]);
                if (!(objNewInstance instanceof CommentTitleLogic)) {
                    objNewInstance = null;
                }
                commentTitleLogic = (CommentTitleLogic) objNewInstance;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.commentv3.uitree.roo.com32", "bichi1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                ECLogService eCLogService = ECLogService.INSTANCE;
                String simpleName2 = getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                eCLogService.tag(simpleName2).e(e.getMessage(), e);
            }
            if (commentTitleLogic == null) {
                ECLogService.INSTANCE.tag("BaseUI_v3").i("logicInstance or stateInstance is null");
            } else {
                commentTitleUI.a = commentTitleLogic;
                commentTitleLogic.LIZLLL(commentTitleUI.LJI(), new ALambdaS926S0100000_42((BaseCommentUI) commentTitleUI, 68));
            }
            LJII(commentTitleUI);
            commentTitleUI.LJIIL(this);
        }
        CommentListUI commentListUI = new CommentListUI();
        View view2 = this.c;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.eaf);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (LJIIIZ(commentListUI)) {
            commentListUI.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            try {
                Object objNewInstance2 = C20559815Qj.class.getConstructors()[0].newInstance(new Object[0]);
                if (!(objNewInstance2 instanceof C20559815Qj)) {
                    objNewInstance2 = null;
                }
                c20559815Qj = (C20559815Qj) objNewInstance2;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.commentv3.uitree.roo.com32", "bichi1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e2);
                ECLogService eCLogService2 = ECLogService.INSTANCE;
                String simpleName3 = getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
                eCLogService2.tag(simpleName3).e(e2.getMessage(), e2);
            }
            if (c20559815Qj == null) {
                ECLogService.INSTANCE.tag("BaseUI_v3").i("logicInstance or stateInstance is null");
            } else {
                commentListUI.a = c20559815Qj;
                c20559815Qj.LIZLLL(commentListUI.LJI(), new ALambdaS926S0100000_42((BaseCommentUI) commentListUI, 70));
            }
            LJII(commentListUI);
            commentListUI.LJIIL(this);
        }
        FloatWindowUI floatWindowUI = new FloatWindowUI();
        View view3 = this.c;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.i_o_res_0x7f0a3fc0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        if (LJIIIZ(floatWindowUI)) {
            floatWindowUI.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            try {
                Object objNewInstance3 = C20559715Qi.class.getConstructors()[0].newInstance(new Object[0]);
                if (!(objNewInstance3 instanceof C20559715Qi)) {
                    objNewInstance3 = null;
                }
                c20559715Qi = (C20559715Qi) objNewInstance3;
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.sh.commentv3.uitree.roo.com32", "bichi1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e3);
                ECLogService eCLogService3 = ECLogService.INSTANCE;
                String simpleName4 = getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName4, "getSimpleName(...)");
                eCLogService3.tag(simpleName4).e(e3.getMessage(), e3);
            }
            if (c20559715Qi == null) {
                ECLogService.INSTANCE.tag("BaseUI_v3").i("logicInstance or stateInstance is null");
            } else {
                floatWindowUI.a = c20559715Qi;
                c20559715Qi.LIZLLL(floatWindowUI.LJI(), new ALambdaS926S0100000_42((BaseCommentUI) floatWindowUI, 72));
            }
            LJII(floatWindowUI);
            floatWindowUI.LJIIL(this);
        }
        C15RP c15rp = this.e;
        if (c15rp != null && (commentParams = c15rp.LIZ) != null && (bottomProductCardInfo = commentParams.getBottomProductCardInfo()) != null && bottomProductCardInfo.getShowProductCard()) {
            BaseCommentUI<C15QQ, C15QZ> baseCommentUI2 = new BaseCommentUI<C15QQ, C15QZ>() { // from class: X.15QO
                public IECLiveHybridComponent i;

                @Override // com.bytedance.android.shopping.commentv3.base.BaseCommentUI, X.C15QT, X.C15QV, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // X.C15QT
                public final InterfaceC20556715Pe LJI() {
                    return new InterfaceC20556715Pe() { // from class: X.15QQ
                    };
                }

                @Override // com.bytedance.android.shopping.commentv3.base.BaseCommentUI, X.C15QT, X.C15QV
                public final void onCreate() {
                    CommentParams commentParams2;
                    BottomProductCardInfo bottomProductCardInfo2;
                    ViewGroup viewGroup2;
                    Lifecycle lifecycle;
                    ComponentActivity componentActivity;
                    Fragment fragment;
                    FragmentActivity activity;
                    Window window;
                    CommentApiCenter commentApiCenter;
                    super.onCreate();
                    C15RP c15rp2 = this.e;
                    if (c15rp2 != null && (commentParams2 = c15rp2.LIZ) != null && (bottomProductCardInfo2 = commentParams2.getBottomProductCardInfo()) != null) {
                        LynxCellDataConfig lynxConfig = bottomProductCardInfo2.getLynxConfig();
                        String productCardInfo = bottomProductCardInfo2.getProductCardInfo();
                        if (lynxConfig != null && productCardInfo != null && productCardInfo.length() != 0 && this.i == null) {
                            View view4 = this.c;
                            if ((view4 instanceof FrameLayout) && (viewGroup2 = (ViewGroup) view4) != null) {
                                C20559515Qg c20559515Qg = this.g;
                                if (c20559515Qg != null && (commentApiCenter = c20559515Qg.LIZ) != null) {
                                    for (C15QR c15qr : commentApiCenter.LIZ()) {
                                        if (c15qr instanceof C15QP) {
                                            break;
                                        }
                                    }
                                    c15qr = null;
                                } else {
                                    c15qr = null;
                                }
                                if (!(c15qr instanceof C15QP)) {
                                    c15qr = null;
                                }
                                C15QP c15qp = (C15QP) c15qr;
                                if (c15qp != null) {
                                    c15qp.LIZIZ(C357840Dtj.LIZIZ(Integer.valueOf(lynxConfig.getHeight())));
                                }
                                C20559515Qg c20559515Qg2 = this.g;
                                if (c20559515Qg2 != null && (fragment = c20559515Qg2.LIZIZ) != null && (activity = fragment.getActivity()) != null && (window = activity.getWindow()) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
                                }
                                ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
                                if (layoutParams2 != null) {
                                    layoutParams2.height = C357840Dtj.LIZIZ(Integer.valueOf(lynxConfig.getHeight()));
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams2);
                                }
                                viewGroup2.setVisibility(0);
                                ECLiveHybridUtil eCLiveHybridUtil = ECLiveHybridUtil.INSTANCE;
                                Context context2 = viewGroup2.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                String url = lynxConfig.getUrl();
                                if (url == null) {
                                    url = "";
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("product_info", productCardInfo);
                                ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
                                if ((context2 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context2) != null) {
                                    lifecycle = componentActivity.getLifecycle();
                                } else {
                                    lifecycle = null;
                                }
                                this.i = ECLiveHybridUtil.createLiveHybridComponent(context2, url, linkedHashMap, viewGroup2, null, hybridType, lifecycle, true, false, null, null);
                            }
                        }
                    }
                }
            };
            View view4 = this.c;
            if (view4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.b_8_res_0x7f0a12ca);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            if (LJIIIZ(baseCommentUI2)) {
                baseCommentUI2.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                try {
                    Object objNewInstance4 = C15QZ.class.getConstructors()[0].newInstance(new Object[0]);
                    if (!(objNewInstance4 instanceof C15QZ)) {
                        objNewInstance4 = null;
                    }
                    c15qz = (C15QZ) objNewInstance4;
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.a.sh.commentv3.uitree.roo.com32", "bichi1", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e4);
                    ECLogService eCLogService4 = ECLogService.INSTANCE;
                    String simpleName5 = getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName5, "getSimpleName(...)");
                    eCLogService4.tag(simpleName5).e(e4.getMessage(), e4);
                }
                if (c15qz == null) {
                    ECLogService.INSTANCE.tag("BaseUI_v3").i("logicInstance or stateInstance is null");
                } else {
                    baseCommentUI2.a = c15qz;
                    c15qz.LIZLLL(baseCommentUI2.LJI(), new ALambdaS926S0100000_42((BaseCommentUI) baseCommentUI2, 74));
                }
                LJII(baseCommentUI2);
                baseCommentUI2.LJIIL(this);
            }
        }
        this.b.observe(this, new C03KW(new ALambdaS926S0100000_42(this, 75)));
    }
}
