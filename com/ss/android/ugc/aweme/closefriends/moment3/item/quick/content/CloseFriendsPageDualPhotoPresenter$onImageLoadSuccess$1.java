package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content;

import X.C1400860mRt;
import X.C1401650mTA;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public final /* synthetic */ class CloseFriendsPageDualPhotoPresenter$onImageLoadSuccess$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
    public CloseFriendsPageDualPhotoPresenter$onImageLoadSuccess$1(Object obj) {
        super(2, obj, C1400860mRt.class, "onBgColorParseSuccess", "onBgColorParseSuccess(II)V", 0);
    }

    public final void invoke(int i, int i2) {
        C1401650mTA c1401650mTA = ((MomentSyncPresenter) this.receiver).a.LIZIZ;
        if (c1401650mTA != null) {
            c1401650mTA.Zk1(i2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }
}
