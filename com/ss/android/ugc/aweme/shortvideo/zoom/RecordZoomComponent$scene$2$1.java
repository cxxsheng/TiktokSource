package com.ss.android.ugc.aweme.shortvideo.zoom;

import X.C0T61;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS20S0100001_16;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public /* synthetic */ class RecordZoomComponent$scene$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public RecordZoomComponent$scene$2$1(Object obj) {
        super(0, obj, RecordZoomComponent.class, "onClickZoom", "onClickZoom()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Object next;
        float fFloatValue;
        RecordZoomComponent recordZoomComponent = (RecordZoomComponent) this.receiver;
        Float value = recordZoomComponent.n.getValue();
        Iterator<T> it = recordZoomComponent.q.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Number) next).floatValue() > value.floatValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Float f = (Float) next;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = ((Number) CollectionsKt___CollectionsKt.first((List) recordZoomComponent.q)).floatValue();
        }
        recordZoomComponent.F0(fFloatValue);
        Object objLJII = recordZoomComponent.b.LJII(null, ShortVideoContext.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        CreativeMonitorExperiment.LJFF("click_adjust_focal_length", C0T61.LIZIZ((ShortVideoContext) objLJII), new ALambdaS20S0100001_16(recordZoomComponent, fFloatValue, 3));
    }
}
