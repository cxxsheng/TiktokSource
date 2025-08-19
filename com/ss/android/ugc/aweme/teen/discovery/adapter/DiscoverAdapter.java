package com.ss.android.ugc.aweme.teen.discovery.adapter;

import X.AbstractC1306360jzT;
import X.AbstractC1334170kiK;
import X.C0G0D;
import X.C1306380jzV;
import X.C1306410jzY;
import X.C1306450jzc;
import X.C1306460jzd;
import X.C1307150k0k;
import X.C1307160k0l;
import X.C1307230k0s;
import X.C1489330oka;
import X.C512620Jwn;
import X.InterfaceC1304240jw3;
import X.InterfaceC1304990jxG;
import X.InterfaceC1306300jzN;
import X.InterfaceC1306350jzS;
import Y.ACListenerS65S0100000_28;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.event.UpdateDataEvent;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenBlockItem;
import com.ss.android.ugc.aweme.teen.base.model.GeneralCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenAlbumCard;
import com.ss.android.ugc.aweme.teen.discovery.model.TeenBallSquareInfo;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class DiscoverAdapter extends AbstractC1334170kiK implements InterfaceC1304240jw3 {
    public final List<String> A;
    public RecyclerView.ViewHolder B;
    public String C;
    public boolean D;
    public Long E;
    public boolean F;
    public final InterfaceC1306350jzS v;
    public final List<Object> w;
    public TeenBlockItem x;
    public TeenBallSquareInfo y;
    public final ArrayList<AbstractC1306360jzT> z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return ((ArrayList) this.w).size();
    }

    public final void LLLLLZIL() {
        AbstractC1306360jzT abstractC1306360jzT;
        View view;
        ArrayList arrayList = new ArrayList();
        int size = this.z.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            AbstractC1306360jzT abstractC1306360jzT2 = this.z.get(i2);
            Intrinsics.checkNotNullExpressionValue(abstractC1306360jzT2, "get(...)");
            AbstractC1306360jzT abstractC1306360jzT3 = abstractC1306360jzT2;
            if (abstractC1306360jzT3.getAdapterPosition() >= 0 && (view = abstractC1306360jzT3.itemView) != null) {
                if (view.getGlobalVisibleRect(new Rect()) && r1.height() >= view.getHeight() - UIUtils.dip2Px(view.getContext(), 4.0f) && LLLLZ(abstractC1306360jzT3)) {
                    arrayList.add(Integer.valueOf(i2));
                }
            }
        }
        if (arrayList.size() > 0) {
            int iIntValue = ((Number) arrayList.get(0)).intValue();
            int size2 = arrayList.size();
            int top = UserPublishActiveness.INVALID_VALUE;
            int left = UserPublishActiveness.INVALID_VALUE;
            while (i < size2) {
                AbstractC1306360jzT abstractC1306360jzT4 = this.z.get(((Number) arrayList.get(i)).intValue());
                Intrinsics.checkNotNullExpressionValue(abstractC1306360jzT4, "get(...)");
                AbstractC1306360jzT abstractC1306360jzT5 = abstractC1306360jzT4;
                if (abstractC1306360jzT5.itemView.getTop() < top) {
                    top = abstractC1306360jzT5.itemView.getTop();
                    left = abstractC1306360jzT5.itemView.getLeft();
                    iIntValue = ((Number) arrayList.get(i)).intValue();
                } else if (abstractC1306360jzT5.itemView.getTop() == top && abstractC1306360jzT5.itemView.getLeft() < left) {
                    left = abstractC1306360jzT5.itemView.getLeft();
                    iIntValue = ((Number) arrayList.get(i)).intValue();
                }
                i++;
            }
            if (iIntValue > -1) {
                AbstractC1306360jzT abstractC1306360jzT6 = this.z.get(iIntValue);
                Intrinsics.checkNotNullExpressionValue(abstractC1306360jzT6, "get(...)");
                LLLLLZ(abstractC1306360jzT6);
                return;
            }
            return;
        }
        ArrayList<AbstractC1306360jzT> arrayList2 = this.z;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator<AbstractC1306360jzT> it = arrayList2.iterator();
        int i3 = 0;
        int i4 = -1;
        while (it.hasNext()) {
            AbstractC1306360jzT next = it.next();
            int i5 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AbstractC1306360jzT abstractC1306360jzT7 = next;
            if (abstractC1306360jzT7.getAdapterPosition() >= 0 && LLLLZ(abstractC1306360jzT7)) {
                View itemView = abstractC1306360jzT7.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                Rect rect = new Rect();
                itemView.getGlobalVisibleRect(rect);
                int iWidth = (rect.bottom - rect.top) * rect.width();
                if (iWidth > i3) {
                    i4 = i;
                    i3 = iWidth;
                }
            }
            arrayList3.add(Unit.INSTANCE);
            i = i5;
        }
        if (i4 != -1 && (abstractC1306360jzT = this.z.get(i4)) != null) {
            LLLLLZ(abstractC1306360jzT);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.teen.discovery.adapter.DiscoverAdapter$onCreateBasicViewHolder$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        public AnonymousClass1(Object obj) {
            super(1, obj, DiscoverAdapter.class, "isItemHaveRunGif", "isItemHaveRunGif(Ljava/lang/String;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(String str) {
            return Boolean.valueOf(((ArrayList) ((DiscoverAdapter) this.receiver).A).contains(str));
        }
    }

    @Override // X.InterfaceC1304240jw3
    public final void LJIILJJIL(boolean z) {
        if (this.F == z) {
            return;
        }
        this.F = z;
        Iterator<AbstractC1306360jzT> it = this.z.iterator();
        while (it.hasNext()) {
            it.next().LJIILJJIL(z);
        }
    }

    public final boolean LLLLZ(RecyclerView.ViewHolder viewHolder) {
        TeenAlbumInfo teenAlbumInfo;
        UrlModel dynamicCover;
        int adapterPosition = viewHolder.getAdapterPosition();
        if (((ArrayList) this.w).size() > adapterPosition && adapterPosition >= 0) {
            Object obj = ((ArrayList) this.w).get(adapterPosition);
            if ((obj instanceof TeenAlbumInfo) && (teenAlbumInfo = (TeenAlbumInfo) obj) != null && (dynamicCover = teenAlbumInfo.getDynamicCover()) != null && dynamicCover.getUri() != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (CollectionsKt___CollectionsKt.contains(this.z, holder) && (holder instanceof AbstractC1306360jzT)) {
            this.z.remove(holder);
        }
        if (holder instanceof InterfaceC1306300jzN) {
            ((InterfaceC1306300jzN) holder).onDetached();
        }
        LLLLLZIL();
    }

    public final void LLLLLZ(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder.getAdapterPosition() >= 0 && viewHolder.getAdapterPosition() < ((ArrayList) this.w).size()) {
            Object obj = ((ArrayList) this.w).get(viewHolder.getAdapterPosition());
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.TeenAlbumInfo");
            String albumId = ((TeenAlbumInfo) obj).getAlbumId();
            if (Intrinsics.areEqual(albumId, this.C)) {
                return;
            }
            boolean z = this.B instanceof TeenAlbumViewHolder;
            Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.discovery.adapter.TeenAlbumViewHolder");
            ((TeenAlbumViewHolder) viewHolder).showGif();
            ((ArrayList) this.A).add(albumId);
            this.B = viewHolder;
            if (albumId == null) {
                albumId = "";
            }
            this.C = albumId;
        }
    }

    public final void LLLLZIL(TeenBlockItem recentData) {
        Intrinsics.checkNotNullParameter(recentData, "recentData");
        if (this.x == null) {
            this.x = recentData;
            if (!((ArrayList) this.w).isEmpty()) {
                ((ArrayList) this.w).add(0, recentData);
                notifyItemInserted(0);
                RecyclerView recyclerView = this.v.getRecyclerView();
                if (recyclerView != null) {
                    recyclerView.scrollToPosition(0);
                    return;
                }
                return;
            }
            return;
        }
        this.x = recentData;
        if (!(!((ArrayList) this.w).isEmpty())) {
            return;
        }
        ((ArrayList) this.w).set(0, recentData);
        RecyclerView recyclerView2 = this.v.getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.setHasFixedSize(true);
        }
        notifyItemChanged(0);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        TeenAlbumInfo albumInfo;
        if (i < ((ArrayList) this.w).size() && i >= 0) {
            Object obj = ((ArrayList) this.w).get(i);
            if (obj instanceof TeenBlockItem) {
                return 3;
            }
            if (obj instanceof TeenBallSquareInfo) {
                return 4;
            }
            Object obj2 = ((ArrayList) this.w).get(i);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.base.model.GeneralCard");
            GeneralCard generalCard = (GeneralCard) obj2;
            TeenAlbumCard albumCard = generalCard.getAlbumCard();
            if (albumCard != null && (albumInfo = albumCard.getAlbumInfo()) != null && albumInfo.getFakeAlbumType() == 1) {
                return 99;
            }
            return generalCard.getCardType();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (!CollectionsKt___CollectionsKt.contains(this.z, holder) && (holder instanceof AbstractC1306360jzT)) {
            this.z.add(holder);
        }
        if (holder instanceof InterfaceC1306300jzN) {
            ((InterfaceC1306300jzN) holder).LLJILJIL();
        }
        if (holder.getItemViewType() == 3 || holder.getItemViewType() == 4 || holder.getItemViewType() == 99) {
            ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
            }
        }
        LLLLLZIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLLLZLL(TeenAlbumInfo albumInfo) {
        GeneralCard generalCard;
        String albumId;
        TeenAlbumInfo albumInfo2;
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        int size = this.w.size();
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = ((ArrayList) this.w).get(i2);
            TeenAlbumCard teenAlbumCardCopy = null;
            if ((obj instanceof GeneralCard) && (generalCard = (GeneralCard) obj) != null) {
                TeenAlbumCard albumCard = generalCard.getAlbumCard();
                if (albumCard != null && (albumInfo2 = albumCard.getAlbumInfo()) != null) {
                    albumId = albumInfo2.getAlbumId();
                } else {
                    albumId = null;
                }
                if (Intrinsics.areEqual(albumId, albumInfo.getAlbumId())) {
                    List<Object> list = this.w;
                    if (albumCard != null) {
                        teenAlbumCardCopy = albumCard.copy(albumInfo, albumCard.awemeInfo, albumCard.awemeList, albumCard.hasMore);
                    }
                    ((ArrayList) list).set(i2, generalCard.copy(generalCard.cardType, generalCard.cardId, generalCard.videoCard, teenAlbumCardCopy, generalCard.wikiCard, generalCard.userCard, generalCard.userLargeCard, generalCard.guideCard, generalCard.ipAlbumCard, generalCard.searchAttachedInfo, generalCard.logPb));
                    i = i2;
                }
            }
        }
        if (i >= 0 && i < ((ArrayList) this.w).size()) {
            Iterator<AbstractC1306360jzT> it = this.z.iterator();
            while (it.hasNext()) {
                AbstractC1306360jzT next = it.next();
                if (next.getAdapterPosition() == i && (next instanceof InterfaceC1304990jxG)) {
                    ((InterfaceC1304990jxG) next).p(albumInfo);
                }
            }
        }
    }

    public final View LLLLLZL(int i, ViewGroup viewGroup) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), i, null, false);
    }

    public DiscoverAdapter(FragmentActivity fragmentActivity, InterfaceC1306350jzS fragmentContext) {
        boolean zBooleanValue;
        Boolean value;
        Intrinsics.checkNotNullParameter(fragmentContext, "fragmentContext");
        this.v = fragmentContext;
        this.w = new ArrayList();
        this.z = new ArrayList<>();
        this.A = new ArrayList();
        this.C = "";
        if (fragmentActivity != null && (value = MainPageDataViewModel.Companion.get(fragmentActivity).getHasHotContent().getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.D = zBooleanValue;
        LLLLLJIL(R.string.__res_0x7f11226e);
        if (fragmentActivity != null) {
            MainPageDataViewModel.Companion.get(fragmentActivity).getHasHotContent().observe(fragmentActivity, new C512620Jwn(new ALambdaS912S0100000_28(this, 454)));
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 99) {
                        View viewLLLLLZL = LLLLLZL(R.layout.__res_0x7f0d360f, parent);
                        Intrinsics.checkNotNullExpressionValue(viewLLLLLZL, "getItemView(...)");
                        return new C1307150k0k(viewLLLLLZL, this.v);
                    }
                    View viewLLLLLZL2 = LLLLLZL(R.layout.__res_0x7f0d3613, parent);
                    Intrinsics.checkNotNullExpressionValue(viewLLLLLZL2, "getItemView(...)");
                    return new C1306460jzd(viewLLLLLZL2, this.v);
                }
                View viewLLLLLZL3 = LLLLLZL(R.layout.__res_0x7f0d360d, parent);
                Intrinsics.checkNotNullExpressionValue(viewLLLLLZL3, "getItemView(...)");
                return new C1307160k0l(viewLLLLLZL3, this.v);
            }
            View viewLLLLLZL4 = LLLLLZL(R.layout.__res_0x7f0d3616, parent);
            Intrinsics.checkNotNullExpressionValue(viewLLLLLZL4, "getItemView(...)");
            return new C1306410jzY(viewLLLLLZL4, this.v);
        }
        View viewLLLLLZL5 = LLLLLZL(R.layout.__res_0x7f0d360c, parent);
        Intrinsics.checkNotNullExpressionValue(viewLLLLLZL5, "getItemView(...)");
        return new TeenAlbumViewHolder(viewLLLLLZL5, new AnonymousClass1(this), this.v, false);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder vh, int i) throws Resources.NotFoundException {
        GeneralCard generalCard;
        C1307230k0s guideCard;
        long jLongValue;
        boolean z;
        int i2;
        List<String> urlListImpl;
        String str;
        Object obj;
        TeenBallSquareInfo teenBallSquareInfo;
        Object obj2;
        GeneralCard generalCard2;
        TeenAlbumCard albumCard;
        GeneralCard generalCard3;
        TeenAlbumCard albumCard2;
        TeenAlbumInfo albumInfo;
        Intrinsics.checkNotNullParameter(vh, "vh");
        TeenBlockItem teenBlockItem = this.x;
        int i3 = teenBlockItem != null ? i - 1 : i;
        if (this.y != null) {
            i3--;
        }
        boolean z2 = true;
        Object obj3 = null;
        obj = null;
        obj = null;
        Object obj4 = null;
        String title = null;
        obj3 = null;
        obj3 = null;
        if (vh instanceof TeenAlbumViewHolder) {
            List<Object> list = this.w;
            if (i >= 0 && i < ((ArrayList) list).size() && list != null) {
                obj4 = list.get(i);
            }
            if ((obj4 instanceof GeneralCard) && (generalCard3 = (GeneralCard) obj4) != null && (albumCard2 = generalCard3.getAlbumCard()) != null && (albumInfo = albumCard2.getAlbumInfo()) != null) {
                ((TeenAlbumViewHolder) vh).bind(albumInfo, i3);
                return;
            }
            return;
        }
        if (vh instanceof C1306460jzd) {
            List<Object> list2 = this.w;
            if (i >= 0 && i < ((ArrayList) list2).size() && list2 != null) {
                obj2 = list2.get(i);
            } else {
                obj2 = null;
            }
            if (!(obj2 instanceof GeneralCard) || (generalCard2 = (GeneralCard) obj2) == null || (albumCard = generalCard2.getAlbumCard()) == null) {
                return;
            }
            List<Aweme> awemeList = albumCard.getAwemeList();
            if (awemeList == null) {
                awemeList = new ArrayList<>();
            }
            C1306460jzd c1306460jzd = (C1306460jzd) vh;
            TeenAlbumInfo albumInfo2 = albumCard.getAlbumInfo();
            boolean hasMore = albumCard.getHasMore();
            c1306460jzd.getClass();
            TextView textView = c1306460jzd.e;
            if (textView != null) {
                if (albumInfo2 != null) {
                    title = albumInfo2.getTitle();
                }
                textView.setText(title);
            }
            RecyclerView recyclerView = c1306460jzd.f;
            if (recyclerView == null) {
                return;
            }
            C1306450jzc c1306450jzc = new C1306450jzc(albumInfo2, awemeList, c1306460jzd.a.LLIIZ().get("channel_id"), c1306460jzd.a.LLIIZ().get("channel_title"), hasMore, c1306460jzd.a);
            c1306460jzd.g = c1306450jzc;
            recyclerView.setAdapter(c1306450jzc);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            recyclerView.setNestedScrollingEnabled(false);
            return;
        }
        if (vh instanceof C1306410jzY) {
            if (teenBlockItem == null) {
                return;
            }
            C1306410jzY c1306410jzY = (C1306410jzY) vh;
            c1306410jzY.getClass();
            List listLIZIZ = C0G0D.LIZIZ(teenBlockItem.getAlbums());
            if (c1306410jzY.g.size() == listLIZIZ.size()) {
                int size = c1306410jzY.g.size();
                for (int i4 = 0; i4 < size; i4++) {
                    if (!Intrinsics.areEqual(c1306410jzY.g.get(i4).getAlbumId(), ((TeenAlbumInfo) listLIZIZ.get(i4)).getAlbumId())) {
                        z2 = false;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
            c1306410jzY.g.clear();
            c1306410jzY.g.addAll(C0G0D.LIZIZ(teenBlockItem.getAlbums()));
            C1306380jzV c1306380jzV = c1306410jzY.f;
            List historyList = C0G0D.LIZIZ(teenBlockItem.getAlbums());
            c1306380jzV.getClass();
            Intrinsics.checkNotNullParameter(historyList, "historyList");
            c1306380jzV.d.clear();
            c1306380jzV.d.add(new Object());
            c1306380jzV.d.addAll(historyList);
            c1306380jzV.notifyDataSetChanged();
            Iterator<AbstractC1306360jzT> it = c1306380jzV.c.iterator();
            while (it.hasNext()) {
                it.next().c = false;
            }
            C1306380jzV c1306380jzV2 = c1306410jzY.f;
            c1306380jzV2.getClass();
            c1306380jzV2.b = teenBlockItem;
            if (z2) {
                return;
            }
            c1306410jzY.e.scrollToPosition(0);
            return;
        }
        if (vh instanceof C1307160k0l) {
            List<Object> list3 = this.w;
            if (i >= 0 && i < ((ArrayList) list3).size() && list3 != null) {
                obj = list3.get(i);
            } else {
                obj = null;
            }
            if (!(obj instanceof TeenBallSquareInfo) || (teenBallSquareInfo = (TeenBallSquareInfo) obj) == null) {
                return;
            }
            final C1307160k0l c1307160k0l = (C1307160k0l) vh;
            c1307160k0l.getClass();
            if (c1307160k0l.f == null) {
                String str2 = c1307160k0l.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://lynxview/?surl=");
                sb.append(str2);
                sb.append("&dynamic=3&use_gecko_first=1");
                c1307160k0l.e.loadUri(C1489330oka.LIZIZ(StringBuilderCache.release(sb)), null, null, new IBulletLifeCycle.Base() { // from class: X.0k94
                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        super.onKitViewCreate(uri, iKitViewService);
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadFail(Uri uri, Throwable e) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(e, "e");
                        super.onLoadFail(uri, e);
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, "teen_bullet_ball_block");
                        pairArr[1] = TuplesKt.to("status", 1);
                        pairArr[2] = TuplesKt.to("nativeBackup", 0);
                        String message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        pairArr[3] = TuplesKt.to("errorDesc", message);
                        C821360W3v.LIZJ("teen_mode_lynx_load_monitor", MapsKt__MapsKt.mapOf(pairArr));
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        super.onLoadUriSuccess(uri, iKitViewService);
                        C821360W3v.LIZJ("teen_mode_lynx_load_monitor", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, "teen_bullet_ball_block"), TuplesKt.to("status", 0)));
                        TeenBallSquareInfo teenBallSquareInfo2 = c1307160k0l.f;
                        if (teenBallSquareInfo2 != null) {
                            c1307160k0l.e.onEvent(new UpdateDataEvent(GsonUtil.toJson(teenBallSquareInfo2)));
                        }
                        C1526500piX.LIZ(c1307160k0l.e, iKitViewService);
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        super.onKitViewDestroy(uri, iKitViewService, th);
                    }
                });
            }
            c1307160k0l.f = teenBallSquareInfo;
            c1307160k0l.e.onEvent(new UpdateDataEvent(GsonUtil.toJson(teenBallSquareInfo)));
            return;
        }
        if (!(vh instanceof C1307150k0k)) {
            return;
        }
        List<Object> list4 = this.w;
        if (i >= 0 && i < ((ArrayList) list4).size() && list4 != null) {
            obj3 = list4.get(i);
        }
        if (!(obj3 instanceof GeneralCard) || (generalCard = (GeneralCard) obj3) == null || (guideCard = generalCard.getGuideCard()) == null) {
            return;
        }
        final C1307150k0k c1307150k0k = (C1307150k0k) vh;
        if (this.D && i3 == 0) {
            jLongValue = 5000;
            if (this.E == null) {
                this.E = Long.valueOf(System.currentTimeMillis());
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = this.E;
                Intrinsics.checkNotNull(l);
                jLongValue = 5000 - (jCurrentTimeMillis - l.longValue());
            }
        } else {
            jLongValue = 0;
        }
        c1307150k0k.getClass();
        c1307150k0k.l = i3;
        c1307150k0k.k = guideCard;
        TextView textView2 = c1307150k0k.f;
        String strLJI = guideCard.LJI();
        if (strLJI != null && strLJI.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(strLJI);
        }
        TextView textView3 = c1307150k0k.g;
        String strLJFF = guideCard.LJFF();
        if (strLJFF != null && strLJFF.length() != 0) {
            textView3.setVisibility(0);
            textView3.setText(strLJFF);
        } else {
            textView3.setVisibility(8);
        }
        String strLIZ = guideCard.LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            c1307150k0k.i.setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1307150k0k.i, R.id._3nk_res_0x7f0ac07f)).setText(strLIZ);
        } else {
            c1307150k0k.i.setVisibility(8);
        }
        UrlStruct urlStructLIZIZ = guideCard.LIZIZ();
        if (urlStructLIZIZ != null && (urlListImpl = urlStructLIZIZ.getUrlListImpl()) != null && (str = urlListImpl.get(0)) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.callerId("DiscoveryRecommendFragment");
            lightenImageRequestBuilderLoad.into(c1307150k0k.e);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
            lightenImageRequestBuilderLoad.display();
        }
        LinearLayout linearLayout = c1307150k0k.h;
        if (c1307150k0k.l == 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
        if (jLongValue > 0) {
            c1307150k0k.j.setVisibility(0);
            TimonTransmit.android_view_View_postDelayed(c1307150k0k.j, new Runnable() { // from class: X.0k0n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1307150k0k.j.setVisibility(8);
                }
            }, jLongValue);
        } else {
            c1307150k0k.j.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1307150k0k.d, new ACListenerS65S0100000_28(c1307150k0k, 83));
    }

    public final void LLLLZI(List<GeneralCard> data, TeenBallSquareInfo teenBallSquareInfo, int i) {
        int i2;
        TeenBlockItem teenBlockItem;
        Intrinsics.checkNotNullParameter(data, "data");
        int size = ((ArrayList) this.w).size();
        ((ArrayList) this.w).clear();
        this.y = null;
        if ((!data.isEmpty()) && (teenBlockItem = this.x) != null) {
            ((ArrayList) this.w).add(teenBlockItem);
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (teenBallSquareInfo != null) {
            ((ArrayList) this.w).add(teenBallSquareInfo);
            this.y = teenBallSquareInfo;
            i2++;
        }
        ((ArrayList) this.w).addAll(data);
        if (i > 0 && ((ArrayList) this.w).size() > i) {
            notifyItemRangeInserted(((ArrayList) this.w).size() - i, i);
        } else if (!data.isEmpty()) {
            notifyItemRangeChanged(i2, data.size());
        } else {
            notifyItemRangeChanged(0, i2);
            notifyItemRangeRemoved(i2, size - i2);
        }
    }
}
