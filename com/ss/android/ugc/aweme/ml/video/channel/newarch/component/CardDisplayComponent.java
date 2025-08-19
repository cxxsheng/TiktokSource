package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C0ME3;
import X.C1B0K;
import X.C1B8J;
import X.C2203461B5p;
import X.InterfaceC1231840i3H;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.strategy.RecommendByPlayProgressStrategy;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes28.dex */
public final class CardDisplayComponent extends C1B8J implements InterfaceC1231840i3H {
    public final MLVideoChannelType b;
    public int c;
    public final int d;
    public final Set<String> e;
    public final C1B0K f;

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        RecommendByPlayProgressStrategy.LIZIZ();
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        AccountService.LIZLLL().removeLoginOrLogoutListener(this.f);
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
        BuildersKt__Builders_commonKt.launch$default(LJIILIIL().LLJIJIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CardDisplayComponent$handlePauseP$1(num, this, null), 2, null);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1B0K] */
    public CardDisplayComponent(MLVideoChannelType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.b = type;
        this.d = MLChannelCacheCategoryOpt.LIZ().LJIIJ();
        this.e = new LinkedHashSet();
        this.f = new IAccountService.ILoginOrLogoutListener() { // from class: X.1B0K
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "CardDisplayComponent";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                ((LinkedList) C1B0L.LJ.LIZIZ).clear();
                C1B0L.LJI.set(false);
            }
        };
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        AccountService.LIZLLL().addLoginOrLogoutListener(this.f);
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C2203461B5p.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 626));
    }
}
