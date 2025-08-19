package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.component;

import Y.ACListenerS73S0100000_36;
import Y.AObjectS173S0100000_36;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.components.common.ViewStubComponent;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SessionsManageComponent extends ViewStubComponent {
    public final boolean k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f10719m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.ViewStubComponent
    public final void LJIJI() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.ViewStubComponent, com.ss.android.ugc.aweme.im.sdk.components.common.VisibleComponent, X.AbstractC1719350uja, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.ViewStubComponent
    public final Integer LJIJJ() {
        return Integer.valueOf(R.layout.__res_0x7f0d1b13);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onCreate() {
        super.onCreate();
        setVisibility(0, true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.ViewStubComponent
    public final void LJIJJLI(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        SessionManagerTagSelectComponent sessionManagerTagSelectComponent = (SessionManagerTagSelectComponent) this.o.getValue();
        if (sessionManagerTagSelectComponent != null) {
            sessionManagerTagSelectComponent.setVisibility(8, true);
            sessionManagerTagSelectComponent.LJIJJLI(false);
        }
        ((PrivateSessionsManageLiveDatas) this.n.getValue()).LIZ().observe(this, new AObjectS173S0100000_36(this, 38));
        RecyclerView recyclerView = (RecyclerView) LJIILIIL(R.id.dg7);
        if (recyclerView != null) {
            LJIIL(new FilteredChatListComponent(recyclerView, (PrivateSessionsManageLiveDatas) this.n.getValue(), this.k, this.l, this.f10719m));
        }
        View view = (View) this.q.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS73S0100000_36(this, 45));
        }
    }

    public SessionsManageComponent(boolean z, String enterFrom, String pageEntrance) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(pageEntrance, "pageEntrance");
        this.k = z;
        this.l = enterFrom;
        this.f10719m = pageEntrance;
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(542));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 509));
    }
}
