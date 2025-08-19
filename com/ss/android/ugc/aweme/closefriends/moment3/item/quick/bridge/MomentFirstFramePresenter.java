package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bridge;

import X.InterfaceC1400690mRc;
import X.InterfaceC1400720mRf;
import X.InterfaceC1402710mUs;
import android.view.View;
import com.bytedance.commerce.base.view.OneShotPreDrawListener;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentFirstFramePresenter extends MomentSyncPresenter {
    public final Lazy n;

    public MomentFirstFramePresenter() {
        super(0);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 175));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (interfaceC1400690mRc != null && (interfaceC1400690mRc instanceof InterfaceC1400720mRf)) {
            InterfaceC1402710mUs interfaceC1402710mUs = (InterfaceC1402710mUs) this.n.getValue();
            if (interfaceC1402710mUs != null) {
                interfaceC1402710mUs.LJII();
            }
            View view = this.f;
            if (view != null) {
                OneShotPreDrawListener.Companion.add(view, new ALambdaS554S0200000_29(view, this, 25));
            }
        }
        InterfaceC1402710mUs interfaceC1402710mUs2 = (InterfaceC1402710mUs) this.n.getValue();
        if (interfaceC1402710mUs2 != null) {
            interfaceC1402710mUs2.LJIIIIZZ();
        }
        View view2 = this.f;
        if (view2 != null) {
            OneShotPreDrawListener.Companion.add(view2, new ALambdaS554S0200000_29(view2, this, 26));
        }
    }
}
