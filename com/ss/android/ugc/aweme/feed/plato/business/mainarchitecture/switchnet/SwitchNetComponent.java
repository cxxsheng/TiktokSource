package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet;

import X.C1349370l6q;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import Y.AConsumerS128S0100000_41;
import android.os.Bundle;
import android.view.View;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.DateUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SwitchNetComponent extends AbsFeedComponent {
    public final Keva j;
    public Disposable k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9982m;
    public boolean n;
    public long o;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "SwitchNetComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        this.n = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchNetComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = Keva.getRepo("network_keva");
    }

    public final void LJL(Function0<Unit> function0) {
        if (DateUtils.LIZIZ(System.currentTimeMillis()) - this.j.getInt("key_last_toasted_day_r", 0) >= 1) {
            if (this.n) {
                function0.invoke();
            }
            this.l = !this.n;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        this.n = true;
        if (this.f9982m) {
            LJJZ(new ALambdaS872S0100000_41(this, 168));
        }
        if (this.l) {
            LJL(new ALambdaS872S0100000_41(this, 169));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZ(kotlin.jvm.functions.Function0<kotlin.Unit> r8) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 != 0) goto Lb
            return
        Lb:
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            r3 = 0
            if (r0 == 0) goto L21
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            boolean r6 = r0.showUserCellularEnable()
        L1a:
            boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetTask.e
            if (r0 != 0) goto L23
            if (r6 != 0) goto L23
            return
        L21:
            r6 = 0
            goto L1a
        L23:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.setting.ab.SwitchNetPreciseExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L32
            return
        L32:
            long r4 = r7.o
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L49
            long r4 = android.os.SystemClock.uptimeMillis()
            long r0 = r7.o
            long r4 = r4 - r0
            r1 = 60000(0xea60, double:2.9644E-319)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L49
            return
        L49:
            X.0Xaq r5 = X.C855730Xaq.LIZJ
            java.lang.String r0 = "key_shown_switch_net_notice_counts_r"
            int r1 = r5.LIZ(r3, r0)
            r0 = 4
            java.lang.String r4 = "key_live_first_show"
            r2 = 1
            if (r1 < r0) goto L91
            com.bytedance.keva.Keva r0 = r7.j
            boolean r0 = r0.getBoolean(r4, r3)
            if (r0 != 0) goto L96
            com.bytedance.keva.Keva r0 = r7.j
            r0.storeBoolean(r4, r2)
        L64:
            long r0 = java.lang.System.currentTimeMillis()
            int r1 = com.ss.android.ugc.aweme.utils.DateUtils.LIZIZ(r0)
            java.lang.String r0 = "key_shown_switch_net_notice_time_r"
            int r0 = r5.LIZ(r3, r0)
            int r1 = r1 - r0
            r0 = 7
            if (r1 >= r0) goto L83
            com.bytedance.keva.Keva r0 = r7.j
            boolean r0 = r0.getBoolean(r4, r3)
            if (r0 != 0) goto L95
            com.bytedance.keva.Keva r0 = r7.j
            r0.storeBoolean(r4, r2)
        L83:
            boolean r0 = r7.n
            if (r0 != 0) goto L8d
            if (r6 != 0) goto L8d
            r3 = 1
        L8a:
            r7.f9982m = r3
            return
        L8d:
            r8.invoke()
            goto L8a
        L91:
            r0 = 2
            if (r1 < r0) goto L83
            goto L64
        L95:
            return
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetComponent.LJJZ(kotlin.jvm.functions.Function0):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Disposable disposableSubscribe;
        Observable<Integer> observableLJFF = C1349370l6q.LIZIZ().LJFF();
        if (observableLJFF != null) {
            disposableSubscribe = observableLJFF.subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS925S0100000_41(this, 34), 18));
        } else {
            disposableSubscribe = null;
        }
        this.k = disposableSubscribe;
    }
}
