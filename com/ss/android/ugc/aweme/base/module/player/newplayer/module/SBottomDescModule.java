package com.ss.android.ugc.aweme.base.module.player.newplayer.module;

import X.C863440XnH;
import X.C863450XnI;
import X.C863580XnV;
import X.C865830Xr8;
import X.InterfaceC863380XnB;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SBottomDescModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SBottomDescModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C863440XnH() { // from class: X.0XnF
            @Override // X.C863440XnH
            public final void c0(C865830Xr8 config) {
                String str;
                C863450XnI c863450XnI;
                Intrinsics.checkNotNullParameter(config, "config");
                Query queryFind = getQuery().find(R.id.ytr);
                C863580XnV c863580XnV = config.LIZ;
                if (c863580XnV != null && (c863450XnI = c863580XnV.LJ) != null) {
                    str = c863450XnI.LIZ;
                } else {
                    str = null;
                }
                queryFind.text(str);
            }
        };
    }

    public SBottomDescModule() {
        super(null, R.id.n_d_res_0x7f0a5fa9, null, null, 13);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        InterfaceC863380XnB interfaceC863380XnB;
        C865830Xr8 config;
        C863580XnV c863580XnV;
        C863450XnI c863450XnI;
        if (qModel == null) {
            return 8;
        }
        String str = null;
        if ((qModel instanceof InterfaceC863380XnB) && (interfaceC863380XnB = (InterfaceC863380XnB) qModel) != null && (config = interfaceC863380XnB.getConfig()) != null && (c863580XnV = config.LIZ) != null && (c863450XnI = c863580XnV.LJ) != null) {
            str = c863450XnI.LIZ;
        }
        if (TextUtils.isEmpty(str)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d3208);
    }
}
