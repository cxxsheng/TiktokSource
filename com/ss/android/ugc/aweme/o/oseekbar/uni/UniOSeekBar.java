package com.ss.android.ugc.aweme.o.oseekbar.uni;

import X.C09CR;
import X.C1400120mQh;
import X.C1682540tmD;
import X.C2337208z1;
import X.InterfaceC1399020mOv;
import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.uimodule.OSeekbarContainerUIModule;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes24.dex */
public final class UniOSeekBar {
    public final QUIManager LIZ;

    public final C2337208z1 getVM() {
        return (C2337208z1) C09CR.LIZ(this.LIZ, C2337208z1.class);
    }

    public final void bind(OISeekbarModel model, InterfaceC1399020mOv interfaceC1399020mOv) throws JSONException {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.unbind(OSeekbarContainerUIModule.class);
        this.LIZ.bind(OSeekbarContainerUIModule.class, new C1400120mQh(model, interfaceC1399020mOv));
    }

    public UniOSeekBar(ViewGroup container, OSeekbarConfig config) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(config, "config");
        QUIManager qUIManager = new QUIManager();
        this.LIZ = qUIManager;
        C1682540tmD c1682540tmD = new C1682540tmD(0);
        c1682540tmD.LIZIZ = config;
        OSeekbarContainerUIModule oSeekbarContainerUIModuleLJIILIIL = c1682540tmD.LJIILIIL();
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(oSeekbarContainerUIModuleLJIILIIL, context);
        container.addView(qUIManager.rootView());
    }
}
