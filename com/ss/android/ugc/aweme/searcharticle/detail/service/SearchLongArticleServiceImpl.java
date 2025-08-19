package com.ss.android.ugc.aweme.searcharticle.detail.service;

import X.C098S;
import X.C1068460dnl;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;

/* loaded from: classes18.dex */
public final class SearchLongArticleServiceImpl implements ISearchLongArticleService {
    public static volatile SearchLongArticleServiceImpl LIZ;

    public static SearchLongArticleServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (SearchLongArticleServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SearchLongArticleServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.searcharticle.detail.service.ISearchLongArticleService
    public final void LJLL(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            if (fragmentActivity.isFinishing()) {
                Ensure.ensureNotReachHere("activity is finishing");
                return;
            }
            C1068460dnl c1068460dnl = (C1068460dnl) ViewModelProviders.of(fragmentActivity).get(C1068460dnl.class);
            if (c1068460dnl == null || !C098S.LIZ(c1068460dnl.b.getValue())) {
                return;
            }
            c1068460dnl.c.setValue(Boolean.TRUE);
        }
    }
}
