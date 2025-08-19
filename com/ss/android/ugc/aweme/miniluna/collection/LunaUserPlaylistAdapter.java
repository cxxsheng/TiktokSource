package com.ss.android.ugc.aweme.miniluna.collection;

import X.AbstractC1334170kiK;
import X.AbstractC2190221Agz;
import X.AbstractC2190231Ah0;
import X.C0US4;
import X.C1374705Jm;
import X.C2190241Ah1;
import X.C2190291Ah6;
import X.C2191601AjD;
import X.InterfaceC2190251Ah2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DisableMiniDiversion;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.miniluna.collection.viewHolder.PlaylistViewHolder;
import com.ss.android.ugc.aweme.miniluna.vip.ILunaPayService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes42.dex */
public final class LunaUserPlaylistAdapter extends AbstractC1334170kiK {
    public boolean B;
    public final InterfaceC2190251Ah2 v;
    public final ArrayList<AbstractC2190231Ah0> w = new ArrayList<>();
    public final ArrayList<SongListInfo> x = new ArrayList<>();
    public final ArrayList<SongListInfo> y = new ArrayList<>();
    public final ArrayList<SongListInfo> z = new ArrayList<>();
    public String A = "";

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.w.size();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ItemUpdatePayLoad {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ItemUpdatePayLoad[] $VALUES;
        public static final ItemUpdatePayLoad PlayingStatus;

        public static EnumEntries<ItemUpdatePayLoad> getEntries() {
            return $ENTRIES;
        }

        public static ItemUpdatePayLoad[] values() {
            return (ItemUpdatePayLoad[]) $VALUES.clone();
        }

        static {
            ItemUpdatePayLoad itemUpdatePayLoad = new ItemUpdatePayLoad();
            PlayingStatus = itemUpdatePayLoad;
            ItemUpdatePayLoad[] itemUpdatePayLoadArr = {itemUpdatePayLoad};
            $VALUES = itemUpdatePayLoadArr;
            $ENTRIES = EnumEntriesKt.enumEntries(itemUpdatePayLoadArr);
        }

        public static ItemUpdatePayLoad valueOf(String str) {
            return (ItemUpdatePayLoad) Enum.valueOf(ItemUpdatePayLoad.class, str);
        }
    }

