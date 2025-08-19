package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home;

import X.C039G;
import X.C0O4K;
import X.C1169404b3;
import X.C593530N9o;
import X.C593540N9p;
import Y.ACListenerS51S0100000_14;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.view.MallSloganLoadingComponent;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MHStatusViewComponent extends MallBaseViewComponent<ViewModel, MHFMiddleware> {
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
        return "MHStatusViewComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) {
        if (i == 201) {
            ((MHFMiddleware) LIZLLL()).LJFF.observe(LIZJ(), new C1169404b3(new ALambdaS898S0100000_14(this, 544)));
            return;
        }
        if (i == 202) {
            C593540N9p.LIZ.getClass();
            if (!C593540N9p.LIZ()) {
                View view = this.c;
                if (view != null) {
                    this.d.LIZJ(new ACListenerS51S0100000_14(this, 38), view);
                }
                C593530N9o.LIZ.getClass();
                if (!C593530N9o.LIZ() || AccountProxyService.userService().isLogin()) {
                    this.d.LJII();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 203) {
            this.d.LJ();
        }
    }
}
