package com.bytedance.locallife.aweme.groupon.container.impl.viewmodel;

import X.AbstractC976890bQ4;
import X.C1006140cBF;
import X.C973460bKX;
import X.C973470bKY;
import X.C973600bKl;
import X.C973960bLL;
import X.C973970bLM;
import X.C975690bO8;
import X.C975700bO9;
import X.C975740bOD;
import X.C975910bOU;
import X.C976390bPG;
import X.C976400bPH;
import X.C976430bPK;
import X.C976460bPN;
import X.C976610bPc;
import X.C976630bPe;
import X.C978060bRx;
import X.C979700bUb;
import X.C979750bUg;
import X.C989900bl3;
import X.C990220blZ;
import X.C990340bll;
import X.C993790brK;
import Y.AConsumerS110S0100000_23;
import Y.AFunctionS456S0100000_23;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.FloatInfoStruct;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2CommonRequestParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2DiamondRequestParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageResponse;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2ResourceRequestParams;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2PrefetchType;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RequesterCheckException;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.RefactorConfig;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2PreHomepageApiExp;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.poi.service.TraceBizTag;
import com.ss.android.ugc.aweme.usergrowth.PoiUserGrowthServiceImpl;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS101S0400000_23;
import kotlin.jvm.internal.ALambdaS246S0300000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes17.dex */
public final class NearbyC2HomepageRequestViewModel extends AbstractC976890bQ4 {
    public static final /* synthetic */ int r = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f7955m;
    public int p;
    public int q;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 132));
    public final CompositeDisposable l = new CompositeDisposable();
    public final SparseIntArray n = new SparseIntArray();
    public final HashMap<Integer, Integer> o = new HashMap<>();

    @Override // X.AbstractC976890bQ4
    public final int Zk1() {
        return this.f7955m;
    }

    public final NearbyC2HomepageRepository fl1() {
        return (NearbyC2HomepageRepository) this.k.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.l.clear();
    }

    public final boolean ml1() {
        C973460bKX value;
        HomepageRefreshParams homepageRefreshParams;
        C973460bKX value2;
        Map<Integer, C973470bKY> map;
        C973460bKX value3;
        Map<Integer, NearbyC2FeedData<NearbyC2CardData>> map2;
        MutableLiveData<C973460bKX> mutableLiveData = this.i;
        if (mutableLiveData == null || (value = mutableLiveData.getValue()) == null || (homepageRefreshParams = value.d) == null || !homepageRefreshParams.requestAll()) {
            return false;
        }
        MutableLiveData<C973460bKX> mutableLiveData2 = this.i;
        if (mutableLiveData2 != null && (value3 = mutableLiveData2.getValue()) != null && (map2 = value3.l) != null) {
            Iterator<Map.Entry<Integer, NearbyC2FeedData<NearbyC2CardData>>> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                if (!it.next().getValue().getCardList().isEmpty()) {
                    return false;
                }
            }
        }
        MutableLiveData<C973460bKX> mutableLiveData3 = this.i;
        if (mutableLiveData3 != null && (value2 = mutableLiveData3.getValue()) != null && (map = value2.f2755m) != null) {
            Iterator<Map.Entry<Integer, C973470bKY>> it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                if (it2.next().getValue().LJIIIIZZ > 0) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // X.AbstractC976890bQ4
    public final int al1(int i) {
        return this.n.get(i);
    }

    public final int el1(Integer num) {
        return this.o.getOrDefault(num, 0).intValue();
    }

    public final void gl1(C975700bO9 c975700bO9) {
        HomepageRefreshParams homepageRefreshParams;
        int tabId;
        Integer num;
        Integer tabId2;
        String str;
        C973600bKl c973600bKl;
        int tabId3;
        Integer tabId4;
        String str2;
        NearbyCities.CityBean value;
        String strLJIIL;
        String strLIZ;
        String str3;
        String name;
        int i;
        int tabId5;
        int iLJIIIZ;
        NearbyHalfScreenStruct halfScreen;
        String strDiamondTransParam;
        Object obj;
        String str4;
        String serverTransParams;
        C973460bKX value2;
        NearbyC2HomepageInfo nearbyC2HomepageInfo;
        C976430bPK c976430bPK;
        String strLIZIZ;
        Integer num2;
        String strLIZ2;
        String strLIZ3;
        NearbyC2PrefetchType nearbyC2PrefetchType = null;
        if (c975700bO9 != null) {
            NearbyC2CommonRequestParams nearbyC2CommonRequestParams = c975700bO9.LIZIZ;
            if (nearbyC2CommonRequestParams != null) {
                if (TextUtils.isEmpty(C1006140cBF.LJIIL(getPageType()))) {
                    strLJIIL = C1006140cBF.LIZLLL(getPageType());
                } else {
                    strLJIIL = C1006140cBF.LJIIL(getPageType());
                }
                String str5 = "";
                C979700bUb c979700bUbLJIIJJI = C989900bl3.LJIIJJI(getPageType());
                if (c979700bUbLJIIJJI != null) {
                    strLIZ = c979700bUbLJIIJJI.LIZ("city", strLJIIL);
                } else {
                    strLIZ = null;
                }
                Intrinsics.checkNotNullParameter(strLJIIL, "default");
                if (strLIZ != null) {
                    strLJIIL = strLIZ;
                }
                nearbyC2CommonRequestParams.setCityCode(strLJIIL);
                C973970bLM c973970bLM = C973960bLL.LIZ;
                nearbyC2CommonRequestParams.setLocationPermission(C990220blZ.LIZ());
                NearbyCities.CityBean cityBeanLJIIJ = C1006140cBF.LJIIJ(getPageType());
                if (cityBeanLJIIJ == null || (str3 = cityBeanLJIIJ.roamCityCode) == null) {
                    str3 = "";
                }
                if (c979700bUbLJIIJJI != null && (strLIZ3 = c979700bUbLJIIJJI.LIZ("roam_city_code", str3)) != null) {
                    str3 = strLIZ3;
                }
                nearbyC2CommonRequestParams.setRoamCityCode(str3);
                if (cityBeanLJIIJ == null || (name = cityBeanLJIIJ.getName()) == null) {
                    name = "";
                }
                if (c979700bUbLJIIJJI != null && (strLIZ2 = c979700bUbLJIIJJI.LIZ("roam_city_name", name)) != null) {
                    name = strLIZ2;
                }
                nearbyC2CommonRequestParams.setRoamCityName(name);
                if (cityBeanLJIIJ == null) {
                    i = 0;
                } else if (cityBeanLJIIJ.isL3) {
                    i = 3;
                } else {
                    i = 2;
                }
                nearbyC2CommonRequestParams.setRoamLevel(i);
                nearbyC2CommonRequestParams.setColdStart(false);
                C973600bKl c973600bKl2 = c975700bO9.LJFF;
                if (c973600bKl2 != null && (num2 = c973600bKl2.LJ) != null) {
                    tabId5 = num2.intValue();
                } else {
                    tabId5 = FeedTab.RECOMMEND.getTabId();
                }
                if (tabId5 == FeedTab.RECOMMEND.getTabId()) {
                    NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
                    NearbyPageType pageType = getPageType();
                    nearbyExtensionUtils.getClass();
                    iLJIIIZ = NearbyExtensionUtils.LJIIIZ(pageType);
                } else {
                    iLJIIIZ = 0;
                }
                nearbyC2CommonRequestParams.setFirstPullScene(iLJIIIZ);
                nearbyC2CommonRequestParams.setPageType(C979750bUg.LJI(getPageType()));
                nearbyC2CommonRequestParams.setNearbyRequestMode(NearbyFeedStyle.DUAL.ordinal());
                NearbyExtensionUtils.LIZ.getClass();
                nearbyC2CommonRequestParams.setAppSession((String) NearbyExtensionUtils.LIZIZ.getValue());
                FloatInfoStruct floatInfoStruct = new FloatInfoStruct();
                NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(getPageType());
                if (nearbyBottomDialogStructLJIIIZ != null) {
                    halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen();
                } else {
                    halfScreen = null;
                }
                floatInfoStruct.convert(halfScreen);
                nearbyC2CommonRequestParams.setFloatInfo(floatInfoStruct.toJSONStr());
                C976390bPG c976390bPG = NearbyPageConfig.Companion;
                NearbyPageType pageType2 = getPageType();
                c976390bPG.getClass();
                NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(pageType2);
                if (nearbyPageConfigLIZ == null || (strDiamondTransParam = nearbyPageConfigLIZ.diamondTransParam()) == null) {
                    strDiamondTransParam = "";
                }
                nearbyC2CommonRequestParams.setTransParam(strDiamondTransParam);
                nearbyC2CommonRequestParams.setDistrictCode(C1006140cBF.LJIILL(getPageType()));
                C973600bKl c973600bKl3 = c975700bO9.LJFF;
                if (c973600bKl3 != null) {
                    obj = c973600bKl3.LIZJ;
                } else {
                    obj = null;
                }
                if ((obj instanceof C976430bPK) && (c976430bPK = (C976430bPK) obj) != null && (strLIZIZ = c976430bPK.LIZIZ()) != null) {
                    str5 = strLIZIZ;
                }
                nearbyC2CommonRequestParams.setLynxRequestParam(str5);
                C975690bO8.LIZ.getClass();
                nearbyC2CommonRequestParams.setRestartStoreParam(C975690bO8.LIZ());
                if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                    str4 = ProfileManager.VERSION;
                } else {
                    str4 = "0";
                }
                nearbyC2CommonRequestParams.setNeedPersonalRecommend(str4);
                RefactorConfig refactorConfig = C990340bll.LIZ;
                if (C990340bll.LIZJ(getPageType())) {
                    nearbyC2CommonRequestParams.setTransformerVersion(1);
                }
                C975740bOD c975740bOD = NearbyC2CommonRequestParams.Companion;
                NearbyPageType pageType3 = getPageType();
                c975740bOD.getClass();
                nearbyC2CommonRequestParams.setControlParam(C975740bOD.LIZIZ(pageType3));
                MutableLiveData<C973460bKX> mutableLiveData = this.i;
                if (mutableLiveData != null && (value2 = mutableLiveData.getValue()) != null && (nearbyC2HomepageInfo = value2.s) != null) {
                    serverTransParams = nearbyC2HomepageInfo.getServerTransParams();
                } else {
                    serverTransParams = null;
                }
                nearbyC2CommonRequestParams.setServerTransParam(serverTransParams);
            }
            NearbyC2DiamondRequestParams nearbyC2DiamondRequestParams = c975700bO9.LIZJ;
            if (nearbyC2DiamondRequestParams != null) {
                NearbyExtensionUtils nearbyExtensionUtils2 = NearbyExtensionUtils.LIZ;
                NearbyPageType pageType4 = getPageType();
                nearbyExtensionUtils2.getClass();
                nearbyC2DiamondRequestParams.setDiamondTransInfo(NearbyExtensionUtils.LJI(pageType4));
            }
            C975910bOU c975910bOU = c975700bO9.LIZLLL;
            if (c975910bOU != null) {
                HomepageRefreshParams homepageRefreshParams2 = c975700bO9.LIZ;
                if ((homepageRefreshParams2 != null && (tabId4 = homepageRefreshParams2.getTabId()) != null) || ((c973600bKl = c975700bO9.LJFF) != null && (tabId4 = c973600bKl.LJ) != null)) {
                    tabId3 = tabId4.intValue();
                } else {
                    tabId3 = FeedTab.RECOMMEND.getTabId();
                }
                c975910bOU.LJIIL(this.n.get(tabId3));
                c975910bOU.LJJI(C976400bPH.LIZJ());
                c975910bOU.LJJ(C976400bPH.LIZIZ());
                c975910bOU.LJIILIIL(this.f);
                c975910bOU.LJII(null);
                c975910bOU.LJIILJJIL(this.g);
                MutableLiveData<NearbyCities.CityBean> mutableLiveData2 = this.a;
                if (mutableLiveData2 != null && (value = mutableLiveData2.getValue()) != null) {
                    str2 = value.grouponCityName;
                } else {
                    str2 = null;
                }
                c975910bOU.LJIIJ(str2);
            }
            NearbyC2ResourceRequestParams nearbyC2ResourceRequestParams = c975700bO9.LJ;
            if (nearbyC2ResourceRequestParams != null) {
                C993790brK c993790brKLJIIL = C989900bl3.LJIIL(getPageType());
                if (c993790brKLJIIL != null) {
                    str = c993790brKLJIIL.LJIIIZ;
                } else {
                    str = null;
                }
                nearbyC2ResourceRequestParams.setResourceTranceInfo(str);
            }
            C973600bKl c973600bKl4 = c975700bO9.LJFF;
            if (c973600bKl4 != null) {
                nearbyC2PrefetchType = c973600bKl4.LJII;
            }
        }
        if ((!NearbyC2PreHomepageApiExp.LIZ() || nearbyC2PrefetchType != NearbyC2PrefetchType.PREFETCH) && c975700bO9 != null && (homepageRefreshParams = c975700bO9.LIZ) != null && homepageRefreshParams.requestFeed()) {
            HomepageRefreshParams homepageRefreshParams3 = c975700bO9.LIZ;
            if (homepageRefreshParams3 != null && (tabId2 = homepageRefreshParams3.getTabId()) != null) {
                tabId = tabId2.intValue();
            } else {
                C973600bKl c973600bKl5 = c975700bO9.LJFF;
                if (c973600bKl5 != null && (num = c973600bKl5.LJ) != null) {
                    tabId = num.intValue();
                } else {
                    tabId = FeedTab.RECOMMEND.getTabId();
                }
            }
            this.n.put(tabId, this.n.get(tabId) + 1);
        }
    }

    public final Object kl1(C975700bO9 c975700bO9, Continuation<? super C973460bKX> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        gl1(c975700bO9);
        CrashlyticsWrapper.log("NearbyC2HomepageRequest", "");
        try {
            C976460bPN c976460bPN = new C976460bPN(0);
            Disposable disposableSubscribe = fl1().LJII(c975700bO9, c976460bPN, false).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS101S0400000_23(this, (NearbyC2HomepageRequestViewModel) c975700bO9, (C975700bO9) c976460bPN, (C976460bPN) cancellableContinuationImpl, (CancellableContinuation<? super C973460bKX>) 6), 18), new AConsumerS110S0100000_23((Function1) new ALambdaS101S0400000_23((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<? super C973460bKX>) this, (NearbyC2HomepageRequestViewModel) c975700bO9, (C975700bO9) c976460bPN, (C976460bPN) 7), 18));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.l.add(disposableSubscribe);
        } catch (NearbyC2RequesterCheckException e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.vie1.nea62", "homref", "com/bytedance/locallife/aweme/groupon/container/impl/refresh/NearbyC2RequesterCheckException", ProfileManager.VERSION);
            cancellableContinuationImpl.cancel(e);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Object jl1(C975700bO9 params, Continuation<? super C973460bKX> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        gl1(params);
        C976460bPN c976460bPN = new C976460bPN(0);
        NearbyC2HomepageRepository nearbyC2HomepageRepositoryFl1 = fl1();
        nearbyC2HomepageRepositoryFl1.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        nearbyC2HomepageRepositoryFl1.LJFF = System.currentTimeMillis();
        HomepageBaseRepository.LIZJ(params, c976460bPN);
        if (RxJavaPlugins.LIZIZ() == null) {
            RxJavaPlugins.LIZLLL(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(82), 17));
        }
        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.MALL_HOME_PAGE);
        if (mapLIZ == null) {
            mapLIZ = new LinkedHashMap<>();
        }
        Observable observableDoOnError = nearbyC2HomepageRepositoryFl1.LIZLLL.refreshHomepage(params.LIZ(nearbyC2HomepageRepositoryFl1.LIZ), mapLIZ, HomepageBaseRepository.LIZIZ()).subscribeOn(Schedulers.io()).map(new AFunctionS456S0100000_23(new ALambdaS246S0300000_23(nearbyC2HomepageRepositoryFl1, c976460bPN, params, 10), 3)).doOnNext(new AConsumerS110S0100000_23((Function1) new ALambdaS246S0300000_23(nearbyC2HomepageRepositoryFl1, params, c976460bPN, 11), 17)).doOnError(new AConsumerS110S0100000_23((Function1) new ALambdaS246S0300000_23(nearbyC2HomepageRepositoryFl1, params, c976460bPN, 12), 17));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        Disposable disposableSubscribe = observableDoOnError.subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS101S0400000_23(this, (NearbyC2HomepageRequestViewModel) params, (C975700bO9) c976460bPN, (C976460bPN) cancellableContinuationImpl, (CancellableContinuation<? super C973460bKX>) 4), 18), new AConsumerS110S0100000_23((Function1) new ALambdaS101S0400000_23(this, (NearbyC2HomepageRequestViewModel) params, (C975700bO9) c976460bPN, (C976460bPN) cancellableContinuationImpl, (CancellableContinuation<? super C973460bKX>) 5), 18));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.l.add(disposableSubscribe);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Object ll1(C975700bO9 params, Continuation<? super C973460bKX> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        gl1(params);
        C976460bPN c976460bPN = new C976460bPN(0);
        NearbyC2HomepageRepository nearbyC2HomepageRepositoryFl1 = fl1();
        nearbyC2HomepageRepositoryFl1.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        nearbyC2HomepageRepositoryFl1.LJFF = System.currentTimeMillis();
        HomepageBaseRepository.LIZJ(params, c976460bPN);
        if (RxJavaPlugins.LIZIZ() == null) {
            RxJavaPlugins.LIZLLL(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(84), 17));
        }
        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.MALL_HOME_PAGE);
        if (mapLIZ == null) {
            mapLIZ = new LinkedHashMap<>();
        }
        Observable observableDoOnError = nearbyC2HomepageRepositoryFl1.LIZLLL.refreshHomepage(params.LIZ(nearbyC2HomepageRepositoryFl1.LIZ), mapLIZ, HomepageBaseRepository.LIZIZ()).subscribeOn(Schedulers.io()).map(new AFunctionS456S0100000_23(new ALambdaS246S0300000_23(nearbyC2HomepageRepositoryFl1, c976460bPN, params, 13), 3)).doOnNext(new AConsumerS110S0100000_23((Function1) new ALambdaS246S0300000_23(nearbyC2HomepageRepositoryFl1, params, c976460bPN, 14), 17)).doOnError(new AConsumerS110S0100000_23((Function1) new ALambdaS246S0300000_23(nearbyC2HomepageRepositoryFl1, params, c976460bPN, 15), 17));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        Disposable disposableSubscribe = observableDoOnError.subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS101S0400000_23(this, (NearbyC2HomepageRequestViewModel) params, (C975700bO9) c976460bPN, (C976460bPN) cancellableContinuationImpl, (CancellableContinuation<? super C973460bKX>) 8), 18), new AConsumerS110S0100000_23((Function1) new ALambdaS101S0400000_23(this, (NearbyC2HomepageRequestViewModel) params, (C975700bO9) c976460bPN, (C976460bPN) cancellableContinuationImpl, (CancellableContinuation<? super C973460bKX>) 9), 18));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.l.add(disposableSubscribe);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final NearbyC2FeedData<NearbyC2CardData> dl1(C975700bO9 c975700bO9, NearbyC2HomepageResponse nearbyC2HomepageResponse, List<C976630bPe> list, boolean z) {
        int iIntValue;
        boolean z2;
        int iIntValue2;
        String serverLatency;
        RefreshType refreshType;
        NearbyC2HomepageInfo nearbyC2HomepageInfo;
        Integer feedStartPosition;
        C978060bRx controlInfo;
        Integer feedStartPosition2;
        NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
        Integer pullType = c975700bO9.LIZ.getPullType();
        int iIntValue3 = 0;
        if (pullType != null) {
            iIntValue = pullType.intValue();
        } else {
            iIntValue = 0;
        }
        nearbyExtensionUtils.getClass();
        List listLJIILL = NearbyExtensionUtils.LJIILL(iIntValue, list);
        NearbyC2HomepageInfo nearbyC2HomepageInfo2 = nearbyC2HomepageResponse.p;
        if (nearbyC2HomepageInfo2 != null && nearbyC2HomepageInfo2.getHasMore() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        Extra extra = nearbyC2HomepageResponse.b;
        if (this.e) {
            iIntValue2 = 2;
        } else {
            Integer pullType2 = c975700bO9.LIZ.getPullType();
            if (pullType2 != null) {
                iIntValue2 = pullType2.intValue();
            } else {
                iIntValue2 = 0;
            }
        }
        NearbyC2HomepageInfo nearbyC2HomepageInfo3 = nearbyC2HomepageResponse.p;
        C976610bPc feedConfig = null;
        if (nearbyC2HomepageInfo3 != null) {
            serverLatency = nearbyC2HomepageInfo3.getServerLatency();
        } else {
            serverLatency = null;
        }
        C973600bKl refreshEvent = c975700bO9.LIZ.getRefreshEvent();
        if (refreshEvent != null) {
            refreshType = refreshEvent.LIZIZ;
        } else {
            refreshType = null;
        }
        NearbyC2HomepageInfo nearbyC2HomepageInfo4 = nearbyC2HomepageResponse.p;
        if ((nearbyC2HomepageInfo4 == null || (feedStartPosition2 = nearbyC2HomepageInfo4.getFeedStartPosition()) == null || feedStartPosition2.intValue() >= 0) && (nearbyC2HomepageInfo = nearbyC2HomepageResponse.p) != null && (feedStartPosition = nearbyC2HomepageInfo.getFeedStartPosition()) != null) {
            iIntValue3 = feedStartPosition.intValue();
        }
        NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedData = new NearbyC2FeedData<>(listLJIILL, z, z2, false, extra, iIntValue2, serverLatency, false, false, refreshType, iIntValue3, true, null, null);
        NearbyC2HomepageInfo nearbyC2HomepageInfo5 = nearbyC2HomepageResponse.p;
        if (nearbyC2HomepageInfo5 != null) {
            controlInfo = nearbyC2HomepageInfo5.getControlInfo();
        } else {
            controlInfo = null;
        }
        nearbyC2FeedData.setFeedControlInfo(controlInfo);
        NearbyC2HomepageInfo nearbyC2HomepageInfo6 = nearbyC2HomepageResponse.p;
        if (nearbyC2HomepageInfo6 != null) {
            feedConfig = nearbyC2HomepageInfo6.getFeedConfig();
        }
        nearbyC2FeedData.setFeedConfig(feedConfig);
        return nearbyC2FeedData;
    }

    public final C973460bKX hl1(C975700bO9 c975700bO9, boolean z, boolean z2, C976460bPN c976460bPN) {
        boolean z3;
        int iIntValue;
        Integer numLIZIZ;
        boolean z4;
        int iIntValue2;
        RefreshType refreshType;
        Integer numLIZIZ2;
        RefreshType refreshType2 = null;
        this.f = null;
        this.g = null;
        c976460bPN.report();
        C973460bKX c973460bKX = new C973460bKX();
        c973460bKX.c = false;
        c973460bKX.d = c975700bO9.LIZ;
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        if (!z2 && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (this.e) {
            iIntValue = 2;
        } else {
            Integer pullType = c975700bO9.LIZ.getPullType();
            if (pullType != null) {
                iIntValue = pullType.intValue();
            } else {
                iIntValue = 0;
            }
        }
        C973600bKl refreshEvent = c975700bO9.LIZ.getRefreshEvent();
        if (refreshEvent != null) {
            refreshType2 = refreshEvent.LIZIZ;
        }
        NearbyC2FeedData nearbyC2FeedData = new NearbyC2FeedData(arrayList, z3, false, true, null, iIntValue, null, false, false, refreshType2, 0, true, null, null);
        C975910bOU c975910bOU = c975700bO9.LIZLLL;
        if (c975910bOU != null && (numLIZIZ2 = c975910bOU.LIZIZ()) != null) {
            map.put(Integer.valueOf(numLIZIZ2.intValue()), nearbyC2FeedData);
        }
        c973460bKX.l = map;
        HashMap map2 = new HashMap();
        C975910bOU c975910bOU2 = c975700bO9.LIZLLL;
        if (c975910bOU2 != null && (numLIZIZ = c975910bOU2.LIZIZ()) != null) {
            Integer numValueOf = Integer.valueOf(numLIZIZ.intValue());
            if (!z2 && !z) {
                z4 = false;
            } else {
                z4 = true;
            }
            Integer pullType2 = c975700bO9.LIZ.getPullType();
            if (pullType2 != null) {
                iIntValue2 = pullType2.intValue();
            } else {
                iIntValue2 = 0;
            }
            C973600bKl refreshEvent2 = c975700bO9.LIZ.getRefreshEvent();
            if (refreshEvent2 != null) {
                refreshType = refreshEvent2.LIZIZ;
            } else {
                refreshType = null;
            }
            C973470bKY c973470bKY = new C973470bKY(z4, iIntValue2, refreshType);
            c973470bKY.LJ = false;
            map2.put(numValueOf, c973470bKY);
        }
        c973460bKX.f2755m = map2;
        return c973460bKX;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:65|(15:67|(1:69)|70|201|88|(2:90|(1:96))|97|(1:99)(1:109)|100|(1:102)(1:108)|103|(1:105)(1:107)|106|123|215)(1:86)|87|70|201|88|(0)|97|(0)(0)|100|(0)(0)|103|(0)(0)|106|123|215) */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01e6, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01e7, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, "c.b.lo.aw.groupon.con.im.vie1.nea62", "gfesaad", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r0 = kotlin.ResultKt.createFailure(r9);
        kotlin.Result.m1866constructorimpl(r0);
        kotlin.Result.m1869exceptionOrNullimpl(r0);
        r0 = r12.LIZ.getPullType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0204, code lost:
    
        if (r0 != null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0206, code lost:
    
        r7 = r0.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x020a, code lost:
    
        r0 = r12.LIZ.getRefreshEvent();
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0210, code lost:
    
        if (r0 != null) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0212, code lost:
    
        r0 = r0.LIZIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0214, code lost:
    
        r1 = new X.C973470bKY(r14, r7, r0);
        r1.LJ = false;
        r0 = r13.p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x021b, code lost:
    
        if (r0 != null) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x021d, code lost:
    
        r0 = r0.getControlInfo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0221, code lost:
    
        r1.LJI = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0228, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x022a, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x022c, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01c8 A[Catch: all -> 0x01e6, TryCatch #1 {all -> 0x01e6, blocks: (B:88:0x018b, B:90:0x0198, B:92:0x01a0, B:94:0x01a6, B:96:0x01ac, B:97:0x01b2, B:99:0x01bc, B:100:0x01c0, B:102:0x01c8, B:103:0x01ca, B:105:0x01d5, B:106:0x01d9), top: B:201:0x018b }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d5 A[Catch: all -> 0x01e6, TryCatch #1 {all -> 0x01e6, blocks: (B:88:0x018b, B:90:0x0198, B:92:0x01a0, B:94:0x01a6, B:96:0x01ac, B:97:0x01b2, B:99:0x01bc, B:100:0x01c0, B:102:0x01c8, B:103:0x01ca, B:105:0x01d5, B:106:0x01d9), top: B:201:0x018b }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0198 A[Catch: all -> 0x01e6, TryCatch #1 {all -> 0x01e6, blocks: (B:88:0x018b, B:90:0x0198, B:92:0x01a0, B:94:0x01a6, B:96:0x01ac, B:97:0x01b2, B:99:0x01bc, B:100:0x01c0, B:102:0x01c8, B:103:0x01ca, B:105:0x01d5, B:106:0x01d9), top: B:201:0x018b }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01bc A[Catch: all -> 0x01e6, TryCatch #1 {all -> 0x01e6, blocks: (B:88:0x018b, B:90:0x0198, B:92:0x01a0, B:94:0x01a6, B:96:0x01ac, B:97:0x01b2, B:99:0x01bc, B:100:0x01c0, B:102:0x01c8, B:103:0x01ca, B:105:0x01d5, B:106:0x01d9), top: B:201:0x018b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C973460bKX il1(X.C975700bO9 r12, final com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageResponse r13, boolean r14, X.C976460bPN r15) {
        /*
            Method dump skipped, instructions count: 871
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel.il1(X.0bO9, com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageResponse, boolean, X.0bPN):X.0bKX");
    }
}
