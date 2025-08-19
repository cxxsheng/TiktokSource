package com.ss.android.ugc.aweme.tools.infini.cover.interceptor;

import X.AbstractC732600Shj;
import X.C0S4R;
import X.C731840SgV;
import X.C734710Sl8;
import X.C734720Sl9;
import X.InterfaceC732430ShS;
import X.InterfaceC733950Sju;
import Y.AComparatorS70S0000000_17;
import android.view.View;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CoverEditGestureInterceptor extends AbstractC732600Shj implements InterfaceC732430ShS<BaseSticker> {
    public final InterfaceC733950Sju a;
    public final Lazy b;

    @Override // X.InterfaceC732430ShS
    public final void LJII() {
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIL() {
    }

    public CoverEditGestureInterceptor(InterfaceC733950Sju stickerService) {
        Intrinsics.checkNotNullParameter(stickerService, "stickerService");
        this.a = stickerService;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 548));
    }

    @Override // X.InterfaceC732430ShS
    public final /* bridge */ /* synthetic */ boolean LJIIJJI(Object obj, float f, float f2) {
        return false;
    }

    @Override // X.InterfaceC732430ShS
    public final /* bridge */ /* synthetic */ void LJIILL(BaseSticker baseSticker, float f, float f2) {
    }

    @Override // X.InterfaceC732430ShS
    public final /* bridge */ /* synthetic */ void LJIIIIZZ(BaseSticker baseSticker, float f, float f2, float f3, float f4) {
    }

    @Override // X.InterfaceC732430ShS
    public final BaseSticker LJIIJ(int i, int i2, float f, float f2, Function2 function2) {
        int i3;
        CollectionsKt___CollectionsKt.reversed(this.a.LJLLI());
        List<BaseSticker> listLJLLI = this.a.LJLLI();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJLLI) {
            if (C731840SgV.LIZ((BaseSticker) obj)) {
                arrayList.add(obj);
            }
        }
        List listReversed = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS70S0000000_17(19)));
        List<BaseSticker> listLJLLI2 = this.a.LJLLI();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listLJLLI2) {
            if (!C731840SgV.LIZ((BaseSticker) obj2)) {
                arrayList2.add(obj2);
            }
        }
        for (BaseSticker baseSticker : CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS70S0000000_17(20))), (Iterable) listReversed)) {
            if (C0S4R.LIZ()) {
                C734710Sl8 c734710Sl8LJJIIZI = this.a.LJJIIZI();
                float fLIZIZ = i - this.a.LJJIIZI().LIZIZ();
                float f3 = i2;
                C734720Sl9 c734720Sl9 = this.a.LJJIIZI().LIZIZ;
                if (c734720Sl9 != null) {
                    i3 = (int) c734720Sl9.LJII;
                } else {
                    i3 = 0;
                }
                if (c734710Sl8LJJIIZI.LJI(baseSticker, fLIZIZ, f3 - i3)) {
                    return baseSticker;
                }
            }
            if (baseSticker.LJJLL(i, i2, baseSticker.LJJJJIZL(), this.a.LJIIIZ())) {
                return baseSticker;
            }
        }
        if (CoverFusionExperiment.INSTANCE.coverEditEnable()) {
            return null;
        }
        return (BaseSticker) this.b.getValue();
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIILIIL(BaseSticker baseSticker, View touchLayer, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        return false;
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIILJJIL(BaseSticker baseSticker, View touchLayer, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z) {
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        return false;
    }
}
