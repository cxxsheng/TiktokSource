package com.ss.android.ugc.aweme.miniluna.collection;

import X.AbstractC2189631Ag2;
import X.AbstractC2194381Anh;
import X.C08PB;
import X.C1288590jWo;
import X.C1315180kDh;
import X.C1363370lTQ;
import X.C2188411Ae4;
import X.C2189291AfU;
import X.C2189431Afi;
import X.C2189551Afu;
import X.C2189671Ag6;
import X.C2190031Agg;
import X.C2191591AjC;
import X.C2191621AjF;
import X.C2192291AkK;
import X.C2192381AkT;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2194861AoT;
import X.C301250Bke;
import X.C418600GMt;
import X.C807740Vfd;
import X.InterfaceC1017920cUF;
import X.InterfaceC1512505pI;
import X.InterfaceC2190141Agr;
import X.InterfaceC301270Bkg;
import Y.ACListenerS264S0200000_46;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import Y.AObjectS158S0100000_20;
import Y.AObjectS182S0100000_46;
import Y.ASListenerS32S0100000_46;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.apibean.SongListStatusInfo;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.dsp.common.eventbus.CollectStatusChanged;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playlist.base.MusicLoadingDialog;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MiniLunaPageParams;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.miniluna.collection.MDLunaOtherCollectFragment;
import com.ss.android.ugc.aweme.miniluna.idl.media.MediaResourceType;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.AFLambdaS460S0000000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class MDLunaOtherCollectFragment extends AbstractC2189631Ag2 implements InterfaceC1017920cUF, InterfaceC1512505pI, ICollectClickListener, C08PB {
    public static final /* synthetic */ int L = 0;
    public final AObjectS182S0100000_46 A;
    public final AObjectS182S0100000_46 B;
    public final AObjectS182S0100000_46 C;
    public final AObjectS182S0100000_46 D;
    public final AObjectS182S0100000_46 E;
    public final AObjectS182S0100000_46 F;
    public final AObjectS182S0100000_46 G;
    public final AObjectS182S0100000_46 H;
    public final AObjectS182S0100000_46 I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS182S0100000_46 f11273J;
    public final AObjectS158S0100000_20 K;
    public RecyclerView p;
    public C2189671Ag6 q;
    public C2189551Afu r;
    public MusicLoadingDialog s;

    /* renamed from: t, reason: collision with root package name */
    public C1288590jWo f11274t;
    public C1288590jWo u;
    public Bundle v;
    public TabInfo w;
    public boolean x;
    public final AObjectS182S0100000_46 y;
    public final AObjectS182S0100000_46 z;

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void CV() {
        this.x = true;
    }

    @Override // X.AbstractC2189631Ag2, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/miniluna/collection/MDLunaOtherCollectFragment";
    }

    @Override // X.AbstractC2189631Ag2, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MDLunaOtherCollectFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final int layoutId() {
        return R.layout.__res_0x7f0d240d;
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void pG() {
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void ui(C2194521Anv data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final boolean useMiniLuna() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final boolean w8() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final boolean wV() {
        return this.x;
    }

    public final LunaOtherCollectViewModel HV() {
        C1363370lTQ c1363370lTQ = this.f;
        if (c1363370lTQ instanceof LunaOtherCollectViewModel) {
            return (LunaOtherCollectViewModel) c1363370lTQ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            IV();
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        DspPlaylist dspPlaylist;
        LunaOtherCollectViewModel lunaOtherCollectViewModelHV = HV();
        if (lunaOtherCollectViewModelHV != null && (dspPlaylist = lunaOtherCollectViewModelHV.c) != null && dspPlaylist.getHasMore()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C2189671Ag6 c2189671Ag6 = this.q;
        if (c2189671Ag6 != null) {
            c2189671Ag6.showLoadMoreLoading();
        }
        LunaOtherCollectViewModel lunaOtherCollectViewModelHV = HV();
        if (lunaOtherCollectViewModelHV != null) {
            lunaOtherCollectViewModelHV.loadMore();
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        C2189671Ag6 c2189671Ag6 = this.q;
        if (c2189671Ag6 != null) {
            c2189671Ag6.showLoadMoreLoading();
        }
        LunaOtherCollectViewModel lunaOtherCollectViewModelHV = HV();
        if (lunaOtherCollectViewModelHV != null) {
            lunaOtherCollectViewModelHV.loadMore();
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final HashMap<String, String> xV() {
        String str;
        HashMap<String, String> map = new HashMap<>();
        LunaOtherCollectViewModel lunaOtherCollectViewModelHV = HV();
        if (lunaOtherCollectViewModelHV == null || (str = lunaOtherCollectViewModelHV.i) == null) {
            str = "";
        }
        map.put("group_id", str);
        map.put("group_type", "user");
        return map;
    }

    public final void IV() {
        DiversionEntranceParam diversionEntranceParam;
        TabInfo tabInfo = this.w;
        if (tabInfo != null) {
            PageContext pageContext = this.e;
            if (pageContext != null) {
                diversionEntranceParam = pageContext.e;
            } else {
                diversionEntranceParam = null;
            }
            MiniLunaEnterData miniLunaEnterDataLIZJ = C2189291AfU.LIZJ(pageContext);
            C2192291AkK c2192291AkK = MiniLunaPage.Companion;
            PageContext pageContext2 = this.e;
            c2192291AkK.getClass();
            MiniLunaPage miniLunaPageLIZ = C2192291AkK.LIZ(pageContext2);
            C2192381AkT c2192381AkT = MiniLunaSceneName.Companion;
            PageContext pageContext3 = this.e;
            c2192381AkT.getClass();
            MusicLoggerUtil.LJJJI(tabInfo, diversionEntranceParam, miniLunaEnterDataLIZJ, miniLunaPageLIZ, C2192381AkT.LIZIZ(pageContext3), null);
        }
    }

    @Override // X.C08PB
    public final void Kz() {
        String enterFrom;
        String str;
        MobParam mobParam;
        PageContext pageContext = this.e;
        String str2 = "";
        if (pageContext == null || (mobParam = pageContext.c) == null || (enterFrom = mobParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        LunaOtherCollectViewModel lunaOtherCollectViewModelHV = HV();
        if (lunaOtherCollectViewModelHV != null && (str = lunaOtherCollectViewModelHV.i) != null) {
            str2 = str;
        }
        MiniLunaLoggerUtil.LJIILL(enterFrom, "ta_music", str2);
    }

    public final void showEmpty() {
        DspPlaylist dspPlaylist;
        LunaOtherCollectViewModel lunaOtherCollectViewModelHV = HV();
        if (lunaOtherCollectViewModelHV != null && (dspPlaylist = lunaOtherCollectViewModelHV.c) != null && !dspPlaylist.getHasMore()) {
            C2189671Ag6 c2189671Ag6 = this.q;
            if (c2189671Ag6 != null) {
                c2189671Ag6.LLLLLJIL(R.string.__res_0x7f11226e);
                c2189671Ag6.setShowFooter(true);
                c2189671Ag6.LLLLLLLLLL();
                c2189671Ag6.o = null;
                return;
            }
            return;
        }
        C2189671Ag6 c2189671Ag62 = this.q;
        if (c2189671Ag62 == null) {
            return;
        }
        c2189671Ag62.resetLoadMoreState();
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        String string;
        ViewModel viewModel = ViewModelProviders.of(requireActivity()).get((Class<ViewModel>) LunaOtherCollectViewModel.class);
        LunaOtherCollectViewModel lunaOtherCollectViewModel = (LunaOtherCollectViewModel) viewModel;
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("KEY_USER_ID");
        } else {
            string = null;
        }
        lunaOtherCollectViewModel.i = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("KEY_SEC_USER_ID");
        }
        lunaOtherCollectViewModel.j = string2;
        return (C1363370lTQ) viewModel;
    }

    @Override // X.C08PB
    public final void RA() {
        String enterFrom;
        String str;
        MobParam mobParam;
        Context context = getContext();
        if (context != null) {
            DspParam dspParam = new DspParam();
            MobParam mobParam2 = new MobParam();
            mobParam2.setMiniLunaEnterData(new MiniLunaEnterData("others_music_dsp", null, null, null, 14));
            dspParam.setMobParam(mobParam2);
            new DspHelper().LIZLLL(context, null, null, null, TabInfo.DSP_GUESS_LIKE, null, dspParam, true, null, MediaResourceType.TRACK, null);
            PageContext pageContext = this.e;
            String str2 = "";
            if (pageContext == null || (mobParam = pageContext.c) == null || (enterFrom = mobParam.getEnterFrom()) == null) {
                enterFrom = "";
            }
            LunaOtherCollectViewModel lunaOtherCollectViewModelHV = HV();
            if (lunaOtherCollectViewModelHV != null && (str = lunaOtherCollectViewModelHV.i) != null) {
                str2 = str;
            }
            MiniLunaLoggerUtil.LJIILJJIL(enterFrom, "ta_music", str2);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
        LunaOtherCollectViewModel lunaOtherCollectViewModelHV = HV();
        if (lunaOtherCollectViewModelHV != null) {
            lunaOtherCollectViewModelHV.k.observeForever(this.y);
            lunaOtherCollectViewModelHV.l.observeForever(this.z);
            lunaOtherCollectViewModelHV.f11266m.observeForever(this.A);
            lunaOtherCollectViewModelHV.n.observeForever(this.B);
            lunaOtherCollectViewModelHV.o.observeForever(this.C);
            lunaOtherCollectViewModelHV.p.observeForever(this.D);
            lunaOtherCollectViewModelHV.q.observeForever(this.E);
            lunaOtherCollectViewModelHV.r.observeForever(this.F);
            lunaOtherCollectViewModelHV.s.observeForever(this.G);
            lunaOtherCollectViewModelHV.f11267t.observeForever(this.H);
            lunaOtherCollectViewModelHV.u.observeForever(this.I);
            lunaOtherCollectViewModelHV.v.observeForever(this.f11273J);
            lunaOtherCollectViewModelHV.w.observeForever(this.K);
        }
    }

    @Override // X.AbstractC2189631Ag2, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C1288590jWo c1288590jWo = this.f11274t;
        if (c1288590jWo != null) {
            c1288590jWo.LIZIZ();
        }
        LunaOtherCollectViewModel lunaOtherCollectViewModelHV = HV();
        if (lunaOtherCollectViewModelHV != null) {
            lunaOtherCollectViewModelHV.k.removeObserver(this.y);
            lunaOtherCollectViewModelHV.l.removeObserver(this.z);
            lunaOtherCollectViewModelHV.f11266m.removeObserver(this.A);
            lunaOtherCollectViewModelHV.n.removeObserver(this.B);
            lunaOtherCollectViewModelHV.o.removeObserver(this.C);
            lunaOtherCollectViewModelHV.p.removeObserver(this.D);
            lunaOtherCollectViewModelHV.q.removeObserver(this.E);
            lunaOtherCollectViewModelHV.r.removeObserver(this.F);
            lunaOtherCollectViewModelHV.s.removeObserver(this.G);
            lunaOtherCollectViewModelHV.f11267t.removeObserver(this.H);
            lunaOtherCollectViewModelHV.u.removeObserver(this.I);
            lunaOtherCollectViewModelHV.v.removeObserver(this.f11273J);
            lunaOtherCollectViewModelHV.w.removeObserver(this.K);
        }
        EventBusWrapper.unregister(this);
        super.onDestroyView();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MDLunaOtherCollectFragment() {
        MiniLunaSceneName.Companion.getClass();
        MiniLunaSceneName miniLunaSceneName = MiniLunaSceneName.USER;
        MiniLunaPage.Companion.getClass();
        super(new Page(miniLunaSceneName, MiniLunaPage.USER, null));
        this.x = true;
        this.y = new AObjectS182S0100000_46(this, 159);
        this.z = new AObjectS182S0100000_46(this, 157);
        this.A = new AObjectS182S0100000_46(this, 156);
        this.B = new AObjectS182S0100000_46(this, 158);
        this.C = new AObjectS182S0100000_46(this, 162);
        this.D = new AObjectS182S0100000_46(this, 161);
        this.E = new AObjectS182S0100000_46(this, 165);
        this.F = new AObjectS182S0100000_46(this, 163);
        this.G = new AObjectS182S0100000_46(this, BalanceExecutionNormalLow.ID);
        this.H = new AObjectS182S0100000_46(this, 164);
        this.I = new AObjectS182S0100000_46(this, 154);
        this.f11273J = new AObjectS182S0100000_46(this, 155);
        this.K = new AObjectS158S0100000_20(this, 63);
    }

    @Override // X.AbstractC2189631Ag2
    public final boolean GV() {
        String str;
        MDPageKey mDPageKey = this.d;
        if (mDPageKey != null) {
            str = C2191621AjF.LIZJ(mDPageKey).LJ;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str) && !AccountProxyService.userService().isLogin()) {
            FV(new ACListenerS40S0100000_2(this, 3155));
            MDBaseFragment.EV(this, getString(R.string.__res_0x7f115770), getString(R.string.__res_0x7f115771), getString(R.string.__res_0x7f115716), false, 0, 56);
        } else {
            showLoadingView();
        }
        LunaOtherCollectViewModel lunaOtherCollectViewModelHV = HV();
        if (lunaOtherCollectViewModelHV != null) {
            C2194861AoT c2194861AoT = LunaRepository.LIZ;
            Observable observableOnErrorReturn = LunaRepository.LIZLLL(C807740Vfd.LIZ().LJIILLIIL(), 0L, lunaOtherCollectViewModelHV.j).subscribeOn(Schedulers.io()).onErrorReturn(new AFunctionS477S0100000_46(AFLambdaS386S0000000_28.get$arr$(84), 22));
            String str2 = lunaOtherCollectViewModelHV.j;
            if (str2 == null) {
                str2 = "";
            }
            Observable observableOnErrorReturn2 = LunaRepository.LIZ(str2).subscribeOn(Schedulers.io()).onErrorReturn(new AFunctionS477S0100000_46(AFLambdaS403S0000000_44.get$arr$(177), 22));
            final AFLambdaS460S0000000_46 aFLambdaS460S0000000_46 = AFLambdaS460S0000000_46.get$arr$(5);
            Disposable disposableSubscribe = Observable.zip(observableOnErrorReturn, observableOnErrorReturn2, new BiFunction(aFLambdaS460S0000000_46) { // from class: X.1AgK
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS460S0000000_46, "function");
                    this.LIZ = aFLambdaS460S0000000_46;
                }

                @Override // io.reactivex.functions.BiFunction
                public final /* synthetic */ Object apply(Object obj, Object obj2) {
                    return this.LIZ.invoke(obj, obj2);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(lunaOtherCollectViewModelHV, 523), 80));
            if (disposableSubscribe != null) {
                C2189431Afi.LIZ(disposableSubscribe, lunaOtherCollectViewModelHV);
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void UF(SongListInfo songListInfo) {
        MusicLoggerUtil.LJJLIIIJILLIZJL(this.e, songListInfo);
    }

    @Override // X.AbstractC2189631Ag2, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z && isAdded()) {
            IV();
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void gs(PlayMode playMode) {
        AbstractC2194381Anh abstractC2194381AnhYk1;
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        LunaOtherCollectViewModel lunaOtherCollectViewModelHV = HV();
        if (lunaOtherCollectViewModelHV != null && (abstractC2194381AnhYk1 = lunaOtherCollectViewModelHV.Yk1()) != null) {
            abstractC2194381AnhYk1.LJJI(playMode, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final PlaybackState Lu(C2194521Anv data) {
        AbstractC2194381Anh abstractC2194381AnhYk1;
        Intrinsics.checkNotNullParameter(data, "data");
        LunaOtherCollectViewModel lunaOtherCollectViewModelHV = HV();
        C2194581Ao1 current = null;
        if (lunaOtherCollectViewModelHV != null) {
            abstractC2194381AnhYk1 = lunaOtherCollectViewModelHV.Yk1();
            if (abstractC2194381AnhYk1 != null) {
                current = abstractC2194381AnhYk1.getCurrent();
            }
        } else {
            abstractC2194381AnhYk1 = null;
        }
        if (Intrinsics.areEqual(current, data)) {
            PlaybackState playbackStateLIZ = abstractC2194381AnhYk1.LIZ();
            if (playbackStateLIZ != null && playbackStateLIZ.isPlayingState()) {
                return PlaybackState.PLAYBACK_STATE_PLAYING;
            }
            PlaybackState playbackStateLIZ2 = abstractC2194381AnhYk1.LIZ();
            PlaybackState playbackState = PlaybackState.PLAYBACK_STATE_STOPPED;
            if (playbackStateLIZ2 == playbackState) {
                return playbackState;
            }
            return PlaybackState.PLAYBACK_STATE_PAUSED;
        }
        return PlaybackState.PLAYBACK_STATE_STOPPED;
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        if (!z) {
            C2189671Ag6 c2189671Ag6 = this.q;
            if (c2189671Ag6 != null && ((ArrayList) c2189671Ag6.LLLLLZ()).size() == 0) {
                C2189671Ag6 c2189671Ag62 = this.q;
                if (c2189671Ag62 != null) {
                    c2189671Ag62.setShowFooter(false);
                    c2189671Ag62.resetLoadMoreState();
                    return;
                }
                return;
            }
            C2189671Ag6 c2189671Ag63 = this.q;
            if (c2189671Ag63 == null) {
                return;
            }
            c2189671Ag63.LLLLLJIL(R.string.__res_0x7f11226e);
            c2189671Ag63.setShowFooter(true);
            c2189671Ag63.LLLLLLLLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void tM(boolean z) {
        DspPlaylist dspPlaylist;
        if (z) {
            C2189671Ag6 c2189671Ag6 = this.q;
            if (c2189671Ag6 != null) {
                c2189671Ag6.resetLoadMoreState();
                return;
            }
            return;
        }
        LunaOtherCollectViewModel lunaOtherCollectViewModelHV = HV();
        if (lunaOtherCollectViewModelHV != null && (dspPlaylist = lunaOtherCollectViewModelHV.c) != null && dspPlaylist.getHasMore()) {
            C2189671Ag6 c2189671Ag62 = this.q;
            if (c2189671Ag62 != null) {
                c2189671Ag62.showLoadMoreLoading();
            }
            LunaOtherCollectViewModel lunaOtherCollectViewModelHV2 = HV();
            if (lunaOtherCollectViewModelHV2 == null) {
                return;
            }
            lunaOtherCollectViewModelHV2.loadMore();
            return;
        }
        showEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void Yj(C2194521Anv data) {
        DspPlaylist dspPlaylist;
        List<Object> listEmptyList;
        Intrinsics.checkNotNullParameter(data, "data");
        LunaOtherCollectViewModel lunaOtherCollectViewModelHV = HV();
        if (lunaOtherCollectViewModelHV != null && (dspPlaylist = lunaOtherCollectViewModelHV.c) != 0) {
            dspPlaylist.LJ();
            C2189671Ag6 c2189671Ag6 = this.q;
            if (c2189671Ag6 != null) {
                listEmptyList = c2189671Ag6.LLLLLZ();
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Intrinsics.checkNotNull(listEmptyList, "null cannot be cast to non-null type java.util.ArrayList<com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDDataSource>");
            dspPlaylist.LJFF(listEmptyList);
            Iterator<C2194581Ao1> it = dspPlaylist.LIZIZ().iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getId(), data.getId())) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            dspPlaylist.LIZ(i);
            C2189551Afu c2189551Afu = this.r;
            if (c2189551Afu == null) {
                c2189551Afu = (C2189551Afu) ViewModelProviders.of(requireActivity()).get(C2189551Afu.class);
                this.r = c2189551Afu;
            }
            c2189551Afu.g.setValue(dspPlaylist);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void gq(ICollectClickListener.ToMoreEnterMethod enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intent intent = new Intent(getActivity(), (Class<?>) LunaUserPlaylistActivity.class);
        PageContext pageContext = this.e;
        MiniLunaPageParams miniLunaPageParams = null;
        if (pageContext != null) {
            PageContext.CREATOR.getClass();
            PageContext pageContextLIZ = C2191591AjC.LIZ(pageContext);
            MiniLunaPageParams miniLunaPageParams2 = pageContextLIZ.f;
            if (miniLunaPageParams2 != null) {
                miniLunaPageParams = (MiniLunaPageParams) C418600GMt.LIZ(miniLunaPageParams2);
            }
            pageContextLIZ.g = miniLunaPageParams;
            miniLunaPageParams = pageContextLIZ;
        }
        intent.putExtra("EXTRA_KEY_PAGE_CONTEXT", miniLunaPageParams);
        startActivity(intent);
        PageContext pageContext2 = this.e;
        String strName = enterMethod.name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        MusicLoggerUtil.LJJLJ(pageContext2, lowerCase);
    }

    @Subscribe
    public final void onCollectReceive(CollectStatusChanged event) {
        Integer numValueOf;
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        C2189671Ag6 c2189671Ag6 = this.q;
        if (c2189671Ag6 != null) {
            c2189671Ag6.LLLLLZIL(event.LIZ());
        }
        Object obj = event.LIZ;
        LunaOtherCollectViewModel lunaOtherCollectViewModelHV = HV();
        if (lunaOtherCollectViewModelHV != null) {
            numValueOf = Integer.valueOf(lunaOtherCollectViewModelHV.hashCode());
        } else {
            numValueOf = null;
        }
        if (Intrinsics.areEqual(obj, numValueOf)) {
            Context context = getContext();
            Resources resources = getResources();
            if (event.LIZIZ() == CollectStatus.COLLECTED) {
                i = R.string.__res_0x7f115fb7;
            } else {
                i = R.string.__res_0x7f115fa0;
            }
            UIUtils.displayToast(context, resources.getString(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Bundle bundle2;
        Serializable serializable;
        TabInfo tabInfo;
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        Bundle arguments = getArguments();
        Integer numValueOf = null;
        if (arguments != null) {
            bundle2 = arguments.getBundle("KEY_ENTER_SCENE_EXTRA_INFO");
        } else {
            bundle2 = null;
        }
        this.v = bundle2;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("tab_info");
        } else {
            serializable = null;
        }
        if (serializable instanceof TabInfo) {
            tabInfo = (TabInfo) serializable;
        } else {
            tabInfo = null;
        }
        this.w = tabInfo;
        LunaOtherCollectViewModel lunaOtherCollectViewModelHV = HV();
        if (lunaOtherCollectViewModelHV != null) {
            C2188411Ae4 c2188411Ae4 = DspScene.Companion;
            Bundle arguments3 = getArguments();
            if (arguments3 != null) {
                numValueOf = Integer.valueOf(arguments3.getInt("EXTRA_KEY_SCENE"));
            }
            c2188411Ae4.getClass();
            DspScene scene = C2188411Ae4.LIZ(numValueOf);
            MDPageKey mDPageKey = this.d;
            Intrinsics.checkNotNullParameter(scene, "scene");
            lunaOtherCollectViewModelHV.e = scene;
            lunaOtherCollectViewModelHV.d = mDPageKey;
            AbstractC2194381Anh abstractC2194381AnhYk1 = lunaOtherCollectViewModelHV.Yk1();
            if (abstractC2194381AnhYk1 != null) {
                abstractC2194381AnhYk1.LJIJ(lunaOtherCollectViewModelHV);
            }
            AbstractC2194381Anh abstractC2194381AnhYk12 = lunaOtherCollectViewModelHV.Yk1();
            if (abstractC2194381AnhYk12 != null) {
                abstractC2194381AnhYk12.addMusicQueueListener(lunaOtherCollectViewModelHV);
            }
            EventBusWrapper.register(lunaOtherCollectViewModelHV);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void xu(SongListInfo data) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        if (getContext() != null) {
            SongListStatusInfo statusInfo = data.getStatusInfo();
            if (statusInfo != null && statusInfo.getStatus() == 8) {
                z = true;
            } else {
                z = false;
            }
            int i2 = R.string.__res_0x7f1160a2;
            int i3 = R.string.__res_0x7f11608e;
            if (z) {
                i = R.string.__res_0x7f116068;
            } else if (data.getPrivacyStatus() == 0) {
                i = R.string.__res_0x7f1160a0;
            } else {
                i = R.string.__res_0x7f116067;
                i3 = R.string.__res_0x7f116090;
                i2 = R.string.__res_0x7f11608f;
            }
            DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
            builder.setMessage(i);
            builder.setPositiveButton(i3, new ACListenerS264S0200000_46(this, data, 12));
            builder.setNegativeButton(i2, new DialogInterface.OnClickListener() { // from class: X.1AgM
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i4) {
                    dialogInterface.dismiss();
                }
            });
            builder.setCancelable(false);
            builder.create().showDmtDialog();
            MusicLoggerUtil.LJIILIIL(this.e, data);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00ec  */
    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Kd(com.ss.android.ugc.aweme.apibean.SongListInfo r18) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.collection.MDLunaOtherCollectFragment.Kd(com.ss.android.ugc.aweme.apibean.SongListInfo):void");
    }

    @Override // X.AbstractC2189631Ag2, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void initView(View view) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.s = new MusicLoadingDialog(fragmentActivityRequireActivity, R.style.__res_0x7f1204c3, R.string.__res_0x7f1160a1);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        this.p = recyclerView;
        if (recyclerView != null) {
            layoutParams = recyclerView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.topMargin = StatusBarUtils.getStatusBarHeight(getContext()) + ((int) UIUtils.dip2Px(getContext(), 44.0f));
        }
        C2189671Ag6 c2189671Ag6 = new C2189671Ag6(this, this);
        c2189671Ag6.o = this;
        c2189671Ag6.showLoadMoreLoading();
        this.q = c2189671Ag6;
        final RecyclerView recyclerView2 = this.p;
        C1315180kDh.LIZIZ(recyclerView2, this, 3, true);
        this.p = recyclerView2;
        final Context context = recyclerView2.getContext();
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.miniluna.collection.MDLunaOtherCollectFragment$initView$2$layoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutCompleted(RecyclerView.State state) {
                super.onLayoutCompleted(state);
                if (state != null && state.getItemCount() > 0) {
                    MusicLoggerUtil.LJJIIZI(this.b.e);
                }
            }
        };
        wrapLinearLayoutManager.setOrientation(1);
        recyclerView2.setLayoutManager(wrapLinearLayoutManager);
        recyclerView2.setItemAnimator(null);
        recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Tf
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, int i, RecyclerView parent) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (parent.getLayoutManager() != null) {
                    RecyclerView recyclerView3 = recyclerView2;
                    if (i == r0.getItemCount() - 1) {
                        outRect.bottom = (int) UIUtils.dip2Px(recyclerView3.getContext(), 70.0f);
                    }
                }
            }
        });
        recyclerView2.addOnScrollListener(new ASListenerS32S0100000_46(this, 8));
        recyclerView2.setAdapter(this.q);
        new C301250Bke().LIZ(this.p, new InterfaceC301270Bkg() { // from class: X.1AgN
            @Override // X.InterfaceC301270Bkg
            public final String LIZ(int i) {
                return null;
            }

            @Override // X.InterfaceC301270Bkg
            public final void LIZIZ() {
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void Bn(String str, String str2, String str3, String str4) {
        String strLJJLJLI = str;
        C2190031Agg c2190031Agg = MusicPlaylistCreateBottomDialog.Companion;
        InterfaceC2190141Agr interfaceC2190141Agr = new InterfaceC2190141Agr() { // from class: X.1Add
            @Override // X.InterfaceC2190141Agr
            public final void LIZ(SongListInfo songListInfo, MusicPlaylistCreateResponse musicPlaylistCreateResponse) {
                PageContext pageContextLIZ;
                String str5;
                Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
                Intrinsics.checkNotNullParameter(musicPlaylistCreateResponse, "musicPlaylistCreateResponse");
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116063).show();
                Context context = this.LIZ.getContext();
                if (context != null) {
                    MDLunaOtherCollectFragment mDLunaOtherCollectFragment = this.LIZ;
                    String id = songListInfo.getId();
                    int category = songListInfo.getCategory();
                    PageContext pageContext = mDLunaOtherCollectFragment.e;
                    String uid = null;
                    if (pageContext != null) {
                        PageContext.CREATOR.getClass();
                        pageContextLIZ = C2191591AjC.LIZ(pageContext);
                        MobParam mobParam = pageContextLIZ.c;
                        if (mobParam != null) {
                            mobParam.setQueueName(MusicLoggerUtil.LJIIJ(songListInfo, false));
                        }
                        MobParam mobParam2 = pageContextLIZ.c;
                        if (mobParam2 != null) {
                            PageContext pageContext2 = mDLunaOtherCollectFragment.e;
                            if (pageContext2 == null || (str5 = pageContext2.a) == null) {
                                str5 = "";
                            }
                            mobParam2.setEnterFrom(str5);
                        }
                    } else {
                        pageContextLIZ = null;
                    }
                    SongListInfo songListInfo2 = musicPlaylistCreateResponse.getSongListInfo();
                    SongListOwnerInfo ownerInfo = songListInfo.getOwnerInfo();
                    if (ownerInfo != null) {
                        uid = ownerInfo.getUid();
                    }
                    C2187561Ach.LIZ(context, id, category, pageContextLIZ, songListInfo2, uid, 2, true, null, 1664);
                }
            }
        };
        if (strLJJLJLI == null) {
            strLJJLJLI = MusicLoggerUtil.LJJLJLI(this.e);
        }
        C2190031Agg.LIZ(c2190031Agg, interfaceC2190141Agr, null, strLJJLJLI, str2, this.e, str3, str4, null, null, null, true, 898).show(getParentFragmentManager(), getTag());
    }
}
