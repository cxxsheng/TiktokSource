package com.ss.android.ugc.aweme.feed.older_guide;

import X.C1008700cFN;
import X.C1077540e2P;
import X.C1968807gh;
import X.InterfaceC1659530tB6;
import Y.AObjectS184S0100000_49;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes46.dex */
public final class OlderGuideFeedComponent extends AbsFeedComponent {
    public DialogShowingManager j;
    public C1077540e2P k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public long f9919m;
    public int n;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "OlderGuideFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    public final boolean LJJZ() {
        C1077540e2P c1077540e2P = this.k;
        if (c1077540e2P == null) {
            return false;
        }
        Boolean value = c1077540e2P.c.getValue();
        Boolean value2 = c1077540e2P.d.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool) && !Intrinsics.areEqual(value2, bool)) {
            return true;
        }
        OlderGuideManager olderGuideManager = OlderGuideManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("duringCommentGuide: ");
        sb.append(value);
        sb.append(", duringShareGuide: ");
        sb.append(value2);
        OlderGuideManager.LJIIIZ(olderGuideManager, StringBuilderCache.release(sb));
        return false;
    }

    public final ViewGroup LJLIL() {
        View view;
        Fragment fragment = getFragment();
        if (fragment != null && (view = fragment.getView()) != null) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ij2);
            if (viewGroup == null) {
                if (view instanceof ViewGroup) {
                    return (ViewGroup) view;
                }
            } else {
                return viewGroup;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        this.l = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OlderGuideFeedComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        this.n = 0;
        OlderGuideManager.LJFF(OlderGuideManager.LIZ, LJLIL(), this.j);
    }

    @Subscribe
    public final void onTabChangeEvent(C1008700cFN event) {
        Intrinsics.checkNotNullParameter(event, "event");
        OlderGuideManager.LJFF(OlderGuideManager.LIZ, LJLIL(), this.j);
    }

    @Subscribe
    public final void onTabSwitched(C1968807gh event) {
        Intrinsics.checkNotNullParameter(event, "event");
        OlderGuideManager.LJFF(OlderGuideManager.LIZ, LJLIL(), this.j);
    }

    public static boolean LJL(OlderGuideConfig olderGuideConfig, Aweme aweme) {
        if (Intrinsics.areEqual(olderGuideConfig.type(), "LIKE") && aweme.isLike()) {
            OlderGuideManager.LJIIIZ(OlderGuideManager.LIZ, "return -- has liked");
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Context context;
        Fragment fragment = getFragment();
        if (fragment == null || (context = getContext()) == null) {
            return;
        }
        this.k = (C1077540e2P) ViewModelProviders.of(fragment).get(C1077540e2P.class);
        this.j = DialogShowingManager.Companion.getInstance(context);
        QPlayVM qPlayVM = (QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class);
        qPlayVM.f10002m.observe(fragment, new AObjectS184S0100000_49(this, 13));
        qPlayVM.g.observe(fragment, new AObjectS184S0100000_49(this, 14));
        EventBusWrapper.register(this);
    }
}
