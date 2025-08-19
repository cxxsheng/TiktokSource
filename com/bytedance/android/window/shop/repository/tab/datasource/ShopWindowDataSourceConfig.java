package com.bytedance.android.window.shop.repository.tab.datasource;

import X.InterfaceC607660Nlh;
import com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO;
import com.bytedance.android.window.shop.repository.dto.WindowTabDataListResponseDTODeprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public abstract class ShopWindowDataSourceConfig<T extends InterfaceC607660Nlh> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 823));
    public WindowTabDataListResponseDTODeprecated LIZIZ;
    public WindowHybridTabDataListResponseDTO LIZJ;

    public abstract T LIZ();

    public final T LIZIZ() {
        return (T) this.LIZ.getValue();
    }
}
