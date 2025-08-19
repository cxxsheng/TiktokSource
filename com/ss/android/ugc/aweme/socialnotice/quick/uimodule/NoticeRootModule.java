package com.ss.android.ugc.aweme.socialnotice.quick.uimodule;

import X.C1387030m5a;
import X.C2241141Cgv;
import X.C2241431ChO;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.uimodule.header.NoticeHeaderModule;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeRootVM;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class NoticeRootModule extends QUIModule {
    public final boolean a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "NoticeRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new BaseNoticePresenter<NoticeRootVM>() { // from class: X.0m9V
            @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
            public final void W(C2241141Cgv nContext) {
                Intrinsics.checkNotNullParameter(nContext, "nContext");
                if (IMProxy.get().getExperimentService().LLIIII()) {
                    int iLLFZ = IMProxy.get().getExperimentService().LLFZ();
                    View viewViewNullable = getQuery().find(R.id.scw).viewNullable();
                    if (viewViewNullable != null) {
                        viewViewNullable.setBackgroundColor(iLLFZ);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.mutableListOf(new NoticeHeaderModule(), new NoticeContentModule());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof C2241141Cgv) {
            boolean z = false;
            if (!this.a) {
                return 0;
            }
            C2241141Cgv c2241141Cgv = (C2241141Cgv) qModel;
            if (C2241431ChO.LJII(c2241141Cgv) || C2241431ChO.LJIIIIZZ(c2241141Cgv)) {
                z = true;
            }
            return C1387030m5a.LIZ(z);
        }
        return 8;
    }

    public NoticeRootModule(boolean z, int i) {
        super(i);
        this.a = z;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d04f2, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            return new View(context);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
