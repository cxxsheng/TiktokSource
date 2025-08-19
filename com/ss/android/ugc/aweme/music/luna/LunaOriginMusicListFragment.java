package com.ss.android.ugc.aweme.music.luna;

import X.AbstractC19287710Rc;
import X.AnonymousClass0593;
import X.C08KD;
import X.C0XH9;
import X.C10RI;
import X.C1312704yA;
import X.C1316470kFm;
import X.C1337660knx;
import X.C1349350l6o;
import X.C1349360l6p;
import X.C1349910l7i;
import X.C1349920l7j;
import X.C1349950l7m;
import X.C19288310Ri;
import X.C19348710g6;
import X.C21642619gD;
import X.C2181321AIl;
import X.C2189241AfP;
import X.C2193291Alw;
import X.C2194581Ao1;
import X.C2198091Atg;
import X.C2198181Atp;
import X.C2199361Avj;
import X.C2199391Avm;
import X.C2199481Avv;
import X.C960430azW;
import X.InterfaceC1349930l7k;
import X.InterfaceC1512505pI;
import X.InterfaceC2188361Adz;
import X.InterfaceC2195491ApU;
import X.InterfaceC2195991AqI;
import X.InterfaceC2199311Ave;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.miniluna.idl.media.MediaResourceType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.music.OriginalMusician;
import com.ss.android.ugc.aweme.music.luna.LunaOriginalMusicModel;
import com.ss.android.ugc.aweme.music.model.MusicCardData;
import com.ss.android.ugc.aweme.music.model.MusicPerformanceResponse;
import com.ss.android.ugc.aweme.music.model.MusicPerformanceStruct;
import com.ss.android.ugc.aweme.music.model.PerformanceInfoList;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.musiclist.PlaybackStatus;
import com.ss.android.ugc.aweme.musiclist.player.MusicServicePlayerControllerProvider;
import com.ss.android.ugc.aweme.musiclist.player.playerservice.MusicPlayerServiceController;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.cardentry.ProfileCardEntryServiceManger;
import com.ss.android.ugc.aweme.profile.model.GeneralPermission;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS36S0310000_46;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class LunaOriginMusicListFragment extends AbstractC19287710Rc implements C0XH9<Track>, AnonymousClass0593, InterfaceC2195491ApU, InterfaceC1512505pI, InterfaceC2188361Adz, InterfaceC2195991AqI {
    public static final /* synthetic */ int M = 0;
    public int D;
    public boolean E;
    public User G;
    public boolean H;
    public boolean I;
    public volatile boolean L;
    public FpsRecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f11375m;
    public ViewStub n;
    public View o;
    public WeakReference<DuxPopover> p;
    public DuxPopupNotice q;
    public C2199361Avj r;
    public BaseListPresenter<LunaOriginalMusicModel> s;

    /* renamed from: t, reason: collision with root package name */
    public IMusicListPlayerController f11376t;
    public C1349920l7j u;
    public final Lazy v = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS344S0000000_46.get$arr$(495));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(496));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(497));
    public final Lazy y = LazyKt__LazyJVMKt.lazy((LunaOriginMusicListFragment$dspKeva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.music.luna.LunaOriginMusicListFragment$dspKeva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(AppContextManager.INSTANCE.getApplicationContext(), "music_dsp", 0);
        }
    });
    public String z = "";
    public String A = "";
    public String B = "";
    public String C = "";
    public String F = "";

    /* renamed from: J, reason: collision with root package name */
    public boolean f11374J = true;
    public boolean K = true;

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/music/luna/LunaOriginMusicListFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LunaOriginMusicListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC2195491ApU
    public final void onCompletion() {
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Track> list, boolean z) {
    }

    @Override // X.InterfaceC2195491ApU
    public final void onPlaybackState(PlaybackStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // X.InterfaceC2195491ApU
    public final void onPlaybackTimeChanged(long j, long j2) {
    }

    @Override // X.InterfaceC2195491ApU
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2195991AqI
    public final boolean rq0(int i, String str, WeakReference weakReference) {
        return true;
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        return this.l;
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return this.f11374J;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.K = true;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        SV();
        super.onResume();
    }

    @Override // X.C0BGW
    public final void ur() {
        C1349910l7i.LIZ(this.z);
    }

    public final C2198091Atg OV() {
        return (C2198091Atg) this.w.getValue();
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        C2199361Avj c2199361Avj;
        if (isViewValid() && (c2199361Avj = this.r) != null) {
            c2199361Avj.showLoadMoreLoading();
        }
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        if (this.I) {
            DmtStatusView dmtStatusView = this.f11375m;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(4);
            }
            View view = this.o;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        RV(true);
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        C2199361Avj c2199361Avj;
        if (isViewValid() && (c2199361Avj = this.r) != null && c2199361Avj.getItemCount() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        IMusicListPlayerController iMusicListPlayerController = this.f11376t;
        if (iMusicListPlayerController != null) {
            iMusicListPlayerController.stop();
            iMusicListPlayerController.detach();
        }
        this.f11376t = null;
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    @Override // X.C0XH9
    public final void showLoading() {
        if (isViewValid()) {
            View view = this.o;
            if (view != null) {
                view.setVisibility(4);
            }
            DmtStatusView dmtStatusView = this.f11375m;
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean IV() {
        /*
            r2 = this;
            androidx.fragment.app.FragmentActivity r1 = r2.getActivity()
            if (r1 == 0) goto Lc
            boolean r0 = r1.isFinishing()
            if (r0 == 0) goto L12
        Lc:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
        L12:
            boolean r0 = com.ss.android.common.util.NetworkUtils.isNetworkAvailable(r1)
            if (r0 != 0) goto L20
            r0 = 2131845674(0x7f11622a, float:1.9324776E38)
            com.bytedance.dux.toast.DuxToast.showText(r1, r0)
            r0 = 0
            return r0
        L20:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.luna.LunaOriginMusicListFragment.IV():boolean");
    }

    @Override // X.C0BGW
    public final void bf() {
        C1349910l7i.LIZIZ(this.z);
        Context context = getContext();
        if (context == null) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//music/performance_list_detail");
        smartRouteBuildRoute.withParam("user_id", this.z);
        smartRouteBuildRoute.withParam("sec_user_id", this.A);
        smartRouteBuildRoute.withParam("user_nick_name", this.F);
        smartRouteBuildRoute.open();
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        LunaOriginalMusicModel model;
        if (isViewValid()) {
            View view = this.o;
            if (view != null) {
                view.setVisibility(4);
            }
            BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = this.s;
            if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null && model.isHasMore()) {
                loadMore();
                return;
            }
            DmtStatusView dmtStatusView = this.f11375m;
            if (dmtStatusView == null) {
                return;
            }
            dmtStatusView.showEmpty();
        }
    }

    public final void SV() {
        int musicCardStyle;
        OriginalMusician originalMusician;
        MusicCardData musicCardData;
        if (this.K && getUserVisibleHint() && isResumed()) {
            if (this.z.length() == 0) {
                this.K = true;
                return;
            }
            C2198091Atg c2198091AtgOV = OV();
            String str = this.z;
            User user = this.G;
            if (user != null && (originalMusician = user.getOriginalMusician()) != null && (musicCardData = originalMusician.getMusicCardData()) != null) {
                musicCardStyle = musicCardData.getMusicCardStyle();
            } else {
                musicCardStyle = 0;
            }
            c2198091AtgOV.getClass();
            C2198091Atg.LJFF(musicCardStyle, str);
            this.K = false;
        }
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        boolean z;
        LunaOriginalMusicModel model;
        C1349360l6p.LIZ();
        C1349350l6o.LJII("loadmore");
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = this.s;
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
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter2 = this.s;
        if (baseListPresenter2 != null && (model = baseListPresenter2.getModel()) != null && !model.isHasMore()) {
            C1349360l6p.LIZ();
            C1349350l6o.LJIIIIZZ(false, "loadmore", new C960430azW("Not has more. ignore this request", 2));
        } else {
            if (this.B.length() > 0) {
                BaseListPresenter<LunaOriginalMusicModel> baseListPresenter3 = this.s;
                if (baseListPresenter3 != null) {
                    baseListPresenter3.sendRequest(4, this.B);
                    return;
                }
                return;
            }
            C1349360l6p.LIZ();
            C1349350l6o.LJIIIIZZ(false, "loadmore", new C960430azW("uid is null", 2));
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void GV(boolean z) {
        this.I = z;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        onHiddenChanged(!z);
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        C2199361Avj c2199361Avj;
        if (isViewValid() && (c2199361Avj = this.r) != null) {
            c2199361Avj.LLLLLLZZ();
        }
    }

    public static String MV(User user) {
        MusicCardData musicCardData;
        OriginalMusician originalMusician = user.getOriginalMusician();
        if (originalMusician != null && (musicCardData = originalMusician.getMusicCardData()) != null) {
            return musicCardData.getArtistId();
        }
        return null;
    }

    public static String NV(User user) {
        MusicCardData musicCardData;
        OriginalMusician originalMusician = user.getOriginalMusician();
        if (originalMusician != null && (musicCardData = originalMusician.getMusicCardData()) != null) {
            return musicCardData.getArtistName();
        }
        return null;
    }

    @Override // X.AbstractC19287710Rc
    public final boolean BV(User user) {
        GeneralPermission generalPermission;
        this.G = user;
        if (user == null || (generalPermission = user.getGeneralPermission()) == null || generalPermission.getOriginalList() != 1) {
            return false;
        }
        showLoadEmpty();
        return true;
    }

    @Override // X.C0BGW
    public final void jG(MusicPerformanceStruct musicPerformanceStruct) {
        Intrinsics.checkNotNullParameter(musicPerformanceStruct, "musicPerformanceStruct");
        String str = this.z;
        String id = musicPerformanceStruct.getId();
        if (id == null) {
            id = "";
        }
        C1349910l7i.LIZLLL(str, "musician_personal_homepage", id);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(new ALambdaS859S0100000_28(this, 435));
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        if (isViewValid()) {
            this.f11374J = true;
            DmtStatusView dmtStatusView = this.f11375m;
            if (dmtStatusView != null) {
                dmtStatusView.showError();
            }
            FpsRecyclerView fpsRecyclerView = this.l;
            if (fpsRecyclerView != null) {
                fpsRecyclerView.setVisibility(8);
            }
        }
    }

    public final DuxTextView JV(int i) {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return null;
        }
        DuxTextView duxTextView = new DuxTextView(new ContextThemeWrapper(activity, R.style.__res_0x7f120720), null, 0);
        try {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f0616f0));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.lun.lun5", "cstatev", "java/lang/Throwable", ProfileManager.VERSION);
        }
        duxTextView.setText(i);
        return duxTextView;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLZZZZ(int i) {
        User user;
        if (this.g) {
            if (C10RI.LJIILL(this.G)) {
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
        LunaOriginalMusicModel model;
        Intrinsics.checkNotNullParameter(args, "args");
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = this.s;
        if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null && !model.isHasMore()) {
            IMusicListPlayerController iMusicListPlayerController = this.f11376t;
            if (iMusicListPlayerController != null) {
                iMusicListPlayerController.LJFF(CollectionsKt__CollectionsKt.emptyList());
                return;
            }
            return;
        }
        loadMore();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        FpsRecyclerView fpsRecyclerView;
        if (z) {
            if (isViewValid() && this.l != null && (fpsRecyclerView = this.l) != null) {
                this.x.getValue().getClass();
                C2181321AIl.LIZ(fpsRecyclerView, 0);
            }
            this.K = true;
            return;
        }
        SV();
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
            r6.z = r2
            r6.SV()
            r6.RV(r4)
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.luna.LunaOriginMusicListFragment.W(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("user_id", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.z = string;
            String string2 = arguments.getString("sec_user_id", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.A = string2;
            String string3 = arguments.getString("artist_id", "");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            this.B = string3;
            String string4 = arguments.getString("artist_name", "");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            this.C = string4;
            this.E = arguments.getBoolean("is_me", false);
            this.D = arguments.getInt("extra_show_music_card_lynx");
            String string5 = arguments.getString("event_map_json");
            if (string5 != null && string5.length() > 0) {
                try {
                    new JSONObject(string5);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.lun.lun5", "par33json", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // X.InterfaceC2195491ApU
    public final void onCurrentPlayItemChanged(String id) {
        int i;
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter;
        LunaOriginalMusicModel model;
        Intrinsics.checkNotNullParameter(id, "id");
        C2199361Avj c2199361Avj = this.r;
        if (c2199361Avj != null) {
            Iterator<Object> it = c2199361Avj.y.iterator();
            i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                if ((next instanceof Track) && Intrinsics.areEqual(((Track) next).getId(), id)) {
                    break;
                } else {
                    i++;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        C2199361Avj c2199361Avj2 = this.r;
        if (c2199361Avj2 != null && c2199361Avj2.getItemCount() - i <= 3 && (baseListPresenter = this.s) != null && (model = baseListPresenter.getModel()) != null && model.isHasMore()) {
            loadMore();
        }
    }

    public final void RV(boolean z) {
        final LunaOriginalMusicModel model;
        boolean zIsViewValid = isViewValid();
        boolean zIV = IV();
        String str = "refresh";
        if (zIsViewValid && zIV) {
            BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = this.s;
            if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null) {
                final String userId = this.z;
                final String secUserId = this.A;
                Intrinsics.checkNotNullParameter(userId, "userId");
                Intrinsics.checkNotNullParameter(secUserId, "secUserId");
                ThreadPlus.submitRunnable(new Runnable() { // from class: X.0l7Y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MusicPerformanceResponse musicPerformanceResponseLJIIIIZZ = C1337670kny.LIZIZ.LJIIIIZZ(3, userId, secUserId, "0");
                        LunaOriginalMusicModel lunaOriginalMusicModel = model;
                        MutableLiveData<PerformanceInfoList> mutableLiveData = lunaOriginalMusicModel.a;
                        lunaOriginalMusicModel.getClass();
                        mutableLiveData.postValue(new PerformanceInfoList(musicPerformanceResponseLJIIIIZZ.getList(), musicPerformanceResponseLJIIIIZZ.LJJLIIIJLJLI(), musicPerformanceResponseLJIIIIZZ.getHasMore()));
                    }
                });
            }
            if (this.s != null && this.B.length() > 0) {
                BaseListPresenter<LunaOriginalMusicModel> baseListPresenter2 = this.s;
                if (baseListPresenter2 != null) {
                    baseListPresenter2.sendRequest(1, this.B);
                }
                this.f11374J = false;
            }
            if (z) {
                str = "first";
            }
            C1349360l6p.LIZ();
            C1349350l6o.LJII(str);
            return;
        }
        C1349360l6p.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isViewValid: ");
        sb.append(zIsViewValid);
        sb.append(" network: ");
        sb.append(zIV);
        C1349350l6o.LJIIIIZZ(false, "refresh", new C960430azW(StringBuilderCache.release(sb), 2));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMusicCollectToLunaEvent(C21642619gD c21642619gD) {
        String str;
        boolean z;
        LunaOriginalMusicModel model;
        Track track;
        String str2 = null;
        if (c21642619gD != null) {
            str2 = c21642619gD.LIZLLL;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("musician_personal_homepage_");
        sb.append(hashCode());
        if (Intrinsics.areEqual(str2, StringBuilderCache.release(sb)) || c21642619gD == null || (str = c21642619gD.LIZ) == null || !Intrinsics.areEqual(c21642619gD.LIZIZ, NetMediaType.TRACK.getServerValue())) {
            return;
        }
        if (c21642619gD.LIZJ == 1) {
            z = true;
        } else {
            z = false;
        }
        C2199361Avj c2199361Avj = this.r;
        if (c2199361Avj != null) {
            Iterator<Object> it = c2199361Avj.y.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if ((next instanceof Track) && Intrinsics.areEqual(((Track) next).getId(), str)) {
                    if (next != null) {
                        Integer numValueOf = Integer.valueOf(c2199361Avj.y.indexOf(next));
                        if (numValueOf.intValue() >= 0) {
                            int iIntValue = numValueOf.intValue();
                            if ((next instanceof Track) && (track = (Track) next) != null) {
                                track.setCollected(z);
                            }
                            c2199361Avj.notifyItemChanged(iIntValue);
                        }
                    }
                }
            }
        }
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = this.s;
        if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null) {
            model.LJIJJ(str, z);
        }
    }

    @Override // X.C0BGW
    public final void BF(String id, String schema) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(schema, "schema");
        C1316470kFm.LIZ(schema);
        C1349910l7i.LIZJ(this.z, "musician_personal_homepage", id);
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Track> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        if (z) {
            C2199361Avj c2199361Avj = this.r;
            if (c2199361Avj != null) {
                c2199361Avj.resetLoadMoreState();
            }
        } else {
            C2199361Avj c2199361Avj2 = this.r;
            if (c2199361Avj2 != null) {
                c2199361Avj2.LLLLLLLLLL();
            }
        }
        setData("loadmore", list);
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String userId, String secUserId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        this.z = userId;
        this.A = secUserId;
        SV();
    }

    public final void KV(FragmentActivity fragmentActivity, Track track) {
        IDspHelper iDspHelperLJIIJ = DspHelper.LJIIJ();
        String curUserId = AccountProxyService.userService().getCurUserId();
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        String nickname = AccountProxyService.userService().getCurUser().getNickname();
        TabInfo tabInfo = TabInfo.DSP_MY_COLLECTION;
        EnterMiniMethod.Companion.getClass();
        iDspHelperLJIIJ.LIZLLL(fragmentActivity, curUserId, curSecUserId, nickname, tabInfo, null, HV(track, EnterMiniMethod.MUSICIAN_FAV_POP), true, null, MediaResourceType.TRACK, null);
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<Track> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        C1349920l7j c1349920l7j = this.u;
        if (c1349920l7j != null) {
            c1349920l7j.LIZJ.clear();
            c1349920l7j.LIZLLL.clear();
        }
        DmtStatusView dmtStatusView = this.f11375m;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        DmtStatusView dmtStatusView2 = this.f11375m;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setLoadSucceed();
        }
        if (z) {
            C2199361Avj c2199361Avj = this.r;
            if (c2199361Avj != null) {
                c2199361Avj.resetLoadMoreState();
            }
        } else {
            C2199361Avj c2199361Avj2 = this.r;
            if (c2199361Avj2 != null) {
                c2199361Avj2.LLLLLLLLLL();
            }
        }
        setData("refresh", list);
    }

    public final DspParam HV(Track track, EnterMiniMethod enterMiniMethod) {
        String str;
        MobParam mobParam = new MobParam();
        String str2 = "personal_homepage";
        if (this.E) {
            str = "personal_homepage";
        } else {
            str = "musician_personal_homepage";
        }
        mobParam.buildPageName(str);
        if (!this.E) {
            str2 = "musician_personal_homepage";
        }
        mobParam.buildEnterFrom(str2);
        mobParam.buildQueueName("musician_personal_homepage");
        mobParam.buildMiniLunaEnterData(new MiniLunaEnterData("musician_personal_homepage", enterMiniMethod, track.getId(), null, 8));
        String string = this.C;
        if (string.length() <= 0) {
            string = requireContext().getString(R.string.__res_0x7f116e6d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        PageParam pageParam = new PageParam();
        pageParam.buildPageTitle(string);
        pageParam.buildEnablePreload(false);
        pageParam.buildReleaseWhenExit(false);
        pageParam.buildStopWhenExit(true);
        pageParam.buildPlayWhenEnter(true);
        DspParam.CREATOR.getClass();
        C2193291Alw c2193291Alw = new C2193291Alw();
        c2193291Alw.LIZ(mobParam);
        c2193291Alw.LIZIZ(pageParam);
        return new DspParam(c2193291Alw);
    }

    @Override // X.AnonymousClass0593
    public final void na(Track track, C2198181Atp action) {
        String nameSpace;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(action, "action");
        IMusicListPlayerController iMusicListPlayerController = this.f11376t;
        if (iMusicListPlayerController != null) {
            iMusicListPlayerController.LJIIJJI(track.getId());
        }
        IDspHelper iDspHelper = (IDspHelper) this.v.getValue();
        if (iDspHelper != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            IMusicListPlayerController iMusicListPlayerController2 = this.f11376t;
            if (iMusicListPlayerController2 != null) {
                nameSpace = iMusicListPlayerController2.getNameSpace();
            } else {
                nameSpace = null;
            }
            EnterMiniMethod.Companion.getClass();
            iDspHelper.openDspPlayPage(contextRequireContext, nameSpace, this, this, HV(track, EnterMiniMethod.MUSICIAN_MUSIC_TAB), true);
        }
        OV().LJI(track.getId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setData(String type, List list) {
        LunaOriginalMusicModel model;
        List<Track> items;
        LunaOriginalMusicModel model2;
        MutableLiveData mutableLiveData;
        PerformanceInfoList performanceInfoList;
        C2199361Avj c2199361Avj;
        if (list == null) {
            return;
        }
        FpsRecyclerView fpsRecyclerView = this.l;
        if (fpsRecyclerView != null) {
            fpsRecyclerView.setVisibility(0);
        }
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = this.s;
        C2194581Ao1 current = null;
        if (baseListPresenter != null && (model2 = baseListPresenter.getModel()) != null && (mutableLiveData = model2.b) != null && (performanceInfoList = (PerformanceInfoList) mutableLiveData.getValue()) != null && (c2199361Avj = this.r) != null) {
            c2199361Avj.LLLLLZL(performanceInfoList);
        }
        C2199361Avj c2199361Avj2 = this.r;
        if (c2199361Avj2 != null) {
            Intrinsics.checkNotNullParameter(type, "type");
            c2199361Avj2.B = list;
            c2199361Avj2.LLLLZ(type, true);
        }
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter2 = this.s;
        if (baseListPresenter2 != null && (model = baseListPresenter2.getModel()) != null && (items = model.getItems()) != null) {
            IMusicListPlayerController iMusicListPlayerController = this.f11376t;
            if (iMusicListPlayerController != null) {
                current = iMusicListPlayerController.getCurrent();
            }
            IMusicListPlayerController iMusicListPlayerController2 = this.f11376t;
            if (iMusicListPlayerController2 != null) {
                IMusicListPlayerController.DefaultImpls.updatePlaylist$default(iMusicListPlayerController2, items, C2189241AfP.LJII, current, "musician_homepage", null, 16, null);
            }
        }
    }

    @Override // X.AnonymousClass0593
    public final void tV(final Track track, final InterfaceC2199311Ave action) {
        LunaOriginalMusicModel model;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(getActivity(), "personal_homepage_list", "personal_list", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Avu
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.tV(track, action);
                }
            });
            return;
        }
        if (this.L) {
            return;
        }
        this.L = true;
        action.LLZZ();
        boolean zIsCollected = true ^ track.isCollected();
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = this.s;
        if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null) {
            NetMedia netMedia = new NetMedia(track.getId(), NetMediaType.TRACK);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("musician_personal_homepage_");
            sb.append(hashCode());
            model.LJIIJJI(zIsCollected, netMedia, StringBuilderCache.release(sb), new ALambdaS36S0310000_46(track, zIsCollected, this, action, 2));
            return;
        }
        this.L = false;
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
                C2199361Avj c2199361Avj = this.r;
                WeakReference<DuxPopover> weakReference2 = null;
                if (c2199361Avj != null) {
                    final Keva keva = (Keva) this.y.getValue();
                    Intrinsics.checkNotNullExpressionValue(keva, "<get-dspKeva>(...)");
                    final User user = this.G;
                    DspBaseHelper.LJIIJ().LIZIZ();
                    final String str = "key_musician_center_toast_shown";
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("key_musician_center_toast_shown");
                    sb.append(' ');
                    if (user == null || (uid = user.getUid()) == null) {
                        uid = "guest";
                    }
                    sb.append(uid);
                    boolean z = false;
                    if (!keva.getBoolean(StringBuilderCache.release(sb), false)) {
                        RecyclerView recyclerView = c2199361Avj.x;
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
                                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Uj1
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
                                            TrackerAttributionWrapper.mobClickHelperOnEventV3("musician_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.luna.LunaOriginMusicAdapter", "com.ss.android.ugc.aweme.music.luna.LunaOriginMusicAdapter$tryShowMusicianCenterToast$1$1", "run", "()V", "0");
                                            Keva keva2 = keva;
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
                this.p = weakReference2;
                return;
            }
            if (i != 0 || (weakReference = this.p) == null || (duxPopover = weakReference.get()) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Integer showMusicianCardInSidebar;
        View viewInflate;
        View viewJV;
        int i;
        String str;
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = new BaseListPresenter<>();
        baseListPresenter.bindModel(new LunaOriginalMusicModel());
        baseListPresenter.LJJ(this);
        this.s = baseListPresenter;
        LunaOriginalMusicModel model = baseListPresenter.getModel();
        if (model != null && (mutableLiveData = model.b) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C1312704yA(new ALambdaS912S0100000_28(this, 260)));
        }
        IMusicListPlayerController iMusicListPlayerController = this.f11376t;
        if (iMusicListPlayerController != null) {
            iMusicListPlayerController.stop();
            iMusicListPlayerController.detach();
        }
        View view2 = null;
        this.f11376t = null;
        int iIntValue = 0;
        MusicPlayerServiceController musicPlayerServiceControllerLIZJ = MusicServicePlayerControllerProvider.LIZLLL().LIZJ(true, false);
        this.f11376t = musicPlayerServiceControllerLIZJ;
        if (musicPlayerServiceControllerLIZJ != null) {
            String str2 = "personal_homepage";
            if (!this.E) {
                str = "musician_personal_homepage";
            } else {
                str = "personal_homepage";
            }
            C1337660knx c1337660knx = new C1337660knx(7, str);
            c1337660knx.LIZJ = "musician_personal_homepage";
            if (!this.E) {
                str2 = "musician_personal_homepage";
            }
            c1337660knx.LIZLLL = str2;
            IMusicListPlayerController.DefaultImpls.attach$default(musicPlayerServiceControllerLIZJ, c1337660knx, null, 2, null);
            musicPlayerServiceControllerLIZJ.LJIJJ(this);
            musicPlayerServiceControllerLIZJ.c = this;
        }
        if (getContext() != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
            try {
                DuxTextView duxTextViewJV = JV(R.string.__res_0x7f115413);
                if (duxTextViewJV != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextViewJV, new ACListenerS40S0100000_2(this, 3217));
                }
                FragmentActivity activity = getActivity();
                if (activity != null && !activity.isFinishing()) {
                    if (this.H) {
                        viewJV = C08KD.LIZ(activity);
                    } else {
                        if (this.E) {
                            i = R.string.__res_0x7f116329;
                        } else {
                            i = R.string.__res_0x7f116328;
                        }
                        viewJV = JV(i);
                    }
                } else {
                    viewJV = null;
                }
                builderCreateDefaultBuilder.setEmptyView(viewJV);
                builderCreateDefaultBuilder.setErrorView(duxTextViewJV);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.lun.lun5", "set3stav", "java/lang/Exception", ProfileManager.VERSION);
            }
            DmtStatusView dmtStatusView = this.f11375m;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
        }
        ViewStub viewStub = this.n;
        if (viewStub != null && (viewInflate = viewStub.inflate()) != null) {
            viewInflate.setVisibility(4);
            view2 = viewInflate;
        }
        this.o = view2;
        FpsRecyclerView fpsRecyclerView = this.l;
        if (fpsRecyclerView != null) {
            WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(getActivity());
            wrapLinearLayoutManager.setOrientation(1);
            fpsRecyclerView.setLayoutManager(wrapLinearLayoutManager);
        }
        C1349950l7m c1349950l7m = new C1349950l7m();
        C1349920l7j c1349920l7j = new C1349920l7j(new InterfaceC1349930l7k() { // from class: X.1Avh
            @Override // X.InterfaceC1349930l7k
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1349930l7k
            public final void LIZ(int i2) {
                Track track;
                C2199361Avj c2199361Avj = this.LIZ.r;
                Object objLLLLLZ = null;
                if (c2199361Avj != null) {
                    objLLLLLZ = c2199361Avj.LLLLLZ(i2);
                }
                if ((objLLLLLZ instanceof Track) && (track = (Track) objLLLLLZ) != null) {
                    this.LIZ.OV().LJII(track.getId());
                }
            }
        });
        c1349920l7j.LIZIZ = new C2199481Avv();
        c1349950l7m.a = c1349920l7j;
        this.u = c1349920l7j;
        FpsRecyclerView fpsRecyclerView2 = this.l;
        if (fpsRecyclerView2 != null) {
            fpsRecyclerView2.addItemDecoration(c1349950l7m);
        }
        C2199361Avj c2199361Avj = new C2199361Avj(this, this.D);
        c2199361Avj.setShowFooter(true);
        c2199361Avj.B = new ArrayList();
        c2199361Avj.LLLLZ("null_refresh", false);
        c2199361Avj.o = this;
        User user = this.G;
        if (user != null && (showMusicianCardInSidebar = user.getShowMusicianCardInSidebar()) != null) {
            iIntValue = showMusicianCardInSidebar.intValue();
        }
        c2199361Avj.z = iIntValue;
        this.r = c2199361Avj;
        FpsRecyclerView fpsRecyclerView3 = this.l;
        if (fpsRecyclerView3 != null) {
            fpsRecyclerView3.setAdapter(c2199361Avj);
        }
        FpsRecyclerView fpsRecyclerView4 = this.l;
        if (fpsRecyclerView4 != null) {
            fpsRecyclerView4.setLabel("musician_personal_homepage");
        }
        this.c = true;
        if (IV() && this.c) {
            RV(true);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        EventBusWrapper.register(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2b5f, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wzn);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setImportantForAccessibility(2);
        }
        this.l = (FpsRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wrk);
        this.f11375m = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uje);
        this.n = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zaq);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x00fb  */
    @Override // X.AbstractC19287710Rc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vV(X.C10P5 r24, boolean r25, int r26) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.luna.LunaOriginMusicListFragment.vV(X.10P5, boolean, int):void");
    }

    public static void PV(LunaOriginMusicListFragment lunaOriginMusicListFragment, String str, String str2, String str3, String str4, boolean z, JSONObject jSONObject, OriginalMusician originalMusician, int i) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Bundle bundle = new Bundle();
        bundle.putString("user_id", str);
        bundle.putString("sec_user_id", str2);
        bundle.putString("artist_id", str3);
        bundle.putString("artist_name", str4);
        bundle.putBoolean("is_me", z);
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        bundle.putString("event_map_json", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        bundle.putSerializable("original_musiciain", originalMusician);
        bundle.putInt("extra_show_music_card_lynx", i);
        lunaOriginMusicListFragment.setArguments(bundle);
    }
}
