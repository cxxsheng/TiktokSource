package com.ss.android.ugc.aweme.music.v2.widgets;

import X.AbstractC1336680kmN;
import X.AbstractC1336940kmn;
import X.C1312804yB;
import X.C1332240kfD;
import X.C1332290kfI;
import X.C1333650khU;
import X.C1336660kmL;
import X.C1336710kmQ;
import X.C1336720kmR;
import X.C1336780kmX;
import X.C1336790kmY;
import X.C1336800kmZ;
import X.C1336870kmg;
import X.C1336950kmo;
import X.C1748690vUu;
import X.C2234501CQz;
import X.InterfaceC1336850kme;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.AwemeMaterialUtil;
import com.ss.android.ugc.aweme.music.ab.MusicMultiCardStyle;
import com.ss.android.ugc.aweme.music.model.MusicInterestData;
import com.ss.android.ugc.aweme.music.model.template.AwemeTemplate;
import com.ss.android.ugc.aweme.music.model.template.LvTemplateAweme;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.v2.ui.MusicDetailHeaderRelatedTipsViewHolder;
import com.ss.android.ugc.aweme.music.v2.ui.MusicDetailHeaderScrollViewHolder;
import com.ss.android.ugc.aweme.music.v2.ui.MusicDetailHeaderSelectViewHolder;
import com.ss.android.ugc.aweme.music.v2.ui.MusicDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.music.v2.ui.MusicDetailInterestViewHolder;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailFeedViewModel;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailViewModel;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicInterestViewModel;
import com.ss.android.ugc.aweme.music.viewholder.TemplateViewHolder;
import com.ss.android.ugc.aweme.musicdsp.MusicDetailHeaderPageData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class MusicDetailRVAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1333650khU a;
    public final MusicDetailRecyclerView b;
    public final MusicDetailFragmentData c;
    public final MusicDetailHeaderPageData d;
    public final LifecycleOwner e;
    public final ViewModelProvider f;
    public final List<InterfaceC1336850kme> g;
    public AbstractC1336680kmN h;
    public boolean i;
    public boolean j;
    public Function0<Unit> k;
    public final ArrayList<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final MusicDetailViewModel f11418m;
    public final MusicDetailFeedViewModel n;
    public final MusicInterestViewModel o;
    public final C1336660kmL p;
    public boolean q;

    public final boolean LLLLLIL() {
        if (C1336870kmg.LIZ() && !this.q) {
            return true;
        }
        return false;
    }

    public final int LLLLJI() {
        if ((!LLLLLIL() || !C1748690vUu.LIZIZ(this.p.d.getValue())) && !LLLLL()) {
            return 1;
        }
        return 2;
    }

    public final boolean LLLLL() {
        MusicInterestData value = this.o.b.getValue();
        if ((value != null && value.LJ()) || Intrinsics.areEqual(this.o.c.getValue(), C1336720kmR.LIZ) || this.j) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2;
        if (!C1336870kmg.LIZ()) {
            int size = ((ArrayList) this.g).size() + 2;
            if (LLLLL()) {
                return size + 1;
            }
            return size;
        }
        int size2 = ((ArrayList) this.g).size();
        if (LLLLLIL() && C1748690vUu.LIZIZ(this.p.d.getValue())) {
            i = 3;
        }
        int i2 = size2 + i;
        if (LLLLL()) {
            return i2 + 1;
        }
        return i2;
    }

    public final void LLLLLILLIL(final List<? extends InterfaceC1336850kme> newCardsList) {
        Intrinsics.checkNotNullParameter(newCardsList, "newCardsList");
        if (this.b.isComputingLayout()) {
            TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0kmd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLLLLJIL(newCardsList);
                }
            });
        } else {
            LLLLLJIL(newCardsList);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        C1332240kfD c1332240kfD;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof AbstractC1336940kmn) {
            ((AbstractC1336940kmn) holder).i2();
        }
        if ((holder instanceof C1332240kfD) && (c1332240kfD = (C1332240kfD) holder) != null) {
            Object value = c1332240kfD.z.getValue();
            if (value != null) {
                EventBusWrapper.unregister(value);
            }
            c1332240kfD.B = null;
        }
    }

    public final int LLLLIL(int i) {
        ArrayList arrayList = (ArrayList) this.g;
        if (arrayList.size() <= i) {
            arrayList = null;
        }
        if (arrayList == null) {
            return 2;
        }
        C1333650khU c1333650khU = this.a;
        InterfaceC1336850kme feedCard = (InterfaceC1336850kme) arrayList.get(i);
        c1333650khU.getClass();
        Intrinsics.checkNotNullParameter(feedCard, "feedCard");
        if (feedCard instanceof C1336780kmX) {
            Aweme awemeLIZ = ((C1336780kmX) feedCard).LIZ.LIZ();
            if (awemeLIZ instanceof LvTemplateAweme) {
                return 3;
            }
            if (!(awemeLIZ instanceof AwemeTemplate)) {
                return 2;
            }
            return 4;
        }
        if (feedCard instanceof C1336790kmY) {
            return 7;
        }
        if (feedCard instanceof C1336950kmo) {
            return 8;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (!C1336870kmg.LIZ()) {
            if (i == 0) {
                return 0;
            }
            if (i == getItemCount() - 1) {
                return 1;
            }
            if (LLLLL() && i == 1) {
                return 5;
            }
            return LLLLIL(i - LLLLJI());
        }
        if (LLLLLIL()) {
            if (i == 0) {
                return 6;
            }
            if (i == 1 && C1748690vUu.LIZIZ(this.p.d.getValue())) {
                return 9;
            }
        } else {
            if (i == 0) {
                return 0;
            }
            if (i == 1 && LLLLL()) {
                return 5;
            }
        }
        if (i == getItemCount() - 1) {
            return 1;
        }
        return LLLLIL(i - LLLLJI());
    }

    public final void LLLLLJIL(List<? extends InterfaceC1336850kme> list) {
        if (((ArrayList) this.g).isEmpty()) {
            ((ArrayList) this.g).addAll(list);
            notifyItemRangeInserted(LLLLJI(), list.size());
            return;
        }
        List listMinus = CollectionsKt___CollectionsKt.minus((Iterable) list, (Iterable) CollectionsKt___CollectionsKt.toSet(this.g));
        if (listMinus.isEmpty()) {
            return;
        }
        if (listMinus.size() + ((ArrayList) this.g).size() == list.size()) {
            ((ArrayList) this.g).addAll(listMinus);
            notifyItemRangeInserted((((ArrayList) this.g).size() - listMinus.size()) + LLLLJI(), listMinus.size());
            return;
        }
        ArrayList arrayList = (ArrayList) this.g;
        arrayList.clear();
        arrayList.addAll(list);
        if (C1336870kmg.LIZ.LIZLLL()) {
            notifyItemRangeChanged(LLLLJI(), ((ArrayList) this.g).size());
        } else {
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    if (i != 6) {
                        if (i != 8) {
                            if (i != 9) {
                                C1333650khU c1333650khU = this.a;
                                c1333650khU.getClass();
                                if (i != 3 && i != 4) {
                                    View viewLIZIZ = C2234501CQz.LIZIZ(parent.getContext(), R.layout.__res_0x7f0d2658, parent, false, -1);
                                    Intrinsics.checkNotNull(viewLIZIZ);
                                    return new C1332240kfD(viewLIZIZ, c1333650khU.LIZJ, c1333650khU.LJ);
                                }
                                View viewLIZIZ2 = C2234501CQz.LIZIZ(parent.getContext(), R.layout.__res_0x7f0d265d, parent, false, -1);
                                Intrinsics.checkNotNull(viewLIZIZ2);
                                return new TemplateViewHolder(viewLIZIZ2, c1333650khU.LIZ, c1333650khU.LIZJ, c1333650khU.LJ);
                            }
                            View viewLIZIZ3 = C2234501CQz.LIZIZ(parent.getContext(), R.layout.__res_0x7f0d264c, parent, false, -1);
                            Intrinsics.checkNotNullExpressionValue(viewLIZIZ3, "getView(...)");
                            MusicDetailFragmentData musicDetailFragmentData = this.c;
                            musicDetailFragmentData.setMusicCardType(3);
                            return new MusicDetailHeaderScrollViewHolder(viewLIZIZ3, musicDetailFragmentData, this.d, this.e, this.f);
                        }
                        return new AbstractC1336940kmn(parent) { // from class: X.0kmb
                            /* JADX WARN: Illegal instructions before constructor call */
                            {
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                View viewLIZIZ4 = C2234501CQz.LIZIZ(parent.getContext(), R.layout.__res_0x7f0d265a, parent, false, -1);
                                Intrinsics.checkNotNullExpressionValue(viewLIZIZ4, "getView(...)");
                                super(viewLIZIZ4);
                            }
                        };
                    }
                    MusicDetailHeaderRelatedTipsViewHolder musicDetailHeaderRelatedTipsViewHolder = new MusicDetailHeaderRelatedTipsViewHolder(parent);
                    MusicDetailFragmentData pageData = this.c;
                    Intrinsics.checkNotNullParameter(pageData, "pageData");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "single_song");
                    eventMapBuilderNewBuilder.appendParam("from_group_id", pageData.getAwemeId());
                    eventMapBuilderNewBuilder.appendParam("is_trends_page", "0");
                    eventMapBuilderNewBuilder.appendParam("music_id", pageData.getMusicId());
                    Lazy lazy = AwemeMaterialUtil.LIZ;
                    eventMapBuilderNewBuilder.appendParam("item_sucai_type", AwemeMaterialUtil.LIZIZ(pageData.getAweme()));
                    eventMapBuilderNewBuilder.appendParam("not_available_reason", pageData.getMusicUnavailableReason());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("music_not_available_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.v2.ui.MusicDetailHeaderRelatedTipsViewHolder", "com.ss.android.ugc.aweme.music.v2.ui.MusicDetailHeaderRelatedTipsViewHolder", "mobInvalidMusicPageShow", "(Lcom/ss/android/ugc/aweme/music/pagedata/MusicDetailFragmentData;)V", "0");
                    return musicDetailHeaderRelatedTipsViewHolder;
                }
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new MusicDetailInterestViewHolder(context, this.f, this.e);
            }
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            return new C1332290kfI(context2, this.c);
        }
        if (this.c.isMultiDetail()) {
            int iLIZ = MusicMultiCardStyle.LIZ();
            if (iLIZ != 0 && iLIZ != 1) {
                View viewLIZIZ4 = C2234501CQz.LIZIZ(parent.getContext(), R.layout.__res_0x7f0d264e, parent, false, -1);
                Intrinsics.checkNotNullExpressionValue(viewLIZIZ4, "getView(...)");
                return new MusicDetailHeaderSelectViewHolder(viewLIZIZ4, this.c, this.d, this.e, this.f);
            }
            View viewLIZIZ5 = C2234501CQz.LIZIZ(parent.getContext(), R.layout.__res_0x7f0d264c, parent, false, -1);
            Intrinsics.checkNotNullExpressionValue(viewLIZIZ5, "getView(...)");
            MusicDetailFragmentData musicDetailFragmentData2 = this.c;
            musicDetailFragmentData2.setMusicCardType(Integer.valueOf(MusicMultiCardStyle.LIZ()));
            return new MusicDetailHeaderScrollViewHolder(viewLIZIZ5, musicDetailFragmentData2, this.d, this.e, this.f);
        }
        View viewLIZIZ6 = C2234501CQz.LIZIZ(parent.getContext(), R.layout.__res_0x7f0d2645, parent, false, -1);
        Intrinsics.checkNotNull(viewLIZIZ6);
        return new MusicDetailHeaderViewHolder(viewLIZIZ6, this.c, this.d, this.e, this.f);
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0091  */
    /* JADX WARN: Type inference failed for: r1v18, types: [X.05N3] */
    /* JADX WARN: Type inference failed for: r1v20, types: [X.05N4] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r20, int r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1106
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.v2.widgets.MusicDetailRVAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public MusicDetailRVAdapter(C1333650khU itemFactory, MusicDetailRecyclerView recyclerView, MusicDetailFragmentData pageData, MusicDetailHeaderPageData headerPageData, LifecycleOwner lifecycleOwner, ViewModelProvider viewModelProvider) {
        Intrinsics.checkNotNullParameter(itemFactory, "itemFactory");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(headerPageData, "headerPageData");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        this.a = itemFactory;
        this.b = recyclerView;
        this.c = pageData;
        this.d = headerPageData;
        this.e = lifecycleOwner;
        this.f = viewModelProvider;
        this.g = new ArrayList();
        this.h = C1336710kmQ.LIZ;
        this.l = new ArrayList<>();
        MusicDetailViewModel musicDetailViewModel = (MusicDetailViewModel) viewModelProvider.get(MusicDetailViewModel.class);
        this.f11418m = musicDetailViewModel;
        MusicDetailFeedViewModel musicDetailFeedViewModel = (MusicDetailFeedViewModel) viewModelProvider.get(MusicDetailFeedViewModel.class);
        this.n = musicDetailFeedViewModel;
        MusicInterestViewModel musicInterestViewModel = (MusicInterestViewModel) viewModelProvider.get(MusicInterestViewModel.class);
        this.o = musicInterestViewModel;
        C1336660kmL c1336660kmL = (C1336660kmL) viewModelProvider.get(C1336660kmL.class);
        this.p = c1336660kmL;
        this.q = C1336800kmZ.LJI(pageData);
        if (LLLLLIL()) {
            c1336660kmL.d.observe(lifecycleOwner, new C1312804yB(new ALambdaS912S0100000_28(this, 290)));
        } else if (pageData.isMultiDetail()) {
            musicDetailViewModel.d.observe(lifecycleOwner, new C1312804yB(new ALambdaS912S0100000_28(this, 291)));
        } else {
            musicDetailViewModel.f.observe(lifecycleOwner, new C1312804yB(new ALambdaS912S0100000_28(this, 292)));
            musicDetailViewModel.g.observe(lifecycleOwner, new C1312804yB(new ALambdaS912S0100000_28(this, 293)));
        }
        musicDetailFeedViewModel.e.observe(lifecycleOwner, new C1312804yB(new ALambdaS912S0100000_28(this, 288)));
        musicInterestViewModel.c.observe(lifecycleOwner, new C1312804yB(new ALambdaS912S0100000_28(this, 289)));
    }
}
