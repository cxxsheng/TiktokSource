package com.ss.android.ugc.aweme.base.module.photodetail.inphoto;

import X.C1071580dsn;
import X.C1071610dsq;
import X.C1071730dt2;
import X.C1072320dtz;
import X.InterfaceC1071520dsh;
import android.util.TypedValue;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.tools.TransitionAnimationHelper;
import com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras.PhotosExtrasItem;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public class PhotoRelatedSearchBarUIModule extends ResIdUIModule implements InterfaceC1071520dsh {
    public final int a;

    @Override // com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d31a9;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PhotoRelatedSearchBarUIModule";
    }

    @Override // X.InterfaceC1071520dsh
    public final int getPriority() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        int i = this.a;
        if (i == PhotosExtrasItem.PHOTO_RELATED_SEARCH_BAR.getPriority()) {
            return new PhotoRelatedSearchBarPresenter() { // from class: X.0dt7
                @Override // com.ss.android.ugc.aweme.base.module.photodetail.inphoto.PhotoRelatedSearchBarPresenter, X.AbstractC1077990e38
                public final void LJJIIJZLJL() {
                    super.LJJIIJZLJL();
                }

                @Override // com.ss.android.ugc.aweme.base.module.photodetail.inphoto.PhotoRelatedSearchBarPresenter
                public final void LJJJJ(boolean z, boolean z2, boolean z3) {
                    if (z && !z3) {
                        LJJIFFI().setVisibility(0);
                    } else {
                        LJJIFFI().setVisibility(8);
                    }
                }
            };
        }
        if (i == PhotosExtrasItem.PHOTO_RELATED_SEARCH_BAR_LARGE_PAGE.getPriority()) {
            return new PhotoRelatedSearchBarPresenter() { // from class: X.0dt8
                @Override // com.ss.android.ugc.aweme.base.module.photodetail.inphoto.PhotoRelatedSearchBarPresenter, X.AbstractC1077990e38
                public final void LJJIIZ() {
                    super.LJJIIZ();
                    Lazy lazy = TransitionAnimationHelper.LIZ;
                    TransitionAnimationHelper.LJIIIIZZ(8.0f, LJJIFFI(), false);
                }

                @Override // com.ss.android.ugc.aweme.base.module.photodetail.inphoto.PhotoRelatedSearchBarPresenter
                public final void LJJJJ(boolean z, boolean z2, boolean z3) {
                    if (z && !z3) {
                        LJJIFFI().setVisibility(8);
                    } else {
                        LJJIFFI().setVisibility(0);
                    }
                    if (z) {
                        float f = 12;
                        ViewExtensionFunctionsKt.setMargin(LJJIFFI(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    if (z2) {
                        if (z3) {
                            float f2 = 16;
                            ViewExtensionFunctionsKt.setMargin(LJJIFFI(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        } else {
                            float f3 = 12;
                            ViewExtensionFunctionsKt.setMargin(LJJIFFI(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                    }
                }
            };
        }
        return null;
    }

    public PhotoRelatedSearchBarUIModule(int i) {
        super((ConstraintLayout.LayoutParams) null, 3);
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof C1071610dsq) {
            if (!C1071730dt2.LIZLLL(((C1072320dtz) ((C1071580dsn) qModel).d).LIZ)) {
                return 8;
            }
            return super.visibility(qModel);
        }
        return super.visibility(qModel);
    }
}
