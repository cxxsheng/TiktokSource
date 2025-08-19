package com.bytedance.android.window.shop.holder.presenter;

import X.C609740Np3;
import com.bytedance.android.ec.model.ECUrlModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowHeaderFollowAboutPresenter$fansClubPlugin$2$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public WindowHeaderFollowAboutPresenter$fansClubPlugin$2$1(Object obj) {
        super(1, obj, WindowHeaderFollowAboutPresenter.class, "updateFansClubFollowBubbleTag", "updateFansClubFollowBubbleTag(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ECUrlModel eCUrlModel;
        WindowHeaderFollowAboutPresenter windowHeaderFollowAboutPresenter = (WindowHeaderFollowAboutPresenter) this.receiver;
        C609740Np3 c609740Np3 = windowHeaderFollowAboutPresenter.h;
        if (c609740Np3 != null) {
            eCUrlModel = c609740Np3.f1894t;
        } else {
            eCUrlModel = null;
        }
        windowHeaderFollowAboutPresenter.LLL(z, eCUrlModel);
    }
}
