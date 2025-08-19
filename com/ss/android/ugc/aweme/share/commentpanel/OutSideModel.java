package com.ss.android.ugc.aweme.share.commentpanel;

import X.AbstractC1069140dor;
import X.InterfaceC1094210eTI;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class OutSideModel extends AbstractC1069140dor {
    public final InterfaceC1094210eTI j;

    public abstract int LJIILL();

    public abstract String LJIILLIIL();

    @Override // X.AbstractC1069140dor
    public boolean LJI() {
        if (!this.j.isInstalled(AppContextManager.INSTANCE.getApplicationContext())) {
            return false;
        }
        return true;
    }

    public OutSideModel(InterfaceC1094210eTI channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.j = channel;
    }
}
