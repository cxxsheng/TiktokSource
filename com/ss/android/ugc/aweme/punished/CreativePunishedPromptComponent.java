package com.ss.android.ugc.aweme.punished;

import X.C2274291DtI;
import X.InterfaceC680210QfQ;
import X.InterfaceC683370QkW;
import Y.AConsumerS103S0100000_16;
import androidx.lifecycle.Lifecycle;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.punished.CreativePunishedRequestApi;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public abstract class CreativePunishedPromptComponent extends LogicComponent<InterfaceC683370QkW> implements InterfaceC683370QkW, InterfaceC680210QfQ {
    public final CompositeDisposable a;

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        this.a.dispose();
    }

    public CreativePunishedPromptComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = new CompositeDisposable();
    }

    public void s0(String str) {
        if (!getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            return;
        }
        SmartRouter.buildRoute(C2274291DtI.LJ(this), str).open();
    }

    public final void t0(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.a.add(((CreativePunishedRequestApi.AlertApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), CreativePunishedRequestApi.AlertApi.class, 2002, null)).getUserPublishStatus(source).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 348), 18)));
    }
}
