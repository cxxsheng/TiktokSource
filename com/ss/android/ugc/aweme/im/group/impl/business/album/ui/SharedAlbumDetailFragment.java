package com.ss.android.ugc.aweme.im.group.impl.business.album.ui;

import X.AbstractC397400FbL;
import X.C0LTG;
import X.C0LZH;
import X.C550810LcC;
import X.C555380LjZ;
import X.InterfaceC549900Laj;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.album.ui.SharedAlbumDetailFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.album.vm.SharedAlbumDetailFragmentVM;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharedAlbumDetailFragment extends AbstractC397400FbL implements InterfaceC549900Laj {
    public static final /* synthetic */ int q = 0;
    public ImTextTitleBar g;
    public DmtStatusView h;
    public RecyclerView j;

    /* renamed from: m, reason: collision with root package name */
    public DoubleBallSwipeRefreshLayout f10604m;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 477));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(274));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 174));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 479));
    public final C0LTG p = new C0LZH() { // from class: X.0LTG
        @Override // X.C0LZH
        public final Context getContext() {
            Context contextRequireContext = this.LIZ.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            return contextRequireContext;
        }

        @Override // X.C0LZH
        public final SharedAlbumDetailFragmentVM LIZ() {
            SharedAlbumDetailFragment fragment = this.LIZ;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            if (fragment.isAdded()) {
                return (SharedAlbumDetailFragmentVM) ViewModelProviders.of(fragment).get(SharedAlbumDetailFragmentVM.class);
            }
            return null;
        }
    };

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_shared_album";
    }

    @Override // X.AbstractC397400FbL, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/album/ui/SharedAlbumDetailFragment";
    }

    @Override // X.AbstractC397400FbL, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SharedAlbumDetailFragment";
    }

    @Override // X.InterfaceC549900Laj
    public final String q7() {
        return "chat_pics_and_videos";
    }

    public final C555380LjZ JV() {
        return (C555380LjZ) this.k.getValue();
    }

    public final C550810LcC KV() {
        return (C550810LcC) this.o.getValue();
    }

    public final SharedAlbumDetailFragmentVM MV() {
        return (SharedAlbumDetailFragmentVM) this.n.getValue();
    }

    @Override // X.InterfaceC549900Laj
    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SharedAlbumDetailFragmentVM sharedAlbumDetailFragmentVMMV = MV();
        if (sharedAlbumDetailFragmentVMMV != null) {
            sharedAlbumDetailFragmentVMMV.b = enterFrom;
        }
    }

    @Override // X.InterfaceC549900Laj
    public final void setEnterMethod(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        SharedAlbumDetailFragmentVM sharedAlbumDetailFragmentVMMV = MV();
        if (sharedAlbumDetailFragmentVMMV != null) {
            sharedAlbumDetailFragmentVMMV.c = enterMethod;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01fd  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r13, android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.album.ui.SharedAlbumDetailFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1821, viewGroup, false);
    }
}
