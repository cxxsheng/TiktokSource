package com.bytedance.android.livesdk.revenue.message;

import X.C1628310sMk;
import X.InterfaceC1628300sMj;
import Y.AFunctionS464S0100000_32;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RevWrdsSettingItemImpl<T> implements InterfaceC1628300sMj<T> {
    public final WRDSSettingItem<T> LIZ;

    @Override // X.InterfaceC1628300sMj
    public final Observable<C1628310sMk<T>> LIZ() {
        Observable<C1628310sMk<T>> observable = (Observable<C1628310sMk<T>>) this.LIZ.LJFF.map(new AFunctionS464S0100000_32((Function1) RevWrdsSettingItemImpl$onValueWithVersion$1.INSTANCE, 46));
        Intrinsics.checkNotNullExpressionValue(observable, "map(...)");
        return observable;
    }

    public RevWrdsSettingItemImpl(WRDSSettingItem<T> original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }
}
