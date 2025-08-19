package com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage;

import X.C01ZB;
import X.C08EO;
import X.C0N3M;
import X.C0ND2;
import X.C0ND3;
import X.C0ND4;
import X.C0ND6;
import X.C0ND7;
import X.C0ND8;
import X.C0NE2;
import X.C0NEI;
import X.C0NEJ;
import X.C0NF3;
import X.C0NF7;
import X.C0NF8;
import X.C0NFS;
import X.C0NFT;
import X.C0NFX;
import X.C0NG0;
import X.C0NG6;
import X.C0NGH;
import X.C0NHZ;
import X.C0NIQ;
import X.C0NVX;
import X.C0O4A;
import X.C0OCF;
import X.C0OEE;
import X.C1027390cjW;
import X.C1281390jLC;
import X.C1532120prb;
import X.C1532150pre;
import X.C199100iw;
import X.C1BTA;
import X.C2002107m4;
import X.C2219421Bmz;
import X.C2219431Bn0;
import X.C2260831DUg;
import X.C2372081Hmd;
import X.C409220FuP;
import X.C415740GBt;
import X.C500380Jd3;
import X.C584710Mpm;
import X.C587220Mtp;
import X.C592320N4x;
import X.C592460N5l;
import X.C593520N9n;
import X.C594460NDd;
import X.C600002Fn;
import X.C616680O0p;
import X.C930390aD4;
import X.CountDownTimerC594660NDx;
import X.InterfaceC2186811AbU;
import X.InterfaceC564930Lyy;
import X.InterfaceC593620N9x;
import X.InterfaceC595830NIk;
import Y.ACListenerS50S0100000_13;
import Y.AConsumerS101S0100000_14;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.host.api.search.MALLSCENE;
import com.bytedance.android.ec.host.impl.HybridHostService;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.service.ECLynxAnnieXService;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.android.shopping.api.mall.IECNativeHomeArgument;
import com.bytedance.android.shopping.api.mall.IECNativeHomeContainer;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.api.preconnect.PreConnectAbilityExt;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineMap;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.bytedance.lynx.service.model.HybridKitServiceConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECLiveWindWaneAB;
import com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.EntranceLynxEnvHelper;
import com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallPopupFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallToggleBottomSheetFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.commerce.sdk.mall.view.MallSloganLoadingComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.ShoppingMallWholePageFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.utils.ECOrderHomepageMallBackManager;
import com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility;
import com.ss.android.ugc.aweme.commerce.service.models.TransConfig;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.ServiceProvider;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ShoppingMallWholePageFragment extends SuperMallFragment implements LazyFragmentPagerAdapter.Laziable, IECNativeHomeHost, InterfaceC2186811AbU, IVideoFloatManager.AutoFloatEnable {
    public Map<String, String> H0;
    public Disposable L0;
    public final boolean M;
    public final String N;

    /* renamed from: O, reason: collision with root package name */
    public Fragment f9111O;
    public boolean P;
    public boolean P0;
    public Long Q;
    public final MallSloganLoadingComponent R;
    public long S;
    public IECNativeDataEngine T;
    public CountDownTimerC594660NDx U;
    public FrameLayout V;
    public String V0;
    public String W;

    /* renamed from: X, reason: collision with root package name */
    public String f9112X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f9113Y;
    public long Z;
    public final AConsumerS101S0100000_14 b1;

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void CB(String config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final String DS() {
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final View J0(String str, String str2) {
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean JB() {
        return false;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Jo() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Jw() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void L1() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void LLJJIJIL(Object obj) {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final View LLLLII() {
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void O2(Object obj) {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Uh() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Vs() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void dC(String str, String str2, boolean z) {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void f2(boolean z, String bubbleComponentID, String bubbleIcon, String bubbleText, int i, int i2, int i3, Function0<Unit> onSuccess, Function1<? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(bubbleComponentID, "bubbleComponentID");
        Intrinsics.checkNotNullParameter(bubbleIcon, "bubbleIcon");
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost, X.InterfaceC594940NEz
    public final Map<String, Object> getPageInfo() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final String getRequestPage() {
        return "personal_homepage";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/mall/wholepage/ShoppingMallWholePageFragment";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ShoppingMallWholePageFragment";
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final boolean isAutoFloatEnable() {
        return true;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void j3(int i) {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void mn() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void notifySearchCardHeight(int i) {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void onNAStraightOutRenderEnd() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void showLoading() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void v5() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O
    public final void vV(long j) {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void xh() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost, X.InterfaceC594940NEz
    public final C587220Mtp LLIIIL() {
        return this.n;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Qg() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean oO() {
        return this.f9113Y;
    }

    public ShoppingMallWholePageFragment() {
        this(false, null);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void showNormal() {
        this.R.LJFF();
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final void finish() {
        AmeActivity ameActivity;
        FragmentActivity activity = getActivity();
        if ((activity instanceof MallContainerActivity) && (ameActivity = (AmeActivity) activity) != null) {
            ameActivity.finish();
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final C0OCF ks() {
        return new C0OCF(getContext());
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean w2() {
        if (!this.P0 && (ActivityStack.getTopActivity() instanceof MallContainerActivity)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final FrameLayout E7() {
        View view;
        FrameLayout frameLayout;
        if (this.o == null || (view = getView()) == null || (frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qf5)) == null) {
            return null;
        }
        frameLayout.setVisibility(0);
        return frameLayout;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final Map<String, Object> G9() {
        TransConfig transConfigLJFF;
        if (!C01ZB.LJ && (transConfigLJFF = C616680O0p.LJFF()) != null) {
            return transConfigLJFF.getTransMap();
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Jv() {
        MallContainerActivity mallContainerActivity;
        FragmentActivity activity = getActivity();
        if ((activity instanceof MallContainerActivity) && (mallContainerActivity = (MallContainerActivity) activity) != null) {
            mallContainerActivity.b.LIZIZ();
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Lm() {
        if (this.M && Intrinsics.areEqual(this.N, "fullscreen")) {
            finish();
        } else {
            EventBusWrapper.post(new Object() { // from class: X.0NEV
            });
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void RE() {
        MallContainerActivity mallContainerActivity;
        FragmentActivity activity = getActivity();
        if ((activity instanceof MallContainerActivity) && (mallContainerActivity = (MallContainerActivity) activity) != null) {
            mallContainerActivity.b.LIZ(10003);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean gD() {
        String strLJFF;
        if (!C01ZB.LJ && !C01ZB.LIZ) {
            C0NIQ.LIZ.getClass();
            strLJFF = C0NIQ.LJFF(C0NIQ.LIZIZ());
        } else {
            strLJFF = "light";
        }
        return Intrinsics.areEqual(strLJFF, "dark");
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final InterfaceC564930Lyy j6() {
        Context context;
        View view = getView();
        if (view != null && (context = view.getContext()) != null) {
            return new C0NG0(context);
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void pg() {
        if (!this.M) {
            C409220FuP.LIZ.getClass();
            if (Intrinsics.areEqual(C409220FuP.LIZ().LIZ(), Boolean.TRUE)) {
                C0NF7.LIZ("1111818");
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void ue() {
        if (!this.M) {
            C409220FuP.LIZ.getClass();
            if (Intrinsics.areEqual(C409220FuP.LIZ().LIZ(), Boolean.TRUE)) {
                C0NF7.LIZ("1111818");
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void firstScreenInteractive() {
        C1281390jLC c1281390jLC = new C1281390jLC(this.r, this.v, null);
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.bytedance.android.shopping.lite", "m.l.plugin.veffect_engine", "m.l.live.plugin"}, c1281390jLC);
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZIZ = "com.bytedance.android.shopping.lite";
        c2219431Bn0.LIZIZ("m.l.plugin.veffect_engine");
        c2219431Bn0.LIZIZ("m.l.live.plugin");
        c2219431Bn0.LJ = c1281390jLC;
        c2219431Bn0.LIZJ = true;
        iPluginServiceCreateIPluginServicebyMonsterPlugin.install(new C2219421Bmz(c2219431Bn0));
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean isDarkMode() {
        boolean zGD;
        IECNativeHomeContainer iECNativeHomeContainer;
        if (this.M) {
            return false;
        }
        if (C593520N9n.LIZ()) {
            ActivityResultCaller activityResultCaller = this.f9111O;
            if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
                zGD = iECNativeHomeContainer.kc();
            } else {
                zGD = C0NF8.LIZ(this.V0);
            }
        } else {
            zGD = gD();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isDarkMode: theme=");
        sb.append(zGD);
        ALog.i("ShoppingMallWholePageFragment", StringBuilderCache.release(sb));
        return zGD;
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        IECNativeHomeContainer iECNativeHomeContainer;
        super.onStart();
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallWholePageFragment#onStart()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        ActivityResultCaller activityResultCaller = this.f9111O;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.Au();
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        IECNativeHomeContainer iECNativeHomeContainer;
        super.onStop();
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallWholePageFragment#onStop()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        ActivityResultCaller activityResultCaller = this.f9111O;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.F8();
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        HalfMallToggleBottomSheetFragment halfMallToggleBottomSheetFragment;
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallWholePageFragment#onDestroy()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        super.onDestroy();
        C0NVX c0nvx = C0NVX.LIZ;
        MALLSCENE mallscene = MALLSCENE.MALLSCENE_UNKNOWN;
        c0nvx.getClass();
        C0NVX.LIZLLL(mallscene);
        Fragment parentFragment = getParentFragment();
        if ((parentFragment instanceof HalfMallPopupFragment) && (halfMallToggleBottomSheetFragment = (HalfMallToggleBottomSheetFragment) parentFragment) != null) {
            halfMallToggleBottomSheetFragment.removeExpendStateChangedListener(this);
        }
        Disposable disposable = this.L0;
        if (disposable != null) {
            disposable.dispose();
        }
        EventBusWrapper.unregister(this);
        CountDownTimerC594660NDx countDownTimerC594660NDx = this.U;
        if (countDownTimerC594660NDx != null) {
            countDownTimerC594660NDx.cancel();
        }
        DataEngineMap dataEngineMap = DataEngineMap.LIZ;
        String str = this.f9112X;
        dataEngineMap.getClass();
        DataEngineMap.LIZIZ(str);
        this.R.LJ();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        IECNativeHomeContainer iECNativeHomeContainer;
        super.onPause();
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallWholePageFragment#onPause()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        ActivityResultCaller activityResultCaller = this.f9111O;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.parentPause();
        }
        hW(false);
        C0NVX c0nvx = C0NVX.LIZ;
        MALLSCENE scene = MALLSCENE.MALLSCENE_UNKNOWN;
        c0nvx.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (((C08EO) ECLiveWindWaneAB.LIZIZ.getValue()).LIZ()) {
            C0NVX.LIZLLL = scene;
        }
        C2372081Hmd.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        IECNativeHomeContainer iECNativeHomeContainer;
        super.onResume();
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallWholePageFragment#onResume()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        ActivityResultCaller activityResultCaller = this.f9111O;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.parentResume();
        }
        hW(true);
        C0NVX c0nvx = C0NVX.LIZ;
        MALLSCENE scene = MALLSCENE.MALLSCENE_FULL_NATIVE;
        c0nvx.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (((C08EO) ECLiveWindWaneAB.LIZIZ.getValue()).LIZ()) {
            C0NVX.LIZLLL = scene;
        }
        C0NVX.LIZJ(this.W);
        C2372081Hmd.LIZIZ();
    }

    public final void gW() {
        String str;
        int i;
        Map<String, Object> transMap;
        this.l.put("enter_from", "personal_homepage");
        if (!this.M) {
            str = "order_homepage";
        } else {
            str = "popup_mall_homepage";
        }
        this.V0 = str;
        this.l.put("page_name", str);
        this.l.put("fe_version", "20007");
        this.l.put("page", "ecom_mall");
        this.l.put("page_type", "5");
        Map<String, Object> map = this.l;
        if (!Intrinsics.areEqual(C1BTA.LIZIZ.LJIJJLI("homepage_mall"), "homepage_home") && !C0OEE.LIZ()) {
            i = 0;
        } else {
            i = 1;
        }
        map.put("has_xtab", Integer.valueOf(i));
        EV();
        if (Intrinsics.areEqual(this.V0, "order_homepage")) {
            Map<String, Object> mutableMap = this.l;
            Intrinsics.checkNotNullParameter(mutableMap, "mutableMap");
            if (1 == ABManager.getInstance().getIntValue(true, "ec_mall_order_homepage_na_header_card", 31744, 0)) {
                mutableMap.put("is_na_header_card", 1);
            }
        }
        TransConfig transConfigLJFF = C616680O0p.LJFF();
        if (transConfigLJFF != null && (transMap = transConfigLJFF.getTransMap()) != null) {
            try {
                this.l.put(MiPushMessage.KEY_EXTRA, Uri.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C600002Fn.LIZLLL(transMap))));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.wholepage.sho26", "inqittem1", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "MallIconUtils transMap json error.");
            }
        }
        FV(this.V0);
        if (BaseMainPageExperimentHelper.LJ()) {
            this.l.put("mall_entrance_source", C0NFX.LIZ());
            this.l.put("has_mall_tab", ProfileManager.VERSION);
        } else {
            this.l.put("has_mall_tab", "0");
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final Map<String, Object> getQueryMap() {
        Long lValueOf;
        Map<String, Object> map = this.l;
        String str = "";
        if (getActivity() != null) {
            Aweme awemeAl1 = C2002107m4.al1(getActivity());
            if (awemeAl1 != null) {
                if (awemeAl1.isLive()) {
                    IRoom liveRoom = awemeAl1.getLiveRoom();
                    if (liveRoom != null) {
                        lValueOf = Long.valueOf(liveRoom.getId());
                    } else {
                        lValueOf = null;
                    }
                    map.put("group_id", String.valueOf(lValueOf));
                } else {
                    String aid = awemeAl1.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    map.put("group_id", aid);
                }
            } else if (map.get("group_id") == null) {
                map.put("group_id", "");
            }
        }
        boolean z = C01ZB.LIZ;
        if (C01ZB.LIZIZ) {
            Map<String, Object> map2 = this.l;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("id", "saas__mall_aweme_hotsoon");
            map2.put(Scene.SCENE_SERVICE, linkedHashMap);
            Map<String, Object> map3 = this.l;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("name", "order_homepage");
            map3.put("block", linkedHashMap2);
        }
        String str2 = this.r;
        if (str2 == null) {
            str2 = "";
        }
        map.put("last_scene", str2);
        String str3 = this.N;
        if (str3 != null) {
            str = str3;
        }
        map.put("half_mall_type", str);
        return map;
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        return true;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void LLLZI(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void MC(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0NIQ.LIZ.getClass();
        C0NIQ.LIZ(listener);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Zv(int i) {
        View view;
        C594460NDd c594460NDd = this.o;
        if (c594460NDd != null && (view = c594460NDd.LJ) != null) {
            view.setBackgroundColor(i);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void aN(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0NIQ.LIZ.getClass();
        C0NIQ.LJ(listener);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void showError(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.R.LJI();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void O3(boolean z) {
        MallContainerActivity mallContainerActivity;
        ImmersionBar immersionBar;
        FragmentActivity activity = getActivity();
        if ((activity instanceof MallContainerActivity) && (mallContainerActivity = (MallContainerActivity) activity) != null && (immersionBar = mallContainerActivity.a) != null) {
            immersionBar.statusBarDarkFont(!z);
            immersionBar.init();
        }
    }

    public final void hW(boolean z) {
        if (z) {
            CountDownTimerC594660NDx countDownTimerC594660NDx = this.U;
            if (countDownTimerC594660NDx != null) {
                CallbackContextCarrier.captureAndSet(countDownTimerC594660NDx);
                countDownTimerC594660NDx.start();
                return;
            }
            return;
        }
        CountDownTimerC594660NDx countDownTimerC594660NDx2 = this.U;
        if (countDownTimerC594660NDx2 == null) {
            return;
        }
        countDownTimerC594660NDx2.cancel();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C594460NDd c594460NDd = this.o;
        if (c594460NDd != null) {
            c594460NDd.LIZ(this.f9111O, newConfig);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            this.f9091t = System.currentTimeMillis();
            String str = C0O4A.LIZLLL;
            this.y = C0O4A.LIZLLL;
        }
        hW(z);
    }

    @Override // X.InterfaceC2186811AbU
    public final void BT(boolean z) {
        float f;
        if (z == this.f9113Y) {
            return;
        }
        this.f9113Y = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "mall.half_state_changed", this.W, MapsKt__MapsKt.mapOf(TuplesKt.to("isExpended", Boolean.valueOf(z)), TuplesKt.to("scrollOffset", Float.valueOf(f))), false, false));
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final Map<String, Object> p0(String apiKey) {
        MallContainerActivity mallContainerActivity;
        Map map;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        FragmentActivity activity = getActivity();
        LinkedHashMap linkedHashMap = null;
        if ((activity instanceof MallContainerActivity) && (mallContainerActivity = (MallContainerActivity) activity) != null) {
            ECOrderHomepageMallBackManager eCOrderHomepageMallBackManager = mallContainerActivity.b;
            eCOrderHomepageMallBackManager.getClass();
            linkedHashMap = new LinkedHashMap();
            if (C199100iw.LIZ() && (map = (Map) ((LinkedHashMap) eCOrderHomepageMallBackManager.LIZLLL).get(apiKey)) != null && !map.isEmpty()) {
                linkedHashMap.putAll(map);
                map.clear();
            }
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC2186811AbU
    public final void onOffset(float f) {
        InterfaceC593620N9x interfaceC593620N9x;
        InterfaceC593620N9x interfaceC593620N9x2;
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "mall.half_state_changed", this.W, MapsKt__MapsKt.mapOf(TuplesKt.to("isExpended", Boolean.FALSE), TuplesKt.to("scrollOffset", Float.valueOf(f))), false, false));
        if (System.currentTimeMillis() - this.Z >= 200) {
            this.Z = System.currentTimeMillis();
            if (f > 0.0f) {
                ActivityResultCaller activityResultCaller = this.f9111O;
                if ((activityResultCaller instanceof InterfaceC593620N9x) && (interfaceC593620N9x2 = (InterfaceC593620N9x) activityResultCaller) != null) {
                    interfaceC593620N9x2.iN(f);
                    return;
                }
                return;
            }
            ActivityResultCaller activityResultCaller2 = this.f9111O;
            if (!(activityResultCaller2 instanceof InterfaceC593620N9x) || (interfaceC593620N9x = (InterfaceC593620N9x) activityResultCaller2) == null) {
                return;
            }
            interfaceC593620N9x.iN(0.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String str;
        String str2;
        final DataEngineWrapper dataEngine;
        Intent intent;
        String string;
        Set<String> setKeySet;
        Object obj;
        String string2;
        Object objCreateFailure;
        Intent intent2;
        super.onCreate(bundle);
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallWholePageFragment#onCreate()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        try {
            C0NGH.LIZ.getClass();
            C0NGH.LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.wholepage.sho26", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy2 = ECMallLogUtil.LIZ;
            C0NFS c0nfs = C0NFS.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ShoppingMallWholePageFragment live gecko register failed ");
            sb2.append(th.getMessage());
            ECMallLogUtil.LIZLLL(c0nfs, StringBuilderCache.release(sb2));
            String message = th.getMessage();
            if (message == null) {
                message = "none";
            }
            Logger.d("puffone-ShoppingMallWholePageFragment.onCreate", message);
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            FragmentActivity activity = getActivity();
            if (activity != null && (intent2 = activity.getIntent()) != null) {
                arguments = intent2.getExtras();
            } else {
                arguments = null;
            }
        }
        if (arguments != null && (string2 = arguments.getString("schema", "")) != null && StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) "scene_id", false, 2, (Object) null)) {
            try {
                String queryParameter = Uri.parse(string2).getQueryParameter("scene_id");
                if (queryParameter != null) {
                    if (C1027390cjW.LIZ(queryParameter)) {
                        this.W = queryParameter;
                    }
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.ma.wholepage.sho26", "chasceidfpre", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        this.l.put("initPageTime", Long.valueOf(System.currentTimeMillis()));
        if (C0NG6.LIZ()) {
            this.o = new C594460NDd(this.n.LIZ);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (setKeySet = arguments2.keySet()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : setKeySet) {
                if (!Intrinsics.areEqual(obj2, "routerParams")) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                Bundle arguments3 = getArguments();
                if (arguments3 != null && (obj = arguments3.get(str3)) != null) {
                    this.l.put(str3, obj);
                }
            }
        }
        Bundle arguments4 = getArguments();
        if (arguments4 != null && (string = arguments4.getString("page_name")) != null) {
            this.f9112X = string;
        }
        Bundle arguments5 = getArguments();
        if (arguments5 == null) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (intent = activity2.getIntent()) != null) {
                arguments5 = intent.getExtras();
            } else {
                arguments5 = null;
            }
        }
        if (arguments5 != null) {
            String string3 = arguments5.getString("routerParams", "");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            eW(string3);
            String paramString = this.f9090m;
            Intrinsics.checkNotNullParameter(paramString, "paramString");
            Map<String, Object> map = this.l;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), "enter_from")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            gW();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                this.l.put(entry2.getKey(), entry2.getValue());
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("schema://mall/xtab?");
            sb3.append(paramString);
            Uri uri = Uri.parse(StringBuilderCache.release(sb3));
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str4 : queryParameterNames) {
                Map<String, Object> map2 = this.l;
                String queryParameter2 = uri.getQueryParameter(str4);
                if (queryParameter2 == null) {
                    queryParameter2 = "";
                }
                map2.put(str4, queryParameter2);
            }
            String string4 = arguments5.getString("enter_from");
            if (string4 != null) {
                this.l.put("enter_from", string4);
            }
        }
        Lazy lazy3 = ECMallLogUtil.LIZ;
        C0NFT scene = C0NFT.LIZIZ;
        final Map<String, Object> map3 = this.l;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(map3, "map");
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        Runnable runnable = new Runnable() { // from class: X.0N8W
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b;
            public final /* synthetic */ int c;
            public final /* synthetic */ InterfaceC586290MsK d;

            @Override // java.lang.Runnable
            public final void run() {
                map3.remove("deviceID");
                String jSONString = ECHybridGsonUtilKt.toJSONString(map3);
                String str5 = this.b;
                int i = this.c;
                InterfaceC586290MsK interfaceC586290MsK = this.d;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(str5);
                sb4.append(jSONString);
                String strRelease = StringBuilderCache.release(sb4);
                if (i != 3) {
                    if (i != 5) {
                        if (i != 6) {
                            Lazy lazy4 = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LIZLLL(interfaceC586290MsK, strRelease);
                            return;
                        } else {
                            Lazy lazy5 = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LIZIZ(interfaceC586290MsK, strRelease);
                            return;
                        }
                    }
                    Lazy lazy6 = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LJIIIIZZ(interfaceC586290MsK, strRelease);
                    return;
                }
                Lazy lazy7 = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZ(interfaceC586290MsK, strRelease);
            }

            {
                C0NFT c0nft = C0NFT.LIZIZ;
                this.b = "initRouterParam() queryItems: ";
                this.c = 4;
                this.d = c0nft;
            }
        };
        eCHybrid.getClass();
        ECHybrid.LJFF(runnable);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        if (this.M) {
            str = "a1.b1693";
        } else {
            str = "a1.b6388";
        }
        Object obj3 = this.l.get("source_btm_token");
        if (obj3 instanceof String) {
            str2 = (String) obj3;
        } else {
            str2 = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, str, str2);
        this.S = SystemClock.elapsedRealtime();
        EventBusWrapper.register(this);
        System.currentTimeMillis();
        ECHybrid.LJ(new HybridHostService(), ThreadPoolHelper.getIOExecutor());
        if (ECSdk.INSTANCE.isInitialized()) {
            IECNativeDataEngine iECNativeDataEngine = this.T;
            if (iECNativeDataEngine != null) {
                iECNativeDataEngine.LIZLLL(1);
            }
        } else {
            IECNativeDataEngine iECNativeDataEngine2 = this.T;
            if (iECNativeDataEngine2 != null) {
                iECNativeDataEngine2.LIZLLL(2);
            }
        }
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL != null) {
            dataEngine = iECNativeHomeServiceLJIILJJIL.getDataEngine(this.f9112X);
        } else {
            dataEngine = null;
        }
        this.T = dataEngine;
        if (dataEngine != null) {
            dataEngine.onOpenTime(System.currentTimeMillis());
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C592460N5l.LIZ.getClass();
            dataEngine.initDataEngine(C592460N5l.LIZ().LIZ(), this.l);
            MixedMallPreloadUtil.LIZ.getClass();
            dataEngine.LJIILLIIL(MixedMallPreloadUtil.LJ(), new Function5<Boolean, Throwable, String, Long, ECHybridConfigDTO, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.ShoppingMallWholePageFragment$onCreate$5$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(5);
                }

                @Override // kotlin.jvm.functions.Function5
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Throwable th3, String str5, Long l, ECHybridConfigDTO eCHybridConfigDTO) {
                    boolean zBooleanValue = bool.booleanValue();
                    String str6 = str5;
                    Long l2 = l;
                    ShoppingMallWholePageFragment shoppingMallWholePageFragment = this.this$0;
                    shoppingMallWholePageFragment.P = zBooleanValue;
                    shoppingMallWholePageFragment.Q = l2;
                    Lazy lazy4 = ECMallLogUtil.LIZ;
                    C0NFS c0nfs2 = C0NFS.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("check version in whole fragment, is valid: ");
                    sb4.append(zBooleanValue);
                    sb4.append(", from: ");
                    sb4.append(str6);
                    sb4.append(", version: ");
                    sb4.append(l2);
                    ECMallLogUtil.LIZLLL(c0nfs2, StringBuilderCache.release(sb4));
                    if (zBooleanValue) {
                        dataEngine.onBundleStart(jCurrentTimeMillis);
                        dataEngine.LJII(System.currentTimeMillis(), str6);
                        dataEngine.onNetStart(System.currentTimeMillis());
                        dataEngine.LJIILL(false, null);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        CountDownTimerC594660NDx countDownTimerC594660NDx = new CountDownTimerC594660NDx(C0NE2.LIZ());
        countDownTimerC594660NDx.LIZ = new C0NEJ() { // from class: X.0NDk
            @Override // X.C0NEJ
            public final void LIZ() {
            }

            @Override // X.C0NEJ
            public final void onFinish() throws JSONException {
                ShoppingMallWholePageFragment shoppingMallWholePageFragment = this.LIZ;
                shoppingMallWholePageFragment.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("page_name", "personal_homepage");
                jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                jSONObject.put("duration", C0NE2.LIZ());
                jSONObject.put("enter_from", shoppingMallWholePageFragment.r);
                jSONObject.put("previous_page", shoppingMallWholePageFragment.y);
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ec_mall_stay_duration", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.ShoppingMallWholePageFragment", "com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.ShoppingMallWholePageFragment", "reportMallStayDurationEvent", "()V", "0");
            }
        };
        this.U = countDownTimerC594660NDx;
        C0NVX c0nvx = C0NVX.LIZ;
        MALLSCENE mallscene = MALLSCENE.MALLSCENE_FULL_NATIVE;
        c0nvx.getClass();
        C0NVX.LIZLLL(mallscene);
        PreConnectAbilityExt.INSTANCE.preConnectHost(PreConnectAbility.LIZ, this, C415740GBt.LIZ, null);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((Fragment) this);
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("previous_page", this.y);
        bcmParams.put("enter_from", this.l.get("enter_from"));
        btmSDK.setBcmPageParams(pageFinderVia, bcmParams, false);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void s7(Map<String, ? extends Object> map, Set<String> set) {
        C0N3M.LIZJ(new ALambdaS288S0300000_14((Set) set, (Set<String>) map, (Map<String, ? extends Object>) this, (ShoppingMallWholePageFragment) 43));
    }

    public ShoppingMallWholePageFragment(boolean z, String str) {
        this.M = z;
        this.N = str;
        if (z) {
            BtmSDKWrapper.INSTANCE.registerPageClass(ShoppingMallWholePageFragment.class, "a1.b1693", true);
        } else {
            BtmSDKWrapper.INSTANCE.registerPageClass(ShoppingMallWholePageFragment.class, "a1.b6388", true);
        }
        this.R = new MallSloganLoadingComponent();
        this.W = C500380Jd3.LIZ();
        this.f9112X = "whole_page_data_engine";
        this.V0 = "";
        this.b1 = new AConsumerS101S0100000_14(this, 125);
        gW();
        Object obj = this.l.get("enter_from");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) obj;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        this.q = str2;
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MallContainerActivity mallContainerActivity;
        ECMallFragment fragment;
        String string;
        int iDip2Px;
        String string2;
        boolean z;
        boolean zBooleanValue;
        long jLongValue;
        boolean z2;
        int iDip2Px2;
        Intent intent;
        Bundle extras;
        HalfMallToggleBottomSheetFragment halfMallToggleBottomSheetFragment;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallWholePageFragment#onViewCreated()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        this.R.LIZJ(new ACListenerS50S0100000_13(this, 55), view);
        this.R.LJII();
        Fragment parentFragment = getParentFragment();
        if ((parentFragment instanceof HalfMallPopupFragment) && (halfMallToggleBottomSheetFragment = (HalfMallToggleBottomSheetFragment) parentFragment) != null) {
            halfMallToggleBottomSheetFragment.addExpendStateChangedListener(this);
        }
        this.L0 = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(this.b1);
        IECNativeDataEngine iECNativeDataEngine = this.T;
        if (iECNativeDataEngine != null) {
            iECNativeDataEngine.LJIJI();
        }
        IECNativeDataEngine iECNativeDataEngine2 = this.T;
        if (iECNativeDataEngine2 != null) {
            iECNativeDataEngine2.LJIIZILJ(AFLambdaS368S0000000_14.get$arr$(260));
        }
        EntranceLynxEnvHelper.LIZ.getClass();
        EntranceLynxEnvHelper.LIZIZ();
        if (!ECLynxAnnieXService.LIZJ() && ServiceManager.get().getService(ILynxKitService.class) == null) {
            ServiceManager.get().bind(ILynxKitService.class, new ServiceProvider() { // from class: X.0NDv
                @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
                public final Object get() throws IllegalAccessException, InstantiationException {
                    Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.service.impl.HybridKitServiceImpl").newInstance();
                    Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.lynx.service.api.ILynxKitService");
                    return objNewInstance;
                }
            });
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            HybridKitServiceConfig.Builder builder = new HybridKitServiceConfig.Builder(application);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            builder.LIZIZ = String.valueOf(appContextManager.getAppId());
            builder.LIZJ = appContextManager.getVersionName();
            String deviceId = DeviceRegisterManager.getDeviceId();
            Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
            builder.LIZIZ(deviceId);
            builder.LJ = String.valueOf(appContextManager.getUpdateVersionCode());
            builder.LIZLLL = appContextManager.getChannel();
            builder.LJI = false;
            builder.LJIIIIZZ = true;
            C1532150pre c1532150pre = C1532150pre.LJ;
            c1532150pre.getClass();
            String str = C1532120prb.LIZ;
            builder.LIZ = "gecko.zijieapi.com";
            String strLIZ = c1532150pre.LIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
            builder.LJII = strLIZ;
            builder.LJIIIZ = new C0NEI(new InterfaceC595830NIk() { // from class: X.0NEq
                @Override // X.InterfaceC595830NIk
                public final void LIZIZ(String extraMsg, String tag, Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Lazy lazy2 = ECMallLogUtil.LIZ;
                    C0NFR c0nfr = C0NFR.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("lynx service on reject, onLog: ");
                    sb2.append(extraMsg);
                    sb2.append(", error is ");
                    sb2.append(e.getMessage());
                    ECMallLogUtil.LIZIZ(c0nfr, StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC595830NIk
                public final void LIZ(LogLevel logLevel, String msg, String tag) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Intrinsics.checkNotNullParameter(logLevel, "logLevel");
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    int i = C594870NEs.LIZ[logLevel.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                Lazy lazy2 = ECMallLogUtil.LIZ;
                                C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("tag is ");
                                sb2.append(tag);
                                sb2.append(", onLog: ");
                                sb2.append(msg);
                                ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb2));
                                return;
                            }
                            Lazy lazy3 = ECMallLogUtil.LIZ;
                            C589380MxJ c589380MxJ2 = C589380MxJ.LIZIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("tag is ");
                            sb3.append(tag);
                            sb3.append(", onLog: ");
                            sb3.append(msg);
                            ECMallLogUtil.LJIIIIZZ(c589380MxJ2, StringBuilderCache.release(sb3));
                            return;
                        }
                        Lazy lazy4 = ECMallLogUtil.LIZ;
                        C589380MxJ c589380MxJ3 = C589380MxJ.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("tag is ");
                        sb4.append(tag);
                        sb4.append(", onLog: ");
                        sb4.append(msg);
                        ECMallLogUtil.LIZIZ(c589380MxJ3, StringBuilderCache.release(sb4));
                        return;
                    }
                    Lazy lazy5 = ECMallLogUtil.LIZ;
                    C589380MxJ c589380MxJ4 = C589380MxJ.LIZIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("tag is ");
                    sb5.append(tag);
                    sb5.append(", onLog: ");
                    sb5.append(msg);
                    ECMallLogUtil.LIZ(c589380MxJ4, StringBuilderCache.release(sb5));
                }
            });
            builder.LJIIJ = (ShoppingMallWholePageFragment$tryInitLynxService$lynxServiceConfig$1$2) new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.ShoppingMallWholePageFragment$tryInitLynxService$lynxServiceConfig$1$2
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    try {
                        Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.xbridge.depend.runtime.BDXBridgeServiceInitializer").getDeclaredMethod("initialize", new Class[0]);
                        declaredMethod.setAccessible(true);
                        Result.m1866constructorimpl(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.wholepage.ShoppingMallWholePageFragment$tryInitLynxService$lynxServiceConfig$1$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    return Unit.INSTANCE;
                }
            };
            ((ILynxKitService) ServiceManager.get().getService(ILynxKitService.class)).LIZ(builder.LIZ());
        }
        IECNativeDataEngine iECNativeDataEngine3 = this.T;
        if (iECNativeDataEngine3 != null) {
            iECNativeDataEngine3.LJIIZILJ(AFLambdaS368S0000000_14.get$arr$(261));
        }
        if (this.f9111O == null) {
            FragmentActivity activity = getActivity();
            if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
                String string3 = extras.getString("schema", "");
                if (C1027390cjW.LIZ(string3)) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Intrinsics.checkNotNull(string3);
                    linkedHashMap.put("schema", string3);
                    linkedHashMap.put("begin_time", String.valueOf(System.currentTimeMillis()));
                    linkedHashMap.put("is_loaded", "false");
                    this.H0 = linkedHashMap;
                }
            }
            IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
            if (iECNativeHomeServiceLJIILJJIL != null) {
                fragment = iECNativeHomeServiceLJIILJJIL.getFragment();
            } else {
                fragment = null;
            }
            C592460N5l.LIZ.getClass();
            C592320N4x c592320N4xLIZ = C592460N5l.LIZ();
            String strLIZIZ = c592320N4xLIZ.LIZIZ();
            Integer numLJ = c592320N4xLIZ.LJ();
            Boolean boolLJIIZILJ = c592320N4xLIZ.LJIIZILJ();
            Boolean boolLIZLLL = c592320N4xLIZ.LIZLLL();
            boolean z3 = this.P;
            Long l = this.Q;
            MixedMallPreloadUtil.LIZ.getClass();
            boolean zLIZIZ = MixedMallPreloadUtil.LIZIZ();
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("page_name");
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual(string, "popup_mall_homepage")) {
                if (C01ZB.LIZJ) {
                    iDip2Px2 = (int) UIUtils.dip2Px(requireContext(), 6.0f);
                } else {
                    iDip2Px2 = 0;
                }
                iDip2Px = UIUtils.getStatusBarHeight(requireContext()) + iDip2Px2;
            } else {
                iDip2Px = (int) UIUtils.dip2Px(getContext(), 18.0f);
            }
            C0ND6.LIZ.getClass();
            int iLIZ = C0ND6.LIZ();
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                string2 = arguments2.getString("page_name");
            } else {
                string2 = null;
            }
            boolean z4 = !Intrinsics.areEqual(string2, "popup_mall_homepage");
            if (!C01ZB.LIZ) {
                C2260831DUg.LIZ.getClass();
                C2260831DUg.LIZ();
                z = false;
            } else {
                z = true;
            }
            C0ND8.LIZ.getClass();
            boolean zLIZ = C0ND8.LIZ();
            C0ND7.LIZ.getClass();
            boolean zLIZ2 = C0ND7.LIZ();
            String str2 = this.f9112X;
            String jSONString = FormatExtensionKtKt.toJSONString(C0NHZ.LIZ());
            Integer numLJIILLIIL = c592320N4xLIZ.LJIILLIIL();
            C0ND3.LIZ.getClass();
            int iLIZ2 = C0ND3.LIZ();
            C0ND4.LIZ.getClass();
            boolean zLIZ3 = C0ND4.LIZ();
            Integer numLJIIJJI = c592320N4xLIZ.LJIIJJI();
            Boolean boolLJIIIZ = C592460N5l.LIZ().LJIIIZ();
            if (boolLJIIIZ != null) {
                zBooleanValue = boolLJIIIZ.booleanValue();
            } else {
                zBooleanValue = false;
            }
            String str3 = this.W;
            Long lLJIILIIL = C592460N5l.LIZ().LJIILIIL();
            if (lLJIILIIL != null) {
                jLongValue = lLJIILIIL.longValue();
            } else {
                jLongValue = 200;
            }
            String strLJIILJJIL = C592460N5l.LIZ().LJIILJJIL();
            if (this.M && this.N == "popup") {
                z2 = true;
            } else {
                z2 = false;
            }
            int intValue = ABManager.getInstance().getIntValue(true, "ec_mall_whole_page_render_opt", 31744, 0);
            C0ND2.LIZ.getClass();
            int i = iDip2Px;
            IECNativeHomeArgument iECNativeHomeArgument = new IECNativeHomeArgument(strLIZIZ, numLJ, boolLJIIZILJ, boolLIZLLL, Boolean.valueOf(z3), false, l, Boolean.valueOf(zLIZIZ), false, i, iLIZ, Boolean.valueOf(z4), z, zLIZ, zLIZ2, str2, jLongValue, strLJIILJJIL, jSONString, numLJIILLIIL, iLIZ2, c592320N4xLIZ.LIZJ(), Boolean.FALSE, Long.MAX_VALUE, Boolean.valueOf(zLIZ3), numLJIIJJI, str3, false, 150, intValue, zBooleanValue, 0, false, C0ND2.LIZ(), null, 0, 0, false, this.H0, null, true, true, z2, false, null, null);
            C0NVX c0nvx = C0NVX.LIZ;
            String id = iECNativeHomeArgument.getSceneID();
            c0nvx.getClass();
            Intrinsics.checkNotNullParameter(id, "id");
            C0NVX.LIZJ = id;
            C0NVX.LIZJ(iECNativeHomeArgument.getSceneID());
            if (fragment != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("IECNativeHomeArgument", iECNativeHomeArgument);
                bundle2.putLong("fmp_start_time", this.S);
                fragment.setArguments(bundle2);
            }
            if ((fragment instanceof InterfaceC593620N9x) && fragment != null) {
                fragment.RS(this);
            }
            if ((fragment instanceof IECNativeHomeContainer) && fragment != null) {
                fragment.parentControlVisible(true);
            }
            this.f9111O = fragment;
        }
        Fragment fragment2 = this.f9111O;
        if (fragment2 != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.qbb, fragment2);
            fragmentTransactionBeginTransaction.commit();
        }
        IECNativeDataEngine iECNativeDataEngine4 = this.T;
        if (iECNativeDataEngine4 != null) {
            iECNativeDataEngine4.LJ(System.currentTimeMillis());
        }
        FragmentActivity activity2 = getActivity();
        if ((activity2 instanceof MallContainerActivity) && (mallContainerActivity = (MallContainerActivity) activity2) != null) {
            boolean zIsDarkMode = isDarkMode();
            ImmersionBar immersionBar = mallContainerActivity.a;
            if (immersionBar != null) {
                immersionBar.statusBarDarkFont(!zIsDarkMode);
                immersionBar.init();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void mo(String str, String str2, String str3) {
        this.r = str;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void p3(String id, Boolean bool, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(id, "id");
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        IECNativeDataEngine iECNativeDataEngine = this.T;
        if (iECNativeDataEngine != null) {
            iECNativeDataEngine.LJIIJ(System.currentTimeMillis());
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallWholePageFragment#onCreateView()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0747, viewGroup, false);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qbb);
        this.V = frameLayout;
        C594460NDd c594460NDd = this.o;
        if (c594460NDd != null) {
            c594460NDd.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, frameLayout, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4q0_res_0x7f0ac754), isDarkMode());
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final Pair<Boolean, String> LLLZIL(String str, Object obj, Map<String, ? extends Object> map, Map<String, Object> map2) {
        C584710Mpm.LIZ(str, obj, map, map2);
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void LJJLIIIIJ(String trackLabel, List<String> list, Long l, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().track(trackLabel, list, l, str, jSONObject);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void LJJJJZ(String tag, String label, String str, String creativeId, String str2, String str3, String str4, Map map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            iEShoppingHostService.postAdEvent(tag, label, str, creativeId, str2, map, str3, str4);
        }
    }
}
