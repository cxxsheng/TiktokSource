package com.ss.android.ugc.aweme.favorites.ui;

import X.C1340070krq;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS441S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CollectFolderListPermissionSettingFragment extends FavoritesListSubFragment {
    public final C1340070krq L;
    public final Lazy M;
    public WeakReference<PopupWindow> N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f9755O;

    @Override // com.ss.android.ugc.aweme.favorites.ui.FavoritesListSubFragment
    public final void SV() {
    }

    @Override // com.ss.android.ugc.aweme.favorites.ui.FavoritesListSubFragment, X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/CollectFolderListPermissionSettingFragment";
    }

    @Override // com.ss.android.ugc.aweme.favorites.ui.FavoritesListSubFragment, X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CollectFolderListPermissionSettingFragment";
    }

    @Override // com.ss.android.ugc.aweme.favorites.ui.FavoritesListSubFragment, X.C10HT
    public final BaseAdapter<?> IV() {
        return this.L;
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        WV();
    }

    @Override // com.ss.android.ugc.aweme.favorites.ui.FavoritesListSubFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        tryRefreshList();
    }

    public final void WV() {
        PopupWindow popupWindow;
        WeakReference<PopupWindow> weakReference = this.N;
        if (weakReference == null || (popupWindow = weakReference.get()) == null || !popupWindow.isShowing()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
    }

    public CollectFolderListPermissionSettingFragment() {
        super(false);
        this.L = new C1340070krq();
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 224));
        this.f9755O = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(270));
    }

    @Override // com.ss.android.ugc.aweme.favorites.ui.FavoritesListSubFragment
    public final void TV(DmtStatusView.Builder builder) {
        View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d446f, (ViewGroup) null);
        if (builder != null) {
            builder.setEmptyView(viewInflate);
        }
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1340070krq c1340070krq = this.L;
        if ((c1340070krq instanceof C1340070krq) && c1340070krq != null) {
            c1340070krq.E = new ALambdaS939S0100000_2(this, 33);
        }
        C1340070krq c1340070krq2 = this.L;
        if ((c1340070krq2 instanceof C1340070krq) && c1340070krq2 != null) {
            c1340070krq2.F = new ALambdaS912S0100000_28(this, 103);
        }
        String str = "privacy_setting";
        boolean zEquals = TextUtils.equals((String) this.M.getValue(), "privacy_setting");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (!zEquals) {
            str = "public_toast";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_privacy_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.ui.CollectFolderListPermissionSettingFragment", "com.ss.android.ugc.aweme.favorites.ui.CollectFolderListPermissionSettingFragment", "setMobEvent", "(Z)V", "0");
        C1340070krq c1340070krq3 = this.L;
        if ((c1340070krq3 instanceof C1340070krq) && c1340070krq3 != null) {
            c1340070krq3.G = AFLambdaS441S0000000_28.get$arr$(4);
        }
    }

    @Override // com.ss.android.ugc.aweme.favorites.ui.FavoritesListSubFragment, com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener
    public final void Bf(boolean z, IProfileSubTabVisibleListener.VisibleChangeType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        super.Bf(z, changeType);
        WV();
    }

    @Override // com.ss.android.ugc.aweme.favorites.ui.FavoritesListSubFragment, X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2016));
    }
}
