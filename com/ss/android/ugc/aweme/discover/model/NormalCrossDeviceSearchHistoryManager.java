package com.ss.android.ugc.aweme.discover.model;

import X.C1168050gOO;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import com.ss.android.ugc.aweme.discover.settings.SearchIntermediateContainerSettingsHistory;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class NormalCrossDeviceSearchHistoryManager extends AbsCrossDeviceSearchHistoryManager {
    public static final NormalCrossDeviceSearchHistoryManager INSTANCE = new NormalCrossDeviceSearchHistoryManager();

    @Override // com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager
    public final String LJIJJLI() {
        return "NormalCrossDeviceSearchHistoryManager";
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final String getKey() {
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LIZ() {
        NormalSearchHistoryManager.LJIIZILJ().getClass();
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LJ() {
        NormalSearchHistoryManager.LJIIZILJ().getClass();
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LJIIIIZZ() {
        NormalSearchHistoryManager.LJIIZILJ().LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LJIIIZ() {
        NormalSearchHistoryManager.LJIIZILJ().LJIIIZ();
        super.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager
    public final List<String> LJIJ() {
        C1168050gOO.LIZ.getClass();
        IntermediateSettingsHistory intermediateSettingsHistory = SearchIntermediateContainerSettingsHistory.LIZJ;
        if (intermediateSettingsHistory != null) {
            return intermediateSettingsHistory.LIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LIZLLL(String str) {
        NormalSearchHistoryManager.LJIIZILJ().LIZLLL(str);
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LIZIZ(SearchHistory searchHistory) {
        NormalSearchHistoryManager.LJIIZILJ().LIZIZ(searchHistory);
        super.LIZIZ(searchHistory);
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LJI(SearchHistory searchHistory) {
        NormalSearchHistoryManager.LJIIZILJ().LJI(searchHistory);
        super.LJI(searchHistory);
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final List<SearchHistory> LJIIJJI(int i) {
        List<SearchHistory> listLJIIJJI = NormalSearchHistoryManager.LJIIZILJ().LJIIJJI(i);
        Intrinsics.checkNotNullExpressionValue(listLJIIJJI, "getSearchHistoryByType(...)");
        return listLJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LJII(String userId, boolean z) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        NormalSearchHistoryManager.LJIIZILJ().LJII(userId, z);
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager, com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        NormalSearchHistoryManager.LJIIZILJ().onAccountResult(i, z, i2, user);
        super.onAccountResult(i, z, i2, user);
    }
}
