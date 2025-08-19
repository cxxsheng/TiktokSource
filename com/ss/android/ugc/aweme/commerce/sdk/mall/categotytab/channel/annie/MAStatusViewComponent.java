package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.annie;

import X.C039G;
import X.C03LE;
import X.C0N99;
import X.C0O4K;
import Y.ACListenerS43S0100000_6;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.view.MallSloganLoadingComponent;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MAStatusViewComponent extends MallBaseViewComponent<ViewModel, C0N99> {
    public static final /* synthetic */ Collection e;
    public final MallSloganLoadingComponent d = new MallSloganLoadingComponent();

    static {
        ArrayList arrayList = new ArrayList(3);
        e = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(203, 0, MallPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return parent;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MAStatusViewComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) {
        if (i == 201) {
            ((C0N99) LIZLLL()).LIZLLL.observe(LIZJ(), new C03LE(new ALambdaS898S0100000_14(this, 515)));
            return;
        }
        if (i == 202) {
            View view = this.c;
            if (view != null) {
                this.d.LIZJ(new ACListenerS43S0100000_6(this, 429), view);
                return;
            }
            return;
        }
        if (i == 203) {
            this.d.LJ();
        }
    }
}
