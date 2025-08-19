package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate;

import X.AbstractC2301711EwQ;
import X.AbstractC2324341Frp;
import X.C2324411Frw;
import X.C2324421Frx;
import X.C2324911Fsk;
import X.C2324921Fsl;
import X.InterfaceC1101290eei;
import X.InterfaceC2232608i9;
import X.InterfaceC2325041Fsx;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleClickEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS272S0300000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes47.dex */
public final class MoreRecommendCardDelegate implements InterfaceC2232608i9 {
    public final ShoppingGuideViewModel LIZ;
    public final C2324421Frx LIZIZ;
    public final InterfaceC2325041Fsx LIZJ;

    @Override // X.InterfaceC2232608i9
    public final void LIZ(View view, C2324411Frw data) {
        int iIntValue;
        AbstractC2324341Frp abstractC2324341Frp;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(data, "data");
        view.getContext();
        EcomModuleClickEvent ecomModuleClickEvent = new EcomModuleClickEvent();
        C2324921Fsl c2324921Fsl = data.LJFF;
        C2324911Fsk c2324911Fsk = null;
        if (c2324921Fsl != null) {
            c2324911Fsk = c2324921Fsl.LIZ;
        }
        ecomModuleClickEvent.LJIIL = c2324911Fsk;
        ecomModuleClickEvent.LJFF = "more_recommend";
        ecomModuleClickEvent.LJ = "button";
        ecomModuleClickEvent.LIZJ(this.LIZ, BtmSDK.INSTANCE.getPageId(PageFinder.via(view)), "c75238.d85155");
        Ref.IntRef intRef = new Ref.IntRef();
        int size = data.LJIIIZ.size();
        Integer num = data.LJIIJJI;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(size, RangesKt___RangesKt.coerceAtLeast(iIntValue, 0));
        intRef.element = iCoerceAtMost;
        if (iCoerceAtMost <= 0) {
            intRef.element = data.LJIIIZ.size();
        }
        List<AbstractC2324341Frp> listSlice = CollectionsKt___CollectionsKt.slice((List) data.LJIIIZ, RangesKt___RangesKt.until(0, intRef.element));
        List<AbstractC2301711EwQ> list = data.LJIIIZ;
        if (TypeIntrinsics.isMutableList(list) && list != null) {
            list.removeAll(listSlice);
        }
        boolean zIsEmpty = data.LJIIIZ.isEmpty();
        for (AbstractC2324341Frp abstractC2324341Frp2 : listSlice) {
            abstractC2324341Frp2.LIZIZ = false;
            abstractC2324341Frp2.LIZJ = false;
            abstractC2324341Frp2.LIZLLL = 0;
            abstractC2324341Frp2.LJ = 0;
        }
        AbstractC2324341Frp abstractC2324341Frp3 = (AbstractC2324341Frp) CollectionsKt___CollectionsKt.firstOrNull(listSlice);
        if (abstractC2324341Frp3 != null) {
            abstractC2324341Frp3.LIZIZ = data.LIZIZ;
        }
        if (zIsEmpty && (abstractC2324341Frp = (AbstractC2324341Frp) CollectionsKt___CollectionsKt.lastOrNull(listSlice)) != null) {
            abstractC2324341Frp.LIZJ = data.LIZJ;
        }
        C2324421Frx c2324421Frx = this.LIZIZ;
        ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(data, 117);
        c2324421Frx.getClass();
        int size2 = ((ArrayList) c2324421Frx.LJII).size();
        for (int i = 0; i < size2; i++) {
            if (((Boolean) aLambdaS934S0100000_50.invoke(((ArrayList) c2324421Frx.LJII).get(i))).booleanValue()) {
                InterfaceC1101290eei interfaceC1101290eei = (InterfaceC1101290eei) CollectionsKt___CollectionsKt.getOrNull(c2324421Frx.LJII, i - 1);
                if (interfaceC1101290eei != null) {
                    C2324421Frx c2324421Frx2 = this.LIZIZ;
                    AbstractC2301711EwQ[] abstractC2301711EwQArr = (AbstractC2301711EwQ[]) listSlice.toArray(new AbstractC2301711EwQ[0]);
                    c2324421Frx2.LJIILIIL((InterfaceC1101290eei[]) Arrays.copyOf(abstractC2301711EwQArr, abstractC2301711EwQArr.length), interfaceC1101290eei);
                    if (zIsEmpty) {
                        this.LIZIZ.LJIIJ(data);
                    }
                    this.LIZJ.LIZLLL(data.LJIIJ, new ALambdaS272S0300000_50(intRef, this, data, 5));
                    return;
                }
                return;
            }
        }
    }

    public MoreRecommendCardDelegate(ShoppingGuideViewModel shoppingGuideViewModel, C2324421Frx listController, HistoryMsgAIMiddleware historyMiddleware) {
        Intrinsics.checkNotNullParameter(listController, "listController");
        Intrinsics.checkNotNullParameter(historyMiddleware, "historyMiddleware");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = listController;
        this.LIZJ = historyMiddleware;
    }
}
