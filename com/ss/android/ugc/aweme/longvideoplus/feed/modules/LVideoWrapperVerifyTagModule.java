package com.ss.android.ugc.aweme.longvideoplus.feed.modules;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService;
import com.ss.android.ugc.aweme.enterprise.verifytag.EnterpriseVerifyTagModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LVideoWrapperVerifyTagModule extends QUIModule {
    public final Lazy a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LVideoWrapperVerifyTagModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    public LVideoWrapperVerifyTagModule() {
        super(R.id.p_8);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 919));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) this.a.getValue(), R.id.p_9);
        IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
        Intrinsics.checkNotNull(viewStub);
        EnterpriseVerifyTagModule enterpriseVerifyTagModuleLJJJJJL = iEnterpriseServiceLJJJJLL.LJJJJJL(viewStub);
        if (enterpriseVerifyTagModuleLJJJJJL == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.arrayListOf(enterpriseVerifyTagModuleLJJJJJL);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = (View) this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(view, "<get-rootView>(...)");
        return view;
    }
}
