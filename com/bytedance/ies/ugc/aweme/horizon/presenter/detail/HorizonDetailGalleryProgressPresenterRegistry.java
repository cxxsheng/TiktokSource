package com.bytedance.ies.ugc.aweme.horizon.presenter.detail;

import X.C21629519e6;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.SlidesClickPreviewView;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class HorizonDetailGalleryProgressPresenterRegistry implements IHorizonPresenterRegistry {
    public static HorizonDetailGalleryProgressPresenterRegistry LIZ() {
        return new HorizonDetailGalleryProgressPresenterRegistry();
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final String getId() {
        return IHorizonPresenterRegistry.DefaultImpls.getId(this);
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final IHorizonViewPresenter createPresenter(final CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (SlidesUtils.LIZIZ(params.getAweme())) {
            return new FlowDetailPinchGalleryPresenter(params) { // from class: X.0e0N
                public C1076270e0M w;

                @Override // com.bytedance.ies.ugc.aweme.horizon.presenter.detail.FlowDetailPinchGalleryPresenter
                public final void LJJIJL(View rootView) {
                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                }

                @Override // com.bytedance.ies.ugc.aweme.horizon.presenter.detail.FlowDetailPinchGalleryPresenter
                public final void LJJIJIL(boolean z) {
                    ViewGroup viewGroup = this.n;
                    if (viewGroup != null) {
                        ViewExtentionKt.LIZIZ(viewGroup, z);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(params);
                    Intrinsics.checkNotNullParameter(params, "params");
                }

                @Override // com.bytedance.ies.ugc.aweme.horizon.presenter.detail.FlowDetailPinchGalleryPresenter
                public final void LJJIJIIJIL(boolean z) {
                    ViewGroup viewGroup;
                    ICommonHorizonView commonHorizonView;
                    if (z && (viewGroup = this.n) != null && (commonHorizonView = getParams().getCommonHorizonView()) != null) {
                        ViewExtensionsKt.LJIIIIZZ(viewGroup);
                        if (this.w == null) {
                            C1076270e0M c1076270e0MLIZ = C1076260e0L.LIZ(viewGroup);
                            this.w = c1076270e0MLIZ;
                            c1076270e0MLIZ.showProgressBar(getAweme());
                            viewGroup.addView(c1076270e0MLIZ.c);
                            c1076270e0MLIZ.LIZ(commonHorizonView);
                            SlidesClickPreviewView slidesClickPreviewView = c1076270e0MLIZ.c;
                            if (slidesClickPreviewView != null) {
                                slidesClickPreviewView.setPadding(slidesClickPreviewView.getPaddingLeft(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), slidesClickPreviewView.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            }
                            c1076270e0MLIZ.LIZIZ(this);
                        }
                    }
                }
            };
        }
        return new FlowDetailPinchGalleryPresenter(params);
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final boolean isEnable(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C21629519e6.LJJJJI(params.getAweme())) {
            return false;
        }
        if (params.LIZIZ().LJJJ != HorizonEnterFrom.DETAIL && params.LIZIZ().LJJJ != HorizonEnterFrom.FLOW_DETAIL) {
            return false;
        }
        return true;
    }
}
