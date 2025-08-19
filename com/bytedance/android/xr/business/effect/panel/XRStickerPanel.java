package com.bytedance.android.xr.business.effect.panel;

import X.AbstractC1818680xJn;
import X.C0GDR;
import X.C0RV4;
import X.C0RVX;
import X.C1370200leR;
import X.C1813090xAm;
import X.C1814920xDj;
import X.C1818700xJp;
import X.C1818720xJr;
import X.C1818730xJs;
import X.C1822560xQ3;
import X.C1822970xQi;
import X.C1823010xQm;
import X.C1823110xQw;
import X.C1823250xRA;
import X.C1826370xWC;
import X.InterfaceC1822700xQH;
import X.InterfaceC1827230xXa;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.xr.business.effect.panel.view.StickerPreferencesXRAdapter;
import com.bytedance.android.xr.business.effect.panel.view.XRSearchStickerAdapter;
import com.bytedance.android.xr.business.effect.panel.view.XRSearchStickerViewModel;
import com.bytedance.android.xr.business.effect.panel.view.XrSwitchButton;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.interaction.chain.OperationManager;
import com.bytedance.android.xr.interaction.constants.XROpPullReason;
import com.bytedance.android.xr.interaction.model.XRStickerActionFrom;
import com.bytedance.android.xr.interaction.model.XRStickerActionType;
import com.bytedance.android.xr.interaction.model.XRStickerBusinessMethod;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrStickerPanelAddFavoriteAndSearchTabExpr;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrSuccessSetting;
import com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.sticker.favorite.FavoriteViewStickerHandler;
import com.ss.android.ugc.aweme.sticker.presenter.BaseStickerModule;
import com.ss.android.ugc.aweme.sticker.presenter.DefaultStickerDataManager;
import java.lang.ref.WeakReference;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class XRStickerPanel extends AbstractC1818680xJn implements INetworkStateChangeCallback, InterfaceC1827230xXa {
    public C1823250xRA A;
    public final C1818730xJs B;
    public final Long C;
    public final XRStickerPanel$remoteMode$1 D;
    public boolean E;
    public StickerPreferencesXRAdapter F;
    public C0RVX G;
    public C1818700xJp H;
    public XRSearchStickerViewModel I;

    /* renamed from: J, reason: collision with root package name */
    public Boolean f7358J;
    public ViewGroup K;
    public final AppCompatActivity s;

    /* renamed from: t, reason: collision with root package name */
    public final FrameLayout f7359t;
    public final String u;
    public final C1813090xAm v;
    public XrRoomInfo w;
    public String x;
    public volatile XrSwitchButton y;
    public C1823110xQw z;

    @Override // X.InterfaceC1827230xXa
    public final void onAppEnterBackground() {
    }

    @Override // X.AbstractC1818680xJn, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    static {
        new Object() { // from class: X.0xJx
        };
    }

    public final BaseStickerModule LJIIIZ() {
        final C0RV4 c0rv4;
        BaseStickerModule baseStickerModule = this.l;
        if (baseStickerModule == null) {
            final DefaultStickerDataManager defaultStickerDataManager = this.h;
            if (defaultStickerDataManager == null || (c0rv4 = this.j) == null) {
                return null;
            }
            final AppCompatActivity appCompatActivity = this.s;
            BaseStickerModule baseStickerModule2 = new BaseStickerModule(appCompatActivity, defaultStickerDataManager, c0rv4) { // from class: X.0RVf
                public final InterfaceC700130RRo n;
                public final InterfaceC691960QyN o;

                @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
                public final InterfaceC700130RRo B() {
                    return this.n;
                }

                @Override // com.ss.android.ugc.aweme.sticker.presenter.BaseStickerModule
                public final C0RBT De() {
                    return C701070RVe.LIZ;
                }

                @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
                public final InterfaceC691960QyN z() {
                    return this.o;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(appCompatActivity, null, 0, false);
                    Intrinsics.checkNotNullParameter(appCompatActivity, "activity");
                    Intrinsics.checkNotNullParameter(defaultStickerDataManager, "DataManagerManager");
                    Intrinsics.checkNotNullParameter(c0rv4, "SelectedController");
                    this.n = defaultStickerDataManager;
                    this.o = c0rv4;
                }
            };
            this.l = baseStickerModule2;
            Intrinsics.areEqual(baseStickerModule, baseStickerModule2);
        }
        return this.l;
    }

    public final C1370200leR LJIIJJI() {
        C0GDR c0gdr;
        if (this.k == null && (c0gdr = (C0GDR) this.f.getValue()) != null) {
            this.k = new C1370200leR(c0gdr);
        }
        return this.k;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [X.0RVX] */
    public final void LJI() {
        BaseStickerModule baseStickerModuleLJIIIZ = LJIIIZ();
        if (baseStickerModuleLJIIIZ != null) {
            C0RVX c0rvx = this.G;
            C0RVX c0rvx2 = c0rvx;
            if (c0rvx == null) {
                final AppCompatActivity appCompatActivity = this.s;
                final DefaultStickerDataManager defaultStickerDataManager = this.h;
                Intrinsics.checkNotNull(defaultStickerDataManager);
                final StickerPreferencesXRAdapter stickerPreferencesXRAdapter = this.F;
                if (stickerPreferencesXRAdapter == null) {
                    stickerPreferencesXRAdapter = new StickerPreferencesXRAdapter();
                    this.F = stickerPreferencesXRAdapter;
                }
                final ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(this, 44);
                ?? r5 = new FavoriteViewStickerHandler(appCompatActivity, defaultStickerDataManager, stickerPreferencesXRAdapter, aLambdaS867S0100000_36) { // from class: X.0RVX
                    @Override // com.ss.android.ugc.aweme.sticker.favorite.FavoriteViewStickerHandler, X.C0RQ2
                    public final boolean LIZLLL(C700330RSi session) {
                        Intrinsics.checkNotNullParameter(session, "session");
                        return true;
                    }

                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        C699760RQd stickerMobHelper = C699760RQd.a;
                        C701030RVa favoriteStickerProcessor = C701030RVa.LIZ;
                        Intrinsics.checkNotNullParameter(appCompatActivity, "activity");
                        Intrinsics.checkNotNullParameter(defaultStickerDataManager, "stickerDataManager");
                        Intrinsics.checkNotNullParameter(stickerMobHelper, "stickerMobHelper");
                        Intrinsics.checkNotNullParameter(favoriteStickerProcessor, "favoriteStickerProcessor");
                        Intrinsics.checkNotNullParameter(stickerPreferencesXRAdapter, "stickerPreferences");
                        Intrinsics.checkNotNullParameter(aLambdaS867S0100000_36, "configureProvider");
                        super(appCompatActivity, appCompatActivity, favoriteStickerProcessor, defaultStickerDataManager, stickerMobHelper, stickerPreferencesXRAdapter, null, aLambdaS867S0100000_36, 192);
                    }
                };
                this.G = r5;
                c0rvx2 = r5;
            }
            baseStickerModuleLJIIIZ.LIZ(c0rvx2, false);
            baseStickerModuleLJIIIZ.LIZLLL();
        }
    }

    public final XRSearchStickerViewModel LJIIIIZZ() {
        C0RV4 c0rv4;
        C1370200leR c1370200leRLJIIJJI;
        if (this.I == null) {
            DefaultStickerDataManager defaultStickerDataManager = this.h;
            if (defaultStickerDataManager == null || (c0rv4 = this.j) == null || (c1370200leRLJIIJJI = LJIIJJI()) == null) {
                return null;
            }
            this.I = new XRSearchStickerViewModel(this.s, defaultStickerDataManager, c0rv4, c1370200leRLJIIJJI);
        }
        return this.I;
    }

    public final void LJIIL() {
        C1822970xQi c1822970xQi = new C1822970xQi(1, XRStickerBusinessMethod.OTHER.getValue(), XRStickerActionFrom.SELF.getValue(), 0L, XRStickerActionType.USE.getValue(), null, null, GeckoXAdapter.INVALID_BUCKET_ID, GeckoXAdapter.INVALID_BUCKET_ID, this.u, new C1823010xQm(System.currentTimeMillis(), 4), 853);
        OperationManager operationManager = OperationManager.LIZ;
        OperationManager.LIZLLL(c1822970xQi);
    }

    @Override // X.InterfaceC1827230xXa
    public final void onAppEnterForeground() throws NumberFormatException {
        ServerRoom serverRoom;
        String roomId;
        XrRoomInfo xrRoomInfo = this.w;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && (roomId = serverRoom.getRoomId()) != null) {
            long j = Long.parseLong(roomId);
            OperationManager operationManager = OperationManager.LIZ;
            OperationManager.LJ(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(j)), XROpPullReason.FOREGROUND);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1825350xUY<X.C1369710lde, androidx.fragment.app.Fragment> LJII() {
        /*
            r18 = this;
            X.0RHG r2 = new X.0RHG
            kotlin.jvm.internal.ALambdaS920S0100000_36 r1 = new kotlin.jvm.internal.ALambdaS920S0100000_36
            r0 = 7
            r3 = r18
            r1.<init>(r3, r0)
            r2.<init>(r1)
            com.ss.android.ugc.aweme.sticker.presenter.DefaultStickerDataManager r5 = r3.h
            if (r5 == 0) goto L51
            X.0RV4 r6 = r3.j
            if (r6 == 0) goto L51
            X.0leR r9 = r3.LJIIJJI()
            if (r9 == 0) goto L51
            X.0xWC r0 = r3.LJIIJ()
            if (r0 == 0) goto L51
            X.0xUS r10 = r0.LJIIL
            if (r10 == 0) goto L51
            X.0xWC r16 = r3.LJIIJ()
            if (r16 == 0) goto L51
            com.bytedance.android.xr.business.effect.panel.view.XRSearchStickerViewModel r14 = r3.LJIIIIZZ()
            if (r14 == 0) goto L51
            com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerCategoryTabView r11 = new com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerCategoryTabView
            androidx.appcompat.app.AppCompatActivity r12 = r3.s
            X.0RSW r4 = new X.0RSW
            X.0RQd r7 = X.C699760RQd.a
            X.0RGw r8 = X.C697350RGw.LIZ
            r4.<init>(r5, r6, r7, r8, r9, r10)
            kotlin.jvm.internal.ALambdaS867S0100000_36 r1 = new kotlin.jvm.internal.ALambdaS867S0100000_36
            r0 = 43
            r1.<init>(r3, r0)
            r13 = r12
            r15 = r4
            r17 = r1
            r11.<init>(r12, r13, r14, r15, r16, r17)
            java.lang.String r0 = "sticker_category:search"
            r2.LIZ(r0, r11)
        L51:
            X.0xRA r0 = r3.A
            if (r0 != 0) goto L6d
            com.ss.android.ugc.aweme.sticker.presenter.DefaultStickerDataManager r5 = r3.h
            if (r5 == 0) goto L76
            X.0xRA r4 = new X.0xRA
            androidx.appcompat.app.AppCompatActivity r1 = r3.s
            com.bytedance.android.xr.business.effect.panel.view.StickerPreferencesXRAdapter r0 = r3.F
            if (r0 != 0) goto L68
            com.bytedance.android.xr.business.effect.panel.view.StickerPreferencesXRAdapter r0 = new com.bytedance.android.xr.business.effect.panel.view.StickerPreferencesXRAdapter
            r0.<init>()
            r3.F = r0
        L68:
            r4.<init>(r1, r5, r0)
            r3.A = r4
        L6d:
            X.0xRA r1 = r3.A
            if (r1 == 0) goto L76
            java.lang.String r0 = "sticker_category:favorite"
            r2.LIZ(r0, r1)
        L76:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.effect.panel.XRStickerPanel.LJII():X.0xUY");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1826370xWC LJIIJ() {
        C1370200leR c1370200leRLJIIJJI;
        C1818720xJr c1818720xJr;
        if (this.f3761m == null) {
            DefaultStickerDataManager defaultStickerDataManager = this.h;
            if (defaultStickerDataManager == null || (c1370200leRLJIIJJI = LJIIJJI()) == null) {
                return null;
            }
            C1826370xWC c1826370xWC = new C1826370xWC(0, 0 == true ? 1 : 0, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, ((Number) XrStickerPanelAddFavoriteAndSearchTabExpr.LIZ.getValue()).intValue(), 0L, 0 == true ? 1 : 0, 0 == true ? 1 : 0, true, 0 == true ? 1 : 0, 0.0f, 982911);
            C1818720xJr c1818720xJr2 = c1826370xWC.LJIILIIL;
            if (c1818720xJr2 != null) {
                c1818720xJr2.LIZ = true;
                c1818720xJr2.LIZIZ = KeyboardUtils.getKeyBoardHeightInPx();
            }
            XRSearchStickerViewModel xRSearchStickerViewModelLJIIIIZZ = LJIIIIZZ();
            if (xRSearchStickerViewModelLJIIIIZZ != null && (c1818720xJr = c1826370xWC.LJIILIIL) != null) {
                AppCompatActivity appCompatActivity = this.s;
                c1818720xJr.LIZJ = new XRSearchStickerAdapter(appCompatActivity, appCompatActivity, defaultStickerDataManager, c1370200leRLJIIJJI, xRSearchStickerViewModelLJIIIIZZ, c1826370xWC.LJIIL, new MutableLiveData(), AFLambdaS334S0000000_36.get$arr$(64));
            }
            this.f3761m = c1826370xWC;
        }
        return this.f3761m;
    }

    public final void release() {
        this.o = "";
        DefaultStickerDataManager defaultStickerDataManager = this.h;
        if (defaultStickerDataManager != null) {
            defaultStickerDataManager.onDestroy();
        }
        this.a.getLifecycle().removeObserver(this);
        if (!XrSuccessSetting.LIZIZ()) {
            OperationManager operationManager = OperationManager.LIZ;
            InterfaceC1822700xQH interfaceC1822700xQHLIZJ = OperationManager.LIZJ(1);
            if (interfaceC1822700xQHLIZJ != null) {
                interfaceC1822700xQHLIZJ.LJFF();
            }
            OperationManager.LIZLLL.remove(1);
        }
        C1814920xDj.LIZ.getClass();
        WeakReference<XrRoomInfo> weakReference = C1814920xDj.LIZIZ;
        if (weakReference != null) {
            weakReference.clear();
        }
        C1814920xDj.LIZIZ = null;
        this.w = null;
        XQContextImpl.LJIIIIZZ().LJI(this);
        XQContextImpl.LJIIIIZZ().LIZJ(this);
    }

    @Override // com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback
    public final void LIZ(INetworkStateChangeCallback.NetworkType type) {
        XrRoomInfo xrRoomInfo;
        ServerRoom serverRoom;
        String roomId;
        Intrinsics.checkNotNullParameter(type, "type");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetworkStateChange type: ");
        sb.append(type);
        sb.append(", currentIsNetworkAvailable: ");
        sb.append(this.E);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] XRStickerPanel", StringBuilderCache.release(sb), 1);
        if (type == INetworkStateChangeCallback.NetworkType.NONE) {
            this.E = false;
            return;
        }
        if (!this.E && (xrRoomInfo = this.w) != null && (serverRoom = xrRoomInfo.LIZJ) != null && (roomId = serverRoom.getRoomId()) != null) {
            OperationManager operationManager = OperationManager.LIZ;
            OperationManager.LJ(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(Long.parseLong(roomId))), XROpPullReason.NETWORK);
        }
        this.E = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.android.xr.business.effect.panel.XRStickerPanel$remoteMode$1] */
    public XRStickerPanel(XrAvCallActivity appActivity, FrameLayout mRootView, String panel, C1813090xAm config, XrRoomInfo xrRoomInfo) {
        Long lValueOf;
        ServerRoomParticipant serverRoomParticipantLJFF;
        super(appActivity, panel, mRootView, config);
        Intrinsics.checkNotNullParameter(appActivity, "appActivity");
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(config, "config");
        this.s = appActivity;
        this.f7359t = mRootView;
        this.u = panel;
        this.v = config;
        this.w = xrRoomInfo;
        this.x = "";
        this.B = new C1818730xJs();
        XrRoomInfo xrRoomInfo2 = this.w;
        if (xrRoomInfo2 != null && (serverRoomParticipantLJFF = xrRoomInfo2.LJFF()) != null) {
            lValueOf = Long.valueOf(serverRoomParticipantLJFF.getUserImUid());
        } else {
            lValueOf = null;
        }
        this.C = lValueOf;
        this.D = new Function0<Boolean>() { // from class: com.bytedance.android.xr.business.effect.panel.XRStickerPanel$remoteMode$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean remoteMode;
                XrSwitchButton xrSwitchButton = this.this$0.y;
                if (xrSwitchButton != null) {
                    remoteMode = xrSwitchButton.getRemoteMode();
                } else {
                    remoteMode = false;
                }
                return Boolean.valueOf(remoteMode);
            }
        };
        this.E = true;
    }
}
