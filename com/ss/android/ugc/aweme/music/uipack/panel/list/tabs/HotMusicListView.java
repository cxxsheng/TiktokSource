package com.ss.android.ugc.aweme.music.uipack.panel.list.tabs;

import X.C08NG;
import X.C0XNL;
import X.C1DTK;
import X.C1DTM;
import X.C1DTO;
import X.C533690Kpg;
import X.InterfaceC1344650kzE;
import X.InterfaceC2199501Avx;
import X.InterfaceC2260511DTa;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class HotMusicListView extends BaseMusicListView<C1DTK> {
    public TextView B;
    public ViewGroup C;
    public final Lazy D;

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public int getContainerLayoutId() {
        return R.layout.__res_0x7f0d02fd;
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public int getCurrentMusicSelectTab() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public int getRecyclerViewLayoutId() {
        return R.id.wrj;
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public String getTabName() {
        return "hot";
    }

    @Override // X.InterfaceC2260521DTb
    public final void refreshData() {
        LJIILL();
    }

    public final C533690Kpg getHotMusicManager() {
        return (C533690Kpg) this.D.getValue();
    }

    public final void LJIILJJIL() {
        String mid;
        Music music;
        C1DTK adapter = getAdapter();
        adapter.LLLLLILLIL();
        MusicBuzModel currentSelectMusic = getCurrentSelectMusic();
        if (currentSelectMusic == null || (music = currentSelectMusic.getMusic()) == null || (mid = music.getMid()) == null) {
            mid = "";
        }
        int iLLLLLL = adapter.LLLLLL(mid);
        adapter.LLLLLLL(iLLLLLL, false);
        adapter.LLLLLLLLL(iLLLLLL, false);
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    /* renamed from: getAdapter */
    public RecyclerView.Adapter<?> mo945getAdapter() {
        final C533690Kpg hotMusicManager = getHotMusicManager();
        final int musicLyricsStatus = getMusicLyricsStatus();
        final int musicStickerStatus = getMusicStickerStatus();
        final InterfaceC2260511DTa musicPanelListConfig = getMusicPanelListConfig();
        final C08NG itemClickListenerImpl = getItemClickListenerImpl();
        C1DTM c1dtm = new C1DTM(hotMusicManager, musicLyricsStatus, musicStickerStatus, musicPanelListConfig, itemClickListenerImpl) { // from class: X.1DTK
            public final C533690Kpg u;
            public final Map<String, Boolean> v;

            @Override // X.AbstractC2258921DMx, X.C1D2B
            public final int getBasicItemCount() {
                if (C2381809Ev.LIZ(this.i)) {
                    int i = C2260721DTv.a;
                    return 9;
                }
                return super.getBasicItemCount();
            }

            @Override // X.C1D2B
            public final int getBasicItemViewType(int i) {
                if (C2381809Ev.LIZ(this.i)) {
                    return 1;
                }
                return 2;
            }

            @Override // X.C1D2A, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onAttachedToRecyclerView(recyclerView);
                this.p = recyclerView;
            }

            @Override // X.C1D2A, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                List<T> list;
                MusicBuzModel musicBuzModel;
                Music music;
                String mid;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewAttachedToWindow(holder);
                if (holder instanceof C1DTD) {
                    int adapterPosition = holder.getAdapterPosition();
                    Collection collection = this.i;
                    if (collection != null && !collection.isEmpty() && (list = this.i) != 0 && (musicBuzModel = (MusicBuzModel) list.get(adapterPosition)) != null && (music = musicBuzModel.getMusic()) != null && (mid = music.getMid()) != null) {
                        if (((LinkedHashMap) this.v).get(mid) == null || Intrinsics.areEqual(((LinkedHashMap) this.v).get(mid), Boolean.FALSE)) {
                            this.v.put(mid, Boolean.TRUE);
                            MusicEditMobParams musicEditMobParams = this.n;
                            this.u.getClass();
                            C1DSB.LJIIIIZZ(musicEditMobParams, mid, 0, "hot", adapterPosition + 1, null, null, null);
                            C1DU3 c1du3 = this.o;
                            if (c1du3 != null) {
                                this.u.getClass();
                                c1du3.LLILLJJLI("hot");
                            }
                        }
                    }
                }
            }

            @Override // X.C1D2B
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                MusicBuzModel musicBuzModel;
                boolean z;
                if (viewHolder instanceof C1DTD) {
                    List<T> list = this.i;
                    AbstractC1390720mBX abstractC1390720mBX = null;
                    if (list != 0) {
                        musicBuzModel = (MusicBuzModel) CollectionsKt___CollectionsKt.getOrNull(list, i);
                    } else {
                        musicBuzModel = null;
                    }
                    C1DTD c1dtd = (C1DTD) viewHolder;
                    int i2 = this.q;
                    boolean z2 = true;
                    if (i2 == i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i3 = this.k;
                    int i4 = this.r;
                    if (i2 == i4 || i4 != i) {
                        z2 = false;
                    }
                    boolean z3 = this.s;
                    Object objLJ = this.l.LJ();
                    if (objLJ instanceof AbstractC1390720mBX) {
                        abstractC1390720mBX = (AbstractC1390720mBX) objLJ;
                    }
                    c1dtd.h2(musicBuzModel, z, i3, z2, z3, null, false, abstractC1390720mBX);
                }
            }

            @Override // X.C1D2B
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
                Context context = null;
                if (i == 1) {
                    if (viewGroup != null) {
                        context = viewGroup.getContext();
                    }
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
                    Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
                    return new C2260721DTv(C2260671DTq.LIZ(layoutInflaterFrom, viewGroup));
                }
                if (viewGroup != null) {
                    context = viewGroup.getContext();
                }
                LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(context);
                Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom2, "from(...)");
                return new C1DTD(C1DT1.LIZ(layoutInflaterFrom2, viewGroup), this.l, this.f4699m, true);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(musicLyricsStatus, musicStickerStatus, musicPanelListConfig, itemClickListenerImpl);
                Intrinsics.checkNotNullParameter(hotMusicManager, "hotMusicHelper");
                Intrinsics.checkNotNullParameter(musicPanelListConfig, "musicPanelListConfig");
                Intrinsics.checkNotNullParameter(itemClickListenerImpl, "itemClickListener");
                this.u = hotMusicManager;
                this.v = new LinkedHashMap();
            }
        };
        c1dtm.o = null;
        setAdapter(c1dtm);
        getAdapter().g = new InterfaceC1344650kzE() { // from class: com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.HotMusicListView.getAdapter.2
            @Override // X.InterfaceC1344650kzE
            public final void loadMore() {
                HotMusicListView.this.getAdapter().showLoadMoreLoading();
                C533690Kpg hotMusicManager2 = HotMusicListView.this.getHotMusicManager();
                ALambdaS984S0100000_48 aLambdaS984S0100000_48 = new ALambdaS984S0100000_48(HotMusicListView.this, 35);
                ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(HotMusicListView.this, 355);
                hotMusicManager2.getClass();
                if (!hotMusicManager2.LIZJ) {
                    aLambdaS984S0100000_48.invoke(new ArrayList(), Boolean.valueOf(hotMusicManager2.LIZJ));
                } else {
                    hotMusicManager2.LIZ(aLambdaS879S0100000_48, aLambdaS984S0100000_48);
                }
            }
        };
        return getAdapter();
    }

    public final void LJIILL() {
        String mid;
        MusicBuzModel musicBuzModelLLLLLLJ;
        RecyclerView.LayoutManager layoutManager;
        Music music;
        List<T> list = getAdapter().i;
        if (list != 0 && !list.isEmpty()) {
            Iterator it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String mid2 = ((MusicBuzModel) it.next()).getMusic().getMid();
                MusicBuzModel currentSelectMusic = getCurrentSelectMusic();
                if (currentSelectMusic != null && (music = currentSelectMusic.getMusic()) != null) {
                    mid = music.getMid();
                } else {
                    mid = null;
                }
                if (Intrinsics.areEqual(mid2, mid)) {
                    if (i >= 0 && (musicBuzModelLLLLLLJ = getAdapter().LLLLLLJ(i)) != null) {
                        List<T> list2 = getAdapter().i;
                        if (list2 != 0) {
                            list2.remove(i);
                        }
                        getAdapter().notifyItemRemoved(i);
                        getAdapter().LLLLLILLIL();
                        List<T> list3 = getAdapter().i;
                        if (list3 != 0) {
                            list3.add(0, musicBuzModelLLLLLLJ);
                        }
                        getAdapter().notifyItemInserted(0);
                        RecyclerView mRvwMusicContainer = getMRvwMusicContainer();
                        if (mRvwMusicContainer != null && (layoutManager = mRvwMusicContainer.getLayoutManager()) != null) {
                            layoutManager.scrollToPosition(0);
                        }
                        LJIILJJIL();
                    }
                } else {
                    i++;
                }
            }
        }
        getHotMusicManager().LIZ(new ALambdaS879S0100000_48(this, 356), new ALambdaS984S0100000_48(this, 36));
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public final void LJIIL(BaseMusicListView rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.B = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.krr);
        this.C = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sr_);
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.pa.lis.tab3.HotMusicListView", "com_ss_android_ugc_aweme_music_uipack_panel_list_tabs_HotMusicListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotMusicListView(Context context, InterfaceC2260511DTa musicPanelListConfig, InterfaceC2199501Avx musicDownloadPlayHelper, C1DTO configData) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicPanelListConfig, "musicPanelListConfig");
        Intrinsics.checkNotNullParameter(musicDownloadPlayHelper, "musicDownloadPlayHelper");
        Intrinsics.checkNotNullParameter(configData, "configData");
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(333));
        setupConfigData(configData);
        setMusicPanelListConfig(musicPanelListConfig);
        setMusicDownloadPlayHelper(musicDownloadPlayHelper);
        LJII(context);
        LJIILL();
    }
}
