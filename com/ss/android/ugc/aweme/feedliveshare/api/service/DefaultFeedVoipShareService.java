package com.ss.android.ugc.aweme.feedliveshare.api.service;

import X.AnonymousClass1495;
import X.AnonymousClass1496;
import X.AnonymousClass1498;
import X.C10LS;
import X.C148R;
import X.C148W;
import X.C149C;
import X.C1815400xEV;
import X.C1817020xH7;
import X.C778490UYy;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DefaultFeedVoipShareService implements IFeedVoipShareService {
    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LIZ(Function0 callback, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LIZIZ(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LIZJ(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final boolean LJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJFF(C1815400xEV callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final C148R LJI(Bundle bundle) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJII(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIIIZ(C149C c149c) {
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIIJ(C778490UYy flsUser) {
        Intrinsics.checkNotNullParameter(flsUser, "flsUser");
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIIL(AnonymousClass1498 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIILIIL(Function1 callback, String str, Integer num) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIILJJIL(C1817020xH7 videoOperationCallback) {
        Intrinsics.checkNotNullParameter(videoOperationCallback, "videoOperationCallback");
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final AnonymousClass1496 LJIILL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final AnonymousClass1495 LJIILLIIL(String str, boolean z, boolean z2) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIIZILJ(C10LS c10ls, Function1<Object, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final Fragment LJIJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIJJ(Integer num, Integer num2, String str, Function1 function1, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final C148W getMessageService() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public void onSlidingChangeEvent() {
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final IInterceptor LJIJI() {
        return new IInterceptor() { // from class: X.0jtD
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "getFeedShareRouterInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                return false;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                return false;
            }
        };
    }
}
