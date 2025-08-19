package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend;

import X.InterfaceC1071960dtP;
import X.InterfaceC1071980dtR;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class AbsFlowPageComponent implements InterfaceC1071980dtR {
    public final InterfaceC1071960dtP a;
    public final ChainLifecycleOwner b;
    public final Lazy c;

    public void LIZ(boolean z) {
    }

    @Override // X.InterfaceC1071970dtQ
    public void onDestroy() {
    }

    @Override // X.InterfaceC1071970dtQ
    public void onDestroyView() {
    }

    public void onFinish() {
    }

    @Override // X.InterfaceC1071970dtQ
    public void onPause() {
    }

    @Override // X.InterfaceC1071970dtQ
    public void onResume() {
    }

    @Override // X.InterfaceC1071970dtQ
    public final void onStart() {
    }

    @Override // X.InterfaceC1071970dtQ
    public final void onStop() {
    }

    @Override // X.InterfaceC1071970dtQ
    public void onViewCreated(View view, Bundle bundle) {
    }

    public final SlidesDetailParams LIZIZ() {
        return this.a.getPageData().LIZ;
    }

    public final Aweme LIZJ() {
        return this.a.getPageData().LIZIZ;
    }

    public AbsFlowPageComponent(InterfaceC1071960dtP pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.a = pageContext;
        this.b = pageContext.getOwner();
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 138));
    }
}
