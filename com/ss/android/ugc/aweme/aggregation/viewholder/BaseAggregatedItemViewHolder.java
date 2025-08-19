package com.ss.android.ugc.aweme.aggregation.viewholder;

import X.C1302720jtb;
import X.C1387960m75;
import X.C1655810t56;
import X.C1657850t8O;
import X.C21629419e5;
import X.InterfaceC1652870t0M;
import X.InterfaceC2238708j8;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CommentSlidesPhotosParams;
import com.ss.android.ugc.aweme.feed.model.CommentVideoCaptionParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.StoryRootModule;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder;
import com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public abstract class BaseAggregatedItemViewHolder extends BasicPlayerViewHolder implements InterfaceC1652870t0M {
    public QUIManager A;
    public final C1387960m75 B;
    public final StoryFeedViewModel z;

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 44;
    }

    @Override // com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder
    public void LJJIIJZLJL() {
        QUIManager qUIManager = this.A;
        if (qUIManager != null) {
            qUIManager.bind(StoryRootModule.class, this.w);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder
    public void LJJIIZI() throws JSONException {
        QUIManager qUIManager = this.A;
        if (qUIManager != null) {
            qUIManager.unbind(StoryRootModule.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        super.unBind();
        C1387960m75 c1387960m75 = this.B;
        c1387960m75.LJIIJ = false;
        c1387960m75.LJIIIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder
    public final View LJJ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q.LIZ, R.id._9m_res_0x7f0a05e5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q.LIZ, R.id.pr2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getWrappedOriginalAweme() {
        String storyWrappedAwemeId;
        StoryFeedViewModel storyFeedViewModel = this.z;
        Aweme aweme = this.r;
        if (aweme != null) {
            storyWrappedAwemeId = aweme.getStoryWrappedAwemeId();
        } else {
            storyWrappedAwemeId = null;
        }
        Aweme awemeY01 = storyFeedViewModel.Y01(storyWrappedAwemeId);
        if (awemeY01 == null) {
            return this.r;
        }
        return awemeY01;
    }

    @Override // com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        String storyWrappedAwemeId;
        super.onViewHolderSelected(i);
        StoryFeedViewModel storyFeedViewModel = this.z;
        Aweme aweme = this.r;
        String aid = null;
        if (aweme != null) {
            storyWrappedAwemeId = aweme.getStoryWrappedAwemeId();
        } else {
            storyWrappedAwemeId = null;
        }
        Aweme aweme2 = this.r;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        storyFeedViewModel.fl1(storyWrappedAwemeId, aid);
    }

    @Override // com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        super.bind(aweme);
        C1387960m75 c1387960m75 = this.B;
        StoryFeedViewModel storyFeedViewModel = this.z;
        c1387960m75.LJIIJ = true;
        c1387960m75.LJIIIZ = aweme;
        c1387960m75.LJFF = storyFeedViewModel;
        Aweme awemeY01 = null;
        String storyWrappedAwemeId = null;
        if (storyFeedViewModel != null) {
            if (aweme != null) {
                storyWrappedAwemeId = aweme.getStoryWrappedAwemeId();
            }
            awemeY01 = storyFeedViewModel.Y01(storyWrappedAwemeId);
        }
        c1387960m75.LJIIIIZZ = awemeY01;
        this.B.LIZ(this.c);
        VideoItemParams videoItemParams = this.w;
        if (videoItemParams != null) {
            videoItemParams.mBaseFeedPlayerView = LJIILIIL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1652870t0M
    public final void LJ(Fragment fragment) {
        C1387960m75 c1387960m75 = this.B;
        if (c1387960m75.LIZIZ == null && fragment != 0 && fragment.getActivity() != null && fragment.isAdded() && (fragment instanceof QViewModelOwner)) {
            QViewModelOwner qViewModelOwner = (QViewModelOwner) fragment;
            c1387960m75.LIZIZ = (FeedItemFragmentVM) ViewModelProviders.of(fragment, qViewModelOwner.getFactory()).get(FeedItemFragmentVM.class);
            c1387960m75.LIZJ = (C1655810t56) ViewModelProviders.of(fragment, qViewModelOwner.getFactory()).get(C1655810t56.class);
            c1387960m75.LJI = C1302720jtb.LIZ(fragment);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void postEvent(Object obj) {
        int iIntValue;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.q.LIZJ;
        if (this.r != null) {
            if (obj instanceof Integer) {
                interfaceC2238708j8.onInternalEvent(new C21629419e5(((Number) obj).intValue(), this.r));
                return;
            }
            if (obj instanceof CommentSlidesPhotosParams) {
                Integer numLIZJ = ((CommentSlidesPhotosParams) obj).LIZJ();
                if (numLIZJ != null) {
                    iIntValue = numLIZJ.intValue();
                } else {
                    iIntValue = 0;
                }
                interfaceC2238708j8.onInternalEvent(new C21629419e5(iIntValue, obj));
                return;
            }
            if (obj instanceof CommentVideoCaptionParams) {
                interfaceC2238708j8.onInternalEvent(new C21629419e5(((CommentVideoCaptionParams) obj).LIZJ(), obj));
            } else {
                if (!(obj instanceof C21629419e5)) {
                    return;
                }
                interfaceC2238708j8.onInternalEvent(obj);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAggregatedItemViewHolder(VideoViewHolderProducerParams params, DefaultFeedPlayerAbilityProvider mFeedPlayerAbilityProvider) {
        super(params, new ArrayList(), mFeedPlayerAbilityProvider);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(mFeedPlayerAbilityProvider, "mFeedPlayerAbilityProvider");
        Fragment fragment = params.LJ;
        this.z = C1657850t8O.LIZ(fragment, fragment, params.LJIIIIZZ);
        this.B = new C1387960m75(params.LJII);
        if (this.A == null) {
            this.A = new QUIManager();
        }
        StoryRootModule storyRootModule = new StoryRootModule(this.q.LIZ, LJJ(), this.v);
        VideoItemParams videoItemParams = this.w;
        if (videoItemParams != null) {
            LJJIFFI(storyRootModule, getPlayViewContainer(), videoItemParams, LJJ());
        }
        QUIManager qUIManager = this.A;
        if (qUIManager != null) {
            qUIManager.init(storyRootModule, getContext());
        }
        VideoItemParams videoItemParams2 = this.w;
        if (videoItemParams2 != null) {
            videoItemParams2.LJZL(true);
        }
    }
}
