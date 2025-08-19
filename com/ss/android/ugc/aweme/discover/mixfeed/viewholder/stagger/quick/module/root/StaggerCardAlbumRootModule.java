package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.root;

import X.C779760Ubb;
import X.C779770Ubc;
import X.C863560XnT;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.anchor.SearchStrongAnchorComponentModule;
import com.ss.android.ugc.aweme.discover.absettings.SearchCardQuestionnaireSettings;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardMaskModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardQuestionnaireModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardQuestionnaireV2Module;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardRecommendModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardTextInfoContainerModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.presenter.StaggerAlbumRootPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class StaggerCardAlbumRootModule extends SearchBaseUIModule {
    public final View i;
    public final List<QUIModule> j;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StaggerCardAlbumRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new StaggerAlbumRootPresenter(this.i));
        final View view = this.i;
        qGroupPresenter2.add(new SearchCardBasePresenter(view) { // from class: X.0Xsg
            {
                Intrinsics.checkNotNullParameter(view, "rootView");
                ViewOnAttachStateChangeListenerC866770Xse viewOnAttachStateChangeListenerC866770Xse = new ViewOnAttachStateChangeListenerC866770Xse(view, new InterfaceC866780Xsf() { // from class: X.0Xt2
                    @Override // X.InterfaceC866780Xsf
                    public final Aweme getAweme() {
                        SearchCardStaggerModel searchCardStaggerModel = this.LIZ.i;
                        if (searchCardStaggerModel != null) {
                            return searchCardStaggerModel.f8617m;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC866780Xsf
                    public final void setAweme(Aweme aweme) {
                        QLiveData<Aweme> qLiveData;
                        Aweme aweme2;
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        SearchCardStaggerModel searchCardStaggerModel = this.LIZ.i;
                        if (searchCardStaggerModel != null) {
                            aweme.setSearchFeedType(Aweme.SEARCH_SOURCE_MIX);
                            C877420YNl.LIZ(aweme).setSearchResultId(aweme.getAid());
                            searchCardStaggerModel.LJI(aweme);
                        }
                        C861150Xja c861150Xja = (C861150Xja) this.LIZ.e.getValue();
                        if (c861150Xja != null && (qLiveData = c861150Xja.b) != null) {
                            SearchCardStaggerModel searchCardStaggerModel2 = this.LIZ.i;
                            if (searchCardStaggerModel2 != null) {
                                aweme2 = searchCardStaggerModel2.f8617m;
                            } else {
                                aweme2 = null;
                            }
                            qLiveData.postValue(aweme2);
                        }
                    }
                });
                viewOnAttachStateChangeListenerC866770Xse.a.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC866770Xse);
            }
        });
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaggerCardAlbumRootModule(View rootView, C863560XnT c863560XnT) {
        super(null, 0, null, null, 15);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.i = rootView;
        ArrayList arrayList = new ArrayList();
        if (c863560XnT != null) {
            c863560XnT.LIZIZ = true;
        }
        arrayList.add(new StaggerCardMaskModule(c863560XnT));
        arrayList.add(new StaggerCardTextInfoContainerModule(c863560XnT));
        arrayList.add(new SearchStrongAnchorComponentModule(null, true, 1));
        arrayList.add(new StaggerCardRecommendModule());
        SettingsManager settingsManager = SettingsManager.getInstance();
        C779760Ubb c779760Ubb = C779770Ubc.LIZ;
        C779760Ubb c779760Ubb2 = (C779760Ubb) settingsManager.getValueSafely("search_card_add_questionnaire_v2", C779760Ubb.class, c779760Ubb);
        if ((c779760Ubb2 != null ? c779760Ubb2 : c779760Ubb).LIZ()) {
            arrayList.add(new StaggerCardQuestionnaireV2Module("Album"));
        }
        if (SearchCardQuestionnaireSettings.LIZ()) {
            arrayList.add(new StaggerCardQuestionnaireModule("Album"));
        }
        this.j = arrayList;
    }
}
