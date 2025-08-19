package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes7.dex */
public final /* synthetic */ class LivePromotionListGroupPresenter$observeData$6 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public LivePromotionListGroupPresenter$observeData$6(Object obj) {
        super(1, obj, LivePromotionListGroupPresenter.class, "setListBackgroundColorString", "setListBackgroundColorString(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        QFragmentPresenter qFragmentPresenter = (QFragmentPresenter) this.receiver;
        qFragmentPresenter.getClass();
        ECColorUtils.INSTANCE.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(str);
        if (numLIZIZ != null) {
            qFragmentPresenter.getQuery().find(R.id.ox__res_0x7f0a639b).view().setBackgroundColor(numLIZIZ.intValue());
        }
    }
}
