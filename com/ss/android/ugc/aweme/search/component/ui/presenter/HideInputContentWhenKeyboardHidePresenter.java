package com.ss.android.ugc.aweme.search.component.ui.presenter;

import X.C0K2S;
import X.C1203170hJ2;
import android.widget.EditText;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* loaded from: classes20.dex */
public final class HideInputContentWhenKeyboardHidePresenter extends QPresenter {
    public EditText c;
    public String d;
    public long f;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 867));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 868));
    public final int e = LivePhotoEditExperiments.DEFAULT;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        this.c = (EditText) QPresenterKt.getActivity(this).findViewById(R.id.lwm);
        C1203170hJ2 c1203170hJ2 = (C1203170hJ2) this.a.getValue();
        if (c1203170hJ2 != null && (nextLiveData2 = c1203170hJ2.c) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C0K2S(new ALambdaS910S0100000_26(this, 516)));
        }
        C1203170hJ2 c1203170hJ22 = (C1203170hJ2) this.a.getValue();
        if (c1203170hJ22 != null && (nextLiveData = c1203170hJ22.b) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C0K2S(new ALambdaS910S0100000_26(this, 517)));
        }
    }
}
