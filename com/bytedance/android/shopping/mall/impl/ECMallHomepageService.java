package com.bytedance.android.shopping.mall.impl;

import X.C0N15;
import X.C583260MnR;
import X.C583610Mo0;
import X.C583620Mo1;
import X.InterfaceC583220MnN;
import X.InterfaceC583230MnO;
import X.InterfaceC583250MnQ;
import X.InterfaceC583270MnS;
import X.InterfaceC583600Mnz;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.shopping.api.mall.IECMallHomepageService;
import com.bytedance.android.shopping.api.mall.IECNativeHomeContainer;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallHomepageService implements IECMallHomepageService {
    public static final Lazy<String> LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(346));
    public static String LJIIJ;
    public static String LJIIJJI;
    public static volatile ECMallHomepageService LJIIL;
    public IECNativeHomeContainer LIZ;
    public C0N15 LIZIZ;
    public final CopyOnWriteArraySet<InterfaceC583250MnQ> LIZJ = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<InterfaceC583230MnO> LIZLLL = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<InterfaceC583270MnS> LJ = new CopyOnWriteArraySet<>();
    public final C583260MnR LJFF = new InterfaceC583600Mnz() { // from class: X.0MnR
        @Override // X.InterfaceC583600Mnz
        public final void LIZ(BaseViewHolder cardHolder, ECHybridListItemVO itemData, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(cardHolder, "cardHolder");
            Intrinsics.checkNotNullParameter(itemData, "itemData");
            Iterator<InterfaceC583270MnS> it = this.LIZ.LJ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(cardHolder, itemData, i, i2, i3);
            }
        }
    };
    public final CopyOnWriteArraySet<InterfaceC583220MnN> LJI = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<RecyclerView.OnScrollListener> LJII = new CopyOnWriteArraySet<>();
    public final HashMap<RecyclerView.OnScrollListener, Integer> LJIIIIZZ = new HashMap<>();

    public static ECMallHomepageService LJI() {
        if (LJIIL == null) {
            synchronized (ECMallHomepageService.class) {
                if (LJIIL == null) {
                    LJIIL = new ECMallHomepageService();
                }
            }
        }
        return LJIIL;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallHomepageService
    public final String LIZIZ() {
        return LJIIJJI;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallHomepageService
    public final String getLoginThemeId() {
        return LJIIJ;
    }

    public static IECMallHomepageService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECMallHomepageService.class, false);
        if (serviceFromMap != null) {
            return (IECMallHomepageService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallHomepageService
    public final void LIZ(C583610Mo0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL.add(listener);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallHomepageService
    public final void LIZJ(C583610Mo0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL.remove(listener);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallHomepageService
    public final void LIZLLL(C583620Mo1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ.add(listener);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallHomepageService
    public final void LJ(C583620Mo1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ.remove(listener);
    }
}
