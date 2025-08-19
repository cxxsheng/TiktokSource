package com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction;

import X.AbstractC1573420qwD;
import X.AbstractC1573430qwE;
import X.C146D;
import X.C1572520qul;
import X.C21401518iQ;
import X.C951690alQ;
import X.InterfaceC944310aZW;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdHybridInteractionComponent extends BaseAdFeedComponent {
    public final Lazy A;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.HYBRID_INTERACTION;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        String aid;
        AwemeRawAd awemeRawAdLIZIZ;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        Aweme aweme = this.a.getAweme();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Delegate bind: ");
        sb.append(hashCode());
        sb.append(", aweme: ");
        Long creativeId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", cid: ");
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            creativeId = awemeRawAdLIZIZ.getCreativeId();
        }
        sb.append(creativeId);
        AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
        AbstractC1573420qwD abstractC1573420qwD = (AbstractC1573420qwD) this.A.getValue();
        if (abstractC1573420qwD != null) {
            AbstractC1573430qwE.LIZ(abstractC1573420qwD, fragment, new ALambdaS862S0100000_31(this, 213));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdHybridInteractionComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(171));
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        ViewModelProvider viewModelProviderLIZ;
        C1572520qul c1572520qul;
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        Fragment fragment = this.a.getFragment();
        if (fragment != null && command.LIZ && fragment.isAdded() && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null && (c1572520qul = (C1572520qul) viewModelProviderLIZ.get(C1572520qul.class)) != null && (qArchLiveData = c1572520qul.a) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
    }
}
