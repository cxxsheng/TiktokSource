package com.ss.android.ugc.aweme.o.oseekbar.uimodule;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class OSeekbarUIModule extends BaseOSeekbarUIModule {
    public final List<QUIModule> c;
    public final Lazy d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "OSeekbarUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.uimodule.BaseOSeekbarUIModule
    public final QIPresenter LJIJ() {
        return (QGroupPresenter) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.uimodule.BaseOSeekbarUIModule
    public final int LJIIZILJ() {
        Integer num = this.a.getSeekbarConfig().LIZIZ;
        if (num != null) {
            return num.intValue();
        }
        return R.layout.__res_0x7f0d276a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OSeekbarUIModule(int i, ViewGroup.LayoutParams layoutParams, OSeekbarConfig config) {
        super(i, layoutParams, config);
        Intrinsics.checkNotNullParameter(config, "config");
        ArrayList arrayList = new ArrayList();
        Iterator<QUIModule> it = config.getSeekbarConfig().LJIIJJI.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        this.c = arrayList;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(config, 595));
    }
}
