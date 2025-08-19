package com.ss.android.ugc.aweme.music.uipack.panel.list.tabs;

import X.C0XNL;
import X.C1DTJ;
import X.C1DTO;
import X.InterfaceC1344650kzE;
import X.InterfaceC2199501Avx;
import X.InterfaceC2260511DTa;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.utils.RecentMusicHelper;
import com.ss.android.ugc.aweme.music.uipack.view.helper.MusicPanelPopoverHelper;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS144S0101000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class RecentMusicListView extends BaseMusicListView<C1DTJ> {
    public final Lazy B;
    public TextView C;
    public ViewGroup D;
    public final Lazy E;
    public final Lazy F;

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public int getContainerLayoutId() {
        return R.layout.__res_0x7f0d0302;
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public int getCurrentMusicSelectTab() {
        return 3;
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public int getRecyclerViewLayoutId() {
        return R.id.wrm;
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public String getTabName() {
        return "recent";
    }

    @Override // X.InterfaceC2260521DTb
    public final void refreshData() {
        LJIILL();
    }

    private final MusicPanelPopoverHelper getPopoverHelper() {
        return (MusicPanelPopoverHelper) this.F.getValue();
    }

    public final RecentMusicHelper getRecentMusicManager() {
        return (RecentMusicHelper) this.E.getValue();
    }

    public final void LJIILJJIL() {
        String mid;
        Music music;
        C1DTJ adapter = getAdapter();
        if (adapter != null) {
            adapter.LLLLLILLIL();
            MusicBuzModel currentSelectMusic = getCurrentSelectMusic();
            if (currentSelectMusic == null || (music = currentSelectMusic.getMusic()) == null || (mid = music.getMid()) == null) {
                mid = "";
            }
            int iLLLLLL = adapter.LLLLLL(mid);
            adapter.LLLLLLL(iLLLLLL, false);
            adapter.LLLLLLLLL(iLLLLLL, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    /* renamed from: getAdapter */
    public RecyclerView.Adapter<?> mo945getAdapter() {
        C1DTJ c1dtj = new C1DTJ(getRecentMusicManager(), getMusicLyricsStatus(), getMusicStickerStatus(), getMusicPanelListConfig(), getItemClickListenerImpl());
        c1dtj.o = null;
        setAdapter(c1dtj);
        C1DTJ adapter = getAdapter();
        if (adapter != null) {
            adapter.g = new InterfaceC1344650kzE() { // from class: com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.RecentMusicListView.getAdapter.2
                @Override // X.InterfaceC1344650kzE
                public final void loadMore() {
                    C1DTJ adapter2 = RecentMusicListView.this.getAdapter();
                    if (adapter2 != null) {
                        adapter2.showLoadMoreLoading();
                    }
                    RecentMusicListView.this.getRecentMusicManager().LIZLLL(new ALambdaS879S0100000_48(RecentMusicListView.this, 357), new ALambdaS984S0100000_48(RecentMusicListView.this, 37));
                }
            };
        }
        return getAdapter();
    }

    public final void LJIILL() {
        List<T> list;
        String mid;
        C1DTJ adapter;
        MusicBuzModel musicBuzModelLLLLLLJ;
        RecyclerView.LayoutManager layoutManager;
        List<T> list2;
        List<T> list3;
        Music music;
        if (!((Boolean) this.B.getValue()).booleanValue()) {
            return;
        }
        C1DTJ adapter2 = getAdapter();
        if (adapter2 != null && (list = adapter2.i) != 0 && !list.isEmpty()) {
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
                    if (i >= 0 && (adapter = getAdapter()) != null && (musicBuzModelLLLLLLJ = adapter.LLLLLLJ(i)) != null) {
                        C1DTJ adapter3 = getAdapter();
                        if (adapter3 != null && (list3 = adapter3.i) != 0) {
                            list3.remove(i);
                        }
                        C1DTJ adapter4 = getAdapter();
                        if (adapter4 != null) {
                            adapter4.notifyItemRemoved(i);
                        }
                        C1DTJ adapter5 = getAdapter();
                        if (adapter5 != null && (list2 = adapter5.i) != 0) {
                            list2.add(0, musicBuzModelLLLLLLJ);
                        }
                        C1DTJ adapter6 = getAdapter();
                        if (adapter6 != null) {
                            adapter6.notifyItemInserted(0);
                        }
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
        getRecentMusicManager().LIZJ(new ALambdaS879S0100000_48(this, 359), new ALambdaS984S0100000_48(this, 38));
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public final void LJIIL(BaseMusicListView rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.C = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vjt);
        this.D = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sr_);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.pa.lis.tab3.RecentMusicListView", "com_ss_android_ugc_aweme_music_uipack_panel_list_tabs_RecentMusicListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public final void LJIILIIL(int i, Point pressPoint, View view) {
        RecyclerView.LayoutManager layoutManager;
        int iFindLastVisibleItemPosition;
        int i2;
        C1DTJ adapter;
        List<T> list;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(pressPoint, "pressPoint");
        RecyclerView mRvwMusicContainer = getMRvwMusicContainer();
        if (mRvwMusicContainer != null) {
            layoutManager = mRvwMusicContainer.getLayoutManager();
        } else {
            layoutManager = null;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        if (linearLayoutManager != null) {
            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        } else {
            iFindLastVisibleItemPosition = -1;
        }
        if (i == iFindLastVisibleItemPosition && (adapter = getAdapter()) != null && (list = adapter.i) != 0 && list.size() >= 5) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        MusicPanelPopoverHelper popoverHelper = getPopoverHelper();
        ALambdaS144S0101000_48 aLambdaS144S0101000_48 = new ALambdaS144S0101000_48(this, i, 3);
        popoverHelper.getClass();
        MusicPanelPopoverHelper.LIZ((Activity) context, view, i2, pressPoint, 3, aLambdaS144S0101000_48);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentMusicListView(Context context, InterfaceC2199501Avx musicDownloadPlayHelper, InterfaceC2260511DTa musicPanelListConfig, C1DTO configData) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicPanelListConfig, "musicPanelListConfig");
        Intrinsics.checkNotNullParameter(musicDownloadPlayHelper, "musicDownloadPlayHelper");
        Intrinsics.checkNotNullParameter(configData, "configData");
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 358));
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(397));
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(396));
        setupConfigData(configData);
        setMusicPanelListConfig(musicPanelListConfig);
        setMusicDownloadPlayHelper(musicDownloadPlayHelper);
        LJII(context);
        LJIILL();
    }
}
