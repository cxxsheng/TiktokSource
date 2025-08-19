package com.ss.android.ugc.aweme.teen.recommendfeed.channel;

import X.C1304650jwi;
import X.C1305840jyd;
import X.C869120XwR;
import X.InterfaceC1308480k2t;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.homepage.api.channel.TeenFeedChannelPopoverActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.channel.TeenFeedChannelSelectActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.channel.TeenFeedChannelSelectActivityVMKt;
import com.ss.android.ugc.aweme.teen.homepage.api.setting.TeenHomeFeedChannelConfig;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;

/* loaded from: classes22.dex */
public final class TeenRecommendChannelExploreMorePopoverShowComponent extends TeenBaseFragmentComponent {
    public final Lazy b = LLFZ(TeenFeedChannelSelectActivityVM.class);
    public final Lazy c = LLFZ(TeenFeedChannelPopoverActivityVM.class);
    public final Lazy d = LLII(C1305840jyd.class);
    public final Lazy e = LLII(C1304650jwi.class);
    public final Set<String> f = new LinkedHashSet();
    public final Set<String> g = new LinkedHashSet();
    public final Set<String> h = new LinkedHashSet();
    public final Lazy i = UiExtKt.LJJI(new ALambdaS852S0100000_21(this, 1037));

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIIZ() {
        InterfaceC1308480k2t interfaceC1308480k2t;
        LLI(new ALambdaS888S0100000_4(this, 739));
        C1305840jyd c1305840jyd = (C1305840jyd) this.d.getValue();
        if (c1305840jyd != null && (interfaceC1308480k2t = c1305840jyd.a) != null) {
            interfaceC1308480k2t.LIZ((C869120XwR) this.i.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJLIL() {
        C1305840jyd c1305840jyd = (C1305840jyd) this.d.getValue();
        if (c1305840jyd != null) {
            LLIILZL(c1305840jyd.d, new TeenRecommendChannelExploreMorePopoverShowComponent$initViewModel$3(this));
        }
        C1304650jwi c1304650jwi = (C1304650jwi) this.e.getValue();
        if (c1304650jwi != null) {
            LLIILZL(c1304650jwi.d, new ALambdaS912S0100000_28(this, 542));
        }
        TeenFeedChannelSelectActivityVM teenFeedChannelSelectActivityVM = (TeenFeedChannelSelectActivityVM) this.b.getValue();
        if (teenFeedChannelSelectActivityVM != null) {
            LLIILZL(teenFeedChannelSelectActivityVM.getSelectChannel(), new ALambdaS912S0100000_28(this, 541));
        }
        TeenFeedChannelPopoverActivityVM teenFeedChannelPopoverActivityVM = (TeenFeedChannelPopoverActivityVM) this.c.getValue();
        if (teenFeedChannelPopoverActivityVM != null) {
            LLIILZL(teenFeedChannelPopoverActivityVM.getOnShowPopover(), new ALambdaS912S0100000_28(this, 540));
        }
    }

    public final void LLIIZ() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        TeenFeedChannelPopoverActivityVM teenFeedChannelPopoverActivityVM;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        boolean z5 = !TeenFeedChannelSelectActivityVMKt.isRecommendChannel((TeenFeedChannelSelectActivityVM) this.b.getValue());
        if (this.g.size() >= TeenHomeFeedChannelConfig.get().getFeedChannelContinuousPlayUncompletedCount()) {
            z = true;
        } else {
            z = false;
        }
        if (this.f.size() >= TeenHomeFeedChannelConfig.get().getFeedChannelContinuousPlayedCount()) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1304650jwi c1304650jwi = (C1304650jwi) this.e.getValue();
        if (c1304650jwi != null && (mutableLiveData = c1304650jwi.d) != null && (value = mutableLiveData.getValue()) != null && value.intValue() == -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z && !z2 && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (z5 && z4 && (teenFeedChannelPopoverActivityVM = (TeenFeedChannelPopoverActivityVM) this.c.getValue()) != null) {
            teenFeedChannelPopoverActivityVM.show();
        }
    }
}
