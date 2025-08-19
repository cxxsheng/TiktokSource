package com.bytedance.android.livesdk.livecommerce.playback.main;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoModule;
import com.bytedance.android.livesdk.livecommerce.playback.bottom.ExplainPlaybackBottomUIModule;
import com.bytedance.android.livesdk.livecommerce.playback.bottomliving.ExplainPlaybackBottomLivingUIModule;
import com.bytedance.android.livesdk.livecommerce.playback.card.ExplainPlaybackCardUIModule;
import com.bytedance.android.livesdk.livecommerce.playback.guide.ExplainPlaybackGuideUIModule;
import com.bytedance.android.livesdk.livecommerce.playback.header.ExplainPlaybackHeaderUIModule;
import com.bytedance.android.livesdk.livecommerce.playback.interaction.ExplainPlaybackInteractionUIModule;
import com.bytedance.android.livesdk.livecommerce.playback.multicards.ExplainPlaybackMultiCardsUIModule;
import com.bytedance.android.livesdk.livecommerce.playback.subtitle.ExplainPlaybackSubTitleUIModule;
import com.bytedance.android.livesdk.livecommerce.playback.tip.ExplainPlaybackTipUIModule;
import com.bytedance.android.livesdk.livecommerce.playback.utils.ExplainPlaybackUtils;
import com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoUIModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ExplainPlaybackUIModule extends QUIModule {
    public final Fragment a;
    public final String b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ExplainPlaybackUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ExplainPlaybackPresenter(this.a);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        if (!ExplainPlaybackUtils.LIZLLL() && !ExplainPlaybackUtils.LJ(this.b)) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new QUIModule[]{new ExplainPlaybackVideoUIModule(this.a), new ExplainPlaybackBottomLivingUIModule(this.a), new ExplainPlaybackBottomUIModule(this.a), new ExplainPlaybackMultiCardsUIModule(this.a), new ExplainPlaybackSubTitleUIModule(this.a), new ExplainPlaybackAuthorInfoModule(this.a), new ExplainPlaybackInteractionUIModule(this.a)});
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new QUIModule[]{new ExplainPlaybackHeaderUIModule(this.a), new ExplainPlaybackVideoUIModule(this.a), new ExplainPlaybackBottomUIModule(this.a), new ExplainPlaybackCardUIModule(this.a), new ExplainPlaybackTipUIModule(this.a), new ExplainPlaybackGuideUIModule(this.a), new ExplainPlaybackAuthorInfoModule(this.a)});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackUIModule(Fragment fragment, String str) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = str;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0db0, viewGroup, false);
    }
}
