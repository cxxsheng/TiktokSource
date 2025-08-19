package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail;

import X.C0DXE;
import X.C1EEH;
import X.InterfaceC202620149v;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.jedi.ext.adapter.JediViewHolderFactoryManager;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.AwemeWrapper;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.TrendCardStruct;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.TrendCardWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class DoubleFeedAdapter extends C0DXE<Object> {
    public final CompositeDisposable A;
    public final RecyclerView B;
    public final DoubleFeedViewModel C;
    public final boolean D;
    public final InterfaceC202620149v E;
    public final Set<String> F;
    public final JediViewHolderFactoryManager<JediViewHolder> G;
    public final LifecycleOwner z;

    @Override // X.C0DXG, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return this.G.findItemViewType(i);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onShowFooterChanged(boolean z) {
        super.onShowFooterChanged(z);
        if (z) {
            notifyItemInserted(getItemCount() - 1);
        } else {
            notifyItemRemoved(getItemCount());
        }
    }

    @Override // X.C0DXG
    public final void LLLLLZL(ViewHolderFactoryRegistry<JediViewHolder> registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS933S0100000_49(this, 141), (Function2) null, new ALambdaS933S0100000_49(this, 142), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS933S0100000_49(this, 143), (Function2) null, new ALambdaS933S0100000_49(this, 144), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS933S0100000_49(this, 145), (Function2) null, new ALambdaS933S0100000_49(this, 146), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS933S0100000_49(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), (Function2) null, new ALambdaS933S0100000_49(this, 148), 2, (Object) null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleFeedAdapter(LifecycleOwner lifecycleOwner, CompositeDisposable composite, RecyclerView recyclerView, DoubleFeedViewModel doubleFeedVM, boolean z, C1EEH onAwemeListExitListener) {
        super(lifecycleOwner, new DiffUtil.ItemCallback<Object>() { // from class: X.1EEO
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(Object oldItem, Object newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(Object oldItem, Object newItem) {
                CommonCard commonCard;
                Integer cardType;
                CommonCard commonCard2;
                Integer cardType2;
                String aid;
                Aweme aweme;
                Aweme aweme2;
                CommonCard commonCard3;
                Integer cardType3;
                CommonCard commonCard4;
                Integer cardType4;
                String aid2;
                Aweme aweme3;
                Aweme aweme4;
                CommonCard commonCard5;
                Integer cardType5;
                CommonCard commonCard6;
                Integer cardType6;
                String string;
                List<TrendCardStruct> trendList;
                TrendCardStruct trendCardStruct;
                Long trendId;
                List<TrendCardStruct> trendList2;
                TrendCardStruct trendCardStruct2;
                Long trendId2;
                CommonCard commonCard7;
                Integer cardType7;
                CommonCard commonCard8;
                Integer cardType8;
                String productId;
                PromotionProductStruct promotionInfo;
                PromotionProductBaseStruct baseInfo;
                PromotionProductStruct promotionInfo2;
                PromotionProductBaseStruct baseInfo2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                String aid3 = null;
                if (oldItem instanceof CommonCard) {
                    if ((newItem instanceof CommonCard) && (cardType7 = (commonCard7 = (CommonCard) oldItem).getCardType()) != null && cardType7.intValue() == 1 && (cardType8 = (commonCard8 = (CommonCard) newItem).getCardType()) != null && cardType8.intValue() == 1) {
                        Promotion productCardInfo = commonCard7.getProductCardInfo();
                        if (productCardInfo != null && (promotionInfo2 = productCardInfo.getPromotionInfo()) != null && (baseInfo2 = promotionInfo2.getBaseInfo()) != null) {
                            productId = baseInfo2.getProductId();
                        } else {
                            productId = null;
                        }
                        Promotion productCardInfo2 = commonCard8.getProductCardInfo();
                        if (productCardInfo2 != null && (promotionInfo = productCardInfo2.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                            aid3 = baseInfo.getProductId();
                        }
                        return TextUtils.equals(productId, aid3);
                    }
                    if ((newItem instanceof CommonCard) && (cardType5 = (commonCard5 = (CommonCard) oldItem).getCardType()) != null && cardType5.intValue() == 2 && (cardType6 = (commonCard6 = (CommonCard) newItem).getCardType()) != null && cardType6.intValue() == 2) {
                        TrendCardWrapper trendCardInfo = commonCard5.getTrendCardInfo();
                        if (trendCardInfo != null && (trendList2 = trendCardInfo.getTrendList()) != null && (trendCardStruct2 = (TrendCardStruct) CollectionsKt___CollectionsKt.firstOrNull((List) trendList2)) != null && (trendId2 = trendCardStruct2.getTrendId()) != null) {
                            string = trendId2.toString();
                        } else {
                            string = null;
                        }
                        TrendCardWrapper trendCardInfo2 = commonCard6.getTrendCardInfo();
                        if (trendCardInfo2 != null && (trendList = trendCardInfo2.getTrendList()) != null && (trendCardStruct = (TrendCardStruct) CollectionsKt___CollectionsKt.firstOrNull((List) trendList)) != null && (trendId = trendCardStruct.getTrendId()) != null) {
                            aid3 = trendId.toString();
                        }
                        return TextUtils.equals(string, aid3);
                    }
                    if ((newItem instanceof CommonCard) && (cardType3 = (commonCard3 = (CommonCard) oldItem).getCardType()) != null && cardType3.intValue() == 3 && (cardType4 = (commonCard4 = (CommonCard) newItem).getCardType()) != null && cardType4.intValue() == 3) {
                        AwemeWrapper videoCardInfo = commonCard3.getVideoCardInfo();
                        if (videoCardInfo != null && (aweme4 = videoCardInfo.getAweme()) != null) {
                            aid2 = aweme4.getAid();
                        } else {
                            aid2 = null;
                        }
                        AwemeWrapper videoCardInfo2 = commonCard4.getVideoCardInfo();
                        if (videoCardInfo2 != null && (aweme3 = videoCardInfo2.getAweme()) != null) {
                            aid3 = aweme3.getAid();
                        }
                        return TextUtils.equals(aid2, aid3);
                    }
                    if ((newItem instanceof CommonCard) && (cardType = (commonCard = (CommonCard) oldItem).getCardType()) != null && cardType.intValue() == 4 && (cardType2 = (commonCard2 = (CommonCard) newItem).getCardType()) != null && cardType2.intValue() == 4) {
                        AwemeWrapper videoCardInfo3 = commonCard.getVideoCardInfo();
                        if (videoCardInfo3 != null && (aweme2 = videoCardInfo3.getAweme()) != null) {
                            aid = aweme2.getAid();
                        } else {
                            aid = null;
                        }
                        AwemeWrapper videoCardInfo4 = commonCard2.getVideoCardInfo();
                        if (videoCardInfo4 != null && (aweme = videoCardInfo4.getAweme()) != null) {
                            aid3 = aweme.getAid();
                        }
                        return TextUtils.equals(aid, aid3);
                    }
                    return false;
                }
                return false;
            }
        }, null, 4);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(composite, "composite");
        Intrinsics.checkNotNullParameter(doubleFeedVM, "doubleFeedVM");
        Intrinsics.checkNotNullParameter(onAwemeListExitListener, "onAwemeListExitListener");
        this.z = lifecycleOwner;
        this.A = composite;
        this.B = recyclerView;
        this.C = doubleFeedVM;
        this.D = z;
        this.E = onAwemeListExitListener;
        this.F = new LinkedHashSet();
        this.G = this.x;
    }
}
