package com.ss.android.ugc.aweme.album.ui.fragment;

import X.C0QXV;
import X.C507520JoZ;
import X.C526060KdN;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.settings.AlbumLazyTabOpti;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;

/* loaded from: classes9.dex */
public class ChoosePhotoFragment extends AVMediaChooseBaseFragment {
    public C0QXV A;

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final int FV() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/album/ui/fragment/ChoosePhotoFragment";
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChoosePhotoFragment";
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final C0QXV JV() {
        return this.A;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final boolean SV() {
        if ((((Number) AlbumLazyTabOpti.LIZ.getValue()).intValue() & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final void CV() {
        ChooseMediaViewModel chooseMediaViewModelXV;
        MutableLiveData<C526060KdN> mutableLiveData;
        MutableLiveData<C526060KdN> mutableLiveData2;
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_album_first_frame", AFLambdaS371S0000000_16.get$arr$(66));
        ChooseMediaViewModel chooseMediaViewModelXV2 = xV();
        if (chooseMediaViewModelXV2 != null && (mutableLiveData2 = chooseMediaViewModelXV2.f8571m) != null) {
            mutableLiveData2.observe(this, new C507520JoZ(new ALambdaS900S0100000_16(this, 166)));
        }
        AvAlbumModel avAlbumModelWV = wV();
        if (avAlbumModelWV != null) {
            Lazy lazy = AlbumExtensionKt.LIZ;
            if (avAlbumModelWV.x && (chooseMediaViewModelXV = xV()) != null && (mutableLiveData = chooseMediaViewModelXV.n) != null) {
                mutableLiveData.observe(this, new C507520JoZ(new ALambdaS900S0100000_16(this, 167)));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final void MV(List<MyMediaModel> list, boolean z) {
        super.MV(list, z);
        CreativeMonitorExperiment.LJII("tool_performance_fetch_album_assets", new ALambdaS489S0200000_16(this, (ChoosePhotoFragment) list, (List<MyMediaModel>) 39));
    }
}
