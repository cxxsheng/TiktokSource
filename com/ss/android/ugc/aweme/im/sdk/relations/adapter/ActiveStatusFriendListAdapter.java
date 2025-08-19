package com.ss.android.ugc.aweme.im.sdk.relations.adapter;

import X.AbstractC396590Fa2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImActivePanelMaxSelectNumSetting;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.ActiveStatusFriendViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public final class ActiveStatusFriendListAdapter extends BaseSelectListAdapter<IMContact> {
    public final int F;
    public final Lazy G;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> H;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZ() {
        return this.H;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveStatusFriendListAdapter(LifecycleOwner owner) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Lazy lazy = ABImActivePanelMaxSelectNumSetting.LIZ;
        this.F = ((Number) ABImActivePanelMaxSelectNumSetting.LIZ.getValue()).intValue();
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ActiveStatusFriendViewModel.class);
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 16));
        this.H = new ALambdaS996S0100000_8(this, 15);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final AbstractC396590Fa2 LLLZI(int i, final ViewGroup parent, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new AbstractC396590Fa2<IMContact>(parent) { // from class: X.0FZh
            public final Lazy r;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18e0, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
                Object context = parent.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ActiveStatusFriendViewModel.class);
                this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8((LifecycleOwner) context, orCreateKotlinClass, orCreateKotlinClass, 19));
                View view = this.c;
                if (view != null) {
                    view.setBackground(null);
                }
            }

            @Override // X.AbstractC396590Fa2
            public final void h2(int i2, Object obj, Object obj2) {
                List<IMContact> listEmptyList;
                IMContact item = (IMContact) obj;
                Intrinsics.checkNotNullParameter(item, "item");
                ImFrescoHelper.LIZ(this.e, item.getDisplayAvatar(), "ActiveStatusFriendSelectViewHolder");
                this.h.setText(C1729700v0H.LJIILL(item, true, "contact.name", null));
                AbstractC397190Fb0 abstractC397190Fb0 = (AbstractC397190Fb0) this.r.getValue();
                if (abstractC397190Fb0 == null || (listEmptyList = abstractC397190Fb0.pl1()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                ImageView imageView = this.k;
                if (imageView != null) {
                    imageView.setSelected(listEmptyList.contains(item));
                }
                l2();
            }
        };
    }
}
