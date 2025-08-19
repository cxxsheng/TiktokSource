package com.ss.android.ugc.aweme.dpf.scenario;

import X.AbstractC1268480j0N;
import X.C063W;
import X.C1276780jDl;
import X.C1276790jDm;
import Y.AConsumerS114S0100000_27;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS911S0100000_27;

/* loaded from: classes21.dex */
public final class LiveScenario extends AbstractC1268480j0N implements C063W {
    public final String a = "LiveScenario";
    public Disposable b;

    @Override // X.InterfaceC1268310j06
    public final String name() {
        return this.a;
    }

    @Override // X.C063W
    public final void LIZ() {
        LJJJIL().LJ("on_live_preview_start", null);
        onEvent(this.a, 0, "onLivePreviewStart", null);
    }

    @Override // X.C063W
    public final void LIZIZ() {
        LJJJIL().LJ("on_live_preview_stop", null);
        onEvent(this.a, 0, "onLivePreviewStop", null);
    }

    @Override // X.C063W
    public final void LJII() {
        LJJJIL().LJ("on_live_widget_loaded", null);
        onEvent(this.a, 0, "onLiveWidgetLoaded", null);
    }

    @Override // X.C063W
    public final void LJJIIJZLJL() {
        LJJJIL().LJ("on_live_activity_destroy", null);
        ArrayList arrayList = new ArrayList();
        if (((Boolean) LiveBlockOtherPageNitaViewTag.LIZ.getValue()).booleanValue()) {
            C1276790jDm c1276790jDm = new C1276790jDm();
            c1276790jDm.LJ = true;
            arrayList.add(new C1276780jDl(c1276790jDm));
        }
        if (!arrayList.isEmpty()) {
            LJJJI(arrayList);
        }
        onEvent(this.a, 0, "onLiveActivityDestroy", null);
    }

    @Override // X.C063W
    public final void LJJIJ() {
        LJJJIL().LJ("on_live_activity_create", null);
        ArrayList arrayList = new ArrayList();
        if (((Boolean) LiveBlockOtherPageNitaViewTag.LIZ.getValue()).booleanValue()) {
            C1276790jDm c1276790jDm = new C1276790jDm();
            c1276790jDm.LIZ("biz_im");
            c1276790jDm.LIZ("biz_nearby");
            c1276790jDm.LIZ("biz_ad");
            c1276790jDm.LIZ("biz_tool");
            c1276790jDm.LIZ("biz_familiar");
            c1276790jDm.LIZ("biz_comment");
            arrayList.add(new C1276780jDl(c1276790jDm));
        }
        if (!arrayList.isEmpty()) {
            LJJJI(arrayList);
        }
        onEvent(this.a, 0, "onLiveActivityCreate", null);
    }

    @Override // X.C063W
    public final void LJJJ(boolean z) {
        if (z) {
            LJJJIL().LJ("on_live_slide_start", null);
            Disposable disposable = this.b;
            if (disposable != null && (true ^ disposable.isDisposed())) {
                disposable.dispose();
            }
        } else {
            if (((Number) LiveViewPagerScrollThreadTimingOpt.LIZ.getValue()).intValue() > 0) {
                this.b = Observable.just(1).delay(((Number) r1.getValue()).intValue(), TimeUnit.MILLISECONDS).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS911S0100000_27(this, 30), 33));
            } else {
                LJJJIL().LJ("on_live_slide_stop", null);
            }
        }
        onEvent(this.a, 0, "onLiveViewPagerScroll", null);
    }
}
