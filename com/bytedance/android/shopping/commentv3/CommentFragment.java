package com.bytedance.android.shopping.commentv3;

import X.C0DFG;
import X.C0DMW;
import X.C15RP;
import X.C20559515Qg;
import X.C20559615Qh;
import X.C20560315Qo;
import X.C20562315Ri;
import X.C621002Np;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.legacy.AbsFragment;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcDefaultTemplateProvider;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.commentv3.action.handler.SliceUpdateHandler;
import com.bytedance.android.shopping.commentv3.base.BaseCommentLogic;
import com.bytedance.android.shopping.commentv3.base.CommentApiCenter;
import com.bytedance.android.shopping.commentv3.data.CommentCachePool;
import com.bytedance.android.shopping.commentv3.data.CommentDataCenter;
import com.bytedance.android.shopping.commentv3.data.MultiPicMode;
import com.bytedance.android.shopping.commentv3.uitree.root.CommentRootUI;
import com.bytedance.android.shopping.commentv3.utils.CommentPreloadHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommentFragment extends AbsFragment {
    public final C15RP c = new C15RP();
    public CommentParams d;
    public SlcRenderContext e;
    public ISlcTemplateLoader f;
    public CommentCachePool g;
    public Function1<? super Number, Integer> h;
    public Function1<? super Number, Float> j;

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/commentv3/CommentFragment";
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommentFragment";
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ECLogService.INSTANCE.tag("CommentFragment_v3").i("onDestroy");
        SlcRenderContext slcRenderContext = this.e;
        if (slcRenderContext != null) {
            slcRenderContext.destroy();
        }
        ISlcTemplateLoader iSlcTemplateLoader = this.f;
        if (iSlcTemplateLoader != null) {
            iSlcTemplateLoader.release();
        }
        ((LinkedHashMap) SliceUpdateHandler.LJI).clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r1
      0x001c: PHI (r1v6 java.lang.String) = (r1v1 java.lang.String), (r1v7 java.lang.String) binds: [B:7:0x0014, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016 A[PHI: r1
      0x0016: PHI (r1v7 java.lang.String) = (r1v1 java.lang.String), (r1v8 java.lang.String) binds: [B:7:0x0014, B:5:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uV(com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext r5) {
        /*
            r4 = this;
            java.util.List<com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo> r1 = X.C0E4E.LIZIZ
            r0 = 0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo r0 = (com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo) r0
            java.lang.String r3 = ""
            if (r0 == 0) goto L13
            java.lang.String r1 = r0.getUrl()
            if (r1 != 0) goto L16
        L13:
            r1 = r3
            if (r0 == 0) goto L1c
        L16:
            java.lang.String r0 = r0.getName()
            if (r0 != 0) goto L1d
        L1c:
            r0 = r3
        L1d:
            com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo r2 = new com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo
            r2.<init>(r1, r0, r3)
            r1 = 2
            r0 = 0
            com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo r2 = com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext.createView$default(r5, r2, r0, r1, r0)
            kotlin.jvm.internal.ALambdaS921S0100000_37 r1 = new kotlin.jvm.internal.ALambdaS921S0100000_37
            r0 = 85
            r1.<init>(r2, r0)
            r4.h = r1
            kotlin.jvm.internal.ALambdaS926S0100000_42 r1 = new kotlin.jvm.internal.ALambdaS926S0100000_42
            r0 = 60
            r1.<init>(r4, r0)
            r4.j = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.commentv3.CommentFragment.uV(com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext):void");
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Object obj;
        CommentParams commentParams;
        boolean z;
        MultiPicMode multiPicMode;
        Object value;
        Context context;
        CommentApiCenter commentApiCenter;
        BaseCommentLogic baseCommentLogic;
        CommentParams commentParams2;
        FragmentActivity activity;
        String sourceBtmToken;
        Object value2;
        Map<String, Object> extraParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ECLogService.INSTANCE.tag("CommentFragment_v3").i("onViewCreated");
        CommentPreloadHelper.LIZ();
        Bundle arguments = getArguments();
        C15RP c15rp = null;
        if (arguments != null) {
            obj = arguments.get("param_key");
        } else {
            obj = null;
        }
        if (obj instanceof CommentParams) {
            commentParams = (CommentParams) obj;
        } else {
            commentParams = null;
        }
        this.d = commentParams;
        if (commentParams != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C0DFG.LIZ(contextRequireContext, C0DMW.LIZ(commentParams));
        }
        C15RP c15rp2 = this.c;
        CommentParams commentParams3 = this.d;
        c15rp2.LIZ = commentParams3;
        int marginBottom = 0;
        if (commentParams3 != null && (extraParams = commentParams3.getExtraParams()) != null && C621002Np.LIZIZ(extraParams, "is_pic_mode", 0) == MultiPicMode.PIC.getMode()) {
            z = true;
        } else {
            z = false;
        }
        C20560315Qo c20560315Qo = c15rp2.LIZJ;
        if (z) {
            multiPicMode = MultiPicMode.PIC;
        } else {
            multiPicMode = MultiPicMode.LIST;
        }
        c20560315Qo.LIZIZ(multiPicMode);
        C15RP c15rp3 = this.c;
        CommentCachePool commentCachePool = this.g;
        CommentDataCenter commentDataCenter = c15rp3.LJFF;
        if (commentCachePool != null) {
            commentDataCenter.LJIILLIIL = commentCachePool;
        } else {
            commentDataCenter.getClass();
            commentDataCenter.LJIILLIIL = new CommentCachePool();
        }
        Object hostSettings = Boolean.TRUE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_comment_enable_btm", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_comment_enable_btm", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_comment_enable_btm", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Boolean) hostSettings).booleanValue() && (((commentParams2 = this.d) == null || !commentParams2.isFromProductDetail()) && (activity = getActivity()) != null)) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            CommentParams commentParams4 = this.d;
            if (commentParams4 != null) {
                sourceBtmToken = commentParams4.getSourceBtmToken();
            } else {
                sourceBtmToken = null;
            }
            btmSDK.registerBtmPageOnCreate(activity, "a1.b43005", sourceBtmToken);
        }
        try {
            CommentPreloadHelper.LIZIZ(requireContext());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentFragment_v3_");
            sb.append(hashCode());
            ISlcTemplateLoader pageLoader = SlcGeckoTemplateMgr.INSTANCE.getPageLoader(StringBuilderCache.release(sb), "ec_comment");
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            SlcExprCacheManager exprCache = pageLoader.getExprCache();
            if (exprCache == null) {
                exprCache = new SlcExprCacheManager(1000);
            }
            SlcRenderContext slcRenderContext = new SlcRenderContext(contextRequireContext2, "ec_comment", new SlcExprContext(exprCache));
            slcRenderContext.setDisplayMetrics(SlcDisplayMetrics.Companion.getSlcDisplayMetricsOnWidthAndScale(390.0f, 1.0f, 1.0f));
            slcRenderContext.setTemplateProvider(new SlcDefaultTemplateProvider(pageLoader));
            slcRenderContext.setEnableLynxTypeface(false);
            slcRenderContext.setClickDebounceDefaultValue(true);
            pageLoader.preCreateTemplateView(slcRenderContext);
            this.f = pageLoader;
            this.e = slcRenderContext;
            uV(slcRenderContext);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.commentv3.CommentFragment", "inslccon5", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            ECLogService.INSTANCE.tag("CommentFragment_v3").e("initSlcContext", e);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        CommentParams commentParams5 = this.d;
        if (commentParams5 != null) {
            marginBottom = commentParams5.getMarginBottom();
        }
        layoutParams2.bottomMargin = marginBottom;
        CommentApiCenter commentApiCenter2 = new CommentApiCenter();
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        CommentParams commentParams6 = this.d;
        C15RP c15rp4 = this.c;
        Function1<? super Number, Integer> function1 = this.h;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slcDp");
            function1 = null;
        }
        Function1<? super Number, Float> function12 = this.j;
        if (function12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slcSp");
            function12 = null;
        }
        C20562315Ri c20562315Ri = new C20562315Ri(new C20559615Qh(contextRequireContext3, commentParams6, c15rp4, this, function1, function12));
        C15RP c15rp5 = this.c;
        c15rp5.LIZIZ = c20562315Ri;
        CommentDataCenter commentDataCenter2 = c15rp5.LJFF;
        CommentCachePool commentCachePool2 = commentDataCenter2.LJIILLIIL;
        if (commentCachePool2 != null) {
            commentCachePool2.LJI = commentDataCenter2.LIZ.LIZIZ;
        }
        C20559515Qg c20559515Qg = new C20559515Qg(commentApiCenter2, this, this.e, c20562315Ri, c15rp5);
        CommentRootUI commentRootUI = new CommentRootUI();
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        commentRootUI.i = lifecycle;
        commentRootUI.c = view;
        commentRootUI.g = c20559515Qg;
        Fragment fragment = c20559515Qg.LIZIZ;
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        commentRootUI.d = context;
        C20559515Qg c20559515Qg2 = commentRootUI.g;
        if (c20559515Qg2 != null) {
            c15rp = c20559515Qg2.LJ;
        }
        commentRootUI.e = c15rp;
        BaseCommentLogic baseCommentLogic2 = commentRootUI.a;
        if ((baseCommentLogic2 instanceof BaseCommentLogic) && (baseCommentLogic = baseCommentLogic2) != null) {
            baseCommentLogic.LIZJ = c20559515Qg;
            baseCommentLogic.LIZLLL = c20559515Qg.LJ;
        }
        if (c20559515Qg2 != null && (commentApiCenter = c20559515Qg2.LIZ) != null && !commentApiCenter.LIZ().contains(commentRootUI)) {
            commentApiCenter.LIZ().add(commentRootUI);
        }
        getLifecycle().addObserver(commentRootUI);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ECLogService.INSTANCE.tag("CommentFragment_v3").i("onCreateView");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return PluginResourcesKt.inflate(contextRequireContext, R.layout.__res_0x7f0d0c74, viewGroup, false);
    }
}
