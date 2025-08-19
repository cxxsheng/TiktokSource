package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render;

import X.AbstractC2301711EwQ;
import X.AbstractC2324341Frp;
import X.AbstractC2326051Fua;
import X.C14QC;
import X.C14S8;
import X.C2324321Frn;
import X.C2324411Frw;
import X.C2324921Fsl;
import X.C2325451Ftc;
import X.C2325891FuK;
import X.C500380Jd3;
import X.InterfaceC1101290eei;
import X.InterfaceC2325641Ftv;
import X.InterfaceC2326041FuZ;
import android.content.Context;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS124S0400000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MessageMoreCardRenderAITask extends AbstractC2326051Fua {
    public final ShoppingGuideViewModel LIZ;
    public final InterfaceC2325641Ftv LIZIZ;
    public final Context LIZJ;
    public final C14QC LIZLLL;
    public final C2324921Fsl LJ;

    @Override // X.AbstractC2326051Fua
    public final void LIZ() {
    }

    @Override // X.AbstractC2326051Fua
    public final void LIZIZ(InterfaceC1101290eei lastUIData, Function0<Long> snowFlakeId, InterfaceC2326041FuZ historyDataSaver) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(lastUIData, "lastUIData");
        Intrinsics.checkNotNullParameter(snowFlakeId, "snowFlakeId");
        Intrinsics.checkNotNullParameter(historyDataSaver, "historyDataSaver");
        C14QC c14qc = this.LIZLLL;
        String str = c14qc.LIZ;
        List<C2324321Frn> list = c14qc.LIZIZ;
        ArrayList arrayList2 = null;
        if (list != null) {
            arrayList = new ArrayList();
            for (C2324321Frn c2324321Frn : list) {
                Lazy lazy = DataUtil.LIZ;
                AbstractC2301711EwQ abstractC2301711EwQLIZLLL = DataUtil.LIZLLL(this.LIZ, c2324321Frn.LIZ, c2324321Frn.LIZIZ, c2324321Frn.LIZJ, this.LJ, this.LIZJ, snowFlakeId.invoke().longValue(), c2324321Frn.LIZLLL);
                if (abstractC2301711EwQLIZLLL != null) {
                    arrayList.add(abstractC2301711EwQLIZLLL);
                }
            }
        } else {
            arrayList = null;
        }
        if (str != null && arrayList != null && !arrayList.isEmpty()) {
            List<C2324321Frn> list2 = this.LIZLLL.LIZIZ;
            String strLIZ = C500380Jd3.LIZ();
            if (list2 != null) {
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(C2325891FuK.LIZ((C2324321Frn) it.next()));
                }
            }
            C14S8 c14s8 = new C14S8(strLIZ, str, arrayList2);
            String str2 = this.LJ.LIZ.LIZIZ;
            if (str2 == null) {
                str2 = "";
            }
            C2324411Frw c2324411Frw = new C2324411Frw(str, str2, c14s8, arrayList, snowFlakeId.invoke().longValue(), this.LIZLLL.LIZJ);
            c2324411Frw.LJFF = this.LJ;
            if (lastUIData instanceof AbstractC2324341Frp) {
                AbstractC2324341Frp abstractC2324341Frp = (AbstractC2324341Frp) lastUIData;
                abstractC2324341Frp.LIZJ = false;
                abstractC2324341Frp.LJ = 0;
                this.LIZIZ.LIZIZ(lastUIData, lastUIData);
                c2324411Frw.LIZIZ = false;
            }
            C2325451Ftc c2325451Ftc = C2325451Ftc.LIZJ;
            C14QC c14qc2 = this.LIZLLL;
            c2325451Ftc.getClass();
            C2325451Ftc.LJIJJ(c2324411Frw, c14qc2);
            this.LIZIZ.LJJII(c2324411Frw, lastUIData);
            this.LIZIZ.LJIJJLI();
            historyDataSaver.LJIL(new ALambdaS124S0400000_50(c14s8, (C14S8) arrayList, (List<? extends AbstractC2301711EwQ>) c2324411Frw, (C2324411Frw) this, (MessageMoreCardRenderAITask) 4));
            this.LIZIZ.LJJIII(c2324411Frw, this, historyDataSaver);
            return;
        }
        this.LIZIZ.LJJIII(lastUIData, this, historyDataSaver);
    }

    public MessageMoreCardRenderAITask(ShoppingGuideViewModel shoppingGuideViewModel, InterfaceC2325641Ftv depend, Context context, C14QC data, C2324921Fsl eventData) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = depend;
        this.LIZJ = context;
        this.LIZLLL = data;
        this.LJ = eventData;
    }
}
