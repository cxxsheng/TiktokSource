package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common;

import X.InterfaceC2263131DbI;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.AbsPostTabComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PostTabProfileShareComponent extends AbsPostTabComponent implements InterfaceC2263131DbI {
    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabProfileShareComponent";
    }

    @Override // X.InterfaceC2263131DbI
    public final ArrayList<Aweme> b() {
        List<T> list;
        PostAwemeAdapter postAwemeAdapterLJIILIIL = LJIILIIL();
        if (postAwemeAdapterLJIILIIL != null && (list = postAwemeAdapterLJIILIIL.mItems) != 0 && list.size() >= 3) {
            ArrayList<Aweme> arrayList = new ArrayList<>();
            PostAwemeAdapter postAwemeAdapterLJIILIIL2 = LJIILIIL();
            Intrinsics.checkNotNull(postAwemeAdapterLJIILIIL2);
            for (T t2 : postAwemeAdapterLJIILIIL2.mItems) {
                if (PrivacyPermissionService.LIZIZ.LJFF(t2)) {
                    arrayList.add(t2);
                    if (arrayList.size() >= 3) {
                        break;
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    @Override // X.InterfaceC2263131DbI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void BK0(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r8) {
        /*
            r7 = this;
            androidx.fragment.app.FragmentActivity r5 = r7.LIZLLL()
            androidx.fragment.app.Fragment r0 = r7.b
            r6 = 0
            if (r0 == 0) goto L68
            boolean r0 = r0.isAdded()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L11:
            boolean r0 = X.C098S.LIZIZ(r0)
            if (r0 == 0) goto L81
            if (r5 == 0) goto L81
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r5)
            java.lang.Class<com.ss.android.ugc.aweme.profile.model.ProfileShareAwemeListViewModel> r0 = com.ss.android.ugc.aweme.profile.model.ProfileShareAwemeListViewModel.class
            androidx.lifecycle.ViewModel r4 = r1.get(r0)
            com.ss.android.ugc.aweme.profile.model.ProfileShareAwemeListViewModel r4 = (com.ss.android.ugc.aweme.profile.model.ProfileShareAwemeListViewModel) r4
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r0 = "share_user_profile_setting"
            r1 = 1
            int r0 = r2.getIntValue(r0, r1)
            r3 = 0
            if (r0 != r1) goto L75
            if (r8 != 0) goto L3a
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>> r0 = r4.awemeListLiveData
            r0.removeObservers(r5)
        L3a:
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>> r0 = r4.awemeListLiveData
            r0.setValue(r8)
            if (r8 == 0) goto L77
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r8, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r8.iterator()
        L50:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L6a
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto L66
            java.lang.String r0 = r0.getAid()
        L62:
            r2.add(r0)
            goto L50
        L66:
            r0 = r6
            goto L62
        L68:
            r0 = r6
            goto L11
        L6a:
            java.lang.String[] r0 = new java.lang.String[r3]
            java.lang.Object[] r0 = r2.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            r4.awemeAidList = r0
            goto L7c
        L75:
            if (r8 != 0) goto L7c
        L77:
            com.ss.android.ugc.aweme.profile.util.UnPeekLiveData<java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>> r0 = r4.awemePostListLiveEvent
            r0.removeObservers(r5)
        L7c:
            com.ss.android.ugc.aweme.profile.util.UnPeekLiveData<java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>> r0 = r4.awemePostListLiveEvent
            r0.setValue(r8)
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabProfileShareComponent.BK0(java.util.List):void");
    }
}
