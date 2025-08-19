package com.ss.android.ugc.aweme.familiar.friends_story.ui.vh;

import X.AbstractC1677870teg;
import X.C118D;
import X.C119Z;
import X.C1BFL;
import X.C852903Eu;
import X.InterfaceC2206251BGi;
import X.InterfaceC2206261BGj;
import X.InterfaceC972203kL;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.sight.SightBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.friends_story.ui.widget.NewFriendNoticeView;
import com.ss.android.ugc.aweme.familiar.friends_story.ui.widget.WaterfallNewFriendNoticeView;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NewFriendsViewHolder extends AbstractC1677870teg {
    public final InterfaceC972203kL j;
    public WaterfallNewFriendNoticeView k;

    public final void k2() {
        boolean z;
        WaterfallNewFriendNoticeView waterfallNewFriendNoticeView = this.k;
        if (waterfallNewFriendNoticeView != null) {
            C119Z c119z = C119Z.LIZ;
            if (C119Z.LJII() > 0) {
                z = true;
            } else {
                z = false;
            }
            waterfallNewFriendNoticeView.LJI(new C118D(z, FamiliarTabService.INSTANCE.baseService().LLILZIL()));
        }
    }

    public NewFriendsViewHolder(InterfaceC972203kL interfaceC972203kL) {
        super(interfaceC972203kL);
        this.j = interfaceC972203kL;
    }

    @Override // X.AbstractC1677870teg
    public final void onViewCreated(View view) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(view, "view");
        this.k = (WaterfallNewFriendNoticeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r46);
        InterfaceC972203kL interfaceC972203kL = this.j;
        if (interfaceC972203kL != null && (fragment = interfaceC972203kL.getFragment()) != null) {
            C119Z c119z = C119Z.LIZ;
            C119Z.LIZIZ.observe(fragment, new C852903Eu(new ALambdaS922S0100000_38(this, 278)));
        }
    }

    @Override // X.AbstractC1677870teg
    public final void i2(int i, FamiliarFeed data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.i2(i, data);
        k2();
    }

    @Override // X.AbstractC1677870teg
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d1090, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        final ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(this, 277);
        SightBuilder sightBuilder = new SightBuilder();
        sightBuilder.minVisiblePercent(0.999f);
        sightBuilder.canDetect(new C1BFL() { // from class: X.1BDk
            @Override // X.C1BFL
            public final C1BE4 LIZ(View ancestor) {
                Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                if (ancestor instanceof RecyclerView) {
                    return new C1BE4(true, false, 6);
                }
                return new C1BE4(false, false, 6);
            }
        });
        sightBuilder.sightLog(new InterfaceC2206251BGi() { // from class: X.118B
            @Override // X.InterfaceC2206251BGi
            public final void log(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Function1<String, Unit> function1 = aLambdaS922S0100000_38;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.getAdapterPosition());
                sb.append(", ");
                sb.append(it);
                function1.invoke(StringBuilderCache.release(sb));
            }
        });
        sightBuilder.build(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate).LIZIZ(new InterfaceC2206261BGj() { // from class: X.118A
            @Override // X.InterfaceC2206261BGj
            public final void LIZ(boolean z) {
                Function1<String, Unit> function1 = aLambdaS922S0100000_38;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addSightChangeListener ");
                sb.append(z);
                function1.invoke(StringBuilderCache.release(sb));
                if (z && this.k != null) {
                    C119Z c119z = C119Z.LIZ;
                    NewFriendNoticeView.LIZIZ(C119Z.LJII(), "show");
                }
            }
        });
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
