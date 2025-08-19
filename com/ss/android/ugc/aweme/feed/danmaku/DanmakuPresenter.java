package com.ss.android.ugc.aweme.feed.danmaku;

import X.C0XAI;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class DanmakuPresenter extends QPresenter {
    public static final Lazy<Map<Class<? extends QModel>, IDanmakuQModelCovert<? super QModel>>> d = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(246));
    public boolean a;
    public boolean b;
    public Fragment c;

    public void U(C0XAI model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public void unBindSafe() {
    }

    public final Fragment T() {
        Fragment fragment = this.c;
        if (fragment != null) {
            return fragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lifecycleFragment");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        if (this.a) {
            unBindSafe();
            this.a = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        IDanmakuQModelCovert<? super QModel> iDanmakuQModelCovert;
        C0XAI c0xaiLIZ;
        if (qModel == null) {
            return;
        }
        if (getQContext().getFragment() == null) {
            getQContext().setFragment(getQContext().getUiManager().getFragment());
        }
        if ((!(qModel instanceof C0XAI) || (c0xaiLIZ = (C0XAI) qModel) == null) && ((iDanmakuQModelCovert = d.getValue().get(qModel.getClass())) == null || (c0xaiLIZ = iDanmakuQModelCovert.LIZ(getQContext(), qModel)) == null)) {
            return;
        }
        Fragment fragmentLJJLIL = c0xaiLIZ.LJJLIL();
        if (c0xaiLIZ.isValid() && fragmentLJJLIL != null) {
            this.c = fragmentLJJLIL;
            U(c0xaiLIZ);
            if (!this.b) {
                this.b = true;
                observeVM(fragmentLJJLIL);
            }
            this.a = true;
        }
    }
}
