package com.ss.android.ugc.aweme.search.entrance.api;

import X.AbstractC1038750d1q;
import X.C0LMM;
import X.C1B9S;
import X.InterfaceC1056920dV9;
import X.InterfaceC1057950dWo;
import X.InterfaceC374110Ees;
import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.service.SearchEntranceServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SearchEntranceService implements ISearchEntranceService {
    public static final SearchEntranceService INSTANCE = new SearchEntranceService();
    public final /* synthetic */ ISearchEntranceService $$delegate_0;

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> getCommentPageSearchComponent() {
        return this.$$delegate_0.getCommentPageSearchComponent();
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public InterfaceC1056920dV9 getCommentSearchPluginPreloadMonitor() {
        return this.$$delegate_0.getCommentSearchPluginPreloadMonitor();
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public QUIModule getLPPSearchPictureModule() {
        return this.$$delegate_0.getLPPSearchPictureModule();
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public QUIModule getLPPSearchVideoModule() {
        return this.$$delegate_0.getLPPSearchVideoModule();
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public C0LMM getSearchBarViewHolder(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.$$delegate_0.getSearchBarViewHolder(activity);
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public C1B9S getSearchC2VariableCollector() {
        return this.$$delegate_0.getSearchC2VariableCollector();
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public InterfaceC1057950dWo getSearchEntranceAbility() {
        return this.$$delegate_0.getSearchEntranceAbility();
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public InterfaceC1057950dWo getSearchEntranceAbility(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return this.$$delegate_0.getSearchEntranceAbility(lifecycleOwner);
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public Class<?> getSearchEntranceClazz() {
        return this.$$delegate_0.getSearchEntranceClazz();
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public QUIModule getVideoFeedSearchTag(int i) {
        return this.$$delegate_0.getVideoFeedSearchTag(i);
    }

    public SearchEntranceService() {
        ISearchEntranceService iSearchEntranceServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchEntranceService.class, false);
        if (serviceFromMap != null) {
            iSearchEntranceServiceLIZ = (ISearchEntranceService) serviceFromMap;
        } else {
            iSearchEntranceServiceLIZ = SearchEntranceServiceImpl.LIZ();
        }
        this.$$delegate_0 = iSearchEntranceServiceLIZ;
    }
}
