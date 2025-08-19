package com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter;

import X.AbstractC19258810Fz;
import X.C105Y;
import X.C1AIX;
import X.C1BDC;
import X.C1BFL;
import X.C1BGL;
import X.InterfaceC2206251BGi;
import X.InterfaceC2206261BGj;
import Y.AConsumerS133S0100000_46;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.sight.SightBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS156S0110000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class CellAppearStatePresenter extends AbstractC19258810Fz {
    public final C1BDC l;

    /* renamed from: m, reason: collision with root package name */
    public C1BGL f7688m;

    public abstract String LJI();

    public abstract void LJII(Aweme aweme);

    public void LJIIIIZZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // X.AbstractC19258810Fz
    public final void LIZLLL() {
        C1BGL c1bgl = this.f7688m;
        if (c1bgl == null) {
            return;
        }
        Disposable disposableSubscribe = this.l.LIZLLL.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(c1bgl, 21), 11));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LIZ(disposableSubscribe);
        Disposable disposableSubscribe2 = this.l.LJ.subscribe(new AConsumerS133S0100000_46(c1bgl, 10));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        LIZ(disposableSubscribe2);
        Disposable disposableSubscribe3 = this.l.LJI.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(c1bgl, 22), 11));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        LIZ(disposableSubscribe3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellAppearStatePresenter(View itemView, C1AIX vhContext) {
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        C1BDC c1bdcLIZLLL = vhContext.LIZLLL();
        this.l = c1bdcLIZLLL;
        SightBuilder sightBuilder = new SightBuilder();
        FragmentActivity fragmentActivityRequireActivity = this.c.getFragment().requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sightBuilder.sightActivityState(fragmentActivityRequireActivity, true, c1bdcLIZLLL.LIZ.LIZJ);
        sightBuilder.sightAppState(0L, true, true);
        sightBuilder.canDetect(new C1BFL() { // from class: X.1BDH
            @Override // X.C1BFL
            public final C1BE4 LIZ(View ancestor) {
                Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                C2205471BDi c2205471BDiLIZ = this.LIZ.l.LIZJ.LIZ(ancestor);
                return new C1BE4(c2205471BDiLIZ.LIZ, true, c2205471BDiLIZ.LIZJ);
            }
        });
        sightBuilder.delay(50L);
        sightBuilder.sightLog(new InterfaceC2206251BGi() { // from class: X.1BDe
            @Override // X.InterfaceC2206251BGi
            public final void log(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.LIZ.l.getClass();
            }
        });
        C1BGL c1bglBuild = sightBuilder.build(this.b);
        this.f7688m = c1bglBuild;
        c1bglBuild.LIZIZ(new InterfaceC2206261BGj() { // from class: com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.CellAppearStatePresenter$configSight$1
            @Override // X.InterfaceC2206261BGj
            public final void LIZ(boolean z) {
                CellAppearStatePresenter cellAppearStatePresenter = this.LIZ;
                Aweme aweme = cellAppearStatePresenter.i;
                if (aweme == null) {
                    return;
                }
                C105Y.LIZIZ(cellAppearStatePresenter, new ALambdaS156S0110000_46(z, cellAppearStatePresenter, 0));
                if (z) {
                    this.LIZ.LJII(aweme);
                } else {
                    this.LIZ.LJIIIIZZ(aweme);
                }
            }
        });
    }
}
