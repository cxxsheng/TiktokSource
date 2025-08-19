package com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel;

import X.AbstractC215261196a;
import X.C146D;
import X.C196U;
import X.C215265196e;
import X.InterfaceC21422818lr;
import X.InterfaceC215268196h;
import X.InterfaceC215275196o;
import X.InterfaceC215281196u;
import X.InterfaceC215282196v;
import X.InterfaceC944310aZW;
import X.InterfaceC951730alU;
import android.view.View;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.ad.lynxprefetch.AdLynxServiceImpl;
import com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class NativeButtonComponentV2 extends BaseAdFeedComponent implements InterfaceC215275196o, InterfaceC215281196u {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public InterfaceC215268196h D;
    public final List<AbstractC215261196a> E;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final long LJJLIIIIJ() {
        return 300L;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.NATIVE_BUTTON_V2;
    }

    @Override // X.InterfaceC215275196o
    public final void LIZJ() {
        this.D.LIZJ();
    }

    @Override // X.InterfaceC215275196o
    public final void LJI() {
        this.D.LJI();
    }

    @Override // X.InterfaceC215275196o
    public final void LJIIJJI() {
        this.D.LJIIJJI();
    }

    @Override // X.InterfaceC215275196o
    public final void LJIIL() {
        this.D.LJIIL();
    }

    @Override // X.InterfaceC215275196o
    public final int LJIILIIL() {
        return this.D.LJIILIIL();
    }

    @Override // X.InterfaceC215275196o
    public final String getTitleText() {
        return this.D.getTitleText();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final List<View> LJJJZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.C.getValue());
    }

    public final C196U LJJLIIIJJIZ() {
        return (C196U) this.B.getValue();
    }

    @Override // X.InterfaceC215275196o
    public final View getContainerView() {
        return (View) this.C.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        this.D.unBindView();
        Iterator<AbstractC215261196a> it = this.E.iterator();
        while (it.hasNext()) {
            it.next().LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        this.D.LJ();
        Iterator<AbstractC215261196a> it = this.E.iterator();
        while (it.hasNext()) {
            it.next().LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        Lazy lazy = ComponentTraceHelper.LIZ;
        ComponentTraceHelper.LJFF(this.a.getAweme(), AdFeedComponentEnum.NATIVE_BUTTON_V2, 2, null);
        this.D.LIZIZ();
        Iterator it = ((ArrayList) this.E).iterator();
        while (it.hasNext()) {
            ((AbstractC215261196a) it.next()).LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final List<View> LJJLI() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.E).iterator();
        while (it.hasNext()) {
            AbstractC215261196a abstractC215261196a = (AbstractC215261196a) it.next();
            if (!abstractC215261196a.LIZIZ().isEmpty()) {
                arrayList.addAll(abstractC215261196a.LIZIZ());
            }
        }
        arrayList.add(this.C.getValue());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final Set<InterfaceC21422818lr> LJJ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 192));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 187));
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(305));
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 189));
        if (LJJLIIIJJIZ().LJIIIZ && LJJLIIIJJIZ().LJIIJ && !LJJLIIIJJIZ().LJIIIIZZ) {
            linkedHashSet.add(lazy.getValue());
        }
        if (!LJJLIIIJJIZ().LJIIIZ && LJJLIIIJJIZ().LJIIJ && !LJJLIIIJJIZ().LJIIIIZZ) {
            linkedHashSet.add(lazy2.getValue());
        }
        if (AwemeRawAdExtensions.LJIIJJI(this.a.getAweme())) {
            linkedHashSet.add(lazy3.getValue());
            linkedHashSet.add(lazy4.getValue());
        }
        if (LJJLIIIJJIZ().LJIIIIZZ) {
            linkedHashSet.add(lazy3.getValue());
        }
        if (LJJLIIIJJIZ().LJIIJJI) {
            if (LJJLIIIJJIZ().LJIIIZ) {
                linkedHashSet.add(lazy.getValue());
            }
            if (!LJJLIIIJJIZ().LJIIIZ) {
                linkedHashSet.add(lazy2.getValue());
            }
        }
        if (AwemeRawAdExtensions.LJIIJ(this.a.getAweme())) {
            linkedHashSet.add(lazy3.getValue());
        }
        if (AdFeedComponentEnum.LYNX_BUTTON.shouldLoad(this.a) || AdLynxServiceImpl.LJIIJJI().LIZLLL(this.a) || AdFeedComponentEnum.SEARCH_LYNX_BUTTON.shouldLoad(this.a) || AdLynxServiceImpl.LJIIJJI().LIZ(this.a)) {
            linkedHashSet.add(lazy4.getValue());
        }
        return linkedHashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x028c  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.NativeButtonComponentV2.LJJIJLIJ():void");
    }

    @Override // X.InterfaceC215275196o
    public final void LJIIIZ(int i) {
        this.D.LJIIIZ(i);
    }

    @Override // X.InterfaceC215275196o
    public final void setText(CharSequence charSequence) {
        this.D.setText(charSequence);
    }

    @Override // X.InterfaceC215281196u
    public final void LIZ(CharSequence charSequence) {
        InterfaceC215268196h interfaceC215268196h = this.D;
        Intrinsics.checkNotNull(interfaceC215268196h, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.IDownloadButtonView");
        ((InterfaceC215282196v) interfaceC215268196h).LIZ(charSequence);
    }

    @Override // X.InterfaceC215281196u
    public final void LIZLLL(String str) {
        InterfaceC215268196h interfaceC215268196h = this.D;
        Intrinsics.checkNotNull(interfaceC215268196h, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.IDownloadButtonView");
        ((InterfaceC215282196v) interfaceC215268196h).LIZLLL(str);
    }

    @Override // X.InterfaceC215281196u
    public final void LJII(CharSequence charSequence) {
        InterfaceC215268196h interfaceC215268196h = this.D;
        Intrinsics.checkNotNull(interfaceC215268196h, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.IDownloadButtonView");
        ((InterfaceC215282196v) interfaceC215268196h).LJII(charSequence);
    }

    @Override // X.InterfaceC215281196u
    public final void LJIILJJIL(CharSequence charSequence) {
        InterfaceC215268196h interfaceC215268196h = this.D;
        Intrinsics.checkNotNull(interfaceC215268196h, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.IDownloadButtonView");
        ((InterfaceC215282196v) interfaceC215268196h).LJIILJJIL(charSequence);
    }

    @Override // X.InterfaceC215281196u
    public final void LJIILL(CharSequence charSequence) {
        InterfaceC215268196h interfaceC215268196h = this.D;
        Intrinsics.checkNotNull(interfaceC215268196h, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.IDownloadButtonView");
        ((InterfaceC215282196v) interfaceC215268196h).LJIILL(charSequence);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final void LJIIZILJ(InterfaceC951730alU interfaceC951730alU) {
        Lazy lazy = ComponentTraceHelper.LIZ;
        ComponentTraceHelper.LJFF(this.a.getAweme(), AdFeedComponentEnum.NATIVE_BUTTON_V2, 2, null);
        Iterator it = ((ArrayList) this.E).iterator();
        while (it.hasNext()) {
            ((AbstractC215261196a) it.next()).LJIIIIZZ(interfaceC951730alU);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeButtonComponentV2(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(provider, 183));
        this.A = lazy;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(provider, 182));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 184));
        List<ButtonStyle> list = C215265196e.LIZ;
        this.D = C215265196e.LIZ(provider, LJJLIIIJJIZ(), (ButtonViewHolder) lazy.getValue());
        this.E = new ArrayList();
    }

    @Override // X.InterfaceC215281196u
    public final void LJIIJ(CharSequence charSequence, String str) {
        InterfaceC215268196h interfaceC215268196h = this.D;
        Intrinsics.checkNotNull(interfaceC215268196h, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.IDownloadButtonView");
        ((InterfaceC215282196v) interfaceC215268196h).LJIIJ(charSequence, str);
    }

    @Override // X.InterfaceC215275196o
    public final void LJIIIIZZ(float f, int i, int i2) {
        this.D.LJIIIIZZ(f, i, i2);
    }
}
