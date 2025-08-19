package com.ss.android.ugc.aweme.music.adapter;

import X.AbstractC1334170kiK;
import X.C1018420cV3;
import X.C1242804mt;
import X.C1349350l6o;
import X.C1349360l6p;
import X.C1349960l7n;
import X.C1758780vlB;
import X.C2199391Avm;
import X.C2199591Aw6;
import X.C2199661AwD;
import X.C675250QTw;
import X.C821560W4p;
import X.InterfaceC1350070l7y;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.miniluna.MusicPluginGlueService;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.music.adapter.OriginMusicAdapter;
import com.ss.android.ugc.aweme.music.model.PerformanceInfoList;
import com.ss.android.ugc.aweme.musicdsp.FoldMusicInfo;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class OriginMusicAdapter extends AbstractC1334170kiK {
    public final Lazy A;
    public final InterfaceC1350070l7y v;
    public final int w;
    public RecyclerView x;
    public final ArrayList<Object> y;
    public int z;

    public void LLLLLZ(Object obj, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public RecyclerView.ViewHolder LLLLLZIL(int i, LayoutInflater layoutInflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.y.size();
    }

    public final void LLLZI() {
        if (LLLLZIL().length() > 0 && this.w == 1) {
            this.y.add(2);
        }
    }

    public final String LLLLZIL() {
        StringBuilder sb = StringBuilderCache.get();
        MusicPluginGlueService.LJ().LIZLLL();
        sb.append(C821560W4p.LIZ.LIZLLL());
        sb.append("&show_musician_card_in_sidebar=");
        sb.append(this.z);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.x = recyclerView;
    }

    public final Object LLLLZI(int i) {
        if (i >= 0 && i < this.y.size()) {
            return this.y.get(i);
        }
        return null;
    }

    public final Object LLLLLZL(String str) {
        Iterator<Object> it = this.y.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (str != null && (next instanceof MDMediaStruct) && Intrinsics.areEqual(((MDMediaStruct) next).getId(), str)) {
                return next;
            }
        }
        return null;
    }

    public final int LLLLZ(String str) {
        Iterator<Object> it = this.y.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (str != null && (next instanceof MDMediaStruct) && Intrinsics.areEqual(((MDMediaStruct) next).getId(), str)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (Intrinsics.areEqual(LLLLZI(i), (Object) 1)) {
            return 1;
        }
        if (Intrinsics.areEqual(LLLLZI(i), (Object) 2)) {
            return 2;
        }
        if (LLLLZI(i) instanceof OriginMusicDivideInfo) {
            return 3;
        }
        if (LLLLZI(i) instanceof OriginMusicClipsInfo) {
            return 4;
        }
        if (LLLLZI(i) instanceof PerformanceInfoList) {
            return 5;
        }
        if (Intrinsics.areEqual(LLLLZI(i), (Object) 6)) {
            return 6;
        }
        if (LLLLZI(i) instanceof Track) {
            return 7;
        }
        if (Intrinsics.areEqual(LLLLZI(i), (Object) 8)) {
            return 8;
        }
        if (LLLLZI(i) instanceof C1758780vlB) {
            return 9;
        }
        return super.getBasicItemViewType(i);
    }

    public C2199591Aw6 LLLLZLL(View itemView, InterfaceC1350070l7y interaction) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        return new C2199591Aw6(itemView, interaction);
    }

    public OriginMusicAdapter(InterfaceC1350070l7y mInteraction, int i) {
        Intrinsics.checkNotNullParameter(mInteraction, "mInteraction");
        this.v = mInteraction;
        this.w = i;
        this.y = new ArrayList<>();
        mInteraction.Ta();
        this.A = LazyKt__LazyJVMKt.lazy((OriginMusicAdapter$mDspKeva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.music.adapter.OriginMusicAdapter$mDspKeva$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Keva invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(AppContextManager.INSTANCE.getApplicationContext(), "music_dsp", 0);
            }
        });
        registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.1AIm
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                OriginMusicAdapter originMusicAdapter = this.LIZ;
                originMusicAdapter.getItemCount();
                originMusicAdapter.getClass();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i2, int i3) {
                OriginMusicAdapter originMusicAdapter = this.LIZ;
                originMusicAdapter.getItemCount();
                originMusicAdapter.getClass();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i2, int i3) {
                OriginMusicAdapter originMusicAdapter = this.LIZ;
                originMusicAdapter.getItemCount();
                originMusicAdapter.getClass();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i2, int i3) {
                OriginMusicAdapter originMusicAdapter = this.LIZ;
                originMusicAdapter.getItemCount();
                originMusicAdapter.getClass();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i2, int i3, int i4) {
                OriginMusicAdapter originMusicAdapter = this.LIZ;
                originMusicAdapter.getItemCount();
                originMusicAdapter.getClass();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i2, int i3, Object obj) {
                OriginMusicAdapter originMusicAdapter = this.LIZ;
                originMusicAdapter.getItemCount();
                originMusicAdapter.getClass();
            }
        });
    }

    public final void LLLLZLLIL(String id, boolean z) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<Object> it = this.y.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if ((next instanceof MDMediaStruct) && Intrinsics.areEqual(((MDMediaStruct) next).getId(), id)) {
                if (i != -1) {
                    RecyclerView recyclerView = this.x;
                    if (recyclerView != null) {
                        viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                    } else {
                        viewHolderFindViewHolderForAdapterPosition = null;
                    }
                    if (viewHolderFindViewHolderForAdapterPosition instanceof C2199591Aw6) {
                        ((C2199591Aw6) viewHolderFindViewHolderForAdapterPosition).m2(z, true);
                        return;
                    } else {
                        notifyItemChanged(i);
                        return;
                    }
                }
                return;
            }
            i++;
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        Intrinsics.checkNotNull(layoutInflaterFrom);
        RecyclerView.ViewHolder viewHolderLLLLLZIL = LLLLLZIL(i, layoutInflaterFrom, parent);
        if (viewHolderLLLLLZIL != null) {
            return viewHolderLLLLLZIL;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2b25, parent, false);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            return LLLLZLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.v);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2b67, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        return new C1349960l7n(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.v);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2bdc, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                    return new C675250QTw(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.v);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2bdd, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                return new C1242804mt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2b66, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
            return new C2199391Avm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2bdf, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
        return new C2199661AwD(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, this.v.Ch());
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        FoldMusicInfo foldMusicInfo;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object objLLLLZI = LLLLZI(i);
        LLLLLZ(objLLLLZI, holder);
        MusicModel musicModelConvertToMusicModel = null;
        boolean z = true;
        if ((holder instanceof C2199591Aw6) && (objLLLLZI instanceof MDMediaStruct)) {
            MDMediaStruct mDMediaStruct = (MDMediaStruct) objLLLLZI;
            boolean zAreEqual = Intrinsics.areEqual(mDMediaStruct.getMediaType(), "2");
            C2199591Aw6 c2199591Aw6 = (C2199591Aw6) holder;
            MDMusic music = mDMediaStruct.getMusic();
            if (music != null) {
                musicModelConvertToMusicModel = music.convertToMusicModel();
            }
            if (!Intrinsics.areEqual(mDMediaStruct.getId(), this.v.Pg()) || !this.v.isPlaying()) {
                z = false;
            }
            c2199591Aw6.h2(musicModelConvertToMusicModel, z, zAreEqual, mDMediaStruct);
            return;
        }
        if ((holder instanceof C675250QTw) && (objLLLLZI instanceof OriginMusicClipsInfo)) {
            C675250QTw c675250QTw = (C675250QTw) holder;
            OriginMusicClipsInfo musicClips = (OriginMusicClipsInfo) objLLLLZI;
            c675250QTw.getClass();
            Intrinsics.checkNotNullParameter(musicClips, "musicClips");
            c675250QTw.b = musicClips.getMediaStruct();
            DuxTextView duxTextView = c675250QTw.c;
            if (duxTextView != null) {
                duxTextView.setText(c675250QTw.itemView.getContext().getString(R.string.__res_0x7f116fab, String.valueOf(musicClips.getCount())));
            }
            MDMediaStruct mDMediaStruct2 = c675250QTw.b;
            if (mDMediaStruct2 != null && (foldMusicInfo = mDMediaStruct2.getFoldMusicInfo()) != null && foldMusicInfo.isExpend()) {
                ImageView imageView = c675250QTw.d;
                if (imageView == null) {
                    return;
                }
                imageView.setRotation(180.0f);
                return;
            }
            ImageView imageView2 = c675250QTw.d;
            if (imageView2 == null) {
                return;
            }
            imageView2.setRotation(0.0f);
            return;
        }
        if ((holder instanceof C1242804mt) && (objLLLLZI instanceof OriginMusicDivideInfo)) {
            C1242804mt c1242804mt = (C1242804mt) holder;
            OriginMusicDivideInfo info = (OriginMusicDivideInfo) objLLLLZI;
            c1242804mt.getClass();
            Intrinsics.checkNotNullParameter(info, "info");
            String type = info.getType();
            if (!Intrinsics.areEqual(type, "音乐") && !Intrinsics.areEqual(type, "合作")) {
                TextView textView = c1242804mt.a;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            } else {
                TextView textView2 = c1242804mt.a;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                TextView textView3 = c1242804mt.a;
                if (textView3 != null) {
                    textView3.setText(info.getType());
                }
                TextView textView4 = c1242804mt.a;
                if (textView4 != null) {
                    textView4.setContentDescription(info.getType());
                }
            }
            if (Intrinsics.areEqual(info.isFold(), Boolean.TRUE)) {
                View view = c1242804mt.b;
                if (view == null) {
                    return;
                }
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060007));
                return;
            }
            View view2 = c1242804mt.b;
            if (view2 == null) {
                return;
            }
            view2.setBackground(ContextCompat.getDrawable(view2.getContext(), R.drawable.__res_0x7f084eb5));
            return;
        }
        if (holder instanceof C2199661AwD) {
            C2199661AwD c2199661AwD = (C2199661AwD) holder;
            DmtTextView dmtTextView = c2199661AwD.f;
            if (dmtTextView != null) {
                dmtTextView.setText(c2199661AwD.itemView.getContext().getString(R.string.__res_0x7f116fae, String.valueOf(0)));
            }
            ViewGroup viewGroup = c2199661AwD.d;
            if (viewGroup == null) {
                return;
            }
            viewGroup.setVisibility(8);
            return;
        }
        if (holder instanceof C2199391Avm) {
            C2199391Avm c2199391Avm = (C2199391Avm) holder;
            c2199391Avm.h2(LLLLZIL());
            String uri = LLLLZIL();
            Intrinsics.checkNotNullParameter(uri, "uri");
            c2199391Avm.a.loadUri(BulletUriBuilder.oldToNew(uri), null, c2199391Avm.b, new C1018420cV3());
            return;
        }
        if (!(holder instanceof C1349960l7n) || !(objLLLLZI instanceof PerformanceInfoList)) {
            return;
        }
        ((C1349960l7n) holder).h2((PerformanceInfoList) objLLLLZI);
    }

    public void LLLLZLLLI(PerformanceInfoList performanceInfoList, List<MDMediaStruct> mediaStructList, String type, boolean z, List<Track> list, Boolean bool) {
        boolean z2;
        List<MDMediaStruct> subMusics;
        FoldMusicInfo foldMusicInfo;
        String foldMusicType;
        String foldMusicType2;
        String foldMusicType3;
        Intrinsics.checkNotNullParameter(mediaStructList, "mediaStructList");
        Intrinsics.checkNotNullParameter(type, "type");
        this.y.clear();
        LLLZI();
        if (performanceInfoList != null && performanceInfoList.isValid()) {
            this.y.add(performanceInfoList);
        }
        ArrayList arrayList = new ArrayList();
        if (performanceInfoList != null && performanceInfoList.isValid()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            Iterator<T> it = mediaStructList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                FoldMusicInfo foldMusicInfo2 = ((MDMediaStruct) next).getFoldMusicInfo();
                if (foldMusicInfo2 != null) {
                    foldMusicType3 = foldMusicInfo2.getFoldMusicType();
                } else {
                    foldMusicType3 = null;
                }
                if (Intrinsics.areEqual(foldMusicType3, "音乐")) {
                    if (next != null) {
                        arrayList.add(next);
                    }
                }
            }
        }
        Iterator<T> it2 = mediaStructList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            FoldMusicInfo foldMusicInfo3 = ((MDMediaStruct) next2).getFoldMusicInfo();
            if (foldMusicInfo3 != null) {
                foldMusicType2 = foldMusicInfo3.getFoldMusicType();
            } else {
                foldMusicType2 = null;
            }
            if (Intrinsics.areEqual(foldMusicType2, "合作")) {
                if (next2 != null) {
                    arrayList.add(next2);
                }
            }
        }
        for (MDMediaStruct mDMediaStruct : mediaStructList) {
            if (arrayList.contains(mDMediaStruct) && (foldMusicInfo = mDMediaStruct.getFoldMusicInfo()) != null && (foldMusicType = foldMusicInfo.getFoldMusicType()) != null) {
                this.y.add(new OriginMusicDivideInfo(foldMusicType, null));
            }
            this.y.add(mDMediaStruct);
            FoldMusicInfo foldMusicInfo4 = mDMediaStruct.getFoldMusicInfo();
            if (foldMusicInfo4 != null && (subMusics = foldMusicInfo4.getSubMusics()) != null) {
                this.y.add(new OriginMusicClipsInfo(mDMediaStruct, subMusics.size()));
                FoldMusicInfo foldMusicInfo5 = mDMediaStruct.getFoldMusicInfo();
                if (foldMusicInfo5 != null && foldMusicInfo5.isExpend()) {
                    ArrayList<Object> arrayList2 = this.y;
                    Boolean bool2 = Boolean.TRUE;
                    arrayList2.add(new OriginMusicDivideInfo(null, bool2));
                    this.y.addAll(subMusics);
                    this.y.add(new OriginMusicDivideInfo(null, bool2));
                }
            }
        }
        notifyDataSetChanged();
        if (z) {
            C1349360l6p.LIZ();
            C1349350l6o.LJIIJJI(type);
        }
    }
}
