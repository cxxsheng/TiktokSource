package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module;

import X.C2252408lL;
import X.C863560XnT;
import X.C901003Xh;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLargeFontModelAB;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class StaggerCardBottomModule extends SearchBaseUIModule {
    public final List<QUIModule> i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StaggerCardBottomModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new C2252408lL() { // from class: X.0XsB
            /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x0116 A[PHI: r0
              0x0116: PHI (r0v46 java.lang.String) = (r0v32 java.lang.String), (r0v47 java.lang.String) binds: [B:59:0x0114, B:26:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.C2252408lL
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void c0(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
                /*
                    Method dump skipped, instructions count: 336
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C866480XsB.c0(com.ss.android.ugc.aweme.feed.model.Aweme):void");
            }
        });
        return qGroupPresenter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StaggerCardBottomModule(C863560XnT c863560XnT) {
        super(null, R.id.c4n, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 13);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new StaggerCardAvatarModule(c863560XnT));
        arrayList.add(new StaggerCardAuthorNameModule(c863560XnT));
        arrayList.add(new StaggerCardDiggModule());
        this.i = arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        if (SearchLargeFontModelAB.LIZ()) {
            View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d30b0);
            viewLJIIZILJ.setPadding((int) C901003Xh.LIZ(8.0f), (int) C901003Xh.LIZ(8.0f), (int) C901003Xh.LIZ(8.0f), 0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIZILJ, R.id.a_9_res_0x7f0a0cbd);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LinearLayout) {
                ((LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setGravity(16);
            }
            return viewLJIIZILJ;
        }
        View viewLJIIZILJ2 = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d30b0);
        viewLJIIZILJ2.setPadding((int) C901003Xh.LIZ(8.0f), (int) C901003Xh.LIZ(8.0f), (int) C901003Xh.LIZ(8.0f), 0);
        return viewLJIIZILJ2;
    }
}
