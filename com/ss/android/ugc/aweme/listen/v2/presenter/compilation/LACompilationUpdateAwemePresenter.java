package com.ss.android.ugc.aweme.listen.v2.presenter.compilation;

import X.C03LU;
import X.C0YTX;
import X.C20140813kZ;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class LACompilationUpdateAwemePresenter extends ListenAwemeBasePresenter {
    public final Fragment i;
    public final ArrayList<QUIModule> j;
    public final Lazy k;
    public final Function1<Long, Unit> l;

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MutableLiveData<Long> mutableLiveData;
        super.onUnBind();
        C0YTX c0ytx = (C0YTX) this.k.getValue();
        if (c0ytx != null && (mutableLiveData = c0ytx.a) != null) {
            mutableLiveData.removeObserver(new C03LU(this.l));
        }
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void Z(C20140813kZ c20140813kZ) {
        MutableLiveData<Long> mutableLiveData;
        C0YTX c0ytx = (C0YTX) this.k.getValue();
        if (c0ytx != null && (mutableLiveData = c0ytx.a) != null) {
            mutableLiveData.observe(this.i, new C03LU(this.l));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LACompilationUpdateAwemePresenter(Fragment f, ArrayList<QUIModule> modules) {
        super(f);
        Intrinsics.checkNotNullParameter(f, "f");
        Intrinsics.checkNotNullParameter(modules, "modules");
        this.i = f;
        this.j = modules;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 772));
        this.l = new ALambdaS905S0100000_21(this, 136);
    }
}
