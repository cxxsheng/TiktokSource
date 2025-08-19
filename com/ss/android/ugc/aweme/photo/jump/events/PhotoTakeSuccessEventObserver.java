package com.ss.android.ugc.aweme.photo.jump.events;

import X.AbstractC745520T6d;
import X.C0T6V;
import X.C0T6Y;
import X.C0T6Z;
import X.C0T73;
import X.C620802Nn;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PhotoTakeSuccessEventObserver implements C0T73 {
    public final Function1<Boolean, Unit> LIZ;
    public final Lazy LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoTakeSuccessEventObserver(Function1<? super Boolean, Unit> afterPhotoTake) {
        Intrinsics.checkNotNullParameter(afterPhotoTake, "afterPhotoTake");
        this.LIZ = afterPhotoTake;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(262));
    }

    @Override // X.C0T73
    public void onEvent(AbstractC745520T6d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (CollectionsKt___CollectionsKt.contains((List) this.LIZIZ.getValue(), event.LIZ)) {
            if ((event instanceof C0T6V) || (event instanceof C0T6Z) || (event instanceof C0T6Y)) {
                C620802Nn.LIZ(new ALambdaS541S0200000_16(this, event, 41));
            }
        }
    }
}
