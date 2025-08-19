package com.ss.android.ugc.aweme.o.oplayer.modules.gesture;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.DVideoGestureContainer;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DVideoGestureModule extends QUIModule {
    public final DClientConfig a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DVideoGestureModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new DVideoGesturePresenter(this.a.LJIIJJI);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return (List) ((LinkedHashMap) this.a.LIZJ).get(DVideoGestureModule.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DVideoGestureModule(DClientConfig config) {
        super(R.id.smq);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DVideoGestureContainer dVideoGestureContainer = new DVideoGestureContainer(context, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dVideoGestureContainer, new ViewGroup.LayoutParams(-1, -1));
        return dVideoGestureContainer;
    }
}
