package com.ss.android.ugc.aweme.search.entrance.api;

import X.AbstractC1038750d1q;
import X.C0LMM;
import X.C1B9S;
import X.InterfaceC1056920dV9;
import X.InterfaceC1057950dWo;
import X.InterfaceC374110Ees;
import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;

/* loaded from: classes18.dex */
public interface ISearchEntranceService {
    AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> getCommentPageSearchComponent();

    InterfaceC1056920dV9 getCommentSearchPluginPreloadMonitor();

    QUIModule getLPPSearchPictureModule();

    QUIModule getLPPSearchVideoModule();

    C0LMM getSearchBarViewHolder(Activity activity);

    C1B9S getSearchC2VariableCollector();

    InterfaceC1057950dWo getSearchEntranceAbility();

    InterfaceC1057950dWo getSearchEntranceAbility(LifecycleOwner lifecycleOwner);

    Class<?> getSearchEntranceClazz();

    QUIModule getVideoFeedSearchTag(int i);
}
