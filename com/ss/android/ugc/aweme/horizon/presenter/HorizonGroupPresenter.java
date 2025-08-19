package com.ss.android.ugc.aweme.horizon.presenter;

import X.C1660630tCs;
import X.C1664360tIt;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS0S0002001_33;
import kotlin.jvm.internal.ALambdaS40S0010000_33;
import kotlin.jvm.internal.ALambdaS46S0001000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonGroupPresenter extends C1660630tCs implements HorizonImageLoadListener, ICommonHorizonViewPresenter {
    @Override // com.ss.android.ugc.aweme.horizon.presenter.ICommonHorizonViewPresenter
    public final boolean isDynamicPresenter() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.ICommonHorizonViewPresenter
    public final boolean isMeetCondition(CommonHorizonModel commonHorizonModel) {
        return true;
    }

    @Override // X.C1660630tCs, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void onConfigChanged() {
        LIZJ(AFLambdaS391S0000000_33.get$arr$(152));
    }

    @Override // X.C1660630tCs, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void onDestroy() {
        LIZJ(AFLambdaS391S0000000_33.get$arr$(153));
    }

    @Override // X.C1660630tCs, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void reset() {
        LIZJ(AFLambdaS391S0000000_33.get$arr$(154));
    }

    @Override // X.C1660630tCs, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void unbind() {
        LIZJ(AFLambdaS391S0000000_33.get$arr$(155));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonGroupPresenter(CommonHorizonParams commonParams) {
        super(commonParams);
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
    }

    @Override // X.C1660630tCs, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void bind(HorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        LIZJ(new ALambdaS917S0100000_33(model, 324));
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onBlurHashCompleted(C1664360tIt params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LIZJ(new ALambdaS917S0100000_33(params, 325));
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.ICommonHorizonViewPresenter
    public final void onClipProgressFull(int i) {
        LIZJ(new ALambdaS46S0001000_33(i, 3));
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onCompleted(HorizonImageLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LIZJ(new ALambdaS917S0100000_33(params, 326));
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onFailed(HorizonImageLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LIZJ(new ALambdaS917S0100000_33(params, 327));
    }

    @Override // X.C1660630tCs, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        LIZJ(new ALambdaS46S0001000_33(i, 4));
    }

    @Override // X.C1660630tCs, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        LIZJ(new ALambdaS46S0001000_33(i, 5));
    }

    @Override // X.C1660630tCs, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void onSelected(boolean z) {
        LIZJ(new ALambdaS40S0010000_33(z, 3));
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onStarted(int i) {
        LIZJ(new ALambdaS46S0001000_33(i, 6));
    }

    public final void LIZJ(Function1<? super IHorizonViewPresenter, Unit> function1) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.ICommonHorizonViewPresenter
    public final void bindModel(CommonHorizonModel model) {
        ICommonHorizonViewPresenter iCommonHorizonViewPresenter;
        Intrinsics.checkNotNullParameter(model, "model");
        int size = ((ArrayList) this.a).size();
        for (int i = 0; i < size; i++) {
            IHorizonViewPresenter iHorizonViewPresenter = (IHorizonViewPresenter) ((ArrayList) this.a).get(i);
            if ((iHorizonViewPresenter instanceof ICommonHorizonViewPresenter) && (iCommonHorizonViewPresenter = (ICommonHorizonViewPresenter) iHorizonViewPresenter) != null) {
                iCommonHorizonViewPresenter.bindModel(model);
            }
        }
    }

    @Override // X.C1660630tCs, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        LIZJ(new ALambdaS0S0002001_33(i, f, i2, 1));
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.ICommonHorizonViewPresenter
    public final void setCurrentPosition(final int i, final boolean z, final long j, final boolean z2, final boolean z3) {
        LIZJ(new Function1<IHorizonViewPresenter, Unit>() { // from class: com.ss.android.ugc.aweme.horizon.presenter.HorizonGroupPresenter.setCurrentPosition.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IHorizonViewPresenter iHorizonViewPresenter) {
                ICommonHorizonViewPresenter iCommonHorizonViewPresenter;
                IHorizonViewPresenter it = iHorizonViewPresenter;
                Intrinsics.checkNotNullParameter(it, "it");
                if ((it instanceof ICommonHorizonViewPresenter) && (iCommonHorizonViewPresenter = (ICommonHorizonViewPresenter) it) != null) {
                    iCommonHorizonViewPresenter.setCurrentPosition(i, z, j, z2, z3);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
