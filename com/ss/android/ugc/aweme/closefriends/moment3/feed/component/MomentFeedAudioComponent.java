package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.C037C;
import X.C1025120cfr;
import X.C1312000k8Z;
import X.C1398540mO9;
import X.C1399130mP6;
import X.C1400630mRW;
import X.InterfaceC1310080k5T;
import X.InterfaceC1400810mRo;
import X.InterfaceC1403330mVs;
import X.InterfaceC1659530tB6;
import Y.AObjectS166S0100000_29;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.viewmodel.MomentFeedVideoStateViewModel;
import com.ss.android.ugc.aweme.closefriends.settings.MomentAudioPlayableInterval;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.component.CastInnerPageControlComponent;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentFeedAudioComponent extends MomentBaseFeedComponent implements InterfaceC1403330mVs {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MomentFeedAudioComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentFeedAudioComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent
    public final void LJL(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        MomentFeedVideoStateViewModel momentFeedVideoStateViewModelLJI = LJIIIIZZ().LJI();
        if (momentFeedVideoStateViewModelLJI != null) {
            momentFeedVideoStateViewModelLJI.If1(MuteModeService.LIZIZ.LJII());
        }
        final C1400630mRW c1400630mRWLJII = LJIIIIZZ().LJII();
        if (c1400630mRWLJII != null) {
            c1400630mRWLJII.a.observe(lifecycleOwner(), new Observer<Boolean>() { // from class: X.0mP7
                public String a;

                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    String aid;
                    VideoItemParams videoItemParams;
                    Boolean bool = (Boolean) obj;
                    if (bool != null) {
                        bool.booleanValue();
                        if (this.b.LJJZ() instanceof InterfaceC1400810mRo) {
                            C1025120cfr c1025120cfr = null;
                            String aid2 = null;
                            c1025120cfr = null;
                            if (bool.booleanValue() && Intrinsics.areEqual(c1400630mRWLJII.jn().getValue(), Boolean.TRUE) && this.b.a.feedPlayerContext().LJIJJLI(this.b.getCurrentAweme())) {
                                this.b.a.feedPlayerContext().LJJIJIL(this.b.getCurrentAweme(), true);
                                Aweme currentAweme = this.b.getCurrentAweme();
                                if (currentAweme != null) {
                                    aid2 = currentAweme.getAid();
                                }
                                this.a = aid2;
                                return;
                            }
                            String str = this.a;
                            Aweme currentAweme2 = this.b.getCurrentAweme();
                            if (currentAweme2 != null) {
                                aid = currentAweme2.getAid();
                            } else {
                                aid = null;
                            }
                            if (!Intrinsics.areEqual(str, aid) || !this.b.a.feedPlayerContext().LJIJI(this.b.getCurrentAweme())) {
                                return;
                            }
                            this.b.a.feedPlayerContext().LJJIL(this.b.getCurrentAweme());
                            this.a = null;
                            IFeedViewHolder currentViewHolder = this.b.getCurrentViewHolder();
                            if (currentViewHolder != null && (videoItemParams = currentViewHolder.getVideoItemParams()) != null) {
                                c1025120cfr = videoItemParams.feedItemFragment;
                            }
                            C1399130mP6 c1399130mP6LIZ = C1398540mO9.LIZ(c1025120cfr);
                            if (c1399130mP6LIZ == null) {
                                return;
                            }
                            c1399130mP6LIZ.f.setValue(Unit.INSTANCE);
                        }
                    }
                }
            });
        }
        LJIILIIL().d41().observe(lifecycleOwner(), new AObjectS166S0100000_29(this, 64));
    }

    @Override // X.InterfaceC1403330mVs
    public final void LJLI(int i) {
        IFeedViewHolder curViewHolderByPosition;
        String aid;
        String sourceId;
        VideoItemParams videoItemParams;
        InterfaceC1310080k5T legacy;
        SimVideoUrlModel simVideoUrlModel;
        Aweme wrappedOriginalAweme;
        Aweme aweme;
        VerticalViewPager verticalViewPagerLJFF = this.a.feedViewPagerContext().LJFF();
        C1025120cfr c1025120cfr = null;
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            int childCount = verticalViewPagerLJFF.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                curViewHolderByPosition = this.a.feedViewPagerContext().a.getCurViewHolderByPosition(i2);
                Aweme item = this.a.feedDataContext().getItem(i);
                if (curViewHolderByPosition != null) {
                    wrappedOriginalAweme = curViewHolderByPosition.getWrappedOriginalAweme();
                } else {
                    wrappedOriginalAweme = null;
                }
                if (Intrinsics.areEqual(item, wrappedOriginalAweme)) {
                    if (curViewHolderByPosition != null && (aweme = curViewHolderByPosition.getAweme()) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                }
            }
            curViewHolderByPosition = null;
            aid = null;
        } else {
            curViewHolderByPosition = null;
            aid = null;
        }
        ISimPlayer iSimPlayerLLIIJLIL = this.a.feedPlayerContext().LJIIJ().LLIIJLIL();
        if (iSimPlayerLLIIJLIL != null && (legacy = iSimPlayerLLIIJLIL.getLegacy()) != null && (simVideoUrlModel = ((C1312000k8Z) legacy).LIZ.LIZLLL) != null) {
            sourceId = simVideoUrlModel.getSourceId();
        } else {
            sourceId = null;
        }
        if (Intrinsics.areEqual(aid, sourceId)) {
            if (curViewHolderByPosition != null && (videoItemParams = curViewHolderByPosition.getVideoItemParams()) != null) {
                c1025120cfr = videoItemParams.feedItemFragment;
            }
            C1399130mP6 c1399130mP6LIZ = C1398540mO9.LIZ(c1025120cfr);
            if (c1399130mP6LIZ != null) {
                c1399130mP6LIZ.e.setValue(Unit.INSTANCE);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean checkCanPlay(Aweme aweme, int i) {
        String aid;
        long jLongValue;
        if (LJJZ() instanceof InterfaceC1400810mRo) {
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            if (aid.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canTriggerPlay: id: ");
                sb.append(aid);
                sb.append(", ");
                long jCurrentTimeMillis = System.currentTimeMillis();
                LinkedHashMap linkedHashMap = (LinkedHashMap) C037C.LIZ;
                Long l = (Long) linkedHashMap.get(aid);
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                sb.append(jCurrentTimeMillis - jLongValue);
                StringBuilderCache.release(sb);
                Long l2 = (Long) linkedHashMap.get(aid);
                if (l2 != null) {
                    if (System.currentTimeMillis() - l2.longValue() < ((Number) MomentAudioPlayableInterval.LIZ.getValue()).longValue()) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return !(this instanceof CastInnerPageControlComponent);
    }
}
