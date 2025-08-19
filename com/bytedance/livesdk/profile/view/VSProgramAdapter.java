package com.bytedance.livesdk.profile.view;

import X.AbstractViewOnAttachStateChangeListenerC930770aDg;
import X.C930660aDV;
import X.C930750aDe;
import X.InterfaceC930720aDb;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.livesdk.profile.utils.VSItemType;
import com.bytedance.livesdk.profile.view.viewholder.VSLivePreviewViewHolder;
import com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VSProgramAdapter extends RecyclerView.Adapter<AbstractViewOnAttachStateChangeListenerC930770aDg> implements InterfaceC930720aDb {
    public final VSProgramViewModel a;
    public final int b;
    public final int c;
    public boolean d;
    public boolean e;
    public final Lazy f;
    public final Lazy g;

    public final List<AlbumItem> LLLLJI() {
        return (List) this.g.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (LLLLJI().size() > 0 && !this.d) {
            return LLLLJI().size() + 1;
        }
        return LLLLJI().size();
    }

    @Override // X.InterfaceC930720aDb
    public final boolean LJJJJZI(int i) {
        if (!this.a.l || !LLLLLIL(i) || getItemViewType(i + 1) == this.c) {
            return false;
        }
        return true;
    }

    public final AlbumItem LLLLIL(int i) {
        if (LLLLJI().size() > i && i >= 0) {
            return LLLLJI().get(i);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        AbstractViewOnAttachStateChangeListenerC930770aDg holder = (AbstractViewOnAttachStateChangeListenerC930770aDg) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.onViewRecycled();
        holder.k2(null);
    }

    public VSProgramAdapter(VSProgramViewModel mViewModel) {
        Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
        this.a = mViewModel;
        this.b = 1;
        this.c = 2;
        this.d = true;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(634));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(633));
    }

    @Override // X.InterfaceC930720aDb
    public final boolean LLJLLIL(int i) {
        if (!this.a.l || CollectionUtils.isEmpty(LLLLJI()) || i < 0 || i >= getItemCount()) {
            return false;
        }
        if (!this.e) {
            if (i == 0) {
                return true;
            }
        } else if (i == 1) {
            return true;
        }
        if (getItemViewType(i) == this.c) {
            return false;
        }
        return !TextUtils.equals(LLLLL(i - 1), LLLLL(i));
    }

    public final String LLLLL(int i) {
        Integer numValueOf;
        AlbumItem albumItemLLLLIL;
        IRoom iRoom;
        IEpisodeExtraInfo episodeExtra;
        Episode episode;
        AlbumItem albumItemLLLLIL2 = LLLLIL(i);
        if (albumItemLLLLIL2 == null || (numValueOf = Integer.valueOf(albumItemLLLLIL2.type)) == null) {
            return null;
        }
        if (numValueOf.intValue() == 1) {
            AlbumItem albumItemLLLLIL3 = LLLLIL(i);
            if (albumItemLLLLIL3 == null || (episode = albumItemLLLLIL3.episode) == null) {
                return null;
            }
            return episode.seasonId;
        }
        if (numValueOf.intValue() != 2 || (albumItemLLLLIL = LLLLIL(i)) == null || (iRoom = albumItemLLLLIL.room) == null || (episodeExtra = iRoom.getEpisodeExtra()) == null) {
            return null;
        }
        return episodeExtra.seasonId();
    }

    public final boolean LLLLLIL(int i) {
        if (CollectionUtils.isEmpty(LLLLJI()) || i < 0 || i >= getItemCount() || i == getItemCount() - 1 || getItemViewType(i) == this.c) {
            return false;
        }
        return !TextUtils.equals(LLLLL(i + 1), LLLLL(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.e && i == 0 && LLLLJI().size() > 0) {
            int i2 = C930750aDe.LIZ;
            VSItemType vSItemTypeLJ = C930750aDe.LJ(LLLLJI().get(0));
            if (vSItemTypeLJ == VSItemType.VS_LIVE || vSItemTypeLJ == VSItemType.FIRST_SHOW) {
                return 0;
            }
        }
        if (i == getItemCount() - 1 && !this.d) {
            return this.c;
        }
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractViewOnAttachStateChangeListenerC930770aDg holder = (AbstractViewOnAttachStateChangeListenerC930770aDg) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i < LLLLJI().size() && i >= 0) {
            holder.k2(this);
            if (!LLLLJI().get(i).isHide) {
                holder.h2(LLLLJI().get(i));
                VSProgramViewModel vSProgramViewModel = this.a;
                if (vSProgramViewModel.y - i <= 3) {
                    vSProgramViewModel.loadMore();
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2288, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new VSLivePreviewViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
        }
        if (i == this.c) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2287, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new AbstractViewOnAttachStateChangeListenerC930770aDg(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0ZpB
                @Override // X.AbstractViewOnAttachStateChangeListenerC930770aDg
                public final void h2(AlbumItem item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                }

                @Override // X.AbstractViewOnAttachStateChangeListenerC930770aDg
                public final void i2(boolean z) {
                }

                @Override // X.AbstractViewOnAttachStateChangeListenerC930770aDg
                public final void j2() {
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2289, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new C930660aDV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.a);
    }
}
