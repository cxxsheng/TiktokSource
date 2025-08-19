package com.ss.android.ugc.aweme.album.ui.fragment;

import X.C0QXV;
import X.C1868270ybm;
import X.C507530Joa;
import X.C526060KdN;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;

/* loaded from: classes9.dex */
public final class ChooseRecommendFragment extends AVMediaChooseBaseFragment {
    public C0QXV A;

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final int FV() {
        return 3;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final boolean SV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/album/ui/fragment/ChooseRecommendFragment";
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChooseRecommendFragment";
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final C0QXV JV() {
        return this.A;
    }

    public final void WV() {
        if (getActivity() != null && !this.q) {
            EV();
        }
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final void CV() {
        MutableLiveData<C526060KdN> mutableLiveData;
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_album_first_frame", AFLambdaS371S0000000_16.get$arr$(67));
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chooseMediaViewModel:");
        sb.append(xV());
        StringBuilderCache.release(sb);
        c1868270ybm.LIZJ();
        ChooseMediaViewModel chooseMediaViewModelXV = xV();
        if (chooseMediaViewModelXV != null && (mutableLiveData = chooseMediaViewModelXV.o) != null) {
            mutableLiveData.observe(this, new C507530Joa(new ALambdaS900S0100000_16(this, 168)));
        }
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final void MV(List<MyMediaModel> list, boolean z) {
        super.MV(list, z);
        CreativeMonitorExperiment.LJII("tool_performance_fetch_album_assets", new ALambdaS489S0200000_16(this, (ChooseRecommendFragment) list, (List<MyMediaModel>) 40));
    }
}
