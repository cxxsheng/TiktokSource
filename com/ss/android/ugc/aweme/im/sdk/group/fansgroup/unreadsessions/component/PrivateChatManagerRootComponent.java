package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.component;

import X.AbstractC1719310ujW;
import X.AbstractC540800L2t;
import X.C06SA;
import X.C1835600xl5;
import X.C1835910xla;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PrivateChatManagerRootComponent extends AbstractC540800L2t<C1835600xl5> {
    public final boolean i;
    public final String j;
    public final String k;
    public final C06SA l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10717m;

    @Override // X.AbstractC540800L2t, com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent
    public final AbstractC1719310ujW LJIJI() {
        return new AbstractC1719310ujW() { // from class: X.0xl5
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
        LJIIL(new SessionsManageComponent(this.i, this.j, this.k));
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) this.f10717m.getValue();
        if (imTextTitleBar != null) {
            LJIIL(new C1835910xla(imTextTitleBar, this.l));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PrivateChatManagerRootComponent(Fragment fragment, boolean z, String enterFrom, String pageEntrance, C06SA c06sa) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(pageEntrance, "pageEntrance");
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        super(fragmentActivityRequireActivity);
        this.i = z;
        this.j = enterFrom;
        this.k = pageEntrance;
        this.l = c06sa;
        this.f10717m = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, BuildConfig.VERSION_CODE));
    }
}
