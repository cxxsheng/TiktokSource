package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter;

import X.C0K22;
import X.C0KIM;
import X.C1201570hGS;
import X.C1201590hGU;
import X.C1202650hIC;
import X.C1203130hIy;
import X.C1203740hJx;
import X.C517530KBg;
import X.C893550Yuk;
import X.C895680YyB;
import X.C897720Z3n;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiSendQueryPresenter extends QFragmentPresenter {
    public C1203740hJx a;
    public C1201570hGS b;
    public AiDataHolderViewModel c;
    public C1203130hIy d;
    public final Lazy e;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        C1201570hGS c1201570hGS = this.b;
        if (c1201570hGS != null) {
            Object interceptor = this.e.getValue();
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            ((ArrayList) c1201570hGS.b).remove(interceptor);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSendQueryPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 584));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<C1201590hGU> mutableLiveData;
        NextLiveData<String> nextLiveData;
        NextLiveData<C1201590hGU> nextLiveData2;
        this.a = C893550Yuk.LIZ(getQContext().activity());
        C895680YyB.LIZ(getQContext().activity());
        this.b = C0KIM.LIZ(getQContext().activity());
        this.c = C517530KBg.LIZ(getQContext().activity());
        this.d = C897720Z3n.LIZ(getQContext().activity());
        C1201570hGS c1201570hGS = this.b;
        if (c1201570hGS != null) {
            Object interceptor = this.e.getValue();
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            ((ArrayList) c1201570hGS.b).add(interceptor);
        }
        C1202650hIC c1202650hIC = (C1202650hIC) getQContext().vmOfManager(C1202650hIC.class);
        if (c1202650hIC != null && (nextLiveData2 = c1202650hIC.r) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C0K22(new ALambdaS910S0100000_26(this, 313)));
        }
        C1202650hIC c1202650hIC2 = (C1202650hIC) getQContext().vmOfManager(C1202650hIC.class);
        if (c1202650hIC2 != null && (nextLiveData = c1202650hIC2.u) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C0K22(new ALambdaS910S0100000_26(this, 314)));
        }
        C1201570hGS c1201570hGS2 = this.b;
        if (c1201570hGS2 != null && (mutableLiveData = c1201570hGS2.a) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C0K22(new ALambdaS910S0100000_26(this, 315)));
        }
    }
}
