package com.ss.android.ugc.aweme.dsp.playlist.daily;

import X.AbstractC2194381Anh;
import X.C05C6;
import X.C11H8;
import X.C12PS;
import X.C12Y1;
import X.C1363370lTQ;
import X.C18RH;
import X.C1900440zRf;
import X.C2188381Ae1;
import X.C2189241AfP;
import X.C2189431Afi;
import X.C2191221Aib;
import X.C2191621AjF;
import X.C2193101Ald;
import X.C2194301AnZ;
import X.C2194341And;
import X.C2194581Ao1;
import X.C2194731AoG;
import X.C2195261Ap7;
import X.C2196161AqZ;
import X.C2196311Aqo;
import X.C2196321Aqp;
import X.C2196421Aqz;
import X.C2199171AvQ;
import X.C508980Jqv;
import X.C846950X4g;
import X.C963250b44;
import X.InterfaceC1512505pI;
import Y.AConsumerS133S0100000_46;
import Y.ASListenerS6S0100000_13;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DownloadComplianceKeysChangeAB;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.SongListPlaylist;
import com.ss.android.ugc.aweme.dsp.playlist.base.MusicLoadingDialog;
import com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlaylistViewModel;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDErrorView;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetArtistLink;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.playlist.MiniLunaQueueName;
import com.ss.android.ugc.aweme.musiccard.basedialog.ItemUpdatePayLoad;
import com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType;
import com.ss.android.ugc.aweme.musiccard.dailyplaylist.MusicCardDailyPlaylistInfo;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DailyPlayListMiniLunaGuideUseFragment extends BaseMiniLunaGuideUseFragment implements C05C6 {
    public static final /* synthetic */ int F = 0;
    public RecyclerView A;
    public MusicLoadingDialog B;
    public MDErrorView C;
    public ViewGroup D;
    public final Lazy E;
    public MusicCardDailyPlaylistInfo s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f9608t;
    public final GuideUseLunaScene u;
    public final DiversionFromAction v;
    public C2196161AqZ w;
    public C2191221Aib x;
    public TextView y;
    public DuxImageView z;

    @Override // com.ss.android.ugc.aweme.dsp.playlist.daily.BaseMiniLunaGuideUseFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/playlist/daily/DailyPlayListMiniLunaGuideUseFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.playlist.daily.BaseMiniLunaGuideUseFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DailyPlayListMiniLunaGuideUseFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final int layoutId() {
        return R.layout.__res_0x7f0d23e3;
    }

    @Override // X.C05C6
    public final void onClickOnlyBeSeenSong() {
    }

    @Override // X.C05C6
    public final void onPlayAllClick() {
    }

    @Override // com.ss.android.ugc.aweme.dsp.playlist.daily.BaseMiniLunaGuideUseFragment
    public final DiversionFromAction HV() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playlist.daily.BaseMiniLunaGuideUseFragment
    public final GuideUseLunaScene getDiversionScene() {
        return this.u;
    }

    public final DailyPlaylistViewModel KV() {
        C1363370lTQ c1363370lTQ = this.f;
        if (c1363370lTQ instanceof DailyPlaylistViewModel) {
            return (DailyPlaylistViewModel) c1363370lTQ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playlist.daily.BaseMiniLunaGuideUseFragment
    public final C12PS getBackgroundListener() {
        return (C12PS) this.E.getValue();
    }

    public DailyPlayListMiniLunaGuideUseFragment() {
        String str = null;
        this.s = new MusicCardDailyPlaylistInfo(str, str, str, str, str, NitaOptAB.OPEN_ALL);
        MiniLunaQueueName miniLunaQueueName = MiniLunaQueueName.DOUYIN_FAVORITE_TRACK_PLAYLIST;
        this.f9608t = true;
        this.u = C2199171AvQ.LIZ(GuideUseLunaScene.MINI_DAILY_PLAYLIST);
        this.v = DiversionFromAction.MINI_DAILY_PLAYLIST;
        MusicCardExtensionDialogItemType musicCardExtensionDialogItemType = MusicCardExtensionDialogItemType.TYPE_LUNA_FAVOURITE_HEAD;
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 379));
    }

    @Override // com.ss.android.ugc.aweme.dsp.playlist.daily.BaseMiniLunaGuideUseFragment
    public final TrackPlayable GV() {
        C2194581Ao1 current;
        IPlayable lunaOriginData;
        MDLunaDataSource mDLunaDataSource;
        AbstractC2194381Anh abstractC2194381Anh;
        DailyPlaylistViewModel dailyPlaylistViewModelKV = KV();
        if (dailyPlaylistViewModelKV == null || (abstractC2194381Anh = dailyPlaylistViewModelKV.x) == null || (current = abstractC2194381Anh.getCurrent()) == null) {
            DailyPlaylistViewModel dailyPlaylistViewModelKV2 = KV();
            if (dailyPlaylistViewModelKV2 != null) {
                current = dailyPlaylistViewModelKV2.s;
            } else {
                current = null;
            }
        }
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        } else {
            lunaOriginData = null;
        }
        if (!(lunaOriginData instanceof TrackPlayable)) {
            return null;
        }
        return (TrackPlayable) lunaOriginData;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playlist.daily.BaseMiniLunaGuideUseFragment
    public final C12Y1 getGuideUseLunaDialogDownLoadButtonConfig() {
        String strLJFF;
        if (DownloadComplianceKeysChangeAB.LIZ()) {
            strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f115c07);
        } else {
            strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f115c06);
        }
        int i = 12;
        if (this.f9608t) {
            return new C12Y1(strLJFF, strLJFF, i);
        }
        return new C12Y1(C1900440zRf.LJFF(R.string.__res_0x7f115c05), C1900440zRf.LJFF(R.string.__res_0x7f115c05), i);
    }

    @Override // com.ss.android.ugc.aweme.dsp.playlist.daily.BaseMiniLunaGuideUseFragment
    public final void initData() {
        MusicCardDailyPlaylistInfo musicCardDailyPlaylistInfo;
        MDPageKey mDPageKey;
        PageContext pageContext = this.e;
        if (pageContext != null && (mDPageKey = pageContext.b) != null) {
            this.x = C2191621AjF.LIZLLL(mDPageKey);
        }
        Bundle arguments = getArguments();
        if (arguments != null && (musicCardDailyPlaylistInfo = (MusicCardDailyPlaylistInfo) arguments.getParcelable("intent_key_header_playlist_info")) != null) {
            this.s = musicCardDailyPlaylistInfo;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.dsp.playlist.daily.BaseMiniLunaGuideUseFragment
    public final C2196311Aqo IV() {
        String enterFrom;
        String pageName;
        AbstractC2194381Anh abstractC2194381Anh;
        C2194581Ao1 current;
        String id;
        MobParam mobParam;
        MobParam mobParam2;
        PageContext pageContext = this.e;
        String str = "";
        if (pageContext == null || (mobParam2 = pageContext.c) == null || (enterFrom = mobParam2.getEnterFrom()) == null) {
            enterFrom = "";
        }
        C2196421Aqz c2196421Aqz = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        PageContext pageContext2 = this.e;
        if (pageContext2 != null && (mobParam = pageContext2.c) != null) {
            pageName = mobParam.getPageName();
        } else {
            pageName = null;
        }
        DailyPlaylistViewModel dailyPlaylistViewModelKV = KV();
        if (dailyPlaylistViewModelKV != null && (abstractC2194381Anh = dailyPlaylistViewModelKV.x) != null && (current = abstractC2194381Anh.getCurrent()) != null && (id = current.getId()) != null) {
            str = id;
        }
        return new C2196311Aqo(new C2196321Aqp(enterFrom, null, pageName, null, null, str, null, null, DirectToLunaType.POPUP.getValue(), null, null, null, 7898), c2196421Aqz, objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, new C11H8(DspType.MINI.getType()), objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 2014);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> getTrackIdList() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlaylistViewModel r0 = r6.KV()
            r5 = 0
            if (r0 == 0) goto L55
            androidx.lifecycle.MutableLiveData r0 = r0.v
            if (r0 == 0) goto L55
            java.lang.Object r0 = r0.getValue()
            X.1AnZ r0 = (X.C2194301AnZ) r0
            if (r0 == 0) goto L55
            java.util.List<X.1Ap7> r0 = r0.LIZ
            if (r0 == 0) goto L55
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r4 = r0.iterator()
        L20:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r2 = r4.next()
            X.1Ap7 r2 = (X.C2195261Ap7) r2
            com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType r1 = r2.LIZ
            com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType r0 = com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType.ITEM_DAILY_PLAYLIST_MUSIC_IN_MINI
            if (r1 != r0) goto L20
            java.lang.Object r1 = r2.LIZ()
            boolean r0 = r1 instanceof X.C2194731AoG
            if (r0 == 0) goto L20
            X.1AoG r1 = (X.C2194731AoG) r1
            if (r1 == 0) goto L20
            com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r0 = r1.LIZ
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto L20
            r3.add(r0)
            goto L20
        L4c:
            boolean r0 = r3.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L55
            goto L56
        L55:
            r3 = r5
        L56:
            int r1 = com.ss.android.ugc.aweme.feed.plato.business.music.card.viewHolder.MusicCardConfig.LIZ()
            if (r3 == 0) goto L6b
            int r0 = r3.size()
            int r0 = r0 + (-1)
            int r1 = kotlin.ranges.RangesKt.coerceAtMost(r0, r1)
            r0 = 0
            java.util.List r5 = r3.subList(r0, r1)
        L6b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlayListMiniLunaGuideUseFragment.getTrackIdList():java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
        DailyPlaylistViewModel dailyPlaylistViewModelKV = KV();
        if (dailyPlaylistViewModelKV != null) {
            dailyPlaylistViewModelKV.i.observe(this, new C508980Jqv(new ALambdaS930S0100000_46(this, 289)));
            dailyPlaylistViewModelKV.f.observe(this, new C508980Jqv(new ALambdaS930S0100000_46(this, 290)));
            dailyPlaylistViewModelKV.d.observe(this, new C508980Jqv(new ALambdaS930S0100000_46(this, 291)));
            dailyPlaylistViewModelKV.j.observe(this, new C508980Jqv(new ALambdaS930S0100000_46(this, 292)));
            dailyPlaylistViewModelKV.f9609m.observe(this, new C508980Jqv(new ALambdaS930S0100000_46(this, 293)));
            dailyPlaylistViewModelKV.o.observe(this, new C508980Jqv(new ALambdaS930S0100000_46(this, 294)));
            dailyPlaylistViewModelKV.v.observe(this, new C508980Jqv(new ALambdaS930S0100000_46(this, 295)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1363370lTQ uV() {
        /*
            r10 = this;
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r10)
            java.lang.Class<com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlaylistViewModel> r0 = com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlaylistViewModel.class
            androidx.lifecycle.ViewModel r9 = r1.get(r0)
            r8 = r9
            com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlaylistViewModel r8 = (com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlaylistViewModel) r8
            com.ss.android.ugc.aweme.musiccard.dailyplaylist.MusicCardDailyPlaylistInfo r7 = r10.s
            X.1Aib r0 = r10.x
            r6 = 0
            if (r0 == 0) goto L1d
            X.1Al2 r5 = r0.LIZIZ
        L16:
            android.content.Context r2 = r10.getContext()
            if (r2 == 0) goto L44
            goto L1f
        L1d:
            r5 = r6
            goto L16
        L1f:
            android.graphics.Rect r0 = X.C2228141C2n.LIZIZ(r2)     // Catch: java.lang.Exception -> L38
            if (r0 == 0) goto L44
            int r1 = r0.height()     // Catch: java.lang.Exception -> L38
            r0 = 1136852992(0x43c30000, float:390.0)
            int r0 = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.dp2Px(r2, r0)     // Catch: java.lang.Exception -> L38
            int r1 = r1 - r0
            r0 = 1116733440(0x42900000, float:72.0)
            int r0 = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.dp2Px(r2, r0)     // Catch: java.lang.Exception -> L38
            int r1 = r1 / r0
            goto L47
        L38:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ds.pla6.dai4.dai5"
            java.lang.String r2 = "gcansitind"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L44:
            r1 = 2147483647(0x7fffffff, float:NaN)
        L47:
            X.1Aib r0 = r10.x
            if (r0 == 0) goto L53
            X.1Al2 r0 = r0.LIZIZ
            if (r0 == 0) goto L53
            X.1Ao1 r6 = r0.getCurrent()
        L53:
            r0 = 111(0x6f, float:1.56E-43)
            kotlin.jvm.internal.AFLambdaS298S0000000_2 r0 = kotlin.jvm.internal.AFLambdaS298S0000000_2.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS298S0000000_2 r0 = (kotlin.jvm.internal.AFLambdaS298S0000000_2) r0
            r8.q = r7
            r8.x = r5
            r8.B = r1
            r8.C = r0
            if (r6 == 0) goto L67
            r8.y = r6
        L67:
            com.ss.android.ugc.aweme.utils.EventBusWrapper.register(r8)
            if (r5 == 0) goto L72
            r5.LJIJ(r8)
            r5.addMusicQueueListener(r8)
        L72:
            X.0lTQ r9 = (X.C1363370lTQ) r9
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlayListMiniLunaGuideUseFragment.uV():X.0lTQ");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        AbstractC2194381Anh abstractC2194381Anh;
        C2194581Ao1 current;
        DailyPlaylistViewModel dailyPlaylistViewModelKV;
        PlaybackState playbackState;
        MutableLiveData mutableLiveData;
        C2194301AnZ c2194301AnZ;
        List<C2195261Ap7> list;
        super.onResume();
        DailyPlaylistViewModel dailyPlaylistViewModelKV2 = KV();
        if (dailyPlaylistViewModelKV2 != null && (mutableLiveData = dailyPlaylistViewModelKV2.v) != null && (c2194301AnZ = (C2194301AnZ) mutableLiveData.getValue()) != null && (list = c2194301AnZ.LIZ) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof C2194341And) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object objLIZ = ((C2195261Ap7) it.next()).LIZ();
                if ((objLIZ instanceof C2194731AoG) && objLIZ != null) {
                    arrayList2.add(objLIZ);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                MV(((C2194731AoG) it2.next()).LIZ, PlaybackState.PLAYBACK_STATE_STOPPED);
            }
        }
        DailyPlaylistViewModel dailyPlaylistViewModelKV3 = KV();
        if (dailyPlaylistViewModelKV3 != null && (abstractC2194381Anh = dailyPlaylistViewModelKV3.x) != null && (current = abstractC2194381Anh.getCurrent()) != null && (dailyPlaylistViewModelKV = KV()) != null && (playbackState = dailyPlaylistViewModelKV.A) != null) {
            MV(current, playbackState);
        }
    }

    @Override // X.C05C6
    public final void onArtistClick(List<NetArtistLink> artistList) {
        Intrinsics.checkNotNullParameter(artistList, "artistList");
    }

    @Override // com.ss.android.ugc.aweme.dsp.playlist.daily.BaseMiniLunaGuideUseFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        DailyPlaylistViewModel dailyPlaylistViewModelKV = KV();
        if (dailyPlaylistViewModelKV != null) {
            dailyPlaylistViewModelKV.refresh();
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playlist.daily.BaseMiniLunaGuideUseFragment
    public final void onDiversion(boolean z) {
        String id;
        AbstractC2194381Anh abstractC2194381Anh;
        C2194581Ao1 current;
        DailyPlaylistViewModel dailyPlaylistViewModelKV = KV();
        if (dailyPlaylistViewModelKV == null || (abstractC2194381Anh = dailyPlaylistViewModelKV.x) == null || (current = abstractC2194381Anh.getCurrent()) == null || (id = current.getId()) == null) {
            id = "";
        }
        C2193101Ald.LIZ(id, getTrackIdList(), this.e, this.u, z);
    }

    @Override // com.ss.android.ugc.aweme.dsp.playlist.daily.BaseMiniLunaGuideUseFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void initView(View view) {
        DailyPlaylistViewModel dailyPlaylistViewModelKV;
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nbw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new DebounceOnClickListener() { // from class: X.1Acy
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view2) {
                FragmentActivity activity = this.a.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        });
        this.y = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3gr_res_0x7f0abf67);
        this.z = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j7__res_0x7f0a452e);
        Context context = getContext();
        if (context != null) {
            this.B = new MusicLoadingDialog(context, R.style.__res_0x7f1204c3, R.string.__res_0x7f1160a1);
        }
        MDErrorView mDErrorView = (MDErrorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qmr);
        this.C = mDErrorView;
        if (mDErrorView != null) {
            mDErrorView.LIZIZ();
        }
        MDErrorView mDErrorView2 = this.C;
        if (mDErrorView2 != null) {
            mDErrorView2.setRetryClickListener(new DebounceOnClickListener() { // from class: X.1Anb
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view2) {
                    DailyPlaylistViewModel dailyPlaylistViewModelKV2 = this.a.KV();
                    if (dailyPlaylistViewModelKV2 != null) {
                        dailyPlaylistViewModelKV2.refresh();
                    }
                }
            });
        }
        this.D = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p_d_res_0x7f0a6c41);
        this.A = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wo9);
        C2196161AqZ c2196161AqZ = new C2196161AqZ(this);
        c2196161AqZ.o = new InterfaceC1512505pI() { // from class: X.1Anc
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                DailyPlaylistViewModel dailyPlaylistViewModelKV2 = this.a.KV();
                if (dailyPlaylistViewModelKV2 != null) {
                    dailyPlaylistViewModelKV2.cl1(true, true);
                }
            }
        };
        Context context2 = getContext();
        if (context2 == null) {
            context2 = AppContextManager.INSTANCE.getApplicationContext();
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060192);
        c2196161AqZ.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        c2196161AqZ.c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        RecyclerView recyclerView = this.A;
        if (recyclerView != null) {
            recyclerView.setAdapter(c2196161AqZ);
        }
        this.w = c2196161AqZ;
        RecyclerView recyclerView2 = this.A;
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new ASListenerS6S0100000_13(this, 2));
        }
        int[] iArr = {C963250b44.LIZ(this.s.b, "#EDFEF6"), 0};
        DuxImageView duxImageView = this.z;
        if (duxImageView != null && (dailyPlaylistViewModelKV = KV()) != null) {
            Context context3 = duxImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            Disposable disposableSubscribe = C846950X4g.LIZ(0.0f, ScreenUtils.getScreenWidth(context3), C1900440zRf.LIZLLL(R.dimen.__res_0x7f07083d), 0, context3, iArr).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS928S0100000_44(dailyPlaylistViewModelKV, 93), 53), new AConsumerS133S0100000_46((Function1) new ALambdaS928S0100000_44(dailyPlaylistViewModelKV, 94), 53));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C2189431Afi.LIZ(disposableSubscribe, dailyPlaylistViewModelKV);
        }
        if (this.f9608t) {
            ViewGroup viewGroup = this.D;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            RecyclerView recyclerView3 = this.A;
            if (recyclerView3 != null) {
                recyclerView3.setOverScrollMode(2);
                final FragmentActivity activity = getActivity();
                recyclerView3.setLayoutManager(new LinearLayoutManager(activity) { // from class: com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlayListMiniLunaGuideUseFragment$initInterceptMaskView$1$1
                    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                    public final boolean canScrollVertically() {
                        return false;
                    }
                });
                return;
            }
            return;
        }
        RecyclerView recyclerView4 = this.A;
        if (recyclerView4 == null) {
            return;
        }
        recyclerView4.setOverScrollMode(2);
        recyclerView4.setLayoutManager(new LinearLayoutManager(getActivity()));
    }

    @Override // X.C05C6
    public final Pair<DmtStatusView, TextView> getStatusViewForFooter(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return null;
    }

    public final void MV(C2194581Ao1 c2194581Ao1, PlaybackState status) {
        String id;
        C2194731AoG c2194731AoG;
        C2195261Ap7 c2195261Ap7;
        C2196161AqZ c2196161AqZ = this.w;
        if (c2196161AqZ != null) {
            Intrinsics.checkNotNullParameter(status, "status");
            if (c2194581Ao1 == null || (id = c2194581Ao1.getId()) == null) {
                id = "";
            }
            int iLLLLZIL = c2196161AqZ.LLLLZIL(id);
            if (iLLLLZIL >= 0) {
                List<T> list = c2196161AqZ.mItems;
                Object objLIZ = null;
                if (list != 0 && (c2195261Ap7 = (C2195261Ap7) list.get(iLLLLZIL)) != null) {
                    objLIZ = c2195261Ap7.LIZ();
                }
                if ((objLIZ instanceof C2194731AoG) && (c2194731AoG = (C2194731AoG) objLIZ) != null) {
                    c2194731AoG.LIZJ = status;
                }
                c2196161AqZ.notifyItemChanged(iLLLLZIL, ItemUpdatePayLoad.PlayingStatus);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C05C6
    public final void onMusicClick(String id, Integer num) {
        boolean z;
        SongListPlaylist songListPlaylist;
        String id2;
        int category;
        String title;
        boolean zBooleanValue;
        ArrayList arrayList;
        int size;
        List mutableList;
        AbstractC2194381Anh abstractC2194381Anh;
        List listSubList;
        List<C2195261Ap7> list;
        MDLunaDataSource mDLunaDataSource;
        C2194731AoG c2194731AoG;
        MobParam mobParam;
        String queueName;
        String id3;
        DspPlaylist dspPlaylistLJIILIIL;
        List<C2194581Ao1> listLIZIZ;
        AbstractC2194381Anh abstractC2194381Anh2;
        C2194581Ao1 current;
        Intrinsics.checkNotNullParameter(id, "id");
        DailyPlaylistViewModel dailyPlaylistViewModelKV = KV();
        if (dailyPlaylistViewModelKV != null) {
            AbstractC2194381Anh abstractC2194381Anh3 = dailyPlaylistViewModelKV.x;
            if (abstractC2194381Anh3 != null && abstractC2194381Anh3.LIZJ()) {
                z = true;
            } else {
                z = false;
            }
            C2194581Ao1 c2194581Ao1 = null;
            if (z) {
                AbstractC2194381Anh abstractC2194381Anh4 = dailyPlaylistViewModelKV.x;
                if (abstractC2194381Anh4 != null && (current = abstractC2194381Anh4.getCurrent()) != null) {
                    id3 = current.getId();
                } else {
                    id3 = null;
                }
                if (Intrinsics.areEqual(id3, id)) {
                    AbstractC2194381Anh abstractC2194381Anh5 = dailyPlaylistViewModelKV.x;
                    if (abstractC2194381Anh5 != null && abstractC2194381Anh5.LJIJJLI()) {
                        AbstractC2194381Anh abstractC2194381Anh6 = dailyPlaylistViewModelKV.x;
                        if (abstractC2194381Anh6 != null) {
                            abstractC2194381Anh6.pause(null);
                            return;
                        }
                        return;
                    }
                    AbstractC2194381Anh abstractC2194381Anh7 = dailyPlaylistViewModelKV.x;
                    if (abstractC2194381Anh7 == null) {
                        return;
                    }
                    abstractC2194381Anh7.play(null);
                    return;
                }
                AbstractC2194381Anh abstractC2194381Anh8 = dailyPlaylistViewModelKV.x;
                if (abstractC2194381Anh8 == null || (dspPlaylistLJIILIIL = abstractC2194381Anh8.LJIILIIL()) == null || (listLIZIZ = dspPlaylistLJIILIIL.LIZIZ()) == null) {
                    return;
                }
                Iterator<C2194581Ao1> it = listLIZIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C2194581Ao1 next = it.next();
                    if (Intrinsics.areEqual(next.getId(), id)) {
                        c2194581Ao1 = next;
                        break;
                    }
                }
                C2194581Ao1 c2194581Ao12 = c2194581Ao1;
                if (c2194581Ao12 == null || (abstractC2194381Anh2 = dailyPlaylistViewModelKV.x) == null) {
                    return;
                }
                abstractC2194381Anh2.LJIIIZ(c2194581Ao12, new C18RH("click_change"));
                return;
            }
            DspPlaylist dspPlaylistLIZ = C2188381Ae1.LIZ(C2189241AfP.LJI.LIZ, false);
            if (!(dspPlaylistLIZ instanceof SongListPlaylist) || (songListPlaylist = (SongListPlaylist) dspPlaylistLIZ) == null) {
                return;
            }
            SongListInfo songListInfo = dailyPlaylistViewModelKV.f9610t;
            String str = "";
            if (songListInfo == null || (id2 = songListInfo.getId()) == null) {
                id2 = "";
            }
            songListPlaylist.LJIILIIL = id2;
            SongListInfo songListInfo2 = dailyPlaylistViewModelKV.f9610t;
            if (songListInfo2 != null) {
                category = songListInfo2.getCategory();
            } else {
                category = 6;
            }
            songListPlaylist.LJIILJJIL = category;
            SongListInfo songListInfo3 = dailyPlaylistViewModelKV.f9610t;
            if (songListInfo3 != null) {
                title = songListInfo3.getTitle();
            } else {
                title = null;
            }
            songListPlaylist.LJIILL = title;
            PageContext pageContext = dailyPlaylistViewModelKV.b;
            if (pageContext != null && (mobParam = pageContext.c) != null && (queueName = mobParam.getQueueName()) != null) {
                str = queueName;
            }
            songListPlaylist.LJIILLIIL = str;
            songListPlaylist.setMQueueType(MiniLunaQueueName.MINI_DAILY_PLAYLIST.getValue());
            songListPlaylist.LJIIZILJ = dailyPlaylistViewModelKV.w;
            Boolean bool = dailyPlaylistViewModelKV.k;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            songListPlaylist.setHasMore(zBooleanValue);
            songListPlaylist.LJ();
            C2194301AnZ c2194301AnZ = (C2194301AnZ) dailyPlaylistViewModelKV.v.getValue();
            if (c2194301AnZ != null && (list = c2194301AnZ.LIZ) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof C2194341And) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object obj2 = ((C2195261Ap7) it2.next()).LIZIZ;
                    if ((obj2 instanceof C2194731AoG) && (c2194731AoG = (C2194731AoG) obj2) != null) {
                        mDLunaDataSource = c2194731AoG.LIZ;
                    } else {
                        mDLunaDataSource = null;
                    }
                    Intrinsics.checkNotNull(mDLunaDataSource, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDDataSource");
                    arrayList.add(mDLunaDataSource);
                }
                size = arrayList.size();
            } else {
                arrayList = null;
                size = 0;
            }
            int i = dailyPlaylistViewModelKV.B;
            if (size > i && i >= 0) {
                if (arrayList != null && (listSubList = arrayList.subList(0, i)) != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSubList);
                    if (mutableList == null) {
                    }
                }
                mutableList = new ArrayList();
            } else {
                if (arrayList != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    if (mutableList == null) {
                    }
                }
                mutableList = new ArrayList();
            }
            C2189431Afi.LIZIZ(songListPlaylist, songListPlaylist.LJIILJJIL, mutableList, true);
            Iterator<C2194581Ao1> it3 = songListPlaylist.LIZIZ().iterator();
            int i2 = 0;
            while (true) {
                if (it3.hasNext()) {
                    if (Intrinsics.areEqual(it3.next().getId(), id)) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            songListPlaylist.LJIIJ = i2;
            if (songListPlaylist.LIZIZ() == null || !(!r0.isEmpty()) || (abstractC2194381Anh = dailyPlaylistViewModelKV.x) == null) {
                return;
            }
            abstractC2194381Anh.LJJIIZI(songListPlaylist, true);
        }
    }
}
