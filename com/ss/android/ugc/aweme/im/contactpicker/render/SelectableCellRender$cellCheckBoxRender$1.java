package com.ss.android.ugc.aweme.im.contactpicker.render;

import X.AbstractC375240Egh;
import X.C375230Egg;
import X.InterfaceC375700EhR;
import android.content.Context;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes54.dex */
public final class SelectableCellRender$cellCheckBoxRender$1 implements InterfaceC375700EhR {
    public final MutableSharedFlow<String> LIZ = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public final MutableSharedFlow<Unit> LIZIZ = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public final /* synthetic */ C375230Egg LIZJ;

    @Override // X.InterfaceC375700EhR
    public final MutableSharedFlow LJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC375700EhR
    public final MutableSharedFlow LJFF() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC375700EhR
    public final boolean LIZ() {
        return this.LIZJ.LIZ.LIZJ();
    }

    public SelectableCellRender$cellCheckBoxRender$1(C375230Egg c375230Egg) {
        this.LIZJ = c375230Egg;
    }

    @Override // X.InterfaceC375700EhR
    public final boolean LIZJ(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        AbstractC375240Egh abstractC375240Egh = this.LIZJ.LIZ;
        abstractC375240Egh.getClass();
        return abstractC375240Egh.a.containsKey(contact.getSingleId());
    }

    @Override // X.InterfaceC375700EhR
    public final void LIZLLL(Context context) {
        List<IMContact> listLIZLLL;
        C375230Egg c375230Egg;
        Function2<Context, Integer, Unit> function2;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zLIZJ = this.LIZJ.LIZ.LIZJ();
        if (zLIZJ) {
            listLIZLLL = this.LIZJ.LIZ.LJ();
        } else {
            listLIZLLL = this.LIZJ.LIZ.LIZLLL();
        }
        AbstractC375240Egh abstractC375240Egh = this.LIZJ.LIZ;
        if (abstractC375240Egh.b - abstractC375240Egh.a.size() <= 0 && (function2 = (c375230Egg = this.LIZJ).LIZLLL) != null) {
            function2.invoke(context, Integer.valueOf(c375230Egg.LIZ.b));
        }
        if (listLIZLLL.isEmpty()) {
            return;
        }
        C375230Egg c375230Egg2 = this.LIZJ;
        Function2<List<? extends IMContact>, Boolean, Unit> function22 = c375230Egg2.LIZJ;
        if (function22 != null) {
            function22.invoke(listLIZLLL, Boolean.valueOf(!zLIZJ));
        } else {
            BuildersKt__Builders_commonKt.launch$default(c375230Egg2.LJI, null, null, new SelectableCellRender$cellCheckBoxRender$1$onCheckAll$1(listLIZLLL, this, null), 3, null);
        }
    }

    @Override // X.InterfaceC375700EhR
    public final void LIZIZ(Context context, IMContact contact) {
        C375230Egg c375230Egg;
        Function2<Context, Integer, Unit> function2;
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC375240Egh abstractC375240Egh = this.LIZJ.LIZ;
        abstractC375240Egh.getClass();
        if (abstractC375240Egh.a.containsKey(contact.getSingleId())) {
            AbstractC375240Egh abstractC375240Egh2 = this.LIZJ.LIZ;
            abstractC375240Egh2.getClass();
            abstractC375240Egh2.a.remove(contact.getSingleId());
        } else {
            AbstractC375240Egh abstractC375240Egh3 = this.LIZJ.LIZ;
            if (abstractC375240Egh3.b - abstractC375240Egh3.a.size() > 0) {
                AbstractC375240Egh abstractC375240Egh4 = this.LIZJ.LIZ;
                abstractC375240Egh4.getClass();
                abstractC375240Egh4.a.put(contact.getSingleId(), contact);
            }
        }
        AbstractC375240Egh abstractC375240Egh5 = this.LIZJ.LIZ;
        if (abstractC375240Egh5.b - abstractC375240Egh5.a.size() <= 0 && (function2 = (c375230Egg = this.LIZJ).LIZLLL) != null) {
            function2.invoke(context, Integer.valueOf(c375230Egg.LIZ.b));
        }
        C375230Egg c375230Egg2 = this.LIZJ;
        Function2<List<? extends IMContact>, Boolean, Unit> function22 = c375230Egg2.LIZJ;
        if (function22 != null) {
            List<? extends IMContact> listListOf = CollectionsKt__CollectionsJVMKt.listOf(contact);
            AbstractC375240Egh abstractC375240Egh6 = this.LIZJ.LIZ;
            abstractC375240Egh6.getClass();
            function22.invoke(listListOf, Boolean.valueOf(abstractC375240Egh6.a.containsKey(contact.getSingleId())));
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(c375230Egg2.LJI, null, null, new SelectableCellRender$cellCheckBoxRender$1$onCheckChange$1(this, contact, null), 3, null);
    }
}
