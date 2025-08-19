package com.bytedance.android.shopping.store.home.presenter.preview;

import X.AbstractC601570Nbs;
import X.C0D5C;
import X.C0XNL;
import X.C362780E4b;
import X.C601820NcH;
import X.C602640Ndb;
import X.InterfaceC601600Nbv;
import X.InterfaceC601650Nc0;
import X.InterfaceC601840NcJ;
import X.InterfaceC602670Nde;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient;
import com.bytedance.android.ec.adapter.api.player.IECPlayerView;
import com.bytedance.android.ec.adapter.api.player.IECPlayerViewService;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.LiveUtil;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.store.common.headlive.StoreV3LiveRoomVO;
import com.bytedance.android.ec.store.setting.SettingKeys;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.presenter.preview.ECShopLivePreviewPresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECShopLivePreviewPresenter extends AbstractC601570Nbs<StoreV3LiveRoomVO> implements View.OnClickListener, InterfaceC601600Nbv, ByteXGenericLifecycleObserver {
    public final Lazy e;
    public Float f;
    public boolean g;
    public boolean h;
    public ViewGroup i;
    public ViewGroup j;
    public SimpleDraweeView k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public View f7237m;
    public View n;
    public View o;
    public View p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7238t;
    public final C601820NcH u;
    public int v;
    public final Lazy w;
    public final Lazy x;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        LLLII();
        this.q = true;
    }

    @Override // X.AbstractC601570Nbs
    public final void LLJLLL() {
        InterfaceC601650Nc0 interfaceC601650Nc0LLLFFI = LLLFFI();
        if (interfaceC601650Nc0LLLFFI != null) {
            interfaceC601650Nc0LLLFFI.LJIIIZ();
        }
    }

    public final InterfaceC601840NcJ LLLFF() {
        return (InterfaceC601840NcJ) this.x.getValue();
    }

    public final InterfaceC601650Nc0 LLLFFI() {
        return (InterfaceC601650Nc0) this.w.getValue();
    }

    public final C602640Ndb LLLFZ() {
        InterfaceC601650Nc0 interfaceC601650Nc0LLLFFI = LLLFFI();
        if (interfaceC601650Nc0LLLFFI != null) {
            return interfaceC601650Nc0LLLFFI.getLiveManager();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        LLLII();
        C602640Ndb c602640NdbLLLFZ = LLLFZ();
        if (c602640NdbLLLFZ != null) {
            c602640NdbLLLFZ.LIZJ(false);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        IVideoFloatWindowAdapter liveWindowService;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.stopShowFloat();
        }
        LLJL().removeObserver(this);
    }

    public final void LLLII() {
        String roomId;
        StoreV3LiveRoomVO storeV3LiveRoomVOLIZIZ;
        C602640Ndb c602640NdbLLLFZ = LLLFZ();
        if (c602640NdbLLLFZ != null) {
            c602640NdbLLLFZ.LJIIL();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("author_id", LLJJL().getStoreAccountParam().getUserId());
        InterfaceC601650Nc0 interfaceC601650Nc0LLLFFI = LLLFFI();
        Integer numLIZIZ = null;
        if (interfaceC601650Nc0LLLFFI == null || (storeV3LiveRoomVOLIZIZ = interfaceC601650Nc0LLLFFI.LIZIZ()) == null || (roomId = storeV3LiveRoomVOLIZIZ.getRoomId()) == null) {
            roomId = "";
        }
        jSONObject.put("room_id", roomId);
        C602640Ndb c602640NdbLLLFZ2 = LLLFZ();
        if (c602640NdbLLLFZ2 != null) {
            numLIZIZ = c602640NdbLLLFZ2.LIZIZ();
        }
        jSONObject.put("client_code", numLIZIZ);
        jSONObject.put("store_type", "shop");
        ECMonitorService.Companion.monitorEvent("store_header_live_stop", jSONObject, new JSONObject(), new JSONObject());
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01a4  */
    @androidx.lifecycle.OnLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_RESUME)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.preview.ECShopLivePreviewPresenter.onResume():void");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJZIJLIL(this, view);
        } else {
            OperateMonitor.onClick(view, ECShopLivePreviewPresenter.class.getName());
            LLJZIJLIL(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0NcH] */
    public ECShopLivePreviewPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNull(fragment);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 420));
        this.u = new InterfaceC602670Nde() { // from class: X.0NcH
            public boolean LIZ;

            @Override // X.InterfaceC602670Nde
            public final void LIZ() {
                SimpleDraweeView simpleDraweeView = this.LIZIZ.k;
                if (simpleDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                    simpleDraweeView = null;
                }
                simpleDraweeView.setVisibility(0);
            }

            @Override // X.InterfaceC602670Nde
            public final void onFirstFrame() {
                SimpleDraweeView simpleDraweeView = this.LIZIZ.k;
                if (simpleDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                    simpleDraweeView = null;
                }
                simpleDraweeView.setVisibility(8);
                InterfaceC601840NcJ interfaceC601840NcJLLLFF = this.LIZIZ.LLLFF();
                if (interfaceC601840NcJLLLFF != null) {
                    interfaceC601840NcJLLLFF.LIZJ();
                }
            }

            @Override // X.InterfaceC602670Nde
            public final void onPlayComplete() {
                SimpleDraweeView simpleDraweeView = this.LIZIZ.k;
                if (simpleDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                    simpleDraweeView = null;
                }
                simpleDraweeView.setVisibility(0);
            }

            @Override // X.InterfaceC602670Nde
            public final void onStopped() {
                SimpleDraweeView simpleDraweeView = this.LIZIZ.k;
                if (simpleDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                    simpleDraweeView = null;
                }
                simpleDraweeView.setVisibility(0);
            }

            @Override // X.InterfaceC602670Nde
            public final void LIZIZ(boolean z) {
                if (!this.LIZ) {
                    InterfaceC601840NcJ interfaceC601840NcJLLLFF = this.LIZIZ.LLLFF();
                    if (interfaceC601840NcJLLLFF != null) {
                        interfaceC601840NcJLLLFF.LJ(z);
                    }
                    this.LIZ = true;
                }
            }

            @Override // X.InterfaceC602670Nde
            public final void LIZLLL(boolean z) {
                if (z) {
                    this.LIZIZ.LLLII();
                    SimpleDraweeView simpleDraweeView = this.LIZIZ.k;
                    if (simpleDraweeView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                        simpleDraweeView = null;
                    }
                    simpleDraweeView.setVisibility(0);
                }
                InterfaceC601840NcJ interfaceC601840NcJLLLFF = this.LIZIZ.LLLFF();
                if (interfaceC601840NcJLLLFF != null) {
                    interfaceC601840NcJLLLFF.LJ(!z);
                }
            }

            @Override // X.InterfaceC602670Nde
            public final void LIZJ(String str) {
                StoreV3LiveRoomVO storeV3LiveRoomVOLIZIZ;
                C602640Ndb c602640NdbLLLFZ;
                SimpleDraweeView simpleDraweeView = this.LIZIZ.k;
                if (simpleDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                    simpleDraweeView = null;
                }
                simpleDraweeView.setVisibility(0);
                ECShopLivePreviewPresenter eCShopLivePreviewPresenter = this.LIZIZ;
                eCShopLivePreviewPresenter.getClass();
                CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
                MonitorScenes monitorScenes = MonitorScenes.EC_STORE_LIVE_FAIL_MONITOR;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("store_type", "shop");
                linkedHashMap.put("error_msg", String.valueOf(str));
                commerceMonitorManager.createAndReportMonitor(monitorScenes, null, linkedHashMap, null);
                if (SettingKeys.getSHOP_LIVE_TRY_AGAIN_SWITCH()) {
                    int i = eCShopLivePreviewPresenter.v;
                    eCShopLivePreviewPresenter.v = i + 1;
                    if (i < 3) {
                        C602640Ndb c602640NdbLLLFZ2 = eCShopLivePreviewPresenter.LLLFZ();
                        if (c602640NdbLLLFZ2 != null) {
                            c602640NdbLLLFZ2.LJIIL();
                        }
                        InterfaceC601650Nc0 interfaceC601650Nc0LLLFFI = eCShopLivePreviewPresenter.LLLFFI();
                        if (interfaceC601650Nc0LLLFFI != null && (storeV3LiveRoomVOLIZIZ = interfaceC601650Nc0LLLFFI.LIZIZ()) != null && (c602640NdbLLLFZ = eCShopLivePreviewPresenter.LLLFZ()) != null) {
                            c602640NdbLLLFZ.LJII = new ALambdaS539S0200000_14(eCShopLivePreviewPresenter, storeV3LiveRoomVOLIZIZ, 96);
                        }
                    }
                }
            }
        };
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 419));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 418));
    }

    public final void LLLIIII(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        View view = this.f7237m;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soundBtn");
            view = null;
        }
        if (view.getVisibility() != i) {
            View view3 = this.f7237m;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("soundBtn");
            } else {
                view2 = view3;
            }
            view2.setVisibility(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLI(int r7) {
        /*
            r6 = this;
            boolean r0 = r6.r
            if (r0 == 0) goto L5
            return
        L5:
            r5 = 1
            r6.r = r5
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            com.bytedance.android.shopping.store.home.api.ECStoreParam r0 = r6.LLJJL()
            java.lang.String r1 = r0.getShopId()
            if (r1 != 0) goto L19
            java.lang.String r1 = ""
        L19:
            java.lang.String r0 = "shop_id"
            r4.put(r0, r1)
            boolean r0 = r6.h
            r3 = 0
            if (r0 != 0) goto L46
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r2 = r6.getQContext()
            android.content.Context r0 = r2.context()
            androidx.fragment.app.FragmentActivity r1 = com.bytedance.android.ec.core.utils.ECUIExtensionsKt.findFragmentActivity(r0)
            boolean r0 = r1 instanceof com.bytedance.ies.uikit.base.AbsActivity
            if (r0 == 0) goto L35
            if (r1 != 0) goto L39
        L35:
            androidx.fragment.app.FragmentActivity r1 = r2.activity()
        L39:
            org.json.JSONObject r2 = X.C0NYP.LIZLLL(r1)
            java.lang.String r1 = "shop_window_ad"
            java.lang.String r0 = "live_play"
            X.C0NU4.LJ(r0, r3, r1, r4, r2)
            r6.h = r5
        L46:
            if (r7 == 0) goto L67
            if (r7 == r5) goto L64
            r0 = 2
            if (r7 != r0) goto L67
            java.lang.String r2 = "draw"
        L4f:
            X.0NcJ r1 = r6.LLLFF()
            if (r1 == 0) goto L61
            android.view.ViewGroup r0 = r6.j
            if (r0 != 0) goto L62
            java.lang.String r0 = "liveSceneContainer"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L5e:
            r1.LIZLLL(r3, r2)
        L61:
            return
        L62:
            r3 = r0
            goto L5e
        L64:
            java.lang.String r2 = "release"
            goto L4f
        L67:
            java.lang.String r2 = "click"
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.preview.ECShopLivePreviewPresenter.LLLI(int):void");
    }

    public final void LLJZ(StoreV3LiveRoomVO storeV3LiveRoomVO) {
        String roomId;
        Integer numLIZIZ;
        StoreV3LiveRoomVO storeV3LiveRoomVOLIZIZ;
        if (!LiveUtil.INSTANCE.isLivePluginInstalled()) {
            return;
        }
        SimpleDraweeView simpleDraweeView = this.k;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveCover");
            simpleDraweeView = null;
        }
        simpleDraweeView.setVisibility(0);
        IECPlayerView iECPlayerViewLLL = LLL(storeV3LiveRoomVO);
        if (iECPlayerViewLLL == null) {
            return;
        }
        if (iECPlayerViewLLL.getPlayerClient().isPlaying()) {
            LifecycleOwner lifecycleOwner = iECPlayerViewLLL.getPlayerClient().getLifecycleOwner();
            C602640Ndb c602640NdbLLLFZ = LLLFZ();
            if (c602640NdbLLLFZ != null) {
                c602640NdbLLLFZ.LJIIJJI(lifecycleOwner, getQContext().context(), this.u);
            }
            SimpleDraweeView simpleDraweeView2 = this.k;
            if (simpleDraweeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                simpleDraweeView2 = null;
            }
            simpleDraweeView2.setVisibility(8);
            InterfaceC601840NcJ interfaceC601840NcJLLLFF = LLLFF();
            if (interfaceC601840NcJLLLFF != null) {
                interfaceC601840NcJLLLFF.LJ(true);
            }
            InterfaceC601840NcJ interfaceC601840NcJLLLFF2 = LLLFF();
            if (interfaceC601840NcJLLLFF2 != null) {
                interfaceC601840NcJLLLFF2.LIZJ();
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("author_id", LLJJL().getStoreAccountParam().getUserId());
        InterfaceC601650Nc0 interfaceC601650Nc0LLLFFI = LLLFFI();
        if (interfaceC601650Nc0LLLFFI == null || (storeV3LiveRoomVOLIZIZ = interfaceC601650Nc0LLLFFI.LIZIZ()) == null || (roomId = storeV3LiveRoomVOLIZIZ.getRoomId()) == null) {
            roomId = "";
        }
        jSONObject.put("room_id", roomId);
        C602640Ndb c602640NdbLLLFZ2 = LLLFZ();
        if (c602640NdbLLLFZ2 != null) {
            numLIZIZ = c602640NdbLLLFZ2.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        jSONObject.put("client_code", numLIZIZ);
        jSONObject.put("store_type", "shop");
        ECMonitorService.Companion.monitorEvent("store_header_live_start", jSONObject, new JSONObject(), null);
    }

    public final IECPlayerView LLL(StoreV3LiveRoomVO storeV3LiveRoomVO) {
        InterfaceC601650Nc0 interfaceC601650Nc0LLLFFI;
        IECPlayerViewService playerViewService;
        IECPlayerView playView;
        ILiveCommerceService iLiveCommerceService;
        int i;
        IECLivePlayerClient playerClient = null;
        if (C0D5C.LIZIZ() || ((interfaceC601650Nc0LLLFFI = LLLFFI()) != null && interfaceC601650Nc0LLLFFI.LIZ())) {
            SimpleDraweeView simpleDraweeView = this.k;
            if (simpleDraweeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                simpleDraweeView = null;
            }
            simpleDraweeView.setVisibility(8);
            return null;
        }
        ViewGroup viewGroup = this.j;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveSceneContainer");
            viewGroup = null;
        }
        String roomId = storeV3LiveRoomVO.getRoomId();
        if (roomId != null) {
            long j = Long.parseLong(roomId);
            ECSdk eCSdk = ECSdk.INSTANCE;
            IAdapterService iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class);
            if (iAdapterService != null && (playerViewService = iAdapterService.getPlayerViewService()) != null && (playView = playerViewService.getPlayView(getQContext().context(), null, 0, String.valueOf(j), "ec_feed_shop", true, true, IECPlayerViewService.RenderViewType.SURFACE_VIEW, 1L)) != null) {
                playView.setScaleType(2);
                playView.getView().setVisibility(0);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                Point pointScreenSize = ECUIExtensionsKt.screenSize(getQContext().context());
                if (pointScreenSize != null && (i = pointScreenSize.x) > 0) {
                    layoutParams.width = i;
                    layoutParams.height = (int) ((i * 16.0f) / 9.0f);
                }
                if (playView.getPlayerClient().isPlaying()) {
                    C602640Ndb c602640NdbLLLFZ = LLLFZ();
                    if (c602640NdbLLLFZ != null) {
                        try {
                            playerClient = playView.getPlayerClient();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.pre2.ecs89", "gplcli", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e);
                        }
                        if (!c602640NdbLLLFZ.LJFF()) {
                            c602640NdbLLLFZ.LIZLLL = playerClient;
                            if (playerClient != null) {
                                playerClient.resumePlay();
                            }
                            if (c602640NdbLLLFZ.LJI()) {
                                C602640Ndb.LJIIIIZZ(c602640NdbLLLFZ);
                            }
                        }
                    }
                } else {
                    IAdapterService iAdapterService2 = (IAdapterService) eCSdk.getService(IAdapterService.class);
                    if (iAdapterService2 != null && (iLiveCommerceService = (ILiveCommerceService) eCSdk.getService(ILiveCommerceService.class)) != null && iLiveCommerceService.isEnterLiveRoom()) {
                        iAdapterService2.muteLiveRoom();
                    }
                    C602640Ndb c602640NdbLLLFZ2 = LLLFZ();
                    if (c602640NdbLLLFZ2 != null) {
                        try {
                            playerClient = playView.getPlayerClient();
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.sh.sto.hom.pre.pre2.ecs89", "gplcli", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e2);
                        }
                        String str = ECSettingKeys.getEC_LIVE_PLAYER_DEFAULT_RESOLUTION_CONFIG().get("ec_feed_shop");
                        if (str == null) {
                            str = ECSettingKeys.getEC_LIVE_PLAYER_DEFAULT_RESOLUTION().get("ec_feed_shop");
                        }
                        c602640NdbLLLFZ2.LJIILIIL(playerClient, str, new ALambdaS898S0100000_14(this, 304));
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                viewGroup.addView(playView.getView(), layoutParams);
                return playView;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f9  */
    /* JADX WARN: Type inference failed for: r0v69, types: [X.0NcI] */
    @Override // X.AbstractC601570Nbs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLILLLLZIIL(com.bytedance.android.ec.store.common.headlive.StoreV3LiveRoomVO r9) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.preview.ECShopLivePreviewPresenter.LLJLILLLLZIIL(java.lang.Object):void");
    }

    public static void LLJZIJLIL(ECShopLivePreviewPresenter eCShopLivePreviewPresenter, View v) {
        InterfaceC601650Nc0 interfaceC601650Nc0LLLFFI;
        InterfaceC601840NcJ interfaceC601840NcJLLLFF;
        eCShopLivePreviewPresenter.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        InterfaceC601650Nc0 interfaceC601650Nc0LLLFFI2 = eCShopLivePreviewPresenter.LLLFFI();
        if (interfaceC601650Nc0LLLFFI2 != null) {
            interfaceC601650Nc0LLLFFI2.LJIIIZ();
        }
        if (!C362780E4b.LIZ(v.getId()) && ((interfaceC601650Nc0LLLFFI = eCShopLivePreviewPresenter.LLLFFI()) == null || !interfaceC601650Nc0LLLFFI.LJ())) {
            int id = v.getId();
            if (id == R.id.y8v) {
                C602640Ndb c602640NdbLLLFZ = eCShopLivePreviewPresenter.LLLFZ();
                if (c602640NdbLLLFZ != null) {
                    if (c602640NdbLLLFZ.LJI()) {
                        C602640Ndb.LJIILJJIL(c602640NdbLLLFZ);
                    } else {
                        C602640Ndb.LJIIIIZZ(c602640NdbLLLFZ);
                    }
                }
            } else if (id == R.id.g_b_res_0x7f0a32b0 && (interfaceC601840NcJLLLFF = eCShopLivePreviewPresenter.LLLFF()) != null) {
                interfaceC601840NcJLLLFF.LJIIIIZZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + eCShopLivePreviewPresenter.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.pre2.ecs89", "com_bytedance_android_shopping_store_home_presenter_preview_ECShopLivePreviewPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ce  */
    @Override // X.InterfaceC601600Nbv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJI(float r11, int r12, int r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.preview.ECShopLivePreviewPresenter.LJLJI(float, int, int, boolean, boolean):void");
    }
}
