package com.ss.android.ugc.aweme.dpf.session;

import X.AbstractC1267670iz4;
import X.AbstractC1268240izz;
import X.AnonymousClass1373;
import X.C1261340ior;
import X.C1261570ipE;
import X.C1261580ipF;
import X.C1267690iz6;
import X.C1282220jMX;
import X.C137I;
import X.C987680bhT;
import X.InterfaceC1261290iom;
import X.InterfaceC1279060jHR;
import Y.AConsumerS114S0100000_27;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class ExpMapSession extends AbstractC1268240izz {
    public final ArrayList<String> b = new ArrayList<>();
    public final PublishSubject<Integer> c;

    public ExpMapSession() {
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.c = publishSubjectCreate;
    }

    @Override // X.AbstractC1268240izz
    public final void LIZIZ() {
        if (C1261570ipE.LIZIZ()) {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(C1282220jMX.LJIILJJIL), Long.valueOf(C1282220jMX.LJIILL), Long.valueOf(C1282220jMX.LJJIFFI), Long.valueOf(C1282220jMX.LJJII)});
            InterfaceC1261290iom interfaceC1261290iom = new InterfaceC1261290iom() { // from class: X.0iz7
                @Override // X.InterfaceC1261290iom
                public final void onEventTriggered(C1261580ipF it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    long j = it.LIZ;
                    if (j == C1282220jMX.LJIILJJIL) {
                        if (it.LIZIZ() instanceof C1267690iz6) {
                            Object objLIZIZ = it.LIZIZ();
                            Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type com.bytedance.jarvis.experiencemap.monitor.bean.FragmentItem");
                            this.LIZ.b.add(((AbstractC1267670iz4) objLIZIZ).LIZJ);
                            this.LIZ.c.onNext(1);
                            return;
                        }
                        return;
                    }
                    if (j != C1282220jMX.LJIILL || !(it.LIZIZ() instanceof C1267690iz6)) {
                        return;
                    }
                    Object objLIZIZ2 = it.LIZIZ();
                    Intrinsics.checkNotNull(objLIZIZ2, "null cannot be cast to non-null type com.bytedance.jarvis.experiencemap.monitor.bean.FragmentItem");
                    this.LIZ.b.remove(((AbstractC1267670iz4) objLIZIZ2).LIZJ);
                    this.LIZ.c.onNext(1);
                }
            };
            C1261340ior c1261340ior = C1261340ior.LJIIJ;
            c1261340ior.getClass();
            if (listListOf != null) {
                Iterator it = listListOf.iterator();
                while (it.hasNext()) {
                    c1261340ior.LJ(((Long) it.next()).longValue(), interfaceC1261290iom);
                }
            }
            C1261580ipF c1261580ipFLIZ = C1261570ipE.LIZ(C1282220jMX.LJIILJJIL);
            if (c1261580ipFLIZ != null && (c1261580ipFLIZ.LIZIZ() instanceof C1267690iz6)) {
                Object objLIZIZ = c1261580ipFLIZ.LIZIZ();
                Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type com.bytedance.jarvis.experiencemap.monitor.bean.FragmentItem");
                this.b.add(((AbstractC1267670iz4) objLIZIZ).LIZJ);
                this.c.onNext(1);
            }
            this.a.add(this.c.sample(1500L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS911S0100000_27(this, 33), 36)));
            AnonymousClass1373.LIZJ(new C137I() { // from class: X.0iz8
                @Override // X.C137I
                public final void LIZIZ(C987680bhT profile) {
                    Intrinsics.checkNotNullParameter(profile, "profile");
                    this.a.LIZ().LJFF(Float.valueOf(profile.LIZ.LIZ()), "pythia_main_stable");
                }
            });
            InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
            if (interfaceC1279060jHRLIZ != null) {
                LIZ().LJFF(Float.valueOf(((C987680bhT) interfaceC1279060jHRLIZ).LIZ.LIZ()), "pythia_main_stable");
            }
            Lazy lazy = ExpMapThreadMetricsAB.LIZ;
            if (((String) lazy.getValue()).length() > 0) {
                this.a.add(LIZ().LJI(StringsKt__StringsKt.split$default((CharSequence) lazy.getValue(), new String[]{"#"}, false, 0, 6, (Object) null)).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(55), 36), new AConsumerS114S0100000_27((Function1) AFLambdaS383S0000000_25.get$arr$(296), 36)));
            }
        }
    }
}
