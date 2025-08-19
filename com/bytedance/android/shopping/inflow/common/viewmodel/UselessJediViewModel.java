package com.bytedance.android.shopping.inflow.common.viewmodel;

import X.C328270Cn8;
import X.InterfaceC325100Ci1;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class UselessJediViewModel extends JediViewModel<UselessState> implements InterfaceC325100Ci1 {
    public final /* synthetic */ C328270Cn8 a = new C328270Cn8();

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new UselessState(false);
    }
}
