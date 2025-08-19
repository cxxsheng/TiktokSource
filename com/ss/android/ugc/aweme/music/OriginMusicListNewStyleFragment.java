package com.ss.android.ugc.aweme.music;

import X.AbstractC19287710Rc;
import X.C029F;
import X.C029G;
import X.C029H;
import X.C08KD;
import X.C0XH9;
import X.C0YS8;
import X.C0YS9;
import X.C10P5;
import X.C10RI;
import X.C10UV;
import X.C1316470kFm;
import X.C1335550kkY;
import X.C1337660knx;
import X.C1338700kpd;
import X.C1349350l6o;
import X.C1349360l6p;
import X.C1349910l7i;
import X.C1349920l7j;
import X.C1349950l7m;
import X.C19288310Ri;
import X.C19348710g6;
import X.C1B0H;
import X.C1DQL;
import X.C1DQU;
import X.C1DQX;
import X.C21615919bu;
import X.C2181321AIl;
import X.C2189241AfP;
import X.C2194581Ao1;
import X.C2195311ApC;
import X.C2198091Atg;
import X.C2199191AvS;
import X.C2199391Avm;
import X.C2199401Avn;
import X.C2199561Aw3;
import X.C2199591Aw6;
import X.C2249061Cth;
import X.C2259771DQe;
import X.C2263631Dc6;
import X.C928760aAR;
import X.C960430azW;
import X.InterfaceC1341470ku6;
import X.InterfaceC1349930l7k;
import X.InterfaceC1349940l7l;
import X.InterfaceC1350070l7y;
import X.InterfaceC1512505pI;
import X.InterfaceC20284914Iq;
import X.InterfaceC2188361Adz;
import X.InterfaceC2195491ApU;
import X.InterfaceC2195991AqI;
import X.InterfaceC2199501Avx;
import X.InterfaceC2199651AwC;
import X.InterfaceC2199691AwG;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS65S0100000_28;
import Y.ACListenerS82S0100000_46;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.experiment.MusicRankExperiment;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment;
import com.ss.android.ugc.aweme.music.adapter.OriginMusicAdapter;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicChartRankInfo;
import com.ss.android.ugc.aweme.music.model.MusicPerformanceStruct;
import com.ss.android.ugc.aweme.music.model.OriginalMusicNewStyleModel;
import com.ss.android.ugc.aweme.music.model.PerformanceInfoList;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.new_model.MusicPassThroughResult;
import com.ss.android.ugc.aweme.music.service.MusicAbilityServiceImpl;
import com.ss.android.ugc.aweme.musicdsp.FoldMusicInfo;
import com.ss.android.ugc.aweme.musicdsp.MDAweme;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.musiclist.IMusicBottomPanelViewController;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerControllerProvider;
import com.ss.android.ugc.aweme.musiclist.PlaybackStatus;
import com.ss.android.ugc.aweme.musiclist.bottompanel.MusicBottomPanelViewController;
import com.ss.android.ugc.aweme.musiclist.player.MusicServicePlayerControllerProvider;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.cardentry.ProfileCardEntryServiceManger;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.ss.android.ugc.aweme.profile.model.GeneralPermission;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class OriginMusicListNewStyleFragment extends AbstractC19287710Rc implements C1DQU, C0XH9<MDMediaStruct>, InterfaceC1350070l7y, InterfaceC2195491ApU, InterfaceC1512505pI, InterfaceC2188361Adz, InterfaceC2195991AqI {
    public static final /* synthetic */ int V = 0;
    public FpsRecyclerView A;
    public DmtStatusView B;
    public ViewStub C;
    public View D;
    public OriginMusicAdapter E;
    public IMusicBottomPanelViewController F;
    public C10UV G;
    public CollectActionPresenter H;
    public BaseListPresenter<OriginalMusicNewStyleModel> I;

    /* renamed from: J, reason: collision with root package name */
    public C1349920l7j f11370J;
    public InterfaceC2199501Avx K;
    public IMusicListPlayerController L;
    public int P;
    public WeakReference<DuxPopover> Q;
    public User R;
    public JSONObject l;
    public boolean q;
    public boolean r;
    public boolean v;
    public boolean w;
    public volatile boolean x;
    public volatile boolean y;
    public FrameLayout z;

    /* renamed from: m, reason: collision with root package name */
    public String f11372m = "";
    public String n = "";
    public String o = "";
    public boolean p = true;
    public final boolean s = true;

    /* renamed from: t, reason: collision with root package name */
    public String f11373t = "";
    public int u = -1;
    public final Lazy M = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS344S0000000_46.get$arr$(492));
    public final Lazy N = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(493));

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f11371O = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(494));
    public boolean S = true;
    public boolean T = true;
    public final C2199561Aw3 U = new InterfaceC2199691AwG() { // from class: X.1Aw3
        @Override // X.InterfaceC2199691AwG
        public final void LIZ() {
        }

        @Override // X.InterfaceC2199691AwG
        public final void onPlayAllClick() {
        }
    };

    @Override // X.C1DQU
    public final /* synthetic */ void Ex(MusicBuzModel musicBuzModel, long j) {
    }

    @Override // X.C1DQU
    public final /* synthetic */ void Kb() {
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.InterfaceC1350070l7y
    public final void Ta() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/music/OriginMusicListNewStyleFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "OriginMusicListNewStyleFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC2195491ApU
    public final void onCompletion() {
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<MDMediaStruct> list, boolean z) {
    }

    @Override // X.InterfaceC2195491ApU
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.InterfaceC1350070l7y
    public final C2199561Aw3 Ch() {
        return this.U;
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        return this.A;
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return this.p;
    }

    @Override // X.InterfaceC1350070l7y
    public final String Pg() {
        return this.f11373t;
    }

    private final void UV() {
        BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter = this.I;
        if (baseListPresenter != null) {
            baseListPresenter.getModel();
        }
    }

    public OriginMusicAdapter NV() {
        return new OriginMusicAdapter(this, this.P);
    }

    @Override // X.C1DQU
    public final Activity getCurActivity() {
        return getActivity();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        resetControllers();
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        this.G = null;
        super.onDetach();
    }

    @Override // X.C0BGW
    public final void ur() {
        C1349910l7i.LIZ(this.f11372m);
    }

    private final FragmentActivity MV() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return null;
        }
        return activity;
    }

    @Override // X.C1DQU
    public final boolean LLILLIZIL() {
        if (isViewValid() && this.A != null) {
            return true;
        }
        return false;
    }

    public final C2198091Atg PV() {
        return (C2198091Atg) this.N.getValue();
    }

    @Override // X.InterfaceC1350070l7y
    public final boolean isPlaying() {
        IMusicListPlayerController iMusicListPlayerController = this.L;
        if (iMusicListPlayerController == null || !iMusicListPlayerController.LJIILLIIL()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.T = true;
        InterfaceC2199501Avx interfaceC2199501Avx = this.K;
        if (interfaceC2199501Avx != null) {
            interfaceC2199501Avx.LJJIIZ(true);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        OriginMusicAdapter originMusicAdapter;
        if (isViewValid() && (originMusicAdapter = this.E) != null) {
            originMusicAdapter.showLoadMoreLoading();
        }
    }

    private final boolean HV() {
        Context contextMV = MV();
        if (contextMV == null) {
            contextMV = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (!NetworkUtils.isNetworkAvailable(contextMV)) {
            DmtToast.makeNegativeToast(contextMV, R.string.network_unavailable).show();
            return false;
        }
        return true;
    }

    private final String OV() {
        C2194581Ao1 current;
        String id;
        if (this.f11373t.length() == 0) {
            IMusicListPlayerController iMusicListPlayerController = this.L;
            if (iMusicListPlayerController == null || (current = iMusicListPlayerController.getCurrent()) == null || (id = current.getId()) == null) {
                return "";
            }
            return id;
        }
        return this.f11373t;
    }

    private final List<MDMediaStruct> RV() {
        OriginalMusicNewStyleModel model;
        List<MDMediaStruct> items;
        BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter = this.I;
        if (baseListPresenter == null || (model = baseListPresenter.getModel()) == null || (items = model.getItems()) == null) {
            return null;
        }
        return KV(items);
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        if (this.r) {
            DmtStatusView dmtStatusView = this.B;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(4);
            }
            View view = this.D;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        WV(true);
    }

    public final String SV() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("musician_personal_homepage_");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public final PerformanceInfoList TV() {
        OriginalMusicNewStyleModel model;
        BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter = this.I;
        if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null) {
            return model.LJIILIIL();
        }
        return null;
    }

    public void YV() {
        BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter = new BaseListPresenter<>();
        baseListPresenter.bindModel(new OriginalMusicNewStyleModel());
        baseListPresenter.LJJ(this);
        this.I = baseListPresenter;
        this.H = new CollectActionPresenter();
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        OriginMusicAdapter originMusicAdapter;
        if (isViewValid() && (originMusicAdapter = this.E) != null && originMusicAdapter.getItemCount() == 0) {
            return true;
        }
        return false;
    }

    public final void resetControllers() {
        IMusicListPlayerController iMusicListPlayerController = this.L;
        if (iMusicListPlayerController != null) {
            iMusicListPlayerController.stop();
            iMusicListPlayerController.detach();
        }
        IMusicBottomPanelViewController iMusicBottomPanelViewController = this.F;
        if (iMusicBottomPanelViewController != null) {
            iMusicBottomPanelViewController.detach();
        }
        InterfaceC2199501Avx interfaceC2199501Avx = this.K;
        if (interfaceC2199501Avx != null) {
            interfaceC2199501Avx.onDestroy();
        }
        this.L = null;
        this.F = null;
        this.K = null;
    }

    public void showLoading() {
        if (isViewValid()) {
            View view = this.D;
            if (view != null) {
                view.setVisibility(4);
            }
            DmtStatusView dmtStatusView = this.B;
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
            }
        }
    }

    public final void aW() {
        if (this.T && getUserVisibleHint() && isResumed()) {
            if (this.f11372m.length() == 0) {
                this.T = true;
                return;
            }
            C2198091Atg c2198091AtgPV = PV();
            String str = this.f11372m;
            c2198091AtgPV.getClass();
            C2198091Atg.LJFF(0, str);
            this.T = false;
        }
    }

    @Override // X.C0BGW
    public final void bf() {
        C1349910l7i.LIZIZ(this.f11372m);
        Context context = getContext();
        if (context == null) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//music/performance_list_detail");
        smartRouteBuildRoute.withParam("user_id", this.f11372m);
        smartRouteBuildRoute.withParam("sec_user_id", this.n);
        smartRouteBuildRoute.withParam("user_nick_name", this.o);
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        IMusicBottomPanelViewController iMusicBottomPanelViewController;
        super.onStart();
        IMusicListPlayerController iMusicListPlayerController = this.L;
        if (iMusicListPlayerController != null && iMusicListPlayerController.getCurrent() != null) {
            if (!this.y && (iMusicBottomPanelViewController = this.F) != null) {
                iMusicBottomPanelViewController.show();
            }
        } else {
            IMusicBottomPanelViewController iMusicBottomPanelViewController2 = this.F;
            if (iMusicBottomPanelViewController2 != null) {
                iMusicBottomPanelViewController2.hide();
            }
        }
        this.y = false;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (!Intrinsics.areEqual(ActivityStack.getTopActivity(), getActivity()) && !this.x) {
            IMusicListPlayerController iMusicListPlayerController = this.L;
            if (iMusicListPlayerController != null) {
                iMusicListPlayerController.pause();
            }
            IMusicListPlayerController iMusicListPlayerController2 = this.L;
            if (iMusicListPlayerController2 != null) {
                iMusicListPlayerController2.LJIIL();
            }
            IMusicBottomPanelViewController iMusicBottomPanelViewController = this.F;
            if (iMusicBottomPanelViewController != null) {
                iMusicBottomPanelViewController.hide();
            }
        }
    }

    public void showLoadEmpty() {
        OriginalMusicNewStyleModel model;
        if (isViewValid()) {
            View view = this.D;
            if (view != null) {
                view.setVisibility(4);
            }
            BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter = this.I;
            if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null && model.isHasMore()) {
                loadMore();
                return;
            }
            DmtStatusView dmtStatusView = this.B;
            if (dmtStatusView == null) {
                return;
            }
            dmtStatusView.showEmpty();
        }
    }

    public void ZV() {
        int iIntValue;
        Integer showMusicianCardInSidebar;
        FpsRecyclerView fpsRecyclerView = this.A;
        if (fpsRecyclerView != null) {
            WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(getActivity());
            wrapLinearLayoutManager.setOrientation(1);
            fpsRecyclerView.setLayoutManager(wrapLinearLayoutManager);
        }
        C1349950l7m c1349950l7m = new C1349950l7m();
        C1349920l7j c1349920l7j = new C1349920l7j(new InterfaceC1349930l7k() { // from class: X.1Avf
            @Override // X.InterfaceC1349930l7k
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1349930l7k
            public final void LIZ(int i) {
                Object orNull;
                MDMediaStruct mDMediaStruct;
                MDMusic music;
                MusicModel musicModelConvertToMusicModel;
                List<MusicChartRankInfo> musicChartRanks;
                ArrayList<Object> arrayList;
                OriginMusicAdapter originMusicAdapter = this.LIZ.E;
                MusicChartRankInfo musicChartRankInfo = null;
                if (originMusicAdapter != null && (arrayList = originMusicAdapter.y) != null) {
                    orNull = CollectionsKt___CollectionsKt.getOrNull(arrayList, i);
                } else {
                    orNull = null;
                }
                if ((orNull instanceof MDMediaStruct) && (mDMediaStruct = (MDMediaStruct) orNull) != null && (music = mDMediaStruct.getMusic()) != null && (musicModelConvertToMusicModel = music.convertToMusicModel()) != null) {
                    OriginMusicListNewStyleFragment originMusicListNewStyleFragment = this.LIZ;
                    C2198091Atg c2198091AtgPV = originMusicListNewStyleFragment.PV();
                    String musicAuthorId = originMusicListNewStyleFragment.f11372m;
                    Music music2 = musicModelConvertToMusicModel.getMusic();
                    if (music2 != null && (musicChartRanks = music2.getMusicChartRanks()) != null) {
                        musicChartRankInfo = (MusicChartRankInfo) CollectionsKt___CollectionsKt.getOrNull(musicChartRanks, 0);
                    }
                    c2198091AtgPV.getClass();
                    Intrinsics.checkNotNullParameter(musicAuthorId, "musicAuthorId");
                    if (musicChartRankInfo != null) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("music_id", musicModelConvertToMusicModel.getMusicId());
                        eventMapBuilderNewBuilder.appendParam("music_author_id", musicAuthorId);
                        eventMapBuilderNewBuilder.appendParam("page", c2198091AtgPV.LIZ);
                        eventMapBuilderNewBuilder.appendParam("chart_id", musicChartRankInfo.getRankId());
                        eventMapBuilderNewBuilder.appendParam("order", musicChartRankInfo.getRankNum() + "");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_music_list_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "logShowMusicListEntrance", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/shortvideo/model/MusicModel;Lcom/ss/android/ugc/aweme/music/model/MusicChartRankInfo;)V", "0");
                    }
                }
            }
        });
        c1349920l7j.LIZIZ = new InterfaceC1349940l7l() { // from class: X.0l7s
            @Override // X.InterfaceC1349940l7l
            public final boolean LIZ(View itemView, RecyclerView parent, int i) {
                C2199591Aw6 c2199591Aw6;
                boolean z;
                boolean z2;
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(parent, "parent");
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = parent.findViewHolderForAdapterPosition(i);
                if (viewHolderFindViewHolderForAdapterPosition instanceof C2199591Aw6) {
                    c2199591Aw6 = (C2199591Aw6) viewHolderFindViewHolderForAdapterPosition;
                } else {
                    c2199591Aw6 = null;
                }
                if (c2199591Aw6 != null && c2199591Aw6.n.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                int height = parent.getHeight();
                if (itemView.getTop() >= 0 && itemView.getBottom() <= height) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    return true;
                }
                return false;
            }
        };
        c1349950l7m.a = c1349920l7j;
        this.f11370J = c1349920l7j;
        FpsRecyclerView fpsRecyclerView2 = this.A;
        if (fpsRecyclerView2 != null) {
            fpsRecyclerView2.addItemDecoration(c1349950l7m);
        }
        OriginMusicAdapter originMusicAdapterNV = NV();
        originMusicAdapterNV.setShowFooter(true);
        originMusicAdapterNV.LLLLZLLLI(null, new ArrayList(), "null_refresh", false, null, null);
        originMusicAdapterNV.o = this;
        User user = this.R;
        if (user != null && (showMusicianCardInSidebar = user.getShowMusicianCardInSidebar()) != null) {
            iIntValue = showMusicianCardInSidebar.intValue();
        } else {
            iIntValue = 0;
        }
        originMusicAdapterNV.z = iIntValue;
        this.E = originMusicAdapterNV;
        FpsRecyclerView fpsRecyclerView3 = this.A;
        if (fpsRecyclerView3 != null) {
            fpsRecyclerView3.setAdapter(originMusicAdapterNV);
        }
        FpsRecyclerView fpsRecyclerView4 = this.A;
        if (fpsRecyclerView4 != null) {
            fpsRecyclerView4.setLabel("musician_personal_homepage");
        }
    }

    @Override // X.C1DQU
    public final MusicBuzModel getModel() {
        Object objLLLLLZL;
        MDMediaStruct mDMediaStruct;
        Music music;
        OriginMusicAdapter originMusicAdapter = this.E;
        if (originMusicAdapter != null) {
            objLLLLLZL = originMusicAdapter.LLLLLZL(this.f11373t);
        } else {
            objLLLLLZL = null;
        }
        if (!(objLLLLLZL instanceof MDMediaStruct) || (mDMediaStruct = (MDMediaStruct) objLLLLLZL) == null) {
            return null;
        }
        if (Intrinsics.areEqual(mDMediaStruct.getMediaType(), "2")) {
            MDAweme aweme = mDMediaStruct.getAweme();
            if (aweme == null || (music = aweme.getMusic()) == null) {
                return null;
            }
            MusicBuzModel.Companion.getClass();
            return C2259771DQe.LIZ(music);
        }
        MDMusic music2 = mDMediaStruct.getMusic();
        if (music2 == null) {
            return null;
        }
        MusicBuzModel.Companion.getClass();
        return C2259771DQe.LIZ(music2);
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        boolean z;
        OriginalMusicNewStyleModel model;
        C1349360l6p.LIZ();
        C1349350l6o.LJII("loadmore");
        BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter = this.I;
        if (baseListPresenter != null && baseListPresenter.isLoading()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1349360l6p.LIZ();
            C1349350l6o.LJIIIIZZ(false, "loadmore", new C960430azW("Now is loading more, ignore this same request.", 2));
            return;
        }
        BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter2 = this.I;
        if (baseListPresenter2 != null && (model = baseListPresenter2.getModel()) != null && !model.isHasMore()) {
            C1349360l6p.LIZ();
            C1349350l6o.LJIIIIZZ(false, "loadmore", new C960430azW("Not has more. ignore this request", 2));
        } else {
            if (this.f11372m.length() > 0 && this.n.length() > 0) {
                BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter3 = this.I;
                if (baseListPresenter3 != null) {
                    baseListPresenter3.sendRequest(4, this.f11372m, this.n);
                    return;
                }
                return;
            }
            C1349360l6p.LIZ();
            C1349350l6o.LJIIIIZZ(false, "loadmore", new C960430azW("uid is null", 2));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        C2194581Ao1 current;
        IMusicListPlayerController iMusicListPlayerController;
        if (this.x) {
            IMusicListPlayerController iMusicListPlayerController2 = this.L;
            if (iMusicListPlayerController2 != null) {
                iMusicListPlayerController2.LJJ();
            }
            IMusicListPlayerController iMusicListPlayerController3 = this.L;
            if (iMusicListPlayerController3 != null) {
                current = iMusicListPlayerController3.getCurrent();
            } else {
                current = null;
            }
            List<MDMediaStruct> listRV = RV();
            if (listRV != null && (iMusicListPlayerController = this.L) != null) {
                C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
                IMusicListPlayerController.DefaultImpls.updatePlaylist$default(iMusicListPlayerController, listRV, C2189241AfP.LJII, current, null, null, 24, null);
            }
        }
        this.x = false;
        if (this.S) {
            IMusicListPlayerController iMusicListPlayerController4 = this.L;
            if (iMusicListPlayerController4 != null) {
                iMusicListPlayerController4.LJIJI();
            }
            this.S = false;
        }
        IMusicListPlayerController iMusicListPlayerController5 = this.L;
        if (iMusicListPlayerController5 != null) {
            iMusicListPlayerController5.LJJIIJZLJL();
        }
        InterfaceC2199501Avx interfaceC2199501Avx = this.K;
        if (interfaceC2199501Avx != null) {
            interfaceC2199501Avx.LJJIIZ(false);
        }
        aW();
        super.onResume();
    }

    public void XV() {
        IMusicListPlayerController iMusicListPlayerControllerLIZ;
        String str;
        IMusicBottomPanelViewController musicBottomPanelViewController;
        ViewGroup viewGroup;
        resetControllers();
        C1DQL c1dqlLJIL = MusicServiceV2Impl.LIZJ().LJIL(this);
        c1dqlLJIL.LJJI();
        c1dqlLJIL.LJFF(new InterfaceC20284914Iq() { // from class: X.1Avz
            @Override // X.InterfaceC20284914Iq
            public final void LIZ() {
                IMusicListPlayerController iMusicListPlayerController = this.LIZ.L;
                if (iMusicListPlayerController != null) {
                    iMusicListPlayerController.stop();
                }
            }
        });
        c1dqlLJIL.LJ = new C1DQX() { // from class: X.1Avp
            @Override // X.C1DQX
            public final void LJJIFFI() {
            }

            @Override // X.C1DQX
            public final void LJJII() {
            }

            @Override // X.C1DQX
            public final void LJL() {
            }

            @Override // X.C1DQX
            public final void onStartPlay() {
                OriginMusicListNewStyleFragment originMusicListNewStyleFragment = this.LIZ;
                OriginMusicAdapter originMusicAdapter = originMusicListNewStyleFragment.E;
                if (originMusicAdapter != null) {
                    originMusicAdapter.LLLLZLLIL(originMusicListNewStyleFragment.f11373t, true);
                }
                IMusicBottomPanelViewController iMusicBottomPanelViewController = this.LIZ.F;
                if (iMusicBottomPanelViewController != null) {
                    iMusicBottomPanelViewController.play();
                }
            }
        };
        this.K = c1dqlLJIL;
        if (!this.q) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicBottomPanelViewController.class, false);
            if (serviceFromMap != null) {
                musicBottomPanelViewController = (IMusicBottomPanelViewController) serviceFromMap;
            } else {
                musicBottomPanelViewController = new MusicBottomPanelViewController();
            }
            Intrinsics.checkNotNullExpressionValue(musicBottomPanelViewController, "getService(...)");
            View view = getView();
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                musicBottomPanelViewController.attach(viewGroup);
            }
            this.F = musicBottomPanelViewController;
        }
        if (!this.q) {
            iMusicListPlayerControllerLIZ = IMusicListPlayerControllerProvider.DefaultImpls.createMusicServiceImpl$default(MusicServicePlayerControllerProvider.LIZLLL(), false, false, 3, null);
        } else {
            iMusicListPlayerControllerLIZ = MusicServicePlayerControllerProvider.LIZLLL().LIZ();
        }
        this.L = iMusicListPlayerControllerLIZ;
        if (iMusicListPlayerControllerLIZ != null) {
            String str2 = "personal_homepage";
            if (this.q) {
                str = "personal_homepage";
            } else {
                str = "musician_personal_homepage";
            }
            C1337660knx c1337660knx = new C1337660knx(7, str);
            UV();
            c1337660knx.LIZJ = "musician_music_tab_clip";
            if (!this.q) {
                str2 = "musician_personal_homepage";
            }
            c1337660knx.LIZLLL = str2;
            IMusicListPlayerController.DefaultImpls.attach$default(iMusicListPlayerControllerLIZ, c1337660knx, null, 2, null);
            iMusicListPlayerControllerLIZ.LJIJJ(this);
            iMusicListPlayerControllerLIZ.LJJIIZI(this);
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void GV(boolean z) {
        this.r = z;
    }

    @Subscribe
    public final void onEvent(C21615919bu c21615919bu) {
        IMusicListPlayerController iMusicListPlayerController = this.L;
        if (iMusicListPlayerController != null) {
            iMusicListPlayerController.pause();
        }
    }

    @Override // X.C1DQU
    public final void Ma(MusicBuzModel musicBuzModel) {
        C1349360l6p.LIZ();
        C1349350l6o.LJIILIIL(false, musicBuzModel, new C960430azW("music downLoad failed", 2));
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void i1(boolean z) {
        IMusicListPlayerController iMusicListPlayerController;
        if (this.g && z && (iMusicListPlayerController = this.L) != null) {
            iMusicListPlayerController.pause();
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        onHiddenChanged(!z);
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        OriginMusicAdapter originMusicAdapter;
        if (isViewValid() && (originMusicAdapter = this.E) != null) {
            originMusicAdapter.LLLLLLZZ();
        }
    }

    private final boolean VV(MusicModel musicModel) {
        FragmentActivity fragmentActivityMV = MV();
        if (fragmentActivityMV == null) {
            return false;
        }
        return MusicAbilityServiceImpl.LJ().LIZ(musicModel, fragmentActivityMV, true);
    }

    @Override // X.AbstractC19287710Rc
    public final boolean BV(User user) {
        GeneralPermission generalPermission;
        if (user == null || (generalPermission = user.getGeneralPermission()) == null || generalPermission.getOriginalList() != 1) {
            return false;
        }
        showLoadEmpty();
        return true;
    }

    public final void IV(MusicModel musicModel) {
        int iLLLLZ;
        InterfaceC2199501Avx interfaceC2199501Avx = this.K;
        if (interfaceC2199501Avx != null) {
            interfaceC2199501Avx.LJJII("popular_song");
            OriginMusicAdapter originMusicAdapter = this.E;
            if (originMusicAdapter != null) {
                iLLLLZ = originMusicAdapter.LLLLZ(this.f11373t);
            } else {
                iLLLLZ = -1;
            }
            interfaceC2199501Avx.LJJIJ(iLLLLZ);
            interfaceC2199501Avx.LJJIIJZLJL(7, musicModel);
            this.y = true;
        }
    }

    @Override // X.C0BGW
    public final void jG(MusicPerformanceStruct musicPerformanceStruct) {
        Intrinsics.checkNotNullParameter(musicPerformanceStruct, "musicPerformanceStruct");
        String str = this.f11372m;
        String id = musicPerformanceStruct.getId();
        if (id == null) {
            id = "";
        }
        C1349910l7i.LIZLLL(str, "musician_personal_homepage", id);
    }

    @Subscribe
    public final void onAntiCrawlerEvent(C2263631Dc6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (str == null) {
            str = "";
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/original/music/list/?", false, 2, (Object) null)) {
            EventBusWrapper.cancelEventDelivery(event);
            WV(false);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(new ALambdaS859S0100000_28(this, 432));
    }

    public void showLoadError(Exception exc) {
        if (isViewValid()) {
            this.p = true;
            DmtStatusView dmtStatusView = this.B;
            if (dmtStatusView != null) {
                dmtStatusView.showError();
            }
            FpsRecyclerView fpsRecyclerView = this.A;
            if (fpsRecyclerView != null) {
                fpsRecyclerView.setVisibility(8);
            }
        }
    }

    private final DmtTextView JV(int i) {
        FragmentActivity fragmentActivityMV = MV();
        if (fragmentActivityMV == null) {
            return null;
        }
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(fragmentActivityMV, R.style.__res_0x7f120720));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(fragmentActivityMV.getResources(), R.color.__res_0x7f0616f0));
        dmtTextView.setText(i);
        return dmtTextView;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLZZZZ(int i) {
        User user;
        if (this.g) {
            if (C10RI.LJIILL(this.R)) {
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("enter_my_music");
                mobClickObtain.setLabelName("personal_homepage");
                MobClickHelper.onEvent(mobClickObtain);
                return;
            }
            return;
        }
        C19348710g6 c19348710g6LIZJ = C19288310Ri.LIZJ(this);
        if (c19348710g6LIZJ != null) {
            user = c19348710g6LIZJ.LJJLL;
        } else {
            user = null;
        }
        if (!C10RI.LJIILL(user)) {
            return;
        }
        MobClick mobClickObtain2 = MobClick.obtain();
        mobClickObtain2.setEventName("enter_my_music");
        mobClickObtain2.setLabelName("personal_homepage");
        MobClickHelper.onEvent(mobClickObtain2);
    }

    @Override // X.InterfaceC2188361Adz
    public final void loadMore(Object... args) {
        OriginalMusicNewStyleModel model;
        Intrinsics.checkNotNullParameter(args, "args");
        BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter = this.I;
        if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null && !model.isHasMore()) {
            IMusicListPlayerController iMusicListPlayerController = this.L;
            if (iMusicListPlayerController != null) {
                iMusicListPlayerController.LJFF(CollectionsKt__CollectionsKt.emptyList());
                return;
            }
            return;
        }
        loadMore();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("user_id", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.f11372m = string;
            String string2 = arguments.getString("sec_user_id", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.n = string2;
            this.q = arguments.getBoolean("is_me", false);
            this.P = arguments.getInt("extra_show_music_card_lynx");
        }
    }

    public void rI(MDMediaStruct mainMediaStruct) {
        OriginalMusicNewStyleModel model;
        List<MDMediaStruct> items;
        OriginMusicAdapter originMusicAdapter;
        OriginalMusicNewStyleModel model2;
        Intrinsics.checkNotNullParameter(mainMediaStruct, "mainMediaStruct");
        BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter = this.I;
        if (baseListPresenter != null && (model2 = baseListPresenter.getModel()) != null) {
            model2.LJIJJ(mainMediaStruct);
        }
        BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter2 = this.I;
        if (baseListPresenter2 != null && (model = baseListPresenter2.getModel()) != null && (items = model.getItems()) != null && (originMusicAdapter = this.E) != null) {
            originMusicAdapter.LLLLZLLLI(TV(), items, "clips_refresh", true, null, null);
        }
    }

    public static List KV(List list) {
        List<MDMediaStruct> subMusics;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MDMediaStruct mDMediaStruct = (MDMediaStruct) it.next();
            arrayList.add(mDMediaStruct);
            FoldMusicInfo foldMusicInfo = mDMediaStruct.getFoldMusicInfo();
            if (foldMusicInfo != null && (subMusics = foldMusicInfo.getSubMusics()) != null) {
                for (MDMediaStruct mDMediaStruct2 : subMusics) {
                    FoldMusicInfo foldMusicInfo2 = mDMediaStruct2.getFoldMusicInfo();
                    if (foldMusicInfo2 != null && foldMusicInfo2.getInPlayList()) {
                        arrayList.add(mDMediaStruct2);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003c A[PHI: r2
      0x003c: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:23:0x003a, B:21:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W(com.ss.android.ugc.aweme.profile.model.User r7) {
        /*
            r6 = this;
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            if (r0 == 0) goto Ld
            boolean r0 = r6.isViewValid()
            if (r0 == 0) goto Ld
            return
        Ld:
            X.10g6 r1 = X.C19288310Ri.LIZJ(r6)
            r0 = 0
            if (r1 == 0) goto L2d
            com.ss.android.ugc.aweme.profile.model.User r5 = r1.LJJLL
            if (r5 == 0) goto L1c
            com.ss.android.ugc.aweme.profile.model.GeneralPermission r0 = r5.getGeneralPermission()
        L1c:
            r4 = 0
            if (r0 == 0) goto L2f
            com.ss.android.ugc.aweme.profile.model.GeneralPermission r0 = r5.getGeneralPermission()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getOriginalList()
            if (r0 == 0) goto L2f
            return
        L2d:
            r5 = r0
            goto L1c
        L2f:
            java.lang.String r3 = ""
            if (r7 == 0) goto L39
            java.lang.String r2 = r7.getUid()
            if (r2 != 0) goto L3c
        L39:
            r2 = r3
            if (r7 == 0) goto L43
        L3c:
            java.lang.String r0 = r7.getSecUid()
            if (r0 == 0) goto L43
            r3 = r0
        L43:
            X.10Sn r0 = X.C19288310Ri.LIZLLL(r6)
            if (r0 == 0) goto L69
            X.10TZ r0 = r0.a
            com.ss.android.ugc.aweme.profile.tab.ProfileTabManager r0 = r0.LJIILJJIL()
            if (r0 == 0) goto L69
            int r1 = r0.LJIILL(r4)
            r0 = 3
            if (r1 != r0) goto L69
            r6.qF0(r2, r3)
            boolean r0 = X.C10RI.LJIILL(r5)
            if (r0 == 0) goto L69
            r6.f11372m = r2
            r6.aW()
            r6.WV(r4)
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment.W(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    public void WV(boolean z) {
        boolean zIsViewValid = isViewValid();
        boolean zHV = HV();
        String str = "refresh";
        if (zIsViewValid && zHV) {
            if (this.I != null && this.f11372m.length() > 0) {
                BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter = this.I;
                if (baseListPresenter != null) {
                    baseListPresenter.sendRequest(1, this.f11372m, this.n);
                }
                this.p = false;
            }
            C1349360l6p.LIZ();
            if (z) {
                str = "first";
            }
            C1349350l6o.LJII(str);
            return;
        }
        C1349360l6p.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isViewValid: ");
        sb.append(zIsViewValid);
        sb.append(" network: ");
        sb.append(zHV);
        C1349350l6o.LJIIIIZZ(false, "refresh", new C960430azW(StringBuilderCache.release(sb), 2));
    }

    @Override // X.InterfaceC2195491ApU
    public final void onCurrentPlayItemChanged(String id) {
        Object objLLLLLZL;
        MDMediaStruct mDMediaStruct;
        int iLLLLZ;
        BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter;
        OriginalMusicNewStyleModel model;
        MDMusic music;
        Intrinsics.checkNotNullParameter(id, "id");
        OriginMusicAdapter originMusicAdapter = this.E;
        if (originMusicAdapter != null) {
            originMusicAdapter.LLLLZLLIL(this.f11373t, false);
        }
        this.f11373t = id;
        OriginMusicAdapter originMusicAdapter2 = this.E;
        MusicModel musicModelConvertToMusicModel = null;
        if (originMusicAdapter2 != null) {
            objLLLLLZL = originMusicAdapter2.LLLLLZL(id);
        } else {
            objLLLLLZL = null;
        }
        if (objLLLLLZL instanceof MDMediaStruct) {
            mDMediaStruct = (MDMediaStruct) objLLLLLZL;
        } else {
            mDMediaStruct = null;
        }
        IMusicBottomPanelViewController iMusicBottomPanelViewController = this.F;
        if (iMusicBottomPanelViewController != null) {
            if (mDMediaStruct != null && (music = mDMediaStruct.getMusic()) != null) {
                musicModelConvertToMusicModel = music.convertToMusicModel();
            }
            iMusicBottomPanelViewController.LJFF(musicModelConvertToMusicModel, true, false);
        }
        OriginMusicAdapter originMusicAdapter3 = this.E;
        if (originMusicAdapter3 != null) {
            iLLLLZ = originMusicAdapter3.LLLLZ(id);
        } else {
            iLLLLZ = -1;
        }
        OriginMusicAdapter originMusicAdapter4 = this.E;
        if (originMusicAdapter4 != null && originMusicAdapter4.getItemCount() - iLLLLZ <= 3 && (baseListPresenter = this.I) != null && (model = baseListPresenter.getModel()) != null && model.isHasMore()) {
            loadMore();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        IMusicBottomPanelViewController iMusicBottomPanelViewController;
        FpsRecyclerView fpsRecyclerView;
        IMusicListPlayerController iMusicListPlayerController;
        PlaybackStatus playbackStatusLJIILL = null;
        if (z) {
            IMusicListPlayerController iMusicListPlayerController2 = this.L;
            if (iMusicListPlayerController2 != null) {
                playbackStatusLJIILL = iMusicListPlayerController2.LJIILL();
            }
            if (playbackStatusLJIILL != PlaybackStatus.STOPPED && (iMusicListPlayerController = this.L) != null) {
                iMusicListPlayerController.pause();
            }
            IMusicListPlayerController iMusicListPlayerController3 = this.L;
            if (iMusicListPlayerController3 != null) {
                iMusicListPlayerController3.LJIIL();
            }
            IMusicBottomPanelViewController iMusicBottomPanelViewController2 = this.F;
            if (iMusicBottomPanelViewController2 != null) {
                iMusicBottomPanelViewController2.hide();
            }
            if ((!(this instanceof MergedOriginMusicListNewStyleFragment)) && LLILLIZIL() && (fpsRecyclerView = this.A) != null) {
                this.f11371O.getValue().getClass();
                C2181321AIl.LIZ(fpsRecyclerView, 0);
            }
            this.T = true;
            return;
        }
        IMusicListPlayerController iMusicListPlayerController4 = this.L;
        if (iMusicListPlayerController4 != null) {
            playbackStatusLJIILL = iMusicListPlayerController4.LJIILL();
        }
        if (playbackStatusLJIILL != PlaybackStatus.STOPPED && (iMusicBottomPanelViewController = this.F) != null) {
            iMusicBottomPanelViewController.show();
        }
        aW();
    }

    @Subscribe
    public final void onMusicCollectEvent(C1335550kkY c1335550kkY) {
        String str;
        MusicModel musicModel;
        ArrayList<Object> arrayList;
        String id;
        MusicModel.CollectionType collectionType;
        MDMusic music;
        MDMusic music2;
        MusicModel musicModel2 = null;
        if (!isViewValid()) {
            C1349360l6p.LIZ();
            if (c1335550kkY != null) {
                musicModel2 = c1335550kkY.LIZIZ;
            }
            C1349350l6o.LIZLLL("unKnow", false, musicModel2, new C960430azW("collect_event arrived but view is not valid", 2));
            return;
        }
        if (c1335550kkY != null) {
            str = c1335550kkY.LIZJ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, SV()) && c1335550kkY != null && (musicModel = c1335550kkY.LIZIZ) != null) {
            OriginMusicAdapter originMusicAdapter = this.E;
            if (originMusicAdapter != null && originMusicAdapter.y != null) {
                if (originMusicAdapter != null && (arrayList = originMusicAdapter.y) != null) {
                    Iterator<Object> it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        boolean z = next instanceof MusicModel;
                        if (!z ? !(next instanceof MDMediaStruct) || (id = ((MDMediaStruct) next).getId()) == null : (id = ((MusicModel) next).getMusicId()) == null) {
                            id = "";
                        }
                        if (Intrinsics.areEqual(id, musicModel.getMusicId())) {
                            if (c1335550kkY.LIZ == 1) {
                                collectionType = MusicModel.CollectionType.COLLECTED;
                            } else {
                                collectionType = MusicModel.CollectionType.NOT_COLLECTED;
                            }
                            String str2 = "collect";
                            if ((!z || collectionType == ((MusicModel) next).getCollectionType()) && (!(next instanceof MDMediaStruct) || ((music = ((MDMediaStruct) next).getMusic()) != null && c1335550kkY.LIZ == music.getCollectStatus()))) {
                                C1349360l6p.LIZ();
                                if (c1335550kkY.LIZ != 1) {
                                    str2 = "uncollect";
                                }
                                C1349350l6o.LIZLLL(str2, false, c1335550kkY.LIZIZ, new C960430azW("collect type not need switch", 2));
                                return;
                            }
                            C1349360l6p.LIZ();
                            if (c1335550kkY.LIZ != 1) {
                                str2 = "uncollect";
                            }
                            C1349350l6o.LIZLLL(str2, true, c1335550kkY.LIZIZ, new C960430azW(null, 3));
                            if (z) {
                                ((MusicModel) next).setCollectionType(collectionType);
                            } else if ((next instanceof MDMediaStruct) && (music2 = ((MDMediaStruct) next).getMusic()) != null) {
                                music2.setCollectStatus(c1335550kkY.LIZ);
                            }
                            OriginMusicAdapter originMusicAdapter2 = this.E;
                            if (originMusicAdapter2 == null) {
                                return;
                            }
                            originMusicAdapter2.notifyDataSetChanged();
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            C1349360l6p.LIZ();
            C1349350l6o.LIZLLL("unKnow", false, c1335550kkY.LIZIZ, new C960430azW("collect_event arrived but musicModelList is null", 2));
        }
    }

    @Override // X.InterfaceC2195491ApU
    public final void onPlaybackState(PlaybackStatus status) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        Intrinsics.checkNotNullParameter(status, "status");
        int i = C2199191AvS.LIZ[status.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        OriginMusicAdapter originMusicAdapter = this.E;
                        if (originMusicAdapter != null) {
                            originMusicAdapter.LLLLZLLIL(OV(), false);
                        }
                        if (!isActive() && this.x) {
                            IMusicBottomPanelViewController iMusicBottomPanelViewController = this.F;
                            if (iMusicBottomPanelViewController != null) {
                                iMusicBottomPanelViewController.LIZJ();
                            }
                        } else {
                            IMusicBottomPanelViewController iMusicBottomPanelViewController2 = this.F;
                            if (iMusicBottomPanelViewController2 != null) {
                                iMusicBottomPanelViewController2.stop();
                            }
                        }
                        this.f11373t = "";
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                OriginMusicAdapter originMusicAdapter2 = this.E;
                if (originMusicAdapter2 != null) {
                    originMusicAdapter2.LLLLZLLIL(OV(), false);
                }
                IMusicBottomPanelViewController iMusicBottomPanelViewController3 = this.F;
                if (iMusicBottomPanelViewController3 == null) {
                    return;
                }
                iMusicBottomPanelViewController3.pause();
                return;
            }
            OriginMusicAdapter originMusicAdapter3 = this.E;
            if (originMusicAdapter3 != null) {
                originMusicAdapter3.LLLLZLLIL(OV(), true);
            }
            IMusicBottomPanelViewController iMusicBottomPanelViewController4 = this.F;
            if (iMusicBottomPanelViewController4 != null) {
                iMusicBottomPanelViewController4.show();
            }
            IMusicBottomPanelViewController iMusicBottomPanelViewController5 = this.F;
            if (iMusicBottomPanelViewController5 == null) {
                return;
            }
            iMusicBottomPanelViewController5.play();
            return;
        }
        OriginMusicAdapter originMusicAdapter4 = this.E;
        if (originMusicAdapter4 != null) {
            String id = OV();
            Intrinsics.checkNotNullParameter(id, "id");
            Iterator<Object> it = originMusicAdapter4.y.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if ((next instanceof MDMediaStruct) && Intrinsics.areEqual(((MDMediaStruct) next).getId(), id)) {
                    if (i2 != -1) {
                        RecyclerView recyclerView = originMusicAdapter4.x;
                        if (recyclerView != null) {
                            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
                        } else {
                            viewHolderFindViewHolderForAdapterPosition = null;
                        }
                        if (viewHolderFindViewHolderForAdapterPosition instanceof C2199591Aw6) {
                            C2199591Aw6 c2199591Aw6 = (C2199591Aw6) viewHolderFindViewHolderForAdapterPosition;
                            c2199591Aw6.j.setVisibility(0);
                            c2199591Aw6.e.setVisibility(8);
                            c2199591Aw6.p.setVisibility(8);
                        }
                    }
                } else {
                    i2++;
                }
            }
        }
        IMusicBottomPanelViewController iMusicBottomPanelViewController6 = this.F;
        if (iMusicBottomPanelViewController6 == null) {
            return;
        }
        iMusicBottomPanelViewController6.prepare();
    }

    @Override // X.InterfaceC2195491ApU
    public final void onPlaybackTimeChanged(long j, long j2) {
        IMusicBottomPanelViewController iMusicBottomPanelViewController = this.F;
        if (iMusicBottomPanelViewController != null) {
            iMusicBottomPanelViewController.LIZLLL(j, j2);
        }
    }

    @Override // X.C0BGW
    public final void BF(String id, String schema) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(schema, "schema");
        C1316470kFm.LIZ(schema);
        C1349910l7i.LIZJ(this.f11372m, "musician_personal_homepage", id);
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String userId, String secUserId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        this.f11372m = userId;
        this.n = secUserId;
        aW();
    }

    public void onLoadMoreResult(List<MDMediaStruct> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        if (z && (list == null || list.isEmpty())) {
            loadMore();
            return;
        }
        DmtStatusView dmtStatusView = this.B;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        if (list != null && !list.isEmpty()) {
            DmtStatusView dmtStatusView2 = this.B;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setLoadSucceed();
            }
        } else {
            DmtStatusView dmtStatusView3 = this.B;
            if (dmtStatusView3 != null) {
                dmtStatusView3.showEmpty();
            }
        }
        if (z) {
            OriginMusicAdapter originMusicAdapter = this.E;
            if (originMusicAdapter != null) {
                originMusicAdapter.resetLoadMoreState();
            }
        } else {
            OriginMusicAdapter originMusicAdapter2 = this.E;
            if (originMusicAdapter2 != null) {
                originMusicAdapter2.LLLLLLLLLL();
            }
        }
        setData("loadmore", list);
    }

    public void onRefreshResult(List<MDMediaStruct> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        C1349920l7j c1349920l7j = this.f11370J;
        if (c1349920l7j != null) {
            c1349920l7j.LIZJ.clear();
            c1349920l7j.LIZLLL.clear();
        }
        IMusicListPlayerController iMusicListPlayerController = this.L;
        if (iMusicListPlayerController != null) {
            iMusicListPlayerController.pause();
        }
        DmtStatusView dmtStatusView = this.B;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        DmtStatusView dmtStatusView2 = this.B;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setLoadSucceed();
        }
        if (z) {
            OriginMusicAdapter originMusicAdapter = this.E;
            if (originMusicAdapter != null) {
                originMusicAdapter.resetLoadMoreState();
            }
        } else {
            OriginMusicAdapter originMusicAdapter2 = this.E;
            if (originMusicAdapter2 != null) {
                originMusicAdapter2.LLLLLLLLLL();
            }
        }
        setData("refresh", list);
    }

    @Override // X.InterfaceC1350070l7y
    public final void sF(final C2199591Aw6 viewHolder, final MusicModel musicModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        FragmentActivity fragmentActivityMV = MV();
        if (fragmentActivityMV != null && VV(musicModel) && HV()) {
            if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(fragmentActivityMV, "personal_homepage_list", "personal_list", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Avt
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        this.a.sF(viewHolder, musicModel);
                    }
                });
                PV().getClass();
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("login_notify");
                mobClickObtain.setLabelName("click_music_shoot");
                MobClickHelper.onEvent(mobClickObtain);
                return;
            }
            MusicBuzModel model = getModel();
            if (model != null) {
                MusicModel musicModelConvertToMusicModel = model.getMusic().convertToMusicModel();
                Intrinsics.checkNotNullExpressionValue(musicModelConvertToMusicModel, "convertToMusicModel(...)");
                IV(musicModelConvertToMusicModel);
                return;
            }
            return;
        }
        PV().getClass();
        C2198091Atg.LIZIZ(musicModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1AQW] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View viewInflate;
        int i;
        View viewJV;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        YV();
        XV();
        String string = null;
        if (getContext() != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
            try {
                DmtTextView dmtTextViewJV = JV(R.string.__res_0x7f115413);
                if (dmtTextViewJV != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewJV, new ACListenerS40S0100000_2(this, 3218));
                }
                FragmentActivity fragmentActivityMV = MV();
                if (fragmentActivityMV == null) {
                    viewJV = null;
                } else if (this.w) {
                    viewJV = C08KD.LIZ(fragmentActivityMV);
                } else {
                    if (this.q) {
                        i = R.string.__res_0x7f116329;
                    } else {
                        i = R.string.__res_0x7f116328;
                    }
                    viewJV = JV(i);
                }
                builderCreateDefaultBuilder.setEmptyView(viewJV);
                builderCreateDefaultBuilder.setErrorView(dmtTextViewJV);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.ori4", "set3stav", "java/lang/Exception", ProfileManager.VERSION);
            }
            DmtStatusView dmtStatusView = this.B;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
        }
        ViewStub viewStub = this.C;
        if (viewStub != null && (viewInflate = viewStub.inflate()) != null) {
            viewInflate.setVisibility(4);
        } else {
            viewInflate = null;
        }
        this.D = viewInflate;
        ZV();
        IMusicBottomPanelViewController iMusicBottomPanelViewController = this.F;
        if (iMusicBottomPanelViewController != 0) {
            iMusicBottomPanelViewController.LJI(new ACListenerS82S0100000_46(this, 41));
            iMusicBottomPanelViewController.LIZ(new ACListenerS53S0100000_16(this, 93));
            IMusicBottomPanelViewController iMusicBottomPanelViewController2 = this.F;
            if (iMusicBottomPanelViewController2 != null) {
                iMusicBottomPanelViewController2.LIZIZ(new ACListenerS65S0100000_28(this, 58));
            }
            iMusicBottomPanelViewController.LJ(new InterfaceC2199651AwC() { // from class: X.1AQW
                public int LIZ;

                @Override // X.InterfaceC2199651AwC
                public final void LIZ(View musicPanel) {
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                    FpsRecyclerView fpsRecyclerView = this.LIZIZ.A;
                    ViewGroup.LayoutParams layoutParams = null;
                    if (fpsRecyclerView != null) {
                        layoutParams = fpsRecyclerView.getLayoutParams();
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.bottomMargin = this.LIZ + musicPanel.getHeight();
                        FpsRecyclerView fpsRecyclerView2 = this.LIZIZ.A;
                        if (fpsRecyclerView2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fpsRecyclerView2, marginLayoutParams);
                        }
                    }
                }

                @Override // X.InterfaceC2199651AwC
                public final void onDismiss(View musicPanel) {
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                    FpsRecyclerView fpsRecyclerView = this.LIZIZ.A;
                    ViewGroup.LayoutParams layoutParams = null;
                    if (fpsRecyclerView != null) {
                        layoutParams = fpsRecyclerView.getLayoutParams();
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        int i2 = this.LIZ;
                        if (i2 < 0) {
                            i2 = 0;
                        }
                        marginLayoutParams.bottomMargin = i2;
                        FpsRecyclerView fpsRecyclerView2 = this.LIZIZ.A;
                        if (fpsRecyclerView2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fpsRecyclerView2, marginLayoutParams);
                        }
                    }
                }

                @Override // X.InterfaceC2199651AwC
                public final void onViewCreated(View musicPanel) {
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    ViewGroup viewGroup;
                    Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                    FragmentActivity activity = this.LIZIZ.getActivity();
                    if (activity != null && (viewGroup = (ViewGroup) activity.findViewById(R.id.rtc)) != null) {
                        viewGroup.addView(musicPanel, new FrameLayout.LayoutParams(musicPanel.getLayoutParams()));
                    }
                    FpsRecyclerView fpsRecyclerView = this.LIZIZ.A;
                    ViewGroup.LayoutParams layoutParams = null;
                    if (fpsRecyclerView != null) {
                        layoutParams = fpsRecyclerView.getLayoutParams();
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        this.LIZ = marginLayoutParams.bottomMargin;
                    }
                }
            });
        }
        this.c = true;
        if (HV() && this.c) {
            WV(true);
        }
        try {
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("event_map_json");
            }
            this.l = new JSONObject(string);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mu.ori4", "ovcr", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
    public final void setData(String str, List list) {
        ?? KV;
        Long dspStatus;
        List<MDMediaStruct> subMusics;
        Long dspStatus2;
        OriginalMusicNewStyleModel model;
        if (list == null) {
            return;
        }
        FpsRecyclerView fpsRecyclerView = this.A;
        if (fpsRecyclerView != null) {
            fpsRecyclerView.setVisibility(0);
        }
        OriginMusicAdapter originMusicAdapter = this.E;
        if (originMusicAdapter != null) {
            originMusicAdapter.LLLLZLLLI(TV(), list, str, true, null, null);
        }
        BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter = this.I;
        if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null && !model.isHasMore()) {
            IMusicListPlayerController iMusicListPlayerController = this.L;
            if (iMusicListPlayerController != null) {
                iMusicListPlayerController.LJFF(CollectionsKt__CollectionsKt.emptyList());
                return;
            }
            return;
        }
        IMusicListPlayerController iMusicListPlayerController2 = this.L;
        if (iMusicListPlayerController2 == null) {
            return;
        }
        if (this.x) {
            KV = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MDMediaStruct mDMediaStruct = (MDMediaStruct) it.next();
                C2195311ApC c2195311ApC = CopyrightStatus.Companion;
                MDMusic music = mDMediaStruct.getMusic();
                if (music != null) {
                    dspStatus = music.getDspStatus();
                } else {
                    dspStatus = null;
                }
                c2195311ApC.getClass();
                CopyrightStatus copyrightStatusLIZ = C2195311ApC.LIZ(dspStatus);
                if (copyrightStatusLIZ != null && copyrightStatusLIZ.canPlay()) {
                    KV.add(mDMediaStruct);
                }
                FoldMusicInfo foldMusicInfo = mDMediaStruct.getFoldMusicInfo();
                if (foldMusicInfo != null && (subMusics = foldMusicInfo.getSubMusics()) != null) {
                    for (MDMediaStruct mDMediaStruct2 : subMusics) {
                        FoldMusicInfo foldMusicInfo2 = mDMediaStruct2.getFoldMusicInfo();
                        if (foldMusicInfo2 != null && foldMusicInfo2.getInPlayList()) {
                            C2195311ApC c2195311ApC2 = CopyrightStatus.Companion;
                            MDMusic music2 = mDMediaStruct2.getMusic();
                            if (music2 != null) {
                                dspStatus2 = music2.getDspStatus();
                            } else {
                                dspStatus2 = null;
                            }
                            c2195311ApC2.getClass();
                            CopyrightStatus copyrightStatusLIZ2 = C2195311ApC.LIZ(dspStatus2);
                            if (copyrightStatusLIZ2 != null && copyrightStatusLIZ2.canPlay()) {
                                KV.add(mDMediaStruct2);
                            }
                        }
                    }
                }
            }
        } else {
            KV = KV(list);
        }
        IMusicListPlayerController.DefaultImpls.updatePlaylist$default(iMusicListPlayerController2, KV, C2189241AfP.LJII, null, null, null, 28, null);
    }

    @Override // X.AbstractC19287710Rc
    public final void wV(int i, int i2) {
        WeakReference<DuxPopover> weakReference;
        DuxPopover duxPopover;
        String uid;
        final RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        View view;
        Integer showMusicianCardInSidebar;
        if (this.g) {
            if (i2 == 0) {
                final OriginMusicAdapter originMusicAdapter = this.E;
                WeakReference<DuxPopover> weakReference2 = null;
                if (originMusicAdapter != null) {
                    final User user = this.R;
                    DspBaseHelper.LJIIJ().LIZIZ();
                    final String str = "key_musician_center_toast_shown";
                    Keva keva = (Keva) originMusicAdapter.A.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("key_musician_center_toast_shown");
                    sb.append(' ');
                    if (user == null || (uid = user.getUid()) == null) {
                        uid = "guest";
                    }
                    sb.append(uid);
                    boolean z = false;
                    if (!keva.getBoolean(StringBuilderCache.release(sb), false)) {
                        RecyclerView recyclerView = originMusicAdapter.x;
                        if (recyclerView != null) {
                            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(0);
                        } else {
                            viewHolderFindViewHolderForAdapterPosition = null;
                        }
                        boolean z2 = viewHolderFindViewHolderForAdapterPosition instanceof C2199391Avm;
                        ProfileCardEntryServiceManger.LJFF().getClass();
                        boolean zLJII = ProfileCardEntryServiceManger.LJII(43, user);
                        if (user != null && (showMusicianCardInSidebar = user.getShowMusicianCardInSidebar()) != null && showMusicianCardInSidebar.intValue() == 1) {
                            z = true;
                        }
                        ProfileCardEntryServiceManger.LJFF().getClass();
                        boolean zLJIIIIZZ = ProfileCardEntryServiceManger.LJIIIIZZ(43, user);
                        if (z2 && zLJII && z && !zLJIIIIZZ) {
                            FragmentActivity activity = getActivity();
                            if ((activity instanceof Activity) && activity != null) {
                                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                                builder.setUseDefaultView(true);
                                builder.setNeedArrow(true);
                                builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f0601d2));
                                builder.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f0601ad);
                                String strLIZ = DspMusicSettings.LJIIJ().LJI().LIZ();
                                if (strLIZ == null) {
                                    strLIZ = "该入口已迁移至“侧边栏-音乐人中心”访问";
                                }
                                builder.setBubbleText(strLIZ);
                                builder.LJJIJIIJI = UIUtils.dip2Px(8.0f);
                                builder.setAutoDismissDelayMillis(5000L);
                                builder.setYOffset(7);
                                final DuxPopover duxPopoverBuild = builder.build();
                                if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Uj2
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            String uid2;
                                            String uid3;
                                            duxPopoverBuild.show(viewHolderFindViewHolderForAdapterPosition.itemView, 80, true);
                                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                            eventMapBuilderNewBuilder.appendParam("page", "move_to_sider_profile_toast");
                                            User user2 = user;
                                            if (user2 != null) {
                                                uid2 = user2.getUid();
                                            } else {
                                                uid2 = null;
                                            }
                                            eventMapBuilderNewBuilder.appendParam("user_id", uid2);
                                            TrackerAttributionWrapper.mobClickHelperOnEventV3("musician_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.adapter.OriginMusicAdapter", "com.ss.android.ugc.aweme.music.adapter.OriginMusicAdapter$tryShowMusicianCenterToast$1$1", "run", "()V", "0");
                                            Keva keva2 = (Keva) originMusicAdapter.A.getValue();
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(str);
                                            sb2.append(' ');
                                            User user3 = user;
                                            if (user3 == null || (uid3 = user3.getUid()) == null) {
                                                uid3 = "guest";
                                            }
                                            sb2.append(uid3);
                                            keva2.storeBoolean(sb2.toString(), true);
                                        }
                                    });
                                }
                                weakReference2 = new WeakReference<>(duxPopoverBuild);
                            }
                        }
                    }
                }
                this.Q = weakReference2;
                return;
            }
            if (i != 0 || (weakReference = this.Q) == null || (duxPopover = weakReference.get()) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    @Override // X.InterfaceC1350070l7y
    public final void XQ(C2199591Aw6 viewHolder, MusicModel musicModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        boolean zVV = VV(musicModel);
        boolean zHV = HV();
        boolean z = true;
        if (MV() != null && zVV && zHV) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1338700kpd c1338700kpd = new C1338700kpd("musician_personal_homepage");
            c1338700kpd.LJI("musician_personal_homepage");
            Bundle bundle = c1338700kpd.LIZ;
            Context context = getContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://music/detail/");
            sb.append(musicModel.getMusicId());
            C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
            c1b0h.LIZIZ("process_id", string);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, c1b0h.LIZJ());
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open(10086);
            C2198091Atg c2198091AtgPV = PV();
            JSONObject jSONObject = this.l;
            c2198091AtgPV.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage_list");
            eventMapBuilderNewBuilder.appendParam("group_id", "");
            eventMapBuilderNewBuilder.appendParam("music_id", musicModel.getMusicId());
            eventMapBuilderNewBuilder.appendParam("previous_page", c2198091AtgPV.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("process_id", string);
            eventMapBuilderNewBuilder.appendParam("enter_method", "personal_list");
            ProfileMobEvent.LIZJ(ProfileMobEvent.Name.enter_music_detail, eventMapBuilderNewBuilder.builder(), jSONObject);
            PV().getClass();
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("song_cover");
            mobClickObtain.setLabelName("personal_homepage_list");
            mobClickObtain.setValue(musicModel.getMusicId());
            MobClickHelper.onEvent(mobClickObtain);
            C1349360l6p.LIZ();
            C1349350l6o.LJI(true, musicModel, new C960430azW(null, 3));
            return;
        }
        PV().getClass();
        C2198091Atg.LIZIZ(musicModel);
        C1349360l6p.LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("activity_is_null:");
        if (MV() != null) {
            z = false;
        }
        sb2.append(z);
        sb2.append(" music_is_usable:");
        sb2.append(zVV);
        sb2.append(" network: ");
        sb2.append(zHV);
        sb2.append(' ');
        C1349350l6o.LJI(false, musicModel, new C960430azW(StringBuilderCache.release(sb2), 2));
    }

    @Override // X.InterfaceC1350070l7y
    public final void wp(final C2199591Aw6 viewHolder, final MusicModel musicModel) {
        final String str;
        final MusicModel.CollectionType collectionType;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        boolean zVV = VV(musicModel);
        boolean zHV = HV();
        MusicModel.CollectionType collectionType2 = MusicModel.CollectionType.COLLECTED;
        if (collectionType2 == musicModel.getCollectionType()) {
            str = "uncollect";
        } else {
            str = "collect";
        }
        boolean z = true;
        if (MV() != null && zVV && zHV) {
            if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(getActivity(), "personal_homepage_list", "personal_list", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Avs
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        this.a.wp(viewHolder, musicModel);
                    }
                });
                return;
            }
            viewHolder.u = !viewHolder.u;
            viewHolder.i.LJI();
            MusicModel.CollectionType collectionType3 = musicModel.getCollectionType();
            Intrinsics.checkNotNullExpressionValue(collectionType3, "getCollectionType(...)");
            if (collectionType2 == collectionType3) {
                collectionType = MusicModel.CollectionType.NOT_COLLECTED;
            } else {
                collectionType = collectionType2;
            }
            CollectActionPresenter collectActionPresenter = this.H;
            if (collectActionPresenter == null) {
                C1349360l6p.LIZ();
                C1349350l6o.LIZLLL(str, false, musicModel, new C960430azW("mUserCollectMusicPresenter is released", 2));
                return;
            }
            collectActionPresenter.LJJ(new InterfaceC1341470ku6() { // from class: X.0l4y
                @Override // X.InterfaceC1341470ku6
                public final void onCollectFailed(Exception exc) {
                    C2199591Aw6 c2199591Aw6 = viewHolder;
                    c2199591Aw6.u = !c2199591Aw6.u;
                    c2199591Aw6.i.LJI();
                    C1349360l6p.LIZ();
                    C1349350l6o.LIZLLL(str, false, musicModel, new C960430azW("collect request exception", 2));
                    CrashlyticsWrapper.logException(exc);
                }

                @Override // X.InterfaceC1341470ku6
                public final void onCollectSuccess(BaseResponse baseResponse) {
                    int i;
                    OriginalMusicNewStyleModel model;
                    musicModel.setCollectionType(collectionType);
                    BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter = this.I;
                    int i2 = 0;
                    if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null) {
                        String musicId = musicModel.getMusicId();
                        Intrinsics.checkNotNullExpressionValue(musicId, "getMusicId(...)");
                        model.LJIIZILJ(musicId, collectionType, false);
                    }
                    MusicModel.CollectionType collectionType4 = collectionType;
                    MusicModel.CollectionType collectionType5 = MusicModel.CollectionType.COLLECTED;
                    if (collectionType4 == collectionType5) {
                        i2 = 1;
                    }
                    C1335550kkY c1335550kkY = new C1335550kkY(i2, musicModel);
                    c1335550kkY.LIZJ = this.SV();
                    EventBusWrapper.post(c1335550kkY);
                    Context contextRequireContext = this.requireContext();
                    if (collectionType == collectionType5) {
                        i = R.string.__res_0x7f1115c4;
                    } else {
                        i = R.string.__res_0x7f110fa2;
                    }
                    DmtToast.makePositiveToast(contextRequireContext, i).show();
                    C1349360l6p.LIZ();
                    C1349350l6o.LIZLLL(str, true, musicModel, new C960430azW(null, 3));
                }
            });
            String str2 = "personal_homepage";
            if (collectionType2 == collectionType) {
                collectActionPresenter.sendRequest(1, musicModel.getMusicId(), 1);
                C2198091Atg c2198091AtgPV = PV();
                JSONObject jSONObject = this.l;
                if (!this.q) {
                    str2 = "musician_personal_homepage";
                }
                UV();
                c2198091AtgPV.LIZJ(musicModel, jSONObject, str2);
                return;
            }
            collectActionPresenter.sendRequest(1, musicModel.getMusicId(), 0);
            C2198091Atg c2198091AtgPV2 = PV();
            if (!this.q) {
                str2 = "musician_personal_homepage";
            }
            UV();
            c2198091AtgPV2.LIZ(str2, musicModel);
            return;
        }
        C1349360l6p.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activity_is_null:");
        if (MV() != null) {
            z = false;
        }
        sb.append(z);
        sb.append(" music_is_usable:");
        sb.append(zVV);
        sb.append(" network: ");
        sb.append(zHV);
        sb.append(' ');
        C1349350l6o.LIZLLL(str, false, musicModel, new C960430azW(StringBuilderCache.release(sb), 2));
    }

    @Override // X.C1DQU
    public final void LLLLLIL(final String str, final MusicBuzModel musicBuzModel, final String str2) {
        final FragmentActivity fragmentActivityMV = MV();
        if (fragmentActivityMV == null) {
            C1349360l6p.LIZ();
            C1349350l6o.LJIILIIL(false, musicBuzModel, new C960430azW("data load arrived but activity is null", 2));
        } else if (musicBuzModel != null && musicBuzModel.getMusic() != null) {
            IExternalService.Companion.loadPluginWithDouyinOS().then(new Function1<LoadPluginScope, Unit>() { // from class: com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment$onMusicDownloadSuccess$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LoadPluginScope loadPluginScope) {
                    LoadPluginScope then = loadPluginScope;
                    Intrinsics.checkNotNullParameter(then, "$this$then");
                    IExternalService iExternalService = (IExternalService) then.getService(IExternalService.class);
                    final OriginMusicListNewStyleFragment originMusicListNewStyleFragment = this.this$0;
                    final MusicBuzModel musicBuzModel2 = musicBuzModel;
                    final String str3 = str;
                    final Activity activity = fragmentActivityMV;
                    final String str4 = str2;
                    iExternalService.asyncService("OriginMusic", new SimpleServiceLoadCallback() { // from class: X.0kyX
                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        public final void onLoad(AsyncAVService service, long j) {
                            String str5;
                            Intrinsics.checkNotNullParameter(service, "service");
                            IExternalService.Companion companion = IExternalService.Companion;
                            if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).configService().shortVideoConfig().isRecording() && originMusicListNewStyleFragment.getActivity() != null) {
                                C1349360l6p.LIZ();
                                C1349350l6o.LJIILIIL(false, musicBuzModel2, new C960430azW("data is right but now the user is recording", 2));
                                musicBuzModel2.setLocalPath(str3);
                                IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().addMusic(musicBuzModel2.getMusic().convertToMusicModel());
                                Intent intent = new Intent();
                                MusicPassThroughResult musicPassThroughResult = new MusicPassThroughResult();
                                musicPassThroughResult.setSelectMusic(musicBuzModel2);
                                intent.putExtra(MusicPassThroughResult.class.getName(), musicPassThroughResult);
                                FragmentActivity activity2 = originMusicListNewStyleFragment.getActivity();
                                Intrinsics.checkNotNull(activity2);
                                activity2.setResult(-1, intent);
                                FragmentActivity activity3 = originMusicListNewStyleFragment.getActivity();
                                Intrinsics.checkNotNull(activity3);
                                activity3.finish();
                                return;
                            }
                            C1349360l6p.LIZ();
                            C1349350l6o.LJIILIIL(true, musicBuzModel2, new C960430azW(null, 3));
                            IRecordService iRecordServiceRecordService = service.uiService().recordService();
                            Activity activity4 = activity;
                            RecordConfig.Builder builder = new RecordConfig.Builder();
                            String str6 = str4;
                            String str7 = "";
                            if (str6 == null) {
                                str6 = "";
                            }
                            builder.musicOrigin(str6);
                            String str8 = str3;
                            if (str8 != null) {
                                str7 = str8;
                            }
                            builder.musicPath(str7);
                            builder.shootWay("musician_personal_homepage");
                            if (!originMusicListNewStyleFragment.q) {
                                str5 = "musician_personal_homepage";
                            } else {
                                str5 = "personal_homepage";
                            }
                            builder.enterFrom(str5);
                            builder.musicOrigin("musician_personal_homepage");
                            builder.enterMethod("click_music_publish");
                            RecordConfig recordConfigBuild = builder.build();
                            MusicModel musicModelConvertToMusicModel = musicBuzModel2.getMusic().convertToMusicModel();
                            Intrinsics.checkNotNullExpressionValue(musicModelConvertToMusicModel, "convertToMusicModel(...)");
                            iRecordServiceRecordService.startRecord(activity4, recordConfigBuild, musicModelConvertToMusicModel, true);
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
        } else {
            C1349360l6p.LIZ();
            C1349350l6o.LJIILIIL(false, musicBuzModel, new C960430azW("the music in data is null", 2));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2b83, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.z = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ggv);
        this.A = (FpsRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wrk);
        this.B = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uje);
        this.C = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zaq);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f3, code lost:
    
        return true;
     */
    @Override // X.InterfaceC2195991AqI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean rq0(final int r15, final java.lang.String r16, final java.lang.ref.WeakReference r17) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment.rq0(int, java.lang.String, java.lang.ref.WeakReference):boolean");
    }

    @Override // X.InterfaceC1350070l7y
    public final void Js(C2199591Aw6 viewHolder, MusicModel musicModel, MusicChartRankInfo rankInfo) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(rankInfo, "rankInfo");
        boolean zVV = VV(musicModel);
        boolean zHV = HV();
        boolean z = true;
        if (MV() != null && zVV && zHV) {
            String rankDetailUrl = rankInfo.getRankDetailUrl();
            if (rankDetailUrl == null) {
                rankDetailUrl = "";
            }
            if (Intrinsics.areEqual(Uri.parse(rankDetailUrl).getAuthority(), "webview")) {
                String rankDetailUrl2 = rankInfo.getRankDetailUrl();
                if (rankDetailUrl2 == null) {
                    rankDetailUrl2 = "";
                }
                C029F c029fLIZ = C029G.LIZ(rankDetailUrl2);
                String strValueOf = String.valueOf(MusicRankExperiment.LIZ());
                Intrinsics.checkNotNullExpressionValue(strValueOf, "valueOf(...)");
                c029fLIZ.LIZ("uiAbTest", strValueOf);
                c029fLIZ.LIZ("previous_page", "musician_personal_homepage");
                String musicId = musicModel.getMusicId();
                Intrinsics.checkNotNullExpressionValue(musicId, "getMusicId(...)");
                c029fLIZ.LIZ("music_id", musicId);
                c029fLIZ.LIZ("order", String.valueOf(rankInfo.getRankNum()));
                C029H.LIZ(TiktokSkinHelper.isNightMode(), c029fLIZ);
                C2249061Cth.LIZLLL();
                C2249061Cth.LJFF.LJIIIZ(c029fLIZ.LIZIZ().toString());
            } else {
                String rankDetailUrl3 = rankInfo.getRankDetailUrl();
                if (rankDetailUrl3 == null) {
                    rankDetailUrl3 = "";
                }
                C0YS8 c0ys8LIZ = C0YS9.LIZ(rankDetailUrl3);
                String strValueOf2 = String.valueOf(MusicRankExperiment.LIZ());
                Intrinsics.checkNotNullExpressionValue(strValueOf2, "valueOf(...)");
                c0ys8LIZ.LIZ("uiAbTest", strValueOf2);
                c0ys8LIZ.LIZ("previous_page", "musician_personal_homepage");
                String musicId2 = musicModel.getMusicId();
                Intrinsics.checkNotNullExpressionValue(musicId2, "getMusicId(...)");
                c0ys8LIZ.LIZ("music_id", musicId2);
                c0ys8LIZ.LIZ("order", String.valueOf(rankInfo.getRankNum()));
                String string = c0ys8LIZ.LIZIZ().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C2249061Cth.LIZLLL();
                C2249061Cth.LJFF.LJIIIZ(string);
            }
            C2198091Atg c2198091AtgPV = PV();
            String musicAuthorId = this.f11372m;
            c2198091AtgPV.getClass();
            Intrinsics.checkNotNullParameter(musicAuthorId, "musicAuthorId");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("music_id", musicModel.getMusicId());
            eventMapBuilderNewBuilder.appendParam("music_author_id", musicAuthorId);
            eventMapBuilderNewBuilder.appendParam("page", c2198091AtgPV.LIZ);
            eventMapBuilderNewBuilder.appendParam("chart_id", rankInfo.getRankId());
            eventMapBuilderNewBuilder.appendParam("order", rankInfo.getRankNum() + "");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_music_list_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "logClickMusicListEntrance", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/shortvideo/model/MusicModel;Lcom/ss/android/ugc/aweme/music/model/MusicChartRankInfo;)V", "0");
            C1349360l6p.LIZ();
            C1349350l6o.LJFF(true, musicModel, new C960430azW(null, 3));
            return;
        }
        C1349360l6p.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activity_is_null:");
        if (MV() != null) {
            z = false;
        }
        sb.append(z);
        sb.append(" music_is_usable:");
        sb.append(zVV);
        sb.append(" network: ");
        sb.append(zHV);
        sb.append(' ');
        C1349350l6o.LJFF(false, musicModel, new C960430azW(StringBuilderCache.release(sb), 2));
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        String nickname;
        String uid;
        String secUid;
        OriginalMusician originalMusician;
        int showMusicianCard;
        String uid2;
        String uid3;
        String secUid2;
        int showMusicianCard2;
        String nickname2;
        boolean z2;
        String uniqueId;
        boolean z3;
        String uid4;
        String uid5;
        String secUid3;
        int showMusicianCard3;
        Intrinsics.checkNotNullParameter(data, "data");
        OriginMusicListNewStyleFragment originMusicListNewStyleFragment = this;
        super.vV(data, z, i);
        int showMusicianCard4 = 0;
        String uniqueId2 = null;
        OriginalMusician originalMusician2 = null;
        OriginalMusician originalMusician3 = null;
        OriginalMusician originalMusician4 = null;
        String str = "";
        if (i != 3) {
            if (i == 15) {
                User user = data.LIZIZ;
                if (user == null || (nickname2 = user.getNickname()) == null) {
                    nickname2 = "";
                }
                originMusicListNewStyleFragment.o = nickname2;
                if (data.LIZ) {
                    if (z) {
                        User user2 = data.LIZIZ;
                        if (user2 == null || (uid5 = user2.getUid()) == null) {
                            uid5 = "";
                        }
                        User user3 = data.LIZIZ;
                        if (user3 == null || (secUid3 = user3.getSecUid()) == null) {
                            secUid3 = "";
                        }
                        JSONObject jSONObject = data.LJIIIZ;
                        User user4 = data.LIZIZ;
                        if (user4 != null) {
                            originalMusician2 = user4.getOriginalMusician();
                        }
                        User user5 = data.LIZIZ;
                        if (user5 != null) {
                            showMusicianCard3 = user5.getShowMusicianCard();
                        } else {
                            showMusicianCard3 = 0;
                        }
                        z3 = true;
                        C2199401Avn.LIZ(originMusicListNewStyleFragment, uid5, secUid3, true, jSONObject, originalMusician2, showMusicianCard3);
                    } else {
                        z3 = true;
                    }
                    originMusicListNewStyleFragment.w = z3;
                    User user6 = data.LIZIZ;
                    if (user6 != null) {
                        originMusicListNewStyleFragment.R = user6;
                    }
                    Object obj = data.LJIJ;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.widget.scrollablelayout.IProfileScrollWrapper");
                    C10UV scrollableLayout = (C10UV) obj;
                    Intrinsics.checkNotNullParameter(scrollableLayout, "scrollableLayout");
                    originMusicListNewStyleFragment.G = scrollableLayout;
                    User user7 = data.LIZIZ;
                    if (user7 != null && (uid4 = user7.getUid()) != null) {
                        str = uid4;
                    }
                    originMusicListNewStyleFragment.f11372m = str;
                    originMusicListNewStyleFragment.aW();
                    originMusicListNewStyleFragment.WV(false);
                    originMusicListNewStyleFragment.c = data.LJ;
                    originMusicListNewStyleFragment.d = data.LIZLLL;
                    return;
                }
                if (z) {
                    JSONObject jSONObject2 = data.LJIIIZ;
                    User user8 = data.LIZIZ;
                    if (user8 != null) {
                        originalMusician3 = user8.getOriginalMusician();
                    }
                    User user9 = data.LIZIZ;
                    if (user9 != null) {
                        showMusicianCard4 = user9.getShowMusicianCard();
                    }
                    z2 = true;
                    originMusicListNewStyleFragment = originMusicListNewStyleFragment;
                    C2199401Avn.LIZ(originMusicListNewStyleFragment, "", "", false, jSONObject2, originalMusician3, showMusicianCard4);
                    String str2 = data.LJIILIIL;
                    originMusicListNewStyleFragment.e = str2;
                    C2198091Atg c2198091AtgPV = originMusicListNewStyleFragment.PV();
                    c2198091AtgPV.getClass();
                    if (str2 == null) {
                        str2 = "";
                    }
                    c2198091AtgPV.LIZIZ = str2;
                    originMusicListNewStyleFragment.d = data.LIZLLL;
                    User user10 = data.LIZIZ;
                    if (user10 == null || (uniqueId = user10.getUniqueId()) == null) {
                        uniqueId = "";
                    }
                    if (TextUtils.isEmpty(uniqueId)) {
                        User user11 = data.LIZIZ;
                        if (user11 != null) {
                            user11.getShortId();
                        }
                    } else {
                        User user12 = data.LIZIZ;
                        if (user12 == null || user12.getUniqueId() != null) {
                        }
                    }
                    Object obj2 = data.LJIJ;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.widget.scrollablelayout.IProfileScrollWrapper");
                    C10UV scrollableLayout2 = (C10UV) obj2;
                    Intrinsics.checkNotNullParameter(scrollableLayout2, "scrollableLayout");
                    originMusicListNewStyleFragment.G = scrollableLayout2;
                } else {
                    z2 = true;
                }
                originMusicListNewStyleFragment.w = z2;
                User user13 = data.LIZIZ;
                if (user13 == null) {
                    return;
                }
                originMusicListNewStyleFragment.R = user13;
                return;
            }
            return;
        }
        Object obj3 = data.LJIJ;
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.widget.scrollablelayout.IProfileScrollWrapper");
        C10UV scrollableLayout3 = (C10UV) obj3;
        Intrinsics.checkNotNullParameter(scrollableLayout3, "scrollableLayout");
        originMusicListNewStyleFragment.G = scrollableLayout3;
        originMusicListNewStyleFragment.d = data.LIZLLL;
        User user14 = data.LIZIZ;
        if (user14 != null) {
            originMusicListNewStyleFragment.R = user14;
        }
        User user15 = data.LIZIZ;
        if (user15 == null || (nickname = user15.getNickname()) == null) {
            nickname = "";
        }
        originMusicListNewStyleFragment.o = nickname;
        if (data.LIZ) {
            if (z) {
                User user16 = data.LIZIZ;
                if (user16 == null || (uid3 = user16.getUid()) == null) {
                    uid3 = "";
                }
                User user17 = data.LIZIZ;
                if (user17 == null || (secUid2 = user17.getSecUid()) == null) {
                    secUid2 = "";
                }
                JSONObject jSONObject3 = data.LJIIIZ;
                User user18 = data.LIZIZ;
                if (user18 != null) {
                    originalMusician4 = user18.getOriginalMusician();
                }
                User user19 = data.LIZIZ;
                if (user19 != null) {
                    showMusicianCard2 = user19.getShowMusicianCard();
                } else {
                    showMusicianCard2 = 0;
                }
                C2199401Avn.LIZ(originMusicListNewStyleFragment, uid3, secUid2, true, jSONObject3, originalMusician4, showMusicianCard2);
            }
            User user20 = data.LIZIZ;
            if (user20 != null && (uid2 = user20.getUid()) != null) {
                str = uid2;
            }
            originMusicListNewStyleFragment.f11372m = str;
            originMusicListNewStyleFragment.aW();
            originMusicListNewStyleFragment.WV(false);
            originMusicListNewStyleFragment.c = data.LJ;
            originMusicListNewStyleFragment.d = data.LIZLLL;
            return;
        }
        if (!z) {
            return;
        }
        User user21 = data.LIZIZ;
        if (user21 == null || (uid = user21.getUid()) == null) {
            uid = "";
        }
        User user22 = data.LIZIZ;
        if (user22 == null || (secUid = user22.getSecUid()) == null) {
            secUid = "";
        }
        JSONObject jSONObject4 = data.LJIIIZ;
        User user23 = data.LIZIZ;
        if (user23 != null) {
            originalMusician = user23.getOriginalMusician();
        } else {
            originalMusician = null;
        }
        User user24 = data.LIZIZ;
        if (user24 != null) {
            showMusicianCard = user24.getShowMusicianCard();
        } else {
            showMusicianCard = 0;
        }
        C2199401Avn.LIZ(originMusicListNewStyleFragment, uid, secUid, false, jSONObject4, originalMusician, showMusicianCard);
        String str3 = data.LJIIJJI;
        originMusicListNewStyleFragment.e = str3;
        C2198091Atg c2198091AtgPV2 = originMusicListNewStyleFragment.PV();
        c2198091AtgPV2.getClass();
        if (str3 == null) {
            str3 = "";
        }
        c2198091AtgPV2.LIZIZ = str3;
        User user25 = data.LIZIZ;
        if (user25 != null) {
            uniqueId2 = user25.getUniqueId();
        }
        if (TextUtils.isEmpty(uniqueId2)) {
            User user26 = data.LIZIZ;
            if (user26 == null || user26.getShortId() != null) {
                return;
            } else {
                return;
            }
        }
        User user27 = data.LIZIZ;
        if (user27 == null || user27.getUniqueId() != null) {
        }
    }

    @Override // X.InterfaceC1350070l7y
    public final void Ub(C2199591Aw6 viewHolder, MusicModel musicModel, boolean z) {
        int iLLLLZ;
        FragmentActivity fragmentActivityMV;
        OriginMusicAdapter originMusicAdapter;
        ArrayList<Object> arrayList;
        MDMusic music;
        String uid;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        MDMediaStruct next;
        IMusicListPlayerController iMusicListPlayerController;
        String mid;
        IMusicListPlayerController iMusicListPlayerController2;
        OriginalMusicNewStyleModel model;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        boolean zVV = VV(musicModel);
        boolean zHV = HV();
        boolean z2 = true;
        if (MV() != null && zVV && zHV && !this.x) {
            if (!this.s) {
                IV(musicModel);
                C1349360l6p.LIZ();
                C1349350l6o.LJIIJ(false, musicModel, z, new C960430azW("can_not_play_preview", 2));
                return;
            }
            BaseListPresenter<OriginalMusicNewStyleModel> baseListPresenter = this.I;
            if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null) {
                model.LJIL(viewHolder.s);
            }
            List<MDMediaStruct> listRV = RV();
            if (listRV != null && (iMusicListPlayerController2 = this.L) != null) {
                IMusicListPlayerController.DefaultImpls.updatePlaylist$default(iMusicListPlayerController2, listRV, C2189241AfP.LJII, null, null, null, 28, null);
            }
            OriginMusicAdapter originMusicAdapter2 = this.E;
            if (originMusicAdapter2 != null) {
                iLLLLZ = originMusicAdapter2.LLLLZ(this.f11373t);
            } else {
                iLLLLZ = -1;
            }
            int adapterPosition = viewHolder.getAdapterPosition();
            if (iLLLLZ != adapterPosition) {
                List<MDMediaStruct> listRV2 = RV();
                if (listRV2 != null) {
                    Iterator<MDMediaStruct> it = listRV2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            MDMusic music2 = next.getMusic();
                            if (music2 != null) {
                                mid = music2.getMid();
                            } else {
                                mid = null;
                            }
                            if (Intrinsics.areEqual(mid, musicModel.getMusicId())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    MDMediaStruct mDMediaStruct = next;
                    if (mDMediaStruct != null && (iMusicListPlayerController = this.L) != null) {
                        iMusicListPlayerController.LJIILJJIL(mDMediaStruct);
                    }
                }
                OriginMusicAdapter originMusicAdapter3 = this.E;
                if (originMusicAdapter3 != null) {
                    RecyclerView recyclerView = originMusicAdapter3.x;
                    if (recyclerView != null) {
                        viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(adapterPosition);
                    } else {
                        viewHolderFindViewHolderForAdapterPosition = null;
                    }
                    if (viewHolderFindViewHolderForAdapterPosition instanceof C2199591Aw6) {
                        C2199591Aw6 c2199591Aw6 = (C2199591Aw6) viewHolderFindViewHolderForAdapterPosition;
                        c2199591Aw6.j.setVisibility(0);
                        c2199591Aw6.e.setVisibility(8);
                        c2199591Aw6.p.setVisibility(8);
                    }
                }
                IMusicBottomPanelViewController iMusicBottomPanelViewController = this.F;
                if (iMusicBottomPanelViewController != null) {
                    iMusicBottomPanelViewController.prepare();
                }
                C2198091Atg c2198091AtgPV = PV();
                User user = this.R;
                JSONObject jSONObject = this.l;
                c2198091AtgPV.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage_list");
                eventMapBuilderNewBuilder.appendParam("previous_page", c2198091AtgPV.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("music_id", musicModel.getMusicId());
                eventMapBuilderNewBuilder.appendParam("enter_method", "personal_list");
                eventMapBuilderNewBuilder.appendParam("is_vs", C928760aAR.LIZIZ(user) ? 1 : 0);
                if (C928760aAR.LIZIZ(user)) {
                    if (user == null || (uid = user.getUid()) == null) {
                        uid = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                }
                ProfileMobEvent.LIZJ(ProfileMobEvent.Name.play_music, eventMapBuilderNewBuilder.builder(), jSONObject);
                if (!this.v && (fragmentActivityMV = MV()) != null && (originMusicAdapter = this.E) != null && (arrayList = originMusicAdapter.y) != null) {
                    Iterator<Object> it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if ((next2 instanceof MDMediaStruct) && (music = ((MDMediaStruct) next2).getMusic()) != null && !music.isCanBackgroundPlay()) {
                            if (next2 != null) {
                                DmtDialog.Builder builder = new DmtDialog.Builder(fragmentActivityMV);
                                builder.setTitle(fragmentActivityMV.getString(R.string.__res_0x7f11b8ad));
                                builder.setMessage(fragmentActivityMV.getString(R.string.__res_0x7f111f34));
                                builder.setPositiveButton(fragmentActivityMV.getString(R.string.__res_0x7f1137aa), new DialogInterface.OnClickListener() { // from class: X.1Aw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        dialogInterface.dismiss();
                                    }
                                });
                                builder.create().showDmtDialog().setCancelable(false);
                                this.v = true;
                            }
                        }
                    }
                }
            } else {
                IMusicBottomPanelViewController iMusicBottomPanelViewController2 = this.F;
                if (iMusicBottomPanelViewController2 != null) {
                    iMusicBottomPanelViewController2.show();
                }
                IMusicListPlayerController iMusicListPlayerController3 = this.L;
                if (iMusicListPlayerController3 != null && iMusicListPlayerController3.LJIILLIIL()) {
                    IMusicListPlayerController iMusicListPlayerController4 = this.L;
                    if (iMusicListPlayerController4 != null) {
                        iMusicListPlayerController4.pause();
                    }
                } else {
                    IMusicListPlayerController iMusicListPlayerController5 = this.L;
                    if (iMusicListPlayerController5 != null) {
                        iMusicListPlayerController5.resume();
                    }
                }
            }
            C1349360l6p.LIZ();
            C1349350l6o.LJIIJ(true, musicModel, z, new C960430azW(null, 3));
            return;
        }
        C1349360l6p.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activity_is_null:");
        if (MV() != null) {
            z2 = false;
        }
        sb.append(z2);
        sb.append(" music_is_usable:");
        sb.append(zVV);
        sb.append(" network: ");
        sb.append(zHV);
        sb.append("  isInDspPage: ");
        sb.append(this.x);
        C1349350l6o.LJIIJ(false, musicModel, z, new C960430azW(StringBuilderCache.release(sb), 2));
    }
}
