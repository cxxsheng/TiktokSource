package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module;

import X.C863560XnT;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.discover.absettings.SearchDoubleColumnCardAddCreateTime;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.presenter.StaggerCardTextInfoContainerPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class StaggerCardTextInfoContainerModule extends SearchBaseUIModule {
    public static final int j;
    public final List<QUIModule> i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StaggerCardTextInfoContainerModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new StaggerCardTextInfoContainerPresenter());
        return qGroupPresenter2;
    }

    static {
        int i;
        if (SearchDoubleColumnCardAddCreateTime.INSTANCE.isEnable()) {
            i = 8;
        } else {
            i = 0;
        }
        j = i + 80;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StaggerCardTextInfoContainerModule(C863560XnT c863560XnT) {
        super(null, R.id.c50, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 13);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new StaggerCardBottomModule(c863560XnT));
        this.i = arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d30b1);
    }
}
