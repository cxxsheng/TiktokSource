package com.ss.android.ugc.aweme.im.test.test_pressure.view.fragment;

import X.C05IY;
import X.C397360FbH;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.test.test_constants.RelationSelectScene;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RelationSelectFragment extends Fragment implements SceneInterface {
    public final RelationSelectScene c;
    public Map<Integer, View> d;
    public final Lazy e;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/test/test_pressure/view/fragment/RelationSelectFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RelationSelectFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.d.clear();
    }

    public RelationSelectFragment(RelationSelectScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.c = scene;
        this.d = new LinkedHashMap();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 332));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((RecyclerView) this.e.getValue()).setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        C05IY c05iy = new C05IY(getActivity(), this.c);
        C397360FbH.LJFF().getClass();
        List listLJ = C397360FbH.LJ("RelationSelectFragment-onViewCreated");
        if (listLJ != null) {
            ((ArrayList) c05iy.c).clear();
            ((ArrayList) c05iy.c).addAll(listLJ);
            c05iy.notifyDataSetChanged();
        }
        ((RecyclerView) this.e.getValue()).setAdapter(c05iy);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1842, viewGroup, false);
    }
}
