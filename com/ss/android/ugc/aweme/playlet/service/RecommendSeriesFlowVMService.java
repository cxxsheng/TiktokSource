package com.ss.android.ugc.aweme.playlet.service;

import X.C1695010u6K;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class RecommendSeriesFlowVMService implements IRecommondSeriesFlowVMService {
    public static volatile RecommendSeriesFlowVMService LIZ;

    public static RecommendSeriesFlowVMService LJIIIZ() {
        if (LIZ == null) {
            synchronized (RecommendSeriesFlowVMService.class) {
                if (LIZ == null) {
                    LIZ = new RecommendSeriesFlowVMService();
                }
            }
        }
        return LIZ;
    }

    public static IRecommondSeriesFlowVMService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRecommondSeriesFlowVMService.class, false);
        if (serviceFromMap != null) {
            return (IRecommondSeriesFlowVMService) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService
    public final ViewModel LIZIZ(Fragment fragment) {
        if (fragment == null || fragment.getActivity() == null) {
            return null;
        }
        return ViewModelProviders.of(fragment).get(C1695010u6K.class);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService
    public final boolean LJII(ViewModel viewModel) {
        C1695010u6K c1695010u6K;
        MutableLiveData<Boolean> mutableLiveData;
        if (viewModel instanceof C1695010u6K) {
            c1695010u6K = (C1695010u6K) viewModel;
        } else {
            c1695010u6K = null;
        }
        if (c1695010u6K == null || (mutableLiveData = c1695010u6K.b) == null) {
            return false;
        }
        return Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService
    public final String LIZ(String str, ViewModel viewModel) {
        C1695010u6K c1695010u6K;
        SeriesFlowVM seriesFlowVM;
        SeriesFlowVM seriesFlowVM2;
        if (!(viewModel instanceof C1695010u6K) || (c1695010u6K = (C1695010u6K) viewModel) == null || (seriesFlowVM = c1695010u6K.a) == null || !Intrinsics.areEqual(seriesFlowVM.Ll1(), str) || (seriesFlowVM2 = c1695010u6K.a) == null) {
            return null;
        }
        return seriesFlowVM2.x;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService
    public final String LJ(String str, ViewModel viewModel) {
        C1695010u6K c1695010u6K;
        SeriesFlowVM seriesFlowVM;
        SeriesFlowVM seriesFlowVM2;
        if (!(viewModel instanceof C1695010u6K) || (c1695010u6K = (C1695010u6K) viewModel) == null || (seriesFlowVM = c1695010u6K.a) == null || !Intrinsics.areEqual(seriesFlowVM.Ll1(), str) || (seriesFlowVM2 = c1695010u6K.a) == null) {
            return null;
        }
        return seriesFlowVM2.y;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService
    public final void LJI(ViewModel viewModel, boolean z) {
        C1695010u6K c1695010u6K;
        MutableLiveData<Boolean> mutableLiveData;
        if ((viewModel instanceof C1695010u6K) && (c1695010u6K = (C1695010u6K) viewModel) != null && (mutableLiveData = c1695010u6K.b) != null) {
            mutableLiveData.postValue(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService
    public final Long LIZJ(String str, ViewModel viewModel) {
        C1695010u6K c1695010u6K;
        SeriesFlowVM seriesFlowVM;
        SeriesFlowVM seriesFlowVM2;
        if (!(viewModel instanceof C1695010u6K) || (c1695010u6K = (C1695010u6K) viewModel) == null || (seriesFlowVM = c1695010u6K.a) == null || !Intrinsics.areEqual(seriesFlowVM.Ll1(), str) || (seriesFlowVM2 = c1695010u6K.a) == null) {
            return null;
        }
        return Long.valueOf(seriesFlowVM2.F);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService
    public final Integer LIZLLL(String str, ViewModel viewModel) {
        C1695010u6K c1695010u6K;
        SeriesFlowVM seriesFlowVM;
        SeriesFlowVM seriesFlowVM2;
        if (!(viewModel instanceof C1695010u6K) || (c1695010u6K = (C1695010u6K) viewModel) == null || (seriesFlowVM = c1695010u6K.a) == null || !Intrinsics.areEqual(seriesFlowVM.Ll1(), str) || (seriesFlowVM2 = c1695010u6K.a) == null) {
            return null;
        }
        return Integer.valueOf(seriesFlowVM2.G);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService
    public final String LJFF(String str, ViewModel viewModel) {
        C1695010u6K c1695010u6K;
        SeriesFlowVM seriesFlowVM;
        Long lValueOf = null;
        if (!(viewModel instanceof C1695010u6K) || (c1695010u6K = (C1695010u6K) viewModel) == null || (seriesFlowVM = c1695010u6K.a) == null || !Intrinsics.areEqual(seriesFlowVM.Ll1(), str)) {
            return null;
        }
        SeriesFlowVM seriesFlowVM2 = c1695010u6K.a;
        if (seriesFlowVM2 != null) {
            lValueOf = Long.valueOf(seriesFlowVM2.Jl1());
        }
        return String.valueOf(lValueOf);
    }
}
