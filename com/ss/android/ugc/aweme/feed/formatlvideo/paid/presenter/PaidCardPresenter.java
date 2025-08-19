package com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter;

import X.C03MS;
import X.C09EO;
import X.C1348700l5l;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.viewmodel.PaidLVideoVideoModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes45.dex */
public final class PaidCardPresenter extends C1348700l5l {
    public PaidLVideoVideoModel u;

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        MutableLiveData<C09EO> mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        PaidLVideoVideoModel paidLVideoVideoModel = (PaidLVideoVideoModel) new ViewModelLazy(Reflection.getOrCreateKotlinClass(PaidLVideoVideoModel.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment, 221), (Function0<Unit>) 913), AFLambdaS300S0000000_4.get$arr$(378)).getValue();
        this.u = paidLVideoVideoModel;
        if (paidLVideoVideoModel != null && (mutableLiveData = paidLVideoVideoModel.d) != null) {
            mutableLiveData.observe(fragment, new C03MS(new Function1<C09EO, Unit>() { // from class: com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidCardPresenter$observeVM$2
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
                /* JADX WARN: Removed duplicated region for block: B:25:0x00a0  */
                /* JADX WARN: Removed duplicated region for block: B:28:0x00d0  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x0105  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x0135  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x0149  */
                /* JADX WARN: Removed duplicated region for block: B:43:0x016f  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x01c9  */
                /* JADX WARN: Removed duplicated region for block: B:52:0x01cf  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C09EO r13) {
                    /*
                        Method dump skipped, instructions count: 466
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidCardPresenter$observeVM$2.invoke(java.lang.Object):java.lang.Object");
                }
            }));
        }
    }
}
