package com.bytedance.android.window.shop.home.presenter.plugin;

import X.C0NBV;
import X.C0NJI;
import X.C609480Nod;
import X.InterfaceC607970NmC;
import X.InterfaceC610680NqZ;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.widget.ECShopRecyclerView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowSoundChangedNotifierPlugin implements InterfaceC607970NmC, InterfaceC610680NqZ {
    public final ECWindowViewModel a;
    public final ECHybridListEngine b;
    public final ECShopRecyclerView c;
    public final Lazy d;
    public final Lazy e;

    @Override // X.InterfaceC607970NmC
    public final void LIZ() {
        C609480Nod c609480Nod = this.a.N;
        c609480Nod.getClass();
        c609480Nod.LJIIJJI.remove(this);
    }

    @Override // X.InterfaceC607970NmC
    public final void LIZJ() {
        C609480Nod c609480Nod = this.a.N;
        c609480Nod.getClass();
        c609480Nod.LJIIJJI.add(this);
    }

    @Override // X.InterfaceC610680NqZ
    public final void LIZIZ(boolean z) {
        List<C0NBV> listLIZLLL;
        List<ECLynxCard> listLJ;
        Object value;
        JSONObject jSONObject;
        ECHybridRecyclerView recyclerView;
        ECHybridListEngine eCHybridListEngine = this.b;
        if (eCHybridListEngine != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null) {
            listLIZLLL = C0NJI.LIZLLL(recyclerView);
        } else {
            listLIZLLL = null;
        }
        if (listLIZLLL != null) {
            for (ECLynxCardHolder eCLynxCardHolder : listLIZLLL) {
                if (z) {
                    jSONObject = (JSONObject) this.d.getValue();
                } else {
                    jSONObject = (JSONObject) this.e.getValue();
                }
                eCLynxCardHolder.getClass();
                ECLynxCard lynxCard = eCLynxCardHolder.getLynxCard();
                if (lynxCard != null) {
                    lynxCard.sendEventByJSON("ecom.window.video.sound_status", jSONObject);
                }
            }
        }
        ECShopRecyclerView eCShopRecyclerView = this.c;
        if (eCShopRecyclerView != null && (listLJ = C0NJI.LJ(eCShopRecyclerView)) != null) {
            for (ECLynxCard eCLynxCard : listLJ) {
                if (z) {
                    value = this.d.getValue();
                } else {
                    value = this.e.getValue();
                }
                eCLynxCard.sendEventByJSON("ecom.window.video.sound_status", (JSONObject) value);
            }
        }
    }

    public ECWindowSoundChangedNotifierPlugin(ECWindowViewModel viewModel, ECHybridListEngine eCHybridListEngine, ECShopRecyclerView eCShopRecyclerView) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.b = eCHybridListEngine;
        this.c = eCShopRecyclerView;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 681));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 682));
    }
}