    public final void LLLLLZL() {
        ILunaPayService iLunaPayService;
        boolean z;
        boolean z2;
        boolean z3;
        final ArrayList arrayList = new ArrayList();
        if ((!GuideUseLunaUtils.LJIL(false) && !DisableMiniDiversion.LIZIZ()) || ((iLunaPayService = (ILunaPayService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ILunaPayService.class))) != null && iLunaPayService.LJ())) {
            arrayList.add(new C2190291Ah6());
        }
        if (!this.z.isEmpty()) {
            arrayList.add(new AbstractC2190231Ah0() { // from class: X.1Ah5
            });
            ArrayList<SongListInfo> arrayList2 = this.z;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator<SongListInfo> it = arrayList2.iterator();
            while (it.hasNext()) {
                SongListInfo next = it.next();
                boolean zAreEqual = Intrinsics.areEqual(this.A, next.getId());
                if (Intrinsics.areEqual(this.A, next.getId())) {
                    z3 = this.B;
                } else {
                    z3 = false;
                }
                arrayList3.add(new C2190241Ah1(next, new C0US4(zAreEqual, z3)));
            }
            arrayList.addAll(arrayList3);
        }
        arrayList.add(new AbstractC2190231Ah0() { // from class: X.1Ah4
        });
        ArrayList<SongListInfo> arrayList4 = this.x;
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator<SongListInfo> it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            SongListInfo next2 = it2.next();
            boolean zAreEqual2 = Intrinsics.areEqual(this.A, next2.getId());
            if (Intrinsics.areEqual(this.A, next2.getId())) {
                z2 = this.B;
            } else {
                z2 = false;
            }
            arrayList5.add(new C2190241Ah1(next2, new C0US4(zAreEqual2, z2)));
        }
        arrayList.addAll(arrayList5);
        if (!this.y.isEmpty()) {
            arrayList.add(new AbstractC2190231Ah0() { // from class: X.1Ah3
            });
            ArrayList<SongListInfo> arrayList6 = this.y;
            ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
            Iterator<SongListInfo> it3 = arrayList6.iterator();
            while (it3.hasNext()) {
                SongListInfo next3 = it3.next();
                boolean zAreEqual3 = Intrinsics.areEqual(this.A, next3.getId());
                if (Intrinsics.areEqual(this.A, next3.getId())) {
                    z = this.B;
                } else {
                    z = false;
                }
                arrayList7.add(new C2190241Ah1(next3, new C0US4(zAreEqual3, z)));
            }
            arrayList.addAll(arrayList7);
        }
        final ArrayList<AbstractC2190231Ah0> arrayList8 = this.w;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(arrayList8, arrayList) { // from class: X.1Agx
            public final List<Object> a;
            public final List<Object> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(arrayList8, "oldList");
                Intrinsics.checkNotNullParameter(arrayList, "newList");
                this.a = arrayList8;
                this.b = arrayList;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                Object obj = this.a.get(i);
                Object obj2 = this.b.get(i2);
                if ((obj instanceof C2190241Ah1) && (obj2 instanceof C2190241Ah1)) {
                    return Intrinsics.areEqual(((C2190241Ah1) obj).LIZIZ, ((C2190241Ah1) obj2).LIZIZ);
                }
                return Intrinsics.areEqual(obj.getClass(), obj2.getClass());
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                Object obj = this.a.get(i);
                Object obj2 = this.b.get(i2);
                if ((obj instanceof C2190241Ah1) && (obj2 instanceof C2190241Ah1)) {
                    SongListInfo songListInfo = ((C2190241Ah1) obj).LIZIZ;
                    SongListInfo songListInfo2 = ((C2190241Ah1) obj2).LIZIZ;
                    if (Intrinsics.areEqual(songListInfo.getId(), songListInfo2.getId()) && songListInfo.isCollected() == songListInfo2.isCollected() && songListInfo.isInvalid() == songListInfo2.isInvalid() && Intrinsics.areEqual(songListInfo.getTitle(), songListInfo2.getTitle())) {
                        return true;
                    }
                    return false;
                }
                return Intrinsics.areEqual(obj.getClass(), obj2.getClass());
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        diffResultCalculateDiff.dispatchUpdatesTo(this);
        this.w.clear();
        this.w.addAll(arrayList);
    }

    public LunaUserPlaylistAdapter(InterfaceC2190251Ah2 interfaceC2190251Ah2) {
        this.v = interfaceC2190251Ah2;
    }

    public final void LLLLLZIL(SongListInfo songListInfo) {
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        Iterator<SongListInfo> it = this.x.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getId(), songListInfo.getId())) {
                if (i >= 0) {
                    this.x.remove(i);
                    this.x.add(i, songListInfo);
                    LLLLLZL();
                    return;
                }
                return;
            }
            i++;
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i < this.w.size() && i >= 0) {
            int i2 = this.w.get(i).LIZ;
            if (i2 != 0 && i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4) {
                return super.getItemViewType(i);
            }
            return this.w.get(i).LIZ;
        }
        return super.getItemViewType(i);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC2190221Agz abstractC2190221Agz;
        if ((viewHolder instanceof AbstractC2190221Agz) && (abstractC2190221Agz = (AbstractC2190221Agz) viewHolder) != null) {
            AbstractC2190231Ah0 abstractC2190231Ah0 = this.w.get(i);
            Intrinsics.checkNotNullExpressionValue(abstractC2190231Ah0, "get(...)");
            abstractC2190221Agz.h2(abstractC2190231Ah0);
        }
    }

    public final void LLLLLZ(String playlistId, boolean z) {
        ArrayList<SongListInfo> arrayList;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        if (z) {
            arrayList = this.x;
        } else {
            arrayList = this.y;
        }
        Iterator<SongListInfo> it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getId(), playlistId)) {
                if (i >= 0) {
                    arrayList.remove(i);
                    LLLLLZL();
                    return;
                }
                return;
            }
            i++;
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0 && i != 1) {
            if (i != 3) {
                if (i != 4) {
                    InterfaceC2190251Ah2 interfaceC2190251Ah2 = this.v;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2450, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new PlaylistViewHolder(interfaceC2190251Ah2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
            } else {
                InterfaceC2190251Ah2 interfaceC2190251Ah22 = this.v;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d244f, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                return new C2191601AjD(interfaceC2190251Ah22, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }
        }
        InterfaceC2190251Ah2 interfaceC2190251Ah23 = this.v;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2451, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new C1374705Jm(interfaceC2190251Ah23, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        AbstractC2190221Agz abstractC2190221Agz;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (getItemViewType(i) == Integer.MIN_VALUE) {
            onBindFooterViewHolder(holder);
            return;
        }
        if (payloads.isEmpty()) {
            onBindBasicViewHolder(holder, i);
            return;
        }
        for (Object obj : payloads) {
            ItemUpdatePayLoad itemUpdatePayLoad = null;
            if ((holder instanceof AbstractC2190221Agz) && (abstractC2190221Agz = (AbstractC2190221Agz) holder) != null) {
                AbstractC2190231Ah0 abstractC2190231Ah0 = this.w.get(i);
                Intrinsics.checkNotNullExpressionValue(abstractC2190231Ah0, "get(...)");
                AbstractC2190231Ah0 abstractC2190231Ah02 = abstractC2190231Ah0;
                if (obj instanceof ItemUpdatePayLoad) {
                    itemUpdatePayLoad = (ItemUpdatePayLoad) obj;
                }
                abstractC2190221Agz.i2(abstractC2190231Ah02, itemUpdatePayLoad);
            }
        }
    }
}
