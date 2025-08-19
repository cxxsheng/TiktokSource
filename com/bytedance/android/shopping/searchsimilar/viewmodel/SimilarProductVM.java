package com.bytedance.android.shopping.searchsimilar.viewmodel;

import X.C0DBM;
import X.C0DE8;
import X.C0DO6;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.shopping.searchsimilar.model.DislikeType;
import com.bytedance.android.shopping.searchsimilar.model.SimilarProductParam;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.model.repository.Repository;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SimilarProductVM extends JediViewModel<SimilarProductState> implements IDisposableScope {
    public int d;
    public SimilarProductParam e;
    public String f;
    public String g;
    public String h;
    public Disposable k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f7217m;
    public final /* synthetic */ DisposableScope a = new DisposableScope();
    public final List<C0DE8> b = new ArrayList();
    public List<DislikeType> c = new ArrayList();
    public final int i = 10;
    public final C0DO6 j = new Repository() { // from class: X.0DO6
    };
    public int n = 1;
    public boolean o = true;
    public String p = "";
    public final C0DBM q = new C0DBM();

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void clearDisposable() {
        this.a.clearDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final CompositeDisposable compositeDisposable() {
        return this.a.compositeDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.remove(disposable);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        clearDisposable();
    }

    public final void Zk1() {
        withState(new ALambdaS891S0100000_7(this, 458));
    }

    public final void Yk1() {
        ((ArrayList) this.b).clear();
        this.f7217m = 0;
        setState(AFLambdaS359S0000000_7.get$arr$(269));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new SimilarProductState(false, true, false, new ArrayList(), null, null, false, false, true);
    }

    public final void al1(String str) {
        if (str != null) {
            this.g = str;
        }
        this.d = 0;
        this.f = null;
        this.q.LIZIZ.clear();
        setState(AFLambdaS359S0000000_7.get$arr$(275));
    }
}
