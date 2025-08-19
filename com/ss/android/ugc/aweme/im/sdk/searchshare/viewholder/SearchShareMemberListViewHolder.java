package com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder;

import X.AbstractC1843000xx1;
import X.C1353460lDR;
import X.C1842600xwN;
import X.C396430FZm;
import X.InterfaceC1861020yQ5;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMChatPanelShowGroupCountSettings;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SortWeightRelationModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS7S0211000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes31.dex */
public class SearchShareMemberListViewHolder extends AbstractC1843000xx1<IMContact> {
    public final Lazy n;
    public final ActiveStatusViewHolderHolder o;
    public InterfaceC1861020yQ5 p;

    public SearchShareListViewModel l2() {
        return (SearchShareListViewModel) this.n.getValue();
    }

    public void m2(IMContact item) {
        String str;
        EnterRelationParams enterRelationParams;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isStickTop()) {
            SortWeightRelationModel sortWeightRelationModel = SearchShareListViewModel.N;
            SearchShareListViewModel searchShareListViewModelL2 = l2();
            if (searchShareListViewModelL2 != null && (enterRelationParams = searchShareListViewModelL2.r) != null) {
                str = enterRelationParams.F;
            } else {
                str = null;
            }
            if (C1842600xwN.LIZ(str)) {
                View view = this.itemView;
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060040));
                return;
            }
        }
        this.itemView.setBackground(null);
    }

    public static final int k2(SearchShareMemberListViewHolder searchShareMemberListViewHolder, int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchShareMemberListViewHolder.itemView.getContext(), i);
    }

    public void j2(IMContact item, List sharedList) {
        Intrinsics.checkNotNullParameter(sharedList, "sharedList");
        Intrinsics.checkNotNullParameter(item, "item");
        if (sharedList.contains(item)) {
            DmtTextView dmtTextView = this.h;
            if (dmtTextView != null) {
                dmtTextView.setText(this.itemView.getResources().getString(R.string.__res_0x7f114917));
            }
            DmtTextView dmtTextView2 = this.h;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.__res_0x7f0610f8));
            }
            DmtTextView dmtTextView3 = this.h;
            if (dmtTextView3 != null) {
                dmtTextView3.setBackgroundResource(R.drawable.im_search_take_message_btn_bg);
            }
            DmtTextView dmtTextView4 = this.h;
            if (dmtTextView4 != null) {
                dmtTextView4.setContentDescription(this.itemView.getResources().getString(R.string.__res_0x7f114917));
            }
            this.l = true;
            return;
        }
        DmtTextView dmtTextView5 = this.h;
        if (dmtTextView5 != null) {
            dmtTextView5.setEnabled(true);
        }
        DmtTextView dmtTextView6 = this.h;
        if (dmtTextView6 != null) {
            dmtTextView6.setText(this.itemView.getResources().getString(R.string.__res_0x7f11491d));
        }
        DmtTextView dmtTextView7 = this.h;
        if (dmtTextView7 != null) {
            dmtTextView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView7.getContext(), R.color.ConstTextInverse));
        }
        DmtTextView dmtTextView8 = this.h;
        if (dmtTextView8 != null) {
            dmtTextView8.setBackgroundResource(R.drawable.im_search_share_btn_bg);
        }
        DmtTextView dmtTextView9 = this.h;
        if (dmtTextView9 != null) {
            dmtTextView9.setContentDescription(this.itemView.getResources().getString(R.string.__res_0x7f11491d));
        }
        this.l = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x034f  */
    @Override // X.AbstractC1843000xx1
    /* renamed from: i2, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h2(com.ss.android.ugc.aweme.im.service.model.IMContact r22, com.ss.android.ugc.aweme.im.service.model.IMContact r23, int r24) {
        /*
            Method dump skipped, instructions count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder.h2(com.ss.android.ugc.aweme.im.service.model.IMContact, com.ss.android.ugc.aweme.im.service.model.IMContact, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchShareMemberListViewHolder(LifecycleOwner owner, ViewGroup parent, boolean z, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        DmtTextView dmtTextView;
        SearchShareListViewModel searchShareListViewModelL2;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (context instanceof Activity) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C1353460lDR.LIZ((Activity) context, i, new ALambdaS7S0211000_1(context, i, parent, false, 0));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        }
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(SearchShareListViewModel.class);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 29));
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ntz);
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLJ = C396430FZm.LIZ().LJ(imageView, UserActiveFetchScene.SHARE_PULL, parent.getContext());
        this.o = activeStatusViewHolderHolderLJ;
        View view = this.b;
        if (view != null) {
            view.setBackground(null);
        }
        if (z || ((!(this instanceof VipShareViewHolder)) && (searchShareListViewModelL2 = l2()) != null && searchShareListViewModelL2.E && PlatformAbility.LIZIZ.getApplication().isNightMode())) {
            if ((activeStatusViewHolderHolderLJ instanceof ActiveStatusViewHolderHolder) && activeStatusViewHolderHolderLJ != null) {
                IUserActiveViewModel iUserActiveViewModel = activeStatusViewHolderHolderLJ.LIZIZ;
                if (iUserActiveViewModel != null) {
                    iUserActiveViewModel.QE(0);
                }
                activeStatusViewHolderHolderLJ.LJII(true, activeStatusViewHolderHolderLJ.LJIIIIZZ);
            }
            DmtTextView dmtTextView2 = this.c;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(k2(this, R.color.TextReverse3));
            }
            DmtTextView dmtTextView3 = this.d;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(k2(this, R.color.TextReverse3));
            }
            DmtTextView dmtTextView4 = this.g;
            if (dmtTextView4 != null) {
                dmtTextView4.setTextColor(k2(this, R.color.TextReverse));
            }
            if (IMChatPanelShowGroupCountSettings.LIZ() && (dmtTextView = this.k) != null) {
                dmtTextView.setTextColor(k2(this, R.color.TextReverse));
            }
            DmtTextView dmtTextView5 = this.i;
            if (dmtTextView5 != null) {
                dmtTextView5.setTextColor(k2(this, R.color.TextReverse));
            }
        }
    }

    public /* synthetic */ SearchShareMemberListViewHolder(LifecycleOwner lifecycleOwner, ViewGroup viewGroup, boolean z, int i, int i2) {
        this(lifecycleOwner, viewGroup, (i & 4) != 0 ? false : z, (i & 8) != 0 ? R.layout.__res_0x7f0d1a1c : 0);
    }
}
