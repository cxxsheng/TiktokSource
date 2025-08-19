package com.ss.android.ugc.aweme.discover.model;

import X.C1166820gMP;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ViewedHistorySearchHistoryManager extends NormalSearchHistoryManager {
    public static final ViewedHistorySearchHistoryManager INSTANCE = new ViewedHistorySearchHistoryManager();

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LIZLLL(String str) {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager
    public final String LJIILIIL() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager
    public final void LJIJJ(SearchHistory searchHistory) {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final String getKey() {
        return "recent_viewed_history_v2";
    }

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LJII(String uid, boolean z) {
        String string;
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (!z && !((ArrayList) LIZJ()).isEmpty()) {
            string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1179f1);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1179e4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        EventBusWrapper.post(new C1166820gMP(string));
    }
}
