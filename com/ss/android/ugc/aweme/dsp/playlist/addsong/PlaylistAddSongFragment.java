package com.ss.android.ugc.aweme.dsp.playlist.addsong;

import X.C1315180kDh;
import X.C1363370lTQ;
import X.C1AIZ;
import X.C2187801Ad5;
import X.C2187811Ad6;
import X.C2187821Ad7;
import X.C2187861AdB;
import X.C2187881AdD;
import X.C2187931AdI;
import X.C2188401Ae3;
import X.C2189431Afi;
import X.C2191221Aib;
import X.C2191621AjF;
import X.C2194421Anl;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.C508970Jqu;
import X.C934603eH;
import X.InterfaceC1017920cUF;
import X.InterfaceC1512505pI;
import X.InterfaceC2187781Ad3;
import X.InterfaceC2199061AvF;
import Y.AActionS603S0100000_44;
import Y.AConsumerS133S0100000_46;
import Y.AObjectS141S0100000_1;
import Y.AObjectS144S0100000_4;
import Y.AObjectS146S0100000_6;
import Y.AObjectS182S0100000_46;
import Y.ATListenerS650S0100000_46;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.dux.toast.PopupToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorInfo;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.MusicPlaylistAddSongViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.PlaylistAddSongFragment;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.SearchEditText;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDErrorView;
import com.ss.android.ugc.aweme.external.FeedAnchorPlaylistVideoCreatePageReportData;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public abstract class PlaylistAddSongFragment extends MDBaseFragment implements InterfaceC1017920cUF, InterfaceC2187781Ad3, InterfaceC2199061AvF {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f9605J = 0;
    public C2187811Ad6 A;
    public int B;
    public RecyclerView C;
    public RelativeLayout D;
    public PopupToast E;
    public boolean F;
    public TextView G;
    public final C2187931AdI H;
    public final C2187881AdD I;
    public View n;
    public C2187801Ad5 o;
    public C2191221Aib p;
    public PublishPlaylistAnchorInfo q;
    public FeedAnchorPlaylistVideoCreatePageReportData r;
    public SearchEditText s;

    /* renamed from: t, reason: collision with root package name */
    public ImageButton f9606t;
    public String u;
    public Long v;
    public View w;
    public RecyclerView x;
    public ConstraintLayout y;
    public MDErrorView z;

    public PlaylistAddSongFragment() {
        this(0);
    }

    public abstract void HV();

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/playlist/addsong/PlaylistAddSongFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PlaylistAddSongFragment";
    }

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    public final MusicPlaylistAddSongViewModel GV() {
        C1363370lTQ c1363370lTQ = this.f;
        if (c1363370lTQ instanceof MusicPlaylistAddSongViewModel) {
            return (MusicPlaylistAddSongViewModel) c1363370lTQ;
        }
        return null;
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV2 = GV();
        if ((musicPlaylistAddSongViewModelGV2 == null || (mutableLiveData = musicPlaylistAddSongViewModelGV2.k) == null || (value = mutableLiveData.getValue()) == null || !value.booleanValue()) && ((musicPlaylistAddSongViewModelGV = GV()) == null || !musicPlaylistAddSongViewModelGV.l)) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        C2194421Anl c2194421Anl;
        C2194421Anl c2194421Anl2;
        DspPlaylist dspPlaylistLJIILIIL;
        C2194421Anl c2194421Anl3;
        super.onDetach();
        C2191221Aib c2191221Aib = this.p;
        if (c2191221Aib != null && (c2194421Anl3 = c2191221Aib.LIZLLL) != null) {
            c2194421Anl3.stop(null);
        }
        C2191221Aib c2191221Aib2 = this.p;
        if (c2191221Aib2 != null && (c2194421Anl2 = c2191221Aib2.LIZLLL) != null && (dspPlaylistLJIILIIL = c2194421Anl2.LJIILIIL()) != null) {
            dspPlaylistLJIILIIL.LIZ(-1);
        }
        C2191221Aib c2191221Aib3 = this.p;
        if (c2191221Aib3 != null && (c2194421Anl = c2191221Aib3.LIZLLL) != null) {
            c2194421Anl.LJII(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        String string;
        boolean z;
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) MusicPlaylistAddSongViewModel.class);
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModel = (MusicPlaylistAddSongViewModel) viewModel;
        Bundle arguments = getArguments();
        Integer num = null;
        if (arguments != null) {
            string = arguments.getString("playlist_id");
        } else {
            string = null;
        }
        musicPlaylistAddSongViewModel.c = string;
        Bundle arguments2 = getArguments();
        boolean z2 = true;
        if (arguments2 != null) {
            Integer numValueOf = Integer.valueOf(arguments2.getInt("playlist_category"));
            if (numValueOf.intValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (Boolean.valueOf(z).booleanValue()) {
                num = numValueOf;
            }
        }
        musicPlaylistAddSongViewModel.d = num;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || !arguments3.getBoolean("mini_luna", false)) {
            z2 = false;
        }
        musicPlaylistAddSongViewModel.e = z2;
        C1AIZ c1aiz = (C1AIZ) musicPlaylistAddSongViewModel.A.getValue();
        Intrinsics.checkNotNullParameter(c1aiz, "<this>");
        getLifecycle().addObserver(c1aiz);
        return (C1363370lTQ) viewModel;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV = GV();
        if (musicPlaylistAddSongViewModelGV != null) {
            musicPlaylistAddSongViewModelGV.h.observe(this, new AObjectS182S0100000_46(this, 79));
            musicPlaylistAddSongViewModelGV.i.observe(this, new AObjectS182S0100000_46(this, 80));
            musicPlaylistAddSongViewModelGV.k.observe(this, new C934603eH(new ALambdaS518S0200000_46(musicPlaylistAddSongViewModelGV, this, 66)));
            musicPlaylistAddSongViewModelGV.f9603m.observe(this, new AObjectS182S0100000_46(this, 81));
            musicPlaylistAddSongViewModelGV.j.observe(this, new AObjectS146S0100000_6(this, 120));
            musicPlaylistAddSongViewModelGV.p.observe(this, new AObjectS144S0100000_4(this, 29));
            musicPlaylistAddSongViewModelGV.n.observe(this, new AObjectS182S0100000_46(this, 82));
            musicPlaylistAddSongViewModelGV.o.observe(this, new AObjectS182S0100000_46(this, 83));
            musicPlaylistAddSongViewModelGV.q.observe(this, new AObjectS182S0100000_46(this, 84));
            MusicPlaylistAddSongViewModel.dl1(musicPlaylistAddSongViewModelGV);
        }
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV2 = GV();
        if (musicPlaylistAddSongViewModelGV2 != null) {
            C508970Jqu.LIZ(this, musicPlaylistAddSongViewModelGV2.K, new ALambdaS930S0100000_46(this, 267));
            C508970Jqu.LIZ(this, musicPlaylistAddSongViewModelGV2.N, new ALambdaS930S0100000_46(this, 268));
            C508970Jqu.LIZ(this, musicPlaylistAddSongViewModelGV2.M, new ALambdaS930S0100000_46(this, 269));
            C508970Jqu.LIZ(this, musicPlaylistAddSongViewModelGV2.P, new ALambdaS930S0100000_46(this, 270));
            C508970Jqu.LIZ(this, musicPlaylistAddSongViewModelGV2.L, new ALambdaS518S0200000_46(musicPlaylistAddSongViewModelGV2, this, 67));
            C508970Jqu.LIZ(this, musicPlaylistAddSongViewModelGV2.f9602O, new ALambdaS930S0100000_46(this, 271));
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        long jLongValue;
        String str;
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV2 = GV();
        if (musicPlaylistAddSongViewModelGV2 == null || musicPlaylistAddSongViewModelGV2.r) {
            return;
        }
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV3 = GV();
        if (musicPlaylistAddSongViewModelGV3 != null && (mutableLiveData = musicPlaylistAddSongViewModelGV3.k) != null && (value = mutableLiveData.getValue()) != null && value.booleanValue()) {
            musicPlaylistAddSongViewModelGV2.r = true;
            musicPlaylistAddSongViewModelGV2.o.postValue(Boolean.TRUE);
            String curSecUserId = AccountProxyService.userService().getCurSecUserId();
            int iLIZ = C2188401Ae3.LIZ();
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(musicPlaylistAddSongViewModelGV2.s);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            int serverValue = MusicPlaylistAddSongViewModel.Q.getServerValue();
            if (!Intrinsics.areEqual(musicPlaylistAddSongViewModelGV2.c, "kTempMusicPlaylistID")) {
                str = musicPlaylistAddSongViewModelGV2.c;
            } else {
                str = null;
            }
            Disposable disposableSubscribe = DspRepository.LJI(iLIZ, jLongValue, musicPlaylistAddSongViewModelGV2.e, serverValue, curSecUserId, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(musicPlaylistAddSongViewModelGV2, 262), 50), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(musicPlaylistAddSongViewModelGV2, 263), 50));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C2189431Afi.LIZ(disposableSubscribe, musicPlaylistAddSongViewModelGV2);
            return;
        }
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV4 = GV();
        if (musicPlaylistAddSongViewModelGV4 != null && musicPlaylistAddSongViewModelGV4.l && (musicPlaylistAddSongViewModelGV = GV()) != null) {
            musicPlaylistAddSongViewModelGV.el1();
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlaylistAddSongFragment(int i) {
        this(Page.Null);
        Page.Companion.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1AdI] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1AdD] */
    public PlaylistAddSongFragment(Page page) {
        super(page);
        Intrinsics.checkNotNullParameter(page, "page");
        this.B = -1;
        this.H = new RecyclerView.OnItemTouchListener() { // from class: X.1AdI
            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onRequestDisallowInterceptTouchEvent(boolean z) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
                if (e.getActionMasked() == 0) {
                    PlaylistAddSongFragment playlistAddSongFragment = this.a;
                    SearchEditText searchEditText = playlistAddSongFragment.s;
                    if (searchEditText != null) {
                        searchEditText.setCursorVisible(false);
                    }
                    KeyboardUtils.dismissKeyboard(playlistAddSongFragment.s);
                }
                return false;
            }
        };
        this.I = new DebounceOnClickListener() { // from class: X.1AdD
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                MobParam mobParam;
                String str;
                String enterMethod;
                String strIsEmpty;
                String enterFrom;
                String queueName;
                MutableLiveData mutableLiveData;
                this.a.HV();
                PlaylistAddSongFragment playlistAddSongFragment = this.a;
                PageContext pageContext = playlistAddSongFragment.e;
                Integer num = null;
                if (pageContext != null) {
                    mobParam = pageContext.c;
                } else {
                    mobParam = null;
                }
                MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV = playlistAddSongFragment.GV();
                if (musicPlaylistAddSongViewModelGV == null || (str = musicPlaylistAddSongViewModelGV.c) == null) {
                    str = "";
                }
                if (mobParam != null) {
                    enterMethod = mobParam.getEnterMethod();
                    strIsEmpty = mobParam.isEmpty();
                    enterFrom = mobParam.getEnterFrom();
                    queueName = mobParam.getQueueName();
                } else {
                    enterMethod = null;
                    strIsEmpty = null;
                    enterFrom = null;
                    queueName = null;
                }
                MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV2 = this.a.GV();
                if (musicPlaylistAddSongViewModelGV2 != null && (mutableLiveData = musicPlaylistAddSongViewModelGV2.u) != null) {
                    num = (Integer) mutableLiveData.getValue();
                }
                PlaylistAddSongFragment playlistAddSongFragment2 = this.a;
                MusicLoggerUtil.LJJIIZ(str, enterMethod, strIsEmpty, enterFrom, queueName, num, false, playlistAddSongFragment2.q, playlistAddSongFragment2.r, 64);
            }
        };
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV;
        List<C2187861AdB> list;
        C2187801Ad5 c2187801Ad5;
        if (!z && (musicPlaylistAddSongViewModelGV = GV()) != null && (list = musicPlaylistAddSongViewModelGV.f) != null && ((ArrayList) list).size() > 0 && (c2187801Ad5 = this.o) != null) {
            c2187801Ad5.o = null;
            c2187801Ad5.LLLLLJIL(R.string.__res_0x7f11226e);
            c2187801Ad5.setShowFooter(true);
            c2187801Ad5.LLLLLLLLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        PublishPlaylistAnchorInfo publishPlaylistAnchorInfo;
        MDPageKey mDPageKey;
        C2194421Anl c2194421Anl;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        PageContext pageContext = this.e;
        if (pageContext != null && (mDPageKey = pageContext.b) != null) {
            C2191221Aib c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey);
            this.p = c2191221AibLIZLLL;
            if (c2191221AibLIZLLL != null && (c2194421Anl = c2191221AibLIZLLL.LIZLLL) != null) {
                c2194421Anl.LJIJ(this);
            }
        }
        Bundle arguments = getArguments();
        FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData = null;
        if (arguments != null) {
            publishPlaylistAnchorInfo = (PublishPlaylistAnchorInfo) arguments.getParcelable("EXTRA_KEY_PUBLISH_PLAYLIST_ANCHOR_INFO");
        } else {
            publishPlaylistAnchorInfo = null;
        }
        this.q = publishPlaylistAnchorInfo;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            feedAnchorPlaylistVideoCreatePageReportData = (FeedAnchorPlaylistVideoCreatePageReportData) arguments2.getParcelable("EXTRA_KEY_PLAYLIST_VIDEO_CREATE_INFO");
        }
        this.r = feedAnchorPlaylistVideoCreatePageReportData;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        boolean z;
        C2194581Ao1 current;
        Pair<ArrayList<C2187821Ad7>, Boolean> value;
        ArrayList<C2187821Ad7> first;
        String id;
        String id2;
        Object next;
        String id3;
        String id4;
        C2194421Anl c2194421Anl;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        if (currentState != PlaybackState.PLAYBACK_STATE_START && currentState != PlaybackState.PLAYBACK_STATE_PLAYING) {
            z = false;
        } else {
            z = true;
        }
        C2191221Aib c2191221Aib = this.p;
        Object obj = null;
        if (c2191221Aib != null && (c2194421Anl = c2191221Aib.LIZLLL) != null) {
            current = c2194421Anl.getCurrent();
        } else {
            current = null;
        }
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV = GV();
        if (musicPlaylistAddSongViewModelGV != null) {
            Iterator it = ((ArrayList) musicPlaylistAddSongViewModelGV.f).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C2194521Anv c2194521Anv = ((C2187861AdB) next).LIZIZ;
                    if (c2194521Anv != null) {
                        id3 = c2194521Anv.getId();
                    } else {
                        id3 = null;
                    }
                    if (current != null) {
                        id4 = current.getId();
                    } else {
                        id4 = null;
                    }
                    if (Intrinsics.areEqual(id3, id4)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C2187861AdB c2187861AdB = (C2187861AdB) next;
            if (c2187861AdB != null) {
                c2187861AdB.LIZJ = z;
                PlaybackState playbackState = PlaybackState.PLAYBACK_STATE_START;
                C2187801Ad5 c2187801Ad5 = this.o;
                if (c2187801Ad5 != null) {
                    c2187801Ad5.LLLLZLLIL(c2187861AdB);
                }
            }
        }
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV2 = GV();
        if (musicPlaylistAddSongViewModelGV2 != null && (value = musicPlaylistAddSongViewModelGV2.M.getValue()) != null && (first = value.getFirst()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<C2187821Ad7> it2 = first.iterator();
            while (it2.hasNext()) {
                Object obj2 = it2.next().LIZIZ;
                if ((obj2 instanceof C2187861AdB) && obj2 != null) {
                    arrayList.add(obj2);
                }
            }
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next2 = it3.next();
                C2194521Anv c2194521Anv2 = ((C2187861AdB) next2).LIZIZ;
                if (c2194521Anv2 != null) {
                    id = c2194521Anv2.getId();
                } else {
                    id = null;
                }
                if (current != null) {
                    id2 = current.getId();
                } else {
                    id2 = null;
                }
                if (Intrinsics.areEqual(id, id2)) {
                    obj = next2;
                    break;
                }
            }
            C2187861AdB c2187861AdB2 = (C2187861AdB) obj;
            if (c2187861AdB2 != null) {
                c2187861AdB2.LIZJ = z;
                PlaybackState playbackState2 = PlaybackState.PLAYBACK_STATE_START;
                C2187811Ad6 c2187811Ad6 = this.A;
                if (c2187811Ad6 != null) {
                    c2187811Ad6.LLLLZLLIL(c2187861AdB2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a  */
    @Override // X.InterfaceC2187781Ad3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G1(X.C2187861AdB r15) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.addsong.PlaylistAddSongFragment.G1(X.1AdB):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.0kiK, X.1Ad5, X.1Ad6, androidx.recyclerview.widget.RecyclerView$Adapter] */
    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public void initView(View view) {
        MutableLiveData mutableLiveData;
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2wy_res_0x7f0abba7);
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.I);
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wo__res_0x7f0a9481);
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(getContext());
        wrapLinearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(wrapLinearLayoutManager);
        C1315180kDh.LIZIZ(recyclerView, this, 10, true);
        C2187801Ad5 c2187801Ad5 = new C2187801Ad5();
        c2187801Ad5.x = this;
        this.o = c2187801Ad5;
        recyclerView.setAdapter(c2187801Ad5);
        this.C = recyclerView;
        recyclerView.addOnItemTouchListener(this.H);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(50);
        }
        this.D = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wbb);
        SearchEditText searchEditText = (SearchEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.et_search_kw);
        this.s = searchEditText;
        if (searchEditText != null) {
            searchEditText.addTextChangedListener(new TextWatcher() { // from class: X.1AdF
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable s) {
                    MutableLiveData<MusicPlaylistAddSongViewModel.Companion.AddPageStates> mutableLiveData2;
                    MutableLiveData<Boolean> mutableLiveData3;
                    int i;
                    Intrinsics.checkNotNullParameter(s, "s");
                    PlaylistAddSongFragment playlistAddSongFragment = this.a;
                    String string = s.toString();
                    playlistAddSongFragment.getClass();
                    if (!TextUtils.isEmpty(string)) {
                        string = StringsKt__StringsKt.trim((CharSequence) string).toString();
                    }
                    ImageButton imageButton = playlistAddSongFragment.f9606t;
                    if (imageButton != null) {
                        if (!TextUtils.isEmpty(string)) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        imageButton.setVisibility(i);
                    }
                    if (TextUtils.isEmpty(string)) {
                        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV = playlistAddSongFragment.GV();
                        if (musicPlaylistAddSongViewModelGV != null && (mutableLiveData3 = musicPlaylistAddSongViewModelGV.K) != null) {
                            mutableLiveData3.postValue(Boolean.FALSE);
                        }
                        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV2 = playlistAddSongFragment.GV();
                        if (musicPlaylistAddSongViewModelGV2 != null && (mutableLiveData2 = musicPlaylistAddSongViewModelGV2.N) != null) {
                            mutableLiveData2.postValue(MusicPlaylistAddSongViewModel.Companion.AddPageStates.Init);
                            return;
                        }
                        return;
                    }
                    playlistAddSongFragment.IV(300L, string);
                }
            });
        }
        SearchEditText searchEditText2 = this.s;
        if (searchEditText2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(searchEditText2, new ATListenerS650S0100000_46(this, 5));
        }
        SearchEditText searchEditText3 = this.s;
        if (searchEditText3 != null) {
            searchEditText3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.1AdG
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    SearchEditText searchEditText4;
                    Editable text;
                    if (!NoDoubleClickUtils.isDoubleClick(textView) && i == 3 && (searchEditText4 = this.a.s) != null && (text = searchEditText4.getText()) != null) {
                        PlaylistAddSongFragment playlistAddSongFragment = this.a;
                        String string = text.toString();
                        playlistAddSongFragment.getClass();
                        if (!TextUtils.isEmpty(string)) {
                            string = StringsKt__StringsKt.trim((CharSequence) string).toString();
                        }
                        playlistAddSongFragment.IV(1L, string);
                        SearchEditText searchEditText5 = playlistAddSongFragment.s;
                        if (searchEditText5 != null) {
                            searchEditText5.setCursorVisible(false);
                        }
                        KeyboardUtils.dismissKeyboard(playlistAddSongFragment.s);
                        return true;
                    }
                    return true;
                }
            });
        }
        ImageButton imageButton = (ImageButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.btn_clear);
        this.f9606t = imageButton;
        if (imageButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageButton, new DebounceOnClickListener() { // from class: X.1AdJ
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view2) {
                    SearchEditText searchEditText4 = this.a.s;
                    if (searchEditText4 != null) {
                        searchEditText4.setText("");
                    }
                }
            });
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dsa);
        this.y = constraintLayout;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(constraintLayout, new View.OnTouchListener() { // from class: X.1AdL
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return true;
                }
            });
        }
        MDErrorView mDErrorView = (MDErrorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r38);
        this.z = mDErrorView;
        if (mDErrorView != null) {
            mDErrorView.setRetryClickListener(new DebounceOnClickListener() { // from class: X.1AdH
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view2) {
                    Object text;
                    MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV = this.a.GV();
                    if (musicPlaylistAddSongViewModelGV != null) {
                        SearchEditText searchEditText4 = this.a.s;
                        if (searchEditText4 == null || (text = searchEditText4.getText()) == null) {
                            text = "";
                        }
                        String keyWord = text.toString();
                        if (!TextUtils.isEmpty(keyWord)) {
                            keyWord = StringsKt__StringsKt.trim((CharSequence) keyWord).toString();
                        }
                        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
                        if (keyWord.length() != 0) {
                            musicPlaylistAddSongViewModelGV.il1(1L, keyWord);
                        }
                    }
                }
            });
        }
        MDErrorView mDErrorView2 = this.z;
        if (mDErrorView2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(mDErrorView2, new ATListenerS650S0100000_46(this, 6));
        }
        RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wp5);
        this.x = recyclerView2;
        if (recyclerView2 != null) {
            WrapLinearLayoutManager wrapLinearLayoutManager2 = new WrapLinearLayoutManager(getContext());
            wrapLinearLayoutManager2.setOrientation(1);
            recyclerView2.setLayoutManager(wrapLinearLayoutManager2);
        }
        ?? r1 = new C2187801Ad5() { // from class: X.1Ad6
            @Override // X.C2187801Ad5, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
                Context context = null;
                if (i != 1) {
                    if (i != 4) {
                        if (viewGroup != null) {
                            context = viewGroup.getContext();
                        }
                        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2448, viewGroup, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0eVK
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                            }
                        };
                    }
                    if (viewGroup != null) {
                        context = viewGroup.getContext();
                    }
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2448, viewGroup, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                    return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0eVK
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                        }
                    };
                }
                if (viewGroup != null) {
                    context = viewGroup.getContext();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d241f, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
                return new C2187851AdA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            }

            @Override // X.C2187801Ad5, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                ViewGroup.LayoutParams layoutParams;
                Object first;
                Integer num;
                int iIntValue;
                Object second;
                int iIntValue2;
                Pair pair;
                Pair pair2;
                if (viewHolder instanceof C2187851AdA) {
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    ((C2187851AdA) viewHolder).k2((C2187821Ad7) obj, this.x);
                    return;
                }
                if (!(viewHolder instanceof C1095470eVK)) {
                    return;
                }
                Object obj2 = this.mItems.get(i);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                C2187821Ad7 addSongItem = (C2187821Ad7) obj2;
                viewHolder.getClass();
                Intrinsics.checkNotNullParameter(addSongItem, "addSongItem");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.dqv);
                Integer num2 = null;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                Object obj3 = addSongItem.LIZIZ;
                if ((obj3 instanceof Pair) && (pair2 = (Pair) obj3) != null) {
                    first = pair2.getFirst();
                } else {
                    first = null;
                }
                if (first instanceof Integer) {
                    num = (Integer) first;
                } else {
                    num = null;
                }
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                Object obj4 = addSongItem.LIZIZ;
                if ((obj4 instanceof Pair) && (pair = (Pair) obj4) != null) {
                    second = pair.getSecond();
                } else {
                    second = null;
                }
                if (second instanceof Integer) {
                    num2 = (Integer) second;
                }
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                if (iIntValue == -1) {
                    if (layoutParams != null) {
                        layoutParams.height = iIntValue;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
                        return;
                    }
                } else {
                    if (layoutParams != null) {
                        layoutParams.height = iIntValue - iIntValue2;
                    }
                    int screenHeight = (DeviceUtils.getScreenHeight(viewHolder.itemView.getContext()) - iIntValue) - iIntValue2;
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
                        return;
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, screenHeight);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
            }
        };
        r1.x = this;
        r1.o = new InterfaceC1512505pI() { // from class: X.1AdE
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                Pair<ArrayList<C2187821Ad7>, Boolean> value;
                ArrayList<C2187821Ad7> first;
                String str;
                MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV = this.a.GV();
                if (musicPlaylistAddSongViewModelGV != null) {
                    Integer value2 = musicPlaylistAddSongViewModelGV.P.getValue();
                    if ((value2 == null || value2.intValue() != 1) && musicPlaylistAddSongViewModelGV.E.length() != 0 && (value = musicPlaylistAddSongViewModelGV.M.getValue()) != null && (first = value.getFirst()) != null && !first.isEmpty()) {
                        Ref.IntRef intRef = new Ref.IntRef();
                        String str2 = musicPlaylistAddSongViewModelGV.E;
                        long j = musicPlaylistAddSongViewModelGV.G;
                        String str3 = musicPlaylistAddSongViewModelGV.H;
                        if (!Intrinsics.areEqual(musicPlaylistAddSongViewModelGV.c, "kTempMusicPlaylistID")) {
                            str = musicPlaylistAddSongViewModelGV.c;
                        } else {
                            str = null;
                        }
                        Disposable disposableSubscribe = RxJavaExtensionKt.LIZJ(RxJavaExtensionKt.LJ(DspRepository.LJIIJJI(str2, str3, j, musicPlaylistAddSongViewModelGV.e, str))).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS928S0100000_44(musicPlaylistAddSongViewModelGV, 92), 50)).doOnDispose(new AActionS603S0100000_44(musicPlaylistAddSongViewModelGV, 0)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(musicPlaylistAddSongViewModelGV, intRef, 64), 50), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(musicPlaylistAddSongViewModelGV, 264), 50));
                        musicPlaylistAddSongViewModelGV.D = disposableSubscribe;
                        if (disposableSubscribe != null) {
                            C2189431Afi.LIZ(disposableSubscribe, musicPlaylistAddSongViewModelGV);
                        }
                    }
                }
            }
        };
        this.A = r1;
        RecyclerView recyclerView3 = this.x;
        if (recyclerView3 != 0) {
            recyclerView3.setAdapter(r1);
        }
        RecyclerView recyclerView4 = this.x;
        if (recyclerView4 != null) {
            recyclerView4.addOnItemTouchListener(this.H);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pxp);
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnTouchListener() { // from class: X.1AdK
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return true;
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dqa);
        this.G = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV = GV();
        if (musicPlaylistAddSongViewModelGV != null && (mutableLiveData = musicPlaylistAddSongViewModelGV.u) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS141S0100000_1(this, 21));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019f  */
    @Override // X.InterfaceC2187781Ad3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Rm(X.C2187861AdB r18) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.addsong.PlaylistAddSongFragment.Rm(X.1AdB):void");
    }

    public final void IV(long j, String keyWord) {
        C2194421Anl c2194421Anl;
        long jLongValue;
        if (TextUtils.equals(this.u, keyWord)) {
            Long l = this.v;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = Long.MAX_VALUE;
            }
            if (j >= jLongValue) {
                return;
            }
        }
        this.u = keyWord;
        this.v = Long.valueOf(j);
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV = GV();
        if (musicPlaylistAddSongViewModelGV != null) {
            Intrinsics.checkNotNullParameter(keyWord, "keyWord");
            if (TextUtils.equals(musicPlaylistAddSongViewModelGV.E, keyWord) || TextUtils.isEmpty(keyWord)) {
                return;
            }
            C2191221Aib c2191221Aib = this.p;
            if (c2191221Aib != null && (c2194421Anl = c2191221Aib.LIZLLL) != null) {
                c2194421Anl.stop(null);
            }
            MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV2 = GV();
            if (musicPlaylistAddSongViewModelGV2 != null) {
                musicPlaylistAddSongViewModelGV2.il1(j, keyWord);
            }
        }
    }
}
