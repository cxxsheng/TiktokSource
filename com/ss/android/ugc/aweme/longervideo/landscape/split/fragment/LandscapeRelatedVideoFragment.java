package com.ss.android.ugc.aweme.longervideo.landscape.split.fragment;

import X.C2296408sR;
import X.C2375909Co;
import X.InterfaceC2376009Cp;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.split.module.SplitRelatedRootModule;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes45.dex */
public final class LandscapeRelatedVideoFragment extends AmeBaseFragment {
    public LandscapeFeedItem d;
    public boolean g;
    public InterfaceC2376009Cp h;
    public final QUIManager c = new QUIManager();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 434));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 433));

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/longervideo/landscape/split/fragment/LandscapeRelatedVideoFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LandscapeRelatedVideoFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        super.onDestroyView();
        if (this.g) {
            this.g = false;
            this.c.unbind(SplitRelatedRootModule.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context context = getContext();
        if (context != null) {
            this.c.init(new SplitRelatedRootModule(), context, this);
        }
    }

    public final void qE(LandscapeFeedItem landscapeFeedItem) {
        String aid;
        Aweme aweme;
        if (landscapeFeedItem == null) {
            return;
        }
        LandscapeFeedItem landscapeFeedItem2 = this.d;
        if (landscapeFeedItem2 == null) {
            this.d = landscapeFeedItem;
            return;
        }
        if (!Intrinsics.areEqual(landscapeFeedItem2, landscapeFeedItem)) {
            LandscapeFeedItem landscapeFeedItem3 = this.d;
            String aid2 = null;
            if (landscapeFeedItem3 != null && (aweme = landscapeFeedItem3.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = landscapeFeedItem.getAweme();
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (!Intrinsics.areEqual(aid, aid2)) {
                this.d = landscapeFeedItem;
                this.c.unbind(SplitRelatedRootModule.class);
                this.c.bind(SplitRelatedRootModule.class, this.d);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C2296408sR c2296408sR = (C2296408sR) this.e.getValue();
        LandscapeActivityVM landscapeActivityVM = (LandscapeActivityVM) this.f.getValue();
        if (landscapeActivityVM == null || (str = landscapeActivityVM.g1) == null) {
            str = "";
        }
        c2296408sR.getClass();
        c2296408sR.b = str;
        this.c.bind(SplitRelatedRootModule.class, this.d);
        ((C2296408sR) this.e.getValue()).a.observe(this, new C2375909Co(new ALambdaS888S0100000_4(this, 529)));
        this.g = true;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return this.c.rootView();
    }
}
