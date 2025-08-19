package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render;

import X.AbstractC2301711EwQ;
import X.AbstractC2325061Fsz;
import X.AbstractC2326051Fua;
import X.C14QC;
import X.C14S8;
import X.C2324321Frn;
import X.C2324411Frw;
import X.C2324921Fsl;
import X.C2325891FuK;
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
import kotlin.jvm.internal.ALambdaS272S0300000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MessageMoreCardReplaceRenderAITask extends AbstractC2326051Fua {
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
        ArrayList arrayList2;
        Object next;
        Long lValueOf;
        long jLongValue;
        Intrinsics.checkNotNullParameter(lastUIData, "lastUIData");
        Intrinsics.checkNotNullParameter(snowFlakeId, "snowFlakeId");
        Intrinsics.checkNotNullParameter(historyDataSaver, "historyDataSaver");
        InterfaceC1101290eei interfaceC1101290eeiLJIIL = this.LIZIZ.LJIIL(new ALambdaS934S0100000_50(this, 126));
        if (interfaceC1101290eeiLJIIL != null && (interfaceC1101290eeiLJIIL instanceof C2324411Frw)) {
            C14QC c14qc = this.LIZLLL;
            String str = c14qc.LIZ;
            List<C2324321Frn> list = c14qc.LIZIZ;
            if (list != null) {
                arrayList = new ArrayList();
                for (C2324321Frn c2324321Frn : list) {
                    Iterator<T> it = ((C2324411Frw) interfaceC1101290eeiLJIIL).LJIIIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((AbstractC2301711EwQ) next).LJI, c2324321Frn.LIZLLL)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    AbstractC2325061Fsz abstractC2325061Fsz = (AbstractC2325061Fsz) next;
                    if (abstractC2325061Fsz != null) {
                        lValueOf = Long.valueOf(abstractC2325061Fsz.LIZ());
                    } else {
                        lValueOf = null;
                    }
                    Lazy lazy = DataUtil.LIZ;
                    ShoppingGuideViewModel shoppingGuideViewModel = this.LIZ;
                    String str2 = c2324321Frn.LIZ;
                    int i = c2324321Frn.LIZIZ;
                    String str3 = c2324321Frn.LIZJ;
                    C2324921Fsl c2324921Fsl = this.LJ;
                    Context context = this.LIZJ;
                    if (lValueOf != null) {
                        jLongValue = lValueOf.longValue();
                    } else {
                        jLongValue = snowFlakeId.invoke().longValue();
                    }
                    AbstractC2301711EwQ abstractC2301711EwQLIZLLL = DataUtil.LIZLLL(shoppingGuideViewModel, str2, i, str3, c2324921Fsl, context, jLongValue, c2324321Frn.LIZLLL);
                    if (abstractC2301711EwQLIZLLL != null) {
                        arrayList.add(abstractC2301711EwQLIZLLL);
                    }
                }
            } else {
                arrayList = null;
            }
            if (str != null && arrayList != null && !arrayList.isEmpty()) {
                List<C2324321Frn> list2 = this.LIZLLL.LIZIZ;
                C2324411Frw c2324411Frw = (C2324411Frw) interfaceC1101290eeiLJIIL;
                String strLIZIZ = c2324411Frw.LJIIIIZZ.LIZIZ();
                if (list2 != null) {
                    arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(C2325891FuK.LIZ((C2324321Frn) it2.next()));
                    }
                } else {
                    arrayList2 = null;
                }
                C14S8 c14s8 = new C14S8(strLIZIZ, str, arrayList2);
                C2324411Frw c2324411Frw2 = new C2324411Frw(str, c2324411Frw.LJII, c14s8, arrayList, c2324411Frw.LJIIJ, null);
                c2324411Frw2.LIZIZ = c2324411Frw.LIZIZ;
                c2324411Frw2.LIZJ = c2324411Frw.LIZJ;
                c2324411Frw2.LIZLLL = c2324411Frw.LIZLLL;
                c2324411Frw2.LJ = c2324411Frw.LJ;
                this.LIZIZ.LJIIJ(interfaceC1101290eeiLJIIL, c2324411Frw2);
                historyDataSaver.LJIL(new ALambdaS272S0300000_50(c14s8, (C14S8) arrayList, (List<? extends AbstractC2301711EwQ>) interfaceC1101290eeiLJIIL, (InterfaceC1101290eei) 6));
                this.LIZIZ.LJJIII(lastUIData, this, historyDataSaver);
                return;
            }
            this.LIZIZ.LJJIII(lastUIData, this, historyDataSaver);
            return;
        }
        if (this.LIZLLL.LIZIZ != null && (!r0.isEmpty())) {
            this.LIZIZ.LJIL(this.LIZLLL.LIZIZ, this.LJ, this);
        }
        this.LIZIZ.LJJIII(lastUIData, this, historyDataSaver);
    }

    public MessageMoreCardReplaceRenderAITask(ShoppingGuideViewModel shoppingGuideViewModel, InterfaceC2325641Ftv depend, Context context, C14QC data, C2324921Fsl eventData) {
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
