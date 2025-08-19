package com.ss.android.ugc.pendant_base.dylite_video_task;

import X.AbstractC1133610fUq;
import X.C1126400fJD;
import X.C1126490fJM;
import X.C1132440fSx;
import X.C1132970fTo;
import X.C1132990fTq;
import X.C1133010fTs;
import X.C1134430fWA;
import X.InterfaceC1130140fPF;
import X.InterfaceC1131880fS3;
import X.InterfaceC1131920fS7;
import X.InterfaceC1132230fSc;
import X.InterfaceC1135480fXr;
import X.RunnableC1134570fWO;
import Y.AConsumerS112S0100000_25;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.ability.IGoldPendantAbility;
import com.ss.android.ugc.pendant_base.dylite_video_task.DyliteBoxVideoTaskComponent;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveAb;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DyliteBoxVideoTaskComponent extends AbstractC1133610fUq implements InterfaceC1131880fS3, InterfaceC1135480fXr {
    public static String k;
    public static boolean l;
    public Disposable c;
    public C1132990fTq[] d;
    public long e;
    public final long f;
    public long g;
    public C1132990fTq h;
    public int i;
    public final RunnableC1134570fWO j;

    @Override // X.InterfaceC1131880fS3
    public final void LJJLJLI() {
        LLLIIL();
    }

    @Override // X.InterfaceC1131880fS3
    public final C1132990fTq LLL() {
        return this.h;
    }

    @Override // X.InterfaceC1131880fS3
    public final boolean isFinished() {
        return l;
    }

    @Override // X.InterfaceC1135480fXr
    public final void onStart() {
        LLLIIL();
    }

    @Override // X.InterfaceC1131880fS3
    public final void LJJIJLIJ() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = null;
    }

    @Override // X.InterfaceC1131880fS3
    public final int LLJLIL() {
        return (int) ((this.g - this.e) / 1000);
    }

    @Override // X.InterfaceC1135480fXr
    public final void onPause() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = null;
    }

    public final void LLIFFJFJJ() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = null;
        InterfaceC1131920fS7 interfaceC1131920fS7 = (InterfaceC1131920fS7) GoldPendantService.INSTANCE.query(InterfaceC1131920fS7.class);
        if (interfaceC1131920fS7 != null) {
            interfaceC1131920fS7.LLLLIL(true);
        }
        this.d = null;
        l = false;
        this.e = 0L;
        this.g = 0L;
        this.i = 0;
    }

    @Override // X.InterfaceC1131880fS3
    public final void LLILZIL() {
        C1132440fSx c1132440fSx;
        if (this.h == null) {
            return;
        }
        LLIFFJFJJ();
        GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
        InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) goldPendantService.query(InterfaceC1132230fSc.class);
        if (interfaceC1132230fSc != null) {
            interfaceC1132230fSc.LLLLLLL(this.h, null);
        }
        IGoldPendantAbility iGoldPendantAbilityQuery = goldPendantService.query(InterfaceC1130140fPF.class);
        if ((iGoldPendantAbilityQuery instanceof C1132440fSx) && (c1132440fSx = (C1132440fSx) iGoldPendantAbilityQuery) != null) {
            c1132440fSx.c = this.h;
        }
        this.h = null;
    }

    public final void LLLFF() {
        long jIntValue;
        C1132990fTq c1132990fTq;
        C1132970fTo c1132970fToLJFF;
        C1133010fTs c1133010fTsLJI;
        C1126490fJM c1126490fJMLIZLLL;
        Integer numLIZIZ;
        C1132990fTq c1132990fTq2;
        if (PlayletIncentiveAb.LIZ()) {
            C1134430fWA.LIZ.getClass();
            if (C1134430fWA.LJIILLIIL.get()) {
                this.i = 2;
                return;
            }
        }
        InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
        if (interfaceC1132230fSc != null) {
            C1132990fTq[] c1132990fTqArr = this.d;
            if (c1132990fTqArr != null) {
                c1132990fTq2 = c1132990fTqArr[2];
            } else {
                c1132990fTq2 = null;
            }
            interfaceC1132230fSc.LLLLLLL(c1132990fTq2, null);
        }
        Runnable runnable = new Runnable() { // from class: X.0fX2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLILZIL();
            }
        };
        C1132990fTq[] c1132990fTqArr2 = this.d;
        if (c1132990fTqArr2 != null && (c1132990fTq = c1132990fTqArr2[2]) != null && (c1132970fToLJFF = c1132990fTq.LJFF()) != null && (c1133010fTsLJI = c1132970fToLJFF.LJI()) != null && (c1126490fJMLIZLLL = c1133010fTsLJI.LIZLLL()) != null && (numLIZIZ = c1126490fJMLIZLLL.LIZIZ()) != null) {
            jIntValue = numLIZIZ.intValue();
        } else {
            jIntValue = PageSessionHandleDelay.DEFAULT;
        }
        ThreadUtils.LIZJ(jIntValue, runnable);
    }

    public final void LLLIIL() {
        Long lValueOf;
        C1132990fTq c1132990fTq;
        C1132970fTo c1132970fToLJFF;
        C1133010fTs c1133010fTsLJI;
        C1126490fJM c1126490fJMLIZLLL;
        Integer numLIZIZ;
        IVideoPendant iVideoPendantLIZIZ;
        IVideoPendant iVideoPendantLIZIZ2;
        if (PlayletIncentiveAb.LIZ() && this.i == 2) {
            IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
            if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ2 = iPendantFactoryLJII.LIZIZ()) != null) {
                iVideoPendantLIZIZ2.stopPendantCount();
            }
            LLLFF();
            return;
        }
        if (this.c == null && !l) {
            IPendantFactory iPendantFactoryLJII2 = PendantFactoryImpl.LJII();
            if (iPendantFactoryLJII2 != null && (iVideoPendantLIZIZ = iPendantFactoryLJII2.LIZIZ()) != null) {
                iVideoPendantLIZIZ.stopPendantCount();
            }
            C1132990fTq[] c1132990fTqArr = this.d;
            if (c1132990fTqArr != null && (c1132990fTq = c1132990fTqArr[0]) != null && (c1132970fToLJFF = c1132990fTq.LJFF()) != null && (c1133010fTsLJI = c1132970fToLJFF.LJI()) != null && (c1126490fJMLIZLLL = c1133010fTsLJI.LIZLLL()) != null && (numLIZIZ = c1126490fJMLIZLLL.LIZIZ()) != null) {
                lValueOf = Long.valueOf(numLIZIZ.intValue());
            } else {
                lValueOf = null;
            }
            Observable<Long> observableInterval = Observable.interval(this.f, TimeUnit.MILLISECONDS);
            final DyliteBoxVideoTaskComponent$startTimer$1 dyliteBoxVideoTaskComponent$startTimer$1 = (DyliteBoxVideoTaskComponent$startTimer$1) new Function1<Long, Boolean>() { // from class: com.ss.android.ugc.pendant_base.dylite_video_task.DyliteBoxVideoTaskComponent$startTimer$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Long l2) {
                    Long it = l2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(!AppMonitor.INSTANCE.isAppBackground());
                }
            };
            this.c = observableInterval.filter(new Predicate(dyliteBoxVideoTaskComponent$startTimer$1) { // from class: X.0fWz
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(dyliteBoxVideoTaskComponent$startTimer$1, "function");
                    this.a = dyliteBoxVideoTaskComponent$startTimer$1;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(this, lValueOf, 75), 151), new AConsumerS112S0100000_25((Function1) DyliteBoxVideoTaskComponent$startTimer$3.INSTANCE, 151));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0fWO] */
    public DyliteBoxVideoTaskComponent(C1126400fJD pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
        this.f = 250L;
        this.j = new Runnable() { // from class: X.0fWO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZIZ;
                C1132990fTq c1132990fTq;
                C1132980fTp c1132980fTpLIZJ;
                C1132990fTq c1132990fTq2;
                C1132980fTp c1132980fTpLIZJ2;
                C1132950fTm c1132950fTmLJI;
                C1132990fTq[] c1132990fTqArr = this.a.d;
                String strLIZIZ2 = null;
                if (c1132990fTqArr != null && (c1132990fTq2 = c1132990fTqArr[0]) != null && (c1132980fTpLIZJ2 = c1132990fTq2.LIZJ()) != null && (c1132950fTmLJI = c1132980fTpLIZJ2.LJI()) != null) {
                    strLIZIZ = c1132950fTmLJI.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                if (Intrinsics.areEqual(strLIZIZ, "count_down")) {
                    InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
                    if (interfaceC1132230fSc != null) {
                        C1132990fTq[] c1132990fTqArr2 = this.a.d;
                        if (c1132990fTqArr2 != null && (c1132990fTq = c1132990fTqArr2[0]) != null && (c1132980fTpLIZJ = c1132990fTq.LIZJ()) != null) {
                            strLIZIZ2 = c1132980fTpLIZJ.LIZIZ();
                        }
                        interfaceC1132230fSc.LJJII(strLIZIZ2, "text", DyliteBoxVideoTaskComponent.LJJLJ(this.a.g));
                    }
                    this.a.LLLIIL();
                }
            }
        };
    }

    public static String LJJLJ(long j) {
        long j2 = j / 60000;
        long j3 = (j / 1000) - (60 * j2);
        int length = String.valueOf(j2).length();
        if (length <= 2) {
            length = 2;
        }
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("%0");
        sb2.append(length);
        sb2.append('d');
        String str = String.format(StringBuilderCache.release(sb2), Arrays.copyOf(new Object[]{Long.valueOf(j2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append(':');
        String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00ff  */
    @Override // X.InterfaceC1131880fS3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(X.C1132990fTq[] r9, java.lang.String r10) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.dylite_video_task.DyliteBoxVideoTaskComponent.LJJIJIL(X.0fTq[], java.lang.String):void");
    }
}
