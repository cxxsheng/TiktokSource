package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.root;

import X.C779760Ubb;
import X.C779770Ubc;
import X.C863560XnT;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.anchor.SearchStrongAnchorComponentModule;
import com.ss.android.ugc.aweme.discover.absettings.SearchCardQuestionnaireSettings;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardMaskModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardQuestionnaireModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardQuestionnaireV2Module;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardRecommendModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardTextInfoContainerModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.presenter.StaggerVideoRootPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class StaggerCardVideoRootModule extends SearchBaseUIModule {
    public final View i;
    public final List<QUIModule> j;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StaggerCardVideoRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new StaggerVideoRootPresenter(this.i);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaggerCardVideoRootModule(View rootView, C863560XnT c863560XnT) {
        super(null, 0, null, null, 15);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.i = rootView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new StaggerCardMaskModule(c863560XnT));
        arrayList.add(new StaggerCardTextInfoContainerModule(c863560XnT));
        arrayList.add(new SearchStrongAnchorComponentModule(null, true, 1));
        arrayList.add(new StaggerCardRecommendModule());
        SettingsManager settingsManager = SettingsManager.getInstance();
        C779760Ubb c779760Ubb = C779770Ubc.LIZ;
        C779760Ubb c779760Ubb2 = (C779760Ubb) settingsManager.getValueSafely("search_card_add_questionnaire_v2", C779760Ubb.class, c779760Ubb);
        if ((c779760Ubb2 != null ? c779760Ubb2 : c779760Ubb).LIZ()) {
            arrayList.add(new StaggerCardQuestionnaireV2Module(UGCMonitor.TYPE_VIDEO));
        }
        if (SearchCardQuestionnaireSettings.LIZ()) {
            arrayList.add(new StaggerCardQuestionnaireModule(UGCMonitor.TYPE_VIDEO));
        }
        this.j = arrayList;
    }
}
