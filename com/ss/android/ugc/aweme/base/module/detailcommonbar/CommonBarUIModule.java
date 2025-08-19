package com.ss.android.ugc.aweme.base.module.detailcommonbar;

import X.C1071580dsn;
import X.C1071610dsq;
import X.C1071730dt2;
import X.C1072320dtz;
import X.InterfaceC1071520dsh;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras.PhotosExtrasItem;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes18.dex */
public final class CommonBarUIModule extends ResIdUIModule implements InterfaceC1071520dsh {
    public final int a;

    @Override // com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d09fe;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommonBarUIModule";
    }

    @Override // X.InterfaceC1071520dsh
    public final int getPriority() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        int i = this.a;
        if (i == PhotosExtrasItem.COMMON_BAR_UNDER_PIC.getPriority()) {
            return new CommonBarPresenter() { // from class: X.0dt5
                @Override // com.ss.android.ugc.aweme.base.module.detailcommonbar.CommonBarPresenter
                public final int LJJJJ() {
                    return 2;
                }

                @Override // com.ss.android.ugc.aweme.base.module.detailcommonbar.CommonBarPresenter, X.AbstractC1077990e38
                public final void LJJIIJZLJL() {
                    super.LJJIIJZLJL();
                }

                @Override // com.ss.android.ugc.aweme.base.module.detailcommonbar.CommonBarPresenter
                public final void LJJJJI(boolean z, boolean z2, boolean z3) {
                    if (z && !z3) {
                        LJJIFFI().setVisibility(0);
                    } else {
                        LJJIFFI().setVisibility(8);
                    }
                }
            };
        }
        if (i == PhotosExtrasItem.COMMON_BAR_UNDER_TIME.getPriority()) {
            return new CommonBarPresenter() { // from class: X.0dt6
                @Override // com.ss.android.ugc.aweme.base.module.detailcommonbar.CommonBarPresenter
                public final int LJJJJ() {
                    return 1;
                }

                @Override // com.ss.android.ugc.aweme.base.module.detailcommonbar.CommonBarPresenter
                public final void LJJJJI(boolean z, boolean z2, boolean z3) {
                    LJJIFFI().setVisibility(0);
                }
            };
        }
        if (i == PhotosExtrasItem.COMMON_BAR_UNDER_PIC_LARGE_PAGE.getPriority()) {
            return new CommonBarPresenter() { // from class: X.0dt4
                @Override // com.ss.android.ugc.aweme.base.module.detailcommonbar.CommonBarPresenter
                public final int LJJJJ() {
                    return 1;
                }

                @Override // com.ss.android.ugc.aweme.base.module.detailcommonbar.CommonBarPresenter
                public final void LJJJJI(boolean z, boolean z2, boolean z3) {
                    if (z && !z3) {
                        LJJIFFI().setVisibility(8);
                    } else {
                        LJJIFFI().setVisibility(0);
                    }
                }
            };
        }
        return null;
    }

    public CommonBarUIModule(int i) {
        super((ConstraintLayout.LayoutParams) null, 3);
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof C1071610dsq) {
            if (!C1071730dt2.LJ(this.a, ((C1072320dtz) ((C1071580dsn) qModel).d).LIZ)) {
                return 8;
            }
            return super.visibility(qModel);
        }
        return super.visibility(qModel);
    }
}
