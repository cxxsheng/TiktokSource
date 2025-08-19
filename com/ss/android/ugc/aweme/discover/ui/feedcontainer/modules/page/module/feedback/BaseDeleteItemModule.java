package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feedback;

import X.C0YQR;
import X.C0Z12;
import X.C0ZHL;
import X.C776670URy;
import X.C874120YAt;
import X.C876050YIe;
import X.C888030Ylq;
import X.InterfaceC887610YlA;
import X.InterfaceC887980Yll;
import X.InterfaceC891850Ys0;
import X.InterfaceC896970Z0q;
import Y.AObjectS159S0100000_21;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.mixfeed.helper.deduplication.SearchDeleteItemAdapterHelper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.featurecenter.SearchGeneralCommonFeatureModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.repo.CachalotMixRepoModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS146S1100000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class BaseDeleteItemModule extends BaseModule implements InterfaceC887980Yll {
    public final SearchDeleteItemAdapterHelper d;
    public final Lazy e;
    public boolean f;

    public void I0() {
    }

    public abstract String J0(FeedStructModel feedStructModel);

    public abstract String K0();

    @Override // X.InterfaceC887980Yll
    public final int LLLLLLLLLL() {
        return C0YQR.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        this.d.getClass();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onStop() {
        this.d.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        this.d.LIZJ();
    }

    public BaseDeleteItemModule() {
        SearchDeleteItemAdapterHelper searchDeleteItemAdapterHelper = new SearchDeleteItemAdapterHelper(this);
        this.d = searchDeleteItemAdapterHelper;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 666));
        searchDeleteItemAdapterHelper.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        if (!(!SearchIterationCodeSettings.LIZIZ("double_column_card_delete"))) {
            return;
        }
        this.d.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        this.f = z;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z12) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z12) {
            obj = next;
        }
        C0Z12 c0z12 = (C0Z12) obj;
        if (c0z12 != null) {
            c0z12.LJLLILLLL(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 267));
        }
    }

    @Override // X.InterfaceC887980Yll
    public final void LLLLZIL(Aweme aweme, String str, String str2, String str3, Map map) {
        int i;
        List<FeedStructModel> arrayList;
        Object data;
        int iIntValue;
        C874120YAt c874120YAt;
        Object next;
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        TreeEditApi treeEditApiLLZZ;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        CachalotMixRepoModule cachalotMixRepoModule;
        List<Object> listLJJIIZ;
        C874120YAt c874120YAt2;
        Object next2;
        if ((!SearchIterationCodeSettings.LIZIZ("double_column_card_delete")) && B0() != null && str != null && str.length() != 0) {
            if (!this.f && Intrinsics.areEqual(str3, "jsb")) {
                return;
            }
            SearchDeleteItemAdapterHelper searchDeleteItemAdapterHelper = this.d;
            if (searchDeleteItemAdapterHelper != null) {
                i = searchDeleteItemAdapterHelper.LIZIZ;
            } else {
                i = 0;
            }
            if (i >= C776670URy.LIZ.LIZ()) {
                C888030Ylq.LIZ(3, map, null);
                return;
            }
            InterfaceC887610YlA interfaceC887610YlA = (InterfaceC887610YlA) this.e.getValue();
            if (interfaceC887610YlA == null || (arrayList = interfaceC887610YlA.y(new ALambdaS146S1100000_21(this, str, 0))) == null) {
                arrayList = new ArrayList<>();
            }
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                FeedStructModel feedStructModel = arrayList.get(i2);
                BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                if (businessDataItem != null) {
                    data = businessDataItem.getData();
                } else {
                    data = null;
                }
                Integer indexInFlatList = feedStructModel.getIndexInFlatList();
                if (indexInFlatList != null) {
                    iIntValue = indexInFlatList.intValue();
                } else {
                    iIntValue = 0;
                }
                hashSet.add(Integer.valueOf(iIntValue));
                B0();
                CachalotALog.LJ(K0(), "remove feedStruct");
                InterfaceC887610YlA interfaceC887610YlA2 = (InterfaceC887610YlA) this.e.getValue();
                if ((interfaceC887610YlA2 instanceof CachalotMixRepoModule) && (cachalotMixRepoModule = (CachalotMixRepoModule) interfaceC887610YlA2) != null && (listLJJIIZ = cachalotMixRepoModule.LJJIIZ()) != null) {
                    Iterator<Object> it = listLJJIIZ.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            if (it.next() == data) {
                                break;
                            } else {
                                i3++;
                            }
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    Integer numValueOf = Integer.valueOf(i3);
                    if (numValueOf != null) {
                        int iIntValue2 = numValueOf.intValue();
                        C0ZHL c0zhlB0 = B0();
                        if (c0zhlB0 != null && (c874120YAt2 = c0zhlB0.LIZLLL) != null) {
                            Iterator<T> it2 = c874120YAt2.LIZIZ().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next2 = it2.next();
                                    if (next2 instanceof SearchGeneralCommonFeatureModule) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            if (!(next2 instanceof SearchGeneralCommonFeatureModule)) {
                                next2 = null;
                            }
                            SearchGeneralCommonFeatureModule searchGeneralCommonFeatureModule = (SearchGeneralCommonFeatureModule) next2;
                            if (searchGeneralCommonFeatureModule != null) {
                                searchGeneralCommonFeatureModule.K0(iIntValue2);
                            }
                        }
                    }
                }
                C0ZHL c0zhlB02 = B0();
                if (c0zhlB02 != null && (c874120YAt = c0zhlB02.LIZLLL) != null) {
                    Iterator<T> it3 = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next = it3.next();
                            if (next instanceof InterfaceC891850Ys0) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof InterfaceC891850Ys0)) {
                        next = null;
                    }
                    InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
                    if (interfaceC891850Ys0 != null && (interfaceC896970Z0qA0 = interfaceC891850Ys0.a0()) != null && (treeEditApiLLZZ = interfaceC896970Z0qA0.LLZZ()) != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApiLLZZ.LIZ(feedStructModel)) != null) {
                        flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.remove();
                    }
                }
                this.d.LIZLLL(null);
            }
            I0();
            if (hashSet.size() == 0) {
                C888030Ylq.LIZ(1, map, null);
            } else if (hashSet.size() > 1) {
                C888030Ylq.LIZ(2, map, hashSet);
            } else {
                C888030Ylq.LIZ(0, map, null);
                C876050YIe.LJIIJ(map);
            }
        }
    }
}
