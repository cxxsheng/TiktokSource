package com.ss.android.ugc.aweme.trends.viewholder;

import X.AbstractC1077990e38;
import X.C0G0D;
import X.C1075010dyK;
import X.C1332480kfb;
import X.C1334860kjR;
import X.C1334870kjS;
import X.C1335080kjn;
import X.C1335160kjv;
import X.C2227308hI;
import Y.ACListenerS29S0200000_16;
import Y.ACListenerS40S0200000_28;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.trends.ab.TrendsDetailMaterialShootClickWholeCellAB;
import com.ss.android.ugc.aweme.trends.network.TrendsDetail;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.presenter.TrendsDetailMaterialCardShootBtnPresenter;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import com.ss.ugc.aweme.TrendsInfo;
import com.ss.ugc.aweme.TrendsMaterial;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public final class TrendsDetailMaterialCardViewHolder extends TrendsDetailBaseViewHolder<C1334860kjR> {
    public final OwnerViewModelLazy i;
    public final SmartImageView j;
    public final DmtTextView k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f13654m;

    /* JADX WARN: Multi-variable type inference failed */
    public final TrendsDetailActivityPageData l2() {
        return (TrendsDetailActivityPageData) this.c.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder, X.AbstractC1078560e43
    public final void i2() throws Resources.NotFoundException {
        TrendsMaterial trendsMaterial;
        Integer numValueOf;
        String str;
        Boolean boolValueOf;
        int dimensionPixelSize;
        List<TrendsInfo> trendsInfos;
        TrendsInfo trendsInfo;
        List<TrendsMaterial> list;
        super.i2();
        C1334860kjR c1334860kjR = (C1334860kjR) this.g;
        if (c1334860kjR != null && (trendsMaterial = c1334860kjR.LIZ) != null) {
            TrendsDetail value = ((TrendsDetailViewModel) this.i.getValue()).b.getValue();
            if (value != null && (trendsInfos = value.getTrendsInfos()) != null && (trendsInfo = (TrendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) trendsInfos)) != null && (list = trendsInfo.trendsMaterials) != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            int iLJI = C0G0D.LJI(numValueOf);
            int screenWidth = ScreenUtils.INSTANCE.getScreenWidth(this.itemView.getContext());
            C1335160kjv c1335160kjv = C1332480kfb.LIZ;
            if (c1335160kjv.LIZLLL()) {
                if (iLJI <= 1) {
                    ViewExtensionFunctionsKt.updateLayoutSize(screenWidth - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, this.itemView);
                } else {
                    ViewExtensionFunctionsKt.updateLayoutSize(screenWidth - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, this.itemView);
                }
            } else if (!C1334870kjS.LIZ() && iLJI <= 1) {
                ViewExtensionFunctionsKt.updateLayoutSize((int) (screenWidth * 0.9d), -1, this.itemView);
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._065_res_0x7f0ab0ad);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ViewExtensionFunctionsKt.updateLayoutSize(-1, -1, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
            }
            SmartImageView smartImageView = this.j;
            if (smartImageView != null) {
                if (trendsMaterial.materialType == 9) {
                    dimensionPixelSize = this.itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ae3);
                } else if (c1335160kjv.LIZLLL()) {
                    dimensionPixelSize = this.itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ae4);
                } else {
                    dimensionPixelSize = this.itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ae6);
                }
                ViewExtensionFunctionsKt.updateLayoutSize(dimensionPixelSize, dimensionPixelSize, smartImageView);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(trendsMaterial.cover));
                lightenImageRequestBuilderLoad.LJIILIIL = dimensionPixelSize;
                lightenImageRequestBuilderLoad.LJIILJJIL = dimensionPixelSize;
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            }
            DmtTextView dmtTextView = this.k;
            if (dmtTextView != null) {
                dmtTextView.setText(trendsMaterial.name);
            }
            if (StringExtKt.isNotNullOrEmpty(trendsMaterial.nickName)) {
                str = trendsMaterial.nickName;
            } else {
                str = trendsMaterial.subTitle;
            }
            if (StringExtKt.isNotNullOrEmpty(str)) {
                DmtTextView dmtTextView2 = this.l;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(str);
                    dmtTextView2.setVisibility(0);
                }
            } else {
                DmtTextView dmtTextView3 = this.l;
                if (dmtTextView3 != null) {
                    dmtTextView3.setVisibility(8);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS40S0200000_28(this, trendsMaterial, 29));
            if (c1335160kjv.LIZLLL()) {
                View view = this.f13654m;
                if (view != null) {
                    ViewExtensionsKt.LJIIIIZZ(view);
                }
                TrendsInfo trendsInfo2 = l2().getTrendsInfo();
                if (trendsInfo2 != null) {
                    boolValueOf = Boolean.valueOf(trendsInfo2.materialBanClick);
                } else {
                    boolValueOf = null;
                }
                if (C0G0D.LIZLLL(boolValueOf)) {
                    View view2 = this.f13654m;
                    if (view2 != null) {
                        ViewExtensionsKt.makeGone(view2);
                    }
                    if (!((Boolean) TrendsDetailMaterialShootClickWholeCellAB.LIZ.getValue()).booleanValue()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, null);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS29S0200000_16(this, trendsMaterial, 68));
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder
    public final void k2(List<AbstractC1077990e38<C1334860kjR>> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        list.add(new TrendsDetailMaterialCardShootBtnPresenter(this, (TrendsDetailActivityPageData) this.c.LIZ));
        list.add(new C1335080kjn(this, (TrendsDetailActivityPageData) this.c.LIZ));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsDetailMaterialCardViewHolder(View itemView, C1075010dyK<TrendsDetailActivityPageData> vhContext) {
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailViewModel.class), new ALambdaS859S0100000_28(this, 1005), null);
        RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) h2(R.id._060_res_0x7f0ab0a8);
        this.j = (SmartImageView) h2(R.id._06z_res_0x7f0ab0a7);
        this.k = (DmtTextView) h2(R.id._065_res_0x7f0ab0ad);
        this.l = C1332480kfb.LIZ.LIZLLL() ? (DmtTextView) h2(R.id._06y_res_0x7f0ab0a6) : null;
        this.f13654m = h2(R.id._06x_res_0x7f0ab0a5);
        if (roundedFrameLayout != null) {
            roundedFrameLayout.setRadius(itemView.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070ae2));
        }
    }
}
