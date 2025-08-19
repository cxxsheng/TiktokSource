package com.ss.android.ugc.aweme.closefriends.moment3.item.holder;

import X.C1653130t0m;
import X.C21629519e6;
import X.InterfaceC1652860t0L;
import X.InterfaceC1652870t0M;
import X.InterfaceC1653570t1U;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder;
import com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public class MomentPagePhotosViewHolder extends BasicPlayerViewHolder implements InterfaceC1652870t0M {
    public QUIManager A;
    public final C1653130t0m B;
    public final InterfaceC1652860t0L<? extends QUIModule> z;

    @Override // X.InterfaceC1652870t0M
    public final void LJ(Fragment fragment) {
    }

    public boolean LJJIJ() {
        return false;
    }

    public int getViewHolderType() {
        return 28;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public C1653130t0m getPreparePlayConfig() {
        C1653130t0m c1653130t0m = this.B;
        c1653130t0m.LIZ = true;
        return c1653130t0m;
    }

    @Override // com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder
    public final void LJJIIJZLJL() {
        QUIManager qUIManager = this.A;
        if (qUIManager != null) {
            qUIManager.bind(this.z.LIZ(), this.w);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder
    public final void LJJIIZI() throws JSONException {
        QUIManager qUIManager = this.A;
        if (qUIManager != null) {
            qUIManager.unbind(this.z.LIZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder
    public final View LJJ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q.LIZ, R.id.vac);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q.LIZ, R.id.pr2);
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!LJJIJ()) {
            frameLayout.setScaleX(0.0f);
            frameLayout.setScaleY(0.0f);
        } else {
            frameLayout.setScaleX(1.0f);
            frameLayout.setScaleY(1.0f);
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "also(...)");
        return frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        super.bind(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleDoubleClick(Aweme aweme) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Aweme> qLiveData;
        if (!C21629519e6.LJJJJLL(aweme) && (feedItemFragmentVM = this.s) != null && (qLiveData = feedItemFragmentVM.B) != null) {
            qLiveData.setValue(aweme);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MomentPagePhotosViewHolder(VideoViewHolderProducerParams params, DefaultFeedPlayerAbilityProvider provider, InterfaceC1652860t0L moduleProvider) {
        InterfaceC1653570t1U interfaceC1653570t1U;
        super(params, new ArrayList(), provider);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(moduleProvider, "moduleProvider");
        this.z = moduleProvider;
        boolean z = false;
        this.B = new C1653130t0m(z, z, 15);
        if (this.A == null) {
            this.A = new QUIManager();
        }
        QUIModule qUIModuleLIZIZ = moduleProvider.LIZIZ(LJJ(), this.v, this.w);
        VideoItemParams videoItemParams = this.w;
        if (videoItemParams != null) {
            if (qUIModuleLIZIZ instanceof InterfaceC1653570t1U) {
                interfaceC1653570t1U = (InterfaceC1653570t1U) qUIModuleLIZIZ;
            } else {
                interfaceC1653570t1U = null;
            }
            LJJIFFI(interfaceC1653570t1U, getPlayViewContainer(), videoItemParams, LJJ());
        }
        QUIManager qUIManager = this.A;
        if (qUIManager != null) {
            qUIManager.init(qUIModuleLIZIZ, getContext(), true);
        }
    }
}
