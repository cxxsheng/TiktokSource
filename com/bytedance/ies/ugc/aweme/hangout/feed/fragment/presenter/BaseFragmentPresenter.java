package com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter;

import X.C1075160dyZ;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.C2PublishPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public abstract class BaseFragmentPresenter extends QFragmentPresenter implements Disposable {
    public final /* synthetic */ C1075160dyZ a;
    public final Lazy b;

    public abstract void LLJJL();

    public void LLJLIL() {
    }

    public boolean LLJLILLLLZIIL() {
        return this instanceof C2PublishPresenter;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.isDisposed();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public void onUnBind() {
        super.onUnBind();
        dispose();
        if (LLJLILLLLZIIL()) {
            EventBusWrapper.unregister(this);
        }
    }

    public final <T extends View> T LLJL(int i) {
        return (T) getQuery().find(i).view();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        LLJLIL();
        if (LLJLILLLLZIIL()) {
            EventBusWrapper.register(this);
        }
        LLJJL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFragmentPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = new C1075160dyZ();
        this.b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS871S0100000_40(this, 39));
    }

    public final <T extends ViewModel> T LLJLLL(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) ViewModelProviders.of(getFragment()).get(clazz);
    }
}
