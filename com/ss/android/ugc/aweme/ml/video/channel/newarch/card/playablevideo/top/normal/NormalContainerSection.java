package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.normal;

import X.AbstractC2204171B8i;
import X.C1687320ttv;
import X.C1687340ttx;
import X.C1687350tty;
import X.C1687360ttz;
import X.C1687390tu2;
import X.C1687400tu3;
import X.C1688390tve;
import X.C2021707pE;
import X.InterfaceC1688400tvf;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes28.dex */
public final class NormalContainerSection extends C2Section {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 670));

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        return CollectionsKt__CollectionsJVMKt.listOf(new InteractionInfoStylePresenter());
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final Map<KClass<? extends C2Section>, Integer> LJIILJJIL() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C1687340ttx.class);
        Integer numValueOf = Integer.valueOf(R.id.onm);
        return MapsKt__MapsKt.mapOf(TuplesKt.to(orCreateKotlinClass, numValueOf), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1687350tty.class), numValueOf), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1687400tu3.class), Integer.valueOf(R.id.wxm)));
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<C2Section> LJIILL() {
        List<C2Section> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1687400tu3(new C2021707pE(22.0f)));
        if (((C1687320ttv) this.i.getValue()).LIZ.LIZ) {
            listMutableListOf.add(new C1687340ttx(((C1687320ttv) this.i.getValue()).LIZ));
        }
        if (((C1687320ttv) this.i.getValue()).LIZIZ.LIZ) {
            final C1687360ttz c1687360ttz = ((C1687320ttv) this.i.getValue()).LIZIZ;
            listMutableListOf.add(new C1687390tu2(c1687360ttz) { // from class: X.0tty
                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
                public final List<AbstractC2204171B8i> LJIILIIL() {
                    return CollectionsKt__CollectionsKt.mutableListOf(new C1686740tsz());
                }

                @Override // X.AbstractC1687380tu1
                public final List<C085O<? extends View>> LJJIJIIJI() {
                    return CollectionsKt__CollectionsJVMKt.listOf(new C08SC());
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c1687360ttz.LIZIZ);
                    Intrinsics.checkNotNullParameter(c1687360ttz, "config");
                }
            });
        }
        return listMutableListOf;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        return C1688390tve.LIZIZ(InterfaceC1688400tvf.LIZIZ, R.layout.__res_0x7f0d2600);
    }
}
