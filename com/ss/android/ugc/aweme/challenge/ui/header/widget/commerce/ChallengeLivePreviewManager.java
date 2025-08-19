package com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce;

import X.AbstractC922680a0d;
import X.C04K2;
import X.C04OO;
import X.C04ZY;
import X.C620150ODy;
import X.C923160a1P;
import X.InterfaceC1329780kbF;
import X.InterfaceC275220Ajl;
import X.InterfaceC282640Avj;
import X.InterfaceC787010UnI;
import X.InterfaceC909240Zex;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdkapi.depend.event.LiveRoomHostEvent;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.LiveStatusInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.ChallengeLivePreviewManager;
import com.ss.android.ugc.aweme.discover.model.ChallengeCoverRoomData;
import com.ss.android.ugc.aweme.discover.model.CommerceCoverLinkConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS101S1200000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ChallengeLivePreviewManager implements InterfaceC1329780kbF, ByteXGenericLifecycleObserver {
    public Room a;
    public Context b;
    public FrameLayout c;
    public RemoteImageView d;
    public FrameLayout e;
    public InterfaceC909240Zex f;
    public InterfaceC282640Avj g;
    public AbsFragment h;
    public WeakReference<LifecycleOwner> i;
    public Function0<? extends View> j;
    public Function0<Unit> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8874m;
    public boolean n;
    public boolean o = true;
    public boolean p;
    public final InterfaceC787010UnI q;
    public long r;
    public final TransmitHandler s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8875t;
    public final Lazy u;

    @Override // X.InterfaceC1329770kbE
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1329770kbE
    public final void LJIIIIZZ(int i) {
    }

    @Override // X.InterfaceC1329770kbE
    public final void LJIILJJIL() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // X.InterfaceC1329770kbE
    public final void LJIIJ() {
        LJIILIIL();
    }

    public final void LJIILIIL() {
        InterfaceC909240Zex interfaceC909240Zex = this.f;
        if (interfaceC909240Zex != null) {
            interfaceC909240Zex.stop();
        }
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    public ChallengeLivePreviewManager() {
        LiveStateManagerV2 liveStateManagerV2LLLIILIL = LiveOuterService.LLLLLLIL().LLLIILIL();
        Intrinsics.checkNotNullExpressionValue(liveStateManagerV2LLLIILIL, "getLiveStateManagerV2(...)");
        this.q = liveStateManagerV2LLLIILIL;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ChallengeLivePreviewManager_<init>_mMainHandler");
        this.s = transmitHandler;
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(60));
    }

    @Override // X.InterfaceC1329770kbE
    public final void LIZ() {
        Context context;
        Room room;
        if (!this.f8874m && (context = this.b) != null && (room = this.a) != null) {
            C923160a1P c923160a1P = new C923160a1P(context, room);
            AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
            abstractC922680a0d.LJ = "challenge";
            abstractC922680a0d.LJFF = "challenge_top_image";
            LiveOuterService.LLLLLLIL().LJJLIL();
            C620150ODy.LIZ.LIZJ(c923160a1P);
        }
    }

    public final void LJ() {
        InterfaceC282640Avj realAction;
        Fragment fragmentSelf;
        InterfaceC282640Avj interfaceC282640Avj;
        InterfaceC282640Avj realAction2;
        this.f8874m = false;
        InterfaceC282640Avj interfaceC282640Avj2 = this.g;
        if (interfaceC282640Avj2 != null && (realAction = interfaceC282640Avj2.getRealAction()) != null && (fragmentSelf = realAction.self()) != null && fragmentSelf.isAdded() && (interfaceC282640Avj = this.g) != null && (realAction2 = interfaceC282640Avj.getRealAction()) != null) {
            realAction2.forceSmoothExit();
        }
    }

    public final void LJI() {
        InterfaceC282640Avj realAction;
        InterfaceC275220Ajl currentFragment;
        Fragment fragment;
        View view;
        Function0<Unit> function0;
        if (!this.p && (function0 = this.k) != null) {
            function0.invoke();
        }
        this.p = false;
        InterfaceC282640Avj interfaceC282640Avj = this.g;
        if (interfaceC282640Avj != null && (realAction = interfaceC282640Avj.getRealAction()) != null && (currentFragment = realAction.getCurrentFragment()) != null && (fragment = currentFragment.getFragment()) != null && (view = fragment.getView()) != null) {
            view.setVisibility(8);
        }
        LIZJ(this.h);
    }

    @Override // X.InterfaceC1329770kbE
    public final void LJIIL() {
        C04ZY c04zy;
        InterfaceC282640Avj realAction;
        if (this.f8874m) {
            if (this.f8875t) {
                InterfaceC282640Avj interfaceC282640Avj = this.g;
                ActivityResultCaller activityResultCallerSelf = null;
                if (interfaceC282640Avj != null && (realAction = interfaceC282640Avj.getRealAction()) != null) {
                    activityResultCallerSelf = realAction.self();
                }
                if ((activityResultCallerSelf instanceof C04ZY) && (c04zy = (C04ZY) activityResultCallerSelf) != null) {
                    c04zy.onBackPressed();
                    return;
                }
                return;
            }
            this.p = true;
            LJ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        InterfaceC282640Avj interfaceC282640Avj;
        InterfaceC282640Avj realAction;
        InterfaceC275220Ajl currentFragment;
        LiveRoomState curState;
        InterfaceC282640Avj realAction2;
        Fragment fragmentSelf;
        if (this.l && this.n && (interfaceC282640Avj = this.g) != null) {
            InterfaceC282640Avj realAction3 = interfaceC282640Avj.getRealAction();
            if ((realAction3 != null && (fragmentSelf = realAction3.self()) != null && fragmentSelf.isDetached()) || (realAction = interfaceC282640Avj.getRealAction()) == null || (currentFragment = realAction.getCurrentFragment()) == null) {
                return;
            }
            InterfaceC275220Ajl realAction4 = currentFragment.getRealAction();
            if (realAction4 != null) {
                curState = realAction4.getCurState();
            } else {
                curState = null;
            }
            if (curState == LiveRoomState.LIVE_STARTED || (realAction2 = interfaceC282640Avj.getRealAction()) == null) {
                return;
            }
            realAction2.e7("click");
        }
    }

    public final void LJIIIZ() {
        User owner;
        String idStr;
        LiveStatusInfo liveStatusInfo;
        User liveUser;
        if (System.currentTimeMillis() - this.r < 5000) {
            return;
        }
        this.r = System.currentTimeMillis();
        Room room = this.a;
        if (room != null) {
            LiveStatusInfo liveStatusInfo2 = room.liveStatusInfo;
            if (liveStatusInfo2 == null || liveStatusInfo2.getLiveStatus() != 2 ? (owner = room.getOwner()) == null || (idStr = owner.getIdStr()) == null : (liveStatusInfo = room.liveStatusInfo) == null || (liveUser = liveStatusInfo.getLiveUser()) == null || (idStr = liveUser.getIdStr()) == null) {
                idStr = "0";
            }
            LiveStateApi liveStateApiLJI = this.q.LJI();
            String requestId = room.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            liveStateApiLJI.checkUserLiveStatus(idStr, "443", "0", "0", requestId, ProfileManager.VERSION, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.ChallengeLivePreviewManager$checkLiveAlive$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }).second, "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS101S1200000_19(room, this, idStr, 5), 116), new AConsumerS106S0100000_19((Function1) AFLambdaS356S0000000_4.get$arr$(194), 116));
        }
    }

    @Override // X.InterfaceC1329770kbE
    public final void LIZIZ() {
        long id;
        InterfaceC282640Avj realAction;
        Fragment fragmentSelf;
        FragmentManager childFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        InterfaceC282640Avj realAction2;
        InterfaceC282640Avj realAction3;
        List<String> urls;
        User owner;
        LivePlayerView playerView;
        ILivePlayerClient client;
        StreamUrlExtra.SrConfig srConfig;
        LJIILIIL();
        this.f8874m = true;
        if (!this.n) {
            Bundle bundle = new Bundle();
            Room room = this.a;
            if (room != null) {
                InterfaceC909240Zex interfaceC909240Zex = this.f;
                String idStr = null;
                if (interfaceC909240Zex != null && (playerView = interfaceC909240Zex.getPlayerView()) != null && (client = playerView.getClient()) != null && client.isPlaying() && !TextUtils.isEmpty(client.getPullStreamData()) && Intrinsics.areEqual(client.getPullStreamData(), room.getMultiStreamData())) {
                    bundle.putString("live.intent.extra.PULL_SHARE_URL", room.getMultiStreamData());
                    bundle.putString("live.intent.extra.PULL_SDK_PARAMS", room.getSdkParams());
                    bundle.putString("live.intent.extra.PULL_DEFAULT_RESOLUTION", room.getMultiStreamDefaultQualitySdkKey());
                    StreamUrlExtra streamUrlExtra = room.getStreamUrlExtra();
                    if (streamUrlExtra != null && (srConfig = streamUrlExtra.getSrConfig()) != null) {
                        bundle.putBoolean("live.intent.extra.EXTRA_STREAM_SR_ENABLED", srConfig.enabled);
                        bundle.putBoolean("live.intent.extra.EXTRA_STREAM_SR_ANTI_ALIAS", srConfig.antiAlias);
                        bundle.putInt("live.intent.extra.EXTRA_STREAM_SR_STRENGTH", srConfig.strength);
                    }
                    bundle.putInt("live.intent.extra.STREAM_TYPE", room.getStreamType().ordinal());
                    ArgumentsBuilder.buildCustomizeAudioRoomArgs(room, bundle);
                }
                ImageModel cover = room.background;
                if ((cover != null || (cover = room.getCover()) != null || ((owner = room.getOwner()) != null && (cover = owner.getAvatarLarge()) != null)) && (urls = cover.getUrls()) != null) {
                    bundle.putStringArrayList("live.intent.extra.BG_URLS", new ArrayList<>(urls));
                }
                User owner2 = room.getOwner();
                if (owner2 != null) {
                    idStr = owner2.getIdStr();
                }
                bundle.putString("anchor_id", idStr);
                String requestId = room.getRequestId();
                if (requestId == null) {
                    requestId = "";
                }
                bundle.putString("live.intent.extra.REQUEST_ID", requestId);
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("enter_from_merge", "challenge");
            bundle2.putString("enter_method", "challenge_top_image");
            bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
            ILive live = LiveOuterService.LLLLLLIL().getLive();
            Room room2 = this.a;
            if (room2 != null) {
                id = room2.getId();
            } else {
                id = 0;
            }
            InterfaceC282640Avj interfaceC282640AvjCreateLiveRoomFragment = live.createLiveRoomFragment(id, bundle);
            this.g = interfaceC282640AvjCreateLiveRoomFragment;
            if (interfaceC282640AvjCreateLiveRoomFragment != null && (realAction3 = interfaceC282640AvjCreateLiveRoomFragment.getRealAction()) != null) {
                realAction3.nc(new C04K2() { // from class: X.0ZvA
                    @Override // X.C04K2
                    public final void LIZ(long j) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LIZIZ(int i, String str) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LIZJ(int i, String str) {
                    }

                    @Override // X.C04K2
                    public final void LIZLLL(boolean z) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJ(int i, String str) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJI() {
                    }

                    @Override // X.C04K2
                    public final void LJIIIIZZ() {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJIIJ(String str, String str2) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJIIJJI() {
                    }

                    @Override // X.C04K2
                    public final void LJIIL(boolean z, View view, View view2, View view3) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJIILJJIL(long j, EndReason endReason) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJIILL(long j) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJIILLIIL(Boolean bool) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJIIZILJ(String str) {
                    }

                    @Override // X.C04K2
                    public final void LJIJ(Room room3) {
                    }

                    @Override // X.C04K2
                    public final void LJIJI(Room room3) {
                    }

                    @Override // X.C04K2
                    public final /* synthetic */ void LJIJJ(long j, EndReason endReason) {
                    }

                    @Override // X.C04K2
                    public /* bridge */ /* synthetic */ void onDispatchLiveRoomHostEvent(LiveRoomHostEvent liveRoomHostEvent) {
                        C282610Avg.LIZ(this, liveRoomHostEvent);
                    }

                    @Override // X.C04K2
                    public final void LJFF() {
                        this.LIZ.LJI();
                    }

                    @Override // X.C04K2
                    public final void LJII() {
                        this.LIZ.LJI();
                    }

                    @Override // X.C04K2
                    public final void LJIILIIL() {
                        ChallengeLivePreviewManager challengeLivePreviewManager = this.LIZ;
                        if (challengeLivePreviewManager.f8874m) {
                            challengeLivePreviewManager.p = true;
                            challengeLivePreviewManager.LJ();
                            Function0<Unit> function0 = this.LIZ.k;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                    }

                    @Override // X.C04K2
                    public final void onConfigurationChanged(Configuration configuration) {
                        Activity activity;
                        boolean z;
                        ChallengeLivePreviewManager challengeLivePreviewManager = this.LIZ;
                        Context context = challengeLivePreviewManager.b;
                        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                            challengeLivePreviewManager.getClass();
                            int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity);
                            if (iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != 0 && iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != 6 && iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != 8) {
                                z = false;
                            } else {
                                z = true;
                            }
                            challengeLivePreviewManager.f8875t = z;
                        }
                    }

                    @Override // X.C04K2
                    public final void LJIIIZ(View view, View view2) {
                        ChallengeLivePreviewManager challengeLivePreviewManager = this.LIZ;
                        if (challengeLivePreviewManager.f8874m) {
                            challengeLivePreviewManager.p = true;
                            challengeLivePreviewManager.LJ();
                            Function0<Unit> function0 = this.LIZ.k;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            DmtToast.makeNeutralToast(this.LIZ.b, "直播已结束").show();
                        }
                    }
                });
            }
            InterfaceC282640Avj interfaceC282640Avj = this.g;
            if (interfaceC282640Avj != null && (realAction2 = interfaceC282640Avj.getRealAction()) != null) {
                realAction2.jA(new C04OO() { // from class: X.0ZvB
                    @Override // X.C04OO
                    public final /* synthetic */ boolean LIZIZ(long j) {
                        return false;
                    }

                    @Override // X.C04OO
                    public final /* synthetic */ boolean LIZJ(String str, boolean z) {
                        return false;
                    }

                    @Override // X.C04OO
                    public final void exitRoom() {
                    }

                    @Override // X.C04OO
                    public final boolean LIZ() {
                        ChallengeLivePreviewManager challengeLivePreviewManager = this.LIZ;
                        if (challengeLivePreviewManager.f8874m) {
                            challengeLivePreviewManager.p = true;
                            challengeLivePreviewManager.LJ();
                            Function0<Unit> function0 = this.LIZ.k;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            return true;
                        }
                        return false;
                    }
                });
            }
            InterfaceC282640Avj interfaceC282640Avj2 = this.g;
            if (interfaceC282640Avj2 != null && (realAction = interfaceC282640Avj2.getRealAction()) != null && (fragmentSelf = realAction.self()) != null) {
                AbsFragment absFragment = this.h;
                if (absFragment != null && (childFragmentManager = absFragment.getChildFragmentManager()) != null && (fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction()) != null) {
                    fragmentTransactionBeginTransaction.replace(R.id.c_f_res_0x7f0a19c1, fragmentSelf);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
                this.n = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d7 A[PHI: r1
      0x00d7: PHI (r1v2 com.bytedance.android.live.base.model.ImageModel) = (r1v1 com.bytedance.android.live.base.model.ImageModel), (r1v4 com.bytedance.android.live.base.model.ImageModel) binds: [B:61:0x00d5, B:55:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1329770kbE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.ChallengeLivePreviewManager.LJFF():void");
    }

    public final void LIZJ(Fragment fragment) {
        this.n = false;
        if (fragment == null) {
            return;
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.he.w.com2.cha35", "deslivrofr", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
        if (fragment.isDetached()) {
            return;
        }
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Fragment fragmentFindFragmentById = childFragmentManager.findFragmentById(R.id.c_f_res_0x7f0a19c1);
        if ((fragmentFindFragmentById instanceof InterfaceC282640Avj) && !fragmentFindFragmentById.isDetached()) {
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            this.g = null;
        }
    }

    @Override // X.InterfaceC1329780kbF
    public final void LJII(Fragment fragment) {
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.l = false;
        this.f8874m = false;
        this.o = true;
        this.f8875t = false;
        this.r = 0L;
        this.h = null;
        QmiHandler.removeCallbacksAndMessages2(this.s, null);
        WeakReference<LifecycleOwner> weakReference = this.i;
        if (weakReference != null && (lifecycleOwner = weakReference.get()) != null) {
            if (lifecycleOwner instanceof Fragment) {
                LIZJ((Fragment) lifecycleOwner);
            }
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
        this.i = null;
        this.j = null;
        this.k = null;
        InterfaceC909240Zex interfaceC909240Zex = this.f;
        if (interfaceC909240Zex != null) {
            interfaceC909240Zex.destroy();
        }
        this.f = null;
    }

    @Override // X.InterfaceC1329780kbF
    public final void LJIIJJI(ChallengeDetailFragment fragment, Function0 function0, CommerceCoverLinkConfig commerceCoverLinkConfig, Function0 exitAction) {
        Room room;
        boolean z;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(exitAction, "exitAction");
        if (commerceCoverLinkConfig == null || function0 == null) {
            return;
        }
        this.h = fragment;
        WeakReference<LifecycleOwner> weakReference = new WeakReference<>(fragment);
        this.i = weakReference;
        LifecycleOwner lifecycleOwner = weakReference.get();
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        this.b = fragment.getContext();
        this.j = function0;
        this.k = exitAction;
        ChallengeCoverRoomData roomData = commerceCoverLinkConfig.getRoomData();
        if (roomData != null && !TextUtils.isEmpty(roomData.getPackedRoomData())) {
            try {
                room = (Room) GsonUtil.fromJson(roomData.getPackedRoomData(), Room.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.he.w.com2.cha35", "exlivd", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            room = null;
        }
        this.a = room;
        if (room != null && room.getStreamUrl() != null && room.getId() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.l = z;
        this.f = LiveOuterService.LLLLLLIL().LJZI(null);
    }
}
