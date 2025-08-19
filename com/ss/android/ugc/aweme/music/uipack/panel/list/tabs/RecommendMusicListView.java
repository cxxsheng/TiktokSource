package com.ss.android.ugc.aweme.music.uipack.panel.list.tabs;

import X.C0XNL;
import X.C1DQS;
import X.C1DRJ;
import X.C1DTH;
import X.C1DTO;
import X.InterfaceC1344650kzE;
import X.InterfaceC2199501Avx;
import X.InterfaceC2260511DTa;
import X.InterfaceC2260781DUb;
import Y.AConsumerS135S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.MusicPanelPageSize;
import com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.view.helper.MusicPanelPopoverHelper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS92S0201000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class RecommendMusicListView extends BaseMusicListView<C1DTH> {
    public RecommendForChooseMusic B;
    public final List<MusicBuzModel> C;
    public List<MusicBuzModel> D;
    public long E;
    public boolean F;
    public List<MusicBuzModel> G;
    public C1DRJ H;
    public InterfaceC2260781DUb I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f11408J;
    public boolean K;
    public boolean L;
    public final Lazy M;

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public int getContainerLayoutId() {
        return R.layout.__res_0x7f0d0303;
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public int getCurrentMusicSelectTab() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public int getRecyclerViewLayoutId() {
        return R.id.wrl;
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public String getTabName() {
        return "recommend";
    }

    public final InterfaceC2260781DUb getMOnPanelListPreShowListener() {
        return this.I;
    }

    public final RecommendForChooseMusic getRecommendTagMusic() {
        return this.B;
    }

    @Override // X.InterfaceC2260521DTb
    public final void refreshData() {
        this.K = true;
        LJIILL();
    }

    private final int getChannelId() {
        if (this.h) {
            return 100;
        }
        return CameraPositionSearchWaitTime.DEFAULT;
    }

    private final MusicPanelPopoverHelper getPopoverHelper() {
        return (MusicPanelPopoverHelper) this.M.getValue();
    }

    public final int getCount() {
        return ((Number) MusicPanelPageSize.LIZ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    /* renamed from: getAdapter */
    public RecyclerView.Adapter<?> mo945getAdapter() {
        C1DTH c1dth = new C1DTH(this.B, getMusicLyricsStatus(), getMusicStickerStatus(), getMusicPanelListConfig(), getItemClickListenerImpl());
        c1dth.o = null;
        c1dth.v = getAiChooseMusicManager();
        setAdapter(c1dth);
        getAdapter().g = new InterfaceC1344650kzE() { // from class: com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.RecommendMusicListView$loadMoreWithRx$1
            @Override // X.InterfaceC1344650kzE
            public final void loadMore() {
                Observable<C1DRJ> observableLJ;
                C1DTH adapter = this.LIZ.getAdapter();
                if (adapter != null) {
                    adapter.showLoadMoreLoading();
                }
                String banMusicId = this.LIZ.getBanMusicId();
                if (banMusicId != null && !StringsKt__StringsKt.isBlank(banMusicId)) {
                    IAIChooseMusicManager aiChooseMusicManager = this.LIZ.getAiChooseMusicManager();
                    String banMusicId2 = this.LIZ.getBanMusicId();
                    Intrinsics.checkNotNull(banMusicId2);
                    observableLJ = aiChooseMusicManager.LIZJ(banMusicId2, true);
                } else {
                    IAIChooseMusicManager aiChooseMusicManager2 = this.LIZ.getAiChooseMusicManager();
                    this.LIZ.getDuration();
                    RecommendMusicListView recommendMusicListView = this.LIZ;
                    observableLJ = aiChooseMusicManager2.LJ(recommendMusicListView.h, recommendMusicListView.getMMusicEditMobParams().LIZLLL, this.LIZ.getMMusicEditMobParams().LIZ, null, MapsKt__MapsKt.hashMapOf(TuplesKt.to("recommend_extra", this.LIZ.getMMusicEditMobParams().LJIIL)));
                }
                observableLJ.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this.LIZ, 286), 60), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this.LIZ, 287), 60));
            }
        };
        return getAdapter();
    }

    public final void LJIILL() {
        boolean z;
        Observable<C1DRJ> musicListWithCurState$default;
        this.E = System.currentTimeMillis();
        if (!this.K) {
            C1DTH adapter = getAdapter();
            if (adapter != null) {
                adapter.y = true;
                ((ArrayList) adapter.x).clear();
                adapter.w.cancel();
                adapter.w.removeAllListeners();
            }
            MusicEditMobParams params = getMMusicEditMobParams();
            Intrinsics.checkNotNullParameter(params, "params");
            C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
            HashMap map = new HashMap();
            map.put("shoot_way", params.LIZJ);
            map.put("enter_from", params.LJ.invoke());
            map.put("content_source", params.LIZIZ);
            map.put("content_type", params.LIZLLL);
            c1dqsLJIIJ.onEventV3("music_loading", map);
        }
        String banMusicId = getBanMusicId();
        if (banMusicId != null && !StringsKt__StringsKt.isBlank(banMusicId)) {
            IAIChooseMusicManager aiChooseMusicManager = getAiChooseMusicManager();
            String banMusicId2 = getBanMusicId();
            Intrinsics.checkNotNull(banMusicId2);
            musicListWithCurState$default = aiChooseMusicManager.LIZJ(banMusicId2, false);
        } else {
            if (!this.K && getAiChooseMusicManager().LJIIJ()) {
                z = true;
            } else {
                z = false;
            }
            setPreloaded(z);
            musicListWithCurState$default = IAIChooseMusicManager.DefaultImpls.getMusicListWithCurState$default(getAiChooseMusicManager(), getDuration(), this.h, getMMusicEditMobParams().LIZLLL, getMMusicEditMobParams().LIZ, getMusicPanelListConfig().LJI(), false, MapsKt__MapsKt.hashMapOf(TuplesKt.to("recommend_extra", getMMusicEditMobParams().LJIIL)), 32, null);
        }
        musicListWithCurState$default.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 288), 60), new AConsumerS135S0100000_48((Function1) AFLambdaS387S0000000_29.get$arr$(153), 60));
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x02ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL() {
        /*
            Method dump skipped, instructions count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.RecommendMusicListView.LJIILLIIL():void");
    }

    public final void setMOnPanelListPreShowListener(InterfaceC2260781DUb interfaceC2260781DUb) {
        this.I = interfaceC2260781DUb;
    }

    public final void setRecommendTagMusic(RecommendForChooseMusic recommendForChooseMusic) {
        this.B = recommendForChooseMusic;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.pa.lis.tab3.RecommendMusicListView", "com_ss_android_ugc_aweme_music_uipack_panel_list_tabs_RecommendMusicListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public void setupConfigData(C1DTO configData) {
        List<MusicBuzModel> arrayList;
        Intrinsics.checkNotNullParameter(configData, "configData");
        super.setupConfigData(configData);
        this.B = configData.LJIIIZ;
        List<MusicBuzModel> list = configData.LJIIJ;
        if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList<>();
        }
        this.G = arrayList;
        this.I = configData.LIZLLL;
        setShouldSelectedMusicInsetIntoRec(configData.LJIIL);
        this.B = configData.LJIIIZ;
    }

    public final void LJIILJJIL(List<MusicBuzModel> list) {
        String musicName;
        Music music;
        List<MusicBuzModel> list2 = this.G;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            MusicBuzModel musicBuzModel = (MusicBuzModel) obj;
            MusicBuzModel.MusicType musicType = musicBuzModel.getMusicType();
            MusicBuzModel.MusicType musicType2 = MusicBuzModel.MusicType.LOCAL;
            if ((musicType == musicType2 && FileUtils.LIZJ(musicBuzModel.getLocalPath())) || musicBuzModel.getMusicType() != musicType2 || (IMusicExternalServiceKt.LIZ().LJIIIIZZ().LIZIZ() && musicBuzModel.isAdvEditorMusic())) {
                arrayList.add(obj);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realTopMusicList ");
        sb.append(arrayList.size());
        sb.append(' ');
        MusicBuzModel musicBuzModel2 = (MusicBuzModel) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (musicBuzModel2 != null && (music = musicBuzModel2.getMusic()) != null) {
            musicName = music.getMusicName();
        } else {
            musicName = null;
        }
        sb.append(musicName);
        StringBuilderCache.release(sb);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((MusicBuzModel) it.next()).getMusic().getMid());
        }
        CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) new ALambdaS896S0100000_12((List) arrayList2, (List<String>) 598));
        list.addAll(0, arrayList);
    }

    @Override // com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView
    public final void LJIILIIL(int i, Point pressPoint, View view) {
        RecyclerView.LayoutManager layoutManager;
        int iFindLastVisibleItemPosition;
        int i2;
        MusicBuzModel musicBuzModelLLLLLLJ;
        Music music;
        String mid;
        C1DTH adapter;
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
        Activity activity = (Activity) context;
        MusicPanelPopoverHelper popoverHelper = getPopoverHelper();
        ALambdaS92S0201000_48 aLambdaS92S0201000_48 = new ALambdaS92S0201000_48(this, i, activity, 4);
        popoverHelper.getClass();
        MusicPanelPopoverHelper.LIZ(activity, view, i2, pressPoint, 0, aLambdaS92S0201000_48);
        C1DTH adapter2 = getAdapter();
        if (adapter2 != null && (musicBuzModelLLLLLLJ = adapter2.LLLLLLJ(i)) != null && (music = musicBuzModelLLLLLLJ.getMusic()) != null && (mid = music.getMid()) != null) {
            MusicEditMobParams params = getAdapter().n;
            Intrinsics.checkNotNullParameter(params, "params");
            C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
            HashMap map = new HashMap();
            map.put("creation_id", params.LIZ);
            map.put("enter_from", params.LJ.invoke());
            map.put("music_id", mid);
            map.put("user_id", IMusicExternalServiceKt.LIZ().LJI().getCurUserId());
            c1dqsLJIIJ.onEventV3("dislike_music_show", map);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendMusicListView(Context context, InterfaceC2260511DTa musicPanelListConfig, InterfaceC2199501Avx musicDownloadPlayHelper, boolean z, C1DTO configData) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicPanelListConfig, "musicPanelListConfig");
        Intrinsics.checkNotNullParameter(musicDownloadPlayHelper, "musicDownloadPlayHelper");
        Intrinsics.checkNotNullParameter(configData, "configData");
        this.C = new ArrayList();
        this.G = new ArrayList();
        this.f11408J = true;
        this.M = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(398));
        setupConfigData(configData);
        this.L = z;
        setMusicPanelListConfig(musicPanelListConfig);
        setMusicDownloadPlayHelper(musicDownloadPlayHelper);
        LJII(context);
        LJIILL();
    }
}
