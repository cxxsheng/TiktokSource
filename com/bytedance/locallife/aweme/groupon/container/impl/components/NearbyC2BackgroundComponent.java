package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C507150Jny;
import X.C972830bJW;
import X.C973460bKX;
import X.C973590bKk;
import X.C974610bMO;
import X.C975700bO9;
import X.C981570bXc;
import X.C987440bh5;
import X.InterfaceC973680bKt;
import X.InterfaceC973700bKv;
import X.InterfaceC975600bNz;
import X.InterfaceC980940bWb;
import X.InterfaceC981650bXk;
import X.InterfaceC987450bh6;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.GrouponCacheSaasData;
import com.bytedance.locallife.aweme.groupon.experiment.ActivityResourceOptExp;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2SaasFeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.TabActivityBgStruct;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2BackgroundComponent extends AbstractC981210bX2 implements InterfaceC973700bKv {
    public SmartImageView i;
    public String j;
    public UrlStruct k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7942m;
    public final C987440bh5 n;

    @Override // X.InterfaceC973700bKv
    public final void LJJLL(C973590bKk<C975700bO9> params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroyView() {
        super.onDestroyView();
        InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = this.a.LJIIIIZZ();
        if (interfaceC975600bNzLJIIIIZZ != null) {
            interfaceC975600bNzLJIIIIZZ.LIZIZ(this);
        }
    }

    public final void LJIJ(String textColorTheme) {
        Intrinsics.checkNotNullParameter(textColorTheme, "textColorTheme");
        InterfaceC987450bh6 interfaceC987450bh6LJ = this.a.LJ();
        if (interfaceC987450bh6LJ != null) {
            interfaceC987450bh6LJ.LIZJ(textColorTheme);
        }
        InterfaceC987450bh6 interfaceC987450bh6LJ2 = this.a.LJ();
        if (interfaceC987450bh6LJ2 != null) {
            interfaceC987450bh6LJ2.LJ(textColorTheme);
        }
    }

    @Override // X.InterfaceC973700bKv
    public final void LJJII(C973460bKX data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (ActivityResourceOptExp.LIZ() && !data.c) {
            return;
        }
        LJIIZILJ(data.f);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(com.ss.android.ugc.aweme.bizmodule.diamond.api.TabActivityBgStruct r10) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2BackgroundComponent.LJIIZILJ(com.ss.android.ugc.aweme.bizmodule.diamond.api.TabActivityBgStruct):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2BackgroundComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 112));
        this.f7942m = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(nearbyC2Context, 113));
        this.n = new C987440bh5(this, nearbyC2Context);
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Pair<Boolean, Integer>> mutableLiveDataLJIIIIZZ;
        GrouponCacheSaasData grouponCacheSaasDataLJFF;
        TabActivityBgStruct tabActivityBg;
        long jLongValue;
        InterfaceC981650bXk interfaceC981650bXkLIZ;
        C981570bXc c981570bXcLJFF;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = this.a.LJIIIIZZ();
        if (interfaceC975600bNzLJIIIIZZ != null) {
            interfaceC975600bNzLJIIIIZZ.LJIIIIZZ(this);
        }
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rz9);
        this.i = smartImageView;
        if (smartImageView != null) {
            Lazy lazy = FmpCalculator.LJJJJZ;
            smartImageView.setTag(R.id.jar, Boolean.TRUE);
        }
        SmartImageView smartImageView2 = this.i;
        if (smartImageView2 != null && (layoutParams = smartImageView2.getLayoutParams()) != null) {
            layoutParams.height = ((Number) this.l.getValue()).intValue();
        }
        InterfaceC973680bKt interfaceC973680bKt = this.a;
        if (interfaceC973680bKt != null && (interfaceC981650bXkLIZ = interfaceC973680bKt.LIZ()) != null && (c981570bXcLJFF = interfaceC981650bXkLIZ.LJFF()) != null) {
            c981570bXcLJFF.LIZ = ((Number) this.l.getValue()).intValue();
        }
        ((NearbyDiamondVM) this.f7942m.getValue()).f.observe(this.a.getLifecycleOwner(), new C507150Jny(new ALambdaS907S0100000_23(this, 112)));
        if (ActivityResourceOptExp.LIZ()) {
            C972830bJW<NearbyC2SaasFeedCacheManager> c972830bJW = NearbyC2SaasFeedCacheManager.LJIJ;
            NearbyC2SaasFeedCacheManager nearbyC2SaasFeedCacheManagerLIZ = C974610bMO.LIZ(this.e);
            if (nearbyC2SaasFeedCacheManagerLIZ != null && (grouponCacheSaasDataLJFF = nearbyC2SaasFeedCacheManagerLIZ.LJFF(true)) != null && (tabActivityBg = grouponCacheSaasDataLJFF.getTabActivityBg()) != null) {
                long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
                Long activityExpireTime = tabActivityBg.getActivityExpireTime();
                if (activityExpireTime != null) {
                    jLongValue = activityExpireTime.longValue();
                } else {
                    jLongValue = 0;
                }
                if (seconds < jLongValue) {
                    LJIIZILJ(tabActivityBg);
                }
            }
        }
        InterfaceC987450bh6 interfaceC987450bh6LJ = this.a.LJ();
        if (interfaceC987450bh6LJ != null && (mutableLiveDataLJIIIIZZ = interfaceC987450bh6LJ.LJIIIIZZ()) != null) {
            mutableLiveDataLJIIIIZZ.observe(this.a.getLifecycleOwner(), new C507150Jny(AFLambdaS377S0000000_19.get$arr$(116)));
        }
    }
}
