package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager;

import X.InterfaceC1728110uxi;
import X.InterfaceC2276871DxS;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class SessionContentUI extends BasicSessionContentUI implements InterfaceC2276871DxS {
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1bf4;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicSessionContentUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC2276871DxS
    public String scopeName() {
        return "100";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicSessionContentUI
    public void bindRips() {
        attach(new ALambdaS867S0100000_36(this, 632));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionContentUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
