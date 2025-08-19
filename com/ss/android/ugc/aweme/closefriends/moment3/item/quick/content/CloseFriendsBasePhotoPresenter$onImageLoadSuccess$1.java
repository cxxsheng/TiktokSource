package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class CloseFriendsBasePhotoPresenter$onImageLoadSuccess$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
    public CloseFriendsBasePhotoPresenter$onImageLoadSuccess$1(Object obj) {
        super(2, obj, CloseFriendsBasePhotoPresenter.class, "onBgColorParseSuccess", "onBgColorParseSuccess(II)V", 0);
    }

    public final void invoke(int i, int i2) {
        ((CloseFriendsBasePhotoPresenter) this.receiver).c0(i2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }
}
