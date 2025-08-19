package com.ss.android.ugc.aweme.discover.mixfeed.components.quick;

import X.C864510Xp0;
import X.InterfaceC864540Xp3;
import X.InterfaceC864550Xp4;
import android.view.View;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class BaseSearchComponentModule<S, T> extends SearchBaseUIModule {
    public final InterfaceC864540Xp3<S, T> i;
    public final Lazy j;
    public final Lazy k;

    public int LJJIFFI(T t2) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public List<QUIModule> subModules() {
        return null;
    }

    public InterfaceC864550Xp4<S, T> LJJII() {
        return new C864510Xp0(this.i);
    }

    public final InterfaceC864550Xp4<S, T> LJJIII() {
        return (InterfaceC864550Xp4) this.j.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel != 0) {
            return LJJIFFI(LJJIII().LIZ(qModel));
        }
        return 0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseSearchComponentModule(InterfaceC864540Xp3 bizProcessor, View view, int i, InterfaceC864550Xp4 interfaceC864550Xp4, int i2) {
        view = (i2 & 2) != 0 ? null : view;
        i = (i2 & 4) != 0 ? -1 : i;
        interfaceC864550Xp4 = (i2 & 32) != 0 ? null : interfaceC864550Xp4;
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
        super(view, i, null, null);
        this.i = bizProcessor;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(interfaceC864550Xp4, (InterfaceC864550Xp4<Object, Object>) this, (BaseSearchComponentModule<Object, Object>) 40));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, (BaseSearchComponentModule<Object, Object>) 341));
    }
}
