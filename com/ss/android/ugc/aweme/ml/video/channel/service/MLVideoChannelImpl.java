package com.ss.android.ugc.aweme.ml.video.channel.service;

import X.AbstractC21647719h2;
import X.C0LTN;
import X.C0MEY;
import X.C1013680cNP;
import X.C1013690cNQ;
import X.C1268960j19;
import X.C1686790tt4;
import X.C1B52;
import X.C1B5F;
import X.C1B5H;
import X.C1B5I;
import X.C1B5J;
import X.C1B5K;
import X.C1B5L;
import X.C1BGJ;
import X.C1BTA;
import X.C1FE9;
import X.C2078607yP;
import X.C2181591AJm;
import X.C2202861B3h;
import X.C2202931B3o;
import X.C2202941B3p;
import X.C2202951B3q;
import X.C2250271Cve;
import X.C565630M0g;
import X.C962050b28;
import X.C965470b7e;
import X.InterfaceC1231300i2P;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelFragment;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelContinueRefreshOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewArchExp;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPreloadOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelSmallWindowExp;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLUGFeatureExp;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLViewLoadOpt;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.api.SessionPlayScene;
import com.ss.android.ugc.aweme.ml.video.channel.api.SessionPlayState;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.BackgroundPlayStatusEventExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MPFMLVideoTabLandingComponentExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MediumVideoChannelSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PreloadSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.jingxuan.JingXuanPushDisableNewProcess;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.ml.video.channel.inner.MLUGVideoChannelDetailDataExt;
import com.ss.android.ugc.aweme.ml.video.channel.network.api.MLVideoChannelApi;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.C2PreloadConfigExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.TheFirstRefreshComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.channel.snackbar.MLSessionComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.filter.MLFilterTabManager;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.PreloadRepository;
import com.ss.android.ugc.aweme.ml.video.channel.pad.MPFMLVideoTabLandingComponent;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.PadMLVideoChannelMainFragment;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.PadMLVideoHistoryFragment;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v2.fragments.PadLongVideoFullScreenFragment;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v2.fragments.PadMLDrawerChannelFragment;
import com.ss.android.ugc.aweme.ml.video.channel.repository.preload.MediumVideoPreloadTask;
import com.ss.android.ugc.aweme.ml.video.channel.repository.preload.MediumVideoPreloadTaskV2;
import com.ss.android.ugc.aweme.ml.video.channel.tab.MLSchemaLandingComponent;
import com.ss.android.ugc.aweme.ml.video.channel.utils.BackgroundPlayStatusTask;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelKevaHelper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class MLVideoChannelImpl implements IMLVideoChannelService {
    public static volatile MLVideoChannelImpl LJ;
    public Fragment LIZIZ;
    public InterfaceC1231300i2P LIZJ;
    public boolean LIZLLL = true;

    public static MLVideoChannelImpl LJJIZ() {
        if (LJ == null) {
            synchronized (MLVideoChannelImpl.class) {
                if (LJ == null) {
                    LJ = new MLVideoChannelImpl();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final C2078607yP LJI() {
        return C2181591AJm.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final void LJIIL() {
        MLChannelKevaHelper.LJI();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final void LJJIJIL() {
        C1B5K c1b5k = C1B5K.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final C2PreloadConfigExp getPreloadConfig() {
        return C2PreloadConfigExp.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final boolean LIZJ() {
        return PageLayoutSetting.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final PadLongVideoFullScreenFragment LJFF() {
        return new PadLongVideoFullScreenFragment();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final String LJIIIZ() {
        Lazy lazy = MLFilterTabManager.LIZ;
        return MLFilterTabManager.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final void LJIIJ() {
        EventBusWrapper.post(C2202951B3q.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final boolean LJIJJ() {
        return MLChannelContinueRefreshOpt.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final MPFMLVideoTabLandingComponent LJJI() {
        return new MPFMLVideoTabLandingComponent();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final MLSchemaLandingComponent getLandingComponent() {
        return new MLSchemaLandingComponent();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final void LIZ() {
        EventBusWrapper.post(new Object() { // from class: X.1B5M
        });
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final boolean LIZLLL() {
        Lazy lazy = JingXuanPushDisableNewProcess.LIZ;
        return ((Boolean) JingXuanPushDisableNewProcess.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final int LJIIIIZZ() {
        return PreloadSetting.LIZ().LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final boolean LJIJI() {
        return ((Boolean) MLChannelSmallWindowExp.LIZJ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final boolean LJIL() {
        return MPFMLVideoTabLandingComponentExperiment.LIZ().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final AbsGlobalNitaView LJJIIZ() {
        return C2250271Cve.LIZIZ.LJJIIJ(C1B5H.LIZ(), "homepage_mediumvideo");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final boolean LJJIJ() {
        return C1BTA.LIZIZ.LJIIJ("homepage_mediumvideo", "homepage_home");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final void LJJIJIIJIL() {
        InterfaceC1231300i2P interfaceC1231300i2P = this.LIZJ;
        if (interfaceC1231300i2P != null) {
            interfaceC1231300i2P.M70(C1B5L.LIZ, IDispatcher.EventType.NONE);
        }
    }

    public static IMLVideoChannelService LJJIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMLVideoChannelService.class, false);
        if (serviceFromMap != null) {
            return (IMLVideoChannelService) serviceFromMap;
        }
        return LJJIZ();
    }

    public static AbstractC21647719h2 LJJJ() {
        FragmentActivity fragmentActivity;
        Activity mainActivity = ActivityStack.getMainActivity();
        if (!(mainActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) mainActivity) == null) {
            return null;
        }
        AbstractC21647719h2.w.getClass();
        return C565630M0g.LIZ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final String LIZIZ() {
        String strLIZIZ = ((C965470b7e) MediumVideoChannelSetting.LIZIZ.getValue()).LIZIZ();
        if (strLIZIZ == null) {
            return "精选";
        }
        return strLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final LegoTask LJII() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        return (LegoTask) callScope.getCallResult().value;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final int LJIIJJI() {
        if (JXNewUserFirstLaunchOptAB.LIZ()) {
            return 2;
        }
        return MLChannelPreloadOpt.LIZ().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final void LJIILL() {
        if (!MLUGFeatureExp.LIZ()) {
            return;
        }
        InterfaceC1231300i2P interfaceC1231300i2P = this.LIZJ;
        if (interfaceC1231300i2P == null) {
            EventBusWrapper.post(C2202931B3o.LIZ);
        } else {
            interfaceC1231300i2P.M70(C0MEY.LIZ, IDispatcher.EventType.NONE);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final void LJJIII() {
        if (!MLUGFeatureExp.LIZ()) {
            return;
        }
        InterfaceC1231300i2P interfaceC1231300i2P = this.LIZJ;
        if (interfaceC1231300i2P == null) {
            EventBusWrapper.post(C2202941B3p.LIZ);
        } else {
            interfaceC1231300i2P.M70(C0LTN.LIZ, IDispatcher.EventType.NONE);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final boolean LJJIJIIJI() {
        Boolean bool = MLChannelKevaHelper.LIZIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = MLChannelKevaHelper.LIZ().getBoolean("enable_auto_small_window", true);
        MLChannelKevaHelper.LIZIZ = Boolean.valueOf(z);
        return z;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final List<IInterceptor> LJIILLIIL() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IInterceptor() { // from class: X.0hhO
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final /* synthetic */ String getName() {
                return getClass().getName();
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                Uri uri;
                if (routeIntent == null || (uri = routeIntent.getUri()) == null) {
                    return false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uri.getHost());
                sb.append(uri.getPath());
                String strRelease = StringBuilderCache.release(sb);
                boolean booleanExtra = routeIntent.getExtra().getBooleanExtra("is_from_push", false);
                if (!TextUtils.equals(strRelease, "aweme/videolist") && (!booleanExtra || !TextUtils.equals(strRelease, "detail"))) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:100:0x017b  */
            @Override // com.bytedance.router.interceptor.IInterceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onInterceptRoute(android.content.Context r18, com.bytedance.router.RouteIntent r19) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 636
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1218270hhO.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
            }
        });
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final boolean LJJIJLIJ() {
        String strBl1;
        AbstractC21647719h2 abstractC21647719h2LJJJ;
        Fragment fragmentRl1;
        MLVideoChannelFragment mLVideoChannelFragment;
        C2Feed c2Feed;
        RecyclerView recyclerView;
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity != null && ActivityStack.getTopActivity() == mainActivity) {
            AbstractC21647719h2 abstractC21647719h2LJJJ2 = LJJJ();
            String str = null;
            if (abstractC21647719h2LJJJ2 != null) {
                strBl1 = abstractC21647719h2LJJJ2.bl1();
            } else {
                strBl1 = null;
            }
            if (Intrinsics.areEqual(strBl1, "IFeedListType.HOME_PAGE_MEDIUM_VIDEO")) {
                AbstractC21647719h2 abstractC21647719h2LJJJ3 = LJJJ();
                if (abstractC21647719h2LJJJ3 != null) {
                    str = abstractC21647719h2LJJJ3.j;
                }
                if (Intrinsics.areEqual(str, "HOME") && (abstractC21647719h2LJJJ = LJJJ()) != null && (fragmentRl1 = abstractC21647719h2LJJJ.Rl1()) != null) {
                    if ((fragmentRl1 instanceof MLVideoChannelFragment) && (mLVideoChannelFragment = (MLVideoChannelFragment) fragmentRl1) != null && (c2Feed = mLVideoChannelFragment.q) != null && (recyclerView = c2Feed.getRecyclerView()) != null && recyclerView.getScrollState() == 0) {
                        return true;
                    }
                    if (Intrinsics.areEqual(fragmentRl1, this.LIZIZ) && TheFirstRefreshComponent.i == 0) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final void preloadNitaView() {
        if (MLViewLoadOpt.LIZ().LIZIZ()) {
            int iLIZJ = MLViewLoadOpt.LIZ().LIZJ();
            PreloadRepository.LIZ.getClass();
            PreloadRepository preloadRepository = PreloadRepository.LIZ;
            int i = iLIZJ * 2;
            Nita nita = Nita.INSTANCE;
            nita.getClass();
            Nita.LJ(null, "StaticNormalVideoCardNitaView");
            nita.addNitaView(new C1BGJ() { // from class: X.1B5Q
                @Override // com.bytedance.nita.api.INitaView
                public final int[] layoutResIds() {
                    return new int[]{R.layout.__res_0x7f0d260b};
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final String viewTag() {
                    return "StaticNormalVideoCardNitaView";
                }
            });
            nita.preCreateView("StaticNormalVideoCardNitaView", i, null);
            if (MLViewLoadOpt.LIZ().LIZ()) {
                Nita.LJ(null, "MLRecallReasonViewNitaView");
                nita.addNitaView(new C1BGJ() { // from class: X.1B5P
                    @Override // com.bytedance.nita.api.INitaView
                    public final int[] layoutResIds() {
                        return new int[]{R.layout.__res_0x7f0d25f8};
                    }

                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final String viewTag() {
                        return "MLRecallReasonViewNitaView";
                    }

                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final ViewGroup parent(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return new LinearLayout(context);
                    }
                });
                nita.preCreateView("MLRecallReasonViewNitaView", i, null);
            }
            Nita.LJ(null, "UserInfoNitaView");
            nita.addNitaView(new C1BGJ() { // from class: X.1B5O
                @Override // com.bytedance.nita.api.INitaView
                public final int[] layoutResIds() {
                    return new int[]{R.layout.__res_0x7f0d25dc};
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final String viewTag() {
                    return "UserInfoNitaView";
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final ViewGroup parent(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LinearLayout(context);
                }
            });
            nita.preCreateView("UserInfoNitaView", i, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelFragment] */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final Fragment LJIIZILJ() {
        T mLVideoChannelFragment;
        C962050b28 c962050b28;
        Fragment fragmentLJIIIZ;
        if (MLChannelNewArchExp.LIZ()) {
            MLVideoChannelType mLVideoChannelType = MLVideoChannelType.ORIGIN;
            if (C1B5F.LIZIZ()) {
                c962050b28 = new C962050b28(true);
            } else {
                c962050b28 = new C962050b28(false);
            }
            InterfaceC1231300i2P interfaceC1231300i2PLIZ = C1B5F.LIZ(c962050b28, mLVideoChannelType);
            this.LIZJ = interfaceC1231300i2PLIZ;
            if (interfaceC1231300i2PLIZ != null) {
                fragmentLJIIIZ = ((C2ComposerImpl) interfaceC1231300i2PLIZ).LJIIIZ();
            } else {
                fragmentLJIIIZ = null;
            }
            this.LIZIZ = fragmentLJIIIZ;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            Fragment fragment = this.LIZIZ;
            Intrinsics.checkNotNull(fragment);
            return fragment;
        }
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope2.getCallResult();
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            IMLVideoChannelService.LIZ.getClass();
            mLVideoChannelFragment = C1268960j19.LIZ().LJIJJLI(MLVideoChannelType.PAD_LONG_VIDEO_MAIN_PAGE);
        } else {
            mLVideoChannelFragment = new MLVideoChannelFragment();
        }
        callResult.value = mLVideoChannelFragment;
        callScope2.setHasMatched(true);
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = new MLVideoChannelFragment();
        }
        return (Fragment) callScope2.getCallResult().value;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final Map LJJII(Aweme aweme) {
        return MLVideoCommonMobExtentionsKt.LJFF(aweme, "homepage_mediumvideo");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final void setTabEnterTime(long j) {
        C1B5J.LIZ = false;
        C1B5J.LIZIZ = j;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final void LJ(int i) {
        if (i == 24) {
            C1686790tt4.LIZJ.postValue(Boolean.FALSE);
        } else {
            if (i != 25 || C1686790tt4.LIZ) {
                return;
            }
            C1686790tt4.LIZJ.postValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final void LJIILJJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.LIZLLL) {
            return;
        }
        MLVideoChannelApi.LIZ.getClass();
        MLVideoChannelApi.Companion.LIZIZ(true);
        this.LIZLLL = false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final boolean LJIJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (MLChannelNewArchExp.LIZ()) {
            return Intrinsics.areEqual(fragment, this.LIZIZ);
        }
        return fragment instanceof MLVideoChannelFragment;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final void LJJIIJ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (uri.getQueryParameter("ug_jx_data_feature") == null) {
            C1013680cNP.LIZLLL = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final boolean LJJIIZI(Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            return ((C1B52) ViewModelProviders.of(fragmentActivity).get(C1B52.class)).cl1();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final MLVideoChannelFragment LJIJJLI(MLVideoChannelType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C2202861B3h.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return new MLVideoChannelFragment();
                }
                return new PadMLDrawerChannelFragment();
            }
            return new PadMLVideoHistoryFragment();
        }
        return new PadMLVideoChannelMainFragment();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJ(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "aid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.aweme.paas.CallScope r3 = new com.ss.aweme.paas.CallScope
            r3.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r3.getHasMatched()
            if (r0 != 0) goto L4d
            com.ss.aweme.paas.CallResult r2 = r3.getCallResult()
            X.1B4l r0 = com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt.LIZ()
            int r1 = r0.LJIL()
            r0 = 4
            if (r1 != r0) goto L5a
            X.1B4l r0 = com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt.LIZ()
            boolean r0 = r0.LJJIFFI()
            if (r0 == 0) goto L5a
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheRepository.LIZ
            com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository r0 = com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheRepository.LIZ()
            java.lang.String r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 != 0) goto L46
            com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository r0 = com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheRepository.LIZ()
            java.lang.String r0 = r0.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L5a
        L46:
            r0 = 1
        L47:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2.value = r0
        L4d:
            com.ss.aweme.paas.CallResult r0 = r3.getCallResult()
            T r0 = r0.value
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
        L5a:
            r0 = 0
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelImpl.LJJ(java.lang.String):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final void LJJIIJZLJL(Lego.Transaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (MLChannelNewArchExp.LIZ()) {
                transaction.add((LegoTask) new MediumVideoPreloadTaskV2());
            } else {
                transaction.add((LegoTask) new MediumVideoPreloadTask());
            }
            callResult.value = transaction;
        }
        callScope.getCallResult();
        if (((Boolean) BackgroundPlayStatusEventExp.LIZ.getValue()).booleanValue()) {
            transaction.add((LegoTask) new BackgroundPlayStatusTask());
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final void LJJIFFI(Function0<String> resProvider, Function1<? super Uri, Unit> loader) {
        Intrinsics.checkNotNullParameter(resProvider, "resProvider");
        Intrinsics.checkNotNullParameter(loader, "loader");
        C1FE9.LIZ(resProvider.invoke(), loader);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final void LJJIJL(Aweme aweme, SessionPlayState state, SessionPlayScene scene) {
        InterfaceC1231300i2P interfaceC1231300i2P;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (MLSessionComponent.b && (interfaceC1231300i2P = this.LIZJ) != null) {
            interfaceC1231300i2P.M70(new C1B5I(state, scene), IDispatcher.EventType.NONE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService
    public final void LJIILIIL(Context context, RouteIntent routeIntent, Bundle bundle) {
        String queryParameter;
        String queryParameter2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (MLUGFeatureExp.LIZ()) {
            Uri uri = routeIntent.getUri();
            if (uri != null && (queryParameter = uri.getQueryParameter("ug_jx_data_feature")) != null) {
                try {
                    new JSONObject(queryParameter);
                    CallScope callScope2 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope2.getHasMatched()) {
                        callScope2.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope2.getCallResult();
                    C1013690cNQ c1013690cNQ = C1013680cNP.LIZLLL;
                    if (c1013690cNQ != null && !c1013690cNQ.LIZ) {
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//aweme/detail");
                        smartRouteBuildRoute.withParam(bundle);
                        smartRouteBuildRoute.open();
                        return;
                    }
                    Uri uri2 = routeIntent.getUri();
                    String queryParameter3 = null;
                    if (uri2 == null || (queryParameter2 = uri2.getQueryParameter("item_list")) == null) {
                        Uri uri3 = routeIntent.getUri();
                        if (uri3 != null) {
                            queryParameter2 = uri3.getQueryParameter("ids");
                        } else {
                            queryParameter2 = null;
                        }
                    }
                    bundle.putString("refer", "homepage_mediumvideo");
                    bundle.putBoolean("ug_jx_data_feature", true);
                    DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
                    Aweme aweme = new Aweme();
                    aweme.setAid(queryParameter2);
                    Uri uri4 = routeIntent.getUri();
                    if (uri4 != null) {
                        queryParameter3 = uri4.getQueryParameter("enter_method");
                    }
                    aweme.putOtherParams("ML_CHANNEL_IS_FROM_PUSH", Boolean.valueOf(Intrinsics.areEqual("push", queryParameter3)));
                    detailFeedRouterBuildRoute.dataExtension(MLUGVideoChannelDetailDataExt.class, aweme);
                    detailFeedRouterBuildRoute.withParam(bundle);
                    detailFeedRouterBuildRoute.open();
                    if (C1013680cNP.LJ) {
                        CallScope callScope3 = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope3.getHasMatched()) {
                            callScope3.getCallResult().value = Unit.INSTANCE;
                        }
                        callScope3.getCallResult();
                        return;
                    }
                    LJJIL().LJIILL();
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ug.mlu", "routmldet", "java/lang/Exception", ProfileManager.VERSION);
                    SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(context, "//aweme/detail");
                    smartRouteBuildRoute2.withParam(bundle);
                    smartRouteBuildRoute2.open();
                    return;
                }
            }
            return;
        }
        SmartRoute smartRouteBuildRoute3 = SmartRouter.buildRoute(context, "//aweme/detail");
        smartRouteBuildRoute3.withParam(bundle);
        smartRouteBuildRoute3.open();
    }
}
