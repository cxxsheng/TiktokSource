package com.ss.android.ugc.aweme.listen.v2.components.base;

import X.AbstractC20193713t6;
import X.AnonymousClass0123;
import X.C03LT;
import X.C1400420mRB;
import X.C1400440mRD;
import X.C20140313kU;
import X.C20193613t5;
import X.C20198313tq;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOpt;
import com.ss.android.ugc.aweme.continueplay.JingxuanAllScenePlayExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeABKt;
import com.ss.android.ugc.aweme.listen.guide.component.FirstListenAwemeGuideComponent;
import com.ss.android.ugc.aweme.listen.guide.component.profile_guide.ProfileGuideComponent;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.components.ListenPreloadVideoComponent;
import com.ss.android.ugc.aweme.listen.v2.components.VideoPlayReportComponent;
import com.ss.android.ugc.aweme.listen.v2.experiment.LAPlayTimeExperiment;
import com.ss.android.ugc.aweme.listen.v2.experiment.LARadioModeExperiment;
import com.ss.android.ugc.aweme.listen.v2.experiment.ListenStrategyPreloadVideoExperiments;
import com.ss.android.ugc.aweme.listen.v2.experiment.ListenUseDPlayerExperiments;
import com.ss.android.ugc.aweme.listen.v2.experiment.ManualRadioModeExperiment;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemePlayerMonitor;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeFragment;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS46S0010000_40;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS53S0001000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ListenComponentRoot extends C20193613t5 {
    public final List<C20193613t5> b;

    @Override // X.C20193613t5
    public final void LIZLLL() {
        LJI(AFLambdaS398S0000000_40.get$arr$(74));
    }

    @Override // X.C20193613t5
    public final void onDestroy() {
        LJI(AFLambdaS398S0000000_40.get$arr$(73));
    }

    @Override // X.C20193613t5
    public final void onPause() {
        LJI(AFLambdaS398S0000000_40.get$arr$(75));
    }

    @Override // X.C20193613t5
    public final void onResume() {
        LJI(AFLambdaS398S0000000_40.get$arr$(76));
    }

    @Override // X.C20193613t5
    public final void onStart() {
        LJI(AFLambdaS398S0000000_40.get$arr$(77));
    }

    @Override // X.C20193613t5
    public final void onStop() {
        LJI(AFLambdaS398S0000000_40.get$arr$(78));
    }

    @Override // X.C20193613t5
    public final void LIZJ(Bundle bundle) {
        LJI(new ALambdaS924S0100000_40(bundle, 162));
    }

    @Override // X.C20193613t5
    public final void LJ(boolean z) {
        LJI(new ALambdaS46S0010000_40(z, 3));
    }

    @Override // X.C20193613t5, androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i) {
        LJI(new ALambdaS53S0001000_40(i, 2));
    }

    @Override // X.C20193613t5, androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        LJI(new ALambdaS53S0001000_40(i, 3));
    }

    public final void LJI(Function1<? super C20193613t5, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            block.invoke(it.next());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenComponentRoot(final C20140313kU feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        ArrayList arrayList = new ArrayList();
        EntranceParam entranceParam = feedContext.LIZ().a;
        if (!AnonymousClass0123.LIZ("collect_guide")) {
            arrayList.add(new ProfileGuideComponent(feedContext));
        }
        arrayList.add(new FirstListenAwemeGuideComponent(feedContext));
        if (ListenAwemeABKt.LIZ() && StringUtilsKt.isNonNullOrEmpty(entranceParam.j) && entranceParam.k) {
            arrayList.add(new C20198313tq(feedContext));
        }
        if (ListenAwemeABKt.LIZ()) {
            String str = entranceParam.f10979m;
            if (StringUtilsKt.isNonNullOrEmpty(str) && !Intrinsics.areEqual(str, "favorite")) {
                arrayList.add(new VideoPlayReportComponent(feedContext));
            }
        }
        if (JingxuanAllScenePlayExp.LIZ() || ContinuePlayConditionOpt.LIZ()) {
            arrayList.add(new C20193613t5(feedContext) { // from class: X.13jQ
                @Override // X.C20193613t5
                public final void onDestroy() {
                    C1693360u3f.LIZ("listen_aweme");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(feedContext);
                    Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                }

                @Override // X.C20193613t5
                public final void LJFF(View view, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    C1693360u3f.LIZ("listen_aweme");
                }
            });
        }
        arrayList.add(new C20193613t5(feedContext) { // from class: X.13kT
            @Override // X.C20193613t5
            public final void onPause() {
                String aid;
                Aweme aweme;
                String str2 = C1693360u3f.LIZ;
                C20140813kZ c20140813kZYk1 = this.a.LIZ().Yk1();
                if (c20140813kZYk1 != null && (aweme = c20140813kZYk1.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                C1693360u3f.LJIIIIZZ("listen_aweme", aid);
            }

            @Override // X.C20193613t5
            public final void onResume() {
                String aid;
                Aweme aweme;
                String str2 = C1693360u3f.LIZ;
                C20140813kZ c20140813kZYk1 = this.a.LIZ().Yk1();
                if (c20140813kZYk1 != null && (aweme = c20140813kZYk1.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (!C1693360u3f.LJII("listen_aweme", aid)) {
                    C1693360u3f.LJIIIZ("listen_aweme");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(feedContext);
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            }

            @Override // X.C20193613t5
            public final void LJ(boolean z) {
                if (z) {
                    return;
                }
                Boolean value = this.a.LIZ().p.getValue();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(value, bool)) {
                    return;
                }
                ListenAwemeFragment fragment = this.a.getFragment();
                if ((fragment instanceof ListenAwemeFragment) && fragment != null) {
                    fragment.wV().c = false;
                    fragment.xV().LJIIL();
                    C783850UiC c783850UiC = ListenAwemePlayerMonitor.LIZ;
                    ListenAwemePlayerMonitor.LIZ(fragment.xV());
                    this.a.LIZ().p.setValue(bool);
                }
            }
        });
        if (LARadioModeExperiment.LIZ() || ManualRadioModeExperiment.LIZ().LIZJ()) {
            arrayList.add(new C1400420mRB(feedContext));
        }
        if (((Boolean) LAPlayTimeExperiment.LIZ.getValue()).booleanValue()) {
            arrayList.add(new C1400440mRD(feedContext));
        }
        if (((Boolean) ListenStrategyPreloadVideoExperiments.LIZ.getValue()).booleanValue() && ((Boolean) ListenUseDPlayerExperiments.LIZ.getValue()).booleanValue()) {
            arrayList.add(new ListenPreloadVideoComponent(feedContext));
        }
        this.b = arrayList;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C20193613t5 c20193613t5 = (C20193613t5) it.next();
            if (c20193613t5 instanceof AbstractC20193713t6) {
                c20193613t5.getClass();
                new C03LT(new ALambdaS513S0200000_40(this, c20193613t5, 32));
                throw null;
            }
        }
    }

    @Override // X.C20193613t5
    public final void LJFF(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJI(new ALambdaS513S0200000_40(view, bundle, 33));
    }

    @Override // X.C20193613t5, androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(final int i, final float f, final int i2) {
        LJI(new Function1<C20193613t5, Unit>() { // from class: com.ss.android.ugc.aweme.listen.v2.components.base.ListenComponentRoot.onPageScrolled.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C20193613t5 c20193613t5) {
                C20193613t5 forEach = c20193613t5;
                Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
                forEach.onPageScrolled(i, f, i2);
                return Unit.INSTANCE;
            }
        });
    }
}
