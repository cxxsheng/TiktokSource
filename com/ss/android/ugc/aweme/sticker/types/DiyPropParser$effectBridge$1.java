package com.ss.android.ugc.aweme.sticker.types;

import X.C1339120kqJ;
import X.C1FE0;
import X.C1G59;
import Y.AConsumerS103S0100000_16;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1003S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DiyPropParser$effectBridge$1 implements C1FE0 {
    public AtomicInteger LIZ = new AtomicInteger(0);
    public final Function3<Integer, Integer, String, Unit> LIZIZ = new ALambdaS1003S0100000_16(this, 14);

    @Override // X.C1FE0
    public final long LIZ() {
        IRecorder iRecorder;
        IEffectController effectController;
        WeakReference<IRecorder> weakReference = DiyPropParser.LIZIZ;
        if (weakReference != null && (iRecorder = weakReference.get()) != null && (effectController = iRecorder.getEffectController()) != null) {
            return effectController.getEffectHandler();
        }
        return -1L;
    }

    @Override // X.C1FE0
    public final boolean LIZIZ(String exportPath) {
        IRecorder iRecorder;
        Intrinsics.checkNotNullParameter(exportPath, "exportPath");
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "DiyPropParser.exportEffectSticker");
        WeakReference<IRecorder> weakReference = DiyPropParser.LIZIZ;
        boolean z = false;
        if (weakReference != null && (iRecorder = weakReference.get()) != null) {
            this.LIZ = new AtomicInteger(0);
            iRecorder.getRecorderCallbackRegistry().registerExternalOnInfoCallback(this.LIZIZ);
            iRecorder.getEffectController().exportResource(exportPath);
            Disposable disposableSubscribe = Observable.timer(5L, TimeUnit.SECONDS).observeOn(Schedulers.io()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 877), 59));
            while (this.LIZ.get() == 0) {
            }
            if (!disposableSubscribe.isDisposed()) {
                disposableSubscribe.dispose();
            }
            iRecorder.getRecorderCallbackRegistry().unRegisterExternalOnInfoCallback(this.LIZIZ);
            if (this.LIZ.get() == 1) {
                z = true;
            }
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exportEffectSticker success -> ");
            sb.append(z);
            C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        }
        return z;
    }
}
