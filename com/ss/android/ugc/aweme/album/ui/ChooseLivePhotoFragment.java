package com.ss.android.ugc.aweme.album.ui;

import X.C0QXV;
import X.C1868270ybm;
import X.C507500JoX;
import X.C526060KdN;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ChooseLivePhotoFragment extends AVMediaChooseBaseFragment {
    public C0QXV A;

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final int FV() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/album/ui/ChooseLivePhotoFragment";
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChooseLivePhotoFragment";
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
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_album_first_frame", AFLambdaS371S0000000_16.get$arr$(63));
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chooseMediaViewModel:");
        sb.append(xV());
        StringBuilderCache.release(sb);
        c1868270ybm.LIZJ();
        ChooseMediaViewModel chooseMediaViewModelXV = xV();
        if (chooseMediaViewModelXV != null && (mutableLiveData = chooseMediaViewModelXV.n) != null) {
            mutableLiveData.observe(this, new C507500JoX(new ALambdaS900S0100000_16(this, 159)));
        }
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final MvImageChooseAdapter uV(AvAlbumModel avAlbumModel) {
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        final Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final int i = avAlbumModel.V2;
        final boolean z = this.d;
        final ArrayList<MyMediaModel> arrayList = this.r;
        final Scene scene = this.u;
        return new MvImageChooseAdapter(contextRequireContext, i, z, arrayList, scene) { // from class: X.0QM3
            @Override // com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter
            public final void LLLLIL() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextRequireContext, i, 2, z, false, arrayList, scene);
                Intrinsics.checkNotNullParameter(contextRequireContext, "context");
                Intrinsics.checkNotNullParameter(arrayList, "selectMediaModel");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final void MV(List<MyMediaModel> list, boolean z) {
        super.MV(list, z);
        CreativeMonitorExperiment.LJII("tool_performance_fetch_album_assets", new ALambdaS489S0200000_16(this, (ChooseLivePhotoFragment) list, (List<MyMediaModel>) 37));
    }
}
