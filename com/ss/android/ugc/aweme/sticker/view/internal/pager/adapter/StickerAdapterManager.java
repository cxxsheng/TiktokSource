package com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter;

import X.C1825610xUy;
import X.InterfaceC1825620xUz;
import android.util.SparseArray;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class StickerAdapterManager<T, VH extends BaseStickerViewHolder<T>> implements InterfaceC1825620xUz<T, VH> {
    public int LIZ;
    public final SparseArray<Function1<ViewGroup, VH>> LIZIZ = new SparseArray<>();
    public final List<C1825610xUy<VH>> LIZJ;

    public StickerAdapterManager() {
        this.LIZ = 11513600;
        AFLambdaS394S0000000_36 aFLambdaS394S0000000_36 = AFLambdaS394S0000000_36.get$arr$(149);
        AFLambdaS353S0000000_1 aFLambdaS353S0000000_1 = AFLambdaS353S0000000_1.get$arr$(428);
        int i = this.LIZ;
        this.LIZ = i + 1;
        this.LIZJ = CollectionsKt__CollectionsKt.mutableListOf(new C1825610xUy(i, aFLambdaS394S0000000_36, aFLambdaS353S0000000_1));
    }

    @Override // X.InterfaceC1825620xUz
    public final void LIZ(Function1<? super Integer, Boolean> matcher, Function1<? super ViewGroup, ? extends VH> factory) {
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        Intrinsics.checkNotNullParameter(factory, "factory");
        int size = this.LIZJ.size();
        int i = this.LIZ;
        this.LIZ = i + 1;
        this.LIZJ.add(size - 1, new C1825610xUy<>(i, factory, matcher));
    }
}
