package com.bytedance.android.shopping.visualsearch.view.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.shopping.visualsearch.VisualSearchResultFragmentViewModel;
import com.bytedance.android.shopping.widget.PriceView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.Arrays;
import java.util.Locale;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class VisualSearchProductItemModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VisualSearchProductItemModule";
    }

    public VisualSearchProductItemModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new QFragmentPresenter(fragment) { // from class: X.1E36
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                }

                @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
                public final void onBind(final QModel qModel) {
                    String strValueOf;
                    if (!(qModel instanceof C1E38)) {
                        return;
                    }
                    final VisualSearchResultFragmentViewModel visualSearchResultFragmentViewModel = (VisualSearchResultFragmentViewModel) getQContext().vmOfFragment(VisualSearchResultFragmentViewModel.class);
                    final C2271981DpZ c2271981DpZ = (C2271981DpZ) getQContext().vmOfFragment(C2271981DpZ.class);
                    C1E38 c1e38 = (C1E38) qModel;
                    ECFrescoHelper.bindImage((GenericDraweeView) getQuery().find(R.id.d6__res_0x7f0a1f58).view(), c1e38.a.LIZJ());
                    Query queryFind = getQuery().find(R.id.v02);
                    String strLJIIIZ = c1e38.a.LJIIIZ();
                    if (strLJIIIZ == null) {
                        strLJIIIZ = "";
                    }
                    queryFind.text(strLJIIIZ);
                    getQuery().find(R.id.sfq).text(PluginResourcesKt.string(getQContext().context(), R.string.__res_0x7f11189c, Long.valueOf(c1e38.a.LJII())));
                    PriceView priceView = (PriceView) getQuery().find(R.id.qhh).view();
                    long jLIZLLL = c1e38.a.LIZLLL();
                    long j = 100;
                    if (jLIZLLL % j == 0) {
                        strValueOf = String.valueOf(jLIZLLL / j);
                    } else if (jLIZLLL % 10 == 0) {
                        strValueOf = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(jLIZLLL / 100.0d)}, 1));
                        Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
                    } else {
                        strValueOf = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(jLIZLLL / 100.0d)}, 1));
                        Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
                    }
                    priceView.setPriceText(strValueOf);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().view(), new View.OnClickListener() { // from class: X.1E35
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) throws JSONException {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C1E35.class.getName());
                                LIZ(this, view);
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:6:0x00c1  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public static void LIZ(X.C1E35 r16, android.view.View r17) throws org.json.JSONException {
                            /*
                                Method dump skipped, instructions count: 466
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1E35.LIZ(X.1E35, android.view.View):void");
                        }
                    });
                    c2271981DpZ.getClass();
                    String strLJ = c1e38.a.LJ();
                    if (strLJ != null && (!c2271981DpZ.c.contains(strLJ))) {
                        c2271981DpZ.doEventAction("show_product", TuplesKt.to("author_id", c1e38.a.LIZ()), TuplesKt.to("follow_status", C338640D9f.LIZ(Integer.valueOf(c1e38.a.LIZIZ() ? 1 : 0), c1e38.a.LIZ())), TuplesKt.to("commodity_id", c1e38.a.LJFF()), TuplesKt.to("commodity_type", c1e38.a.LJI()), TuplesKt.to("product_id", strLJ), TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C2271971DpY.LIZ(c1e38.b, c1e38.c.getSessionId(), c1e38.c.getLabLuckPigObjString()))), TuplesKt.to("carrier_source", c2271981DpZ.d.getEnterFrom()), TuplesKt.to("source_method", "visual_search_result"), TuplesKt.to("group_id", c2271981DpZ.d.getGroupId()));
                        c2271981DpZ.c.add(strLJ);
                    }
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        GenericDraweeHierarchy genericDraweeHierarchyBuild;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d6__res_0x7f0a1f58);
        Context context = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d6__res_0x7f0a1f58).getContext();
        if (context != null) {
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(context.getResources());
            genericDraweeHierarchyBuilder.setRoundingParams(RoundingParams.fromCornersRadii(UIUtils.dip2Px(context, 2.0f), UIUtils.dip2Px(context, 2.0f), 0.0f, 0.0f));
            genericDraweeHierarchyBuilder.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            genericDraweeHierarchyBuild = genericDraweeHierarchyBuilder.build();
        } else {
            genericDraweeHierarchyBuild = null;
        }
        draweeView.setHierarchy(genericDraweeHierarchyBuild);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0f43, viewGroup, false);
    }
}
