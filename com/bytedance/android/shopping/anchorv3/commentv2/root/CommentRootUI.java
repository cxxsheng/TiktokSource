package com.bytedance.android.shopping.anchorv3.commentv2.root;

import X.C02YB;
import X.C03KV;
import X.C0DMN;
import X.C15PC;
import X.C15PD;
import X.C15PN;
import X.C15PV;
import X.C15PW;
import X.C15QC;
import X.C15QD;
import X.C15QE;
import X.C15QN;
import X.C15R3;
import X.C1886380z4z;
import X.C20557715Po;
import X.C20560615Qr;
import X.C332270Cta;
import X.C335400Cyd;
import X.C344460DVp;
import X.C357840Dtj;
import X.C359080Dvj;
import X.C680502eO;
import Y.AObjectS68S0200000_7;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.imagex.ImageCallerContextRegistry;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.widget.DoubleColorBallStatusView;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.model.response.LynxCellDataConfig;
import com.bytedance.android.ec.sdk.helper.ECommerceLogUtil;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcDefaultTemplateProvider;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper;
import com.bytedance.android.shopping.anchorv3.comment.model.BottomProductCardInfo;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentInteractiveView;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentQuestionnaireLayout;
import com.bytedance.android.shopping.anchorv3.commentv2.CommentPreloadHelper;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI;
import com.bytedance.android.shopping.anchorv3.commentv2.base.CommentApiCenter;
import com.bytedance.android.shopping.anchorv3.commentv2.floatwindow.FloatWindowUI;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.monitor.CommentPerformanceMonitor;
import com.bytedance.android.shopping.anchorv3.commentv2.stat.CommentStatUI;
import com.bytedance.android.shopping.anchorv3.commentv2.taglist.container.TagListContainerUI;
import com.bytedance.android.shopping.anchorv3.commentv2.title.CommentTitleLogic;
import com.bytedance.android.shopping.anchorv3.commentv2.title.CommentTitleUI;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommentRootUI extends BaseCommentUI<C20560615Qr, CommentRootLogic> implements C15PV {
    public Lifecycle j;
    public DoubleColorBallStatusView k;
    public CommentQuestionnaireLayout l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f7016m;
    public final String n = "CommentRootUI";
    public SlcRenderContext o;
    public ISlcTemplateLoader p;
    public boolean q;

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI
    public final int LJJJJZI() {
        return -1;
    }

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C15PV
    public final SlcRenderContext LIZ() {
        return this.o;
    }

    @Override // X.C15QJ
    public final C15PC LJJJJJL() {
        return new C20560615Qr(null);
    }

    @Override // X.C15PV
    public final void LJJJIL() {
        CommentRootLogic commentRootLogic = this.b;
        if (commentRootLogic != null) {
            commentRootLogic.LJII(false, true);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C0B0X
    public final Lifecycle bW() {
        Lifecycle lifecycle = this.j;
        if (lifecycle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_lifecycle");
            return null;
        }
        return lifecycle;
    }

    @Override // X.C15QJ, X.C15QK
    public final void onPause() {
        super.onPause();
        CommentRootLogic commentRootLogic = this.b;
        if (commentRootLogic != null) {
            commentRootLogic.LJII(false, false);
        }
    }

    @Override // X.C15QJ, X.C15QK
    public final void onResume() {
        super.onResume();
        CommentRootLogic commentRootLogic = this.b;
        if (commentRootLogic != null) {
            commentRootLogic.LJII(true, false);
        }
    }

    @Override // X.C15PV
    public final int LIZLLL() {
        Fragment parentFragment;
        Fragment fragmentLJJLI = LJJLI();
        if (fragmentLJJLI != null) {
            parentFragment = fragmentLJJLI.getParentFragment();
        } else {
            parentFragment = null;
        }
        if (parentFragment instanceof AnchorV4Fragment) {
            return 0;
        }
        return StatusBarUtils.getStatusBarHeight(this.e);
    }

    public CommentRootUI() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        this.g = this;
        try {
            Object objNewInstance = CommentRootLogic.class.getConstructors()[0].newInstance(new Object[0]);
            CommentRootLogic commentRootLogic = (CommentRootLogic) (objNewInstance instanceof CommentRootLogic ? objNewInstance : null);
            if (commentRootLogic != null) {
                this.b = commentRootLogic;
                commentRootLogic.LIZLLL(LJJJJJL(), new ALambdaS926S0100000_42((BaseCommentUI) this, 41));
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.roo.com32", "<i", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            ECLogService eCLogService = ECLogService.INSTANCE;
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            eCLogService.tag(simpleName).e(e.getMessage(), e);
        }
        ECLogService.INSTANCE.tag("BaseUI").i("logicInstance or stateInstance is null");
    }

    @Override // X.C15QJ, X.C15QK
    public final void onDestroy() {
        CommentParams commentParams;
        ECommerceLogUtil.INSTANCE.iForCommentScene(this.n, "onDestroy()");
        super.onDestroy();
        ((ConcurrentHashMap) CommentPreloadHelper.LIZ.getValue()).clear();
        CommentPerformanceMonitor.LJIIJ.getValue().clear();
        LJJJLZIJ();
        CommentViewModelV2 commentViewModelV2 = this.f;
        if (commentViewModelV2 != null) {
            ((ArrayList) commentViewModelV2.c).clear();
            commentViewModelV2.B = false;
            ((CompositeDisposable) commentViewModelV2.v.getValue()).dispose();
            C0DMN.LIZ.getClass();
            commentViewModelV2.C = C0DMN.LIZ();
        }
        Context context = this.e;
        if (context != null) {
            ImageCallerContextRegistry.LIZJ(context);
        }
        C344460DVp.LIZ.getClass();
        ShoppingAsyncCacheInflater shoppingAsyncCacheInflater = C344460DVp.LIZIZ;
        if (shoppingAsyncCacheInflater != null) {
            shoppingAsyncCacheInflater.destroy();
        }
        CommentPublishHelper.LIZ.getClass();
        Fragment parentFragment = null;
        CommentPublishHelper.LIZIZ = null;
        CommentPublishHelper.LIZJ = false;
        EventBusWrapper.unregister(this);
        C0DMN.LIZ.getClass();
        if (C0DMN.LIZIZ()) {
            FpsMonitorFactory.Companion.getClass();
            FpsMonitorFactory.Companion.LIZ("ec_anchor_v3_goods_comment_page");
        } else {
            FpsMonitorFactory.Companion.getClass();
            FpsMonitorFactory.Companion.LIZ("ec_anchor_v3_shop_comment_page");
        }
        C335400Cyd.LIZ.getClass();
        C335400Cyd.LIZIZ.clear();
        C335400Cyd.LIZJ.clear();
        Fragment fragmentLJJLI = LJJLI();
        if (fragmentLJJLI != null) {
            parentFragment = fragmentLJJLI.getParentFragment();
        }
        if (parentFragment instanceof AnchorV4Fragment) {
            ((AnchorV4Fragment) parentFragment).notifyUpdateStatusBarColor(R.color.white);
        }
        CommentViewModelV2 commentViewModelV22 = this.f;
        if (commentViewModelV22 != null && (commentParams = commentViewModelV22.u) != null && commentParams.enableTagRevision()) {
            SlcRenderContext slcRenderContext = this.o;
            if (slcRenderContext != null) {
                slcRenderContext.destroy();
            }
            ISlcTemplateLoader iSlcTemplateLoader = this.p;
            if (iSlcTemplateLoader != null) {
                iSlcTemplateLoader.release();
            }
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK
    public final void onCreate() {
        boolean z;
        Fragment parentFragment;
        boolean z2;
        int i;
        CommentParams commentParams;
        CommentParams commentParams2;
        Context context;
        Integer numValueOf;
        CommentQuestionnaireLayout commentQuestionnaireLayout;
        Fragment parentFragment2;
        super.onCreate();
        if (C359080Dvj.LIZJ() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Fragment fragmentLJJLI = LJJLI();
            if (fragmentLJJLI != null) {
                parentFragment2 = fragmentLJJLI.getParentFragment();
            } else {
                parentFragment2 = null;
            }
            if (parentFragment2 instanceof AnchorV4Fragment) {
                int statusBarHeight = StatusBarUtils.getStatusBarHeight(this.e);
                LinearLayout linearLayout = this.f7016m;
                if (linearLayout != null) {
                    linearLayout.setPadding(linearLayout.getPaddingLeft(), C357840Dtj.LIZIZ(88) - statusBarHeight, linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
                }
            } else {
                LinearLayout linearLayout2 = this.f7016m;
                if (linearLayout2 != null) {
                    linearLayout2.setPadding(linearLayout2.getPaddingLeft(), C357840Dtj.LIZIZ(88), linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
                }
            }
        } else {
            Fragment fragmentLJJLI2 = LJJLI();
            if (fragmentLJJLI2 != null) {
                parentFragment = fragmentLJJLI2.getParentFragment();
            } else {
                parentFragment = null;
            }
            if (parentFragment instanceof AnchorV4Fragment) {
                CommentViewModelV2 commentViewModelV2 = this.f;
                if (commentViewModelV2 != null && (commentParams = commentViewModelV2.u) != null && commentParams.isTagRevisionPlusStyle3()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                AnchorV4Fragment anchorV4Fragment = (AnchorV4Fragment) parentFragment;
                if (z2) {
                    i = R.color.white;
                } else {
                    i = R.color.__res_0x7f060ad3;
                }
                anchorV4Fragment.notifyUpdateStatusBarColor(i);
            } else {
                int statusBarHeight2 = StatusBarUtils.getStatusBarHeight(this.e);
                View view = this.d;
                if (view != null) {
                    view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + statusBarHeight2, view.getPaddingRight(), view.getPaddingBottom());
                }
            }
        }
        CommentInteractiveView.k.getValue().clear();
        if (C359080Dvj.LJIIIZ(C359080Dvj.LIZ()) != 0) {
            Iterator<T> it = C359080Dvj.LIZ().iterator();
            while (it.hasNext()) {
                C680502eO.LIZ((String) it.next());
            }
        }
        C344460DVp c344460DVp = C344460DVp.LIZ;
        boolean zLIZ = C02YB.LIZ();
        c344460DVp.getClass();
        C344460DVp.LIZJ = zLIZ;
        C332270Cta c332270Cta = C332270Cta.LIZ;
        Context context2 = this.e;
        c332270Cta.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context2);
        if (activityLIZ != null) {
            C344460DVp.LIZ(activityLIZ);
        }
        Context context3 = this.e;
        if (context3 != null) {
            ImageCallerContextRegistry.LIZIZ(context3, new C1886380z4z("ec_comment", "ec_comment_default"));
        }
        CommentViewModelV2 commentViewModelV22 = this.f;
        if (commentViewModelV22 != null && (commentQuestionnaireLayout = this.l) != null) {
            commentQuestionnaireLayout.b = commentViewModelV22;
            ComponentCallbacks2 activity = PluginHelper.getActivity(commentQuestionnaireLayout.getContext());
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            commentViewModelV22.LJJJJJL((LifecycleOwner) activity, new AObjectS68S0200000_7(commentQuestionnaireLayout, commentViewModelV22, 1));
        }
        CommentViewModelV2 commentViewModelV23 = this.f;
        if (commentViewModelV23 != null && (commentParams2 = commentViewModelV23.u) != null && commentParams2.enableTagRevision() && (context = this.e) != null) {
            try {
                CommentPreloadHelper.LIZLLL(context);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommentFragmentV2_");
                Fragment fragmentLJJLI3 = LJJLI();
                if (fragmentLJJLI3 != null) {
                    numValueOf = Integer.valueOf(fragmentLJJLI3.hashCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                ISlcTemplateLoader pageLoader = SlcGeckoTemplateMgr.INSTANCE.getPageLoader(StringBuilderCache.release(sb), "ec_comment");
                SlcExprCacheManager exprCache = pageLoader.getExprCache();
                if (exprCache == null) {
                    exprCache = new SlcExprCacheManager(1000);
                }
                SlcRenderContext slcRenderContext = new SlcRenderContext(context, "ec_comment", new SlcExprContext(exprCache));
                slcRenderContext.setDisplayMetrics(SlcDisplayMetrics.Companion.getSlcDisplayMetricsOnWidthAndScale(375.0f, 1.0f, 1.0f));
                slcRenderContext.setTemplateProvider(new SlcDefaultTemplateProvider(pageLoader));
                slcRenderContext.setClickDebounceDefaultValue(true);
                pageLoader.preCreateTemplateView(slcRenderContext);
                this.p = pageLoader;
                this.o = slcRenderContext;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.roo.com32", "inslccon5", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                C15R3 c15r3 = new C15R3();
                c15r3.a = e;
                c15r3.post(null, null);
            }
        }
        this.c.observe(this, new C03KV(new ALambdaS926S0100000_42(this, 39)));
    }

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI
    public final void LJJJJLI() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CommentTitleLogic commentTitleLogic;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C15PW c15pw;
        CommentParams commentParams;
        BottomProductCardInfo bottomProductCardInfo;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C15QE c15qe;
        C15QC c15qc;
        C20557715Po c20557715Po;
        C15PN c15pn;
        if (C359080Dvj.LIZJ() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C15PD c15pd = new C15PD();
            if (LJJJJLL(c15pd)) {
                LJJJZ(c15pd, R.id.sig);
                try {
                    Object objNewInstance = C15PN.class.getConstructors()[0].newInstance(new Object[0]);
                    if (!(objNewInstance instanceof C15PN)) {
                        objNewInstance = null;
                    }
                    c15pn = (C15PN) objNewInstance;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.roo.com32", "bichi1", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                    ECLogService eCLogService = ECLogService.INSTANCE;
                    String simpleName = CommentRootUI.class.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    eCLogService.tag(simpleName).e(e.getMessage(), e);
                }
                if (c15pn == null) {
                    ECLogService.INSTANCE.tag("BaseUI").i("logicInstance or stateInstance is null");
                } else {
                    c15pd.b = c15pn;
                    c15pn.LIZLLL(c15pd.LJJJJJL(), new ALambdaS926S0100000_42((BaseCommentUI) c15pd, 28));
                }
                LJJJJL(c15pd);
                c15pd.LJJJLL(this);
            }
        } else {
            CommentTitleUI commentTitleUI = new CommentTitleUI();
            if (LJJJJLL(commentTitleUI)) {
                LJJJZ(commentTitleUI, R.id.vx1);
                try {
                    Object objNewInstance2 = CommentTitleLogic.class.getConstructors()[0].newInstance(new Object[0]);
                    if (!(objNewInstance2 instanceof CommentTitleLogic)) {
                        objNewInstance2 = null;
                    }
                    commentTitleLogic = (CommentTitleLogic) objNewInstance2;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc.com17.roo.com32", "bichi1", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e2);
                    ECLogService eCLogService2 = ECLogService.INSTANCE;
                    String simpleName2 = CommentRootUI.class.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                    eCLogService2.tag(simpleName2).e(e2.getMessage(), e2);
                }
                if (commentTitleLogic == null) {
                    ECLogService.INSTANCE.tag("BaseUI").i("logicInstance or stateInstance is null");
                } else {
                    commentTitleUI.b = commentTitleLogic;
                    commentTitleLogic.LIZLLL(commentTitleUI.LJJJJJL(), new ALambdaS926S0100000_42((BaseCommentUI) commentTitleUI, 30));
                }
                LJJJJL(commentTitleUI);
                commentTitleUI.LJJJLL(this);
            }
            View view = this.d;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sig)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
        CommentStatUI commentStatUI = new CommentStatUI();
        if (LJJJJLL(commentStatUI)) {
            LJJJZ(commentStatUI, R.id.yzp);
            try {
                Object objNewInstance3 = C20557715Po.class.getConstructors()[0].newInstance(new Object[0]);
                if (!(objNewInstance3 instanceof C20557715Po)) {
                    objNewInstance3 = null;
                }
                c20557715Po = (C20557715Po) objNewInstance3;
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.sh.anc.com17.roo.com32", "bichi1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e3);
                ECLogService eCLogService3 = ECLogService.INSTANCE;
                String simpleName3 = CommentRootUI.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
                eCLogService3.tag(simpleName3).e(e3.getMessage(), e3);
            }
            if (c20557715Po == null) {
                ECLogService.INSTANCE.tag("BaseUI").i("logicInstance or stateInstance is null");
            } else {
                commentStatUI.b = c20557715Po;
                c20557715Po.LIZLLL(commentStatUI.LJJJJJL(), new ALambdaS926S0100000_42((BaseCommentUI) commentStatUI, 32));
            }
            LJJJJL(commentStatUI);
            commentStatUI.LJJJLL(this);
        }
        TagListContainerUI tagListContainerUI = new TagListContainerUI();
        if (LJJJJLL(tagListContainerUI)) {
            LJJJZ(tagListContainerUI, R.id.zyz);
            try {
                Object objNewInstance4 = C15QC.class.getConstructors()[0].newInstance(new Object[0]);
                if (!(objNewInstance4 instanceof C15QC)) {
                    objNewInstance4 = null;
                }
                c15qc = (C15QC) objNewInstance4;
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.b.a.sh.anc.com17.roo.com32", "bichi1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e4);
                ECLogService eCLogService4 = ECLogService.INSTANCE;
                String simpleName4 = CommentRootUI.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName4, "getSimpleName(...)");
                eCLogService4.tag(simpleName4).e(e4.getMessage(), e4);
            }
            if (c15qc == null) {
                ECLogService.INSTANCE.tag("BaseUI").i("logicInstance or stateInstance is null");
            } else {
                tagListContainerUI.b = c15qc;
                c15qc.LIZLLL(new C15QD(), new ALambdaS926S0100000_42((BaseCommentUI) tagListContainerUI, 34));
            }
            LJJJJL(tagListContainerUI);
            tagListContainerUI.LJJJLL(this);
        }
        CommentViewModelV2 commentViewModelV2 = this.f;
        if (commentViewModelV2 != null && (commentParams = commentViewModelV2.u) != null && (bottomProductCardInfo = commentParams.getBottomProductCardInfo()) != null && bottomProductCardInfo.getShowProductCard()) {
            BaseCommentUI<C15QN, C15QE> baseCommentUI = new BaseCommentUI<C15QN, C15QE>() { // from class: X.15QM
                public IECLiveHybridComponent j;

                @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // X.C15QJ
                public final C15PC LJJJJJL() {
                    return new C15QN();
                }

                @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK
                public final void onCreate() {
                    CommentParams commentParams2;
                    BottomProductCardInfo bottomProductCardInfo2;
                    ViewGroup viewGroup;
                    Lifecycle lifecycle;
                    ComponentActivity componentActivity;
                    Window window;
                    CommentApiCenter commentApiCenter;
                    super.onCreate();
                    CommentViewModelV2 commentViewModelV22 = this.f;
                    C11KZ c11kz = null;
                    if (commentViewModelV22 != null && (commentParams2 = commentViewModelV22.u) != null && (bottomProductCardInfo2 = commentParams2.getBottomProductCardInfo()) != null) {
                        LynxCellDataConfig lynxConfig = bottomProductCardInfo2.getLynxConfig();
                        String productCardInfo = bottomProductCardInfo2.getProductCardInfo();
                        if (lynxConfig != null && productCardInfo != null && productCardInfo.length() != 0 && this.j == null) {
                            View view2 = this.d;
                            if ((view2 instanceof FrameLayout) && (viewGroup = (ViewGroup) view2) != null) {
                                C15PQ c15pq = this.h;
                                if (c15pq != null && (commentApiCenter = c15pq.LIZ) != null) {
                                    for (C11KZ c11kz2 : commentApiCenter.LIZIZ()) {
                                        if (c11kz2 instanceof C15PT) {
                                            break;
                                        }
                                    }
                                    c11kz2 = null;
                                } else {
                                    c11kz2 = null;
                                }
                                if (c11kz2 instanceof C15PT) {
                                    c11kz = c11kz2;
                                }
                                C15PT c15pt = (C15PT) c11kz;
                                if (c15pt != null) {
                                    c15pt.LIZIZ(C357840Dtj.LIZIZ(Integer.valueOf(lynxConfig.getHeight())));
                                }
                                FragmentActivity fragmentActivityLJJL = LJJL();
                                if (fragmentActivityLJJL != null && (window = fragmentActivityLJJL.getWindow()) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
                                }
                                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                                if (layoutParams != null) {
                                    layoutParams.height = C357840Dtj.LIZIZ(Integer.valueOf(lynxConfig.getHeight()));
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                                }
                                viewGroup.setVisibility(0);
                                ECLiveHybridUtil eCLiveHybridUtil = ECLiveHybridUtil.INSTANCE;
                                Context context = viewGroup.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                String url = lynxConfig.getUrl();
                                if (url == null) {
                                    url = "";
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("product_info", productCardInfo);
                                ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
                                if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                                    lifecycle = componentActivity.getLifecycle();
                                } else {
                                    lifecycle = null;
                                }
                                this.j = ECLiveHybridUtil.createLiveHybridComponent(context, url, linkedHashMap, viewGroup, null, hybridType, lifecycle, true, false, null, null);
                            }
                        }
                    }
                }
            };
            View view2 = this.d;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.b_8_res_0x7f0a12ca);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            if (LJJJJLL(baseCommentUI)) {
                baseCommentUI.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                try {
                    Object objNewInstance5 = C15QE.class.getConstructors()[0].newInstance(new Object[0]);
                    if (!(objNewInstance5 instanceof C15QE)) {
                        objNewInstance5 = null;
                    }
                    c15qe = (C15QE) objNewInstance5;
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.a.sh.anc.com17.roo.com32", "bichi1", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e5);
                    ECLogService eCLogService5 = ECLogService.INSTANCE;
                    String simpleName5 = CommentRootUI.class.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName5, "getSimpleName(...)");
                    eCLogService5.tag(simpleName5).e(e5.getMessage(), e5);
                }
                if (c15qe == null) {
                    ECLogService.INSTANCE.tag("BaseUI").i("logicInstance or stateInstance is null");
                } else {
                    baseCommentUI.b = c15qe;
                    c15qe.LIZLLL(new C15QN(), new ALambdaS926S0100000_42((BaseCommentUI) baseCommentUI, 36));
                }
                LJJJJL(baseCommentUI);
                baseCommentUI.LJJJLL(this);
            }
        }
        FloatWindowUI floatWindowUI = new FloatWindowUI();
        View view3 = this.d;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.i_o_res_0x7f0a3fc0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        if (LJJJJLL(floatWindowUI)) {
            floatWindowUI.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            try {
                Object objNewInstance6 = C15PW.class.getConstructors()[0].newInstance(new Object[0]);
                if (!(objNewInstance6 instanceof C15PW)) {
                    objNewInstance6 = null;
                }
                c15pw = (C15PW) objNewInstance6;
            } catch (Exception e6) {
                CatcherTrace.reportThrowable(e6, "c.b.a.sh.anc.com17.roo.com32", "bichi1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e6);
                ECLogService eCLogService6 = ECLogService.INSTANCE;
                String simpleName6 = CommentRootUI.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName6, "getSimpleName(...)");
                eCLogService6.tag(simpleName6).e(e6.getMessage(), e6);
            }
            if (c15pw == null) {
                ECLogService.INSTANCE.tag("BaseUI").i("logicInstance or stateInstance is null");
            } else {
                floatWindowUI.b = c15pw;
                c15pw.LIZLLL(floatWindowUI.LJJJJJL(), new ALambdaS926S0100000_42((BaseCommentUI) floatWindowUI, 38));
            }
            LJJJJL(floatWindowUI);
            floatWindowUI.LJJJLL(this);
        }
    }

    @Override // X.C15PV
    public final void LJJIIZ(boolean z) {
        if (z) {
            DoubleColorBallStatusView doubleColorBallStatusView = this.k;
            if (doubleColorBallStatusView != null) {
                doubleColorBallStatusView.reset();
            }
            DoubleColorBallStatusView doubleColorBallStatusView2 = this.k;
            if (doubleColorBallStatusView2 != null) {
                doubleColorBallStatusView2.showLoading();
                return;
            }
            return;
        }
        DoubleColorBallStatusView doubleColorBallStatusView3 = this.k;
        if (doubleColorBallStatusView3 == null) {
            return;
        }
        doubleColorBallStatusView3.reset();
    }
}
