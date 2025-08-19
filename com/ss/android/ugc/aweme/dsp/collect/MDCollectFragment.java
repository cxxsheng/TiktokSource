package com.ss.android.ugc.aweme.dsp.collect;

import X.AbstractC2189631Ag2;
import X.AbstractC2194381Anh;
import X.C1288590jWo;
import X.C1315180kDh;
import X.C1363370lTQ;
import X.C1363600lTn;
import X.C1363620lTp;
import X.C21712719rW;
import X.C2188081AdX;
import X.C2188411Ae4;
import X.C2188531AeG;
import X.C2189431Afi;
import X.C2189551Afu;
import X.C2189641Ag3;
import X.C2189661Ag5;
import X.C2189681Ag7;
import X.C2189731AgC;
import X.C2189741AgD;
import X.C2189751AgE;
import X.C2190031Agg;
import X.C2190161Agt;
import X.C2191101AiP;
import X.C2191221Aib;
import X.C2191621AjF;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2199171AvQ;
import X.C2199881AwZ;
import X.C301250Bke;
import X.InterfaceC1017920cUF;
import X.InterfaceC1512505pI;
import X.InterfaceC2161408Sb;
import X.InterfaceC2190111Ago;
import X.InterfaceC2190141Agr;
import X.InterfaceC2192251AkG;
import X.InterfaceC301270Bkg;
import Y.ACListenerS264S0200000_46;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS133S0100000_46;
import Y.AObjectS158S0100000_20;
import Y.AObjectS182S0100000_46;
import Y.ASListenerS32S0100000_46;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListStatusInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.collect.CollectViewModel;
import com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener;
import com.ss.android.ugc.aweme.dsp.collect.MDCollectFragment;
import com.ss.android.ugc.aweme.dsp.collect.shareguide.ShareCollectDialogManager;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.eventbus.CollectStatusChanged;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.guide.collect.MusicDiversionService;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.base.MusicLoadingDialog;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import com.ss.android.ugc.aweme.dsp.playlist.userplaylist.UserPlaylistActivity;
import com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerExportService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.CollectDiversion;
import com.ss.android.ugc.aweme.music.model.CollectDiversionReportData;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.io.Serializable;
import java.lang.reflect.GenericDeclaration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class MDCollectFragment extends AbstractC2189631Ag2 implements InterfaceC1017920cUF, InterfaceC1512505pI, ICollectClickListener, InterfaceC2161408Sb, InterfaceC2190111Ago, InterfaceC2192251AkG {
    public static final /* synthetic */ int K = 0;
    public final AObjectS182S0100000_46 A;
    public final AObjectS182S0100000_46 B;
    public final AObjectS182S0100000_46 C;
    public final AObjectS182S0100000_46 D;
    public final AObjectS182S0100000_46 E;
    public final AObjectS182S0100000_46 F;
    public final AObjectS182S0100000_46 G;
    public final AObjectS182S0100000_46 H;
    public final AObjectS158S0100000_20 I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS182S0100000_46 f9587J;
    public RecyclerView p;
    public C2189661Ag5 q;
    public MusicLoadingDialog r;
    public C1288590jWo s;

    /* renamed from: t, reason: collision with root package name */
    public C1288590jWo f9588t;
    public final Lazy u;
    public Bundle v;
    public final AObjectS182S0100000_46 w;
    public final AObjectS182S0100000_46 x;
    public final AObjectS182S0100000_46 y;
    public final AObjectS182S0100000_46 z;

    @Override // X.AbstractC2189631Ag2, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/collect/MDCollectFragment";
    }

    @Override // X.AbstractC2189631Ag2, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MDCollectFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final int layoutId() {
        return R.layout.__res_0x7f0d240a;
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final boolean useMiniLuna() {
        return false;
    }

    @Override // X.InterfaceC2192251AkG
    public final void NK() {
        dp();
    }

    public final CollectViewModel IV() {
        C1363370lTQ c1363370lTQ = this.f;
        if (c1363370lTQ instanceof CollectViewModel) {
            return (CollectViewModel) c1363370lTQ;
        }
        return null;
    }

    @Override // X.InterfaceC2161408Sb
    public final void bB() {
        TrackerAttributionWrapper.LIZLLL("my_music_luna_banner_show", "com.ss.android.ugc.aweme.dsp.collect.MDCollectFragment", "com.ss.android.ugc.aweme.dsp.collect.MDCollectFragment", "logShowBanner", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        CollectViewModel collectViewModelIV = IV();
        if (collectViewModelIV != null) {
            collectViewModelIV.dl1();
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final boolean w8() {
        CollectViewModel collectViewModelIV = IV();
        if (collectViewModelIV != null) {
            return collectViewModelIV.l;
        }
        return false;
    }

    public final C1363370lTQ HV() {
        GenericDeclaration genericDeclaration;
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(requireActivity());
        CollectViewModel collectViewModelIV = IV();
        if (collectViewModelIV != null && collectViewModelIV.l) {
            genericDeclaration = C2190161Agt.class;
        } else {
            genericDeclaration = C2189551Afu.class;
        }
        return (C1363370lTQ) viewModelProviderOf.get((Class) genericDeclaration);
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        DspPlaylist dspPlaylist;
        CollectViewModel collectViewModelIV = IV();
        if (collectViewModelIV != null && (dspPlaylist = collectViewModelIV.e) != null && dspPlaylist.getHasMore()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C2189661Ag5 c2189661Ag5 = this.q;
        if (c2189661Ag5 != null) {
            c2189661Ag5.showLoadMoreLoading();
        }
        CollectViewModel collectViewModelIV = IV();
        if (collectViewModelIV != null) {
            collectViewModelIV.loadMore();
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        C2189661Ag5 c2189661Ag5 = this.q;
        if (c2189661Ag5 != null) {
            c2189661Ag5.showLoadMoreLoading();
        }
        CollectViewModel collectViewModelIV = IV();
        if (collectViewModelIV != null) {
            collectViewModelIV.loadMore();
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        return (C1363370lTQ) ViewModelProviders.of(requireActivity()).get(CollectViewModel.class);
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void pG() {
        C2190161Agt c2190161Agt;
        C2191101AiP c2191101AiP;
        MutableLiveData<Pair<Integer, Boolean>> mutableLiveData;
        C1363370lTQ c1363370lTQHV = HV();
        if ((c1363370lTQHV instanceof C2190161Agt) && (c2190161Agt = (C2190161Agt) c1363370lTQHV) != null && (c2191101AiP = c2190161Agt.e) != null && (mutableLiveData = c2191101AiP.f) != null) {
            mutableLiveData.setValue(TuplesKt.to(0, Boolean.TRUE));
        }
    }

    public final void showEmpty() {
        DspPlaylist dspPlaylist;
        CollectViewModel collectViewModelIV = IV();
        if (collectViewModelIV != null && (dspPlaylist = collectViewModelIV.e) != null && !dspPlaylist.getHasMore()) {
            C2189661Ag5 c2189661Ag5 = this.q;
            if (c2189661Ag5 != null) {
                c2189661Ag5.LLLLLJIL(R.string.__res_0x7f11226e);
                c2189661Ag5.setShowFooter(true);
                c2189661Ag5.LLLLLLLLLL();
                c2189661Ag5.o = null;
                return;
            }
            return;
        }
        C2189661Ag5 c2189661Ag52 = this.q;
        if (c2189661Ag52 == null) {
            return;
        }
        c2189661Ag52.resetLoadMoreState();
    }

    @Override // X.AbstractC2189631Ag2
    public final boolean GV() {
        String str;
        MDPageKey mDPageKey;
        BehaviorSubject<List<MDMediaStruct>> behaviorSubject;
        Disposable disposableSubscribe;
        MDPageKey mDPageKey2 = this.d;
        if (mDPageKey2 != null) {
            str = C2191621AjF.LIZJ(mDPageKey2).LJ;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str) && !AccountProxyService.userService().isLogin()) {
            FV(new ACListenerS40S0100000_2(this, 1911));
            MDBaseFragment.EV(this, getString(R.string.__res_0x7f115770), getString(R.string.__res_0x7f115771), getString(R.string.__res_0x7f115716), false, 0, 56);
        } else {
            showLoadingView();
        }
        final CollectViewModel collectViewModelIV = IV();
        if (collectViewModelIV != null && (mDPageKey = collectViewModelIV.f) != null && (behaviorSubject = C2191621AjF.LIZJ(mDPageKey).LJI) != null && (disposableSubscribe = behaviorSubject.subscribe(new AConsumerS133S0100000_46((Function1) new Function1<List<? extends MDMediaStruct>, Unit>() { // from class: com.ss.android.ugc.aweme.dsp.collect.CollectViewModel$loadCollectData$1
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:115:0x0203  */
            /* JADX WARN: Removed duplicated region for block: B:121:0x0215  */
            /* JADX WARN: Removed duplicated region for block: B:142:0x0278  */
            /* JADX WARN: Removed duplicated region for block: B:147:0x028a  */
            /* JADX WARN: Removed duplicated region for block: B:159:0x02eb  */
            /* JADX WARN: Removed duplicated region for block: B:161:0x02f2  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.util.List<? extends com.ss.android.ugc.aweme.musicdsp.MDMediaStruct> r24) {
                /*
                    Method dump skipped, instructions count: 792
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.collect.CollectViewModel$loadCollectData$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 38), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(303), 38))) != null) {
            C2189431Afi.LIZ(disposableSubscribe, collectViewModelIV);
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC2192251AkG
    public final void dp() {
        Object second;
        Serializable serializable;
        Pair pair = new Pair(IV(), this.u.getValue());
        Object first = pair.getFirst();
        if (first != null && (second = pair.getSecond()) != null) {
            ShareCollectDialogManager shareCollectDialogManager = (ShareCollectDialogManager) second;
            CollectViewModel collectViewModel = (CollectViewModel) first;
            Bundle arguments = getArguments();
            if (arguments != null && arguments.getBoolean("need_privilege_guide")) {
                Context context = getContext();
                MDPageKey mDPageKey = this.d;
                Bundle arguments2 = getArguments();
                TabInfo tabInfo = null;
                if (arguments2 != null) {
                    serializable = arguments2.getSerializable("tab_info");
                } else {
                    serializable = null;
                }
                if (serializable instanceof TabInfo) {
                    tabInfo = (TabInfo) serializable;
                }
                shareCollectDialogManager.LIZ(context, mDPageKey, collectViewModel, tabInfo);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
        CollectViewModel collectViewModelIV = IV();
        if (collectViewModelIV != null) {
            collectViewModelIV.f9585m.observeForever(this.w);
            collectViewModelIV.n.observeForever(this.x);
            collectViewModelIV.o.observeForever(this.y);
            collectViewModelIV.p.observeForever(this.z);
            collectViewModelIV.q.observeForever(this.A);
            collectViewModelIV.r.observeForever(this.B);
            collectViewModelIV.s.observeForever(this.C);
            collectViewModelIV.f9586t.observeForever(this.D);
            collectViewModelIV.u.observeForever(this.E);
            collectViewModelIV.v.observeForever(this.F);
            collectViewModelIV.w.observeForever(this.G);
            collectViewModelIV.x.observeForever(this.H);
            collectViewModelIV.y.observeForever(this.I);
            collectViewModelIV.z.observeForever(this.f9587J);
        }
    }

    public MDCollectFragment() {
        super(0);
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(211));
        this.w = new AObjectS182S0100000_46(this, 47);
        this.x = new AObjectS182S0100000_46(this, 45);
        this.y = new AObjectS182S0100000_46(this, 44);
        this.z = new AObjectS182S0100000_46(this, 46);
        this.A = new AObjectS182S0100000_46(this, 50);
        this.B = new AObjectS182S0100000_46(this, 49);
        this.C = new AObjectS182S0100000_46(this, 54);
        this.D = new AObjectS182S0100000_46(this, 51);
        this.E = new AObjectS182S0100000_46(this, 48);
        this.F = new AObjectS182S0100000_46(this, 53);
        this.G = new AObjectS182S0100000_46(this, 42);
        this.H = new AObjectS182S0100000_46(this, 43);
        this.I = new AObjectS158S0100000_20(this, 20);
        this.f9587J = new AObjectS182S0100000_46(this, 52);
    }

    @Override // X.InterfaceC2161408Sb
    public final void b5() {
        CollectViewModel collectViewModelIV;
        MDPageKey mDPageKey;
        C2191221Aib c2191221AibLIZLLL;
        try {
            C2189751AgE c2189751AgELIZ = C2189741AgD.LIZ();
            if (c2189751AgELIZ.LIZIZ() == 1 && (collectViewModelIV = IV()) != null && (mDPageKey = collectViewModelIV.f) != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey)) != null) {
                c2191221AibLIZLLL.LIZ.pause(null);
                c2191221AibLIZLLL.LIZIZ.pause(null);
                c2191221AibLIZLLL.LIZLLL.pause(null);
            }
            TrackerAttributionWrapper.LIZLLL("my_music_luna_banner_click", "com.ss.android.ugc.aweme.dsp.collect.MDCollectFragment", "com.ss.android.ugc.aweme.dsp.collect.MDCollectFragment", "onClickBanner", "()V", "0");
            String strLIZJ = c2189751AgELIZ.LIZJ();
            Uri uri = Uri.parse(strLIZJ);
            if (!TextUtils.equals("http", uri.getScheme()) && !TextUtils.equals("https", uri.getScheme())) {
                SmartRouter.buildRoute(getContext(), strLIZJ).open();
                return;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "aweme://webview/");
            smartRouteBuildRoute.withParam("url", strLIZJ);
            smartRouteBuildRoute.withParam("hide_nav_bar", true);
            smartRouteBuildRoute.open();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.col.mdc", "oclban", "java/lang/Throwable", ProfileManager.VERSION);
            new C21712719rW("banner").LIZIZ("banner_click", null, th);
        }
    }

    @Override // X.AbstractC2189631Ag2, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C1288590jWo c1288590jWo = this.s;
        if (c1288590jWo != null) {
            c1288590jWo.LIZIZ();
        }
        CollectViewModel collectViewModelIV = IV();
        if (collectViewModelIV != null) {
            collectViewModelIV.f9585m.removeObserver(this.w);
            collectViewModelIV.n.removeObserver(this.x);
            collectViewModelIV.o.removeObserver(this.y);
            collectViewModelIV.p.removeObserver(this.z);
            collectViewModelIV.q.removeObserver(this.A);
            collectViewModelIV.r.removeObserver(this.B);
            collectViewModelIV.s.removeObserver(this.C);
            collectViewModelIV.f9586t.removeObserver(this.D);
            collectViewModelIV.u.removeObserver(this.E);
            collectViewModelIV.v.removeObserver(this.F);
            collectViewModelIV.w.removeObserver(this.G);
            collectViewModelIV.x.removeObserver(this.H);
            collectViewModelIV.y.removeObserver(this.I);
            collectViewModelIV.z.removeObserver(this.f9587J);
        }
        EventBusWrapper.unregister(this);
        C2188081AdX.LIZIZ(this);
        ((ShareCollectDialogManager) this.u.getValue()).a = null;
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void UF(SongListInfo songListInfo) {
        MusicLoggerUtil.LJJLIIIJILLIZJL(this.e, songListInfo);
    }

    @Override // X.AbstractC2189631Ag2, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        CollectViewModel collectViewModelIV = IV();
        if (collectViewModelIV != null) {
            collectViewModelIV.d = z;
            collectViewModelIV.dl1();
        }
    }

    @Override // X.InterfaceC2190111Ago
    public final void C81(String playlistId) {
        CollectViewModel collectViewModelIV;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        CollectViewModel collectViewModelIV2 = IV();
        if ((collectViewModelIV2 == null || collectViewModelIV2.l) && (collectViewModelIV = IV()) != null) {
            collectViewModelIV.fl1(playlistId, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void gs(PlayMode playMode) {
        AbstractC2194381Anh abstractC2194381AnhAl1;
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        CollectViewModel collectViewModelIV = IV();
        if (collectViewModelIV != null && (abstractC2194381AnhAl1 = collectViewModelIV.al1()) != null) {
            abstractC2194381AnhAl1.LJJI(playMode, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final PlaybackState Lu(C2194521Anv data) {
        AbstractC2194381Anh abstractC2194381AnhAl1;
        Intrinsics.checkNotNullParameter(data, "data");
        CollectViewModel collectViewModelIV = IV();
        C2194581Ao1 current = null;
        if (collectViewModelIV != null) {
            abstractC2194381AnhAl1 = collectViewModelIV.al1();
            if (abstractC2194381AnhAl1 != null) {
                current = abstractC2194381AnhAl1.getCurrent();
            }
        } else {
            abstractC2194381AnhAl1 = null;
        }
        if (Intrinsics.areEqual(current, data)) {
            PlaybackState playbackStateLIZ = abstractC2194381AnhAl1.LIZ();
            if (playbackStateLIZ != null && playbackStateLIZ.isPlayingState()) {
                return PlaybackState.PLAYBACK_STATE_PLAYING;
            }
            PlaybackState playbackStateLIZ2 = abstractC2194381AnhAl1.LIZ();
            PlaybackState playbackState = PlaybackState.PLAYBACK_STATE_STOPPED;
            if (playbackStateLIZ2 == playbackState) {
                return playbackState;
            }
            return PlaybackState.PLAYBACK_STATE_PAUSED;
        }
        return PlaybackState.PLAYBACK_STATE_STOPPED;
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void gq(ICollectClickListener.ToMoreEnterMethod enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intent intent = new Intent(getActivity(), (Class<?>) UserPlaylistActivity.class);
        intent.putExtra("EXTRA_KEY_PAGE_CONTEXT", this.e);
        startActivity(intent);
        PageContext pageContext = this.e;
        String strName = enterMethod.name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        MusicLoggerUtil.LJJLJ(pageContext, lowerCase);
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        if (!z) {
            C2189661Ag5 c2189661Ag5 = this.q;
            if (c2189661Ag5 != null && ((ArrayList) c2189661Ag5.w.LJII()).size() == 0) {
                C2189661Ag5 c2189661Ag52 = this.q;
                if (c2189661Ag52 != null) {
                    c2189661Ag52.setShowFooter(false);
                    c2189661Ag52.resetLoadMoreState();
                    return;
                }
                return;
            }
            C2189661Ag5 c2189661Ag53 = this.q;
            if (c2189661Ag53 == null) {
                return;
            }
            c2189661Ag53.LLLLLJIL(R.string.__res_0x7f11226e);
            c2189661Ag53.setShowFooter(true);
            c2189661Ag53.LLLLLLLLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void tM(boolean z) {
        DspPlaylist dspPlaylist;
        if (z) {
            C2189661Ag5 c2189661Ag5 = this.q;
            if (c2189661Ag5 != null) {
                c2189661Ag5.resetLoadMoreState();
                return;
            }
            return;
        }
        CollectViewModel collectViewModelIV = IV();
        if (collectViewModelIV != null && (dspPlaylist = collectViewModelIV.e) != null && dspPlaylist.getHasMore()) {
            C2189661Ag5 c2189661Ag52 = this.q;
            if (c2189661Ag52 != null) {
                c2189661Ag52.showLoadMoreLoading();
            }
            CollectViewModel collectViewModelIV2 = IV();
            if (collectViewModelIV2 == null) {
                return;
            }
            collectViewModelIV2.loadMore();
            return;
        }
        showEmpty();
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void ui(final C2194521Anv data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(getContext(), "dsp", "load_collect", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Ae6
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    CollectViewModel collectViewModelIV = this.a.IV();
                    if (collectViewModelIV != null) {
                        collectViewModelIV.Yk1(data, this.a.e);
                    }
                }
            });
            return;
        }
        CollectViewModel collectViewModelIV = IV();
        if (collectViewModelIV == null) {
            return;
        }
        collectViewModelIV.Yk1(data, this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void Yj(C2194521Anv data) {
        DspPlaylist dspPlaylist;
        List<Object> listEmptyList;
        Intrinsics.checkNotNullParameter(data, "data");
        CollectViewModel collectViewModelIV = IV();
        if (collectViewModelIV != null && (dspPlaylist = collectViewModelIV.e) != 0) {
            dspPlaylist.LJ();
            C2189661Ag5 c2189661Ag5 = this.q;
            if (c2189661Ag5 != null) {
                listEmptyList = c2189661Ag5.w.LJII();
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
            C1363370lTQ c1363370lTQHV = HV();
            if (c1363370lTQHV instanceof C2190161Agt) {
                ((C2190161Agt) c1363370lTQHV).i.setValue(dspPlaylist);
            } else {
                if (!(c1363370lTQHV instanceof C2189551Afu)) {
                    return;
                }
                ((C2189551Afu) c1363370lTQHV).g.setValue(dspPlaylist);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0023 A[PHI: r4
      0x0023: PHI (r4v5 java.lang.String) = (r4v0 java.lang.String), (r4v6 java.lang.String) binds: [B:15:0x0021, B:13:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061 A[PHI: r4
      0x0061: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String), (r4v5 java.lang.String) binds: [B:15:0x0021, B:17:0x0025, B:19:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0064 A[PHI: r4 r5
      0x0064: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String), (r4v4 java.lang.String) binds: [B:38:0x0061, B:22:0x0038, B:24:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x0064: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String), (r5v3 java.lang.String) binds: [B:38:0x0061, B:22:0x0038, B:24:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC2161408Sb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vl(X.C2189731AgC r11) {
        /*
            r10 = this;
            boolean r0 = r10.w8()
            java.lang.String r3 = "my_music"
            java.lang.String r1 = "ta_music"
            if (r0 == 0) goto L67
            r2 = r3
        Lb:
            boolean r0 = r10.w8()
            if (r0 != 0) goto L12
            r3 = r1
        L12:
            java.lang.String r5 = ""
            if (r11 == 0) goto L20
            com.ss.android.ugc.aweme.music.model.CollectDiversionReportData r0 = r11.LIZLLL
            if (r0 == 0) goto L20
            java.lang.String r4 = r0.getToUid()
            if (r4 != 0) goto L23
        L20:
            r4 = r5
            if (r11 == 0) goto L61
        L23:
            com.ss.android.ugc.aweme.music.model.CollectDiversionReportData r0 = r11.LIZLLL
            if (r0 == 0) goto L61
            int r0 = r0.getRelationTag()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L61
            r5 = r0
        L36:
            com.ss.android.ugc.aweme.music.model.CollectDiversionReportData r0 = r11.LIZLLL
            if (r0 == 0) goto L64
            boolean r1 = r0.isMusician()
            r0 = 1
            if (r1 != r0) goto L64
            java.lang.String r6 = "1"
        L43:
            r9 = 0
            if (r11 == 0) goto L5f
            long r0 = r11.LIZ
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
        L4c:
            boolean r0 = r10.w8()
            if (r0 == 0) goto L5c
            java.lang.String r8 = "900"
        L54:
            if (r11 == 0) goto L58
            com.ss.android.ugc.aweme.music.model.CollectDiversion r9 = r11.LIZIZ
        L58:
            X.C2194691AoC.LIZJ(r2, r3, r4, r5, r6, r7, r8, r9)
            return
        L5c:
            java.lang.String r8 = "1000"
            goto L54
        L5f:
            r7 = r9
            goto L4c
        L61:
            if (r11 == 0) goto L64
            goto L36
        L64:
            java.lang.String r6 = "0"
            goto L43
        L67:
            r2 = r1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.collect.MDCollectFragment.vl(X.1AgC):void");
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
            builder.setPositiveButton(i3, new ACListenerS264S0200000_46(this, data, 1));
            builder.setNegativeButton(i2, new DialogInterface.OnClickListener() { // from class: X.1AgL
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

    /* JADX WARN: Removed duplicated region for block: B:37:0x0083  */
    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Kd(com.ss.android.ugc.aweme.apibean.SongListInfo r14) {
        /*
            r13 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            kotlin.Pair r2 = new kotlin.Pair
            android.content.Context r1 = r13.getContext()
            java.lang.String r0 = r14.getId()
            r2.<init>(r1, r0)
            java.lang.Object r3 = r2.getFirst()
            if (r3 == 0) goto L7b
            java.lang.Object r4 = r2.getSecond()
            if (r4 == 0) goto L7b
            java.lang.String r4 = (java.lang.String) r4
            android.content.Context r3 = (android.content.Context) r3
            com.ss.android.ugc.aweme.dsp.collect.CollectViewModel r0 = r13.IV()
            if (r0 == 0) goto L83
            boolean r0 = r0.l
            r2 = 1
            if (r0 != r2) goto L83
        L2d:
            int r5 = r14.getCategory()
            com.ss.android.ugc.aweme.player.player.PageContext r1 = r13.e
            if (r1 == 0) goto L81
            X.1AjC r0 = com.ss.android.ugc.aweme.player.player.PageContext.CREATOR
            r0.getClass()
            com.ss.android.ugc.aweme.player.player.PageContext r6 = X.C2191591AjC.LIZ(r1)
            com.ss.android.ugc.aweme.external.MobParam r1 = r6.c
            if (r1 == 0) goto L49
            java.lang.String r0 = com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJIIJ(r14, r2)
            r1.setQueueName(r0)
        L49:
            com.ss.android.ugc.aweme.external.MobParam r1 = r6.c
            java.lang.String r2 = ""
            if (r1 == 0) goto L5b
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r13.e
            if (r0 == 0) goto L57
            java.lang.String r0 = r0.a
            if (r0 != 0) goto L58
        L57:
            r0 = r2
        L58:
            r1.setEnterFrom(r0)
        L5b:
            com.ss.android.ugc.aweme.external.MobParam r1 = r6.c
            if (r1 == 0) goto L71
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r13.e
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.external.MobParam r0 = r0.c
            if (r0 == 0) goto L6e
            java.lang.String r0 = r0.getPreviousPage()
            if (r0 == 0) goto L6e
            r2 = r0
        L6e:
            r1.setPreviousPage(r2)
        L71:
            r7 = 0
            r9 = 0
            r12 = 2032(0x7f0, float:2.847E-42)
            r8 = r7
            r10 = r9
            r11 = r7
            X.C2187561Ach.LIZ(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        L7b:
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r13.e
            com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJIILIIL(r0, r14)
            return
        L81:
            r6 = 0
            goto L71
        L83:
            r2 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.collect.MDCollectFragment.Kd(com.ss.android.ugc.aweme.apibean.SongListInfo):void");
    }

    @Override // X.AbstractC2189631Ag2, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void initView(View view) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.r = new MusicLoadingDialog(fragmentActivityRequireActivity, R.style.__res_0x7f1204c3, R.string.__res_0x7f1160a1);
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
        C2189661Ag5 c2189661Ag5 = new C2189661Ag5(this, this);
        c2189661Ag5.o = this;
        c2189661Ag5.showLoadMoreLoading();
        this.q = c2189661Ag5;
        final RecyclerView recyclerView2 = this.p;
        C1315180kDh.LIZIZ(recyclerView2, this, 3, true);
        this.p = recyclerView2;
        final Context context = recyclerView2.getContext();
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.dsp.collect.MDCollectFragment$initView$2$layoutManager$1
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
        recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.1Adu
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, int i, RecyclerView parent) {
                CollectViewModel collectViewModelIV;
                DspPlaylist dspPlaylist;
                List<C2194581Ao1> listLIZIZ;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (parent.getLayoutManager() != null) {
                    MDCollectFragment mDCollectFragment = this.a;
                    RecyclerView recyclerView3 = recyclerView2;
                    if (i == r0.getItemCount() - 1 && (collectViewModelIV = mDCollectFragment.IV()) != null && (dspPlaylist = collectViewModelIV.e) != null && (listLIZIZ = dspPlaylist.LIZIZ()) != null && listLIZIZ.size() > 10) {
                        outRect.bottom = (int) UIUtils.dip2Px(recyclerView3.getContext(), 70.0f);
                    }
                }
            }
        });
        recyclerView2.addOnScrollListener(new ASListenerS32S0100000_46(this, 7));
        recyclerView2.setAdapter(this.q);
        new C301250Bke().LIZ(this.p, new InterfaceC301270Bkg() { // from class: X.1Ag1
            public C2194521Anv LIZ;

            @Override // X.InterfaceC301270Bkg
            public final void LIZIZ() {
                String strLIZLLL;
                String strLIZIZ;
                PageContext pageContext = this.LIZIZ.e;
                C2194521Anv c2194521Anv = this.LIZ;
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_from", MusicLoggerUtil.LJJLJLI(pageContext));
                String str = null;
                if (c2194521Anv != null) {
                    strLIZLLL = C2193201Aln.LIZLLL(c2194521Anv);
                } else {
                    strLIZLLL = null;
                }
                eventMapBuilder.appendParam("queue_name", strLIZLLL);
                if (c2194521Anv != null) {
                    if (c2194521Anv instanceof MDLunaDataSource) {
                        ((MDLunaDataSource) c2194521Anv).getLunaOriginData();
                        String strLIZJ = C2193201Aln.LIZJ(c2194521Anv);
                        if (strLIZJ == null) {
                            EnsureManager.ensureNotReachHere("Src is luna, but luna src is null");
                        } else {
                            str = strLIZJ;
                        }
                    } else {
                        MDMediaStruct mDMediaStruct = c2194521Anv.LIZ;
                        if (mDMediaStruct != null && (strLIZIZ = C2193201Aln.LIZIZ(mDMediaStruct)) != null) {
                            str = strLIZIZ;
                        } else if (c2194521Anv.getReallyPlayable()) {
                            EnsureManager.ensureNotReachHere("Src is Dsp, but Dsp original src is null");
                        }
                    }
                }
                eventMapBuilder.appendParam("music_id", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("collection_recommend_music_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logCollectRecommendMusicShow", "(Lcom/ss/android/ugc/aweme/player/player/PageContext;Lcom/ss/android/ugc/aweme/dsp/playerservice/datasource/MDDataSource;)V", "0");
            }

            @Override // X.InterfaceC301270Bkg
            public final String LIZ(int i) {
                int itemCount;
                Object obj;
                ArrayList<Object> arrayList;
                C2189661Ag5 c2189661Ag52 = this.LIZIZ.q;
                if (c2189661Ag52 != null) {
                    itemCount = c2189661Ag52.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (i < itemCount - 1) {
                    C2189661Ag5 c2189661Ag53 = this.LIZIZ.q;
                    if (c2189661Ag53 != null && (arrayList = c2189661Ag53.w.LIZLLL) != null) {
                        obj = arrayList.get(i);
                    } else {
                        obj = null;
                    }
                    if (obj instanceof C2194521Anv) {
                        C2194521Anv c2194521Anv = (C2194521Anv) obj;
                        if (c2194521Anv.LJ == 2) {
                            this.LIZ = c2194521Anv;
                        }
                    }
                }
                C2194521Anv c2194521Anv2 = this.LIZ;
                if (c2194521Anv2 == null) {
                    return null;
                }
                return c2194521Anv2.getId();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Bundle bundle2;
        Integer numValueOf;
        Serializable serializable;
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        Bundle arguments = getArguments();
        TabInfo tabInfo = null;
        if (arguments != null) {
            bundle2 = arguments.getBundle("KEY_ENTER_SCENE_EXTRA_INFO");
        } else {
            bundle2 = null;
        }
        this.v = bundle2;
        CollectViewModel collectViewModelIV = IV();
        if (collectViewModelIV != null) {
            C2188411Ae4 c2188411Ae4 = DspScene.Companion;
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                numValueOf = Integer.valueOf(arguments2.getInt("EXTRA_KEY_SCENE"));
            } else {
                numValueOf = null;
            }
            c2188411Ae4.getClass();
            DspScene scene = C2188411Ae4.LIZ(numValueOf);
            MDPageKey mDPageKey = this.d;
            Bundle arguments3 = getArguments();
            if (arguments3 != null) {
                serializable = arguments3.getSerializable("tab_info");
            } else {
                serializable = null;
            }
            if (serializable instanceof TabInfo) {
                tabInfo = (TabInfo) serializable;
            }
            boolean userVisibleHint = getUserVisibleHint();
            Intrinsics.checkNotNullParameter(scene, "scene");
            collectViewModelIV.g = scene;
            collectViewModelIV.f = mDPageKey;
            collectViewModelIV.c = tabInfo;
            collectViewModelIV.d = userVisibleHint;
            if (mDPageKey != null) {
                collectViewModelIV.l = TextUtils.equals(collectViewModelIV.Zk1(), AccountProxyService.userService().getCurSecUserId());
            }
            AbstractC2194381Anh abstractC2194381AnhAl1 = collectViewModelIV.al1();
            if (abstractC2194381AnhAl1 != null) {
                abstractC2194381AnhAl1.LJIJ(collectViewModelIV);
            }
            AbstractC2194381Anh abstractC2194381AnhAl12 = collectViewModelIV.al1();
            if (abstractC2194381AnhAl12 != null) {
                abstractC2194381AnhAl12.addMusicQueueListener(collectViewModelIV);
            }
            EventBusWrapper.register(collectViewModelIV);
        }
        C2188081AdX.LIZ(this);
    }

    @Override // X.InterfaceC2161408Sb
    public final void rp(C2189731AgC c2189731AgC) {
        String str;
        String toUid;
        String str2;
        GuideUseLunaScene guideUseLunaSceneLIZ;
        String str3;
        String string;
        if (c2189731AgC != null) {
            boolean zLIZ = MusicDiversionService.LJ().LIZ(c2189731AgC.LIZIZ);
            IMusicDiversionBannerExportService iMusicDiversionBannerExportService = (IMusicDiversionBannerExportService) C2199881AwZ.LIZ(Reflection.getOrCreateKotlinClass(IMusicDiversionBannerExportService.class));
            if (iMusicDiversionBannerExportService != null) {
                Context context = getContext();
                String str4 = "my_music";
                if (w8()) {
                    str = "my_music";
                } else {
                    str = "ta_music";
                }
                if (!w8()) {
                    str4 = "ta_music";
                }
                CollectDiversionReportData collectDiversionReportData = c2189731AgC.LIZLLL;
                String str5 = "";
                if (collectDiversionReportData == null || (toUid = collectDiversionReportData.getToUid()) == null) {
                    toUid = "";
                }
                Long lValueOf = Long.valueOf(c2189731AgC.LIZ);
                CollectDiversionReportData collectDiversionReportData2 = c2189731AgC.LIZLLL;
                if (collectDiversionReportData2 != null && (string = Integer.valueOf(collectDiversionReportData2.getRelationTag()).toString()) != null) {
                    str5 = string;
                }
                CollectDiversionReportData collectDiversionReportData3 = c2189731AgC.LIZLLL;
                if (collectDiversionReportData3 != null && collectDiversionReportData3.isMusician()) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                CollectDiversion collectDiversion = c2189731AgC.LIZIZ;
                GuideUseLunaDialogScene.Companion.getClass();
                GuideUseLunaDialogScene guideUseLunaDialogScene = GuideUseLunaDialogScene.DSP_MY_LUNA;
                if (w8()) {
                    guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.DSP_MY_LUNA);
                } else {
                    guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.DSP_TA_LUNA);
                }
                if (w8()) {
                    str3 = "900";
                } else {
                    str3 = "1000";
                }
                iMusicDiversionBannerExportService.LIZ(context, str, str4, toUid, lValueOf, str5, str2, zLIZ, collectDiversion, guideUseLunaDialogScene, guideUseLunaSceneLIZ, str3, new View.OnClickListener() { // from class: X.04gE
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1201504gE.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1201504gE viewOnClickListenerC1201504gE, View view) {
                        String simpleName;
                        viewOnClickListenerC1201504gE.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1201504gE.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.col.MDCollectFragment$onClickDiversion$1$1", "com_ss_android_ugc_aweme_dsp_collect_MDCollectFragment$onClickDiversion$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }, new View.OnClickListener() { // from class: X.04gF
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1201604gF.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1201604gF viewOnClickListenerC1201604gF, View view) {
                        String simpleName;
                        viewOnClickListenerC1201604gF.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1201604gF.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.col.MDCollectFragment$onClickDiversion$1$2", "com_ss_android_ugc_aweme_dsp_collect_MDCollectFragment$onClickDiversion$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }, new View.OnClickListener() { // from class: X.04gG
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1201704gG.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1201704gG viewOnClickListenerC1201704gG, View view) {
                        String simpleName;
                        viewOnClickListenerC1201704gG.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1201704gG.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.col.MDCollectFragment$onClickDiversion$1$3", "com_ss_android_ugc_aweme_dsp_collect_MDCollectFragment$onClickDiversion$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }, AFLambdaS397S0000000_39.get$arr$(202));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v105, types: [T, java.lang.Object] */
    @Subscribe
    public final void onCollectReceive(CollectStatusChanged event) {
        boolean z;
        int i;
        C2194521Anv c2194521AnvLIZ;
        boolean z2;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        boolean z3;
        boolean z4;
        long j;
        C2194521Anv c2194521AnvLIZ2;
        CollectViewModel collectViewModelIV;
        ArrayList<Object> arrayListArrayListOf;
        Intrinsics.checkNotNullParameter(event, "event");
        CollectViewModel collectViewModelIV2 = IV();
        if (collectViewModelIV2 != null && collectViewModelIV2.l) {
            z = true;
        } else {
            z = false;
        }
        Integer numValueOf = null;
        if (z) {
            C2189661Ag5 c2189661Ag5 = this.q;
            if (c2189661Ag5 != null) {
                try {
                    if ((event instanceof CollectStatusChanged) && (c2194521AnvLIZ = event.LIZ()) != null) {
                        CollectStatus collectStatusLIZIZ = event.LIZIZ();
                        CollectStatus collectStatus = CollectStatus.COLLECTED;
                        if (collectStatusLIZIZ == collectStatus) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c2189661Ag5.LLLLLZL(z2);
                        RecyclerView recyclerView = c2189661Ag5.v;
                        if (recyclerView != null) {
                            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(c2189661Ag5.w.LJIIIZ());
                        } else {
                            viewHolderFindViewHolderForAdapterPosition = null;
                        }
                        if (event.LIZIZ() == collectStatus) {
                            if (c2189661Ag5.w.LJI(c2194521AnvLIZ) != -1) {
                                C2189681Ag7 c2189681Ag7 = c2189661Ag5.w;
                                c2189681Ag7.getClass();
                                int iLJI = c2189681Ag7.LJI(c2194521AnvLIZ);
                                c2189681Ag7.LIZLLL.remove(c2194521AnvLIZ);
                                c2189661Ag5.notifyItemRemoved(iLJI);
                            }
                            Pair pairLJIILIIL = c2189661Ag5.w.LJIILIIL(c2194521AnvLIZ);
                            c2189661Ag5.notifyItemRangeInserted(((Number) pairLJIILIIL.getFirst()).intValue(), ((Number) pairLJIILIIL.getSecond()).intValue());
                            if (((ArrayList) c2189661Ag5.w.LJIIJ()).size() >= 11 && c2189661Ag5.w.LJIIJJI() != -1) {
                                Pair<Integer, Integer> pairLJIILL = c2189661Ag5.w.LJIILL();
                                c2189661Ag5.notifyItemRangeRemoved(pairLJIILL.getFirst().intValue(), pairLJIILL.getSecond().intValue());
                            }
                            C2189681Ag7 c2189681Ag72 = c2189661Ag5.w;
                            c2189681Ag72.getClass();
                            if (!c2189681Ag72.LJ.isEmpty() && c2194521AnvLIZ.LJ == 2) {
                                c2189681Ag72.LJ.remove(c2194521AnvLIZ);
                            }
                        } else if (event.LIZIZ() == CollectStatus.UNCOLLECTED) {
                            Pair pairLJIILJJIL = c2189661Ag5.w.LJIILJJIL(c2194521AnvLIZ);
                            c2189661Ag5.notifyItemRangeRemoved(((Number) pairLJIILJJIL.getFirst()).intValue(), ((Number) pairLJIILJJIL.getSecond()).intValue());
                            if (c2189661Ag5.w.LJIIJJI() == -1 && ((ArrayList) c2189661Ag5.w.LJIIJ()).size() < 11) {
                                C2189681Ag7 c2189681Ag73 = c2189661Ag5.w;
                                Pair pair = TuplesKt.to(Integer.valueOf(c2189681Ag73.LIZLLL.size()), Integer.valueOf(c2189681Ag73.LJ.size()));
                                c2189681Ag73.LIZLLL.addAll(c2189681Ag73.LJ);
                                c2189661Ag5.notifyItemRangeInserted(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
                            }
                        }
                        C2189681Ag7 c2189681Ag74 = c2189661Ag5.w;
                        if (event.LIZIZ() == collectStatus) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        int iLJIIIZ = c2189681Ag74.LJIIIZ();
                        if (iLJIIIZ != -1) {
                            Object obj = c2189681Ag74.LIZLLL.get(iLJIIIZ);
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.collect.CollectTitleType");
                            C1363620lTp c1363620lTp = (C1363620lTp) obj;
                            if (z3) {
                                j = c1363620lTp.LIZ + 1;
                            } else {
                                j = c1363620lTp.LIZ - 1;
                            }
                            c1363620lTp.LIZ = j;
                        }
                        if (viewHolderFindViewHolderForAdapterPosition instanceof C1363600lTn) {
                            C1363600lTn c1363600lTn = (C1363600lTn) viewHolderFindViewHolderForAdapterPosition;
                            if (event.LIZIZ() == collectStatus) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            c1363600lTn.h2(z4);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.col.col15", "noitcol1stacha1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            if (event.LIZIZ() == CollectStatus.COLLECTED && event.LIZ() != null && (c2194521AnvLIZ2 = event.LIZ()) != null && c2194521AnvLIZ2.LJ == 2 && (collectViewModelIV = IV()) != null) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ArrayList<C2194521Anv> arrayList = collectViewModelIV.j;
                if (arrayList != null && !arrayList.isEmpty()) {
                    objectRef.element = collectViewModelIV.j.remove(0);
                }
                ArrayList<C2194521Anv> arrayList2 = collectViewModelIV.j;
                if (arrayList2 == null || arrayList2.isEmpty() || collectViewModelIV.j.size() <= 3) {
                    Disposable disposableSubscribe = DspRepository.LJIIIIZZ(0, 0, collectViewModelIV.Zk1(), true, 10, 3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(objectRef, (Ref.ObjectRef<C2194521Anv>) collectViewModelIV, (CollectViewModel) 42), 38), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(302), 38));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    C2189431Afi.LIZ(disposableSubscribe, collectViewModelIV);
                }
                T t2 = objectRef.element;
                if (t2 == 0) {
                    arrayListArrayListOf = new ArrayList<>();
                } else {
                    arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(t2);
                    if (arrayListArrayListOf != null) {
                    }
                }
                C2189661Ag5 c2189661Ag52 = this.q;
                if (c2189661Ag52 != null) {
                    c2189661Ag52.LLLLLZ(arrayListArrayListOf);
                }
            }
        } else {
            C2189661Ag5 c2189661Ag53 = this.q;
            if (c2189661Ag53 != null) {
                c2189661Ag53.LLLLLZIL(event.LIZ());
            }
        }
        Object obj2 = event.LIZ;
        CollectViewModel collectViewModelIV3 = IV();
        if (collectViewModelIV3 != null) {
            numValueOf = Integer.valueOf(collectViewModelIV3.hashCode());
        }
        if (Intrinsics.areEqual(obj2, numValueOf)) {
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

    @Override // X.InterfaceC2190111Ago
    public final void Hv0(SongListInfo songListInfo, PlaylistChangeActionEnum playlistChangeActionEnum) {
        C2188531AeG.LIZ(songListInfo, playlistChangeActionEnum);
    }

    @Override // X.InterfaceC2190111Ago
    public final void iV0(String playlistId, SongListInfo playlistHeadBean) {
        CollectViewModel collectViewModelIV;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(playlistHeadBean, "playlistHeadBean");
        CollectViewModel collectViewModelIV2 = IV();
        if ((collectViewModelIV2 == null || collectViewModelIV2.l) && (collectViewModelIV = IV()) != null) {
            collectViewModelIV.el1(playlistHeadBean);
        }
    }

    @Override // X.InterfaceC2190111Ago
    public final void ka0(String playlistId, SongListInfo songListInfo, PlaylistChangeActionEnum changeActionEnum) {
        ArrayList<SongListInfo> arrayList;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        Intrinsics.checkNotNullParameter(changeActionEnum, "changeActionEnum");
        CollectViewModel collectViewModelIV = IV();
        int i = 0;
        if (collectViewModelIV != null && !collectViewModelIV.l) {
            return;
        }
        if (changeActionEnum == PlaylistChangeActionEnum.COLLECT_STATUS_CHANGE) {
            if (songListInfo.isCollected()) {
                CollectViewModel collectViewModelIV2 = IV();
                if (collectViewModelIV2 != null) {
                    collectViewModelIV2.fl1(playlistId, false);
                }
                CollectViewModel collectViewModelIV3 = IV();
                if (collectViewModelIV3 != null) {
                    collectViewModelIV3.el1(songListInfo);
                    return;
                }
                return;
            }
            CollectViewModel collectViewModelIV4 = IV();
            if (collectViewModelIV4 == null) {
                return;
            }
            collectViewModelIV4.fl1(playlistId, true);
            return;
        }
        CollectViewModel collectViewModelIV5 = IV();
        if (collectViewModelIV5 == null || (arrayList = collectViewModelIV5.i) == null) {
            return;
        }
        Iterator<SongListInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getId(), songListInfo.getId())) {
                if (i == -1) {
                    return;
                }
                arrayList.set(i, songListInfo);
                collectViewModelIV5.v.setValue(new C2189641Ag3(collectViewModelIV5.bl1(), collectViewModelIV5.k));
                return;
            }
            i++;
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener
    public final void Bn(String str, String str2, String str3, String str4) {
        String strLJJLJLI = str;
        C2190031Agg c2190031Agg = MusicPlaylistCreateBottomDialog.Companion;
        InterfaceC2190141Agr interfaceC2190141Agr = new InterfaceC2190141Agr() { // from class: X.1Adr
            /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
            @Override // X.InterfaceC2190141Agr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.apibean.SongListInfo r17, com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse r18) {
                /*
                    r16 = this;
                    java.lang.String r0 = "songListInfo"
                    r5 = r17
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "musicPlaylistCreateResponse"
                    r4 = r18
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                    android.content.Context r1 = r0.getApplicationContext()
                    r0 = 2131845219(0x7f116063, float:1.9323853E38)
                    com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
                    r0.show()
                    r1 = r16
                    com.ss.android.ugc.aweme.dsp.collect.MDCollectFragment r0 = r1.LIZ
                    android.content.Context r6 = r0.getContext()
                    if (r6 == 0) goto L73
                    com.ss.android.ugc.aweme.dsp.collect.MDCollectFragment r3 = r1.LIZ
                    com.ss.android.ugc.aweme.dsp.collect.CollectViewModel r0 = r3.IV()
                    if (r0 == 0) goto L76
                    boolean r0 = r0.l
                    r2 = 1
                    if (r0 != r2) goto L76
                L35:
                    java.lang.String r7 = r5.getId()
                    int r8 = r5.getCategory()
                    com.ss.android.ugc.aweme.player.player.PageContext r1 = r3.e
                    if (r1 == 0) goto L74
                    X.1AjC r0 = com.ss.android.ugc.aweme.player.player.PageContext.CREATOR
                    r0.getClass()
                    com.ss.android.ugc.aweme.player.player.PageContext r9 = X.C2191591AjC.LIZ(r1)
                    com.ss.android.ugc.aweme.external.MobParam r1 = r9.c
                    if (r1 == 0) goto L55
                    java.lang.String r0 = com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJIIJ(r5, r2)
                    r1.setQueueName(r0)
                L55:
                    com.ss.android.ugc.aweme.external.MobParam r1 = r9.c
                    if (r1 == 0) goto L66
                    com.ss.android.ugc.aweme.player.player.PageContext r0 = r3.e
                    if (r0 == 0) goto L61
                    java.lang.String r0 = r0.a
                    if (r0 != 0) goto L63
                L61:
                    java.lang.String r0 = ""
                L63:
                    r1.setEnterFrom(r0)
                L66:
                    com.ss.android.ugc.aweme.apibean.SongListInfo r10 = r4.getSongListInfo()
                    r11 = 0
                    r12 = 0
                    r15 = 2016(0x7e0, float:2.825E-42)
                    r13 = r12
                    r14 = r11
                    X.C2187561Ach.LIZ(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
                L73:
                    return
                L74:
                    r9 = 0
                    goto L66
                L76:
                    r2 = 0
                    goto L35
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2188281Adr.LIZ(com.ss.android.ugc.aweme.apibean.SongListInfo, com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse):void");
            }
        };
        if (strLJJLJLI == null) {
            strLJJLJLI = MusicLoggerUtil.LJJLJLI(this.e);
        }
        MusicPlaylistCreateBottomDialog musicPlaylistCreateBottomDialogLIZ = C2190031Agg.LIZ(c2190031Agg, interfaceC2190141Agr, null, strLJJLJLI, str2, this.e, str3, str4, null, null, null, false, 1922);
        FragmentManager fragmentManager = getFragmentManager();
        Intrinsics.checkNotNull(fragmentManager);
        musicPlaylistCreateBottomDialogLIZ.show(fragmentManager, getTag());
    }
}
