package com.ss.android.ugc.aweme.shortvideo.duet.switchmain;

import X.C1339120kqJ;
import X.C1G59;
import Y.AConsumerS103S0100000_16;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VESize;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final /* synthetic */ class DuetSwitchMainUIComponent$switchWithBlur$1$1 extends FunctionReferenceImpl implements Function3<Integer, Integer, Function1<? super Bitmap, ? extends Unit>, Unit> {
    public DuetSwitchMainUIComponent$switchWithBlur$1$1(Object obj) {
        super(3, obj, DuetSwitchMainUIComponent.class, "shotScreenAndBlur", "shotScreenAndBlur(IILkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Function1<? super Bitmap, ? extends Unit> function1) {
        invoke(num.intValue(), num2.intValue(), (Function1<? super Bitmap, Unit>) function1);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2, Function1<? super Bitmap, Unit> p2) {
        float f;
        Intrinsics.checkNotNullParameter(p2, "p2");
        DuetSwitchMainUIComponent duetSwitchMainUIComponent = (DuetSwitchMainUIComponent) this.receiver;
        if (Intrinsics.areEqual(duetSwitchMainUIComponent.getShortVideoContext().b.s.o, "horizontal")) {
            f = 0.8947368f;
        } else {
            f = 1.7777778f;
        }
        try {
            VESize videoRes = ((ICaptureSessionService) duetSwitchMainUIComponent.f.getValue()).getIRecorder().LIZJ().LJI().getVideoRes();
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoRes outputSize=");
            sb.append(videoRes);
            sb.append(", ratio=");
            sb.append((videoRes.height * 1.0f) / videoRes.width);
            C1G59.LJIILJJIL(c1339120kqJ, "DuetSwitchMain", StringBuilderCache.release(sb));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.due.swi8.due9", "sho6scrandblu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("shotScreenAndBlur ratio=");
        sb2.append(f);
        C1G59.LJIILJJIL(c1339120kqJ2, "DuetSwitchMain", StringBuilderCache.release(sb2));
        Disposable disposableSubscribe = ((ICaptureSessionService) duetSwitchMainUIComponent.f.getValue()).shotScreenAndBlur(360, (int) (360 * f)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS886S0100000_2(p2, (Function1<? super Bitmap, Unit>) 349), 23), new AConsumerS103S0100000_16((Function1) new ALambdaS893S0100000_9((Function1) p2, 512), 23));
        Intrinsics.checkNotNull(disposableSubscribe);
        duetSwitchMainUIComponent.o.add(disposableSubscribe);
    }
}
