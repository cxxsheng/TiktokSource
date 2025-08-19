package com.ss.android.ugc.aweme.detail.ultra.component.arch.context;

import X.C0LOB;
import X.C1681590tkg;
import X.C2002107m4;
import X.C2265801Dfb;
import X.C546190LNm;
import X.InterfaceC2137908Ja;
import X.InterfaceC551290Lcy;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class PageStateContextComponent extends C0LOB implements InterfaceC551290Lcy {
    public int c;
    public String b = "";
    public FeedParam d = new FeedParam();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 198));

    @Override // X.C0LOB
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // X.InterfaceC551290Lcy
    public final void onDestroyView() {
    }

    public final Aweme LJIJJ() {
        return LJJ().getCurrentAweme();
    }

    public final int LJIJJLI() {
        return LJJ().getCurrentIndex();
    }

    public final IFeedViewHolder LJIL() {
        return LJJ().getCurViewHolder();
    }

    public final C546190LNm LJJ() {
        return (C546190LNm) this.e.getValue();
    }

    public final String LJJI() {
        String from = this.d.getFrom();
        Intrinsics.checkNotNullExpressionValue(from, "getFrom(...)");
        return from;
    }

    public final boolean LJJIFFI() {
        return Intrinsics.areEqual(this.b, "page_feed");
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        C2002107m4.Yk1(LJIILL().getActivity(), LJIILL().getActivity(), new InterfaceC2137908Ja() { // from class: X.0LO0
            @Override // X.InterfaceC2137908Ja
            public final void Uj(Aweme aweme) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UltraDetailFeedStateContextComponent onAwemeChange ");
                sb.append(aweme);
                String info = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(info, "info");
                Object objLJIILL = this.a.LJIILL();
                Intrinsics.checkNotNull(objLJIILL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl");
                Intrinsics.checkNotNull(aweme);
                ((C0LOB) objLJIILL).LJIILLIIL(aweme);
            }
        });
    }

    @Override // X.InterfaceC551290Lcy
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.C0LOB
    public final void LJIJI(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.b = pageName;
    }

    @Subscribe
    public final void onPlayerControllerRenderFirstFrameEvent(C1681590tkg event) {
        String desc;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UltraDetailFeedStateContextComponent onPlayerControllerRenderFirstFrameEvent ");
        Aweme aweme = event.LIZ;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        String info = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(info, "info");
        Object objLJIILL = LJIILL();
        Intrinsics.checkNotNull(objLJIILL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl");
        ((C0LOB) objLJIILL).LJIJ(event);
    }

    @Override // X.InterfaceC551290Lcy
    public final void setUserVisibleHint(boolean z) {
        LJJ().setUserVisibleHint(z);
        if (z) {
            this.b = "page_feed";
            C2265801Dfb.LIZ("detail_page");
            Fragment fragment = LJIILL().getFragment();
            if (fragment != null) {
                BtmViewPagerUtils.INSTANCE.setUserVisibleHint(fragment, true);
            }
            LJJ().tryResumePlay();
        }
    }

    @Override // X.InterfaceC551290Lcy
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
