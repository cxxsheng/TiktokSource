package com.bytedance.android.livesdk.revenue.service.clearscreen;

import X.C07VH;
import X.C1638850sdk;
import X.InterfaceC1638830sdi;
import Y.AFunctionS464S0100000_32;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RevClearScreenServiceImpl implements InterfaceC1638830sdi, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1638830sdi
    public final Observable<C1638850sdk> mX() {
        Observable<C1638850sdk> map = RxBus.LIZJ().LIZIZ(ClearScreenEvent.class).map(new AFunctionS464S0100000_32((Function1) new ALambdaS916S0100000_32(this, 946), 49));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
