package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs;

import X.InterfaceC1728110uxi;
import X.InterfaceC2276871DxS;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class AllTabListUI extends SessionListUI implements InterfaceC2276871DxS {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, X.InterfaceC2276871DxS
    public String scopeName() {
        return "113";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public /* bridge */ /* synthetic */ BasicRipsLogic provideLogic() {
        return provideLogic();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public BaseSessionListLogic provideLogic() {
        return new SessionListLogic(getInjectionAware());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AllTabListUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, null);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        myView.setPadding(0, UnitUtils.dp2px(8.0d), 0, 0);
        ((ViewGroup) myView).setClipToPadding(false);
    }
}
