package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class HalfPageSessionListHeaderUI extends SessionListHeaderUI {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.SessionListHeaderUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.SessionListHeaderUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.SessionListHeaderUI
    public void onBindChild() {
        super.onBindChild();
        attach(new ALambdaS867S0100000_36(this, 633));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.SessionListHeaderUI
    public void initDivider() {
        setMDividerBottom(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.rmc));
        UIUtils.setViewVisibility(getMDividerBottom(), 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HalfPageSessionListHeaderUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
