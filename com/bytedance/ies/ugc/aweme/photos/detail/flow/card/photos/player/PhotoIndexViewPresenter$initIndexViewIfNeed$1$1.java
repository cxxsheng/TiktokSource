package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player;

import X.C1660490tCe;
import X.C1663080tGp;
import X.C3254017x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final /* synthetic */ class PhotoIndexViewPresenter$initIndexViewIfNeed$1$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    public PhotoIndexViewPresenter$initIndexViewIfNeed$1$1(Object obj) {
        super(0, obj, PhotoIndexViewPresenter.class, "canIndexViewShow", "canIndexViewShow()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        PhotoIndexViewPresenter photoIndexViewPresenter = (PhotoIndexViewPresenter) this.receiver;
        if (Intrinsics.areEqual(((C1663080tGp) photoIndexViewPresenter.j.getValue()).e.getValue(), Boolean.TRUE)) {
            z = false;
        } else if (C1660490tCe.LJIIJJI(photoIndexViewPresenter.LJJJI())) {
            z = C3254017x.LIZ;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
