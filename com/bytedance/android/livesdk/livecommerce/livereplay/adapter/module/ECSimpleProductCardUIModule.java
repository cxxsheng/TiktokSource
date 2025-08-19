package com.bytedance.android.livesdk.livecommerce.livereplay.adapter.module;

import X.C0OHC;
import X.C620830OGo;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.livesdk.livecommerce.livereplay.adapter.presenter.ECSimpleProductCardPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECSimpleProductCardUIModule extends QUIModule {
    public final C0OHC a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECSimpleProductCardUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C0OHC c0ohc = this.a;
        return new ECSimpleProductCardPresenter(c0ohc.LJII, c0ohc.LJIIIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSimpleProductCardUIModule(C0OHC params) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C620830OGo c620830OGo;
        if (qModel == null) {
            return 0;
        }
        if (qModel instanceof C620830OGo) {
            c620830OGo = (C620830OGo) qModel;
        } else {
            c620830OGo = null;
        }
        if (c620830OGo == null) {
            return 8;
        }
        if (c620830OGo.d || !c620830OGo.e) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0ee3, viewGroup, false);
    }
}
