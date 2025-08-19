package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter;

import X.C0K23;
import X.C1200530hEm;
import X.C1202560hI3;
import X.C1203130hIy;
import X.C895680YyB;
import X.C897720Z3n;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.SearchAiShareService;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiSharePresenter extends QFragmentPresenter {
    public SearchAiShareService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSharePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<C1202560hI3> mutableLiveData;
        NextLiveData<Pair<Boolean, String>> nextLiveData;
        C1200530hEm c1200530hEmLIZ = C895680YyB.LIZ(getQContext().activity());
        C1203130hIy c1203130hIyLIZ = C897720Z3n.LIZ(getQContext().activity());
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(this, 585);
        ALambdaS857S0100000_26 aLambdaS857S0100000_262 = new ALambdaS857S0100000_26(this, 586);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.dse);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = new SearchAiShareService(fragmentActivityActivity, aLambdaS857S0100000_26, aLambdaS857S0100000_262, c1200530hEmLIZ, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS551S0200000_26(c1203130hIyLIZ, this, 45));
        if (c1203130hIyLIZ != null && (nextLiveData = c1203130hIyLIZ.c) != null) {
            nextLiveData.observe(getFragment(), new C0K23(new ALambdaS499S0200000_26(this, c1203130hIyLIZ, 50)));
        }
        if (c1200530hEmLIZ != null && (mutableLiveData = c1200530hEmLIZ.a) != null) {
            mutableLiveData.observe(getFragment(), new C0K23(new ALambdaS499S0200000_26(c1200530hEmLIZ, c1203130hIyLIZ, 51)));
        }
    }
}
