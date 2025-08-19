package com.ss.android.ugc.aweme.feed.component;

import X.C083V;
import X.C1655810t56;
import X.C569090MDo;
import X.C788130Up6;
import X.InterfaceC1659530tB6;
import X.InterfaceC1665400tKZ;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import bytekn.foundation.logger.Log;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class RecommendFeedAbilityComponent extends AbsFeedComponent implements InterfaceC1665400tKZ {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "RecommendFeedAbilityComponent";
    }

    @Override // X.InterfaceC1682730tmW
    public final IFeedViewHolder HK() {
        return this.a.getCurrentViewHolderP();
    }

    @Override // X.InterfaceC1682730tmW
    public final int Ie1() {
        return this.a.feedDataContext().v3().size();
    }

    @Override // X.InterfaceC1682730tmW
    public final int LLLLZLLIL() {
        return this.a.feedDataContext().getCurrentPosition();
    }

    @Override // X.InterfaceC1682730tmW
    public final Aweme getCurrentItem() {
        return this.a.feedDataContext().getCurrentItem();
    }

    @Override // X.InterfaceC1682730tmW
    public final int getCurrentPosition() {
        return this.a.feedDataContext().getCurrentPosition();
    }

    @Override // X.InterfaceC1682730tmW
    public final float getCurrentSpeed() {
        return this.a.feedPlayerContext().LJII();
    }

    @Override // X.InterfaceC1682730tmW
    public final VideoItemParams getVideoItemParams() {
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            return currentViewHolderP.getVideoItemParams();
        }
        return null;
    }

    @Override // X.InterfaceC1682730tmW
    public final VerticalViewPager la1() {
        return this.a.feedViewPagerContext().LJFF();
    }

    @Override // X.InterfaceC1682730tmW
    public final List<Aweme> v3() {
        return this.a.feedDataContext().v3();
    }

    @Override // X.InterfaceC1665400tKZ
    public final SmartImageView lz() {
        Aweme currentItem = this.a.feedDataContext().getCurrentItem();
        if (currentItem != null) {
            View viewLIZ = this.a.feedCoverViewProxy().LIZ(currentItem);
            if (viewLIZ instanceof SmartImageView) {
                return (SmartImageView) viewLIZ;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1682730tmW
    public final int Hh1() {
        C1655810t56 feedFamiliarVM;
        QLiveData<Integer> qLiveData;
        Integer value;
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null && (feedFamiliarVM = currentViewHolderP.getFeedFamiliarVM()) != null && (qLiveData = feedFamiliarVM.z) != null && (value = qLiveData.getValue()) != null) {
            return value.intValue();
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFeedAbilityComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // X.InterfaceC1682730tmW
    public final void Yr(C569090MDo c569090MDo) {
        this.a.feedDataContext().LJII(c569090MDo);
    }

    @Override // X.InterfaceC1682730tmW
    public final boolean p71(Aweme aweme) {
        return this.a.feedPlayerContext().LJIJI(aweme);
    }

    @Override // X.InterfaceC1682730tmW
    public final int qP(Aweme aweme) {
        return this.a.feedPlayerContext().currentPosition(aweme);
    }

    @Override // X.InterfaceC1682730tmW
    public final C083V Q7(DeleteParams deleteParams) {
        Intrinsics.checkNotNullParameter(deleteParams, "deleteParams");
        return this.a.feedDataContext().LIZ(deleteParams, "none");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activity is destory ");
        sb.append(LJJLIIJ().isDestroyed());
        log.d("CommonFeedAbility", StringBuilderCache.release(sb));
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        if (!fragmentActivityLJJLIIJ.isDestroyed()) {
            log.d("CommonFeedAbility", "bind");
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZ(InterfaceC1665400tKZ.class, this, fragmentActivityLJJLIIJ);
        }
    }
}
