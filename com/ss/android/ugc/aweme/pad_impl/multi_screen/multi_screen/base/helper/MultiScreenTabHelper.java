package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper;

import X.C1BN0;
import X.C2266041Dfz;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MultiScreenTabHelper extends AbsMultiScreenHelper {
    public final Lazy LJFF;

    @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
    public final void LIZ() {
        if (!(this.LIZ.LIZ instanceof IMainActivity)) {
            return;
        }
        C2266041Dfz c2266041Dfz = (C2266041Dfz) this.LJFF.getValue();
        c2266041Dfz.getClass();
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.kf1(c2266041Dfz);
        }
        EventBusWrapper.register(c2266041Dfz);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
    public final void onDestroyView() {
        if (!(this.LIZ.LIZ instanceof IMainActivity)) {
            return;
        }
        C2266041Dfz c2266041Dfz = (C2266041Dfz) this.LJFF.getValue();
        c2266041Dfz.getClass();
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.bH0(c2266041Dfz);
        }
        EventBusWrapper.unregister(c2266041Dfz);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiScreenTabHelper(MultiScreenHelperManager manager) {
        super(manager);
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 375));
    }
}
