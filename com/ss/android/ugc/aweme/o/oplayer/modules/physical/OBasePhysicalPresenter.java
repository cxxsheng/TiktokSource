package com.ss.android.ugc.aweme.o.oplayer.modules.physical;

import X.C2331108y2;
import X.C23529093s;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;

/* loaded from: classes28.dex */
public abstract class OBasePhysicalPresenter extends OBasePlayerPresenter {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 719));
    public C2331108y2 c = new C2331108y2(0.0f, 0.0f);
    public C2331108y2 d = new C2331108y2(0.0f, 0.0f);

    public final C23529093s T() {
        return (C23529093s) this.b.getValue();
    }

    public final void U() {
        this.c = new C2331108y2(0.0f, 0.0f);
        this.d = new C2331108y2(0.0f, 0.0f);
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        super.onBind(qModel);
        U();
    }
}
