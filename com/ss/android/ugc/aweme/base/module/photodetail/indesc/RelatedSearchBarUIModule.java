package com.ss.android.ugc.aweme.base.module.photodetail.indesc;

import X.C1071580dsn;
import X.C1071610dsq;
import X.C1071730dt2;
import X.C1072320dtz;
import X.InterfaceC1071520dsh;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras.PhotosExtrasItem;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes18.dex */
public class RelatedSearchBarUIModule extends ResIdUIModule implements InterfaceC1071520dsh {
    public final int a;

    @Override // com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d31aa;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "RelatedSearchBarUIModule";
    }

    @Override // X.InterfaceC1071520dsh
    public final int getPriority() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (this.a == PhotosExtrasItem.RELATED_SEARCH_BAR.getPriority()) {
            return new RelatedSearchBarPresenter();
        }
        return null;
    }

    public RelatedSearchBarUIModule(int i) {
        super((ConstraintLayout.LayoutParams) null, 3);
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof C1071610dsq) {
            Aweme aweme = ((C1072320dtz) ((C1071580dsn) qModel).d).LIZ;
            if (aweme != null && C1071730dt2.LIZIZ(aweme) != null) {
                return super.visibility(qModel);
            }
            return 8;
        }
        return super.visibility(qModel);
    }
}
