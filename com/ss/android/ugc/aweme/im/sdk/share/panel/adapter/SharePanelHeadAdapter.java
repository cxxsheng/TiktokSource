package com.ss.android.ugc.aweme.im.sdk.share.panel.adapter;

import X.AbstractC1081900e9R;
import X.C0MFY;
import X.C1081940e9V;
import X.C1082060e9h;
import X.C1082790eAs;
import X.C1748690vUu;
import X.C1844780xzt;
import X.C1845010y0G;
import X.C1845760y1T;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.ug.IShareAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareListSortExp;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeAddWeChatFriendsContact;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeMoreIMContact;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakePlaceHolderIMContact;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeRecentShareContact;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewholder.SharePanelHeadViewHolder;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewholder.SharePanelRecentShareViewHolder;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareRemoveAnimatorSetting;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IImShareService;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMSharePanelFixRecentShareAfterRemove;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class SharePanelHeadAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final /* synthetic */ int i = 0;
    public final RecyclerView a;
    public final SharePanelViewModel b;
    public final boolean c;
    public final boolean d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    public final FakeAddWeChatFriendsContact LLLLIL() {
        return (FakeAddWeChatFriendsContact) this.h.getValue();
    }

    public final List<IMContact> getData() {
        return (List) this.f.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return getData().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        AbstractC1081900e9R abstractC1081900e9R;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof AbstractC1081900e9R) && (abstractC1081900e9R = (AbstractC1081900e9R) holder) != null) {
            abstractC1081900e9R.onAttachedToWindow();
        }
        PlatformAbility.LIZIZ.getRelation().LJFF(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        SharePanelHeadViewHolder sharePanelHeadViewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof SharePanelHeadViewHolder) && (sharePanelHeadViewHolder = (SharePanelHeadViewHolder) holder) != null) {
            sharePanelHeadViewHolder.n = false;
            EventBusWrapper.unregister(sharePanelHeadViewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i2) {
        IMContact iMContact = getData().get(i2);
        if (iMContact instanceof FakeMoreIMContact) {
            return 2;
        }
        if (iMContact instanceof FakePlaceHolderIMContact) {
            return 3;
        }
        if (iMContact instanceof FakeRecentShareContact) {
            return 5;
        }
        if (iMContact instanceof FakeAddWeChatFriendsContact) {
            return 6;
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLLLJI(List<IMContact> list) {
        int i2 = 0;
        if (list != null && !list.isEmpty()) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) getData());
            int iIndexOf = mutableList.indexOf(LLLLIL());
            int size = list.size();
            if (size >= iIndexOf && iIndexOf > 0) {
                iIndexOf = size;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : mutableList) {
                if (!(obj instanceof FakeRecentShareContact) && !list.contains(obj) && !(obj instanceof FakeAddWeChatFriendsContact)) {
                    arrayList.add(obj);
                }
            }
            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            for (Object obj2 : mutableList) {
                if (list.contains(obj2)) {
                    mutableList2.add(i2, obj2);
                    list.remove(obj2);
                    i2++;
                }
            }
            if (C1748690vUu.LIZIZ(list)) {
                mutableList2.addAll(i2, list);
            }
            LLLLL(iIndexOf, mutableList2);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : mutableList2) {
                ImSharePanelPopoverHelper.LIZ.getClass();
                if (!ImSharePanelPopoverHelper.LIZJ((IMContact) obj3)) {
                    arrayList2.add(obj3);
                }
            }
            getData().clear();
            getData().addAll(arrayList2);
            notifyDataSetChanged();
        }
    }

    public final void LLLLLIL(IMContact iMContact) {
        int iIndexOf;
        if (iMContact == null) {
            return;
        }
        if (ImShareRemoveAnimatorSetting.LIZ()) {
            Integer numValueOf = Integer.valueOf(getData().indexOf(iMContact));
            int iIntValue = numValueOf.intValue();
            if (iIntValue >= 0 && iIntValue < getData().size() && 1 != 0) {
                notifyItemRemoved(numValueOf.intValue());
                getData().remove(iMContact);
                if (((Boolean) IMSharePanelFixRecentShareAfterRemove.LIZ.getValue()).booleanValue()) {
                    for (Object obj : getData()) {
                        if (obj instanceof FakeRecentShareContact) {
                            if (obj != null && (iIndexOf = getData().indexOf(obj)) != -1) {
                                notifyItemChanged(iIndexOf);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) getData());
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : mutableList) {
            if (!(obj2 instanceof FakeRecentShareContact) && !(obj2 instanceof FakeAddWeChatFriendsContact) && !(obj2 instanceof FakeMoreIMContact) && !Intrinsics.areEqual(obj2, iMContact)) {
                arrayList.add(obj2);
            }
        }
        LLLLLILLIL(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList), false);
    }

    public final void LLLLL(int i2, List<IMContact> list) {
        if (i2 >= 0) {
            list.remove(LLLLIL());
            if (i2 < list.size()) {
                list.add(i2, LLLLIL());
                return;
            } else if (list.size() > 0 && (list.get(list.size() - 1) instanceof FakeMoreIMContact)) {
                list.add(list.size() - 1, LLLLIL());
                return;
            } else {
                list.add(LLLLIL());
                return;
            }
        }
        list.remove(LLLLIL());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i2) {
        final IImShareService shareService;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if ((viewHolder instanceof C1081940e9V) || (viewHolder instanceof SharePanelHeadViewHolder)) {
            ((AbstractC1081900e9R) viewHolder).h2(getData().get(i2));
        } else if (!(viewHolder instanceof C0MFY)) {
            if ((viewHolder instanceof C1082060e9h) || (viewHolder instanceof SharePanelRecentShareViewHolder)) {
                ((AbstractC1081900e9R) viewHolder).h2(getData().get(i2));
            }
        } else {
            ((AbstractC1081900e9R) viewHolder).h2(getData().get(i2));
            throw null;
        }
        IIMInternalService iIMInternalService = IMInternalProxy.get();
        if (iIMInternalService == null || (shareService = iIMInternalService.getShareService()) == null || !shareService.LJ()) {
            return;
        }
        TimonTransmit.android_view_View_post(viewHolder.itemView, new Runnable() { // from class: X.0e9q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LinearLayoutManager linearLayoutManager;
                int iFindLastVisibleItemPosition;
                if (!shareService.LJ()) {
                    return;
                }
                RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    if (linearLayoutManager.getStackFromEnd()) {
                        iFindLastVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    } else {
                        iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                    }
                    if (iFindLastVisibleItemPosition == i2) {
                        shareService.LJLLILLLL("has_user");
                    }
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLLLLILLIL(List<IMContact> list, boolean z) {
        boolean z2;
        List<C1082790eAs> listLIZIZ;
        C1844780xzt c1844780xztLIZ;
        List<C1082790eAs> listLIZIZ2;
        String strLIZIZ;
        SharePackage sharePackage;
        SharePackage sharePackage2;
        List<IMContact> data = getData();
        if (!z ? list == null : !(list != null && !list.isEmpty())) {
            z2 = true;
        } else {
            z2 = false;
        }
        Integer numValueOf = null;
        if (!z2 && data != 0) {
            data.clear();
            SharePackage sharePackage3 = this.b.b;
            C1844780xzt c1844780xztLIZ2 = C1845010y0G.LIZ();
            if (c1844780xztLIZ2 != null) {
                listLIZIZ = c1844780xztLIZ2.LIZIZ();
            } else {
                listLIZIZ = null;
            }
            if ((IMShareListSortExp.LIZ() == 2 || IMShareListSortExp.LIZ() == 1) && listLIZIZ != null && listLIZIZ.size() >= 2 && !C1845760y1T.LIZ(sharePackage3) && this.b.v && (c1844780xztLIZ = C1845010y0G.LIZ()) != null && (listLIZIZ2 = c1844780xztLIZ.LIZIZ()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLIZIZ2) {
                    C1082790eAs c1082790eAs = (C1082790eAs) obj;
                    ImSharePanelPopoverHelper imSharePanelPopoverHelper = ImSharePanelPopoverHelper.LIZ;
                    if (c1082790eAs.LIZJ() == 1) {
                        strLIZIZ = c1082790eAs.LIZLLL();
                    } else if (c1082790eAs.LIZJ() == 2) {
                        strLIZIZ = c1082790eAs.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    int iLIZ = c1082790eAs.LIZ();
                    imSharePanelPopoverHelper.getClass();
                    if (!ImSharePanelPopoverHelper.LIZLLL(iLIZ, strLIZIZ)) {
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        IShareAbility share = platformAbility.getShare();
                        SharePanelViewModel sharePanelViewModel = this.b;
                        if (sharePanelViewModel != null) {
                            sharePackage = sharePanelViewModel.b;
                        } else {
                            sharePackage = null;
                        }
                        Aweme awemeExtractAwemeFromSharePackage = share.extractAwemeFromSharePackage(sharePackage);
                        String str = (String) this.e.getValue();
                        if (str == null) {
                            str = "";
                        }
                        if (c1082790eAs.LIZ() != 1 || platformAbility.getFlowBiz().LJ(awemeExtractAwemeFromSharePackage, str)) {
                            arrayList.add(obj);
                        }
                    }
                }
                if (arrayList.size() > 1) {
                    data.add(this.g.getValue());
                }
            }
            Intrinsics.checkNotNull(list);
            data.addAll(list);
            PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
            IShareAbility share2 = platformAbility2.getShare();
            SharePanelViewModel sharePanelViewModel2 = this.b;
            if (sharePanelViewModel2 != null) {
                sharePackage2 = sharePanelViewModel2.b;
            } else {
                sharePackage2 = null;
            }
            Aweme awemeExtractAwemeFromSharePackage2 = share2.extractAwemeFromSharePackage(sharePackage2);
            if (platformAbility2.getRelation().LJI() && this.c) {
                SharePanelViewModel sharePanelViewModel3 = this.b;
                if (!sharePanelViewModel3.l && sharePanelViewModel3.u && platformAbility2.getRelation().LJIIIZ(awemeExtractAwemeFromSharePackage2)) {
                    LLLLL(platformAbility2.getRelation().LJJJJJL(false), data);
                }
            }
            data.add(new FakeMoreIMContact());
            notifyDataSetChanged();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setData: ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(getData().size());
        StringBuilderCache.release(sb);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.b.l) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        int i3 = SharePanelHeadViewHolder.z;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d192a, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        SharePanelViewModel viewModel = this.b;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new SharePanelHeadViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, viewModel, false, true);
                    }
                    int i4 = SharePanelRecentShareViewHolder.j;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c31, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                    SharePanelViewModel viewModel2 = this.b;
                    Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
                    return new SharePanelRecentShareViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, viewModel2, false);
                }
                int i5 = C1082060e9h.d;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d19ff, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
                SharePanelViewModel viewModel3 = this.b;
                Intrinsics.checkNotNullParameter(viewModel3, "viewModel");
                return new C1082060e9h(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, viewModel3);
            }
            int i6 = C1081940e9V.f;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1928, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
            SharePanelViewModel viewModel4 = this.b;
            Intrinsics.checkNotNullParameter(viewModel4, "viewModel");
            return new C1081940e9V(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, viewModel4, false);
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 5) {
                    if (i2 != 6) {
                        int i7 = SharePanelHeadViewHolder.z;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a4b, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
                        SharePanelViewModel viewModel5 = this.b;
                        boolean z = this.d;
                        Intrinsics.checkNotNullParameter(viewModel5, "viewModel");
                        return new SharePanelHeadViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, viewModel5, z, true);
                    }
                    return PlatformAbility.LIZIZ.getRelation().LJJLIL(parent, (String) this.e.getValue(), this.d, new ALambdaS855S0100000_24(this, 621));
                }
                int i8 = SharePanelRecentShareViewHolder.j;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c30, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, "inflate(...)");
                SharePanelViewModel viewModel6 = this.b;
                boolean z2 = this.d;
                Intrinsics.checkNotNullParameter(viewModel6, "viewModel");
                return new SharePanelRecentShareViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, viewModel6, z2);
            }
            int i9 = C1082060e9h.d;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d19ff, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, "inflate(...)");
            SharePanelViewModel viewModel7 = this.b;
            Intrinsics.checkNotNullParameter(viewModel7, "viewModel");
            return new C1082060e9h(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, viewModel7);
        }
        int i10 = C1081940e9V.f;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1939, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8, "inflate(...)");
        SharePanelViewModel viewModel8 = this.b;
        boolean z3 = this.d;
        Intrinsics.checkNotNullParameter(viewModel8, "viewModel");
        return new C1081940e9V(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8, viewModel8, z3);
    }

    public SharePanelHeadAdapter(RecyclerView recyclerView, SharePanelViewModel viewModel, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = recyclerView;
        this.b = viewModel;
        this.c = z;
        this.d = z2;
        this.e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS855S0100000_24(this, 620));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(266));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(335));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(501));
        recyclerView.setItemAnimator(IMInternalProxy.get().getShareService().LJZ(true));
    }
}
