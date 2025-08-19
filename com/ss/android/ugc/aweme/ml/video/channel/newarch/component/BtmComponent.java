package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1B8J;
import X.InterfaceC1231840i3H;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;

/* loaded from: classes36.dex */
public final class BtmComponent extends C1B8J implements InterfaceC1231840i3H {
    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        BtmSDK.INSTANCE.registerBtmPageOnCreate(LJIILIIL().getFragment(), "a1128.b626969", (String) null);
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
        BtmSDK.INSTANCE.onPageHide(LJIILIIL().getFragment(), (Boolean) null);
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        Fragment fragment = LJIILIIL().getFragment();
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmSDK.onPageShow(fragment, (Boolean) null, pageShowParams);
    }
}
