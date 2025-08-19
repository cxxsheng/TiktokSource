package com.bytedance.android.window.shop.innerflow.holder.factory;

import X.C0NMK;
import X.C611380Nrh;
import X.C611410Nrk;
import X.C611510Nru;
import android.app.Activity;
import com.bytedance.android.window.shop.innerflow.holder.module.ECWindowInnerFlowVideoPlayBackItemModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECShopInnerFlowHolderFactory$holderGenerators$3 extends FunctionReferenceImpl implements Function1<Activity, C611410Nrk> {
    public ECShopInnerFlowHolderFactory$holderGenerators$3(Object obj) {
        super(1, obj, C611510Nru.class, "createInnerFlowVideoPlayBackHolder", "createInnerFlowVideoPlayBackHolder(Landroid/app/Activity;)Lcom/bytedance/android/window/shop/innerflow/holder/ECWindowInnerFlowVideoPlayBackHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C611410Nrk invoke(Activity p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        QUIManager qUIManager = new QUIManager();
        C611380Nrh c611380Nrh = new C611380Nrh();
        C0NMK.LIZ(qUIManager, new ECWindowInnerFlowVideoPlayBackItemModule(C611510Nru.LIZ(p0, R.layout.__res_0x7f0d0e6e), c611380Nrh), p0, null);
        return new C611410Nrk(qUIManager, c611380Nrh);
    }
}
