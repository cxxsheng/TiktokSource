package com.ss.android.ugc.aweme.im.sdk.relations.adapter;

import X.AbstractC396590Fa2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.model.HotSoonRelationNotice;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.RelationMemberSelectViewHolder;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public final class RelationMemberSelectListAdapter extends BaseSelectListAdapter<IMContact> {
    public final EnterRelationParams F;
    public final Lazy G;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> H;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZ() {
        return this.H;
    }

    public final RelationMemberListViewModel LLLZIL() {
        return (RelationMemberListViewModel) this.G.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        List<IMContact> currentList = getCurrentList();
        if (currentList != null && !currentList.isEmpty() && i >= LLLLZIL()) {
            Integer numValueOf = Integer.valueOf(i - LLLLZIL());
            int iIntValue = numValueOf.intValue();
            if (iIntValue < 0 || iIntValue >= currentList.size()) {
                return super.getBasicItemViewType(i);
            }
            return currentList.get(numValueOf.intValue()) instanceof HotSoonRelationNotice ? 1 : 0;
        }
        return super.getBasicItemViewType(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelationMemberSelectListAdapter(LifecycleOwner owner, EnterRelationParams enterRelationParams) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.F = enterRelationParams;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RelationMemberListViewModel.class);
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 18));
        this.H = new ALambdaS996S0100000_8(this, 17);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final AbstractC396590Fa2 LLLZI(int i, final ViewGroup parent, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (i == 1) {
            return new AbstractC396590Fa2<IMContact>(parent) { // from class: X.0FZy
                public final DmtTextView r;

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a11, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
                    this.r = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xu__res_0x7f0a9bd2);
                }

                @Override // X.AbstractC396590Fa2
                public final void h2(int i2, Object obj, Object obj2) {
                    HotSoonRelationNotice hotSoonRelationNotice;
                    IMContact item = (IMContact) obj;
                    Intrinsics.checkNotNullParameter(item, "item");
                    if ((item instanceof HotSoonRelationNotice) && (hotSoonRelationNotice = (HotSoonRelationNotice) item) != null) {
                        this.r.setText(hotSoonRelationNotice.getNotice());
                    }
                }
            };
        }
        return new RelationMemberSelectViewHolder(owner, parent);
    }
}
