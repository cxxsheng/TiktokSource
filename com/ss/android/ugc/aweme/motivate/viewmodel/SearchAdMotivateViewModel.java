package com.ss.android.ugc.aweme.motivate.viewmodel;

import X.AbstractC2269701Dlt;
import X.C2269691Dls;
import X.C2269751Dly;
import X.C348501Gu;
import X.InterfaceC2269741Dlx;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchMotivateService;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.motivate.manager.SearchMotivateServiceImpl;
import com.ss.android.ugc.aweme.service.IGeneralSearchDataService;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes46.dex */
public final class SearchAdMotivateViewModel extends ViewModel {
    public final MutableStateFlow<AbstractC2269701Dlt> a;
    public final StateFlow<AbstractC2269701Dlt> b;
    public final String c;
    public final int d;
    public final C2269751Dly e;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        ISearchMotivateService iSearchMotivateServiceLIZJ;
        super.onCleared();
        LuckyDogSDK.stopTaskTimer(this.c);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchMotivateService.class, false);
        if (serviceFromMap != null) {
            iSearchMotivateServiceLIZJ = (ISearchMotivateService) serviceFromMap;
        } else {
            iSearchMotivateServiceLIZJ = SearchMotivateServiceImpl.LIZJ();
        }
        iSearchMotivateServiceLIZJ.LIZ(null);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1Dly] */
    public SearchAdMotivateViewModel() {
        MutableStateFlow<AbstractC2269701Dlt> MutableStateFlow = StateFlowKt.MutableStateFlow(new AbstractC2269701Dlt() { // from class: X.1Dlu
            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof C2269711Dlu);
            }

            public final int hashCode() {
                return 1485356713;
            }

            public final String toString() {
                return "Empty";
            }
        });
        this.a = MutableStateFlow;
        this.b = FlowKt.asStateFlow(MutableStateFlow);
        this.c = "lite_search_incentive";
        this.d = 30;
        this.e = new InterfaceC2269741Dlx() { // from class: X.1Dly
            @Override // X.InterfaceC2269741Dlx
            public final void LIZ(String aid) {
                List<Aweme> items;
                Intrinsics.checkNotNullParameter(aid, "aid");
                MutableStateFlow<AbstractC2269701Dlt> mutableStateFlow = this.LIZ.a;
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                String cacheKey = ((ISearchMotivateService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ISearchMotivateService.class))).getCacheKey();
                ServiceManager serviceManager2 = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
                BatchDetailList batchDetailListLIZIZ = ((IGeneralSearchDataService) ServiceManagerExt.getOrDowngrade(serviceManager2, Reflection.getOrCreateKotlinClass(IGeneralSearchDataService.class))).LIZIZ(cacheKey);
                int i = 0;
                if (batchDetailListLIZIZ != null && (items = batchDetailListLIZIZ.getItems()) != null) {
                    Iterator<Aweme> it = items.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (Intrinsics.areEqual(it.next().getAid(), aid)) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                }
                mutableStateFlow.setValue(new C2269681Dlr(new C08D9(aid, i)));
            }
        };
    }

    public final void Yk1(AbstractC2269701Dlt state) {
        Intrinsics.checkNotNullParameter(state, "state");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain(), null, new SearchAdMotivateViewModel$refreshState$1(this, state, null), 2, null);
    }

    public final void Zk1(FrameLayout layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        LuckyDogSDK.showTimerTaskPendant(this.c, layout, null, 0);
        LuckyDogSDK.startTaskTimer(this.c, this.d);
        this.a.setValue(new C2269691Dls(new C348501Gu(1, 0L)));
    }
}
