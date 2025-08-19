package com.ss.android.ugc.aweme.music.uipack.panel.list.tabs;

import X.C0XNL;
import X.C1234190i74;
import X.C1DTI;
import X.C1DTO;
import X.InterfaceC1344650kzE;
import X.InterfaceC2199501Avx;
import X.InterfaceC2260511DTa;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import defpackage.v2;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CollectMusicListView extends BaseMusicListView<C1DTI> {
    public TextView B;
    public ViewGroup C;
    public final ICollectMusicManager D;

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public int getContainerLayoutId() {
        return R.layout.__res_0x7f0d02fc;
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public int getCurrentMusicSelectTab() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public int getRecyclerViewLayoutId() {
        return R.id.wri;
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public String getTabName() {
        return "favorite";
    }

    @Override // X.InterfaceC2260521DTb
    public final void refreshData() {
        this.D.LJIIJ(new CollectMusicListView$requestMusicList$1(this));
        this.D.LJII();
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    /* renamed from: getAdapter */
    public RecyclerView.Adapter<?> mo945getAdapter() {
        C1DTI c1dti = new C1DTI(getMusicLyricsStatus(), getMusicStickerStatus(), getMusicPanelListConfig(), getItemClickListenerImpl());
        c1dti.o = null;
        setAdapter(c1dti);
        C1DTI adapter = getAdapter();
        if (adapter != null) {
            adapter.g = new InterfaceC1344650kzE() { // from class: X.1DTo
                @Override // X.InterfaceC1344650kzE
                public final void loadMore() {
                    C1DTI adapter2 = this.LIZ.getAdapter();
                    if (adapter2 != null) {
                        adapter2.showLoadMoreLoading();
                    }
                    this.LIZ.D.LJIIIZ();
                }
            };
        }
        C1DTI adapter2 = getAdapter();
        if (adapter2 != null) {
            adapter2.w = getAiChooseMusicManager();
        }
        return getAdapter();
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public final void LJIIL(BaseMusicListView rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.B = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gk9);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.pa.lis.tab3.CollectMusicListView", "com_ss_android_ugc_aweme_music_uipack_panel_list_tabs_CollectMusicListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIILJJIL(MusicBuzModel musicModel, boolean z) {
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        C1DTI adapter = getAdapter();
        if (adapter != null) {
            String mid = musicModel.getMusic().getMid();
            String str = "";
            if (mid == null) {
                mid = "";
            }
            int iLLLLLL = adapter.LLLLLL(mid);
            if (iLLLLLL == -1) {
                if (z) {
                    List<T> list = adapter.i;
                    if (list != 0) {
                        list.add(0, musicModel);
                    }
                    adapter.notifyItemInserted(0);
                    RecyclerView mRvwMusicContainer = getMRvwMusicContainer();
                    if (mRvwMusicContainer != null && (layoutManager = mRvwMusicContainer.getLayoutManager()) != null) {
                        layoutManager.scrollToPosition(0);
                    }
                }
            } else if (iLLLLLL != -1 && !z) {
                List<T> list2 = adapter.i;
                if (list2 != 0) {
                    list2.remove(iLLLLLL);
                }
                adapter.notifyItemRemoved(iLLLLLL);
            }
            String mid2 = musicModel.getMusic().getMid();
            if (mid2 != null) {
                str = mid2;
            }
            int iLLLLLL2 = adapter.LLLLLL(str);
            adapter.q = iLLLLLL2;
            adapter.r = iLLLLLL2;
            Collection collection = adapter.i;
            if (collection == null || collection.isEmpty()) {
                ThreadExtensionKt.postOnUIThread(0L, new ALambdaS573S0200000_48(adapter, this, 59));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectMusicListView(Context context, InterfaceC2199501Avx musicDownloadPlayHelper, InterfaceC2260511DTa musicPanelListConfig, C1DTO configData) {
        RecyclerView.RecycledViewPool recycledViewPool;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicPanelListConfig, "musicPanelListConfig");
        Intrinsics.checkNotNullParameter(musicDownloadPlayHelper, "musicDownloadPlayHelper");
        Intrinsics.checkNotNullParameter(configData, "configData");
        ICollectMusicManager iCollectMusicManagerLJ = C1234190i74.LIZ.LJ();
        this.D = iCollectMusicManagerLJ;
        setupConfigData(configData);
        setMusicPanelListConfig(musicPanelListConfig);
        setMusicDownloadPlayHelper(musicDownloadPlayHelper);
        LJII(context);
        iCollectMusicManagerLJ.LJIIJ(new CollectMusicListView$requestMusicList$1(this));
        iCollectMusicManagerLJ.LJII();
        RecyclerView mRvwMusicContainer = getMRvwMusicContainer();
        if (mRvwMusicContainer != null && (recycledViewPool = mRvwMusicContainer.getRecycledViewPool()) != null) {
            recycledViewPool.setMaxRecycledViews(0, 6);
        }
    }
}
