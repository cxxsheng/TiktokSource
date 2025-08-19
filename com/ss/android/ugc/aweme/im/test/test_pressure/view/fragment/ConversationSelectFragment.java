package com.ss.android.ugc.aweme.im.test.test_pressure.view.fragment;

import X.C1019450cWi;
import X.C1835430xko;
import X.C1838770xqC;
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
import com.ss.android.ugc.aweme.im.test.test_constants.ConversationSelectScene;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ConversationSelectFragment extends Fragment implements SceneInterface {
    public final ConversationSelectScene c;
    public Map<Integer, View> d;
    public final Lazy e;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/test/test_pressure/view/fragment/ConversationSelectFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ConversationSelectFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.d.clear();
    }

    public ConversationSelectFragment(ConversationSelectScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.c = scene;
        this.d = new LinkedHashMap();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 418));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((RecyclerView) this.e.getValue()).setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        C1019450cWi c1019450cWi = new C1019450cWi(getActivity(), this.c);
        C1835430xko c1835430xko = C1838770xqC.LIZ;
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) C1838770xqC.LIZLLL());
        if (mutableList != null) {
            ((ArrayList) c1019450cWi.c).clear();
            ((ArrayList) c1019450cWi.c).addAll(mutableList);
            c1019450cWi.notifyDataSetChanged();
        }
        ((RecyclerView) this.e.getValue()).setAdapter(c1019450cWi);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1804, viewGroup, false);
    }
}
