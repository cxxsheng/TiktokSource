package com.bytedance.android.window.shop.repository.tab.datasource.impl;

import X.C0LU2;
import X.C0NPE;
import X.C605410Ni4;
import X.C606080Nj9;
import X.C606180NjJ;
import X.C606820NkL;
import X.C606960NkZ;
import X.C607080Nkl;
import X.C607100Nkn;
import X.C607670Nli;
import X.C608240Nmd;
import X.C608850Nnc;
import X.InterfaceC607050Nki;
import X.InterfaceC607170Nku;
import Y.AConsumerS101S0100000_14;
import Y.AFunctionS447S0100000_14;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.repository.ShopRepository;
import com.bytedance.android.window.shop.repository.dto.WindowTabDataListResponseDTODeprecated;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowDataSourceConfig;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowVODataType;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class BaseShopWindowDataSource<P extends InterfaceC607050Nki, C extends ShopWindowDataSourceConfig<P>> {
    public final C606820NkL LIZ;
    public final C LIZIZ;
    public final CompositeDisposable LIZJ;
    public final C0LU2 LIZLLL;
    public int LJ;

    public static boolean LIZLLL(WindowTabDataListResponseDTODeprecated dto) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        if (dto.getHideEmptyStatus()) {
            return true;
        }
        if (dto.getMixFullCards() == null) {
            return false;
        }
        List<C606960NkZ> mixFullCards = dto.getMixFullCards();
        if (!(mixFullCards instanceof Collection) || !mixFullCards.isEmpty()) {
            for (C606960NkZ c606960NkZ : mixFullCards) {
                Integer numLIZJ = c606960NkZ.LIZJ();
                if (numLIZJ != null && numLIZJ.intValue() == 101) {
                    return true;
                }
                Integer numLIZJ2 = c606960NkZ.LIZJ();
                if (numLIZJ2 != null && numLIZJ2.intValue() == 208) {
                    return true;
                }
            }
        }
        return false;
    }

    public final synchronized void LIZJ(InterfaceC607170Nku callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0LU2 c0lu2 = this.LIZLLL;
        if (c0lu2.LIZIZ) {
            return;
        }
        if (!c0lu2.LIZ) {
            return;
        }
        c0lu2.LIZIZ = true;
        ShopRepository shopRepository = ShopRepository.LIZ;
        InterfaceC607050Nki interfaceC607050Nki = (InterfaceC607050Nki) this.LIZIZ.LIZIZ();
        shopRepository.getClass();
        Observable<R> map = ShopRepository.LIZIZ(interfaceC607050Nki).map(new AFunctionS447S0100000_14(AFLambdaS368S0000000_14.get$arr$(235), 13));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(map).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14((BaseShopWindowDataSource) this, callback, (InterfaceC607170Nku) 90), 99), new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14(callback, (InterfaceC607170Nku) this, 91), 99));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        CompositeDisposable d = this.LIZJ;
        Intrinsics.checkNotNullParameter(d, "d");
        d.add(disposableSubscribe);
    }

    public final void LJ(List<C0NPE> list) {
        WindowV2ProductItemVO windowV2ProductItemVOLIZIZ;
        C606080Nj9 c606080Nj9;
        C607670Nli c607670Nli;
        C608850Nnc c608850Nnc;
        C606080Nj9 c606080Nj92;
        this.LJ = 0;
        for (C0NPE c0npe : list) {
            if ((c0npe instanceof C607670Nli) && (c607670Nli = (C607670Nli) c0npe) != null && (c608850Nnc = c607670Nli.j) != null && (c606080Nj92 = c608850Nnc.C) != null) {
                C605410Ni4<String> c605410Ni4 = C608240Nmd.LIZ;
                C605410Ni4<Integer> c605410Ni42 = C608240Nmd.LJJIII;
                if (c606080Nj92.LIZ(c605410Ni42) == null) {
                    int iIntValue = this.LJ + 1;
                    this.LJ = iIntValue;
                    Integer num = c0npe.c;
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    c606080Nj92.LIZIZ(c605410Ni42, Integer.valueOf(iIntValue));
                }
            } else if ((c0npe instanceof C0NPE) && c0npe != null && (windowV2ProductItemVOLIZIZ = c0npe.LIZIZ()) != null && (c606080Nj9 = windowV2ProductItemVOLIZIZ.C) != null) {
                C605410Ni4<String> c605410Ni43 = C608240Nmd.LIZ;
                C605410Ni4<Integer> c605410Ni44 = C608240Nmd.LJJIII;
                if (c606080Nj9.LIZ(c605410Ni44) == null) {
                    int iIntValue2 = this.LJ + 1;
                    this.LJ = iIntValue2;
                    Integer num2 = c0npe.c;
                    if (num2 != null) {
                        iIntValue2 = num2.intValue();
                    }
                    c606080Nj9.LIZIZ(c605410Ni44, Integer.valueOf(iIntValue2));
                }
            }
        }
    }

    public final synchronized void LIZIZ(InterfaceC607170Nku callback) {
        Observable observableLIZJ;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0LU2 c0lu2 = this.LIZLLL;
        if (c0lu2.LIZIZ) {
            return;
        }
        if (!c0lu2.LIZ) {
            return;
        }
        c0lu2.LIZIZ = true;
        InterfaceC607050Nki interfaceC607050Nki = (InterfaceC607050Nki) this.LIZIZ.LIZIZ();
        if (interfaceC607050Nki.getPageNum() == 0 && this.LIZIZ.LIZIZ != null) {
            interfaceC607050Nki.setFirstEnter(true);
            C c = this.LIZIZ;
            WindowTabDataListResponseDTODeprecated windowTabDataListResponseDTODeprecated = c.LIZIZ;
            c.LIZIZ = null;
            observableLIZJ = Observable.just(windowTabDataListResponseDTODeprecated);
            Intrinsics.checkNotNullExpressionValue(observableLIZJ, "just(...)");
        } else {
            interfaceC607050Nki.setFirstEnter(false);
            ShopRepository.LIZ.getClass();
            observableLIZJ = C607100Nkn.LIZJ(interfaceC607050Nki);
        }
        Observable map = observableLIZJ.map(new AFunctionS447S0100000_14(new ALambdaS898S0100000_14(this, 493), 13));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(map).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14((BaseShopWindowDataSource) this, callback, (InterfaceC607170Nku) 86), 99), new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14(callback, (InterfaceC607170Nku) this, 87), 99));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        CompositeDisposable d = this.LIZJ;
        Intrinsics.checkNotNullParameter(d, "d");
        d.add(disposableSubscribe);
    }

    public BaseShopWindowDataSource(C606820NkL type, C config) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = type;
        this.LIZIZ = config;
        ((InterfaceC607050Nki) config.LIZIZ()).setTabType(type.LIZ);
        this.LIZJ = new CompositeDisposable();
        this.LIZLLL = new C0LU2();
        this.LJ = 1;
    }

    public void LJFF(P reqParam, WindowTabDataListResponseDTODeprecated windowTabDataListResponseDTO) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Intrinsics.checkNotNullParameter(windowTabDataListResponseDTO, "windowTabDataListResponseDTO");
        reqParam.setPageNum(windowTabDataListResponseDTO.getCursor());
        reqParam.setCommonPassThroughParam(windowTabDataListResponseDTO.getCommonPassThrough());
        C607080Nkl extensionCardControl = windowTabDataListResponseDTO.getExtensionCardControl();
        if (extensionCardControl != null && extensionCardControl.LIZIZ()) {
            strLIZ = windowTabDataListResponseDTO.getExtensionCardControl().LIZ();
        } else {
            strLIZ = null;
        }
        reqParam.setExtensionCardParam(strLIZ);
    }

    public void LIZ(WindowTabDataListResponseDTODeprecated dto, List<C0NPE> voList, InterfaceC607170Nku callback) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        Intrinsics.checkNotNullParameter(voList, "voList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!voList.isEmpty()) {
            callback.LLIILZL(new C606180NjJ(voList, this.LIZ, (ECHybridListVO) null, 12), ShopWindowVODataType.NORMAL);
        }
        if (!dto.getHasMore()) {
            callback.LJJIIZ(this);
        }
    }
}
