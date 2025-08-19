package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo;

import X.AbstractC2204171B8i;
import X.C1685680trH;
import X.C1686970ttM;
import X.C1686990ttO;
import X.C1688390tve;
import X.C2226908hE;
import X.InterfaceC1686980ttN;
import X.InterfaceC1687100ttZ;
import X.InterfaceC1688400tvf;
import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.HideIfPlayPresenter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes28.dex */
public final class StaticContainerSection extends C2Section implements InterfaceC1687100ttZ {
    public final /* synthetic */ C1686990ttO i = new C1686990ttO();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 662));

    @Override // X.InterfaceC1687100ttZ
    public final Map<String, Object> LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.i.LIZIZ(aweme);
    }

    @Override // X.InterfaceC1687100ttZ
    public final boolean LJ() {
        this.i.getClass();
        return false;
    }

    @Override // X.InterfaceC1687100ttZ
    public final AbstractC2204171B8i LJI() {
        return this.i.LJI();
    }

    @Override // X.InterfaceC1687100ttZ
    public final C2226908hE LJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.i.LJII(aweme);
    }

    @Override // X.InterfaceC1687100ttZ
    public final void LJIIJ() {
        this.i.getClass();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        return CollectionsKt__CollectionsJVMKt.listOf(new HideIfPlayPresenter());
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final Map<KClass<? extends C2Section>, Integer> LJIILJJIL() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(C1686970ttM.class), Integer.valueOf(R.id.goh)));
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<C2Section> LJIILL() {
        ArrayList arrayList = new ArrayList();
        C1685680trH.LIZ(new C1686970ttM((InterfaceC1686980ttN) this.j.getValue()), arrayList, ((InterfaceC1686980ttN) this.j.getValue()).LJIIJJI());
        return arrayList;
    }

    @Override // X.InterfaceC1687100ttZ
    public final Pair<Integer, Integer> LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.i.getClass();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        return C1688390tve.LIZIZ(InterfaceC1688400tvf.LIZIZ, R.layout.__res_0x7f0d2605);
    }
}
