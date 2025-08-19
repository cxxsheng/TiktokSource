package com.ss.android.ugc.aweme.shortvideo.ratio;

import X.InterfaceC699930RQu;
import Y.AConsumerS103S0100000_16;
import android.graphics.Bitmap;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.CukaieManifest;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final /* synthetic */ class RecordRatioComponentV2$showRatioChangeAnim$6 extends FunctionReferenceImpl implements Function3<Integer, Integer, Function1<? super Bitmap, ? extends Unit>, Unit> {
    public RecordRatioComponentV2$showRatioChangeAnim$6(Object obj) {
        super(3, obj, RecordRatioComponentV2.class, "shotScreenAndBlur", "shotScreenAndBlur(IILkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Function1<? super Bitmap, ? extends Unit> function1) {
        invoke(num.intValue(), num2.intValue(), (Function1<? super Bitmap, Unit>) function1);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2, Function1<? super Bitmap, Unit> p2) {
        Intrinsics.checkNotNullParameter(p2, "p2");
        RecordRatioComponentV2 recordRatioComponentV2 = (RecordRatioComponentV2) this.receiver;
        if (recordRatioComponentV2.a1()) {
            ThreadExtensionKt.postOnUIThread(0L, new ALambdaS541S0200000_16((Function1) p2, (Function1<? super Bitmap, Unit>) recordRatioComponentV2, (RecordRatioComponentV2) 53));
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RecordRatioComponentV2 3:4, shotScreenAndBlur result pre=");
            sb.append(recordRatioComponentV2.y);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            return;
        }
        Observable<Bitmap> observableShotScreenAndBlur = recordRatioComponentV2.l0().shotScreenAndBlur(i, i2);
        if (recordRatioComponentV2.a1()) {
            observableShotScreenAndBlur = observableShotScreenAndBlur.timeout(200L, TimeUnit.MILLISECONDS);
        }
        Disposable disposableSubscribe = observableShotScreenAndBlur.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS890S0100000_6(p2, (Function1<? super RoomCreateInfo, Unit>) 711), 26), new AConsumerS103S0100000_16((Function1) new ALambdaS890S0100000_6(p2, (Function1<? super RoomCreateInfo, Unit>) 712), 26));
        if (disposableSubscribe == null) {
            return;
        }
        recordRatioComponentV2.d.add(disposableSubscribe);
    }
}
