package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar;

import O.O;
import X.AnonymousClass1454;
import X.C02Y5;
import X.C09C4;
import X.C09CE;
import X.C09DR;
import X.C0VSS;
import X.C1081320e8V;
import X.C1085510eFG;
import X.C1679480thH;
import X.C1689490txQ;
import X.C1690690tzM;
import X.C16EO;
import X.C2249061Cth;
import X.C2297808sf;
import X.C2300408t5;
import X.C2307808uH;
import X.C23676099j;
import X.C23677099k;
import X.InterfaceC1684230tow;
import X.InterfaceC1684460tpJ;
import X.InterfaceC2302008tL;
import X.InterfaceC23680099n;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ott.sourceui.api.live.base.ScreenMode;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.RoomStruct;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeNewExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.network.MultiDeviceResumePostman;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeNewManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutStrategyExp;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeTimingCloseConfig;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.AdMorePanelModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.MorePanelModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.BgPlaySettingsModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.MorePanelModule2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class LandscapeMoreIconPresenter extends LandscapeSimplePresenter implements InterfaceC23680099n {
    public Aweme f;
    public C23677099k g;
    public C23676099j h;

    @Override // X.InterfaceC23680099n
    public final LandscapeFeedItem LJIIZILJ() {
        return LLJLILLLLZIIL();
    }

    @Override // X.InterfaceC23680099n
    public final void LJJJIL() {
        LLJLLL().V2.setValue(new C2300408t5());
    }

    @Override // X.InterfaceC23680099n
    public final void LJJJJJL() {
        LLJLLL().V2.setValue(new C2300408t5());
    }

    @Override // X.InterfaceC23680099n
    public final void LJJJJLI() {
        LLJLLL().V2.setValue(new C2300408t5());
    }

    @Override // X.InterfaceC23680099n
    public final void LJJJJLL() {
        LLJLLL().V2.setValue(new C2300408t5());
    }

    @Override // X.InterfaceC23680099n
    public final void LJJZZI() {
        LLJLLL().V2.setValue(new C2300408t5());
    }

    @Override // X.InterfaceC23680099n
    public final void LLII() {
        LLJLLL().V2.setValue(new C2300408t5());
    }

    @Override // X.InterfaceC23680099n
    public final LandscapeFeedItem LLJJIJIL() {
        LandscapeFeedItem landscapeFeedItem = new LandscapeFeedItem();
        landscapeFeedItem.setAweme(this.f);
        return landscapeFeedItem;
    }

    @Override // X.InterfaceC23680099n
    public final void closePanel() {
        LLJLLL().V2.setValue(new C2300408t5());
    }

    @Override // X.InterfaceC2302308tO
    public final void onHide() {
        LLJLLL().l.setValue(Boolean.FALSE);
    }

    @Override // X.InterfaceC2302308tO
    public final void onShow() {
        LLJLLL().l.setValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
        this.f = null;
    }

    @Override // X.InterfaceC23680099n
    public final void LJJII() {
        LLJLLL().j.setValue(Boolean.TRUE);
        LLJLLL().V2.setValue(new C2300408t5());
        Aweme aweme = LLJLILLLLZIIL().getAweme();
        if (aweme != null) {
            C09CE.LJIILIIL(aweme, LLJLILLLLZIIL().isFirst(), LLJLIL().g1, LLJJL());
        }
    }

    @Override // X.InterfaceC23680099n
    public final void LLFFF() {
        LLJLLL().V2.setValue(new C2300408t5());
        final LandscapeFeedItem landscapeFeedItem = LLJLIL().A;
        if (landscapeFeedItem != null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LandscapeMoreIconPresenter_clickBgPlaySettings");
            transmitHandler.postDelayed(new Runnable() { // from class: X.096m
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r1v3, types: [X.096l] */
                @Override // java.lang.Runnable
                public final void run() {
                    C23600096l c23600096l;
                    MutableLiveData<InterfaceC2302008tL> mutableLiveData = this.a.LLJLLL().V2;
                    LandscapeFeedItem feedModel = landscapeFeedItem;
                    Intrinsics.checkNotNullParameter(feedModel, "feedModel");
                    C23602096n c23602096n = new C23602096n(feedModel);
                    C23600096l c23600096l2 = c23602096n.b;
                    if (c23600096l2 == null) {
                        ?? r1 = new InterfaceC2302008tL(c23602096n) { // from class: X.096l
                            public final InterfaceC23603096o LIZ;
                            public final int LIZIZ;
                            public final String LIZJ;
                            public final C23599096k LIZLLL;

                            @Override // X.InterfaceC2302008tL
                            public final C2302208tN getFragment() {
                                return this.LIZLLL;
                            }

                            @Override // X.InterfaceC2302008tL
                            public final InterfaceC2302308tO getProxy() {
                                return this.LIZ;
                            }

                            @Override // X.InterfaceC2302008tL
                            public final String getTag() {
                                return this.LIZJ;
                            }

                            @Override // X.InterfaceC2302008tL
                            public final int getType() {
                                return this.LIZIZ;
                            }

                            @Override // X.InterfaceC2302008tL
                            public final void onHidden() {
                                C2302108tM.LIZ(this);
                            }

                            @Override // X.InterfaceC2302008tL
                            public final void onHide() {
                                C2302108tM.LIZIZ(this);
                            }

                            @Override // X.InterfaceC2302008tL
                            public final void onShow() {
                                C2302108tM.LIZJ(this);
                            }

                            /* JADX WARN: Type inference failed for: r0v3, types: [X.096k] */
                            {
                                Intrinsics.checkNotNullParameter(c23602096n, "proxy");
                                this.LIZ = c23602096n;
                                this.LIZIZ = 1;
                                this.LIZJ = "bg_play_settings_panel";
                                this.LIZLLL = new C2302208tN<InterfaceC23603096o>() { // from class: X.096k
                                    public final QUIManager d = new QUIManager();
                                    public boolean e;

                                    @Override // X.C2302208tN, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                                    public final String getSceneFullName() {
                                        return "com/ss/android/ugc/aweme/longervideo/landscape/home/newui/uimodule/panel/bgplay/LandscapeBgPlaySettingsFragment";
                                    }

                                    @Override // X.C2302208tN, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                                    public final String getSceneSimpleName() {
                                        return "LandscapeBgPlaySettingsFragment";
                                    }

                                    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                                    public final void onDestroyView() throws JSONException {
                                        super.onDestroyView();
                                        if (this.e) {
                                            this.e = false;
                                            this.d.unbind(BgPlaySettingsModule.class);
                                        }
                                    }

                                    @Override // X.C2302208tN
                                    public final void onPanelShow() {
                                        MutableLiveData<Boolean> mutableLiveData2;
                                        MutableLiveData<Boolean> mutableLiveData3;
                                        C2291508re c2291508re = (C2291508re) C09CR.LIZ(this.d, C2291508re.class);
                                        if (c2291508re != null && (mutableLiveData3 = c2291508re.a) != null) {
                                            mutableLiveData3.setValue(Boolean.TRUE);
                                        }
                                        C2299608sx c2299608sx = (C2299608sx) C09CR.LIZ(this.d, C2299608sx.class);
                                        if (c2299608sx != null && (mutableLiveData2 = c2299608sx.a) != null) {
                                            mutableLiveData2.setValue(Boolean.TRUE);
                                        }
                                    }

                                    @Override // X.C2302208tN
                                    public final void uV() {
                                        MutableLiveData<Boolean> mutableLiveData2;
                                        MutableLiveData<Boolean> mutableLiveData3;
                                        C2291508re c2291508re = (C2291508re) C09CR.LIZ(this.d, C2291508re.class);
                                        if (c2291508re != null && (mutableLiveData3 = c2291508re.a) != null) {
                                            mutableLiveData3.setValue(Boolean.FALSE);
                                        }
                                        C2299608sx c2299608sx = (C2299608sx) C09CR.LIZ(this.d, C2299608sx.class);
                                        if (c2299608sx != null && (mutableLiveData2 = c2299608sx.a) != null) {
                                            mutableLiveData2.setValue(Boolean.FALSE);
                                        }
                                    }

                                    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                                    public final void onCreate(Bundle bundle) {
                                        super.onCreate(bundle);
                                        Context context = getContext();
                                        if (context != null) {
                                            this.d.init(new BgPlaySettingsModule(), context, this);
                                        }
                                    }

                                    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                                    public final void onViewCreated(View view, Bundle bundle) {
                                        LandscapeFeedItem landscapeFeedItemLJIIZILJ;
                                        Intrinsics.checkNotNullParameter(view, "view");
                                        super.onViewCreated(view, bundle);
                                        InterfaceC23603096o interfaceC23603096o = (InterfaceC23603096o) this.c;
                                        if (interfaceC23603096o != null && (landscapeFeedItemLJIIZILJ = interfaceC23603096o.LJIIZILJ()) != null) {
                                            this.d.bind(BgPlaySettingsModule.class, landscapeFeedItemLJIIZILJ);
                                            this.e = true;
                                        }
                                    }

                                    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
                                    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
                                        Intrinsics.checkNotNullParameter(inflater, "inflater");
                                        return this.d.rootView();
                                    }
                                };
                            }
                        };
                        c23602096n.b = r1;
                        c23600096l = r1;
                    } else {
                        Intrinsics.checkNotNull(c23600096l2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.bgplay.LandscapeBgPlaySettingsPanel");
                        c23600096l = c23600096l2;
                    }
                    mutableLiveData.setValue(c23600096l);
                }
            }, 400L);
        }
    }

    @Override // X.InterfaceC23680099n
    public final void LJJJZ() {
        Aweme aweme = LLJJIJIL().getAweme();
        if (aweme == null) {
            return;
        }
        ShareService shareService = ShareProxyService.shareService();
        FragmentActivity activity = getFragment().getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
        SharePackage aweme2 = shareService.parseAweme(activity, aweme, 0, LLJLIL().g1, "more");
        ShareDependService.LIZ.getClass();
        SheetAction sheetActionLJJJJJL = C1081320e8V.LIZ().LJJJJJL(aweme);
        if (sheetActionLJJJJJL != null && sheetActionLJJJJJL.enable()) {
            FragmentActivity activity2 = getFragment().getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type android.app.Activity");
            sheetActionLJJJJJL.execute(activity2, aweme2);
        }
        LLJLLL().V2.setValue(new C2300408t5());
    }

    @Override // X.InterfaceC23680099n
    public final void LJLI() {
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        iDanmakuServiceLIZ.I(getQContext().activity(), LLJLILLLLZIIL().getAweme(), LLJLIL().g1, LLJLIL().k4, "danmaku_pub", new ALambdaS835S0100000_4(this, 393));
        LLJLLL().C.setValue(Boolean.TRUE);
        LLJLLL().V2.setValue(new C2300408t5());
    }

    @Override // X.InterfaceC23680099n
    public final void LLJ() {
        String str;
        Aweme aweme = LLJJIJIL().getAweme();
        if (aweme == null) {
            return;
        }
        ShareService shareService = ShareProxyService.shareService();
        FragmentActivity activity = getFragment().getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
        SharePackage aweme2 = shareService.parseAweme(activity, aweme, 0, LLJLIL().g1, "more");
        C1085510eFG c1085510eFGLJIJI = ShareProxyService.extService().LJIJI(aweme);
        aweme2.getExtras().putString("share_panel_type", "type_landscape");
        Bundle extras = aweme2.getExtras();
        C09C4 value = LLJL().H.getValue();
        if (value != null && value.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        extras.putString("is_fitscreen", str);
        if (c1085510eFGLJIJI != null) {
            FragmentActivity activity2 = getFragment().getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type android.app.Activity");
            c1085510eFGLJIJI.execute(activity2, aweme2);
        }
        LLJLLL().V2.setValue(new C2300408t5());
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.08tL, X.099k] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.08tL, X.099k] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.08tL, X.099j] */
    public final InterfaceC2302008tL LLJZIJLIL() {
        boolean z;
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        if (anonymousClass1454.LJIIJJI(LLJLILLLLZIIL().getAweme(), LLJLIL().y1) && !anonymousClass1454.LJFF()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            InterfaceC1684460tpJ interfaceC1684460tpJLIZJ = anonymousClass1454.LIZJ(getQContext().activity(), LLJLILLLLZIIL().getAweme(), false);
            if (interfaceC1684460tpJLIZJ != null) {
                Aweme awemeLJI = interfaceC1684460tpJLIZJ.LJI();
                if (interfaceC1684460tpJLIZJ.LJIIIZ() && awemeLJI != null) {
                    this.f = awemeLJI;
                    C23676099j c23676099j = this.h;
                    if (c23676099j == null) {
                        ?? r1 = new InterfaceC2302008tL(this) { // from class: X.099j
                            public final InterfaceC23680099n LIZ;
                            public final int LIZIZ;
                            public final String LIZJ;
                            public final C23675099i LIZLLL;

                            @Override // X.InterfaceC2302008tL
                            public final C2302208tN getFragment() {
                                return this.LIZLLL;
                            }

                            @Override // X.InterfaceC2302008tL
                            public final InterfaceC2302308tO getProxy() {
                                return this.LIZ;
                            }

                            @Override // X.InterfaceC2302008tL
                            public final String getTag() {
                                return this.LIZJ;
                            }

                            @Override // X.InterfaceC2302008tL
                            public final int getType() {
                                return this.LIZIZ;
                            }

                            @Override // X.InterfaceC2302008tL
                            public final void onHidden() {
                                C2302108tM.LIZ(this);
                            }

                            @Override // X.InterfaceC2302008tL
                            public final void onHide() {
                                C2302108tM.LIZIZ(this);
                            }

                            @Override // X.InterfaceC2302008tL
                            public final void onShow() {
                                C2302108tM.LIZJ(this);
                            }

                            /* JADX WARN: Type inference failed for: r0v3, types: [X.099i] */
                            {
                                Intrinsics.checkNotNullParameter(this, "proxy");
                                this.LIZ = this;
                                this.LIZIZ = 1;
                                this.LIZJ = "ad_more_panel";
                                this.LIZLLL = new C2302208tN<InterfaceC23680099n>() { // from class: X.099i
                                    public final QUIManager d = new QUIManager();
                                    public C05UZ e;
                                    public boolean f;

                                    @Override // X.C2302208tN, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                                    public final String getSceneFullName() {
                                        return "com/ss/android/ugc/aweme/longervideo/landscape/home/newui/uimodule/panel/more/LandscapeAdMoreFragment";
                                    }

                                    @Override // X.C2302208tN, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                                    public final String getSceneSimpleName() {
                                        return "LandscapeAdMoreFragment";
                                    }

                                    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                                    public final void onDestroyView() throws JSONException {
                                        super.onDestroyView();
                                        if (this.f) {
                                            this.f = false;
                                            this.d.unbind(AdMorePanelModule.class);
                                        }
                                    }

                                    @Override // X.C2302208tN
                                    public final void onPanelShow() {
                                        MutableLiveData<Boolean> mutableLiveData;
                                        MutableLiveData<Boolean> mutableLiveData2;
                                        MutableLiveData<Boolean> mutableLiveData3;
                                        C05UZ c05uz = this.e;
                                        if (c05uz != null && (mutableLiveData3 = c05uz.p) != null) {
                                            mutableLiveData3.setValue(Boolean.TRUE);
                                        }
                                        C2291508re c2291508re = (C2291508re) C09CR.LIZ(this.d, C2291508re.class);
                                        if (c2291508re != null && (mutableLiveData2 = c2291508re.a) != null) {
                                            mutableLiveData2.setValue(Boolean.TRUE);
                                        }
                                        C2299608sx c2299608sx = (C2299608sx) C09CR.LIZ(this.d, C2299608sx.class);
                                        if (c2299608sx != null && (mutableLiveData = c2299608sx.a) != null) {
                                            mutableLiveData.setValue(Boolean.TRUE);
                                        }
                                    }

                                    @Override // X.C2302208tN
                                    public final void uV() {
                                        MutableLiveData<Boolean> mutableLiveData;
                                        MutableLiveData<Boolean> mutableLiveData2;
                                        MutableLiveData<Boolean> mutableLiveData3;
                                        C05UZ c05uz = this.e;
                                        if (c05uz != null && (mutableLiveData3 = c05uz.p) != null) {
                                            mutableLiveData3.setValue(Boolean.FALSE);
                                        }
                                        C2291508re c2291508re = (C2291508re) C09CR.LIZ(this.d, C2291508re.class);
                                        if (c2291508re != null && (mutableLiveData2 = c2291508re.a) != null) {
                                            mutableLiveData2.setValue(Boolean.FALSE);
                                        }
                                        C2299608sx c2299608sx = (C2299608sx) C09CR.LIZ(this.d, C2299608sx.class);
                                        if (c2299608sx != null && (mutableLiveData = c2299608sx.a) != null) {
                                            mutableLiveData.setValue(Boolean.FALSE);
                                        }
                                    }

                                    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                                    public final void onCreate(Bundle bundle) {
                                        super.onCreate(bundle);
                                        Context context = getContext();
                                        if (context != null) {
                                            this.d.init(new AdMorePanelModule(), context, this);
                                        }
                                    }

                                    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                                    public final void onViewCreated(View view, Bundle bundle) {
                                        LandscapeFeedItem landscapeFeedItemLLJJIJIL;
                                        MutableLiveData<Boolean> mutableLiveData;
                                        MutableLiveData<Boolean> mutableLiveData2;
                                        MutableLiveData<Boolean> mutableLiveData3;
                                        MutableLiveData<Boolean> mutableLiveData4;
                                        Intrinsics.checkNotNullParameter(view, "view");
                                        super.onViewCreated(view, bundle);
                                        InterfaceC23680099n interfaceC23680099n = (InterfaceC23680099n) this.c;
                                        if (interfaceC23680099n != null && (landscapeFeedItemLLJJIJIL = interfaceC23680099n.LLJJIJIL()) != null) {
                                            C05UZ c05uz = (C05UZ) ViewModelProviders.of(this).get(C05UZ.class);
                                            this.e = c05uz;
                                            if (c05uz != null && (mutableLiveData4 = c05uz.q) != null) {
                                                mutableLiveData4.observe(this, new C1172504bY(new ALambdaS888S0100000_4(this, 439)));
                                            }
                                            C05UZ c05uz2 = this.e;
                                            if (c05uz2 != null && (mutableLiveData3 = c05uz2.r) != null) {
                                                mutableLiveData3.observe(this, new C1172504bY(new ALambdaS888S0100000_4(this, 440)));
                                            }
                                            C05UZ c05uz3 = this.e;
                                            if (c05uz3 != null && (mutableLiveData2 = c05uz3.s) != null) {
                                                mutableLiveData2.observe(this, new C1172504bY(new ALambdaS888S0100000_4(this, 441)));
                                            }
                                            this.d.bind(AdMorePanelModule.class, landscapeFeedItemLLJJIJIL);
                                            this.f = true;
                                            C05UZ c05uz4 = this.e;
                                            if (c05uz4 != null && (mutableLiveData = c05uz4.p) != null) {
                                                mutableLiveData.setValue(Boolean.TRUE);
                                            }
                                        }
                                    }

                                    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
                                    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
                                        Intrinsics.checkNotNullParameter(inflater, "inflater");
                                        return this.d.rootView();
                                    }
                                };
                            }
                        };
                        this.h = r1;
                        return r1;
                    }
                    Intrinsics.checkNotNull(c23676099j, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.LandscapeAdMorePanel");
                    return c23676099j;
                }
            }
            C23677099k c23677099k = this.g;
            if (c23677099k == null) {
                ?? r0 = new InterfaceC2302008tL(this) { // from class: X.099k
                    public final InterfaceC23680099n LIZ;
                    public final int LIZIZ;
                    public final String LIZJ;
                    public final C23678099l LIZLLL;

                    @Override // X.InterfaceC2302008tL
                    public final C2302208tN getFragment() {
                        return this.LIZLLL;
                    }

                    @Override // X.InterfaceC2302008tL
                    public final InterfaceC2302308tO getProxy() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC2302008tL
                    public final String getTag() {
                        return this.LIZJ;
                    }

                    @Override // X.InterfaceC2302008tL
                    public final int getType() {
                        return this.LIZIZ;
                    }

                    @Override // X.InterfaceC2302008tL
                    public final void onHidden() {
                        C2302108tM.LIZ(this);
                    }

                    @Override // X.InterfaceC2302008tL
                    public final void onHide() {
                        C2302108tM.LIZIZ(this);
                    }

                    @Override // X.InterfaceC2302008tL
                    public final void onShow() {
                        C2302108tM.LIZJ(this);
                    }

                    /* JADX WARN: Type inference failed for: r0v3, types: [X.099l] */
                    {
                        Intrinsics.checkNotNullParameter(this, "proxy");
                        this.LIZ = this;
                        this.LIZIZ = 1;
                        this.LIZJ = "more_panel";
                        this.LIZLLL = new C2302208tN<InterfaceC23680099n>() { // from class: X.099l
                            public final QUIManager d = new QUIManager();
                            public C05UZ e;
                            public boolean f;
                            public boolean g;

                            @Override // X.C2302208tN, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                            public final String getSceneFullName() {
                                return "com/ss/android/ugc/aweme/longervideo/landscape/home/newui/uimodule/panel/more/LandscapeMoreFragment";
                            }

                            @Override // X.C2302208tN, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                            public final String getSceneSimpleName() {
                                return "LandscapeMoreFragment";
                            }

                            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                            public final void onDestroyView() throws JSONException {
                                super.onDestroyView();
                                if (this.g) {
                                    this.g = false;
                                    if (this.f) {
                                        this.d.unbind(MorePanelModule2.class);
                                    } else {
                                        this.d.unbind(MorePanelModule.class);
                                    }
                                }
                            }

                            @Override // X.C2302208tN
                            public final void onPanelShow() {
                                MutableLiveData<Boolean> mutableLiveData;
                                MutableLiveData<Boolean> mutableLiveData2;
                                MutableLiveData<Boolean> mutableLiveData3;
                                C05UZ c05uz = this.e;
                                if (c05uz != null && (mutableLiveData3 = c05uz.p) != null) {
                                    mutableLiveData3.setValue(Boolean.TRUE);
                                }
                                C2291508re c2291508re = (C2291508re) C09CR.LIZ(this.d, C2291508re.class);
                                if (c2291508re != null && (mutableLiveData2 = c2291508re.a) != null) {
                                    mutableLiveData2.setValue(Boolean.TRUE);
                                }
                                C2299608sx c2299608sx = (C2299608sx) C09CR.LIZ(this.d, C2299608sx.class);
                                if (c2299608sx != null && (mutableLiveData = c2299608sx.a) != null) {
                                    mutableLiveData.setValue(Boolean.TRUE);
                                }
                            }

                            @Override // X.C2302208tN
                            public final void uV() {
                                MutableLiveData<Boolean> mutableLiveData;
                                MutableLiveData<Boolean> mutableLiveData2;
                                MutableLiveData<Boolean> mutableLiveData3;
                                C05UZ c05uz = this.e;
                                if (c05uz != null && (mutableLiveData3 = c05uz.p) != null) {
                                    mutableLiveData3.setValue(Boolean.FALSE);
                                }
                                C2291508re c2291508re = (C2291508re) C09CR.LIZ(this.d, C2291508re.class);
                                if (c2291508re != null && (mutableLiveData2 = c2291508re.a) != null) {
                                    mutableLiveData2.setValue(Boolean.FALSE);
                                }
                                C2299608sx c2299608sx = (C2299608sx) C09CR.LIZ(this.d, C2299608sx.class);
                                if (c2299608sx != null && (mutableLiveData = c2299608sx.a) != null) {
                                    mutableLiveData.setValue(Boolean.FALSE);
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                            public final void onCreate(Bundle bundle) {
                                LandscapeFeedItem landscapeFeedItemLJIIZILJ;
                                boolean z2;
                                super.onCreate(bundle);
                                InterfaceC23680099n interfaceC23680099n = (InterfaceC23680099n) this.c;
                                if (interfaceC23680099n != null) {
                                    landscapeFeedItemLJIIZILJ = interfaceC23680099n.LJIIZILJ();
                                } else {
                                    landscapeFeedItemLJIIZILJ = null;
                                }
                                boolean zLJ = C2315108vS.LJ(landscapeFeedItemLJIIZILJ);
                                if (LandscapeLayoutStrategyExp.LIZ() && !zLJ) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                this.f = z2;
                                Context context = getContext();
                                if (context != null) {
                                    if (this.f) {
                                        this.d.init(new MorePanelModule2(), context, this);
                                    } else {
                                        this.d.init(new MorePanelModule(), context, this);
                                    }
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                            public final void onViewCreated(View view, Bundle bundle) {
                                LandscapeFeedItem landscapeFeedItemLJIIZILJ;
                                MutableLiveData<Boolean> mutableLiveData;
                                MutableLiveData<Boolean> mutableLiveData2;
                                MutableLiveData<Boolean> mutableLiveData3;
                                MutableLiveData<Boolean> mutableLiveData4;
                                MutableLiveData<Boolean> mutableLiveData5;
                                MutableLiveData<Boolean> mutableLiveData6;
                                MutableLiveData<Boolean> mutableLiveData7;
                                MutableLiveData<Boolean> mutableLiveData8;
                                MutableLiveData<Boolean> mutableLiveData9;
                                MutableLiveData<Boolean> mutableLiveData10;
                                MutableLiveData<Boolean> mutableLiveData11;
                                MutableLiveData<Boolean> mutableLiveData12;
                                MutableLiveData<Boolean> mutableLiveData13;
                                MutableLiveData<Boolean> mutableLiveData14;
                                MutableLiveData<Boolean> mutableLiveData15;
                                MutableLiveData<Boolean> mutableLiveData16;
                                Intrinsics.checkNotNullParameter(view, "view");
                                super.onViewCreated(view, bundle);
                                InterfaceC23680099n interfaceC23680099n = (InterfaceC23680099n) this.c;
                                if (interfaceC23680099n != null && (landscapeFeedItemLJIIZILJ = interfaceC23680099n.LJIIZILJ()) != null) {
                                    C05UZ c05uz = (C05UZ) ViewModelProviders.of(this).get(C05UZ.class);
                                    this.e = c05uz;
                                    if (c05uz != null && (mutableLiveData16 = c05uz.a) != null) {
                                        mutableLiveData16.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 448)));
                                    }
                                    C05UZ c05uz2 = this.e;
                                    if (c05uz2 != null && (mutableLiveData15 = c05uz2.c) != null) {
                                        mutableLiveData15.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 449)));
                                    }
                                    C05UZ c05uz3 = this.e;
                                    if (c05uz3 != null && (mutableLiveData14 = c05uz3.d) != null) {
                                        mutableLiveData14.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 450)));
                                    }
                                    C05UZ c05uz4 = this.e;
                                    if (c05uz4 != null && (mutableLiveData13 = c05uz4.e) != null) {
                                        mutableLiveData13.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 451)));
                                    }
                                    C05UZ c05uz5 = this.e;
                                    if (c05uz5 != null && (mutableLiveData12 = c05uz5.b) != null) {
                                        mutableLiveData12.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 452)));
                                    }
                                    C05UZ c05uz6 = this.e;
                                    if (c05uz6 != null && (mutableLiveData11 = c05uz6.f) != null) {
                                        mutableLiveData11.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 453)));
                                    }
                                    C05UZ c05uz7 = this.e;
                                    if (c05uz7 != null && (mutableLiveData10 = c05uz7.g) != null) {
                                        mutableLiveData10.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 454)));
                                    }
                                    C05UZ c05uz8 = this.e;
                                    if (c05uz8 != null && (mutableLiveData9 = c05uz8.h) != null) {
                                        mutableLiveData9.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 455)));
                                    }
                                    C05UZ c05uz9 = this.e;
                                    if (c05uz9 != null && (mutableLiveData8 = c05uz9.i) != null) {
                                        mutableLiveData8.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 456)));
                                    }
                                    C05UZ c05uz10 = this.e;
                                    if (c05uz10 != null && (mutableLiveData7 = c05uz10.o) != null) {
                                        mutableLiveData7.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 442)));
                                    }
                                    C05UZ c05uz11 = this.e;
                                    if (c05uz11 != null && (mutableLiveData6 = c05uz11.j) != null) {
                                        mutableLiveData6.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 443)));
                                    }
                                    C05UZ c05uz12 = this.e;
                                    if (c05uz12 != null && (mutableLiveData5 = c05uz12.k) != null) {
                                        mutableLiveData5.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 444)));
                                    }
                                    C05UZ c05uz13 = this.e;
                                    if (c05uz13 != null && (mutableLiveData4 = c05uz13.l) != null) {
                                        mutableLiveData4.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 445)));
                                    }
                                    C05UZ c05uz14 = this.e;
                                    if (c05uz14 != null && (mutableLiveData3 = c05uz14.f1181m) != null) {
                                        mutableLiveData3.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 446)));
                                    }
                                    C05UZ c05uz15 = this.e;
                                    if (c05uz15 != null && (mutableLiveData2 = c05uz15.n) != null) {
                                        mutableLiveData2.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 447)));
                                    }
                                    if (this.f) {
                                        this.d.bind(MorePanelModule2.class, landscapeFeedItemLJIIZILJ);
                                    } else {
                                        this.d.bind(MorePanelModule.class, landscapeFeedItemLJIIZILJ);
                                    }
                                    this.g = true;
                                    C05UZ c05uz16 = this.e;
                                    if (c05uz16 != null && (mutableLiveData = c05uz16.p) != null) {
                                        mutableLiveData.setValue(Boolean.TRUE);
                                    }
                                }
                            }

                            @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
                            public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
                                Intrinsics.checkNotNullParameter(inflater, "inflater");
                                return this.d.rootView();
                            }
                        };
                    }
                };
                this.g = r0;
                return r0;
            }
            Intrinsics.checkNotNull(c23677099k, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.LandscapeMorePanel");
            return c23677099k;
        }
        C23677099k c23677099k2 = this.g;
        if (c23677099k2 == null) {
            ?? r02 = new InterfaceC2302008tL(this) { // from class: X.099k
                public final InterfaceC23680099n LIZ;
                public final int LIZIZ;
                public final String LIZJ;
                public final C23678099l LIZLLL;

                @Override // X.InterfaceC2302008tL
                public final C2302208tN getFragment() {
                    return this.LIZLLL;
                }

                @Override // X.InterfaceC2302008tL
                public final InterfaceC2302308tO getProxy() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC2302008tL
                public final String getTag() {
                    return this.LIZJ;
                }

                @Override // X.InterfaceC2302008tL
                public final int getType() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC2302008tL
                public final void onHidden() {
                    C2302108tM.LIZ(this);
                }

                @Override // X.InterfaceC2302008tL
                public final void onHide() {
                    C2302108tM.LIZIZ(this);
                }

                @Override // X.InterfaceC2302008tL
                public final void onShow() {
                    C2302108tM.LIZJ(this);
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [X.099l] */
                {
                    Intrinsics.checkNotNullParameter(this, "proxy");
                    this.LIZ = this;
                    this.LIZIZ = 1;
                    this.LIZJ = "more_panel";
                    this.LIZLLL = new C2302208tN<InterfaceC23680099n>() { // from class: X.099l
                        public final QUIManager d = new QUIManager();
                        public C05UZ e;
                        public boolean f;
                        public boolean g;

                        @Override // X.C2302208tN, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneFullName() {
                            return "com/ss/android/ugc/aweme/longervideo/landscape/home/newui/uimodule/panel/more/LandscapeMoreFragment";
                        }

                        @Override // X.C2302208tN, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneSimpleName() {
                            return "LandscapeMoreFragment";
                        }

                        @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                        public final void onDestroyView() throws JSONException {
                            super.onDestroyView();
                            if (this.g) {
                                this.g = false;
                                if (this.f) {
                                    this.d.unbind(MorePanelModule2.class);
                                } else {
                                    this.d.unbind(MorePanelModule.class);
                                }
                            }
                        }

                        @Override // X.C2302208tN
                        public final void onPanelShow() {
                            MutableLiveData<Boolean> mutableLiveData;
                            MutableLiveData<Boolean> mutableLiveData2;
                            MutableLiveData<Boolean> mutableLiveData3;
                            C05UZ c05uz = this.e;
                            if (c05uz != null && (mutableLiveData3 = c05uz.p) != null) {
                                mutableLiveData3.setValue(Boolean.TRUE);
                            }
                            C2291508re c2291508re = (C2291508re) C09CR.LIZ(this.d, C2291508re.class);
                            if (c2291508re != null && (mutableLiveData2 = c2291508re.a) != null) {
                                mutableLiveData2.setValue(Boolean.TRUE);
                            }
                            C2299608sx c2299608sx = (C2299608sx) C09CR.LIZ(this.d, C2299608sx.class);
                            if (c2299608sx != null && (mutableLiveData = c2299608sx.a) != null) {
                                mutableLiveData.setValue(Boolean.TRUE);
                            }
                        }

                        @Override // X.C2302208tN
                        public final void uV() {
                            MutableLiveData<Boolean> mutableLiveData;
                            MutableLiveData<Boolean> mutableLiveData2;
                            MutableLiveData<Boolean> mutableLiveData3;
                            C05UZ c05uz = this.e;
                            if (c05uz != null && (mutableLiveData3 = c05uz.p) != null) {
                                mutableLiveData3.setValue(Boolean.FALSE);
                            }
                            C2291508re c2291508re = (C2291508re) C09CR.LIZ(this.d, C2291508re.class);
                            if (c2291508re != null && (mutableLiveData2 = c2291508re.a) != null) {
                                mutableLiveData2.setValue(Boolean.FALSE);
                            }
                            C2299608sx c2299608sx = (C2299608sx) C09CR.LIZ(this.d, C2299608sx.class);
                            if (c2299608sx != null && (mutableLiveData = c2299608sx.a) != null) {
                                mutableLiveData.setValue(Boolean.FALSE);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                        public final void onCreate(Bundle bundle) {
                            LandscapeFeedItem landscapeFeedItemLJIIZILJ;
                            boolean z2;
                            super.onCreate(bundle);
                            InterfaceC23680099n interfaceC23680099n = (InterfaceC23680099n) this.c;
                            if (interfaceC23680099n != null) {
                                landscapeFeedItemLJIIZILJ = interfaceC23680099n.LJIIZILJ();
                            } else {
                                landscapeFeedItemLJIIZILJ = null;
                            }
                            boolean zLJ = C2315108vS.LJ(landscapeFeedItemLJIIZILJ);
                            if (LandscapeLayoutStrategyExp.LIZ() && !zLJ) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            this.f = z2;
                            Context context = getContext();
                            if (context != null) {
                                if (this.f) {
                                    this.d.init(new MorePanelModule2(), context, this);
                                } else {
                                    this.d.init(new MorePanelModule(), context, this);
                                }
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                        public final void onViewCreated(View view, Bundle bundle) {
                            LandscapeFeedItem landscapeFeedItemLJIIZILJ;
                            MutableLiveData<Boolean> mutableLiveData;
                            MutableLiveData<Boolean> mutableLiveData2;
                            MutableLiveData<Boolean> mutableLiveData3;
                            MutableLiveData<Boolean> mutableLiveData4;
                            MutableLiveData<Boolean> mutableLiveData5;
                            MutableLiveData<Boolean> mutableLiveData6;
                            MutableLiveData<Boolean> mutableLiveData7;
                            MutableLiveData<Boolean> mutableLiveData8;
                            MutableLiveData<Boolean> mutableLiveData9;
                            MutableLiveData<Boolean> mutableLiveData10;
                            MutableLiveData<Boolean> mutableLiveData11;
                            MutableLiveData<Boolean> mutableLiveData12;
                            MutableLiveData<Boolean> mutableLiveData13;
                            MutableLiveData<Boolean> mutableLiveData14;
                            MutableLiveData<Boolean> mutableLiveData15;
                            MutableLiveData<Boolean> mutableLiveData16;
                            Intrinsics.checkNotNullParameter(view, "view");
                            super.onViewCreated(view, bundle);
                            InterfaceC23680099n interfaceC23680099n = (InterfaceC23680099n) this.c;
                            if (interfaceC23680099n != null && (landscapeFeedItemLJIIZILJ = interfaceC23680099n.LJIIZILJ()) != null) {
                                C05UZ c05uz = (C05UZ) ViewModelProviders.of(this).get(C05UZ.class);
                                this.e = c05uz;
                                if (c05uz != null && (mutableLiveData16 = c05uz.a) != null) {
                                    mutableLiveData16.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 448)));
                                }
                                C05UZ c05uz2 = this.e;
                                if (c05uz2 != null && (mutableLiveData15 = c05uz2.c) != null) {
                                    mutableLiveData15.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 449)));
                                }
                                C05UZ c05uz3 = this.e;
                                if (c05uz3 != null && (mutableLiveData14 = c05uz3.d) != null) {
                                    mutableLiveData14.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 450)));
                                }
                                C05UZ c05uz4 = this.e;
                                if (c05uz4 != null && (mutableLiveData13 = c05uz4.e) != null) {
                                    mutableLiveData13.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 451)));
                                }
                                C05UZ c05uz5 = this.e;
                                if (c05uz5 != null && (mutableLiveData12 = c05uz5.b) != null) {
                                    mutableLiveData12.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 452)));
                                }
                                C05UZ c05uz6 = this.e;
                                if (c05uz6 != null && (mutableLiveData11 = c05uz6.f) != null) {
                                    mutableLiveData11.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 453)));
                                }
                                C05UZ c05uz7 = this.e;
                                if (c05uz7 != null && (mutableLiveData10 = c05uz7.g) != null) {
                                    mutableLiveData10.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 454)));
                                }
                                C05UZ c05uz8 = this.e;
                                if (c05uz8 != null && (mutableLiveData9 = c05uz8.h) != null) {
                                    mutableLiveData9.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 455)));
                                }
                                C05UZ c05uz9 = this.e;
                                if (c05uz9 != null && (mutableLiveData8 = c05uz9.i) != null) {
                                    mutableLiveData8.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 456)));
                                }
                                C05UZ c05uz10 = this.e;
                                if (c05uz10 != null && (mutableLiveData7 = c05uz10.o) != null) {
                                    mutableLiveData7.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 442)));
                                }
                                C05UZ c05uz11 = this.e;
                                if (c05uz11 != null && (mutableLiveData6 = c05uz11.j) != null) {
                                    mutableLiveData6.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 443)));
                                }
                                C05UZ c05uz12 = this.e;
                                if (c05uz12 != null && (mutableLiveData5 = c05uz12.k) != null) {
                                    mutableLiveData5.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 444)));
                                }
                                C05UZ c05uz13 = this.e;
                                if (c05uz13 != null && (mutableLiveData4 = c05uz13.l) != null) {
                                    mutableLiveData4.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 445)));
                                }
                                C05UZ c05uz14 = this.e;
                                if (c05uz14 != null && (mutableLiveData3 = c05uz14.f1181m) != null) {
                                    mutableLiveData3.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 446)));
                                }
                                C05UZ c05uz15 = this.e;
                                if (c05uz15 != null && (mutableLiveData2 = c05uz15.n) != null) {
                                    mutableLiveData2.observe(this, new C23679099m(new ALambdaS888S0100000_4(this, 447)));
                                }
                                if (this.f) {
                                    this.d.bind(MorePanelModule2.class, landscapeFeedItemLJIIZILJ);
                                } else {
                                    this.d.bind(MorePanelModule.class, landscapeFeedItemLJIIZILJ);
                                }
                                this.g = true;
                                C05UZ c05uz16 = this.e;
                                if (c05uz16 != null && (mutableLiveData = c05uz16.p) != null) {
                                    mutableLiveData.setValue(Boolean.TRUE);
                                }
                            }
                        }

                        @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
                        public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
                            Intrinsics.checkNotNullParameter(inflater, "inflater");
                            return this.d.rootView();
                        }
                    };
                }
            };
            this.g = r02;
            return r02;
        }
        Intrinsics.checkNotNull(c23677099k2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.LandscapeMorePanel");
        return c23677099k2;
    }

    @Override // X.InterfaceC23680099n
    public final void LJJJLIIL() {
        String str;
        ShareService shareService = ShareProxyService.shareService();
        FragmentActivity activity = getFragment().getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
        Aweme aweme = LLJLILLLLZIIL().getAweme();
        Intrinsics.checkNotNull(aweme);
        SharePackage aweme2 = shareService.parseAweme(activity, aweme, 0, LLJLIL().g1, "more");
        ShareExtService shareExtServiceExtService = ShareProxyService.extService();
        Aweme aweme3 = LLJLILLLLZIIL().getAweme();
        Intrinsics.checkNotNull(aweme3);
        C1085510eFG c1085510eFGLJIJI = shareExtServiceExtService.LJIJI(aweme3);
        aweme2.getExtras().putString("share_panel_type", "type_landscape");
        Bundle extras = aweme2.getExtras();
        C09C4 value = LLJL().H.getValue();
        if (value != null && value.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        extras.putString("is_fitscreen", str);
        if (c1085510eFGLJIJI != null) {
            FragmentActivity activity2 = getFragment().getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type android.app.Activity");
            c1085510eFGLJIJI.execute(activity2, aweme2);
        }
        LLJLLL().V2.setValue(new C2300408t5());
    }

    @Override // X.InterfaceC23680099n
    public final void LJJLIIIJJI() {
        String aid;
        String aid2;
        String authorUid;
        new StringBuilder();
        Lazy lazy = LandscapeTimingCloseConfig.LIZ;
        String str = (String) LandscapeTimingCloseConfig.LIZ.getValue();
        Aweme aweme = LLJLILLLLZIIL().getAweme();
        String str2 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        Aweme aweme2 = LLJLILLLLZIIL().getAweme();
        if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
            str2 = authorUid;
        }
        String strC = O.C(str, "&group_id=", aid, "&author_id=", str2);
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJI(getQContext().activity(), strC);
        LLJLLL().V2.setValue(new C2300408t5());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "landscape_modefeed");
        eventMapBuilderNewBuilder.appendParam("pre_page", "more");
        Aweme aweme3 = LLJLILLLLZIIL().getAweme();
        String authorUid2 = null;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
        Aweme aweme4 = LLJLILLLLZIIL().getAweme();
        if (aweme4 != null) {
            authorUid2 = aweme4.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("timing_close_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar.LandscapeMoreIconPresenter", "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar.LandscapeMoreIconPresenter", "clickTimingClose", "()V", "0");
    }

    @Override // X.InterfaceC23680099n
    public final void LJJJJZ() throws JSONException {
        String str;
        int iIntValue;
        int i;
        long currentPosition;
        C09DR player;
        C1689490txQ playInfo;
        Aweme aweme = LLJLILLLLZIIL().getAweme();
        if (aweme == null) {
            return;
        }
        Object objValueOf = null;
        if (!AccountProxyService.userService().isLogin()) {
            Context context = getQContext().context();
            String str2 = LLJLIL().g1;
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("group_id", aweme.getAid());
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aweme.getAid()));
            AccountProxyService.showLogin(context, str2, "click_pc_resume", c0vss.LIZ, null);
            return;
        }
        String str3 = LLJLIL().g1;
        String str4 = "live";
        if (aweme.isLive()) {
            str = "live";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        String str5 = LLJLIL().p1;
        Integer num = aweme.duration;
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        C1679480thH.LJIILIIL(true, str3, 1, 1, "more_pannel", str, str5, String.valueOf(iIntValue), String.valueOf(aweme.getAwemeType()), AwemeExtensionsKt.LIZJ(aweme), aweme.getAid(), aweme.getRequestId());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from_on_cellphone", LLJLIL().g1);
        jSONObject.put("previous_page_on_cellphone", LLJLIL().p1);
        jSONObject.put("is_landscape_status_on_cellphone", 1);
        jSONObject.put("enter_method_on_cellphone", "more_pannel");
        if (!aweme.isLive()) {
            str4 = UGCMonitor.TYPE_VIDEO;
        }
        jSONObject.put(Scene.SCENE_SERVICE, str4);
        if (aweme.isLive()) {
            RoomStruct room = aweme.getRoom();
            if (room != null) {
                objValueOf = Long.valueOf(room.roomId);
            }
        } else {
            objValueOf = "";
        }
        jSONObject.put("room_id", objValueOf);
        if (!aweme.isLive()) {
            i = aweme.duration;
        } else {
            i = 0;
        }
        jSONObject.put("item_duration", i);
        jSONObject.put("from_device_id", DeviceRegisterManager.getDeviceId());
        jSONObject.put("from_user_id", AccountService.LIZLLL().userService().getCurUserId());
        if (MultiDeviceResumeNewExperiment.LIZLLL()) {
            long currentPosition2 = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() / 1000;
            WeakReference<Aweme> weakReference = MultiDeviceResumeNewManager.LIZ;
            MultiDeviceResumeNewManager.LJ(getQContext().activity(), new WeakReference(aweme), Long.valueOf(currentPosition2), ScreenMode.LANDSCAPE, jSONObject);
        } else {
            InterfaceC1684230tow interfaceC1684230tow = this.b;
            if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && (playInfo = player.getPlayInfo()) != null) {
                currentPosition = playInfo.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            MultiDeviceResumePostman.LIZ.LIZIZ(aweme, currentPosition / 1000, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), 3, null);
            DuxToastV2.INSTANCE.LJFF(getQContext().activity(), new DuxToastContent.DuxToastTextContent("请登录电脑抖音继续观看"), null, new DuxToastCenterLocation(0, 0), 3000, true, true, false);
        }
        String str6 = LLJLIL().g1;
        String str7 = LLJLIL().p1;
        Integer num2 = aweme.duration;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        C1679480thH.LJIJJ(str6, "more_pannel", UGCMonitor.TYPE_VIDEO, str7, String.valueOf(iIntValue2), String.valueOf(aweme.getAwemeType()), aweme.getAid(), ProfileManager.VERSION, "0", aweme.getRequestId(), "请登录电脑抖音继续观看", true);
        LLJLLL().V2.setValue(new C2300408t5());
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00e8  */
    @Override // X.InterfaceC23680099n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIL() {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar.LandscapeMoreIconPresenter.LLIIL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeMoreIconPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.InterfaceC23680099n
    public final void LJJIJL(boolean z) {
        LLJLLL().L1.setValue(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC23680099n
    public final void LLIIIL(boolean z) {
        LLJLLL().C3.setValue(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter
    public final void LLJZ(LandscapeFeedItem model) {
        Intrinsics.checkNotNullParameter(model, "model");
        EventBusWrapper.register(this);
        View view = getQuery().view();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS18S0200000_4(view, this, 226));
        C2307808uH.LIZ(getQuery(), C2297808sf.LJIIJ);
    }

    @Subscribe
    public final void handleOpenPanelEvent(C02Y5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(LLJLIL().A, LLJLILLLLZIIL())) {
            LLJLLL().V2.setValue(LLJZIJLIL());
        }
    }
}
