package com.bytedance.android.window.shop.innerflow.holder.factory;

import X.C611380Nrh;
import X.C611400Nrj;
import X.C611510Nru;
import android.app.Activity;
import com.bytedance.android.window.shop.innerflow.holder.module.ECWindowInnerFlowVideoNotHangingItemModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECShopInnerFlowHolderFactory$holderGenerators$2 extends FunctionReferenceImpl implements Function1<Activity, C611400Nrj> {
    public ECShopInnerFlowHolderFactory$holderGenerators$2(Object obj) {
        super(1, obj, C611510Nru.class, "createInnerFlowVideoNotHangingHolder", "createInnerFlowVideoNotHangingHolder(Landroid/app/Activity;)Lcom/bytedance/android/window/shop/innerflow/holder/ECWindowInnerFlowVideoNotHangingHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C611400Nrj invoke(Activity p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        QUIManager qUIManager = new QUIManager();
        C611380Nrh c611380Nrh = new C611380Nrh();
        qUIManager.init(new ECWindowInnerFlowVideoNotHangingItemModule(C611510Nru.LIZ(p0, R.layout.__res_0x7f0d0e6f), c611380Nrh), p0);
        return new C611400Nrj(qUIManager, c611380Nrh);
    }
}
