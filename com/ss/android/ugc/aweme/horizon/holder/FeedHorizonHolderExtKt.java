package com.ss.android.ugc.aweme.horizon.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.adapter.IHorizonProvider;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.vm.HorizonVHOwner;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedHorizonHolderExtKt {
    public static final IHorizonProvider<HorizonPagerAdapter.Holder> convert(final FeedHorizonPresenterHolderExt feedHorizonPresenterHolderExt) {
        Intrinsics.checkNotNullParameter(feedHorizonPresenterHolderExt, "<this>");
        return new IHorizonProvider<HorizonPagerAdapter.Holder>() { // from class: X.0tHW
            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LIZ(HorizonPagerAdapter.Holder holder) {
                C1663500tHV.LJFF(holder);
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIIIIZZ(HorizonPagerAdapter.Holder holder) {
                C1663500tHV.LJI(holder);
            }

            @Override // X.InterfaceC1664070tIQ
            public final InterfaceC1660870tDG LIZIZ(C1662890tGW vhContext) {
                Intrinsics.checkNotNullParameter(vhContext, "vhContext");
                return null;
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final String LJIILIIL(HorizonPagerAdapter.Holder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                return feedHorizonPresenterHolderExt.getHolderTag((C1663630tHi) holder);
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIIJ(HorizonPagerAdapter.Holder holder, boolean z) {
                C1663500tHV.LJ(holder, z);
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIIJJI(HorizonPagerAdapter.Holder holder, int i) {
                C1663500tHV.LIZIZ(holder, i);
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIILL(HorizonPagerAdapter.Holder holder, int i) {
                C1663500tHV.LIZLLL(holder, i);
            }

            @Override // X.InterfaceC1664060tIP
            public final AbstractC1663820tI1 LIZLLL(HorizonStruct item, HorizonParams params) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(params, "params");
                return feedHorizonPresenterHolderExt.onCreatePreloader((CommonHorizonStruct) item, (CommonHorizonParams) params);
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final HorizonPagerAdapter.Holder LJIIL(ViewGroup parent, HorizonParams params) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(params, "params");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), feedHorizonPresenterHolderExt.layoutId(), parent, false);
                InterfaceC1660220tCD interfaceC1660220tCDLIZLLL = params.LIZLLL();
                HorizonVHOwner horizonVHOwner = new HorizonVHOwner(interfaceC1660220tCDLIZLLL);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                C1662890tGW c1662890tGW = new C1662890tGW(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC1660220tCDLIZLLL, params, horizonVHOwner);
                C1663630tHi c1663630tHi = new C1663630tHi(c1662890tGW);
                feedHorizonPresenterHolderExt.onViewCreated(c1663630tHi, c1662890tGW, (CommonHorizonParams) params);
                return c1663630tHi;
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIIIZ(HorizonPagerAdapter.Holder holder, HorizonStruct horizonStruct, HorizonParams horizonParams) {
                C1663500tHV.LIZ(holder, horizonStruct, horizonParams);
            }

            @Override // X.InterfaceC1664060tIP
            public final boolean LIZJ(HorizonStruct item, int i, HorizonParams params) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(params, "params");
                return feedHorizonPresenterHolderExt.isMeetCondition((CommonHorizonStruct) item, i, (CommonHorizonParams) params);
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIILJJIL(HorizonPagerAdapter.Holder holder, int i, float f, int i2) {
                C1663500tHV.LIZJ(holder, i, f, i2);
            }
        };
    }

    public static final IHorizonProvider<HorizonPagerAdapter.Holder> convert(final FeedHorizonHolderExt feedHorizonHolderExt) {
        Intrinsics.checkNotNullParameter(feedHorizonHolderExt, "<this>");
        return new IHorizonProvider<HorizonPagerAdapter.Holder>() { // from class: X.0tHX
            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LIZ(HorizonPagerAdapter.Holder holder) {
                C1663500tHV.LJFF(holder);
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIIIIZZ(HorizonPagerAdapter.Holder holder) {
                C1663500tHV.LJI(holder);
            }

            @Override // X.InterfaceC1664070tIQ
            public final InterfaceC1660870tDG LIZIZ(C1662890tGW vhContext) {
                Intrinsics.checkNotNullParameter(vhContext, "vhContext");
                return null;
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final String LJIILIIL(HorizonPagerAdapter.Holder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                feedHorizonHolderExt.LIZ((AbstractC1663530tHY) holder);
                return null;
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIIJ(HorizonPagerAdapter.Holder holder, boolean z) {
                C1663500tHV.LJ(holder, z);
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIIJJI(HorizonPagerAdapter.Holder holder, int i) {
                C1663500tHV.LIZIZ(holder, i);
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIILL(HorizonPagerAdapter.Holder holder, int i) {
                C1663500tHV.LIZLLL(holder, i);
            }

            @Override // X.InterfaceC1664060tIP
            public final AbstractC1663820tI1 LIZLLL(HorizonStruct item, HorizonParams params) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(params, "params");
                return feedHorizonHolderExt.onCreatePreloader((CommonHorizonStruct) item, (CommonHorizonParams) params);
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final HorizonPagerAdapter.Holder LJIIL(ViewGroup parent, HorizonParams params) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(params, "params");
                return feedHorizonHolderExt.LIZIZ(parent, (CommonHorizonParams) params);
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIIIZ(HorizonPagerAdapter.Holder holder, HorizonStruct horizonStruct, HorizonParams horizonParams) {
                C1663500tHV.LIZ(holder, horizonStruct, horizonParams);
            }

            @Override // X.InterfaceC1664060tIP
            public final boolean LIZJ(HorizonStruct item, int i, HorizonParams params) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(params, "params");
                return feedHorizonHolderExt.isMeetCondition((CommonHorizonStruct) item, i, (CommonHorizonParams) params);
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIILJJIL(HorizonPagerAdapter.Holder holder, int i, float f, int i2) {
                C1663500tHV.LIZJ(holder, i, f, i2);
            }
        };
    }
}
