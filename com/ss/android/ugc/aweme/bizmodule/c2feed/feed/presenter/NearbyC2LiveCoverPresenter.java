package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter;

import X.AbstractC992160boh;
import X.C507630Jok;
import X.C787530Uo8;
import X.C794060Uyf;
import X.InterfaceC997190bwo;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLiveOptExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2LiveCoverPresenter extends AbstractC992160boh {
    public FrameLayout n;
    public SmartImageView o;
    public DuxImageView p;
    public int q;

    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final NearbyPageType LJIJJ() {
        return this.c.q0().LIZ.getPageType();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2LiveCoverPresenter(InterfaceC997190bwo nearbyC2VideoContext) {
        super(nearbyC2VideoContext);
        Intrinsics.checkNotNullParameter(nearbyC2VideoContext, "nearbyC2VideoContext");
    }

    @Override // X.AbstractC992160boh
    public final void LJIIJJI(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e5__res_0x7f0a257a);
        this.o = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fca);
        this.p = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h6h);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x023b  */
    @Override // X.AbstractC992160boh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.C988120biB r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LiveCoverPresenter.LJII(X.0biB):void");
    }

    @Override // X.AbstractC992160boh
    public final void LJIILL(Fragment fragment, LifecycleOwner lifecycleOwner) {
        C787530Uo8 c787530Uo8LIZ;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        super.LJIILL(fragment, lifecycleOwner);
        if (NearbyC2FeedLiveOptExp.LIZ() && (c787530Uo8LIZ = C794060Uyf.LIZ(fragment)) != null && (mutableLiveData = c787530Uo8LIZ.a) != null) {
            mutableLiveData.observe(fragment, new C507630Jok(new ALambdaS903S0100000_19(this, 423)));
        }
    }
}
