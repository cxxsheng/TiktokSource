package com.ss.android.ugc.aweme.miniapp_impl.bdp.view;

import X.C543870LEo;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;

/* loaded from: classes44.dex */
public final class m extends C543870LEo {
    public final /* synthetic */ BdpTransferActivity a;

    public m(BdpTransferActivity bdpTransferActivity) {
        this.a = bdpTransferActivity;
    }

    @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
    public final void onClose(IBulletUIComponent iBulletUIComponent) {
        this.a.finish();
    }
}
