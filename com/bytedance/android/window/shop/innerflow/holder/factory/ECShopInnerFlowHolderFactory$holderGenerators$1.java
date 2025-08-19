package com.bytedance.android.window.shop.innerflow.holder.factory;

import X.C0NMK;
import X.C611380Nrh;
import X.C611390Nri;
import X.C611510Nru;
import android.app.Activity;
import com.bytedance.android.window.shop.innerflow.holder.module.ECWindowInnerFlowVideoHangingItemModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECShopInnerFlowHolderFactory$holderGenerators$1 extends FunctionReferenceImpl implements Function1<Activity, C611390Nri> {
    public ECShopInnerFlowHolderFactory$holderGenerators$1(Object obj) {
        super(1, obj, C611510Nru.class, "createInnerFlowVideoHangingHolder", "createInnerFlowVideoHangingHolder(Landroid/app/Activity;)Lcom/bytedance/android/window/shop/innerflow/holder/ECWindowInnerFlowVideoHangingHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C611390Nri invoke(Activity p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        QUIManager qUIManager = new QUIManager();
        C611380Nrh c611380Nrh = new C611380Nrh();
        C0NMK.LIZ(qUIManager, new ECWindowInnerFlowVideoHangingItemModule(C611510Nru.LIZ(p0, R.layout.__res_0x7f0d0e6e), c611380Nrh), p0, null);
        return new C611390Nri(qUIManager, c611380Nrh);
    }
}
