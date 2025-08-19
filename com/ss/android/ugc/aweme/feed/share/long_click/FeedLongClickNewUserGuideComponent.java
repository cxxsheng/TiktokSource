package com.ss.android.ugc.aweme.feed.share.long_click;

import X.C1043940dAD;
import X.C1298190jmI;
import X.C2002107m4;
import X.C854103Fg;
import X.InterfaceC1659530tB6;
import X.InterfaceC2137908Ja;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes24.dex */
public final class FeedLongClickNewUserGuideComponent extends AbsFeedComponent {
    public static final Lazy<Keva> k = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(302));
    public DuxPopover j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedLongClickNewUserGuideComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedLongClickNewUserGuideComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Subscribe
    public final void onCommentDialogEvent(C1043940dAD event) {
        DuxPopover duxPopover;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 1 && (duxPopover = this.j) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        Fragment fragment = getFragment();
        if (fragment != null) {
            C2002107m4.Yk1(fragment.getActivity(), fragment, new InterfaceC2137908Ja() { // from class: X.0mQz
                @Override // X.InterfaceC2137908Ja
                public final void Uj(Aweme aweme) {
                    DuxPopover duxPopover = this.a.j;
                    if (duxPopover != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null) {
            ((C1298190jmI) ViewModelProviders.of(LJJLIIJ()).get(C1298190jmI.class)).a.observe(fragment, new C854103Fg(new ALambdaS913S0100000_29(this, 337)));
        }
    }
}
