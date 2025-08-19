package com.ss.android.ugc.aweme.album.ui.fragment;

import X.C0QXV;
import X.C507540Job;
import X.C526060KdN;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.settings.AlbumLazyTabOpti;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;

/* loaded from: classes9.dex */
public final class ChooseVideoFragment extends AVMediaChooseBaseFragment {
    public C0QXV A;

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final int FV() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/album/ui/fragment/ChooseVideoFragment";
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChooseVideoFragment";
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final C0QXV JV() {
        return this.A;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final boolean SV() {
        if ((((Number) AlbumLazyTabOpti.LIZ.getValue()).intValue() & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final void CV() {
        MutableLiveData<C526060KdN> mutableLiveData;
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_album_first_frame", AFLambdaS371S0000000_16.get$arr$(68));
        ChooseMediaViewModel chooseMediaViewModelXV = xV();
        if (chooseMediaViewModelXV != null && (mutableLiveData = chooseMediaViewModelXV.l) != null) {
            mutableLiveData.observe(this, new C507540Job(new ALambdaS900S0100000_16(this, 169)));
        }
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final void MV(List<MyMediaModel> list, boolean z) {
        super.MV(list, z);
        CreativeMonitorExperiment.LJII("tool_performance_fetch_album_assets", new ALambdaS489S0200000_16(this, (ChooseVideoFragment) list, (List<MyMediaModel>) 41));
    }
}
