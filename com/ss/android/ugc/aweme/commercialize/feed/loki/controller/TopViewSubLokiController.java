package com.ss.android.ugc.aweme.commercialize.feed.loki.controller;

import X.AbstractC1673700tXx;
import X.C146D;
import X.C1673740tY1;
import X.C1673790tY6;
import X.C1673830tYA;
import X.C19818112Zc;
import X.InterfaceC1673490tXc;
import X.InterfaceC21510018zv;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class TopViewSubLokiController extends AbstractC1673700tXx {
    public final Lazy A;
    public boolean y;
    public final Lazy z;

    @Override // X.AbstractC1673700tXx
    public final boolean LJJLIIIIJ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C1673830tYA<Object> c1673830tYA;
        C1673830tYA<Integer> c1673830tYA2;
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.n) != null) {
            c1673830tYA2.observe(fragment, (Observer) this.z.getValue(), false);
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA = c1673740tY12.o) != null) {
            c1673830tYA.observe(fragment, (Observer) this.A.getValue(), false);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<Object> c1673830tYA;
        C1673830tYA<Integer> c1673830tYA2;
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.n) != null) {
            c1673830tYA2.removeObserver((Observer) this.z.getValue());
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA = c1673740tY12.o) != null) {
            c1673830tYA.removeObserver((Observer) this.A.getValue());
        }
    }

    @Override // X.AbstractC1673700tXx
    public final void LJJLIIIJ(InterfaceC21510018zv lokiComponent) {
        C1673830tYA<Integer> c1673830tYA;
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        if (this.y) {
            lokiComponent.destroy();
            return;
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 == null || (c1673830tYA = c1673740tY1.n) == null) {
            return;
        }
        c1673830tYA.setValue(1);
    }

    @Override // X.AbstractC1673700tXx
    public final boolean LJJLIIIJJIZ(InterfaceC21510018zv lokiComponent) {
        Map<String, Object> hostData;
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        if (!CommonAdDataBaseUtils.LJJJZ(this.a.getAweme()) || (hostData = lokiComponent.LJIIIZ().getHostData()) == null || !Intrinsics.areEqual(hostData.get("can_show_in_splash"), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopViewSubLokiController(C146D provider, InterfaceC1673490tXc lokiProvider) {
        super(provider, lokiProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 224));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(lokiProvider, 188));
    }

    @Override // X.AbstractC1673700tXx
    public final void LJJLI(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
        C1673740tY1 c1673740tY1;
        C1673830tYA<Integer> c1673830tYA;
        AwemeRawAd awemeRawAdLIZIZ;
        C1673830tYA<Integer> c1673830tYA2;
        Integer value;
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Intrinsics.checkNotNullParameter(error, "error");
        super.LJJLI(lokiComponent, error);
        C1673740tY1 c1673740tY12 = this.b;
        if ((c1673740tY12 == null || (c1673830tYA2 = c1673740tY12.n) == null || (value = c1673830tYA2.getValue()) == null || value.intValue() != -1) && (c1673740tY1 = this.b) != null && (c1673830tYA = c1673740tY1.n) != null) {
            c1673830tYA.setValue(-1);
        }
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "show_failed", null);
        c19818112ZcLJ.LIZJ(error.LIZJ, "fail_reason");
        c19818112ZcLJ.LJIIIZ();
    }
}
