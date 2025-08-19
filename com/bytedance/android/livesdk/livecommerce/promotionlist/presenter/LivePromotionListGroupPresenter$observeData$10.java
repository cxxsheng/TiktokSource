package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes20.dex */
public final /* synthetic */ class LivePromotionListGroupPresenter$observeData$10 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public LivePromotionListGroupPresenter$observeData$10(Object obj) {
        super(1, obj, LivePromotionListGroupPresenter.class, "setListHeaderExtraMargin", "setListHeaderExtraMargin(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        CJPayViewExtensionsKt.setMarginsDefaultCur(((QFragmentPresenter) this.receiver).getQuery().find(R.id.oyf).view(), null, null, null, Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(i))));
    }
}
