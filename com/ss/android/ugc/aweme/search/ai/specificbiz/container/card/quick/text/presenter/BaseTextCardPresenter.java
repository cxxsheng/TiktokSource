package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter;

import X.C1184770gpM;
import X.C1207210hPY;
import X.C1207240hPb;
import X.C1207330hPk;
import X.C1208250hRE;
import X.C1208420hRV;
import X.C1208430hRW;
import X.C882050YcC;
import X.InterfaceC1205450hMi;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiStreamState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.AiTextCardState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class BaseTextCardPresenter extends C882050YcC<C1207240hPb<C1207210hPY>> {
    public final C1208430hRW c = new C1208430hRW(this);
    public final C1208420hRV d = new C1208420hRV(this);
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 643));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 641));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 644));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 642));

    public void X(AiStreamState streamState) {
        Intrinsics.checkNotNullParameter(streamState, "streamState");
    }

    public void Y(AiTextCardState textCardState) {
        Intrinsics.checkNotNullParameter(textCardState, "textCardState");
    }

    public final C1208250hRE V() {
        return (C1208250hRE) this.g.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String U() {
        String strLIZ;
        C1207210hPY c1207210hPY;
        C1207330hPk c1207330hPkLJ;
        AiCardClientDataHolder aiCardClientDataHolder;
        String str;
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb == null || (c1207210hPY = (C1207210hPY) c1207240hPb.c) == null || (c1207330hPkLJ = c1207210hPY.LJ()) == null || (aiCardClientDataHolder = c1207330hPkLJ.LIZ) == null || (str = aiCardClientDataHolder.c) == null) {
            C1207240hPb c1207240hPb2 = (C1207240hPb) this.b;
            if (c1207240hPb2 == null || (strLIZ = c1207240hPb2.LIZ()) == null) {
                return "";
            }
            return strLIZ;
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        InterfaceC1205450hMi interfaceC1205450hMi;
        C1184770gpM<AiTextCardState> c1184770gpM;
        super.onUnBind();
        C1208250hRE c1208250hREV = V();
        if (c1208250hREV != null && (c1184770gpM = c1208250hREV.c) != null) {
            c1184770gpM.removeObserver(this.c);
        }
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb != null && (interfaceC1205450hMi = c1207240hPb.h) != null) {
            interfaceC1205450hMi.LIZ(U(), this.d);
        }
    }

    @Override // X.C882050YcC
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public void T(C1207240hPb<C1207210hPY> model) {
        C1184770gpM<AiTextCardState> c1184770gpM;
        Intrinsics.checkNotNullParameter(model, "model");
        Fragment fragment = model.b;
        if (fragment != null) {
            C1208250hRE c1208250hREV = V();
            if (c1208250hREV != null && (c1184770gpM = c1208250hREV.c) != null) {
                c1184770gpM.observe(fragment, this.c);
            }
            InterfaceC1205450hMi interfaceC1205450hMi = model.h;
            if (interfaceC1205450hMi != null) {
                interfaceC1205450hMi.LJFF(fragment, this.d, U());
            }
        }
    }
}
